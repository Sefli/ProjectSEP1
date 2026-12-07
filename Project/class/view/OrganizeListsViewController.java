package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Region;
import javafx.util.StringConverter;
import model.Game;
import model.GameCollectionModel;
import model.GameList;
import utils.PersistenceException;

import java.util.Optional;

public class OrganizeListsViewController
{
  private static final String FAVORITES = "Favorites";
  private static final String PLANNED = "Planned";
  private static final String HIDDEN = "Hidden";
  private static final String SAVE_ERROR = "The data could not be saved";

  @FXML private ComboBox<String> listChoice;
  @FXML private TableView<GameViewModel> gameTable;
  @FXML private TableColumn<GameViewModel, String> titleColumn;
  @FXML private TableColumn<GameViewModel, String> genreColumn;
  @FXML private TableColumn<GameViewModel, Number> releaseYearColumn;
  @FXML private ComboBox<Game> addGameChoice;
  @FXML private ComboBox<String> moveToChoice;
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
    genreColumn.setCellValueFactory(
        cellData -> cellData.getValue().getGenreProperty());
    releaseYearColumn.setCellValueFactory(
        cellData -> cellData.getValue().getReleaseYearProperty());
    gameTable.setItems(gameListViewModel.getList());
    gameTable.getSelectionModel().selectedItemProperty()
        .addListener((obs, oldValue, newValue) -> updateMoveToChoice());

    addGameChoice.setConverter(new StringConverter<Game>()
    {
      @Override public String toString(Game game)
      {
        return game == null ? "" : game.getTitle();
      }

      @Override public Game fromString(String text)
      {
        return null;
      }
    });

    listChoice.getItems().addAll(FAVORITES, PLANNED, HIDDEN);
    listChoice.setValue(FAVORITES);
    listChoice.valueProperty().addListener((obs, oldValue, newValue) -> onListSelected());
    reset();
  }

  public void reset()
  {
    errorLabel.setText("");
    refresh();
  }

  public Region getRoot()
  {
    return root;
  }

  private void onListSelected()
  {
    errorLabel.setText("");
    refresh();
  }

  @FXML private void onAddToList()
  {
    Game game = addGameChoice.getValue();
    if (game == null)
    {
      errorLabel.setText("Choose a game to add");
      return;
    }
    String list = listChoice.getValue();
    if (list.equals(HIDDEN) && !confirmHide(game))
    {
      return;
    }
    try
    {
      addTo(list, game);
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
    refresh();
  }

  @FXML private void onMoveTo()
  {
    Game game = getSelectedGame();
    String target = moveToChoice.getValue();
    if (game == null || target == null)
    {
      errorLabel.setText("Choose a game in the table and a list to move it to");
      return;
    }
    if (target.equals(HIDDEN) && !confirmHide(game))
    {
      return;
    }
    try
    {
      removeFrom(listChoice.getValue(), game);
      addTo(target, game);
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
    refresh();
  }

  @FXML private void onRemoveFromList()
  {
    Game game = getSelectedGame();
    if (game == null)
    {
      errorLabel.setText("Choose a game in the table");
      return;
    }
    try
    {
      removeFrom(listChoice.getValue(), game);
      errorLabel.setText("");
    }
    catch (PersistenceException e)
    {
      errorLabel.setText(SAVE_ERROR);
    }
    refresh();
  }

  @FXML private void onCancel()
  {
    viewHandler.openView("library");
  }

  private void refresh()
  {
    GameList games = getList(listChoice.getValue());
    gameListViewModel.update(games.sortByTitle());

    addGameChoice.getItems().clear();
    for (Game game : model.getAllGames().sortByTitle().getAllGames())
    {
      if (!games.contains(game))
      {
        addGameChoice.getItems().add(game);
      }
    }
    addGameChoice.setValue(null);
    updateMoveToChoice();
  }

  private void updateMoveToChoice()
  {
    moveToChoice.getItems().clear();
    Game game = getSelectedGame();
    if (game == null)
    {
      return;
    }
    for (String list : new String[] {FAVORITES, PLANNED, HIDDEN})
    {
      if (!getList(list).contains(game))
      {
        moveToChoice.getItems().add(list);
      }
    }
  }

  private Game getSelectedGame()
  {
    GameViewModel selected = gameTable.getSelectionModel().getSelectedItem();
    return selected == null ? null : selected.getGame();
  }

  private GameList getList(String list)
  {
    switch (list)
    {
      case PLANNED:
        return model.getPlanned();
      case HIDDEN:
        return model.getHidden();
      default:
        return model.getFavorites();
    }
  }

  private void addTo(String list, Game game) throws PersistenceException
  {
    switch (list)
    {
      case PLANNED:
        model.addToPlanned(game);
        break;
      case HIDDEN:
        model.addToHidden(game);
        break;
      default:
        model.addToFavorites(game);
    }
  }

  private void removeFrom(String list, Game game) throws PersistenceException
  {
    switch (list)
    {
      case PLANNED:
        model.removeFromPlanned(game);
        break;
      case HIDDEN:
        model.removeFromHidden(game);
        break;
      default:
        model.removeFromFavorites(game);
    }
  }

  private boolean confirmHide(Game game)
  {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Hide \"" + game.getTitle()
        + "\"? It stays in the collection but is not shown in the game list.",
        ButtonType.OK, ButtonType.CANCEL);
    alert.setTitle("Confirm");
    alert.setHeaderText(null);
    Optional<ButtonType> result = alert.showAndWait();
    return result.isPresent() && result.get() == ButtonType.OK;
  }
}
