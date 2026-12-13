package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.d, reason: use source file name */
/* JADX INFO: compiled from: ExceptionUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionUtils {
    /* JADX INFO: renamed from: a */
    public static Throwable m18533a(Throwable th) {
        Objects.m18574c(th, "throwable cannot be null");
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        return th;
    }
}
