package Task01;

/** Production adapter. It only simulates sending by printing to the console. */
public class EmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Email sent to " + recipient + ": " + message);
    }
}
