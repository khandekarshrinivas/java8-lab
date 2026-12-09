package com.learn.java.dates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class LocalDateTimeExample {

    static void main(String[] args) {

        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("LocalDateTime : " + localDateTime);

        LocalDateTime localDateTime1 = LocalDateTime.of(1991, 9, 04, 11, 30, 45, 978);
        System.out.println("LocalDateTime1 : " + localDateTime1);

        LocalDateTime localDateTime2 = LocalDateTime.of(LocalDate.now(), LocalTime.now());
        System.out.println("LocalDateTime2 : " + localDateTime2);


        /**
         * Getting the time and date from LocalDateTime instance
         */
        System.out.println("-------------Getting the time and date from LocalDateTime instance-----------------");
        System.out.println("Hour : " + localDateTime.getHour());
        System.out.println("Minute : " + localDateTime.getMinute());
        System.out.println("GetDayOfMonth : " + localDateTime.getDayOfMonth());
        System.out.println("DAY_OF_MONTH : " + localDateTime.get(ChronoField.DAY_OF_MONTH));

        /**
         *  Modifying the values in Local Time
         */
        System.out.println("---------------Modifying the values in Local Time--------------------------");
        System.out.println("plusHours : " + localDateTime.plusHours(2));
        System.out.println("plusDays : " + localDateTime.plusDays(2));
        System.out.println("minusDays : " + localDateTime.minusDays(2));
        System.out.println("withMonth : " + localDateTime.withMonth(2));
        System.out.println("with : " + localDateTime.with(ChronoField.MONTH_OF_YEAR,3));
        System.out.println("firstDayOfNextMonth : " + localDateTime.with(TemporalAdjusters.firstDayOfNextMonth()));


        /**
         * Converting LocalDate,LocalTime to LocalDateTime and vice versa
         */
        System.out.println("------------Converting LocalDate,LocalTime to LocalDateTime and vice versa-------------");

        LocalDate localDate = LocalDate.now();
        System.out.println("atTime : "+ localDate.atTime(23,30));

        LocalTime localTime = LocalTime.now();
        System.out.println("atDate : "+ localTime.atDate(localDate));
        System.out.println("atStartOfDay : " + localDate.atStartOfDay());

        System.out.println("toLocalDate : " + localDateTime.toLocalDate());;
        System.out.println("toLocalTime : " + localDateTime.toLocalTime());;


    }
}
