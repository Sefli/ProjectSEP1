package model;

public class GameCollection
{
  private int nextId;

  private GameList allGames;
  private ListManager listManager;
  private FriendList allFriends;

  public GameCollection()
  {
    this.nextId = 1;
    this.allGames = new GameList();
    this.listManager = new ListManager();
    this.allFriends = new FriendList();
  }

  public Game addGame(String title, String genre, int releaseYear, String developer)
  {
    int id = getFreeId();
    Game game = new Game(id, title, genre, releaseYear, developer);
    if (findSameDetails(game, null) != null)
    {
      throw new IllegalArgumentException("This game is already in the collection");
    }
    allGames.addGame(game);
    nextId = id + 1;
    return game;
  }

  public void editGame(Game game, String title, String genre, int releaseYear, String developer)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    Game editedGame = new Game(game.getId(), title, genre, releaseYear, developer);
    if (findSameDetails(editedGame, game) != null)
    {
      throw new IllegalArgumentException("This game is already in the collection");
    }
    game.setTitle(title);
    game.setGenre(genre);
    game.setReleaseYear(releaseYear);
    game.setDeveloper(developer);
  }

  public void removeGame(Game game)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    listManager.moveBackToGameCollection(game);
    for (Friend friend : allFriends.getAllFriends())
    {
      friend.getSharedGames().removeSharedGame(new SharedGame(game));
    }
    allGames.removeGame(game);
  }

  public void updateGameStatus(Game game, double playtimeHours, GameStatus status, String notes)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    if (Double.isNaN(playtimeHours) || Double.isInfinite(playtimeHours)
        || playtimeHours < 0 || status == null
        || (notes != null && notes.trim().length() > Game.MAX_NOTES_LENGTH))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    game.setPlaytimeHours(playtimeHours);
    game.setStatus(status);
    game.setNotes(notes);
  }

  public GameList searchByTitle(String title)
  {
    return listManager.getVisibleGames(allGames).searchByTitle(title).sortByTitle();
  }

  public GameList searchByGenre(String genre)
  {
    return listManager.getVisibleGames(allGames).searchByGenre(genre).sortByTitle();
  }

  public GameList getRecentlyAdded()
  {
    return listManager.getVisibleGames(allGames).getRecentlyAdded();
  }

  public GameList getAllGames()
  {
    return allGames;
  }

  public ListManager getListManager()
  {
    return listManager;
  }

  public Friend addFriend(String name)
  {
    Friend friend = new Friend(name);
    allFriends.addFriend(friend);
    return friend;
  }

  public void removeFriend(Friend friend)
  {
    allFriends.removeFriend(friend);
  }

  public void addSharedGame(Game game, String friendName)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    if (friendName == null || friendName.isBlank())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    Friend friend = allFriends.getFriendByName(friendName.trim());
    if (friend == null)
    {
      friend = new Friend(friendName);
      allFriends.addFriend(friend);
    }
    friend.addSharedGame(game);
  }

  public FriendList getAllFriends()
  {
    return allFriends;
  }

  private int getFreeId()
  {
    int id = nextId;
    for (Game game : allGames.getAllGames())
    {
      if (game.getId() >= id)
      {
        id = game.getId() + 1;
      }
    }
    return id;
  }

  private Game findSameDetails(Game newVersion, Game oldVersion)
  {
    for (Game other : allGames.getAllGames())
    {
      if (other != oldVersion && other.getTitle().equalsIgnoreCase(newVersion.getTitle())
          && other.getGenre().equalsIgnoreCase(newVersion.getGenre())
          && other.getReleaseYear() == newVersion.getReleaseYear()
          && other.getDeveloper().equalsIgnoreCase(newVersion.getDeveloper()))
      {
        return other;
      }
    }
    return null;
  }
}
