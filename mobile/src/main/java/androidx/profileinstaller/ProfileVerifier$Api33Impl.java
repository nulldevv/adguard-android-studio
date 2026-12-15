package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.PackageInfoFlags;

/** ProfileVerifier.java */
class ProfileVerifier$Api33Impl {
    private ProfileVerifier$Api33Impl() {
    }

    public static PackageInfo getPackageInfo(PackageManager packageManager, Context context) throws android.content.pm.PackageManager.NameNotFoundException {
        return packageManager.getPackageInfo(context.getPackageName(), PackageInfoFlags.of(0L));
    }
}
