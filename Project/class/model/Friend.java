package model;

public class Friend
{
  public static final int MAX_NAME_LENGTH = 50;

  private String name;

  private SharedGameList allSharedGames;

  public Friend(String name)
  {
    setName(name);
    this.allSharedGames = new SharedGameList();
  }

  public String getName()
  {
    return name;
  }

  public void setName(String name)
  {
    if (name == null || name.isBlank() || name.trim().length() > MAX_NAME_LENGTH)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.name = name.trim();
  }

  public SharedGameList getSharedGames()
  {
    return allSharedGames;
  }

  public void addSharedGame(Game game)
  {
    allSharedGames.addSharedGame(new SharedGame(game));
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj) return true;
    if (!(obj instanceof Friend)) return false;
    Friend other = (Friend) obj;
    return name.equalsIgnoreCase(other.name);
  }

  @Override public int hashCode()
  {
    return name.toLowerCase().hashCode();
  }

  @Override public String toString()
  {
    return name;
  }
}
