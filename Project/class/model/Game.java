package model;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public class Game
{
  public static final int MIN_RELEASE_YEAR = 1970;
  public static final int MAX_TITLE_LENGTH = 100;
  public static final int MAX_NOTES_LENGTH = 1000;
  public static final int MAX_DEVELOPER_LENGTH = 100;

  public static final String[] GENRES = {"Action", "Adventure", "RPG", "Shooter", "Strategy",
      "Simulation", "Sports", "Racing", "Puzzle", "Other"};

  private int id;
  private String title;
  private String genre;
  private int releaseYear;
  private String developer;
  private String notes;
  private double playtimeHours;

  private GameStatus status;

  private Date dateAdded;

  public Game(int id, String title, String genre, int releaseYear, String developer)
  {
    if (id < 1)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.id = id;
    setTitle(title);
    setGenre(genre);
    setReleaseYear(releaseYear);
    setDeveloper(developer);

    this.notes = "";
    this.playtimeHours = 0;
    this.status = new NotStartedStatus();
    this.dateAdded = Date.today();
  }

  public int getId()
  {
    return id;
  }

  public String getTitle()
  {
    return title;
  }

  public void setTitle (String title)
  {
    if (title == null || title.isBlank() || title.trim().length() > MAX_TITLE_LENGTH)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.title = title.trim();
  }

  public String getGenre()
  {
    return genre;
  }

  public void setGenre(String genre)
  {
    if (genre == null || genre.isBlank())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    for (String allowed_genre : GENRES)
    {
      if (allowed_genre.equalsIgnoreCase(genre.trim()))
      {
        this.genre = allowed_genre;
        return;
      }
    }
    throw new IllegalArgumentException("Invalid input");
  }

  public int getReleaseYear()
  {
    return releaseYear;
  }

  public void setReleaseYear(int releaseYear)
  {
    if (releaseYear < MIN_RELEASE_YEAR || releaseYear > LocalDate.now().getYear())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.releaseYear = releaseYear;
  }

  public String getDeveloper()
  {
    return developer;
  }

  public void setDeveloper(String developer)
  {
    this.developer = developer ==  null ? "" : developer.trim();
  }

  public String getNotes()
  {
    return notes;
  }

  public void setNotes(String notes)
  {
    String text = notes == null ? "" : notes.trim();
    if (text.length() > MAX_NOTES_LENGTH)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.notes = text;
  }

  public double getPlaytimeHours()
  {
    return playtimeHours;
  }

  public void setPlaytimeHours(double playtimeHours)
  {
    if (playtimeHours < 0 || Double.isNaN(playtimeHours) || Double.isInfinite(playtimeHours))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.playtimeHours = playtimeHours;
  }

  public GameStatus getStatus()
  {
    return status;
  }

  public void setStatus(GameStatus status)
  {
    if (status == null)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.status = status;
  }

  public Date getDateAdded()
  {
    return dateAdded.copy();
  }

  public boolean isCompleted()
  {
    return status.isCompleted();
  }

  public Game copy()
  {
    Game copy = new Game(this.id, this.title, this.genre, this.releaseYear, this.developer);
    copy.notes = this.notes;
    copy.playtimeHours = this.playtimeHours;
    copy.status = this.status;
    copy.dateAdded = this.dateAdded.copy();
    return copy;
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj) return true;
    if (!(obj instanceof Game)) return false;
    Game other = (Game) obj;
    return id == other.id;
  }

  @Override public int hashCode()
  {
    return Objects.hash(id);
  }

  @Override public String toString()
  {
    return title + ": (" + genre + ", developer - " + developer + " released "
        + releaseYear + "), " + status + ", " + playtimeHours + " hours";
  }
}
