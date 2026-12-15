package io.sentry.android.core;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.ApplicationInfoFlags;

/** R8$$SyntheticClass */
public final class V {
    private V() {}

    public static ApplicationInfo a(PackageManager packageManager, String text, ApplicationInfoFlags applicationInfoFlags) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getApplicationInfo(text, applicationInfoFlags);
    }
}
