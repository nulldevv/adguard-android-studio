package io.sentry.android.core;

import android.os.Build;
import androidx.core.os.EnvironmentCompat;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.android.core.T, reason: use source file name */
/* JADX INFO: compiled from: BuildInfoProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildInfoProvider {

    /* JADX INFO: renamed from: a */
    public final ILogger f34425a;

    public BuildInfoProvider(ILogger iLogger) {
        this.f34425a = (ILogger) Objects.m32754c(iLogger, "The ILogger object is required.");
    }

    /* JADX INFO: renamed from: a */
    public String m30805a() {
        return Build.TAGS;
    }

    /* JADX INFO: renamed from: b */
    public String m30806b() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: c */
    public String m30807c() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: d */
    public int m30808d() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: e */
    public String m30809e() {
        return Build.VERSION.RELEASE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX INFO: renamed from: f */
    public Boolean m30810f() {
        boolean z9;
        try {
            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                z9 = true;
            } else {
                String str = Build.FINGERPRINT;
                if (str.startsWith("generic") || str.startsWith(EnvironmentCompat.MEDIA_UNKNOWN)) {
                    z9 = true;
                } else {
                    String str2 = Build.HARDWARE;
                    if (str2.contains("goldfish") || str2.contains("ranchu")) {
                        z9 = true;
                    } else {
                        String str3 = Build.MODEL;
                        if (str3.contains("google_sdk") || str3.contains("Emulator") || str3.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
                            z9 = true;
                        } else {
                            String str4 = Build.PRODUCT;
                            if (str4.contains("sdk_google") || str4.contains("google_sdk") || str4.contains("sdk") || str4.contains("sdk_x86") || str4.contains("vbox86p") || str4.contains("emulator") || str4.contains("simulator")) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                        }
                    }
                }
            }
            return Boolean.valueOf(z9);
        } catch (Throwable th) {
            this.f34425a.mo30036b(SentryLevel.ERROR, "Error checking whether application is running in an emulator.", th);
            return null;
        }
    }
}
