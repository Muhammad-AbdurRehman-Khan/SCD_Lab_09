package Task01;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReportManager {
    private static final String ADMIN_EMAIL = "admin@company.com";

    private final Map<String, ReportFormatter> formatters;
    private final Notifier notifier;

    // Smell 4 fixed: dependencies are injected, so tests can pass fakes.
    public ReportManager(Notifier notifier, List<ReportFormatter> formatters) {
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
        Objects.requireNonNull(formatters, "formatters must not be null");
        this.formatters = formatters.stream()
                .collect(Collectors.toMap(ReportFormatter::type, Function.identity()));
    }

    public void generate(String type, List<String> data, boolean sendEmail) {
        // Smell 2 fixed: fail fast with a clear message.
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(data, "data must not be null");

        // Smell 3 fixed: lookup replaces the PDF/CSV if-else chain.
        ReportFormatter formatter = formatters.get(type);
        if (formatter == null) {
            throw new IllegalArgumentException("Unsupported report type: " + type);
        }

        // Smell 1 fixed: no repeated String concatenation in a loop.
        String content = String.join(",", data);
        System.out.println(formatter.format(content));

        if (sendEmail) {
            notifier.send(ADMIN_EMAIL, content);
        }
    }
}
