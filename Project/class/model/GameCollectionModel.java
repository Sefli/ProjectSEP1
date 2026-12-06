package model;

import utils.PersistenceException;

import java.util.ArrayList;

public interface GameCollectionModel
{
  Gamer getGamer();

  void loadData() throws PersistenceException;
  void saveData() throws PersistenceException;

  Game addGame(String title, String genre, int releaseYear, String developer);
  void editGame(Game game, String title, String genre, int releaseYear, String developer);
  void removeGame(Game game);
  void updateGameStatus(Game game, double playtimeHours, GameStatus status,
      String notes);

  GameList getAllGames();
  GameList getVisibleGames();
  GameList searchByTitle(String title);
  GameList searchByGenre(String genre);
  GameList getRecentlyAdded();

  void addToFavorites(Game game);
  void addToPlanned(Game game);
  void addToHidden(Game game);

  void removeFromFavorites(Game game);
  void removeFromPlanned(Game game);
  void removeFromHidden(Game game);

  void moveBackToGameCollection(Game game);

  boolean isFavorite(Game game);
  boolean isPlanned(Game game);
  boolean isHidden(Game game);

  FavoriteList getFavorites();
  PlannedList getPlanned();
  HiddenList getHidden();

  GameList getUnlistedGames();

  int getTotalGames();
  int getFavoriteGamesCount();
  int getCompletedGamesCount();

  double getCompletionPercentage();
  double getAveragePlaytime();

  Friend addFriend(String name);
  void removeFriend(Friend friend);
  FriendList getAllFriends();

  void addSharedGame(Friend friend, Game game);

  Profile getProfile();
  GameList getProfileGames();

  void updateProfile(String nickname, String description, ArrayList<Game> profileGames);
}
