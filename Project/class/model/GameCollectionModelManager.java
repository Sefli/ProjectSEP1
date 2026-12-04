package model;

import parser.ParserException;
import parser.XmlJsonParser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GameCollectionModelManager implements GameCollectionModel
{
  private static final String FILE_NAME = "GameCollection.json";

  private Gamer gamer;
  private XmlJsonParser parser;

  public GameCollectionModelManager()
  {
    gamer = new Gamer();
    parser = new XmlJsonParser();

    parser.registerPolymorphicAdapter(GameStatus.class, List.of(GameStatus.class,
        NotStartedStatus.class, InProgressStatus.class, CompletedStatus.class));
  }

  private GameCollection collection()
  {
    return gamer.getGameCollection();
  }

  @Override public Gamer getGamer()
  {
    return gamer;
  }

  private void relinkReferences(Gamer loaded)
  {
    GameCollection collection = loaded.getGameCollection();
    GameList library = collection.getAllGames();
    ListManager lists = collection.getListManager();

    relink(lists.getFavorites(), library);
    relink(lists.getPlanned(), library);
    relink(lists.getHidden(), library);
    relink(loaded.getProfile().getProfileGames(), library);

    for (Friend friend : collection.getAllFriends().getAllFriends())
    {
      SharedGameList shared = friend.getSharedGames();
      for (SharedGame old : shared.getAllSharedGames())
      {
        Game real = findInLibrary(library, old.getGame());
        shared.removeSharedGame(old);
        if (real != null)
        {
          shared.addSharedGame(new SharedGame(real));
        }
      }
    }
  }

  private void relink(GameList list, GameList library)
  {
    for (Game old : list.getAllGames())
    {
      list.removeGame(old);
      Game real = findInLibrary(library, old);
      if (real != null)
      {
        list.addGame(real);
      }
    }
  }

  private Game findInLibrary(GameList library, Game wanted)
  {
    for (Game game : library.getAllGames())
    {
      if (game.equals(wanted))
      {
        return game;
      }
    }
    return null;
  }

  @Override public void loadData()
  {
    File file = new File(FILE_NAME);

    if (!file.isFile()) return;

    try
    {
      Gamer loaded = parser.fromJsonFile(FILE_NAME, Gamer.class);
      if (loaded == null || loaded.getProfile() == null
          || loaded.getGameCollection() == null
          || loaded.getGameCollection().getAllGames() == null)
      {
        throw new IllegalStateException("The saved collection cannot be loaded");
      }
      relinkReferences(loaded);
      gamer = loaded;
    }
    catch (ParserException e)
    {
      throw new IllegalStateException("The saved collection cannot be loaded", e);
    }
  }

  @Override public void saveData()
  {
    try
    {
      parser.toJsonFile(gamer, FILE_NAME);
    }
    catch (ParserException e)
    {
      throw new IllegalStateException("The saved collection cannot be saved", e);
    }
  }






  @Override public Game addGame(String title, String genre, Date releaseDate)
  {
    return collection().addGame(title, genre, releaseDate);
  }

  @Override public void editGame(Game game, String title, String genre, Date releaseDate)
  {
    collection().editGame(game, title, genre, releaseDate);
  }

  @Override public void removeGame(Game game)
  {
    collection().removeGame(game);
    gamer.getProfile().removeProfileGame(game);
  }

  @Override public void updateGameStatus(Game game, double playtimeHours, GameStatus status, String notes)
  {
    collection().updateGameStatus(game, playtimeHours, status, notes);
  }

  @Override public GameList getAllGames()
  {
    return collection().getAllGames();
  }

  @Override public GameList getVisibleGames()
  {
    return collection().getListManager().getVisibleGames(collection().getAllGames());
  }

  @Override public GameList searchByTitle(String title)
  {
    return collection().searchByTitle(title);
  }

  @Override public GameList searchByGenre(String genre)
  {
    return collection().searchByGenre(genre);
  }

  @Override public GameList getRecentlyAdded()
  {
    return collection().getRecentlyAdded();
  }

  @Override public void addToFavorites(Game game)
  {
    collection().getListManager().addToFavorites(game);
  }

  @Override public void addToPlanned(Game game)
  {
    collection().getListManager().addToPlanned(game);
  }

  @Override public void addToHidden(Game game)
  {
    collection().getListManager().addToHidden(game);
  }

  @Override public void moveBackToGameCollection(Game game)
  {
    collection().getListManager().moveBackToGameCollection(game);
  }

  @Override public boolean isFavorite(Game game)
  {
    return collection().getListManager().isFavorite(game);
  }

  @Override public boolean isPlanned(Game game)
  {
    return collection().getListManager().isPlanned(game);
  }

  @Override public boolean isHidden(Game game)
  {
    return collection().getListManager().isHidden(game);
  }

  @Override public FavoriteList getFavorites()
  {
    return collection().getListManager().getFavorites();
  }

  @Override public PlannedList getPlanned()
  {
    return collection().getListManager().getPlanned();
  }

  @Override public HiddenList getHidden()
  {
    return collection().getListManager().getHidden();
  }

  @Override public GameList getUnlistedGames()
  {
    GameList unlistedGames = new GameList();
    for (Game game : collection().getAllGames().getAllGames())
    {
      if (!collection().getListManager().isFavorite(game)
          && !collection().getListManager().isPlanned(game)
          && !collection().getListManager().isHidden(game))
      {
        unlistedGames.addGame(game);
      }
    }
    return unlistedGames;
  }

  @Override public int getTotalGames()
  {
    return collection().getAllGames().getTotalGames();
  }

  @Override public int getFavoriteGamesCount()
  {
    return collection().getListManager().getFavorites().size();
  }

  @Override public int getCompletedGamesCount()
  {
    return collection().getAllGames().getCompletedGamesCount();
  }

  @Override public double getCompletionPercentage()
  {
    return collection().getAllGames().getCompletionPercentage();
  }

  @Override public double getAveragePlaytime()
  {
    return collection().getAllGames().getAveragePlaytime();
  }

  @Override public Friend addFriend(String name)
  {
    return collection().addFriend(name);
  }

  @Override public void removeFriend(Friend friend)
  {
    collection().removeFriend(friend);
  }

  @Override public FriendList getAllFriends()
  {
    return collection().getAllFriends();
  }

  @Override public void addSharedGame(Friend friend, Game game)
  {
    collection().addSharedGame(friend, game);
  }

  @Override public Profile getProfile()
  {
    return gamer.getProfile();
  }

  @Override public GameList getProfileGames()
  {
    return gamer.getProfile().getProfileGames();
  }

  @Override public void updateProfile(String nickname, String description, ArrayList<Game> profileGames)
  {
    if (nickname == null || nickname.isBlank() || profileGames == null)
    {
      throw new IllegalStateException("Invalid input");
    }
    GameList check_list = new GameList();
    for (Game game : profileGames)
    {
      if (!collection().getAllGames().contains(game))
      {
        throw new IllegalStateException("Invalid input");
      }
      check_list.addGame(game);
    }
    Profile profile = gamer.getProfile();
    profile.setNickname(nickname);
    profile.setDescription(description);

    for (Game game : profile.getProfileGames().getAllGames())
    {
      profile.removeProfileGame(game);
    }
    for (Game game : check_list.getAllGames())
    {
      profile.addProfileGame(game);
    }
  }
}
