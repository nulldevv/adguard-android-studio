package k2;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.PackageInfoFlags;

/** R8$$SyntheticClass */
public final class b {
    private b() {}

    public static PackageInfo a(PackageManager packageManager, String text, PackageInfoFlags packageInfoFlags) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getPackageInfo(text, packageInfoFlags);
    }
}
