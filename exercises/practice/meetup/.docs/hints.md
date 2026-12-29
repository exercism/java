# Hints

The `java.time` package can do most of the calendar work for you:

- Start from a `LocalDate` for the first day of the given month and year.
- [`TemporalAdjusters`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/TemporalAdjusters.html) has ready-made adjusters such as `firstInMonth`, `lastInMonth` and `dayOfWeekInMonth`, which cover the `first`, `second`, `third`, `fourth` and `last` weeks.
- For the `teenth` week, there is exactly one matching weekday between the 13th and the 19th of the month, so checking those seven days is enough.

The following resources may help you solve this exercise:

- [Date and Time (Oracle Java Tutorials)](https://docs.oracle.com/javase/tutorial/datetime/)
- [TemporalAdjusters (Java API documentation)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/TemporalAdjusters.html)
