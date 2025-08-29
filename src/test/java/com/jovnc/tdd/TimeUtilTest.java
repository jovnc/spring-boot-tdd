package com.jovnc.tdd;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TimeUtilTest {

  @Mock private TimeProvider timeProvider;

  @InjectMocks private TimeUtil cut;

  @Test
  void shouldThrowExceptionWhenDateIsInFuture() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate dateInFuture = timeProvider.getCurrentDate().plusDays(1);

    assertThrows(
        IllegalArgumentException.class,
        () -> {
          cut.getDiffBetweenCreationDate(dateInFuture);
        });
  }

  @Test
  void shouldReturnTodayWhenCommentWasCreatedToday() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate today = timeProvider.getCurrentDate();

    String result = cut.getDiffBetweenCreationDate(today);
    assertEquals("today", result);
  }

  @Test
  void shouldReturnMoreThanAYearWhenCommentWasCreatedLastYear() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate moreThanYearAgo = timeProvider.getCurrentDate().minusDays(400);

    String result = cut.getDiffBetweenCreationDate(moreThanYearAgo);
    assertEquals("more than a year ago", result);
  }

  @Test
  void shouldReturnOneMonthAgoWhenCommentWasCreatedLastMonth() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate lastMonth = timeProvider.getCurrentDate().minusDays(40);

    String result = cut.getDiffBetweenCreationDate(lastMonth);
    assertEquals("one month ago", result);
  }

  @Test
  void shouldReturnYesterdayWhenCommentWasCreatedYesterday() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate yesterday = timeProvider.getCurrentDate().minusDays(1);

    String result = cut.getDiffBetweenCreationDate(yesterday);
    assertEquals("yesterday", result);
  }

  @Test
  void shouldReturn3DaysAgoWhenCommentWasCreated3DaysAgo() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate threeDaysAgo = timeProvider.getCurrentDate().minusDays(3);

    String result = cut.getDiffBetweenCreationDate(threeDaysAgo);
    assertEquals("3 days ago", result);
  }

  @Test
  void shouldReturn3MonthsAgoWhenCommentWasCreated3MonthsAgo() throws Exception {
    when(timeProvider.getCurrentDate()).thenReturn(LocalDate.of(2020, 12, 24));
    LocalDate threeMonthsAgo = timeProvider.getCurrentDate().minusMonths(3);
    String result = cut.getDiffBetweenCreationDate(threeMonthsAgo);
    assertEquals("3 months ago", result);
  }
}
