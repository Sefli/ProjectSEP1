package view;

import model.Game;

public class ViewState
{
  private Game selectedGame;

  public ViewState()
  {
    this.selectedGame = null;
  }

  public Game getSelectedGame()
  {
    return selectedGame;
  }

  public void setSelectedGame(Game game)
  {
    this.selectedGame = game;
  }

  public void clear()
  {
    this.selectedGame = null;
  }
}
