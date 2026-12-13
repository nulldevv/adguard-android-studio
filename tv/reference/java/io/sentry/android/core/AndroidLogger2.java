package io.sentry.android.core;

import android.util.Log;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* JADX INFO: renamed from: io.sentry.android.core.u, reason: use source file name */
/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidLogger2 implements ILogger {

    /* JADX INFO: renamed from: a */
    public final String f14845a;

    /* JADX INFO: renamed from: io.sentry.android.core.u$a */
    /* JADX INFO: compiled from: AndroidLogger.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14846a;

        static {
            int[] iArr = new int[SentryLevel.values().length];
            f14846a = iArr;
            try {
                iArr[SentryLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14846a[SentryLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14846a[SentryLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14846a[SentryLevel.FATAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14846a[SentryLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public AndroidLogger2() {
        this("Sentry");
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo15855a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            mo15856b(sentryLevel, str, th);
        } else {
            mo15856b(sentryLevel, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo15856b(SentryLevel sentryLevel, String str, Throwable th) {
        int i9 = a.f14846a[sentryLevel.ordinal()];
        if (i9 == 1) {
            Log.i(this.f14845a, str, th);
            return;
        }
        if (i9 == 2) {
            Log.w(this.f14845a, str, th);
            return;
        }
        if (i9 == 3) {
            Log.e(this.f14845a, str, th);
        } else if (i9 != 4) {
            Log.d(this.f14845a, str, th);
        } else {
            Log.wtf(this.f14845a, str, th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo15857c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            Log.println(m16935e(sentryLevel), this.f14845a, str);
        } else {
            Log.println(m16935e(sentryLevel), this.f14845a, String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo15858d(SentryLevel sentryLevel) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final int m16935e(SentryLevel sentryLevel) {
        int i9 = a.f14846a[sentryLevel.ordinal()];
        if (i9 == 1) {
            return 4;
        }
        if (i9 != 2) {
            return i9 != 4 ? 3 : 7;
        }
        return 5;
    }

    public AndroidLogger2(String str) {
        this.f14845a = str;
    }
}
