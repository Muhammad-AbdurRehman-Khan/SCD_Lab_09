package Task01;

public class CsvReportFormatter implements ReportFormatter {
    @Override
    public String type() {
        return "CSV";
    }

    @Override
    public String format(String content) {
        return "Writing CSV: " + content;
    }
}
