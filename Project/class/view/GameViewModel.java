package view;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import model.Game;

public class GameViewModel
{
  private Game game;
  private StringProperty title;
  private StringProperty genre;
  private IntegerProperty releaseYear;
  private StringProperty status;
  private DoubleProperty playtimeHours;
  private StringProperty dateAdded;

  public GameViewModel(Game game)
  {
    this.game = game;
    this.title = new SimpleStringProperty(game.getTitle());
    this.genre = new SimpleStringProperty(game.getGenre());
    this.releaseYear = new SimpleIntegerProperty(
        game.getReleaseDate() == null ? 0 : game.getReleaseDate().getYear());
    this.status = new SimpleStringProperty(
        game.getStatus() == null ? "" : game.getStatus().getName());
    this.playtimeHours = new SimpleDoubleProperty(game.getPlaytimeHours());
    this.dateAdded = new SimpleStringProperty(
        game.getDateAdded() == null ? "" : game.getDateAdded().toString());
  }

  public Game getGame()
  {
    return game;
  }

  public StringProperty getTitleProperty()
  {
    return title;
  }

  public StringProperty getGenreProperty()
  {
    return genre;
  }

  public IntegerProperty getReleaseYearProperty()
  {
    return releaseYear;
  }

  public StringProperty getStatusProperty()
  {
    return status;
  }

  public DoubleProperty getPlaytimeHoursProperty()
  {
    return playtimeHours;
  }

  public StringProperty getDateAddedProperty()
  {
    return dateAdded;
  }
}
