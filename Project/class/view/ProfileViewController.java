package view;

import java.io.IOException;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ProfileViewController {

    @FXML private TextField globalSearchField;
    @FXML private TextField nicknameField;
    @FXML private TextField picturePathField;
    @FXML private TextArea descriptionArea;
    @FXML private ListView<String> profileGamesList;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {

        profileGamesList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);


        profileGamesList.getItems().addAll("Elden Ring", "Cyberpunk 2077", "Baldur's Gate 3");
    }

    @FXML
    private void onSave(ActionEvent event) {
        String nickname = nicknameField.getText().trim();
        String picturePath = picturePathField.getText().trim();
        String description = descriptionArea.getText().trim();
        ObservableList<String> featuredGames = profileGamesList.getSelectionModel().getSelectedItems();

        if (nickname.isEmpty()) {
            errorLabel.setText("Please enter a nickname.");
            return;
        }

        errorLabel.setText("");
        System.out.println("Saved Profile: " + nickname + " | Featured games: " + featuredGames);
        // TODO: Save nickname, picturePath, description, and featuredGames to your Profile model

        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML
    private void onBack(ActionEvent event) {
        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML
    private void openCollection(ActionEvent event) {
        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML
    private void openAddGame(ActionEvent event) {

        switchScene(event, "/view/AddGameView.fxml");
    }

    @FXML private void openRecentlyAdded(ActionEvent event) { System.out.println("Recently Added"); }
    @FXML private void openSelectedDetails(ActionEvent event) { System.out.println("Details"); }
    @FXML private void openProfile(ActionEvent event) { /* Already on Profile view */ }
    @FXML private void onSortTitle(ActionEvent event) { System.out.println("Sort by Title"); }
    @FXML private void onSortDateAdded(ActionEvent event) { System.out.println("Sort by Date Added"); }
    @FXML private void onShowAllGames(ActionEvent event) { switchScene(event, "/view/MainDashboard.fxml"); }
    @FXML private void onSearchGames(ActionEvent event) { System.out.println("Search: " + globalSearchField.getText()); }

    private void switchScene(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
