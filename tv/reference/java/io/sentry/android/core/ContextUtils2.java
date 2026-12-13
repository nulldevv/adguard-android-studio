package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.App;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.W, reason: use source file name */
/* JADX INFO: compiled from: ContextUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ContextUtils2 {

    /* JADX INFO: renamed from: io.sentry.android.core.W$a */
    /* JADX INFO: compiled from: ContextUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final boolean f14586a;

        /* JADX INFO: renamed from: b */
        public final String f14587b;

        public a(boolean z9, String str) {
            this.f14586a = z9;
            this.f14587b = str;
        }

        /* JADX INFO: renamed from: a */
        public Map<String, String> m16662a() {
            HashMap map = new HashMap();
            map.put("isSideLoaded", String.valueOf(this.f14586a));
            String str = this.f14587b;
            if (str != null) {
                map.put("installerStore", str);
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m16644a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static ApplicationInfo m16645b(Context context, long j9, BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m16628d() >= 33 ? context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(j9)) : context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
    }

    /* JADX INFO: renamed from: c */
    public static String m16646c(Context context, ILogger iLogger) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i9 = applicationInfo.labelRes;
            if (i9 != 0) {
                return context.getString(i9);
            }
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            return charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error getting application name.", th);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public static String[] m16647d(BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m16628d() >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    /* JADX INFO: renamed from: e */
    public static String m16648e(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "device_name");
    }

    /* JADX INFO: renamed from: f */
    public static DisplayMetrics m16649f(Context context, ILogger iLogger) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error getting DisplayMetrics.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m16650g(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m16651h(ILogger iLogger) {
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (!file.canRead()) {
            return property;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            iLogger.mo15856b(SentryLevel.ERROR, "Exception while attempting to read kernel information", e9);
            return property;
        }
    }

    /* JADX INFO: renamed from: i */
    public static ActivityManager.MemoryInfo m16652i(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.mo15857c(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public static PackageInfo m16653j(Context context, int i9, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        try {
            return buildInfoProvider.m16628d() >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(i9)) : context.getPackageManager().getPackageInfo(context.getPackageName(), i9);
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static PackageInfo m16654k(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        return m16653j(context, 0, iLogger, buildInfoProvider);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: l */
    public static String m16655l(PackageInfo packageInfo, BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m16628d() >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : m16656m(packageInfo);
    }

    /* JADX INFO: renamed from: m */
    public static String m16656m(PackageInfo packageInfo) {
        return Integer.toString(packageInfo.versionCode);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m16657n() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public static Intent m16658o(Context context, SentryOptions sentryOptions, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return m16659p(context, new BuildInfoProvider(sentryOptions.getLogger()), broadcastReceiver, intentFilter);
    }

    @SuppressLint({"NewApi", "UnspecifiedRegisterReceiverFlag"})
    /* JADX INFO: renamed from: p */
    public static Intent m16659p(Context context, BuildInfoProvider buildInfoProvider, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return buildInfoProvider.m16628d() >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, 2) : context.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX INFO: renamed from: q */
    public static a m16660q(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        String str;
        try {
            PackageInfo packageInfoM16654k = m16654k(context, iLogger, buildInfoProvider);
            PackageManager packageManager = context.getPackageManager();
            if (packageInfoM16654k != null && packageManager != null) {
                str = packageInfoM16654k.packageName;
                try {
                    String installerPackageName = packageManager.getInstallerPackageName(str);
                    return new a(installerPackageName == null, installerPackageName);
                } catch (IllegalArgumentException unused) {
                    iLogger.mo15857c(SentryLevel.DEBUG, "%s package isn't installed.", str);
                    return null;
                }
            }
        } catch (IllegalArgumentException unused2) {
            str = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static void m16661r(PackageInfo packageInfo, BuildInfoProvider buildInfoProvider, App app) {
        app.m17786m(packageInfo.packageName);
        app.m17789p(packageInfo.versionName);
        app.m17785l(m16655l(packageInfo, buildInfoProvider));
        HashMap map = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i9 = 0; i9 < strArr.length; i9++) {
                String str = strArr[i9];
                map.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i9] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        app.m17791r(map);
    }
}
