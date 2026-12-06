package model;

public class Profile
{
  public static final int MAX_NICKNAME_LENGTH = 30;
  public static final int MAX_DESCRIPTION_LENGTH = 300;
  public static final int MAX_PROFILE_GAMES = 10;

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
    if (nickname == null || nickname.isBlank() || nickname.trim().length() > MAX_NICKNAME_LENGTH)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.nickname = nickname.trim();
  }

  public void setDescription(String description)
  {
    String text = description == null ? "" : description.trim();
    if (text.length() > MAX_DESCRIPTION_LENGTH)
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.description = text;
  }

  public GameList getProfileGames()
  {
    return profileGames;
  }

  public void addProfileGame(Game game)
  {
    if (profileGames.size() >= MAX_PROFILE_GAMES)
    {
      throw new IllegalArgumentException("A profile can show at most " + MAX_PROFILE_GAMES + " games");
    }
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
