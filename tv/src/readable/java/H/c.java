package h;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;

/** R8$$SyntheticClass */
public final class c {
    private c() {}

    public static Resources a(PackageManager packageManager, ApplicationInfo applicationInfo, Configuration configuration) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getResourcesForApplication(applicationInfo, configuration);
    }
}
