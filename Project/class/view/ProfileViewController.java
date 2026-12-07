package view;

import java.io.IOException;
import java.util.ArrayList;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.Game;
import model.GameCollectionModel;
import model.Profile;
import utils.PersistenceException;

public class ProfileViewController {
    private static final String SAVE_ERROR = "The profile could not be saved";

    @FXML private Label nicknameLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label featuredGamesHeading;
    @FXML private Label errorLabel;
    @FXML private ListView<Game> featuredGamesList;
    @FXML private ListView<Game> availableGamesList;
    @FXML private TextField nicknameField;
    @FXML private TextArea descriptionArea;
    @FXML private javafx.scene.layout.VBox profileDisplay;
    @FXML private javafx.scene.layout.VBox profileEditor;

    private ViewHandler viewHandler;
    private GameCollectionModel model;
    private ViewState viewState;
    private Region root;

    @FXML
    public void initialize() {
        featuredGamesList.setCellFactory(list -> new GameCell());
        availableGamesList.setCellFactory(list -> new GameCell());
        availableGamesList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    public void init(ViewHandler viewHandler, GameCollectionModel model,
        ViewState viewState, Region root)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        this.viewState = viewState;
        this.root = root;
        reset();
    }

    public void reset()
    {
        if (model == null)
        {
            return;
        }
        Profile profile = model.getProfile();
        nicknameLabel.setText(profile.getNickname());
        descriptionLabel.setText(profile.getDescription().isBlank()
            ? "No description added yet." : profile.getDescription());
        featuredGamesList.getItems().setAll(profile.getProfileGames().getAllGames());
        featuredGamesHeading.setText("Featured games (" + featuredGamesList.getItems().size()
            + "/" + Profile.MAX_PROFILE_GAMES + ")");
        nicknameField.setText(profile.getNickname());
        descriptionArea.setText(profile.getDescription());
        availableGamesList.getItems().setAll(model.getAllGames().getAllGames());
        errorLabel.setText("");
        showEditor(false);
    }

    public Region getRoot()
    {
        return root;
    }

    @FXML private void onStartEditing()
    {
        nicknameField.setText(model.getProfile().getNickname());
        descriptionArea.setText(model.getProfile().getDescription());
        availableGamesList.getSelectionModel().clearSelection();
        for (int i = 0; i < availableGamesList.getItems().size(); i++)
        {
            if (model.getProfileGames().contains(availableGamesList.getItems().get(i)))
            {
                availableGamesList.getSelectionModel().select(i);
            }
        }
        errorLabel.setText("");
        showEditor(true);
    }


    @FXML
    private void onSaveProfile() {
        String nickname = nicknameField.getText().trim();
        String description = descriptionArea.getText().trim();
        ArrayList<Game> selectedGames = new ArrayList<>(
            availableGamesList.getSelectionModel().getSelectedItems());
        String validationError = model.validateProfile(nickname, description, selectedGames);
        if (!validationError.isEmpty()) {
            errorLabel.setText(validationError);
            return;
        }
        try
        {
          model.updateProfile(nickname, description, selectedGames);
          reset();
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

    @FXML private void onCancelEditing()
    {
        reset();
    }

    @FXML private void onOpenLibrary()
    {
        viewHandler.openView("library");
    }

    @FXML private void onOpenRecentlyAdded()
    {
        viewHandler.openView("recentlyAdded");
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

    @FXML private void onOpenSharedGames()
    {
        viewHandler.openView("sharedGames");
    }

    private void showEditor(boolean editing)
    {
        profileDisplay.setVisible(!editing);
        profileDisplay.setManaged(!editing);
        profileEditor.setVisible(editing);
        profileEditor.setManaged(editing);
    }

    private static class GameCell extends ListCell<Game>
    {
        @Override protected void updateItem(Game game, boolean empty)
        {
            super.updateItem(game, empty);
            if (empty || game == null)
            {
                setText(null);
            }
            else
            {
                setText(game.getTitle() + "  ·  " + game.getGenre() + "  ·  " + game.getReleaseYear());
            }
        }
    }
}
