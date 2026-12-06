package model;

import utils.FileHandler;
import utils.PersistenceException;

import java.util.ArrayList;

public class GameCollectionModelManager implements GameCollectionModel
{
  private Gamer gamer;
  private FileHandler fileHandler;

  public GameCollectionModelManager()
  {
    this.gamer = new Gamer();
    this.fileHandler = new FileHandler();
  }

  private GameCollection collection()
  {
    return gamer.getGameCollection();
  }

  @Override public void loadData() throws PersistenceException
  {
    this.gamer = fileHandler.load();
  }

  @Override public void saveData() throws PersistenceException
  {
    fileHandler.save(this.gamer);
  }

  @Override public Gamer getGamer()
  {
    return gamer;
  }

  @Override public Game addGame(String title, String genre, int releaseYear, String developer)
  {
    return collection().addGame(title, genre, releaseYear, developer);
  }

  @Override public void editGame(Game game, String title, String genre, int releaseYear, String developer)
  {
    collection().editGame(game, title, genre, releaseYear, developer);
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
    return collection().getListManager().getVisibleGames(collection().getAllGames())
        .sortByTitle();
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

  @Override public void removeFromFavorites(Game game)
  {
    collection().getListManager().removeFromFavorites(game);
  }

  @Override public void removeFromPlanned(Game game)
  {
    collection().getListManager().removeFromPlanned(game);
  }

  @Override public void removeFromHidden(Game game)
  {
    collection().getListManager().removeFromHidden(game);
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
    return unlistedGames.sortByTitle();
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
      throw new IllegalArgumentException("Invalid input");
    }
    GameList check_list = new GameList();
    for (Game game : profileGames)
    {
      if (!collection().getAllGames().contains(game))
      {
        throw new IllegalArgumentException("Invalid input");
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
