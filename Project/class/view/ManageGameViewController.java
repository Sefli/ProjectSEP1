package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import model.Game;
import model.GameCollectionModel;
import utils.PersistenceException;

import java.util.ArrayList;
import java.util.Optional;

public class ManageGameViewController
{
  private static final String SAVE_ERROR = "The data could not be saved";

  @FXML private Label headerLabel;
  @FXML private TextField titleField;
  @FXML private ComboBox<String> genreBox;
  @FXML private TextField releaseYearField;
  @FXML private TextField developerField;
  @FXML private Separator detailsSeparator;
  @FXML private Label detailsLabel;
  @FXML private HBox actionBox;
  @FXML private ToggleButton favoriteToggle;
  @FXML private Button hideButton;
  @FXML private Label errorLabel;

  private ViewHandler viewHandler;
  private GameCollectionModel model;
  private ViewState viewState;
  private Region root;

  public void init(ViewHandler viewHandler, GameCollectionModel model,
      ViewState viewState, Region root)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.viewState = viewState;
    this.root = root;
    genreBox.getItems().addAll(Game.GENRES);
    reset();
  }

  public void reset()
  {
    errorLabel.setText("");
    Game game = viewState.getSelectedGame();
    boolean details = game != null;

    headerLabel.setText(details ? "Game Details" : "Add a Game");
    detailsSeparator.setVisible(details);
    detailsLabel.setVisible(details);
    actionBox.setVisible(details);

    if (details)
    {
      titleField.setText(game.getTitle());
      genreBox.setValue(game.getGenre());
      releaseYearField.setText(String.valueOf(game.getReleaseYear()));
      developerField.setText(game.getDeveloper());
      showDetails(game);
    }
    else
    {
      titleField.clear();
      genreBox.setValue(null);
      releaseYearField.clear();
      developerField.clear();
      detailsLabel.setText("");
    }
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML private void onSave()
  {
    String title = titleField.getText();
    String genre = genreBox.getValue();
    String year = releaseYearField.getText();
    String developer = developerField.getText();

    String error = model.validateGame(title, genre, year, developer);
    if (!error.isEmpty())
    {
      errorLabel.setText(error);
      return;
    }

    Game game = viewState.getSelectedGame();
    try
    {
      if (game == null)
      {
        model.addGame(title.trim(), genre, Integer.parseInt(year.trim()), developer);
        viewState.clear();
        viewHandler.openView("library");
      }
      else
      {
        model.editGame(game, title.trim(), genre, Integer.parseInt(year.trim()), developer);
        errorLabel.setText("");
        showDetails(game);
        detailsLabel.setText("Changes saved\n\n" + detailsLabel.getText());
      }
    }
    catch (IllegalArgumentException e)
    {
      errorLabel.setText(e.getMessage());
    }
    catch (PersistenceException e)
    {
      errorLabel.setText(SAVE_ERROR);
    }
  }

  @FXML private void onRemove()
  {
    Game game = viewState.getSelectedGame();
    if (game == null || !confirm("Remove \"" + game.getTitle()
        + "\" from the collection? It is also taken off the profile and the shared games."))
    {
      return;
    }
    try
    {
      model.removeGame(game);
    }
    catch (PersistenceException e)
    {
      errorLabel.setText(SAVE_ERROR);
      return;
    }
    viewState.clear();
    viewHandler.openView("library");
  }

  @FXML private void onToggleFavorite()
  {
    Game game = viewState.getSelectedGame();
    if (game == null)
    {
      return;
    }
    try
    {
      if (favoriteToggle.isSelected())
      {
        model.addToFavorites(game);
      }
      else
      {
        model.removeFromFavorites(game);
      }
      errorLabel.setText("");
    }
    catch (IllegalArgumentException e)
    {
      errorLabel.setText(e.getMessage());
    }
    catch (PersistenceException e)
    {
      errorLabel.setText(SAVE_ERROR);
    }
    showDetails(game);
  }

  @FXML private void onHide()
  {
    Game game = viewState.getSelectedGame();
    if (game == null || !confirm("Hide \"" + game.getTitle()
        + "\"? It stays in the collection but is not shown in the game list."))
    {
      return;
    }
    try
    {
      model.addToHidden(game);
    }
    catch (IllegalArgumentException e)
    {
      errorLabel.setText(e.getMessage());
      return;
    }
    catch (PersistenceException e)
    {
      errorLabel.setText(SAVE_ERROR);
      return;
    }
    viewState.clear();
    viewHandler.openView("library");
  }

  @FXML private void onCancel()
  {
    viewState.clear();
    viewHandler.openView("library");
  }

  private void showDetails(Game game)
  {
    favoriteToggle.setSelected(model.isFavorite(game));
    hideButton.setDisable(model.isHidden(game));

    ArrayList<String> lists = new ArrayList<>();
    if (model.isFavorite(game)) lists.add("Favorites");
    if (model.isPlanned(game)) lists.add("Planned");
    if (model.isHidden(game)) lists.add("Hidden");

    detailsLabel.setText("Developer: " + (game.getDeveloper().isEmpty() ? "-" : game.getDeveloper())
        + "\nDate added: " + game.getDateAdded()
        + "\nPlaytime: " + game.getPlaytimeHours() + " hours"
        + "\nStatus: " + game.getStatus()
        + "\nNotes: " + (game.getNotes().isEmpty() ? "-" : game.getNotes())
        + "\nLists: " + (lists.isEmpty() ? "-" : String.join(", ", lists)));
  }

  private boolean confirm(String text)
  {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, text, ButtonType.OK, ButtonType.CANCEL);
    alert.setTitle("Confirm");
    alert.setHeaderText(null);
    Optional<ButtonType> result = alert.showAndWait();
    return result.isPresent() && result.get() == ButtonType.OK;
  }
}
