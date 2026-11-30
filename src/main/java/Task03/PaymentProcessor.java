package Task03;

/** Simulates SLF4J MDC with a ThreadLocal, which is also per-thread context. */
public class PaymentProcessor {
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    public void charge(String txId, double amount) {
        try {
            TRACE_ID.set(txId); // like MDC.put("traceId", txId)
            log("Processing payment...");
            if (!Double.isFinite(amount) || amount <= 0) {
                throw new IllegalArgumentException("amount must be positive, but was " + amount);
            }
            log("Payment of " + amount + " successful.");
        } finally {
            log("Context Cleared");
            TRACE_ID.remove(); // like MDC.remove("traceId")
        }
    }

    private void log(String message) {
        System.out.println("[TraceID: " + TRACE_ID.get() + "] " + message);
    }

    static String currentTraceId() {
        return TRACE_ID.get();
    }
}
