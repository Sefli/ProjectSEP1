package model;

import java.util.ArrayList;

public class SharedGameList
{
  public ArrayList<SharedGame> sharedGames;

  public SharedGameList()
  {
    sharedGames = new ArrayList<>();
  }

  public void addSharedGame(SharedGame sharedGame)
  {
    if (sharedGames == null)
    {
      throw new NullPointerException("Invalid input");
    }
    if (sharedGames.contains(sharedGame))
    {
      throw new IllegalArgumentException("This game is already shared with this friend");
    }
    sharedGames.add(sharedGame);
  }

  public void removeSharedGame(SharedGame sharedGame)
  {
    if (sharedGames == null)
    {
      throw new NullPointerException("Invalid input");
    }
    sharedGames.remove(sharedGame);
  }

  public SharedGame getSharedGame(int index)
  {
    if (index < 0 || index >= sharedGames.size())
    {
      throw new IndexOutOfBoundsException("Invalid input");
    }
    return sharedGames.get(index);
  }

  public ArrayList<SharedGame> getAllSharedGames()
  {
    return new ArrayList<>(sharedGames);
  }

  public int size()
  {
    return sharedGames.size();
  }

  @Override public String toString()
  {
    StringBuilder result = new StringBuilder();
    for (SharedGame sharedGame : sharedGames)
    {
      result.append(sharedGame.toString()).append("\n");
    }
    return result.toString();
  }
}
