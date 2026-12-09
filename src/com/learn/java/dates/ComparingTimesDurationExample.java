package com.learn.java.dates;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class ComparingTimesDurationExample {

    static void main(String[] args) {

        LocalTime localTime1 = LocalTime.of(7,20);
        LocalTime localTime2 = LocalTime.of(8, 20);

        long diff = localTime1.until(localTime2, ChronoUnit.MINUTES);
        System.out.println("Diff = " + diff);

        Duration duration = Duration.between(localTime1, localTime2);
        System.out.println("duration toMinutes = "+ duration.toMinutes());

        Duration duration1 = Duration.ofHours(3);
        System.out.println("duration toMinutes = "+ duration1.toMinutes());


        /**
         * LocalDateTime
         */
        LocalDateTime localDateTime = LocalDateTime.now();
        LocalDateTime localDateTime1 = LocalDateTime.of(2018,8,13,23,59);

        Duration duration3 = Duration.between(localDateTime,localDateTime1);

        System.out.println(duration3.toDays());

        /**
         * LocalDate - not supported
         */

        LocalDate localDate = LocalDate.now();
        LocalDate localDate1 = LocalDate.of(2018, 8,13);

        Duration duration4 = Duration.between(localDate,localDate1);
        System.out.println(duration4.toDays());




    }
}