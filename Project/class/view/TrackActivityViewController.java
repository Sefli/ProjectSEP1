package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import model.CompletedStatus;
import model.Game;
import model.GameCollectionModel;
import model.GameStatus;
import model.InProgressStatus;
import model.NotStartedStatus;
import utils.PersistenceException;

import java.util.Locale;

public class TrackActivityViewController
{
  @FXML private TableView<GameViewModel> gameTable;
  @FXML private TableColumn<GameViewModel, String> titleColumn;
  @FXML private TableColumn<GameViewModel, String> statusColumn;
  @FXML private TextField playtimeField;
  @FXML private ComboBox<GameStatus> statusChoice;
  @FXML private TextArea notesArea;
  @FXML private Label statisticsLabel;
  @FXML private Label errorLabel;

  private ViewHandler viewHandler;
  private GameCollectionModel model;
  private ViewState viewState;
  private Region root;
  private GameListViewModel gameListViewModel;

  public void init(ViewHandler viewHandler, GameCollectionModel model,
      ViewState viewState, Region root)
  {
    this.viewHandler = viewHandler;
    this.model = model;
    this.viewState = viewState;
    this.root = root;
    this.gameListViewModel = new GameListViewModel();

    titleColumn.setCellValueFactory(
        cellData -> cellData.getValue().getTitleProperty());
    statusColumn.setCellValueFactory(
        cellData -> cellData.getValue().getStatusProperty());
    gameTable.setItems(gameListViewModel.getList());
    gameTable.getSelectionModel().selectedItemProperty()
        .addListener((obs, oldValue, newValue) -> onGameSelected());

    statusChoice.getItems().addAll(new NotStartedStatus(), new InProgressStatus(),
        new CompletedStatus());
    reset();
  }

  public void reset()
  {
    errorLabel.setText("");
    gameListViewModel.update(model.getAllGames().sortByTitle());
    gameTable.getSelectionModel().clearSelection();
    clearFields();
    onShowStatistics();
  }

  public Region getRoot()
  {
    return root;
  }

  private void onGameSelected()
  {
    errorLabel.setText("");
    Game game = getSelectedGame();
    if (game == null)
    {
      clearFields();
      return;
    }
    playtimeField.setText(String.valueOf(game.getPlaytimeHours()));
    statusChoice.setValue(game.getStatus());
    notesArea.setText(game.getNotes());
  }

  @FXML private void onSave()
  {
    Game game = getSelectedGame();
    if (game == null)
    {
      errorLabel.setText("Choose a game in the table");
      return;
    }
    String playtime = playtimeField.getText();
    GameStatus status = statusChoice.getValue();
    String notes = notesArea.getText();

    String error = model.validateActivity(playtime, status, notes);
    if (!error.isEmpty())
    {
      errorLabel.setText(error);
      return;
    }
    String message = "";
    try
    {
      model.updateGameStatus(game,
          Double.parseDouble(playtime.trim().replace(',', '.')), status, notes);
    }
    catch (IllegalArgumentException e)
    {
      errorLabel.setText(e.getMessage());
      return;
    }
    catch (PersistenceException e)
    {
      message = "The data could not be saved";
    }
    gameListViewModel.update(model.getAllGames().sortByTitle());
    selectGame(game);
    onShowStatistics();
    errorLabel.setText(message);
  }

  @FXML private void onShowStatistics()
  {
    statisticsLabel.setText(String.format(Locale.US,
        "Total games: %d%nFavorite games: %d%nCompleted games: %d (%.1f %%)%nAverage playtime: %.1f hours",
        model.getTotalGames(), model.getFavoriteGamesCount(), model.getCompletedGamesCount(),
        model.getCompletionPercentage(), model.getAveragePlaytime()));
  }

  @FXML private void onCancel()
  {
    viewHandler.openView("library");
  }

  private Game getSelectedGame()
  {
    GameViewModel selected = gameTable.getSelectionModel().getSelectedItem();
    return selected == null ? null : selected.getGame();
  }

  private void selectGame(Game game)
  {
    for (GameViewModel viewModel : gameTable.getItems())
    {
      if (viewModel.getGame().equals(game))
      {
        gameTable.getSelectionModel().select(viewModel);
        return;
      }
    }
  }

  private void clearFields()
  {
    playtimeField.clear();
    statusChoice.setValue(null);
    notesArea.clear();
  }
}
