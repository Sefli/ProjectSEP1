package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.GameCollectionModel;

public class ViewHandler
{
  private Stage primaryStage;
  private Scene currentScene;
  private GameCollectionModel model;
  private ViewState viewState;

  private LibraryViewController libraryViewController;

  public ViewHandler(GameCollectionModel model)
  {
    this.model = model;
    this.viewState = new ViewState();
    this.currentScene = new Scene(new Region());
  }

  public void start(Stage primaryStage)
  {
    this.primaryStage = primaryStage;
    openView("library");
  }

  public void openView(String id)
  {
    Region root = null;
    switch (id)
    {
      case "library":
        root = loadLibraryView("GameCollection.fxml");
        break;
    }
    if (root == null)
    {
      return;
    }
    currentScene.setRoot(root);
    String title = "Game Collection";
    if (root.getUserData() != null)
    {
      title += " - " + root.getUserData();
    }
    primaryStage.setTitle(title);
    primaryStage.setScene(currentScene);
    primaryStage.setWidth(root.getPrefWidth());
    primaryStage.setHeight(root.getPrefHeight());
    primaryStage.show();
  }

  public void closeView()
  {
    primaryStage.close();
  }

  private Region loadLibraryView(String fxmlFile)
  {
    if (libraryViewController == null)
    {
      try
      {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource(fxmlFile));
        Region root = loader.load();
        libraryViewController = loader.getController();
        libraryViewController.init(this, model, viewState, root);
      }
      catch (Exception e)
      {
        e.printStackTrace();
        return null;
      }
    }
    else
    {
      libraryViewController.reset();
    }
    return libraryViewController.getRoot();
  }
}
