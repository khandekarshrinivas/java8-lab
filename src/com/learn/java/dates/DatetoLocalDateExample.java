package com.learn.java.dates;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.ChronoField;
import java.util.Date;

public class DatetoLocalDateExample {

     static void main(String[] args) {

        /**
         *  java.util.Date to LocalDate and vice versa
         */
        Date date = new Date();
        System.out.println("Date = " + date);
        System.out.println("converted Local Date : " + date.toInstant().atZone(ZoneId.of("America/Chicago")).toLocalDate());

        LocalDate localDate = LocalDate.now();
        Date date1 = Date.from(localDate.atTime(LocalTime.now()).atZone(ZoneId.systemDefault()).toInstant());
        System.out.println("java.util.date is : " + date1);

        /**
         *  java.sql.Date to LocalDate and vice versa
         */

        java.sql.Date date2 = java.sql.Date.valueOf(localDate);
        System.out.println("java.sql.date is : " + date2);

        LocalDate localDate2 = date2.toLocalDate();
        System.out.println("converted Local Date : " + localDate2);

    }
}
