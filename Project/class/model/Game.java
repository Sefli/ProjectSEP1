package model;

import java.util.Locale;
import java.util.Objects;

public class Game
{
  private String title;
  private String genre;
  private String notes;
  private double playtimeHours;

  private GameStatus status;

  private Date releaseDate;
  private Date dateAdded;

  public Game(String title, String genre, Date releaseDate)
  {
    setTitle(title);
    setGenre(genre);
    setReleaseDate(releaseDate);

    this.notes = "";
    this.playtimeHours = 0;
    this.status = new NotStartedStatus();
    this.dateAdded = Date.today();
  }

  public String getTitle()
  {
    return title;
  }

  public void setTitle (String title)
  {
    if (title == null || title.isBlank())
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
    this.genre = genre.trim();
  }

  public Date getReleaseDate()
  {
    return this.releaseDate.copy();
  }

  public void setReleaseDate(Date releaseDate)
  {
    if (releaseDate == null)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.releaseDate = releaseDate.copy();
  }

  public String getNotes()
  {
    return notes;
  }

  public void setNotes(String notes)
  {
    this.notes = notes == null ? "" : notes.trim();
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
    Game copy = new Game(this.title, this.genre, this.releaseDate);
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
    return title.equalsIgnoreCase(other.title) && genre.equalsIgnoreCase(other.genre)
        && releaseDate.equals(other.releaseDate);
  }

  @Override public int hashCode()
  {
    return Objects.hash(title.toLowerCase(), genre.toLowerCase(), releaseDate);
  }

  @Override public String toString()
  {
    return title + ": (" + genre + ", released " + releaseDate + "), " + status
        + ", " + playtimeHours + " hours";
  }
}
