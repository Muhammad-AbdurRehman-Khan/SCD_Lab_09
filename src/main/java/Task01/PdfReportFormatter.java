package Task01;

public class PdfReportFormatter implements ReportFormatter {
    @Override
    public String type() {
        return "PDF";
    }

    @Override
    public String format(String content) {
        return "Writing PDF: " + content;
    }
}
