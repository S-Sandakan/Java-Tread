public class App {
    public static void main(String[] args) {
        MetricsRegistry.INSTANCE.record("requests", 1);
    }
}