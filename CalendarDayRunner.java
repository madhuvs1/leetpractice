package com.mvs;

import java.util.*;

class YearResult{
    Map<Month, WeekDay> FirstWeekDaysOfMonth;
    WeekDay FirstDayOfFollowingMonth;
    YearResult(Map<Month, WeekDay> map, WeekDay FirstDayOfFollowingMonth){
        this.FirstWeekDaysOfMonth = map;
        this.FirstDayOfFollowingMonth = FirstDayOfFollowingMonth;
    }
}

enum Month {
    JANUARY(31),
    FEBRUARY(28),
    MARCH(31),
    APRIL(30),
    MAY(31),
    JUNE(30),
    JULY(31),
    AUGUST(31),
    SEPTEMBER(30),
    OCTOBER(31),
    NOVEMBER(30),
    DECEMBER(31);

    final int value;

    Month(int month) {
        this.value = month;
    }

    public int getValue() {
        return value;
    }
}

enum WeekDay {
    SUNDAY(1),
    MONDAY(2),
    TUESDAY(3),
    WEDNESDAY(4),
    THURSDAY(5),
    FRIDAY(6),
    SATURDAY(7);

    final int day;

    WeekDay(int day) {
        this.day = day;
    }

    static WeekDay getDay(int day) {
        for (WeekDay weekDay : WeekDay.values()) {
            if (weekDay.day == day) {
                return weekDay;
            }
        }
        throw new IllegalArgumentException();
    }
}

class CalendarDay {

    WeekDay getStartDayOfFollowingMonth(WeekDay firstWeekDayOfCurrenMonth, int daysRolloverToNextMonth) {
        return WeekDay.getDay((firstWeekDayOfCurrenMonth.day - 1 + daysRolloverToNextMonth) % 7 + 1);
    }

    void findFirstWeekDayOfAllMonthsForGivenYears() {
        int[] years = new int[]{2023, 2024};
        WeekDay startingDayOfYear = WeekDay.SUNDAY;
        for (int year : years) {
            YearResult yearResult = getFirstWeekDaysOfMonthForAGivenYear(year, startingDayOfYear);
            for(Map.Entry<Month, WeekDay> entry:  yearResult.FirstWeekDaysOfMonth.entrySet()){
                System.out.printf("Year:%s Month:%s WeekDay:%s %n", year, entry.getKey(), entry.getValue());
            }
            startingDayOfYear = yearResult.FirstDayOfFollowingMonth;
        }
    }

    boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 4 == 0 && year % 100 != 0) {
            return true;
        }
        return false;
    }

    YearResult getFirstWeekDaysOfMonthForAGivenYear(int year, WeekDay startingDay) {
        Map<Month, WeekDay> weekDays = new LinkedHashMap<>();
        int daysInMonth;
        for (Month month : Month.values()) {
            if (month == Month.FEBRUARY)
                daysInMonth = isLeapYear(year) ? 29 : 28;
            else
                daysInMonth = month.getValue();
            weekDays.put(month, startingDay);
            startingDay = getStartDayOfFollowingMonth(startingDay, daysInMonth % 7);
        }
        return new YearResult(weekDays, startingDay);
    }

}

public class CalendarDayRunner {
    public static void main(String[] args) {
        new CalendarDay().findFirstWeekDayOfAllMonthsForGivenYears();
    }
}

