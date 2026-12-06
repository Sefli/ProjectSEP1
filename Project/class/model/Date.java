package model;

import java.time.LocalDate;
import java.util.Objects;

public class Date
{
  private int day;
  private int month;
  private int year;

  public Date(int day, int month, int year)
  {
    if (!isValid(day, month, year))
    {
      throw new IllegalArgumentException("Invalid input");
    }
    this.day = day;
    this.month = month;
    this.year = year;
  }

  public static Date today()
  {
    LocalDate now = LocalDate.now();
    return new Date(now.getDayOfMonth(), now.getMonthValue(), now.getYear());
  }

  public int getDay()
  {
    return day;
  }

  public int getMonth()
  {
    return month;
  }

  public int getYear()
  {
    return year;
  }

  public boolean isBefore(Date other)
  {
    if (year != other.year)
    {
      return year < other.year;
    }
    if (month != other.month)
    {
      return month < other.month;
    }
    return day < other.day;
  }

  public Date copy()
  {
    return new Date(day, month, year);
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj) return true;
    if (!(obj instanceof Date)) return false;
    Date other = (Date) obj;
    return day == other.day && month == other.month && year == other.year;
  }

  @Override public int hashCode()
  {
    return Objects.hash(day, month, year);
  }

  @Override public String toString()
  {
    return String.format("%d/%d/%d", day, month, year);
  }

  public static boolean isValid(int day, int month, int year)
  {
    if (year < 1 || month < 1 || month > 12 || day < 1)
      return false;
    return day <= daysInMonth(month, year);
  }

  private static int daysInMonth(int month, int year)
  {
    switch (month)
    {
      case 2:
        boolean leap_year = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        return leap_year ? 29 : 28;

      case 4, 6, 9, 11:
        return 30;

      default:
        return 31;
    }
  }
}
