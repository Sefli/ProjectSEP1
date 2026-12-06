package view;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import model.GameCollectionModel;

public class LibraryViewController
{
  @FXML private TableView<GameViewModel> gameTable;
  @FXML private TableColumn<GameViewModel, String> titleColumn;
  @FXML private TableColumn<GameViewModel, String> genreColumn;
  @FXML private TableColumn<GameViewModel, Number> releaseYearColumn;
  @FXML private TextField searchField;

  private ViewHandler viewHandler;
  private GameCollectionModel model;
  private ViewState viewState;
  private Region root;
  private GameListViewModel gameListViewModel;

  public LibraryViewController()
  {
    // Called by FXMLLoader
  }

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
    reset();
  }

  public void reset()
  {
    searchField.clear();
    gameListViewModel.update(model.getVisibleGames());
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML private void onSearch()
  {
    String text = searchField.getText();
    if (text == null || text.isBlank())
    {
      gameListViewModel.update(model.getVisibleGames());
    }
    else
    {
      gameListViewModel.update(model.searchByTitle(text.trim()));
    }
  }
}
