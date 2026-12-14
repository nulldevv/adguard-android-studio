package androidx.core.content.res;

/** ResourcesCompat.java */
public final class ResourcesCompat$ThemeCompat {
    private ResourcesCompat$ThemeCompat() {}

    public static void rebase(android.content.res.Resources.Theme theme) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            androidx.core.content.res.ResourcesCompat$ThemeCompat$Api23Impl.rebase(theme);
            return;
        }
        androidx.core.content.res.ResourcesCompat$ThemeCompat$Api29Impl.rebase(theme);
    }
}
