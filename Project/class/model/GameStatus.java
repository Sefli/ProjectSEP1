package model;

import java.util.Objects;

public abstract class GameStatus
{
  private String name;
  private boolean completed;

  public GameStatus(String name, boolean completed)
  {
    if (name == null || name.isBlank())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.name = name;
    this.completed = completed;
  }

  public String getName()
  {
    return name;
  }

  public boolean isCompleted()
  {
    return completed;
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj) return true;
    if (!(obj instanceof GameStatus)) return false;
    GameStatus other = (GameStatus) obj;
    return name.equals(other.name) && completed == other.completed;
  }

  @Override public int hashCode()
  {
    return Objects.hash(name, completed);
  }

  @Override public String toString()
  {
    return name;
  }
}
