package androidx.core.content.res;

/** ConfigurationHelper.java */
public final class ConfigurationHelper {
    private ConfigurationHelper() {}

    public static int getDensityDpi(android.content.res.Resources resources) {
        android.content.res.Configuration configuration = resources.getConfiguration();
        return configuration.densityDpi;
    }
}
