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
import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceInfoUtil {

    /* JADX INFO: renamed from: h */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile DeviceInfoUtil f14596h;

    /* JADX INFO: renamed from: a */
    public final Context f14597a;

    /* JADX INFO: renamed from: b */
    public final SentryAndroidOptions f14598b;

    /* JADX INFO: renamed from: c */
    public final BuildInfoProvider f14599c;

    /* JADX INFO: renamed from: d */
    public final Boolean f14600d;

    /* JADX INFO: renamed from: e */
    public final ContextUtils2.a f14601e;

    /* JADX INFO: renamed from: f */
    public final OperatingSystem f14602f;

    /* JADX INFO: renamed from: g */
    public final Long f14603g;

    /* JADX INFO: renamed from: io.sentry.android.core.a0$a */
    /* JADX INFO: compiled from: DeviceInfoUtil.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14604a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.a.values().length];
            f14604a = iArr;
            try {
                iArr[IConnectionStatusProvider.a.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14604a[IConnectionStatusProvider.a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public DeviceInfoUtil(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f14597a = context;
        this.f14598b = sentryAndroidOptions;
        BuildInfoProvider buildInfoProvider = new BuildInfoProvider(sentryAndroidOptions.getLogger());
        this.f14599c = buildInfoProvider;
        CpuInfoUtils.m16818a().m16820c();
        this.f14602f = m16702t();
        this.f14600d = buildInfoProvider.m16630f();
        this.f14601e = ContextUtils2.m16660q(context, sentryAndroidOptions.getLogger(), buildInfoProvider);
        ActivityManager.MemoryInfo memoryInfoM16652i = ContextUtils2.m16652i(context, sentryAndroidOptions.getLogger());
        if (memoryInfoM16652i != null) {
            this.f14603g = Long.valueOf(memoryInfoM16652i.totalMem);
        } else {
            this.f14603g = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Float m16683c(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static DeviceInfoUtil m16684i(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f14596h == null) {
            synchronized (DeviceInfoUtil.class) {
                try {
                    if (f14596h == null) {
                        f14596h = new DeviceInfoUtil(ContextUtils2.m16644a(context), sentryAndroidOptions);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14596h;
    }

    /* JADX INFO: renamed from: r */
    public static Boolean m16685r(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z9 = true;
            if (intExtra != 1 && intExtra != 2) {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Device m16686a(boolean z9, boolean z10) {
        Device device = new Device();
        if (this.f14598b.isSendDefaultPii()) {
            device.m17879g0(ContextUtils2.m16648e(this.f14597a));
        }
        device.m17875c0(Build.MANUFACTURER);
        device.m17863Q(Build.BRAND);
        device.m17868V(ContextUtils2.m16650g(this.f14598b.getLogger()));
        device.m17877e0(Build.MODEL);
        device.m17878f0(Build.ID);
        device.m17859M(ContextUtils2.m16647d(this.f14599c));
        device.m17881i0(m16694k());
        Boolean bool = this.f14600d;
        if (bool != null) {
            device.m17888p0(bool);
        }
        DisplayMetrics displayMetricsM16649f = ContextUtils2.m16649f(this.f14597a, this.f14598b.getLogger());
        if (displayMetricsM16649f != null) {
            device.m17887o0(Integer.valueOf(displayMetricsM16649f.widthPixels));
            device.m17886n0(Integer.valueOf(displayMetricsM16649f.heightPixels));
            device.m17884l0(Float.valueOf(displayMetricsM16649f.density));
            device.m17885m0(Integer.valueOf(displayMetricsM16649f.densityDpi));
        }
        device.m17862P(m16689e());
        device.m17890r0(m16696m());
        if (device.m17856J() == null) {
            device.m17871Y(m16690f());
        }
        Locale locale = Locale.getDefault();
        if (device.m17857K() == null) {
            device.m17872Z(locale.getLanguage());
        }
        if (device.m17858L() == null) {
            device.m17873a0(locale.toString());
        }
        List<Integer> listM16820c = CpuInfoUtils.m16818a().m16820c();
        if (!listM16820c.isEmpty()) {
            device.m17883k0(Double.valueOf(((Integer) Collections.max(listM16820c)).doubleValue()));
            device.m17882j0(Integer.valueOf(listM16820c.size()));
        }
        device.m17876d0(this.f14603g);
        if (z9 && this.f14598b.isCollectAdditionalContext()) {
            m16703u(device, z10);
        }
        return device;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m16687b() {
        return ContextUtils2.m16659p(this.f14597a, this.f14599c, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* JADX INFO: renamed from: d */
    public final Float m16688d(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting battery temperature.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Date m16689e() {
        try {
            return DateUtils.m17632d(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e9) {
            this.f14598b.getLogger().mo15855a(SentryLevel.ERROR, e9, "Error getting the device's boot time.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m16690f() {
        try {
            return Installation.m16721a(this.f14597a);
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final File m16691g(File file) {
        File[] externalFilesDirs = this.f14597a.getExternalFilesDirs(null);
        if (externalFilesDirs != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            for (File file2 : externalFilesDirs) {
                if (file2 != null && (absolutePath == null || absolutePath.isEmpty() || !file2.getAbsolutePath().contains(absolutePath))) {
                    return file2;
                }
            }
        } else {
            this.f14598b.getLogger().mo15857c(SentryLevel.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final StatFs m16692h(File file) {
        if (m16701s()) {
            this.f14598b.getLogger().mo15857c(SentryLevel.INFO, "External storage is not mounted or emulated.", new Object[0]);
            return null;
        }
        File fileM16691g = m16691g(file);
        if (fileM16691g != null) {
            return new StatFs(fileM16691g.getPath());
        }
        this.f14598b.getLogger().mo15857c(SentryLevel.INFO, "Not possible to read external files directory", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public OperatingSystem m16693j() {
        return this.f14602f;
    }

    /* JADX INFO: renamed from: k */
    public final Device.b m16694k() {
        Device.b bVarM16822a;
        Throwable th;
        try {
            bVarM16822a = DeviceOrientations.m16822a(this.f14597a.getResources().getConfiguration().orientation);
            if (bVarM16822a == null) {
                try {
                    this.f14598b.getLogger().mo15857c(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting device orientation.", th);
                    return bVarM16822a;
                }
            }
        } catch (Throwable th3) {
            bVarM16822a = null;
            th = th3;
        }
        return bVarM16822a;
    }

    /* JADX INFO: renamed from: l */
    public ContextUtils2.a m16695l() {
        return this.f14601e;
    }

    /* JADX INFO: renamed from: m */
    public final TimeZone m16696m() {
        if (this.f14599c.m16628d() >= 24) {
            LocaleList locales = this.f14597a.getResources().getConfiguration().getLocales();
            if (!locales.isEmpty()) {
                return Calendar.getInstance(locales.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    /* JADX INFO: renamed from: n */
    public final Long m16697n(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting total external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final Long m16698o(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting total internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final Long m16699p(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting unused external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final Long m16700q(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f14598b.getLogger().mo15856b(SentryLevel.ERROR, "Error getting unused internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m16701s() {
        String externalStorageState = Environment.getExternalStorageState();
        return ("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) && !Environment.isExternalStorageEmulated();
    }

    /* JADX INFO: renamed from: t */
    public OperatingSystem m16702t() {
        OperatingSystem operatingSystem = new OperatingSystem();
        operatingSystem.m17946j("Android");
        operatingSystem.m17949m(Build.VERSION.RELEASE);
        operatingSystem.m17944h(Build.DISPLAY);
        String strM16651h = ContextUtils2.m16651h(this.f14598b.getLogger());
        if (strM16651h != null) {
            operatingSystem.m17945i(strM16651h);
        }
        if (this.f14598b.isEnableRootCheck()) {
            operatingSystem.m17947k(Boolean.valueOf(new RootChecker(this.f14597a, this.f14599c, this.f14598b.getLogger()).m16835e()));
        }
        return operatingSystem;
    }

    /* JADX INFO: renamed from: u */
    public final void m16703u(Device device, boolean z9) {
        Boolean bool;
        Intent intentM16687b = m16687b();
        if (intentM16687b != null) {
            device.m17860N(m16683c(intentM16687b, this.f14598b));
            device.m17864R(m16685r(intentM16687b, this.f14598b));
            device.m17861O(m16688d(intentM16687b));
        }
        int i9 = a.f14604a[this.f14598b.getConnectionStatusProvider().mo16070b().ordinal()];
        if (i9 != 1) {
            bool = i9 != 2 ? null : Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        device.m17880h0(bool);
        ActivityManager.MemoryInfo memoryInfoM16652i = ContextUtils2.m16652i(this.f14597a, this.f14598b.getLogger());
        if (memoryInfoM16652i != null && z9) {
            device.m17869W(Long.valueOf(memoryInfoM16652i.availMem));
            device.m17874b0(Boolean.valueOf(memoryInfoM16652i.lowMemory));
        }
        File externalFilesDir = this.f14597a.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            StatFs statFs = new StatFs(externalFilesDir.getPath());
            device.m17889q0(m16698o(statFs));
            device.m17870X(m16700q(statFs));
        }
        StatFs statFsM16692h = m16692h(externalFilesDir);
        if (statFsM16692h != null) {
            device.m17867U(m16697n(statFsM16692h));
            device.m17866T(m16699p(statFsM16692h));
        }
        if (device.m17855I() == null) {
            device.m17865S(this.f14598b.getConnectionStatusProvider().mo16069a());
        }
    }
}
