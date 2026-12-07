package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import model.GameCollectionModel;

public class RecentlyAddedViewController
{
  @FXML private TableView<GameViewModel> gameTable;
  @FXML private TableColumn<GameViewModel, String> titleColumn;
  @FXML private TableColumn<GameViewModel, String> genreColumn;
  @FXML private TableColumn<GameViewModel, Number> releaseYearColumn;
  @FXML private TableColumn<GameViewModel, String> dateAddedColumn;
  @FXML private Label summaryLabel;
  @FXML private Label emptyLabel;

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

    titleColumn.setCellValueFactory(cell -> cell.getValue().getTitleProperty());
    genreColumn.setCellValueFactory(cell -> cell.getValue().getGenreProperty());
    releaseYearColumn.setCellValueFactory(cell -> cell.getValue().getReleaseYearProperty());
    dateAddedColumn.setCellValueFactory(cell -> cell.getValue().getDateAddedProperty());
    gameTable.setItems(gameListViewModel.getList());
    reset();
  }

  public void reset()
  {
    gameListViewModel.update(model.getRecentlyAdded());
    int count = gameListViewModel.getList().size();
    summaryLabel.setText(count + (count == 1 ? " game in your collection" : " games in your collection"));
    emptyLabel.setVisible(count == 0);
    emptyLabel.setManaged(count == 0);
  }

  public Region getRoot()
  {
    return root;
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

  @FXML private void onOpenLibrary()
  {
    viewHandler.openView("library");
  }

  @FXML private void onOpenRecentlyAdded()
  {
    reset();
  }

  @FXML private void onOpenAddGame()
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

  @FXML private void onOpenProfile()
  {
    viewHandler.openView("profile");
  }

  @FXML private void onOpenSharedGames()
  {
    viewHandler.openView("sharedGames");
  }
}
