package androidx.startup;

/** InitializationProvider.java */
public class InitializationProvider extends android.content.ContentProvider {
    public InitializationProvider() {
        super();
    }

    public final int delete(android.net.Uri uri, String text, String[] array) {
        IllegalStateException illegalStateException = new IllegalStateException("Not allowed.");
        throw illegalStateException;
    }

    public final String getType(android.net.Uri uri) {
        IllegalStateException illegalStateException = new IllegalStateException("Not allowed.");
        throw illegalStateException;
    }

    public final android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        IllegalStateException illegalStateException = new IllegalStateException("Not allowed.");
        throw illegalStateException;
    }

    public final boolean onCreate() {
        android.content.Context context = this.getContext();
        if (context == null) {
            androidx.startup.StartupException startupException = new androidx.startup.StartupException("Context cannot be null");
            throw startupException;
        }
        android.content.Context context2 = context.getApplicationContext();
        if (context2 == null) {
            return true;
        }
        androidx.startup.AppInitializer appInitializer = androidx.startup.AppInitializer.getInstance(context);
        appInitializer.discoverAndInitialize();
        return true;
    }

    public final android.database.Cursor query(android.net.Uri uri, String[] array, String text, String[] array2, String text2) {
        IllegalStateException illegalStateException = new IllegalStateException("Not allowed.");
        throw illegalStateException;
    }

    public final int update(android.net.Uri uri, android.content.ContentValues contentValues, String text, String[] array) {
        IllegalStateException illegalStateException = new IllegalStateException("Not allowed.");
        throw illegalStateException;
    }
}
