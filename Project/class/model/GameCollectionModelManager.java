package model;

import utils.FileHandler;
import utils.PersistenceException;

import java.time.LocalDate;
import java.util.ArrayList;

public class GameCollectionModelManager implements GameCollectionModel
{
  private Gamer gamer;
  private FileHandler fileHandler;
  private String loadMessage;

  public GameCollectionModelManager()
  {
    this.gamer = new Gamer();
    this.fileHandler = new FileHandler();
    this.loadMessage = "";
  }

  private GameCollection collection()
  {
    return gamer.getGameCollection();
  }

  @Override public void loadData()
  {
    try
    {
      this.gamer = fileHandler.load();
      this.loadMessage = "";
    }
    catch (PersistenceException e)
    {
      this.gamer = new Gamer();
      this.loadMessage = "The saved data could not be loaded";
    }
  }

  @Override public void saveData() throws PersistenceException
  {
    fileHandler.save(this.gamer);
  }

  @Override public String getLoadMessage()
  {
    return loadMessage;
  }

  @Override public Gamer getGamer()
  {
    return gamer;
  }

  @Override public String validateGame(String title, String genre, String releaseYear,
      String developer)
  {
    ArrayList<String> errors = new ArrayList<>();
    if (title == null || title.isBlank() || title.trim().length() > Game.MAX_TITLE_LENGTH)
    {
      errors.add("Title is required and can have at most " + Game.MAX_TITLE_LENGTH + " characters");
    }
    if (!isGenre(genre))
    {
      errors.add("Genre must be one of: " + String.join(", ", Game.GENRES));
    }
    int year = parseYear(releaseYear);
    if (year < Game.MIN_RELEASE_YEAR || year > LocalDate.now().getYear())
    {
      errors.add("Release year must be 4 digits from " + Game.MIN_RELEASE_YEAR + " to "
          + LocalDate.now().getYear());
    }
    if (developer != null && developer.length() > Game.MAX_DEVELOPER_LENGTH)
    {
      errors.add("Developer name cannot exceed " + Game.MAX_DEVELOPER_LENGTH + " characters");
    }
    return String.join("\n", errors);
  }

  @Override public Game addGame(String title, String genre, int releaseYear, String developer)
      throws PersistenceException
  {
    Game game = collection().addGame(title, genre, releaseYear, developer);
    saveData();
    return game;
  }

  @Override public void editGame(Game game, String title, String genre, int releaseYear, String developer) throws PersistenceException
  {
    collection().editGame(game, title, genre, releaseYear, developer);
    saveData();
  }

  @Override public void removeGame(Game game) throws PersistenceException
  {
    collection().removeGame(game);
    gamer.getProfile().removeProfileGame(game);
    saveData();
  }

  @Override public String validateActivity(String playtimeHours, GameStatus status, String notes)
  {
    ArrayList<String> errors = new ArrayList<>();
    double hours = -1;
    try
    {
      hours = Double.parseDouble(playtimeHours == null ? "" : playtimeHours.trim().replace(',', '.'));
    }
    catch (NumberFormatException e)
    {
      hours = -1;
    }
    if (hours < 0 || Double.isNaN(hours) || Double.isInfinite(hours))
    {
      errors.add("Playtime must be a number of 0 or more hours");
    }
    if (status == null)
    {
      errors.add("Choose a completion status");
    }
    if (notes != null && notes.trim().length() > Game.MAX_NOTES_LENGTH)
    {
      errors.add("Notes can have at most " + Game.MAX_NOTES_LENGTH + " characters");
    }
    return String.join("\n", errors);
  }

