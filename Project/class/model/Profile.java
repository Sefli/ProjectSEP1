package model;

public class Profile
{
  private String nickname;
  private String description;

  private GameList profileGames;

  public Profile()
  {
    this.nickname = "Gamer";
    this.description = "";
    this.profileGames = new GameList();
  }

  public String getNickname()
  {
    return nickname;
  }

  public String getDescription()
  {
    return description;
  }

  public void setNickname(String nickname)
  {
    if (nickname == null || nickname.isEmpty())
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.nickname = nickname.trim();
  }

  public void setDescription(String description)
  {
    this.description = description == null ? "" : description;
  }

  public GameList getProfileGames()
  {
    return profileGames;
  }

  public void addProfileGame(Game game)
  {
    profileGames.addGame(game);
  }

  public void removeProfileGame(Game game)
  {
    profileGames.removeGame(game);
  }

  @Override public String toString()
  {
    return nickname + (description.isEmpty() ? "" : " - " + description);
  }
}
