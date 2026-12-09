package com.learn.java.dates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormattingLocalDateExample {

    public static void parseLocalDate(){

        String dateStr = "2018-04-28";
        LocalDate localDate = LocalDate.parse(dateStr);
        System.out.println("LocalDate   : " + localDate);

        LocalDate localDate1 = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println("LocalDate 1 : " + localDate1);

        String dateStr1 = "20180428";
        LocalDate localDate2 = LocalDate.parse(dateStr1, DateTimeFormatter.BASIC_ISO_DATE);
        System.out.println("localDate2 : " + localDate2);

        /**
         * Custom system defined format
         */
        String dateStr2 = "2018|04|28";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy|MM|dd");
        LocalDate localDate3 = LocalDate.parse(dateStr2, dateTimeFormatter);
        System.out.println("localDate3 : " + localDate3);

        String dateStr3 = "2018*04*28";
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyy*MM*dd");
        LocalDate localDate4 = LocalDate.parse(dateStr3, dateTimeFormatter1);
        System.out.println("localDate4 : " + localDate4);
    }


    public static void formatLocalDate(){
        //DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd|MM|yyyy");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("YYYY|MM|dd");
        LocalDate localDate = LocalDate.now();
        String formattedDate = localDate.format(dateTimeFormatter);
        System.out.println("formattedDate : " + formattedDate);


        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("YYYY*MM*dd");

        String formattedDate1 = localDate.format(dateTimeFormatter1);
        System.out.println("formattedDate1 : " + formattedDate1);


    }


    static void main() {

        System.out.println("-----ParseLocalDate-----");
        parseLocalDate();

        System.out.println("-----FormatLocalDate-----");
        formatLocalDate();
    }
}