  @Override public void updateGameStatus(Game game, double playtimeHours, GameStatus status, String notes) throws PersistenceException
  {
    collection().updateGameStatus(game, playtimeHours, status, notes);
    saveData();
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

  @Override public String validateSearchText(String text)
  {
    if (text == null || text.isBlank() || text.trim().length() > Game.MAX_TITLE_LENGTH)
    {
      return "Search text must have 1 to " + Game.MAX_TITLE_LENGTH + " characters";
    }
    return "";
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

  @Override public void addToFavorites(Game game) throws PersistenceException
  {
    checkGameConflictInLists(game);
    collection().getListManager().addToFavorites(game);
    saveData();
  }

  @Override public void addToPlanned(Game game) throws PersistenceException
  {
    checkGameConflictInLists(game);
    collection().getListManager().addToPlanned(game);
    saveData();
  }

  @Override public void addToHidden(Game game) throws PersistenceException
  {
    checkGameConflictInLists(game);
    collection().getListManager().addToHidden(game);
    saveData();
  }

  @Override public void removeFromFavorites(Game game) throws PersistenceException
  {
    collection().getListManager().removeFromFavorites(game);
    saveData();
  }

  @Override public void removeFromPlanned(Game game) throws PersistenceException
  {
    collection().getListManager().removeFromPlanned(game);
    saveData();
  }

  @Override public void removeFromHidden(Game game) throws PersistenceException
  {
    collection().getListManager().removeFromHidden(game);
    saveData();
  }

  @Override public void moveBackToGameCollection(Game game) throws PersistenceException
  {
    collection().getListManager().moveBackToGameCollection(game);
    saveData();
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

  @Override public Friend addFriend(String name) throws PersistenceException
  {
    Friend friend = collection().addFriend(name);
    saveData();
    return friend;
  }

  @Override public void removeFriend(Friend friend) throws PersistenceException
  {
    collection().removeFriend(friend);
    saveData();
  }

  @Override public FriendList getAllFriends()
  {
    return collection().getAllFriends();
  }

  @Override public String validateSharedGame(Game game, String friendName)
  {
    ArrayList<String> errors = new ArrayList<>();
    if (game == null || !collection().getAllGames().contains(game))
    {
      errors.add("Choose a game from the collection");
    }
    if (friendName == null || friendName.isBlank()
        || friendName.trim().length() > Friend.MAX_NAME_LENGTH)
    {
      errors.add("Friend name is required and can have at most " + Friend.MAX_NAME_LENGTH
          + " characters");
    }
    else if (game != null)
    {
      Friend friend = collection().getAllFriends().getFriendByName(friendName.trim());
      if (friend != null && friend.getSharedGames().getAllSharedGames()
          .contains(new SharedGame(game)))
      {
        errors.add("This game is already shared with this friend");
      }
    }
    return String.join("\n", errors);
  }

  @Override public void addSharedGame(Game game, String friendName) throws PersistenceException
  {
    collection().addSharedGame(game, friendName);
    saveData();
  }

  @Override public Profile getProfile()
  {
    return gamer.getProfile();
  }

  @Override public GameList getProfileGames()
  {
    return gamer.getProfile().getProfileGames();
  }

  @Override public String validateProfile(String nickname, String description,
      ArrayList<Game> profileGames)
  {
    ArrayList<String> errors = new ArrayList<>();
    if (nickname == null || nickname.isBlank()
        || nickname.trim().length() > Profile.MAX_NICKNAME_LENGTH)
    {
      errors.add("Nickname is required and can have at most " + Profile.MAX_NICKNAME_LENGTH
          + " characters");
    }
    if (description != null && description.trim().length() > Profile.MAX_DESCRIPTION_LENGTH)
    {
      errors.add("Description can have at most " + Profile.MAX_DESCRIPTION_LENGTH + " characters");
    }
    if (profileGames != null && profileGames.size() > Profile.MAX_PROFILE_GAMES)
    {
      errors.add("Choose at most " + Profile.MAX_PROFILE_GAMES + " games for the profile");
    }
    return String.join("\n", errors);
  }

  @Override public void updateProfile(String nickname, String description, ArrayList<Game> profileGames)
      throws PersistenceException
  {
    if (profileGames == null || !validateProfile(nickname, description, profileGames).isEmpty())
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
    saveData();
  }

  private boolean isGenre(String genre)
  {
    if (genre == null)
    {
      return false;
    }
    for (String allowed : Game.GENRES)
    {
      if (allowed.equalsIgnoreCase(genre.trim()))
      {
        return true;
      }
    }
    return false;
  }

  private int parseYear(String releaseYear)
  {
    if (releaseYear == null || !releaseYear.trim().matches("\\d{4}"))
    {
      return -1;
    }
    return Integer.parseInt(releaseYear.trim());
  }

  private void checkGameConflictInLists(Game game)
  {
    if (isFavorite(game) || isPlanned(game) || isHidden(game))
    {
      throw new IllegalArgumentException("The game cannot be in more than one list simultaneously");
    }
  }
}
