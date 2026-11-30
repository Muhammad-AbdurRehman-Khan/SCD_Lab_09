package Task01;

/** Strategy for one report format. Add a new format by adding a new class. */
public interface ReportFormatter {
    String type();

    String format(String content);
}
