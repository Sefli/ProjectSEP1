package model;

public class Gamer
{
  private Profile profile;
  private GameCollection gameCollection;

  public Gamer()
  {
    profile = new Profile();
    gameCollection = new GameCollection();
  }

  public Profile getProfile()
  {
    return profile;
  }

  public GameCollection getGameCollection()
  {
    return gameCollection;
  }
}
