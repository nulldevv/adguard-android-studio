package io.sentry.android.core;

import android.util.Log;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* JADX INFO: renamed from: io.sentry.android.core.u, reason: use source file name */
/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidLogger2 implements ILogger {

    /* JADX INFO: renamed from: a */
    public final String f34697a;

    /* JADX INFO: renamed from: io.sentry.android.core.u$a */
    /* JADX INFO: compiled from: AndroidLogger.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34698a;

        static {
            int[] iArr = new int[SentryLevel.values().length];
            f34698a = iArr;
            try {
                iArr[SentryLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34698a[SentryLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34698a[SentryLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34698a[SentryLevel.FATAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34698a[SentryLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public AndroidLogger2() {
        this("Sentry");
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30035a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            mo30036b(sentryLevel, str, th);
        } else {
            mo30036b(sentryLevel, String.format(str, objArr), th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30036b(SentryLevel sentryLevel, String str, Throwable th) {
        int i10 = a.f34698a[sentryLevel.ordinal()];
        if (i10 == 1) {
            Log.i(this.f34697a, str, th);
            return;
        }
        if (i10 == 2) {
            Log.w(this.f34697a, str, th);
            return;
        }
        if (i10 == 3) {
            Log.e(this.f34697a, str, th);
        } else if (i10 != 4) {
            Log.d(this.f34697a, str, th);
        } else {
            Log.wtf(this.f34697a, str, th);
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30037c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            Log.println(m31114e(sentryLevel), this.f34697a, str);
        } else {
            Log.println(m31114e(sentryLevel), this.f34697a, String.format(str, objArr));
        }
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30038d(SentryLevel sentryLevel) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final int m31114e(SentryLevel sentryLevel) {
        int i10 = a.f34698a[sentryLevel.ordinal()];
        if (i10 == 1) {
            return 4;
        }
        if (i10 != 2) {
            return i10 != 4 ? 3 : 7;
        }
        return 5;
    }

    public AndroidLogger2(String str) {
        this.f34697a = str;
    }
}
