package com.learn.java.dates;

import java.time.*;

public class ZoneDateTimeExample {

    static void main(String[] args) {

        ZonedDateTime zonedDateTime = ZonedDateTime.now(); //gets you this machines TimeZone
        System.out.println("zonedDateTime : " + zonedDateTime);

        ZoneOffset zoneOffset = zonedDateTime.getOffset();
        System.out.println("zoneOffset : " + zoneOffset);

        ZoneId zoneId = zonedDateTime.getZone();
        System.out.println("zoneId : " + zoneId.getId());

/*        System.out.println("getAvailableZoneIds : " + ZoneId.getAvailableZoneIds());

        ZoneId.getAvailableZoneIds()
                .stream()
                .forEach(zone -> {
                    System.out.println("zone : " + zone);
                });*/
        System.out.println("no Of Zones : " + ZoneId.getAvailableZoneIds().size());


        /**
         * Times in each zone
         */
        System.out.println("Chicago CST     : " + ZonedDateTime.now(ZoneId.of("America/Chicago")));
        System.out.println("Detroit EST     : " + ZonedDateTime.now(ZoneId.of("America/Detroit")));
        System.out.println("LA PST          : " + ZonedDateTime.now(ZoneId.of("America/Los_Angeles")));
        System.out.println("Denver MST      : " + ZonedDateTime.now(ZoneId.of("America/Denver")));
        System.out.println("India IST       : " + ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));

        System.out.println("ZonedDate Time using Clock : "
                + ZonedDateTime.now(Clock.system(ZoneId.of("Asia/Kolkata"))));

        /**
         * Local Date time using Zone Id.
         */
        System.out.println("Current Time of the Machine CST: " + LocalDateTime.now());

        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of("America/Detroit"));
        System.out.println("Detroit : " + localDateTime);

        LocalDateTime localDateTime1 = LocalDateTime.now(Clock.system(ZoneId.of("America/Detroit")));
        System.out.println("Detroit : " + localDateTime1);

        /**
         * LocalDateTime using Instant
         */
        LocalDateTime localDateTime2 = LocalDateTime.ofInstant(Instant.now(), ZoneId.systemDefault());
        System.out.println("Instant LocalDate time :" +localDateTime2);

        LocalDateTime localDateTime3 = LocalDateTime.ofInstant(Instant.now(), ZoneId.of("+05:30"));
        System.out.println("Instant LocalDate time :" +localDateTime3);

        /**
         * Convert LocalDateTime to ZonedDateTime
         */
        LocalDateTime localDateTime4 = LocalDateTime.now();
        System.out.println("localDateTime4 = " + localDateTime4);

        ZonedDateTime  zonedDateTime1 = localDateTime.atZone(ZoneId.of("America/Chicago"));
        System.out.println("zonedDateTime1 = " + zonedDateTime1);

        ZonedDateTime zonedDateTime2 = Instant.now().atZone(ZoneId.of("America/Detroit"));
        System.out.println("zonedDateTime2 = " + zonedDateTime2);

        /**
         * Convert LocalDateTime to OffsetDateTime
         */
        OffsetDateTime offsetDateTime = localDateTime.atOffset(ZoneOffset.of("-6"));
        System.out.println("OffsetDateTime = " +offsetDateTime);

    }
}
