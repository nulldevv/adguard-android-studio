package androidx.core.content;

import W4.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.PackageManagerCompat$Api30Impl;
import androidx.core.os.UserManagerCompat;
import io.sentry.android.core.w0;
import java.util.Iterator;
import java.util.concurrent.Executors;

public final class PackageManagerCompat {
    public static final String ACTION_PERMISSION_REVOCATION_SETTINGS = "android.intent.action.AUTO_REVOKE_PERMISSIONS";
    public static final String LOG_TAG = "PackageManagerCompat";

    private PackageManagerCompat() {
    }

    public static boolean areUnusedAppRestrictionsAvailable(PackageManager packageManager) {
        int number = VERSION.SDK_INT;
        boolean flag = false;
        boolean flag2 = number >= 30;

        boolean flag3 = number < 30;

        boolean flag4 = getPermissionRevocationVerifierApp(packageManager) != null;

        if (!flag2) {
            if (!flag3) {
                return flag;
            }

            if (!flag4) {
                return flag;
            }
        }

        return true;
    }

    public static String getPermissionRevocationVerifierApp(PackageManager packageManager) {
        Intent intent = new Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS");
        String text = null;
        Iterator iterator = packageManager.queryIntentActivities(intent.setData(Uri.fromParts("package", "com.example", null)), 0).iterator();

        while (iterator.hasNext()) {
            String text2 = ((ResolveInfo)iterator.next()).activityInfo.packageName;
            if (packageManager.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", text2) == 0) {
                if (text != null) {
                    return text;
                }

                text = text2;
            }
        }

        return text;
    }

    public static a getUnusedAppRestrictionsStatus(Context context) {
        ResolvableFuture resolvableFuture = ResolvableFuture.create();
        boolean flag = UserManagerCompat.isUserUnlocked(context);
        Integer integer = 0;
        if (!flag) {
            resolvableFuture.set(integer);
            w0.d("PackageManagerCompat", "User is in locked direct boot mode");
            return resolvableFuture;
        } else if (!areUnusedAppRestrictionsAvailable(context.getPackageManager())) {
            resolvableFuture.set(1);
            return resolvableFuture;
        } else {
            int applicationInfo = context.getApplicationInfo().targetSdkVersion;
            if (applicationInfo < 30) {
                resolvableFuture.set(integer);
                w0.d("PackageManagerCompat", "Target SDK version below API 30");
                return resolvableFuture;
            } else {
                int number = VERSION.SDK_INT;
                byte octet = 2;
                byte octet2 = 4;
                if (number >= 31) {
                    if (PackageManagerCompat$Api30Impl.areUnusedAppRestrictionsEnabled(context)) {
                        if (applicationInfo >= 31) {
                            octet2 = 5;
                        }

                        resolvableFuture.set(Integer.valueOf(octet2));
                    } else {
                        resolvableFuture.set(2);
                    }

                    return resolvableFuture;
                } else if (number == 30) {
                    octet2 = octet;
                    if (PackageManagerCompat$Api30Impl.areUnusedAppRestrictionsEnabled(context)) {
                        octet2 = 4;
                    }

                    resolvableFuture.set(Integer.valueOf(octet2));
                    return resolvableFuture;
                } else {
                    UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection = new UnusedAppRestrictionsBackportServiceConnection(context);
                    resolvableFuture.addListener(new v(unusedAppRestrictionsBackportServiceConnection), Executors.newSingleThreadExecutor());
                    unusedAppRestrictionsBackportServiceConnection.connectAndFetchResult(resolvableFuture);
                    return resolvableFuture;
                }
            }
        }
    }
}
