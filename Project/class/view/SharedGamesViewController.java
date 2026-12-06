package view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.util.StringConverter;
import model.Friend;
import model.Game;
import model.GameCollectionModel;
import model.SharedGame;
import utils.PersistenceException;

import java.util.ArrayList;

public class SharedGamesViewController
{
  @FXML private ListView<String> sharedGameList;
  @FXML private ComboBox<Game> gameChoice;
  @FXML private TextField friendNameField;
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

    gameChoice.setConverter(new StringConverter<Game>()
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
    reset();
  }

  public void reset()
  {
    errorLabel.setText("");
    friendNameField.clear();
    gameChoice.getItems().setAll(model.getAllGames().sortByTitle().getAllGames());
    gameChoice.setValue(null);
    refreshList();
  }

  public Region getRoot()
  {
    return root;
  }

  @FXML private void onAddSharedGame()
  {
    Game game = gameChoice.getValue();
    String friendName = friendNameField.getText();

    String error = model.validateSharedGame(game, friendName);
    if (!error.isEmpty())
    {
      errorLabel.setText(error);
      return;
    }
    String message = "";
    try
    {
      model.addSharedGame(game, friendName.trim());
    }
    catch (IllegalArgumentException | IllegalStateException e)
    {
      errorLabel.setText(e.getMessage());
      return;
    }
    catch (PersistenceException e)
    {
      message = "The data could not be saved";
    }
    friendNameField.clear();
    gameChoice.setValue(null);
    refreshList();
    errorLabel.setText(message);
  }

  @FXML private void onCancel()
  {
    viewHandler.openView("library");
  }

  private void refreshList()
  {
    ArrayList<String> rows = new ArrayList<>();
    for (Friend friend : model.getAllFriends().getAllFriends())
    {
      for (SharedGame sharedGame : friend.getSharedGames().getAllSharedGames())
      {
        rows.add(sharedGame.getGame().getTitle() + " - " + friend.getName());
      }
    }
    rows.sort(String.CASE_INSENSITIVE_ORDER);
    sharedGameList.getItems().setAll(rows);
  }
}
