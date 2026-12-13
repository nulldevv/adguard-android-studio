package io.sentry.android.core.internal.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.util.Objects;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.m, reason: use source file name */
/* JADX INFO: compiled from: RootChecker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RootChecker {

    /* JADX INFO: renamed from: g */
    public static final Charset f14735g = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Context f14736a;

    /* JADX INFO: renamed from: b */
    public final BuildInfoProvider f14737b;

    /* JADX INFO: renamed from: c */
    public final ILogger f14738c;

    /* JADX INFO: renamed from: d */
    public final String[] f14739d;

    /* JADX INFO: renamed from: e */
    public final String[] f14740e;

    /* JADX INFO: renamed from: f */
    public final Runtime f14741f;

    public RootChecker(Context context, BuildInfoProvider buildInfoProvider, ILogger iLogger) {
        this(context, buildInfoProvider, iLogger, new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, Runtime.getRuntime());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16831a() {
        for (String str : this.f14739d) {
            try {
                if (new File(str).exists()) {
                    return true;
                }
            } catch (RuntimeException e9) {
                this.f14738c.mo15855a(SentryLevel.ERROR, e9, "Error when trying to check if root file %s exists.", str);
            }
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public final boolean m16832b(ILogger iLogger) {
        BuildInfoProvider buildInfoProvider = new BuildInfoProvider(iLogger);
        PackageManager packageManager = this.f14736a.getPackageManager();
        if (packageManager != null) {
            for (String str : this.f14740e) {
                try {
                    if (buildInfoProvider.m16628d() >= 33) {
                        packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                        return true;
                    }
                    packageManager.getPackageInfo(str, 0);
                    return true;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 A[PHI: r2
  0x0047: PHI (r2v3 java.lang.Process) = (r2v1 java.lang.Process), (r2v4 java.lang.Process) binds: [B:20:0x0045, B:25:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public final boolean m16833c() {
        Process processExec = null;
        try {
            try {
                processExec = this.f14741f.exec(new String[]{"/system/xbin/which", "su"});
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), f14735g));
                try {
                    boolean z9 = bufferedReader.readLine() != null;
                    bufferedReader.close();
                    processExec.destroy();
                    return z9;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th3;
            }
        } catch (IOException unused) {
            this.f14738c.mo15857c(SentryLevel.DEBUG, "SU isn't found on this Device.", new Object[0]);
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        } catch (Throwable th4) {
            this.f14738c.mo15856b(SentryLevel.DEBUG, "Error when trying to check if SU exists.", th4);
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16834d() {
        String strM16625a = this.f14737b.m16625a();
        return strM16625a != null && strM16625a.contains("test-keys");
    }

    /* JADX INFO: renamed from: e */
    public boolean m16835e() {
        return m16834d() || m16831a() || m16833c() || m16832b(this.f14738c);
    }

    public RootChecker(Context context, BuildInfoProvider buildInfoProvider, ILogger iLogger, String[] strArr, String[] strArr2, Runtime runtime) {
        this.f14736a = (Context) Objects.m18574c(context, "The application context is required.");
        this.f14737b = (BuildInfoProvider) Objects.m18574c(buildInfoProvider, "The BuildInfoProvider is required.");
        this.f14738c = (ILogger) Objects.m18574c(iLogger, "The Logger is required.");
        this.f14739d = (String[]) Objects.m18574c(strArr, "The root Files are required.");
        this.f14740e = (String[]) Objects.m18574c(strArr2, "The root packages are required.");
        this.f14741f = (Runtime) Objects.m18574c(runtime, "The Runtime is required.");
    }
}
