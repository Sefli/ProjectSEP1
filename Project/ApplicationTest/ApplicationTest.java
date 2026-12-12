import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationTest
{
  static class DateTest
  {
    @Test void constructorStoresDateCorrectly()
    {
      Date date = new Date(11, 2, 2000);
      assertEquals(11, date.getDay());
      assertEquals(2, date.getMonth());
      assertEquals(2000, date.getYear());
    }

    @Test void constructorValidatesDateCorrectly()
    {
      assertThrows(IllegalArgumentException.class, () -> new Date(32, 5, 2000));
      assertThrows(IllegalArgumentException.class, () -> new Date(0, 10, 2020));
      assertThrows(IllegalArgumentException.class, () -> new Date(-10, 7, 2030));
      assertThrows(IllegalArgumentException.class, () -> new Date(-1, 0, 1));
    }

    @Test void validatesLeapYear()
    {
      assertTrue(Date.isValid(31,8,2000));
      assertFalse(Date.isValid(29, 2, 2023));
    }

    @Test void todayWorksCorrectly()
    {
      LocalDate now = LocalDate.now();
      Date today = Date.today();
      assertEquals(now.getDayOfMonth(), today.getDay());
      assertEquals(now.getMonthValue(), today.getMonth());
      assertEquals(now.getYear(), today.getYear());
    }

    @Test void isBeforeWorksCorrectly()
    {
      assertTrue(new Date(11, 1, 2000).isBefore(Date.today()));
      assertTrue(new Date(20,12,2024).isBefore(new Date(1,1,2025)));

      assertFalse(new Date(1,1,2025).isBefore(new Date(1,1,2024)));
      assertFalse(Date.today().isBefore(new Date(7,12,2026)));
    }

    @Test void copyWorksCorrectly()
    {
      Date date = new  Date(11, 2, 2000);
      Date copy = date.copy();
      assertEquals(date, copy);
      assertNotSame(date, copy);
    }

    @Test void toStringWorksCorrectly()
    {
      Date date = new Date(11, 2, 2000);
      assertEquals("11/2/2000", date.toString());
    }
  }

  static class GameStatusTest
  {

    @Test void constructorStoresGameStatusCorrectly()
    {
      GameStatus status = new GameStatus("Elden Ring", true) {};

      assertEquals("Elden Ring", status.getName());
      assertTrue(status.isCompleted());

      GameStatus updated_status = new GameStatus("Elden Ring", false) {};
      assertFalse(updated_status.isCompleted());
    }

    @Test void constructorThrowsExceptionWorksCorrectly()
    {
      assertThrows(IllegalArgumentException.class, () -> new GameStatus(null, false) {});
      assertThrows(IllegalArgumentException.class, () -> new GameStatus("       ", true) {});
    }

    @Test void equalsWorksCorrectly()
    {
      GameStatus status = new GameStatus("Elden Ring", false) {};
      assertEquals(new GameStatus("Elden Ring", false) {}, status);
      assertNotEquals(new GameStatus("Elden Ring", true) {}, status);
      assertNotEquals(new GameStatus("Dying Light", true) {}, status);
      assertNotEquals(null, status);
    }

    @Test void toStringWorksCorrectly()
    {
      GameStatus status = new GameStatus("Elden Ring", false) {};
      assertEquals("Elden Ring", status.toString());
      assertNotEquals("Dying Light", status.toString());
    }
  }

  static class NotStartedStatusTest
  {
    @Test void inheritedConstructorWorksCorrectly()
    {
      NotStartedStatus status = new NotStartedStatus();
      assertEquals("Not Started", status.getName());
      assertFalse(status.isCompleted());
    }

    @Test void isAGameStatus()
    {
      assertInstanceOf(GameStatus.class, new NotStartedStatus());
    }

    @Test void twoInstancesEqualityWorksCorrectly()
    {
      NotStartedStatus status_first = new NotStartedStatus();
      NotStartedStatus status_second = new NotStartedStatus();

      assertEquals(status_first, status_second);
    }

    @Test void toStringWorksCorrectly()
    {
      NotStartedStatus status = new NotStartedStatus();
      assertEquals("Not Started", status.toString());
    }
  }

  static class InProgressStatusTest
  {
    @Test void inheritedConstructorWorksCorrectly()
    {
      InProgressStatus status = new InProgressStatus();
      assertEquals("In Progress", status.getName());
      assertFalse(status.isCompleted());
    }

    @Test void isAGameStatus()
    {
      assertInstanceOf(GameStatus.class, new InProgressStatus());
    }

    @Test void twoInstancesEqualityWorksCorrectly()
    {
      InProgressStatus status_first = new InProgressStatus();
      InProgressStatus status_second = new InProgressStatus();

      assertEquals(status_first, status_second);
    }

    @Test void toStringWorksCorrectly()
    {
      InProgressStatus status = new InProgressStatus();
      assertEquals("In Progress", status.toString());
    }
  }

  static class CompletedStatusTest
  {
    @Test void inheritedConstructorWorksCorrectly()
    {
      CompletedStatus status = new CompletedStatus();
      assertEquals("Completed", status.getName());
      assertTrue(status.isCompleted());
    }

    @Test void isAGameStatus()
    {
      assertInstanceOf(GameStatus.class, new CompletedStatus());
    }

    @Test void twoInstancesEqualityWorksCorrectly()
    {
      CompletedStatus status_first = new CompletedStatus();
      CompletedStatus status_second = new CompletedStatus();

      assertEquals(status_first, status_second);
    }

    @Test void toStringWorksCorrectly()
    {
      CompletedStatus status = new CompletedStatus();
      assertEquals("Completed", status.toString());
    }
  }

  static class GameTest
  {
    private Game game;
    private static final double EPSILON = 0.0001;

    @BeforeEach void setUp()
    {
      game = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void constructorSatesGameDetailsCorrectly()
    {
      assertEquals(1, game.getId());
      assertEquals("God of War", game.getTitle());
      assertEquals("Adventure", game.getGenre());
      assertEquals(2022, game.getReleaseYear());
      assertEquals("Santa Monica Studio", game.getDeveloper());
      assertEquals("", game.getNotes());
      assertEquals(0.0, game.getPlaytimeHours(), EPSILON);
      assertEquals(new NotStartedStatus(), game.getStatus());
      assertEquals(Date.today(), game.getDateAdded());
      assertFalse(game.isCompleted());
    }

    @Test void constructorThrowsExceptionCorrectly()
    {
      assertThrows(IllegalArgumentException.class, () -> new Game(-1, "God of War", "Adventure",
          2022,  "Santa Monica Studio"));
      assertThrows(IllegalArgumentException.class, () -> new Game(2, "   ", "Action",
          2010,  ""));
      assertThrows(IllegalArgumentException.class, () -> new Game(2, null, "Action",
          2010,  ""));
      assertThrows(IllegalArgumentException.class, () -> new Game(2, "Elden Ring", null,
          2022,  ""));
      assertThrows(IllegalArgumentException.class, () -> new Game(1, "Doesn't exist", "Action",
          1940,  ""));
    }

    @Test void constructorSetDeveloperCorrectly()
    {
      assertEquals("Santa Monica Studio", game.getDeveloper());

      game.setDeveloper("");
      assertEquals("", game.getDeveloper());

      game.setDeveloper("    Santa Monica Studio");
      assertEquals("Santa Monica Studio", game.getDeveloper());

      game.setDeveloper(null);
      assertEquals("", game.getDeveloper());
    }

    @Test void constructorSetTitleCorrectly()
    {
      game.setTitle("     God of War    ");
      assertEquals("God of War", game.getTitle());

      assertThrows(IllegalArgumentException.class, () -> game.setTitle(""));
      assertThrows(IllegalArgumentException.class, () -> game.setTitle(null));
      assertThrows(IllegalArgumentException.class, () -> game.setTitle("G".repeat(Game.MAX_TITLE_LENGTH + 1)));
    }

    @Test void constructorSetGenreCorrectly()
    {
      for (String genre : Game.GENRES)
      {
        game.setGenre(genre);
        assertEquals(genre, game.getGenre());
      }
      game.setGenre("   rpg");
      assertEquals("RPG", game.getGenre());

      assertThrows(IllegalArgumentException.class, () -> game.setGenre(""));
      assertThrows(IllegalArgumentException.class, () -> game.setGenre(null));
      assertThrows(IllegalArgumentException.class, () -> game.setGenre("Horror"));
    }

    @Test void constructorSetReleaseYearCorrectly()
    {
      int this_year = LocalDate.now().getYear();

      game.setReleaseYear(Game.MIN_RELEASE_YEAR);
      assertEquals(Game.MIN_RELEASE_YEAR, game.getReleaseYear());

      game.setReleaseYear(this_year);
      assertEquals(this_year, game.getReleaseYear());

      assertThrows(IllegalArgumentException.class, () -> game.setReleaseYear(Game.MIN_RELEASE_YEAR - 1));
      assertThrows(IllegalArgumentException.class, () -> game.setReleaseYear(this_year + 1));
    }

    @Test void constructorSetNotesCorrectly()
    {
      game.setNotes("   ");
      assertEquals("", game.getNotes());

      game.setNotes(null);
      assertEquals("", game.getNotes());

      game.setNotes("    This game is awesome         ");
      assertEquals("This game is awesome", game.getNotes());

      assertThrows(IllegalArgumentException.class, () -> game.setNotes("a".repeat(Game.MAX_NOTES_LENGTH + 1)));
    }

    @Test void constructorSetPlaytimeHourCorrectly()
    {
      game.setPlaytimeHours(10.6);
      assertEquals(10.6, game.getPlaytimeHours(), EPSILON);

      game.setPlaytimeHours(0);
      assertEquals(0.0, game.getPlaytimeHours(), EPSILON);

      assertThrows(IllegalArgumentException.class, () -> game.setPlaytimeHours(-1));
      assertThrows(IllegalArgumentException.class, () -> game.setPlaytimeHours(Double.NaN));
      assertThrows(IllegalArgumentException.class, () -> game.setPlaytimeHours(Double.NEGATIVE_INFINITY));
    }

    @Test void statusChangesIsCorrectly()
    {
      game.setStatus(new CompletedStatus());
      assertEquals("Completed", game.getStatus().toString());
      assertTrue(game.isCompleted());

      game.setStatus(new InProgressStatus());
      assertEquals("In Progress", game.getStatus().toString());
      assertFalse(game.isCompleted());

      assertThrows(IllegalArgumentException.class, () -> game.setStatus(null));
    }

    @Test void dateAddedReturnsACopyCorrectly()
    {
      assertNotSame(game.getDateAdded(), game.getDateAdded());
      assertEquals(game.getDateAdded(), game.getDateAdded());
    }

    @Test void gamesAreEqualWhenIdsAreEqual()
    {
      assertEquals(new Game(1, "Something", "Shooter", 2000, "Something"), game);
      assertNotEquals(new Game(2, "Something", "Shooter", 2000, "Something"),
          game);
      assertNotEquals(null, game);
    }

    @Test void toStringWorksCorrectly()
    {
      String text = game.toString();
      assertTrue(text.contains("God of War"));
      assertTrue(text.contains("Adventure"));
      assertTrue(text.contains("2022"));
      assertTrue(text.contains("Santa Monica Studio"));
    }
  }

  static class GameListTest
  {
    private GameList gameList;
    private Game GodOfWar;
    private Game DyingLight;
    private Game Doom;

    @BeforeEach void setUp()
    {
      gameList = new GameList();
      GodOfWar = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
      DyingLight = new Game(2, "Dying Light", "Other",
          2015, "Techland");
      Doom = new Game(3, "Doom", "Shooter",
          1993, "id Software");
    }

    private void setDateAdded(Game game, Date date) throws Exception
    {
      Field field = Game.class.getDeclaredField("dateAdded");
      field.setAccessible(true);
      field.set(game, date);
    }

    @Test void newGameListIsEmpty()
    {
      assertEquals(0, gameList.size());
      assertEquals(0, gameList.getTotalGames());
    }

    @Test void addGameWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      assertEquals(1, gameList.size());
      assertTrue(gameList.contains(GodOfWar));
      assertSame(GodOfWar, gameList.getGame(0));
    }

    @Test void addGameThrowsExceptionsCorrectly()
    {
      gameList.addGame(GodOfWar);

      assertThrows(IllegalArgumentException.class, () -> gameList.addGame(null));
      assertThrows(IllegalArgumentException.class, () -> gameList.addGame(GodOfWar));
      assertEquals(1, gameList.size());
    }

    @Test void checkGameComparingWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      Game otherId = new Game(5, "God of War", "Adventure",
          2022, "Santa Monica Studio");
      gameList.addGame(otherId);
      assertEquals(2, gameList.size());
    }

    @Test void removeGameWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      gameList.removeGame(DyingLight);
      assertEquals(1, gameList.size());

      gameList.removeGame(GodOfWar);
      assertEquals(0, gameList.size());

      assertThrows(IllegalArgumentException.class, () -> gameList.removeGame(null));
    }

    @Test void getGameChecksTheIndexCorrectly()
    {
      gameList.addGame(GodOfWar);
      assertThrows(IllegalArgumentException.class, () -> gameList.getGame(-1));
      assertThrows(IllegalArgumentException.class, () -> gameList.getGame(1));
    }

    @Test void getAllGamesReturnsACopyCorrectly()
    {
      gameList.addGame(GodOfWar);
      ArrayList<Game> copy = gameList.getAllGames();
      copy.clear();
      assertEquals(1, gameList.size());
    }

    @Test void searchByTitleWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);
      GameList found = gameList.searchByTitle("Dying LIGHT");
      assertEquals(1, found.size());
      assertSame(DyingLight, found.getGame(0));

      assertEquals(0, gameList.searchByTitle("Mario").size());
    }

    @Test void searchByGenreWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);

      GameList found = gameList.searchByGenre("adventure");

      assertEquals(1, found.size());
      assertSame(GodOfWar, found.getGame(0));
      assertEquals(0, gameList.searchByGenre("Racing").size());
    }

    @Test void emptySearchTextReturnsAllGames()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);
      assertEquals(2, gameList.searchByTitle("").size());
      assertEquals(2, gameList.searchByTitle(null).size());
      assertEquals(2, gameList.searchByGenre("  ").size());
      assertEquals(2, gameList.searchByGenre(null).size());
    }

    @Test void sortByTitleWorksCorrectly()
    {
      Game apple = new Game(4, "apple quest", "Action", 2000, "");
      gameList.addGame(GodOfWar);
      gameList.addGame(Doom);
      gameList.addGame(apple);
      gameList.addGame(DyingLight);

      GameList sorted = gameList.sortByTitle();

      assertEquals(4, sorted.size());
      assertSame(apple, sorted.getGame(0));
      assertSame(Doom, sorted.getGame(1));
      assertSame(DyingLight, sorted.getGame(2));
      assertSame(GodOfWar, sorted.getGame(3));

      GameList empty = new GameList();
      assertEquals(0, empty.sortByTitle().size());
    }

    @Test void sortByTitleDoesNotChangeTheOriginalList()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);

      gameList.sortByTitle();

      assertSame(GodOfWar, gameList.getGame(0));
      assertSame(DyingLight, gameList.getGame(1));
    }

    @Test void recentlyAddedWorksCorrectly() throws Exception
    {
      setDateAdded(GodOfWar, new Date(1, 1, 2020));
      setDateAdded(DyingLight, new Date(1, 1, 2022));
      setDateAdded(Doom, new Date(1, 1, 2021));

      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);
      gameList.addGame(Doom);

      GameList recent = gameList.getRecentlyAdded();

      assertEquals(3, recent.size());
      assertSame(DyingLight, recent.getGame(0));
      assertSame(Doom, recent.getGame(1));
      assertSame(GodOfWar, recent.getGame(2));
    }

    @Test void gamesAddedAtTheSameDayWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);
      gameList.addGame(Doom);

      GameList recent = gameList.getRecentlyAdded();

      assertSame(Doom, recent.getGame(0));
      assertSame(DyingLight, recent.getGame(1));
      assertSame(GodOfWar, recent.getGame(2));
    }

    @Test void statisticsWorksCorrectly()
    {
      gameList.addGame(DyingLight);

      assertEquals(0.0, gameList.getCompletionPercentage(), 0.0001);
      assertEquals(0.0, gameList.getAveragePlaytime(), 0.0001);
      assertEquals(0, gameList.getCompletedGamesCount());
    }

    @Test void statisticsCalculationWorksCorrectly()
    {
      DyingLight.setStatus(new CompletedStatus());
      DyingLight.setPlaytimeHours(10);

      Doom.setPlaytimeHours(2);

      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);
      gameList.addGame(Doom);

      assertEquals(3, gameList.getTotalGames());
      assertEquals(1, gameList.getCompletedGamesCount());
      assertEquals(100.0 / 3, gameList.getCompletionPercentage(), 0.0001);
      assertEquals((10.0 + 2.0) / 3, gameList.getAveragePlaytime(), 0.0001);
    }

    @Test void toStringWorksCorrectly()
    {
      gameList.addGame(GodOfWar);
      gameList.addGame(DyingLight);

      String text = gameList.toString();

      assertTrue(text.contains("God of War"));
      assertTrue(text.contains("Dying Light"));
    }
  }

  static class FavoriteListTest
  {
    private FavoriteList list;
    private Game game;

    @BeforeEach void setUp()
    {
      list = new FavoriteList();
      game = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void constructorInheritsCorrectly()
    {
      assertInstanceOf(GameList.class, list);
      assertEquals(0, list.size());
    }

    @Test void InheritsCorrectly()
    {
      list.addGame(game);
      assertTrue(list.contains(game));

      assertThrows(IllegalArgumentException.class, () -> list.addGame(game));

      list.removeGame(game);
      assertFalse(list.contains(game));
    }
  }

  static class PlannedListTest
  {
    private PlannedList list;
    private Game game;

    @BeforeEach void setUp()
    {
      list = new PlannedList();
      game = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void constructorInheritsCorrectly()
    {
      assertInstanceOf(GameList.class, list);
      assertEquals(0, list.size());
    }

    @Test void InheritsCorrectly()
    {
      list.addGame(game);
      assertTrue(list.contains(game));

      assertThrows(IllegalArgumentException.class, () -> list.addGame(game));

      list.removeGame(game);
      assertFalse(list.contains(game));
    }
  }

  static class HiddenLisTest
  {
    private HiddenList list;
    private Game game;

    @BeforeEach void setUp()
    {
      list = new HiddenList();
      game = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void constructorInheritsCorrectly()
    {
      assertInstanceOf(GameList.class, list);
      assertEquals(0, list.size());
    }

    @Test void InheritsCorrectly()
    {
      list.addGame(game);
      assertTrue(list.contains(game));

      assertThrows(IllegalArgumentException.class, () -> list.addGame(game));

      list.removeGame(game);
      assertFalse(list.contains(game));
    }
  }

  static class SharedGameTest
  {
    private Game game;

    @BeforeEach void setUp()
    {
      game = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void isTheSameGameObject()
    {
      assertSame(game, new SharedGame(game).getGame());
    }

    @Test void throwsExceptionsCorrectly()
    {
      assertThrows(NullPointerException.class, () -> new SharedGame(null));
    }

    @Test void equalsWorksCorrectly()
    {
      SharedGame shared = new SharedGame(game);
      assertNotEquals(new SharedGame(new Game(2, "Doom", "Shooter", 2016, "")),
          shared);
      assertNotEquals(null, shared);
    }

    @Test void toStringWorksCorrectly()
    {
      assertEquals("God of War", new SharedGame(game).toString());
    }
  }

  static class SharedGameListTest
  {
    private SharedGameList list;
    private SharedGame GodOfWar;
    private SharedGame Doom;

    @BeforeEach void setUp()
    {
      list = new SharedGameList();
      GodOfWar = new SharedGame(new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio"));
      Doom = new SharedGame(new Game(2, "Doom", "Shooter",
          2016, "Id Software"));
    }

    @Test void addSharedGameWorksCorrectly()
    {
      assertEquals(0, list.size());

      list.addSharedGame(GodOfWar);
      assertEquals(1, list.size());
      assertSame(GodOfWar, list.getSharedGame(0));
    }

    @Test void sameGameCannotBeSharedTwice()
    {
      list.addSharedGame(GodOfWar);

      assertThrows(IllegalArgumentException.class, () -> list.addSharedGame(GodOfWar));

      assertEquals(1, list.size());
    }

    @Test void throwsExceptionsCorrectly()
    {
      assertThrows(NullPointerException.class, () -> list.addSharedGame(null));
      assertThrows(NullPointerException.class, () -> list.removeSharedGame(null));
    }

    @Test void removeSharedGameWorksCorrectly()
    {
      list.addSharedGame(GodOfWar);
      list.removeSharedGame(Doom);
      assertEquals(1, list.size());

      list.removeSharedGame(GodOfWar);
      assertEquals(0, list.size());
    }

    @Test void getSharedGameWorksCorrectly()
    {
      list.addSharedGame(GodOfWar);

      assertThrows(IndexOutOfBoundsException.class, () -> list.getSharedGame(-1));
      assertThrows(IndexOutOfBoundsException.class, () -> list.getSharedGame(1));
    }

    @Test void getAllSharedGamesWorksCorrectly()
    {
      list.addSharedGame(GodOfWar);
      ArrayList<SharedGame> copy = list.getAllSharedGames();
      copy.clear();
      assertEquals(1, list.size());
    }

    @Test void toStringWorksCorrectly()
    {
      list.addSharedGame(GodOfWar);
      list.addSharedGame(Doom);
      assertTrue(list.toString().contains("God of War"));
      assertTrue(list.toString().contains("Doom"));
    }
  }

  static class FriendTest
  {
    private Friend mikkel;
    private Game godOfWar;

    @BeforeEach void setUp()
    {
      mikkel = new Friend("Mikkel");
      godOfWar = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    @Test void constructorSetsCorrectly()
    {
      Friend friend = new Friend("  Hannah ");
      assertEquals("Hannah", friend.getName());
      assertEquals(0, friend.getSharedGames().size());
    }

    @Test void throwsExceptionsCorrectly()
    {
      assertThrows(IllegalArgumentException.class, () -> new Friend(null));
      assertThrows(IllegalArgumentException.class, () -> new Friend("  "));
      assertThrows(IllegalArgumentException.class, () -> mikkel.setName(""));

      assertEquals("Mikkel", mikkel.getName());

      assertThrows(NullPointerException.class, () -> mikkel.addSharedGame(null));

      assertThrows(IllegalArgumentException.class,
          () -> new Friend("a".repeat(Friend.MAX_NAME_LENGTH + 1)));
    }

    @Test void limitsValidatesCorrectly()
    {
      assertEquals(Friend.MAX_NAME_LENGTH,
          new Friend("a".repeat(Friend.MAX_NAME_LENGTH)).getName().length());
      assertEquals(Friend.MAX_NAME_LENGTH,
          new Friend("  " + "a".repeat(Friend.MAX_NAME_LENGTH) + "  ").getName().length());
    }

    @Test void setNameWorksCorrectly()
    {
      mikkel.setName(" Nicolai ");
      assertEquals("Nicolai", mikkel.getName());
    }

    @Test void addSharedGameWorksCorrectly()
    {
      mikkel.addSharedGame(godOfWar);

      assertEquals(1, mikkel.getSharedGames().size());
      assertSame(godOfWar, mikkel.getSharedGames().getSharedGame(0).getGame());
    }

    @Test void sameGameCannotBeSharedTwice()
    {
      mikkel.addSharedGame(godOfWar);

      assertThrows(IllegalArgumentException.class, () -> mikkel.addSharedGame(godOfWar));
    }

    @Test void equalsWorksCorrectly()
    {
      assertEquals(new Friend("MIKKEL"), mikkel);
      assertNotEquals(new Friend("Daniel"), mikkel);
      assertNotEquals(null, mikkel);
    }

    @Test void toStringWorksCorrectly()
    {
      assertEquals("Mikkel", mikkel.toString());
    }
  }

  static class FriendListTest
  {
    private FriendList list;
    private Friend mikkel;
    private Friend hannah;

    @BeforeEach void setUp()
    {
      list = new FriendList();
      mikkel = new Friend("Mikkel");
      hannah = new Friend("Hannah");
    }

    @Test void addFriendWorksCorrectly()
    {
      list.addFriend(mikkel);
      assertEquals(1, list.size());
      assertSame(mikkel, list.getFriend(0));

      assertThrows(NullPointerException.class, () -> list.addFriend(null));
      assertThrows(IllegalStateException.class, () -> list.addFriend(new Friend("MIKKEL")));

      assertEquals(1, list.size());
    }

    @Test void removeFriendWorksCorrectly()
    {
      list.addFriend(mikkel);
      list.removeFriend(hannah);
      assertEquals(1, list.size());

      list.removeFriend(mikkel);
      assertEquals(0, list.size());

      assertThrows(NullPointerException.class, () -> list.removeFriend(null));
    }

    @Test void getFriendWorksCorrectly()
    {
      list.addFriend(mikkel);

      assertThrows(IndexOutOfBoundsException.class, () -> list.getFriend(-1));
      assertThrows(IndexOutOfBoundsException.class, () -> list.getFriend(1));
    }

    @Test void getFriendByNameWorksCorrectly()
    {
      list.addFriend(mikkel);
      assertSame(mikkel, list.getFriendByName("mIKKel"));
      assertNull(list.getFriendByName("Hannah"));

      assertThrows(NullPointerException.class, () -> list.getFriendByName(null));
      assertThrows(NullPointerException.class, () -> list.getFriendByName(""));
    }

    @Test void getAllFriendsWorksCorrectly()
    {
      list.addFriend(mikkel);
      ArrayList<Friend> copy = list.getAllFriends();
      copy.clear();
      assertEquals(1, list.size());
    }

    @Test void toStringWorksCorrectly()
    {
      list.addFriend(mikkel);
      list.addFriend(hannah);
      assertTrue(list.toString().contains("Mikkel"));
      assertTrue(list.toString().contains("Hannah"));
    }
  }

  static class ListManagerTest
  {
    private ListManager lists;
    private Game godOfWar;
    private Game doom;

    @BeforeEach void setUp()
    {
      lists = new ListManager();
      godOfWar = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
      doom = new Game(2, "Doom", "Shooter",
          2016, "Id Software");
    }

    @Test void addToEachListWorksCorrectly()
    {
      lists.addToFavorites(godOfWar);
      lists.addToPlanned(doom);
      lists.addToHidden(new Game(3, "Dying Light", "Other",
          2015, "Techland"));
      assertTrue(lists.isFavorite(godOfWar));
      assertTrue(lists.isPlanned(doom));
      assertTrue(lists.isHidden(new Game(3, "Dying Light", "Other",
          2015, "Techland")));

      assertFalse(lists.isHidden(godOfWar));
      assertFalse(lists.isFavorite(doom));
      assertFalse(lists.isPlanned(new Game(3, "Dying Light", "Other",
          2015, "Techland")));

      assertEquals(1, lists.getHidden().size());
      assertEquals(1, lists.getPlanned().size());
      assertEquals(1, lists.getFavorites().size());
    }

    @Test void aGameCannotBeInSeveralListsAtTheSameTime()
    {
      lists.addToFavorites(godOfWar);

      assertThrows(IllegalArgumentException.class, () -> lists.addToHidden(godOfWar));
      assertThrows(IllegalArgumentException.class, () -> lists.addToPlanned(godOfWar));

      assertTrue(lists.isFavorite(godOfWar));
    }

    @Test void aGameCannotBeAddedTwiceToTheSameList()
    {
      lists.addToFavorites(godOfWar);

      assertThrows(IllegalArgumentException.class, () -> lists.addToFavorites(godOfWar));

      assertEquals(1, lists.getFavorites().size());
    }

    @Test void throwsExceptionsCorrectly()
    {
      assertThrows(NullPointerException.class, () -> lists.addToFavorites(null));
      assertThrows(NullPointerException.class, () -> lists.addToPlanned(null));
      assertThrows(NullPointerException.class, () -> lists.addToHidden(null));
    }

    @Test void removeFromAListWorksCorrectly()
    {
      lists.addToFavorites(godOfWar);
      assertTrue(lists.isFavorite(godOfWar));

      lists.removeFromFavorites(godOfWar);
      assertFalse(lists.isFavorite(godOfWar));

      lists.removeFromPlanned(godOfWar);
      lists.removeFromHidden(doom);
      assertFalse(lists.isFavorite(godOfWar));
    }

    @Test void moveBackWorksCorrectly()
    {
      lists.addToFavorites(godOfWar);
      lists.moveBackToGameCollection(godOfWar);
      assertFalse(lists.isFavorite(godOfWar));
    }

    @Test void visibleGamesAreAllGamesExceptHiddenOnes()
    {
      GameList all = new GameList();
      all.addGame(godOfWar);
      all.addGame(doom);

      lists.addToHidden(doom);
      lists.addToFavorites(godOfWar);

      GameList visible = lists.getVisibleGames(all);

      assertEquals(1, visible.size());
      assertTrue(visible.contains(godOfWar));
      assertEquals(2, all.size());
    }
  }

  static class ProfileTest
  {
    private Profile profile;
    private Game godOfWar;

    @BeforeEach void setUp()
    {
      profile = new Profile();
      godOfWar = new Game(1, "God of War", "Adventure",
          2022,  "Santa Monica Studio");
    }

    private Game game(int id)
    {
      return new Game(id, "Game " + id, "Other", 2000, "");
    }

    @Test void defaultSettingsWorksCorrectly()
    {
      assertEquals("Gamer", profile.getNickname());
      assertEquals("", profile.getDescription());
      assertEquals(0, profile.getProfileGames().size());
    }

    @Test void setNicknameWorksCorrectly()
    {
      profile.setNickname("  Saul ");
      assertEquals("Saul", profile.getNickname());

      assertThrows(IllegalArgumentException.class, () -> profile.setNickname(null));
      assertThrows(IllegalArgumentException.class, () -> profile.setNickname(""));
      assertThrows(IllegalArgumentException.class, () -> profile.setNickname("   "));
      assertThrows(IllegalArgumentException.class,
          () -> profile.setNickname("n".repeat(Profile.MAX_NICKNAME_LENGTH + 1)));

      assertEquals("Saul", profile.getNickname());

      profile.setNickname("n".repeat(Profile.MAX_NICKNAME_LENGTH));
      assertEquals(Profile.MAX_NICKNAME_LENGTH, profile.getNickname().length());
    }

    @Test void setDescriptionWorksCorrectly()
    {
      profile.setDescription("  I love this game    ");
      assertEquals("I love this game", profile.getDescription());

      profile.setDescription(null);
      assertEquals("", profile.getDescription());

      profile.setDescription("d".repeat(Profile.MAX_DESCRIPTION_LENGTH));
      assertEquals(Profile.MAX_DESCRIPTION_LENGTH, profile.getDescription().length());

      assertThrows(IllegalArgumentException.class,
          () -> profile.setDescription("d".repeat(Profile.MAX_DESCRIPTION_LENGTH + 1)));
    }

    @Test void addAndRemoveProfileGameWorksCorrectly()
    {
      profile.addProfileGame(godOfWar);
      assertTrue(profile.getProfileGames().contains(godOfWar));

      assertThrows(IllegalArgumentException.class, () -> profile.addProfileGame(godOfWar));

      profile.removeProfileGame(godOfWar);
      assertEquals(0, profile.getProfileGames().size());
    }

    @Test void profileShowsNumberOfGamesCorrectly()
    {
      for (int id = 1; id <= Profile.MAX_PROFILE_GAMES; id++)
      {
        profile.addProfileGame(game(id));
      }
      assertEquals(Profile.MAX_PROFILE_GAMES, profile.getProfileGames().size());

      assertThrows(IllegalArgumentException.class,
          () -> profile.addProfileGame(game(Profile.MAX_PROFILE_GAMES + 1)));

      profile.removeProfileGame(game(1));
      profile.addProfileGame(game(100));
      assertEquals(Profile.MAX_PROFILE_GAMES, profile.getProfileGames().size());
    }

    @Test void toStringWorksCorrectly()
    {
      assertEquals("Gamer", profile.toString());
      profile.setDescription("Just for testing");
      assertEquals("Gamer - Just for testing", profile.toString());
    }
  }

  static class GamerTest
  {
    @Test void newGamerHasAProfileAndAnEmptyCollection()
    {
      Gamer gamer = new Gamer();
      assertNotNull(gamer.getProfile());
      assertNotNull(gamer.getGameCollection());

      assertEquals(0, gamer.getGameCollection().getAllGames().size());
      assertEquals(0, gamer.getProfile().getProfileGames().size());
    }

    @Test void twoDistinctGamersHaveUniqueData()
    {
      Gamer first = new Gamer();
      Gamer second = new Gamer();

      first.getGameCollection().addGame("God of War", "Adventure",
          2022,  "Santa Monica Studio");
      assertEquals(0, second.getGameCollection().getAllGames().size());
    }
  }

  static class GameCollectionTest
  {
    private GameCollection collection;
    private Game godOfWar;
    private Game doom;

    private static final double EPSILON = 0.0001;

    @BeforeEach void setUp()
    {
      collection = new GameCollection();
      godOfWar = collection.addGame("God of War", "Adventure",
          2022,  "Santa Monica Studio");
      doom = collection.addGame("Doom", "Shooter",
          2016, "Id Software");
    }

    // add game

    @Test void addGameWorksCorrectly()
    {
      assertEquals("God of War", godOfWar.getTitle());
      assertEquals(2022, godOfWar.getReleaseYear());
      assertEquals("Santa Monica Studio", godOfWar.getDeveloper());
      assertEquals(2, collection.getAllGames().size());

      assertThrows(IllegalArgumentException.class,
          () -> collection.addGame("god of war", "adventure",
              2022,  "SANTA Monica StudIO"));

      assertEquals(1, godOfWar.getId());
      assertEquals(2, doom.getId());
      assertEquals(3, collection.addGame("Dying Light", "Other",
          2015, "Techland").getId());
    }

    @Test void idLogicWorksCorrectly()
    {
      Game dyingLight = collection.addGame("Dying Light", "Other",
          2015, "Techland");
      collection.removeGame(dyingLight);

      Game mario = collection.addGame("Mario", "Action",
          1985, "");
      assertEquals(4, mario.getId());

      collection.removeGame(godOfWar);
      assertEquals(5, collection.addGame("Smth", "Other",
          2022, "").getId());
    }

    @Test void throwsExceptionCorrectly()
    {
      assertThrows(IllegalArgumentException.class, () -> collection.addGame("", "Other",
          2000, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.addGame("Smth", "Other",
          1800, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.addGame("God of War", "Adventure",
          2022,  "Santa Monica Studio"));

      assertEquals(3, collection.addGame("Mario", "Action",
          1985, "").getId());
    }

    @Test void theSameTitleWithAnotherYearGenreOrDeveloperIsAnotherGame()
    {
      Game test1 = collection.addGame("Test", "Adventure",
          2023, "SI");
      Game test2 = collection.addGame("Test", "RPG",
          2017, "Smth");
      Game test3 = collection.addGame("Test", "Adventure",
          2011, "");

      assertEquals(5, collection.getAllGames().size());

      assertNotEquals(test1.getId(), test2.getId());
      assertNotEquals(test1.getId(), test3.getId());
    }

    // edit game

    @Test void editGameWorksCorrectly()
    {
      collection.editGame(godOfWar, "God of War Ragnarok", "Adventure",
          2024, "Santa Monica Studio");

      assertEquals("God of War Ragnarok", godOfWar.getTitle());
      assertEquals("Adventure", godOfWar.getGenre());
      assertEquals(2024, godOfWar.getReleaseYear());
      assertEquals("Santa Monica Studio", godOfWar.getDeveloper());
      assertEquals(1, godOfWar.getId());

      assertThrows(IllegalArgumentException.class,
          () -> collection.editGame(godOfWar, "Doom", "Shooter",
              2016, "Id Software"));

      collection.editGame(godOfWar, "God of War Ragnarok", "Adventure",
          2024, "Santa Monica Studio");
      assertEquals("God of War Ragnarok", godOfWar.getTitle());
    }

    @Test void editGameThrowsExceptionCorrectly()
    {
      Game other = new Game(9, "Other", "Action", 2000, "");

      assertThrows(IllegalArgumentException.class, () -> collection.editGame(other, "A", "Action",
          2000, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.editGame(null, "A", "Action",

          2000, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.editGame(godOfWar, " ", "Action",
          2000, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.editGame(godOfWar, "A", "Cooking",
          2000, ""));
      assertThrows(IllegalArgumentException.class, () -> collection.editGame(godOfWar, "A", "Action",
          1800, ""));
    }

    // remove game

    @Test void removeGameWorksCorrectly()
    {
      Friend hannah = collection.addFriend("Hannah");
      hannah.addSharedGame(godOfWar);
      collection.getListManager().addToFavorites(godOfWar);
      collection.removeGame(godOfWar);

      assertFalse(collection.getAllGames().contains(godOfWar));
      assertFalse(collection.getListManager().isFavorite(godOfWar));

      assertEquals(0, hannah.getSharedGames().size());
      assertEquals(1, collection.getAllGames().size());

      assertThrows(IllegalArgumentException.class, () -> collection.removeGame(null));
      assertThrows(IllegalArgumentException.class,
          () -> collection.removeGame(new Game(9, "Smth", "Other",
              2000, "")));
    }

    // game status

    @Test void updateGameStatusWorksCorrectly()
    {
      collection.updateGameStatus(godOfWar, 12.5, new CompletedStatus(), "great");

      assertEquals(12.5, godOfWar.getPlaytimeHours(), EPSILON);
      assertTrue(godOfWar.isCompleted());
      assertEquals("great", godOfWar.getNotes());

      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(godOfWar, -1, new CompletedStatus(), "x"));
      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(godOfWar, Double.NaN, new CompletedStatus(), "x"));
      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(godOfWar, 1, null, "x"));
      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(null, 1, new CompletedStatus(), "x"));
      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(new Game(9, "Smth", "Other",
              2000, ""), 1, new CompletedStatus(), "x"));
    }

    @Test void updateGameStatusRejectsTooLongNotes()
    {
      String tooLong = "n".repeat(Game.MAX_NOTES_LENGTH + 1);

      assertThrows(IllegalArgumentException.class,
          () -> collection.updateGameStatus(godOfWar, 5, new CompletedStatus(), tooLong));

      assertEquals(0.0, godOfWar.getPlaytimeHours(), EPSILON);
      assertFalse(godOfWar.isCompleted());
    }

    // search and recently added

    @Test void searchByTitleWorksCorrectly()
    {
      collection.getListManager().addToHidden(doom);
      assertEquals(1, collection.searchByTitle("God of War").size());
      assertEquals(0, collection.searchByTitle("Doom").size());

      GameList found = collection.searchByTitle("");
      assertEquals(1, found.size());
      assertSame(godOfWar, found.getGame(0));
    }

    @Test void searchByGenreWorksCorrectly()
    {
      Game another = collection.addGame("Smth", "Adventure", 2000,
          "");
      assertEquals(0, collection.searchByGenre("Dota").size());

      GameList found = collection.searchByGenre("Adventure");
      assertEquals(2, found.size());
      assertSame(godOfWar, found.getGame(0));
      assertSame(another, found.getGame(1));

      collection.getListManager().addToHidden(another);
      assertEquals(1, collection.searchByGenre("Adventure").size());
    }

    @Test void recentlyAddedWorksCorrectly()
    {
      GameList recent = collection.getRecentlyAdded();
      assertEquals(2, recent.size());
      assertSame(doom, recent.getGame(0));

      collection.getListManager().addToHidden(doom);
      GameList withoutHidden = collection.getRecentlyAdded();
      assertEquals(1, withoutHidden.size());
      assertSame(godOfWar, withoutHidden.getGame(0));
    }

    @Test void getAllGamesIncludesHiddenGames()
    {
      collection.getListManager().addToHidden(doom);
      assertEquals(2, collection.getAllGames().size());
    }

    // friends and shared games

    @Test void addFriendWorksCorrectly()
    {
      Friend hannah = collection.addFriend("Hannah");
      assertSame(hannah, collection.getAllFriends().getFriendByName("Hannah"));

      assertThrows(IllegalStateException.class, () -> collection.addFriend("Hannah"));
      assertThrows(IllegalArgumentException.class, () -> collection.addFriend(" "));
    }

    @Test void removeFriendWorksCorrectly()
    {
      Friend hannah = collection.addFriend("Hannah");
      collection.removeFriend(hannah);
      assertEquals(0, collection.getAllFriends().size());
    }

    @Test void addSharedGameCreatesTheFriendWhenTheNameIsNew()
    {
      collection.addSharedGame(godOfWar, "  Hannah ");
      assertEquals(1, collection.getAllFriends().size());

      Friend hannah = collection.getAllFriends().getFriendByName("Hannah");
      assertEquals(1, hannah.getSharedGames().size());
      assertSame(godOfWar, hannah.getSharedGames().getSharedGame(0).getGame());
    }

    @Test void addSharedGameUsesTheExistingFriend()
    {
      Friend hannah = collection.addFriend("Hannah");
      collection.addSharedGame(godOfWar, "HANNAH");
      collection.addSharedGame(doom, "hannah");

      assertEquals(1, collection.getAllFriends().size());
      assertEquals(2, hannah.getSharedGames().size());
    }

    @Test void sameGameCannotBeSharedTwiceWithTheSameFriend()
    {
      collection.addSharedGame(godOfWar, "Hannah");

      assertThrows(IllegalArgumentException.class, () -> collection.addSharedGame(godOfWar, "Hannah"));
    }

    @Test void addSharedGameThrowsExceptionsCorrectly()
    {
      assertThrows(IllegalArgumentException.class,
          () -> collection.addSharedGame(new Game(9, "Smth", "Other",
              2000, ""), "Anna"));
      assertThrows(IllegalArgumentException.class, () -> collection.addSharedGame(null, "Hannah"));
      assertThrows(IllegalArgumentException.class, () -> collection.addSharedGame(godOfWar, null));
      assertThrows(IllegalArgumentException.class, () -> collection.addSharedGame(godOfWar, "  "));
      assertThrows(IllegalArgumentException.class,
          () -> collection.addSharedGame(godOfWar, "a".repeat(Friend.MAX_NAME_LENGTH + 1)));
    }

    @Test void getListManagerReturnsTheSameManager()
    {
      assertNotNull(collection.getListManager());
      assertSame(collection.getListManager(), collection.getListManager());
    }
  }
}
