package com.learn.java.dates;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormattingLocalDateTimeExample {

    public static void parseLocalDateTime(){
        String dateTime = "2018-04-18T14:33:33";
        LocalDateTime localDateTime = LocalDateTime.parse(dateTime);
        System.out.println("LocalDateTime : " + localDateTime);


        LocalDateTime localDateTime1 = LocalDateTime.parse(dateTime, DateTimeFormatter.ISO_DATE_TIME);
        System.out.println("LocalDateTime1 : " + localDateTime1);

        /*
        * Custom Format
        * */
        String dateTime1 = "2018-04-1814|33|33";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-ddHH|mm|ss");
        LocalDateTime localDateTime2 = LocalDateTime.parse(dateTime1, dateTimeFormatter);
        System.out.println("LocalDateTime2 : "+localDateTime2);

        String dateTime2 = "2018-04-18abc14|33|33";
        DateTimeFormatter dateTimeFormatter1 = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'abc'HH|mm|ss");
        LocalDateTime localDateTime3 = LocalDateTime.parse(dateTime2, dateTimeFormatter1);
        System.out.println(("LocalDateTime3 : "+ localDateTime3));

        String dateTime3 = "2018-04-18T14|33|33";
        DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH|mm|ss");
        LocalDateTime localDateTime4 = LocalDateTime.parse(dateTime3, dateTimeFormatter2);
        System.out.println("LocalDateTime4 : "+localDateTime4);

    }

    public static void formatLocalDateTime(){
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'abc'HH|mm|ss");
        LocalDateTime localDateTime = LocalDateTime.now();
        String dateTimeStr = localDateTime.format(dateTimeFormatter);
        System.out.println("DateTime : " + dateTimeStr);
    }

    static void main() {
        System.out.println("---ParseLocalDateTime---");
        parseLocalDateTime();
        System.out.println("---FormatLocalDateTime---");
        formatLocalDateTime();
    }
}
