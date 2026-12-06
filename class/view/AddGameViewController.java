package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AddGameViewController {

    @FXML private TextField globalSearchField;
    @FXML private TextField titleField;
    @FXML private ComboBox<String> genreBox;
    @FXML private TextField releaseYearField;
    @FXML private TextField developerField;
    @FXML private TextField imagePathField;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        genreBox.getItems().addAll(
                "Action", "Adventure", "RPG", "Strategy", "Simulation", "Sports", "Puzzle", "Indie"
        );
    }

    @FXML
    private void onSave(ActionEvent event) {
        String title = titleField.getText().trim();
        String genre = genreBox.getValue();
        String yearText = releaseYearField.getText().trim();
        String developer = developerField.getText().trim();
        String imagePath = imagePathField.getText().trim();

        if (title.isEmpty() || genre == null || yearText.isEmpty()) {
            errorLabel.setText("Please fill in Title, Genre, and Release Year.");
            return;
        }

        try {
            int releaseYear = Integer.parseInt(yearText);
            errorLabel.setText("");
            System.out.println("Saved Game: " + title + " (" + releaseYear + ") - " + genre);
            // TODO: Pass new Game(...) to your model here

            switchScene(event, "/view/MainDashboard.fxml");
        } catch (NumberFormatException e) {
            errorLabel.setText("Release year must be a valid four-digit number.");
        }
    }

    @FXML
    private void onCancel(ActionEvent event) {
        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML
    private void openCollection(ActionEvent event) {
        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML
    private void onShowAllGames(ActionEvent event) {
        switchScene(event, "/view/MainDashboard.fxml");
    }

    @FXML private void openRecentlyAdded(ActionEvent event) { System.out.println("Recently Added"); }
    @FXML private void openSelectedDetails(ActionEvent event) { System.out.println("Details"); }
    @FXML private void openAddGame(ActionEvent event) { }
    @FXML private void openProfile(ActionEvent event) { System.out.println("Profile"); }
    @FXML private void onSortTitle(ActionEvent event) { System.out.println("Sort by Title"); }
    @FXML private void onSortDateAdded(ActionEvent event) { System.out.println("Sort by Date Added"); }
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
