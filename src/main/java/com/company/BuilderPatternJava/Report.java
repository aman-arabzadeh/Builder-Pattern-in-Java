package com.company.BuilderPatternJava;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.LocalDate;
// Builder Pattern a creational design pattern for constructing complex objects step by step by chaining.
public class Report {
    private LocalDate date;
    private String title;
    private String description;
    private ReportFormat reportType;
    private  final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    public static final CsvMapper CSV_MAPPER =(CsvMapper) new CsvMapper()
            .registerModule(new JavaTimeModule());
    private final CsvSchema CSV_SCHEMA = CSV_MAPPER
            .schemaFor(Report.class)
            .withoutQuoteChar()
            .withColumnSeparator(';');


    public Report(Builder builder) {
        this.date = builder.date;
        this.title = builder.title;
        this.description = builder.description;
        this.reportType = builder.reportType;
    }

    public Report() {
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public ReportFormat getReportType() {
        return reportType;
    }

    public String toJSON2(){
        try {
            return MAPPER.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            return e.getMessage();
        }
    }

    public String toJSON() {
        return """
                {
                "title": "%s",
                "description": "%s",
                "date": "%s",
                "reportType": "%s"
                }
                """.formatted(title, description, date, reportType);
    }


    public String toCSV() {
        try {
            return CSV_MAPPER.writer(CSV_SCHEMA).writeValueAsString(this);
        } catch (JsonProcessingException e) {
            return e.getMessage();
        }
    }


    @Override
    public String toString() {
        return "Rapport Datum: " + date + "\n" +
                "Rapport Titel: " + this.title + "\n" +
                "Rapport Beskrivning: " + description + "\n" +
                "Rapport Typ: " + reportType + "\n";
    }


    public static class Builder {
        private LocalDate date;
        private String title;
        private String description;
        private ReportFormat reportType;

        public Builder medDatum(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder medTitel(String title) {
            this.title = title;
            return this;
        }

        public Builder medBeskrivning(String description) {
            this.description = description;
            return this;
        }

        public Builder medReportType(ReportFormat reportType) {
            this.reportType = reportType;
            return this;
        }

        public Report build() {
            if (title == null || date == null || reportType == null) {
                throw new NullPointerException("Titel, Datum och Rapporttyp får inte vara tomma");
            }
            return new Report(this);
        }
    }


}
