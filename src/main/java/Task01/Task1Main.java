package Task01;

import java.util.List;

public class Task1Main {
    public static void main(String[] args) {
        ReportManager manager = new ReportManager(
                new EmailNotifier(),
                List.of(new PdfReportFormatter(), new CsvReportFormatter()));
        List<String> data = List.of("Ali", "Sara", "Usman");

        manager.generate("PDF", data, true);
        manager.generate("CSV", data, false);

        try {
            manager.generate(null, data, false);
        } catch (NullPointerException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            manager.generate("XML", data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
