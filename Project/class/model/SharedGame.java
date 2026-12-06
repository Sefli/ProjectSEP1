package model;

public class SharedGame
{
  private Game game;

  public SharedGame(Game game)
  {
    if (game == null)
    {
      throw new NullPointerException("Invalid input");
    }
    this.game = game;
  }

  public Game getGame()
  {
    return game;
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj) return true;
    if (!(obj instanceof SharedGame)) return false;
    SharedGame other = (SharedGame) obj;
    return this.game.equals(other.game);
  }

  @Override public int hashCode()
  {
    return game.hashCode();
  }

  @Override public String toString()
  {
    return game.getTitle();
  }
}
