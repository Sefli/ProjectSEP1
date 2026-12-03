package model;

public class GameCollection
{
  private static final int RECENTLY_ADDED_COUNT = 10;

  private GameList allGames;
  private ListManager listManager;
  private FriendList allFriends;

  public GameCollection()
  {
    this.allGames = new GameList();
    this.listManager = new ListManager();
    this.allFriends = new FriendList();
  }

  public Game addGame(String title, String genre, Date releaseDate)
  {
    Game game = new Game(title, genre, releaseDate);
    allGames.addGame(game);
    return game;
  }

  public void editGame(Game game, String title, String genre, Date releaseDate)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    Game editedGame = new Game(title, genre, releaseDate);
    for (Game other : allGames.getAllGames())
    {
      if (other != game && other.equals(editedGame))
      {
        throw new IllegalArgumentException("This game is already in the collection");
      }
    }
    game.setTitle(title);
    game.setGenre(genre);
    game.setReleaseDate(releaseDate);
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
        || playtimeHours < 0 || status == null)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    game.setPlaytimeHours(playtimeHours);
    game.setStatus(status);
    game.setNotes(notes);
  }

  public GameList searchByTitle(String title)
  {
    return listManager.getVisibleGames(allGames).searchByTitle(title);
  }

  public GameList searchByGenre(String genre)
  {
    return listManager.getVisibleGames(allGames).searchByGenre(genre);
  }

  public GameList getRecentlyAdded()
  {
    return listManager.getVisibleGames(allGames).getRecentlyAdded(RECENTLY_ADDED_COUNT);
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

  public void addSharedGame(Friend friend, Game game)
  {
    if (game == null || !allGames.contains(game))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    if (friend == null || !allFriends.getAllFriends().contains(friend))
    {
      throw new IllegalArgumentException("Invalid input");
    }
  }

  public FriendList getAllFriends()
  {
    return allFriends;
  }
}
