package com.learn.java.dates;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;

public class LocalDateExample {

    static void main(String[] args) {

        LocalDate localDate = LocalDate.now();

        System.out.println("localDate : " + localDate);

        LocalDate localDate1 = LocalDate.of(1991,9,04);
        System.out.println("localDate1 : " + localDate1);

        LocalDate localDate2 = LocalDate.ofYearDay(2026,02);
        System.out.println("localDate2 : " + localDate2);

        /**
         * Get values from localDate
         */

        System.out.println("getMonth : " + localDate.getMonth());
        System.out.println("getMonthValue : " + localDate.getMonthValue());
        System.out.println("getDayOfWeek : " + localDate.getDayOfWeek());
        System.out.println("getDayOfYear : " + localDate.getDayOfYear());
        System.out.println("Day of Month using get :" +
                localDate.get(ChronoField.DAY_OF_MONTH));

        /**
         * Modifying Local Date
         */

        System.out.println("plus 2 Days : " + localDate.plusDays(2));
        System.out.println("plus 2 Months : " + localDate.plusMonths(2));
        System.out.println("minus 2 Days : " + localDate.minusDays(2));
        System.out.println("withYear : " +localDate.withYear(2019));
        System.out.println("with ChronoField : "
                +localDate.with(ChronoField.YEAR,2020));
        System.out.println("with TemporalAdjusters : "
                +localDate.with(TemporalAdjusters.firstDayOfNextMonth()));



    }
}
