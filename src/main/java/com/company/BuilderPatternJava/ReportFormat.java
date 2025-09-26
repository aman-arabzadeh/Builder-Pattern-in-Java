package com.company.BuilderPatternJava;

public enum ReportFormat {
    PDF("PDF"),
    EXCEL("EXCEL"),
    JSON("JSON"),
    CSV("CSV"),
    UNKNOWN("Unknown");
    final String type;

    ReportFormat(String type) {
        this.type = type;
    }
    String getType() {
        return type;
    }

    @Override
    public String toString() {
        return type;
    }
}
