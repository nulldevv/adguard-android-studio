package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.d, reason: use source file name */
/* JADX INFO: compiled from: ExceptionUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExceptionUtils {
    /* JADX INFO: renamed from: a */
    public static Throwable m32713a(Throwable th) {
        Objects.m32754c(th, "throwable cannot be null");
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        return th;
    }
}
