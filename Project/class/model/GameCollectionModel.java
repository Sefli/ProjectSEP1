package model;

import utils.PersistenceException;

import java.util.ArrayList;

public interface GameCollectionModel
{
  Gamer getGamer();

  void loadData();
  void saveData() throws PersistenceException;
  String getLoadMessage();

  String validateGame(String title, String genre, String releaseYear, String developer);
  Game addGame(String title, String genre, int releaseYear, String developer) throws PersistenceException;
  void editGame(Game game, String title, String genre, int releaseYear, String developer) throws PersistenceException;
  void removeGame(Game game) throws PersistenceException;
  String validateActivity(String playtimeHours, GameStatus status, String notes);
  void updateGameStatus(Game game, double playtimeHours, GameStatus status,
      String notes) throws PersistenceException;

  GameList getAllGames();
  GameList getVisibleGames();
  String validateSearchText(String text);
  GameList searchByTitle(String title);
  GameList searchByGenre(String genre);
  GameList getRecentlyAdded();

  void addToFavorites(Game game) throws PersistenceException;
  void addToPlanned(Game game) throws PersistenceException;
  void addToHidden(Game game) throws PersistenceException;

  void removeFromFavorites(Game game) throws PersistenceException;
  void removeFromPlanned(Game game) throws PersistenceException;
  void removeFromHidden(Game game) throws PersistenceException;

  void moveBackToGameCollection(Game game) throws PersistenceException;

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

  Friend addFriend(String name) throws PersistenceException;
  void removeFriend(Friend friend) throws PersistenceException;
  FriendList getAllFriends();

  String validateSharedGame(Game game, String friendName);
  void addSharedGame(Game game, String friendName) throws PersistenceException;

  Profile getProfile();
  GameList getProfileGames();

  String validateProfile(String nickname, String description, ArrayList<Game> profileGames);
  void updateProfile(String nickname, String description, ArrayList<Game> profileGames) throws PersistenceException;
}
