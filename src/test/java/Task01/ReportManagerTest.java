package Task01;

import Task01.PdfReportFormatter;
import Task01.ReportManager;
import Task01.CsvReportFormatter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ReportManagerTest {
    private final List<String> sent = new ArrayList<>();
    private final ReportManager manager = new ReportManager(
            (recipient, message) -> sent.add(recipient + "|" + message),
            List.of(new PdfReportFormatter(), new CsvReportFormatter()));

    @Test
    void generate_sendsJoinedDataThroughInjectedNotifier() {
        manager.generate("PDF", List.of("a", "b"), true);

        assertEquals(List.of("admin@company.com|a,b"), sent);
    }

    @Test
    void generate_rejectsNullAndUnknownType() {
        assertThrows(NullPointerException.class,
                () -> manager.generate(null, List.of(), true));
        assertThrows(IllegalArgumentException.class,
                () -> manager.generate("XML", List.of(), true));
        assertEquals(List.of(), sent);
    }
}
