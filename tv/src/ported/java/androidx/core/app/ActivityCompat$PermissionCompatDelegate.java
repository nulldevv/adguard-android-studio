package androidx.core.app;

/** ActivityCompat.java */
public interface ActivityCompat$PermissionCompatDelegate {
    boolean onActivityResult(android.app.Activity activity, int value, int value2, android.content.Intent intent);

    boolean requestPermissions(android.app.Activity activity, String[] array, int value);
}
