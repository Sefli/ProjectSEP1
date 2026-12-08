import model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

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

    @Test void hashCodeWorksCorrectly()
    {
      Date date = new Date(11, 2, 2000);

      assertEquals(date.hashCode(), new Date(11, 2, 2000).hashCode());
      assertNotSame(date.hashCode(), new Date(11, 2, 2000).hashCode());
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

    @Test void hashCodeWorksCorrectly()
    {
      GameStatus status = new GameStatus("Elden Ring", false) {};
      assertEquals(new GameStatus("Elden Ring", false) {}.hashCode(), status.hashCode());
      assertNotEquals(new GameStatus("Elden Ring", true) {}.hashCode(), status.hashCode());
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
      assertEquals(status_first.hashCode(), status_second.hashCode());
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
      assertEquals(status_first.hashCode(), status_second.hashCode());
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
      assertEquals(status_first.hashCode(), status_second.hashCode());
    }

    @Test void toStringWorksCorrectly()
    {
      CompletedStatus status = new CompletedStatus();
      assertEquals("Completed", status.toString());
    }
  }
}
