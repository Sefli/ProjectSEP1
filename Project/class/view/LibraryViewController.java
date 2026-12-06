package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import model.Game;
import model.GameCollectionModel;

public class LibraryViewController
{
  @FXML private TableView<GameViewModel> gameTable;
  @FXML private TableColumn<GameViewModel, String> titleColumn;
  @FXML private TableColumn<GameViewModel, String> genreColumn;
  @FXML private TableColumn<GameViewModel, Number> releaseYearColumn;
  @FXML private TableColumn<GameViewModel, String> dateAddedColumn;
  @FXML private TextField searchField;
  @FXML private ComboBox<String> genreFilterBox;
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
    dateAddedColumn.setCellValueFactory(
        cellData -> cellData.getValue().getDateAddedProperty());
    gameTable.setItems(gameListViewModel.getList());
    genreFilterBox.getItems().addAll(Game.GENRES);

    reset();
    errorLabel.setText(model.getLoadMessage());
  }

  public void reset()
  {
    searchField.clear();
    genreFilterBox.setValue(null);
    errorLabel.setText("");
    gameListViewModel.update(model.getVisibleGames());
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML private void onSearch()
  {
    String text = searchField.getText();
    String error = model.validateSearchText(text);
    if (!error.isEmpty())
    {
      errorLabel.setText(error);
      return;
    }
    errorLabel.setText("");
    genreFilterBox.setValue(null);
    gameListViewModel.update(model.searchByTitle(text.trim()));
  }

  @FXML private void onFilterByGenre()
  {
    String genre = genreFilterBox.getValue();
    if (genre == null)
    {
      return;
    }
    errorLabel.setText("");
    searchField.clear();
    gameListViewModel.update(model.searchByGenre(genre));
  }

  @FXML private void onShowAll()
  {
    reset();
  }

  @FXML private void onRecentlyAdded()
  {
    searchField.clear();
    genreFilterBox.setValue(null);
    errorLabel.setText("");
    gameListViewModel.update(model.getRecentlyAdded());
  }

  @FXML private void onGameSelected(MouseEvent event)
  {
    GameViewModel selected = gameTable.getSelectionModel().getSelectedItem();
    if (selected == null || event.getClickCount() < 2)
    {
      return;
    }
    viewState.setSelectedGame(selected.getGame());
    viewHandler.openView("manageGame");
  }

  @FXML private void onAddGame()
  {
    viewState.clear();
    viewHandler.openView("manageGame");
  }

  @FXML private void onOpenLists()
  {
    viewHandler.openView("organizeLists");
  }

  @FXML private void onOpenActivity()
  {
    viewHandler.openView("trackActivity");
  }

  @FXML private void onOpenSharedGames()
  {
    viewHandler.openView("sharedGames");
  }

  @FXML private void onOpenProfile()
  {
    viewHandler.openView("profile");
  }
}
