package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainDashboardController {

    @FXML private ToggleButton recentlyAddedBtn;
    @FXML private ToggleButton detailsBtn;
    @FXML private ToggleButton addGameBtn;
    @FXML private Button profileBtn;
    @FXML private MenuButton menuBtn;
    @FXML private TextField searchField;
    @FXML private ToggleButton gameLibraryBtn;
    @FXML private Button backBtn;

    // Dashboard Tiles
    @FXML private AnchorPane completionStatusTile;
    @FXML private AnchorPane statisticsTile;
    @FXML private AnchorPane sharedGameTile;
    @FXML private AnchorPane favoritesTile;
    @FXML private AnchorPane customsListTile;
    @FXML private AnchorPane newTile;

    @FXML
    public void initialize() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            System.out.println("Searching for: " + newValue);
        });
    }

    @FXML
    private void handleAddGameClick() {
        switchScene(addGameBtn, "/view/AddGame.fxml");
    }

    @FXML
    private void handleEditProfile() {
        switchScene(profileBtn, "/view/Profile.fxml");
    }

    @FXML
    private void handleBackClick() {
        System.out.println("Back button clicked!");
    }

    @FXML
    private void handleFavoritesTileClick(MouseEvent event) {
        System.out.println("Favorites tile clicked!");
    }

    private void switchScene(javafx.scene.Node sourceNode, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) sourceNode.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
