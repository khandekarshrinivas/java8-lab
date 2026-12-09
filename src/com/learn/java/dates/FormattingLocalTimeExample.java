package com.learn.java.dates;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class FormattingLocalTimeExample {

    public static void parseLocalTime(){

        String timeStr0 = "14:33:33";
        LocalTime localTime0 = LocalTime.parse(timeStr0);
        System.out.println("localTime0   : " + localTime0);

        String timeStr = "13:00";
        LocalTime localTime = LocalTime.parse(timeStr);
        System.out.println("localTime   : " + localTime);

        LocalTime localTime1 = LocalTime.parse(timeStr, DateTimeFormatter.ISO_TIME);
        System.out.println("localTime1 : " + localTime1);


        /**
         * Custom system defined format
         */
        //H -> 24 hour time format
        //h-> 12 hour time format

        String timeStr1 = "13*00";
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH*mm");
        LocalTime localTime2 = LocalTime.parse(timeStr1, timeFormatter);
        System.out.println("LocalTime2 : " + localTime2);

        String timeStr2 = "13*00*33";
        DateTimeFormatter timeFormatter1 = DateTimeFormatter.ofPattern("HH*mm*ss");
        LocalTime localTime3 = LocalTime.parse(timeStr2, timeFormatter1);
        System.out.println("LocalTime3 : " + localTime3);

    }

    public static void formatLocalTime(){
        LocalTime localTime = LocalTime.of(19,30);
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        String timeStr = localTime.format(timeFormatter);
        System.out.println("Time " + timeStr);

        LocalTime localTime1 = LocalTime.of(19,30,45);
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("HH*mm*ss");
        String timeStr1 = localTime1.format(dateTimeFormatter1);
        System.out.println("Time1 " + timeStr1);
    }


    static void main() {

        System.out.println("-----ParseLocalTime-----");
        parseLocalTime();

        System.out.println("-----FormatLocalTime-----");
        formatLocalTime();
    }
}
