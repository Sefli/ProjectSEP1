package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.GameCollectionModel;

import java.io.IOException;

public class ViewHandler
{
  private Stage primaryStage;
  private Scene currentScene;
  private GameCollectionModel model;
  private ViewState viewState;
  private Object loadedController;

  private LibraryViewController libraryViewController;
  private ManageGameViewController manageGameViewController;
  private OrganizeListsViewController organizeListsViewController;
  private TrackActivityViewController trackActivityViewController;
  private SharedGamesViewController sharedGamesViewController;
  private RecentlyAddedViewController recentlyAddedViewController;
  private ProfileViewController profileViewController;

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
    try
    {
      switch (id)
      {
        case "library":
          if (libraryViewController == null)
          {
            root = loadView("Library.fxml");
            libraryViewController = (LibraryViewController) loadedController;
            libraryViewController.init(this, model, viewState, root);
          }
          else
          {
            libraryViewController.reset();
          }
          root = libraryViewController.getRoot();
          break;
        case "manageGame":
          if (manageGameViewController == null)
          {
            root = loadView("ManageGame.fxml");
            manageGameViewController = (ManageGameViewController) loadedController;
            manageGameViewController.init(this, model, viewState, root);
          }
          else
          {
            manageGameViewController.reset();
          }
          root = manageGameViewController.getRoot();
          break;
        case "organizeLists":
          if (organizeListsViewController == null)
          {
            root = loadView("OrganizeLists.fxml");
            organizeListsViewController = (OrganizeListsViewController) loadedController;
            organizeListsViewController.init(this, model, viewState, root);
          }
          else
          {
            organizeListsViewController.reset();
          }
          root = organizeListsViewController.getRoot();
          break;
        case "trackActivity":
          if (trackActivityViewController == null)
          {
            root = loadView("TrackActivity.fxml");
            trackActivityViewController = (TrackActivityViewController) loadedController;
            trackActivityViewController.init(this, model, viewState, root);
          }
          else
          {
            trackActivityViewController.reset();
          }
          root = trackActivityViewController.getRoot();
          break;
        case "sharedGames":
          if (sharedGamesViewController == null)
          {
            root = loadView("SharedGames.fxml");
            sharedGamesViewController = (SharedGamesViewController) loadedController;
            sharedGamesViewController.init(this, model, viewState, root);
          }
          else
          {
            sharedGamesViewController.reset();
          }
          root = sharedGamesViewController.getRoot();
          break;
        case "recentlyAdded":
          if (recentlyAddedViewController == null)
          {
            root = loadView("RecentlyAdded.fxml");
            recentlyAddedViewController = (RecentlyAddedViewController) loadedController;
            recentlyAddedViewController.init(this, model, viewState, root);
          }
          else
          {
            recentlyAddedViewController.reset();
          }
          root = recentlyAddedViewController.getRoot();
          break;
        case "profile":
          if (profileViewController == null)
          {
            root = loadView("Profile.fxml");
            profileViewController = (ProfileViewController) loadedController;
            profileViewController.init(this, model, viewState, root);
          }
          else
          {
            profileViewController.reset();
          }
          root = profileViewController.getRoot();
          break;
      }
    }
    catch (IOException e)
    {
      e.printStackTrace();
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

  private Region loadView(String fxmlFile) throws IOException
  {
    FXMLLoader loader = new FXMLLoader();
    loader.setLocation(getClass().getResource(fxmlFile));
    Region root = loader.load();
    loadedController = loader.getController();
    return root;
  }
}
