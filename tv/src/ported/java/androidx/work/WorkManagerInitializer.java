package androidx.work;

/** WorkManagerInitializer.java */
public final class WorkManagerInitializer implements androidx.startup.Initializer {
    private static final String TAG;

    static {
        String text = androidx.work.Logger.tagWithPrefix("WrkMgrInitializer");
        TAG = text;
    }

    public WorkManagerInitializer() {}

    public androidx.work.WorkManager createTyped(android.content.Context context) {
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.WorkManagerInitializer.TAG;
        logger.debug(text, "Initializing WorkManager with default configuration.");
        androidx.work.Configuration$Builder builder = new androidx.work.Configuration$Builder();
        androidx.work.Configuration configuration = builder.build();
        androidx.work.WorkManager.initialize(context, configuration);
        return androidx.work.WorkManager.getInstance(context);
    }

    public Object create(android.content.Context context) {
        androidx.work.WorkManager workManager = this.createTyped(context);
        return workManager;
    }

    public java.util.List dependencies() {
        return java.util.Collections.emptyList();
    }
}
