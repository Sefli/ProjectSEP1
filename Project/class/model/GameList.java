package model;

import java.util.ArrayList;
import java.util.Collections;

public class GameList
{
  private ArrayList<Game> games;

  public GameList()
  {
    games = new ArrayList<>();
  }

  public void addGame(Game game)
  {
    if (game == null)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    if (contains(game))
    {
      throw new IllegalArgumentException("Game already exists");
    }
    games.add(game);
  }

  public void removeGame(Game game)
  {
    if (game == null)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    games.remove(game);
  }

  public Game getGame(int index)
  {
    if (index < 0 || index >= games.size())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    return games.get(index);
  }

  public Game getGameByName(String title)
  {
    if (title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    for (Game game : games)
    {
      if (game.getTitle().equalsIgnoreCase(title))
      {
        return game;
      }
    }
    return null;
  }

  public ArrayList<Game> getAllGames()
  {
    return new ArrayList<>(games);
  }

  public int size()
  {
    return games.size();
  }

  public boolean contains(Game game)
  {
    return games.contains(game);
  }

  public GameList searchByTitle(String title)
  {
    GameList result = new GameList();
    String text_title = title == null ? "" : title.trim().toLowerCase();
    if (text_title.isEmpty())
    {
      for (Game game : games)
      {
        result.addGame(game);
      }
      return result;
    }

    for (Game game : games)
    {
      if (game.getTitle().toLowerCase().contains(text_title))
      {
        result.addGame(game);
      }
    }
    return result;
  }

  public GameList searchByGenre(String genre)
  {
    GameList result = new GameList();
    String text_genre = genre == null ? "" : genre.trim().toLowerCase();
    for (Game game : games)
    {
      if (text_genre.isEmpty() || game.getGenre().equalsIgnoreCase(text_genre))
      {
        result.addGame(game);
      }
    }
    return result;
  }

  public GameList sortByTitle()
  {
    ArrayList<Game> sorted_list = new ArrayList<>(games);
    sorted_list.sort((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));

    GameList result = new GameList();
    for (Game game : sorted_list)
    {
      result.addGame(game);
    }
    return result;
  }

  public GameList getRecentlyAdded()
  {
    ArrayList<Game> sorted_list = new ArrayList<>(games);
    Collections.reverse(sorted_list);

    sorted_list.sort((a, b) -> {
      Date first_date = a.getDateAdded();
      Date second_date = b.getDateAdded();

      if (first_date.isBefore(second_date))
      {
        return 1;
      }
      if (second_date.isBefore(first_date))
      {
        return -1;
      }
      return 0;
    });

    GameList result = new GameList();
    for (Game game : sorted_list)
    {
      result.addGame(game);
    }
    return result;
  }

  public int getTotalGames()
  {
    return games.size();
  }

  public int getCompletedGamesCount()
  {
    int count = 0;
    for (Game game : games)
    {
      if (game.isCompleted()) count++;
    }
    return count;
  }

  public double getCompletionPercentage()
  {
    if (games.isEmpty()) return 0;
    return getCompletedGamesCount() * 100.0 / getTotalGames();
  }

  public double getAveragePlaytime()
  {
    if (games.isEmpty()) return 0;
    double sum = 0;
    for (Game game : games)
    {
      sum += game.getPlaytimeHours();
    }
    return sum / getTotalGames();
  }

  @Override public String toString()
  {
    StringBuilder result = new StringBuilder();
    for (Game game : games)
    {
      result.append(game).append("\n");
    }
    return result.toString();
  }
}
