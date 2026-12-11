package model;

public class ListManager
{
  private FavoriteList favorites;
  private PlannedList planned;
  private HiddenList hidden;

  public ListManager()
  {
    favorites = new FavoriteList();
    planned = new PlannedList();
    hidden = new HiddenList();
  }

  public FavoriteList getFavorites()
  {
    return favorites;
  }

  public PlannedList getPlanned()
  {
    return planned;
  }

  public HiddenList getHidden()
  {
    return hidden;
  }

  public void addToFavorites(Game game)
  {
    if (game == null)
    {
      throw new NullPointerException("Invalid input");
    }
    checkGameConflictInLists(game);
    favorites.addGame(game);
  }

  public void addToPlanned(Game game)
  {
    if (game == null)
    {
      throw new NullPointerException("Invalid input");
    }
    checkGameConflictInLists(game);
    planned.addGame(game);
  }

  public void addToHidden(Game game)
  {
    if (game == null)
    {
      throw new NullPointerException("Invalid input");
    }
    checkGameConflictInLists(game);
    hidden.addGame(game);
  }

  public void removeFromFavorites(Game game)
  {
    favorites.removeGame(game);
  }

  public void removeFromPlanned(Game game)
  {
    planned.removeGame(game);
  }

  public void removeFromHidden(Game game)
  {
    hidden.removeGame(game);
  }

  public void moveBackToGameCollection(Game game)
  {
    favorites.removeGame(game);
    planned.removeGame(game);
    hidden.removeGame(game);
  }

  public boolean isFavorite(Game game)
  {
    return favorites.contains(game);
  }

  public boolean isPlanned(Game game)
  {
    return planned.contains(game);
  }

  public boolean isHidden(Game game)
  {
    return hidden.contains(game);
  }

  public GameList getVisibleGames(GameList allGames)
  {
    GameList visibleGames = new GameList();
    for (Game game : allGames.getAllGames())
    {
      if (!hidden.contains(game))
      {
        visibleGames.addGame(game);
      }
    }
    return visibleGames;
  }

  private void checkGameConflictInLists(Game game)
  {
    if (isFavorite(game) || isPlanned(game) || isHidden(game))
    {
      throw new IllegalArgumentException("The game cannot be in more than one list simultaneously");
    }
  }
}
