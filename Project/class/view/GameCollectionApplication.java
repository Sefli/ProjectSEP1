package view;

import javafx.application.Application;
import javafx.stage.Stage;
import model.GameCollectionModel;
import model.GameCollectionModelManager;

public class GameCollectionApplication extends Application
{
  @Override public void start(Stage primaryStage)
  {
    GameCollectionModel model = new GameCollectionModelManager();
    model.loadData();
    ViewHandler view = new ViewHandler(model);
    view.start(primaryStage);
  }
}
