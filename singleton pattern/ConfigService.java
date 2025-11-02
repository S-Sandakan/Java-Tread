public final class ConfigService {
    private static volatile ConfigService INSTANCE;

    // Example state
    private final String env;

    private ConfigService() {
        this.env = System.getProperty("app.env", "prod");
    }

    public static ConfigService getInstance() {
        if (INSTANCE == null) {                    // 1st check (no locking)
            synchronized (ConfigService.class) {
                if (INSTANCE == null) {            // 2nd check (with lock)
                    INSTANCE = new ConfigService();
                }
            }
        }
        return INSTANCE;
    }

    public String getEnv() {
        return env;
    }
}