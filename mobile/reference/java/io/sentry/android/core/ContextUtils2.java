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
/* JADX INFO: loaded from: classes3.dex */
public final class ContextUtils2 {

    /* JADX INFO: renamed from: io.sentry.android.core.W$a */
    /* JADX INFO: compiled from: ContextUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final boolean f34438a;

        /* JADX INFO: renamed from: b */
        public final String f34439b;

        public a(boolean z9, String str) {
            this.f34438a = z9;
            this.f34439b = str;
        }

        /* JADX INFO: renamed from: a */
        public Map<String, String> m30842a() {
            HashMap map = new HashMap();
            map.put("isSideLoaded", String.valueOf(this.f34438a));
            String str = this.f34439b;
            if (str != null) {
                map.put("installerStore", str);
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m30824a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static ApplicationInfo m30825b(Context context, long j10, BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m30808d() >= 33 ? context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(j10)) : context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
    }

    /* JADX INFO: renamed from: c */
    public static String m30826c(Context context, ILogger iLogger) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 != 0) {
                return context.getString(i10);
            }
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            return charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error getting application name.", th);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public static String[] m30827d(BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m30808d() >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    /* JADX INFO: renamed from: e */
    public static String m30828e(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "device_name");
    }

    /* JADX INFO: renamed from: f */
    public static DisplayMetrics m30829f(Context context, ILogger iLogger) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error getting DisplayMetrics.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m30830g(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m30831h(ILogger iLogger) {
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
        } catch (IOException e10) {
            iLogger.mo30036b(SentryLevel.ERROR, "Exception while attempting to read kernel information", e10);
            return property;
        }
    }

    /* JADX INFO: renamed from: i */
    public static ActivityManager.MemoryInfo m30832i(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.mo30037c(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: j */
    public static PackageInfo m30833j(Context context, int i10, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        try {
            return buildInfoProvider.m30808d() >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(i10)) : context.getPackageManager().getPackageInfo(context.getPackageName(), i10);
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static PackageInfo m30834k(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        return m30833j(context, 0, iLogger, buildInfoProvider);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: l */
    public static String m30835l(PackageInfo packageInfo, BuildInfoProvider buildInfoProvider) {
        return buildInfoProvider.m30808d() >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : m30836m(packageInfo);
    }

    /* JADX INFO: renamed from: m */
    public static String m30836m(PackageInfo packageInfo) {
        return Integer.toString(packageInfo.versionCode);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m30837n() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public static Intent m30838o(Context context, SentryOptions sentryOptions, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return m30839p(context, new BuildInfoProvider(sentryOptions.getLogger()), broadcastReceiver, intentFilter);
    }

    @SuppressLint({"NewApi", "UnspecifiedRegisterReceiverFlag"})
    /* JADX INFO: renamed from: p */
    public static Intent m30839p(Context context, BuildInfoProvider buildInfoProvider, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return buildInfoProvider.m30808d() >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, 2) : context.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX INFO: renamed from: q */
    public static a m30840q(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        String str;
        try {
            PackageInfo packageInfoM30834k = m30834k(context, iLogger, buildInfoProvider);
            PackageManager packageManager = context.getPackageManager();
            if (packageInfoM30834k != null && packageManager != null) {
                str = packageInfoM30834k.packageName;
                try {
                    String installerPackageName = packageManager.getInstallerPackageName(str);
                    return new a(installerPackageName == null, installerPackageName);
                } catch (IllegalArgumentException unused) {
                    iLogger.mo30037c(SentryLevel.DEBUG, "%s package isn't installed.", str);
                    return null;
                }
            }
        } catch (IllegalArgumentException unused2) {
            str = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static void m30841r(PackageInfo packageInfo, BuildInfoProvider buildInfoProvider, App app) {
        app.m31966m(packageInfo.packageName);
        app.m31969p(packageInfo.versionName);
        app.m31965l(m30835l(packageInfo, buildInfoProvider));
        HashMap map = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i10 = 0; i10 < strArr.length; i10++) {
                String str = strArr[i10];
                map.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i10] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        app.m31971r(map);
    }
}
