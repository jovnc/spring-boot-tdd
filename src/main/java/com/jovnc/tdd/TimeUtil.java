package com.jovnc.tdd;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Component;

/**
 * Develop a feature to display information when a comment was made (one day ago, 3 days ago, 6
 * month ago, etc.) in a human-readable format: - A comment that is older than 365 days, should
 * return 'more than a year'. - A comment within today should return 'today'. - A date in the future
 * is invalid and should throw an exception.
 */
@Component
public class TimeUtil {

  private final TimeProvider timeProvider;

  public TimeUtil(TimeProvider timeProvider) {
    this.timeProvider = timeProvider;
  }

  public String getDiffBetweenCreationDate(LocalDate creationDate) {
    LocalDate now = timeProvider.getCurrentDate();

    Period period = Period.between(creationDate, now);

    // Error checking
    if (period.isNegative()) {
      throw new IllegalArgumentException(
          "The creation date: " + creationDate + " is after the current date.");
    }

    if (period.getYears() > 0) {
      return "more than a year ago";
    } else if (period.getMonths() > 0) {
      return formatTimeAgo(period.getMonths(), "month");
    } else if (period.getDays() > 1) {
      return formatTimeAgo(period.getDays(), "day");
    } else if (period.getDays() == 1) {
      return "yesterday";
    }

    return "today";
  }

  private String formatTimeAgo(int amount, String unit) {
    if (amount == 1) {
      return "one %s ago".formatted(unit);
    }
    return "%d %ss ago".formatted(amount, unit);
  }
}
