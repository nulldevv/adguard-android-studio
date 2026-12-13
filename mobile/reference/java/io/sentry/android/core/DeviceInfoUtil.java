package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import io.sentry.DateUtils2;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.CpuInfoUtils;
import io.sentry.android.core.internal.util.DeviceOrientations;
import io.sentry.android.core.internal.util.RootChecker;
import io.sentry.protocol.Device;
import io.sentry.protocol.OperatingSystem;
import java.io.File;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.android.core.a0, reason: use source file name */
/* JADX INFO: compiled from: DeviceInfoUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DeviceInfoUtil {

    /* JADX INFO: renamed from: h */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile DeviceInfoUtil f34448h;

    /* JADX INFO: renamed from: a */
    public final Context f34449a;

    /* JADX INFO: renamed from: b */
    public final SentryAndroidOptions f34450b;

    /* JADX INFO: renamed from: c */
    public final BuildInfoProvider f34451c;

    /* JADX INFO: renamed from: d */
    public final Boolean f34452d;

    /* JADX INFO: renamed from: e */
    public final ContextUtils2.a f34453e;

    /* JADX INFO: renamed from: f */
    public final OperatingSystem f34454f;

    /* JADX INFO: renamed from: g */
    public final Long f34455g;

    /* JADX INFO: renamed from: io.sentry.android.core.a0$a */
    /* JADX INFO: compiled from: DeviceInfoUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34456a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.a.values().length];
            f34456a = iArr;
            try {
                iArr[IConnectionStatusProvider.a.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34456a[IConnectionStatusProvider.a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public DeviceInfoUtil(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f34449a = context;
        this.f34450b = sentryAndroidOptions;
        BuildInfoProvider buildInfoProvider = new BuildInfoProvider(sentryAndroidOptions.getLogger());
        this.f34451c = buildInfoProvider;
        CpuInfoUtils.m30998a().m31000c();
        this.f34454f = m30882t();
        this.f34452d = buildInfoProvider.m30810f();
        this.f34453e = ContextUtils2.m30840q(context, sentryAndroidOptions.getLogger(), buildInfoProvider);
        ActivityManager.MemoryInfo memoryInfoM30832i = ContextUtils2.m30832i(context, sentryAndroidOptions.getLogger());
        if (memoryInfoM30832i != null) {
            this.f34455g = Long.valueOf(memoryInfoM30832i.totalMem);
        } else {
            this.f34455g = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Float m30863c(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static DeviceInfoUtil m30864i(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f34448h == null) {
            synchronized (DeviceInfoUtil.class) {
                try {
                    if (f34448h == null) {
                        f34448h = new DeviceInfoUtil(ContextUtils2.m30824a(context), sentryAndroidOptions);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f34448h;
    }

    /* JADX INFO: renamed from: r */
    public static Boolean m30865r(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z9 = true;
            if (intExtra != 1 && intExtra != 2) {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Device m30866a(boolean z9, boolean z10) {
        Device device = new Device();
        if (this.f34450b.isSendDefaultPii()) {
            device.m32059g0(ContextUtils2.m30828e(this.f34449a));
        }
        device.m32055c0(Build.MANUFACTURER);
        device.m32043Q(Build.BRAND);
        device.m32048V(ContextUtils2.m30830g(this.f34450b.getLogger()));
        device.m32057e0(Build.MODEL);
        device.m32058f0(Build.ID);
        device.m32039M(ContextUtils2.m30827d(this.f34451c));
        device.m32061i0(m30874k());
        Boolean bool = this.f34452d;
        if (bool != null) {
            device.m32068p0(bool);
        }
        DisplayMetrics displayMetricsM30829f = ContextUtils2.m30829f(this.f34449a, this.f34450b.getLogger());
        if (displayMetricsM30829f != null) {
            device.m32067o0(Integer.valueOf(displayMetricsM30829f.widthPixels));
            device.m32066n0(Integer.valueOf(displayMetricsM30829f.heightPixels));
            device.m32064l0(Float.valueOf(displayMetricsM30829f.density));
            device.m32065m0(Integer.valueOf(displayMetricsM30829f.densityDpi));
        }
        device.m32042P(m30869e());
        device.m32070r0(m30876m());
        if (device.m32036J() == null) {
            device.m32051Y(m30870f());
        }
        Locale locale = Locale.getDefault();
        if (device.m32037K() == null) {
            device.m32052Z(locale.getLanguage());
        }
        if (device.m32038L() == null) {
            device.m32053a0(locale.toString());
        }
        List<Integer> listM31000c = CpuInfoUtils.m30998a().m31000c();
        if (!listM31000c.isEmpty()) {
            device.m32063k0(Double.valueOf(((Integer) Collections.max(listM31000c)).doubleValue()));
            device.m32062j0(Integer.valueOf(listM31000c.size()));
        }
        device.m32056d0(this.f34455g);
        if (z9 && this.f34450b.isCollectAdditionalContext()) {
            m30883u(device, z10);
        }
        return device;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m30867b() {
        return ContextUtils2.m30839p(this.f34449a, this.f34451c, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* JADX INFO: renamed from: d */
    public final Float m30868d(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting battery temperature.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Date m30869e() {
        try {
            return DateUtils2.m31812d(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e10) {
            this.f34450b.getLogger().mo30035a(SentryLevel.ERROR, e10, "Error getting the device's boot time.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m30870f() {
        try {
            return Installation.m30901a(this.f34449a);
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final File m30871g(File file) {
        File[] externalFilesDirs = this.f34449a.getExternalFilesDirs(null);
        if (externalFilesDirs != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            for (File file2 : externalFilesDirs) {
                if (file2 != null && (absolutePath == null || absolutePath.isEmpty() || !file2.getAbsolutePath().contains(absolutePath))) {
                    return file2;
                }
            }
        } else {
            this.f34450b.getLogger().mo30037c(SentryLevel.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final StatFs m30872h(File file) {
        if (m30881s()) {
            this.f34450b.getLogger().mo30037c(SentryLevel.INFO, "External storage is not mounted or emulated.", new Object[0]);
            return null;
        }
        File fileM30871g = m30871g(file);
        if (fileM30871g != null) {
            return new StatFs(fileM30871g.getPath());
        }
        this.f34450b.getLogger().mo30037c(SentryLevel.INFO, "Not possible to read external files directory", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public OperatingSystem m30873j() {
        return this.f34454f;
    }

    /* JADX INFO: renamed from: k */
    public final Device.b m30874k() {
        Device.b bVarM31002a;
        Throwable th;
        try {
            bVarM31002a = DeviceOrientations.m31002a(this.f34449a.getResources().getConfiguration().orientation);
            if (bVarM31002a == null) {
                try {
                    this.f34450b.getLogger().mo30037c(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting device orientation.", th);
                    return bVarM31002a;
                }
            }
        } catch (Throwable th3) {
            bVarM31002a = null;
            th = th3;
        }
        return bVarM31002a;
    }

    /* JADX INFO: renamed from: l */
    public ContextUtils2.a m30875l() {
        return this.f34453e;
    }

    /* JADX INFO: renamed from: m */
    public final TimeZone m30876m() {
        if (this.f34451c.m30808d() >= 24) {
            LocaleList locales = this.f34449a.getResources().getConfiguration().getLocales();
            if (!locales.isEmpty()) {
                return Calendar.getInstance(locales.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    /* JADX INFO: renamed from: n */
    public final Long m30877n(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting total external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final Long m30878o(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting total internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final Long m30879p(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting unused external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final Long m30880q(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f34450b.getLogger().mo30036b(SentryLevel.ERROR, "Error getting unused internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m30881s() {
        String externalStorageState = Environment.getExternalStorageState();
        return ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) && !Environment.isExternalStorageEmulated();
    }

    /* JADX INFO: renamed from: t */
    public OperatingSystem m30882t() {
        OperatingSystem operatingSystem = new OperatingSystem();
        operatingSystem.m32126j("Android");
        operatingSystem.m32129m(Build.VERSION.RELEASE);
        operatingSystem.m32124h(Build.DISPLAY);
        String strM30831h = ContextUtils2.m30831h(this.f34450b.getLogger());
        if (strM30831h != null) {
            operatingSystem.m32125i(strM30831h);
        }
        if (this.f34450b.isEnableRootCheck()) {
            operatingSystem.m32127k(Boolean.valueOf(new RootChecker(this.f34449a, this.f34451c, this.f34450b.getLogger()).m31015e()));
        }
        return operatingSystem;
    }

    /* JADX INFO: renamed from: u */
    public final void m30883u(Device device, boolean z9) {
        Boolean bool;
        Intent intentM30867b = m30867b();
        if (intentM30867b != null) {
            device.m32040N(m30863c(intentM30867b, this.f34450b));
            device.m32044R(m30865r(intentM30867b, this.f34450b));
            device.m32041O(m30868d(intentM30867b));
        }
        int i10 = a.f34456a[this.f34450b.getConnectionStatusProvider().mo30250b().ordinal()];
        if (i10 != 1) {
            bool = i10 != 2 ? null : Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        device.m32060h0(bool);
        ActivityManager.MemoryInfo memoryInfoM30832i = ContextUtils2.m30832i(this.f34449a, this.f34450b.getLogger());
        if (memoryInfoM30832i != null && z9) {
            device.m32049W(Long.valueOf(memoryInfoM30832i.availMem));
            device.m32054b0(Boolean.valueOf(memoryInfoM30832i.lowMemory));
        }
        File externalFilesDir = this.f34449a.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            StatFs statFs = new StatFs(externalFilesDir.getPath());
            device.m32069q0(m30878o(statFs));
            device.m32050X(m30880q(statFs));
        }
        StatFs statFsM30872h = m30872h(externalFilesDir);
        if (statFsM30872h != null) {
            device.m32047U(m30877n(statFsM30872h));
            device.m32046T(m30879p(statFsM30872h));
        }
        if (device.m32035I() == null) {
            device.m32045S(this.f34450b.getConnectionStatusProvider().mo30249a());
        }
    }
}
