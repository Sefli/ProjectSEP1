package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Game;
import model.GameList;

public class GameListViewModel
{
  private ObservableList<GameViewModel> list;

  public GameListViewModel()
  {
    this.list = FXCollections.observableArrayList();
  }

  public ObservableList<GameViewModel> getList()
  {
    return list;
  }

  public void update(GameList games)
  {
    list.clear();
    if (games == null)
    {
      return;
    }
    for (Game game : games.getAllGames())
    {
      list.add(new GameViewModel(game));
    }
  }

  public void add(Game game)
  {
    list.add(new GameViewModel(game));
  }

  public void remove(Game game)
  {
    list.removeIf(viewModel -> viewModel.getGame().equals(game));
  }
}
