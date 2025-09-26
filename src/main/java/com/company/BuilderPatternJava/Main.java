package com.company.BuilderPatternJava;

import java.time.LocalDate;
import java.time.Month;

public class Main{
    public static void main(String[] args) {
        var rapport = new Report.Builder()
                .medBeskrivning("Beskrivningen handlar om dagens nyheter")
                .medDatum(LocalDate.of(1999, Month.DECEMBER, 31))
                .medReportType(ReportFormat.PDF)
                .medTitel("Nyårsafton och den sista dagen på 1900-talet,")
                .build();
        System.out.println(rapport);
        System.out.println("\n Custom formatter");
        System.out.println(rapport.toJSON());
        System.out.println("\n Jackson  JSON formatter");
        System.out.println(rapport.toJSON2());
        System.out.println("Jackson CSV Formatter");
        System.out.println(rapport.toCSV());
    }
}