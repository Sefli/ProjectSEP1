package view;

import javafx.application.Application;
import javafx.stage.Stage;
import model.GameCollectionModel;
import model.GameCollectionModelManager;
import utils.PersistenceException;

public class GameCollectionApplication extends Application
{
  @Override public void start(Stage primaryStage)
  {
    GameCollectionModel model = new GameCollectionModelManager();
    try
    {
      model.loadData();
    }
    catch (PersistenceException e)
    {
      System.out.println(e.getMessage());
    }
    ViewHandler view = new ViewHandler(model);
    view.start(primaryStage);
  }
}
