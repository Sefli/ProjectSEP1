package model;

import utils.PersistenceException;

import java.util.ArrayList;

public interface GameCollectionModel
{
  Gamer getGamer();

  void loadData();
  void saveData() throws PersistenceException;
  String getLoadMessage();

  Game addGame(String title, String genre, int releaseYear, String developer) throws PersistenceException;
  void editGame(Game game, String title, String genre, int releaseYear, String developer) throws PersistenceException;
  void removeGame(Game game) throws PersistenceException;
  void updateGameStatus(Game game, double playtimeHours, GameStatus status,
      String notes) throws PersistenceException;

  GameList getAllGames();
  GameList getVisibleGames();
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

  void addSharedGame(Game game, String friendName) throws PersistenceException;

  Profile getProfile();
  GameList getProfileGames();

  void updateProfile(String nickname, String description, ArrayList<Game> profileGames) throws PersistenceException;
}
