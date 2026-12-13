package io.sentry;

/* JADX INFO: renamed from: io.sentry.c3, reason: use source file name */
/* JADX INFO: compiled from: UncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public interface UncaughtExceptionHandler {

    /* JADX INFO: renamed from: io.sentry.c3$a */
    /* JADX INFO: compiled from: UncaughtExceptionHandler.java */
    public static final class a implements UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        public static final a f15327a = new a();

        /* JADX INFO: renamed from: c */
        public static UncaughtExceptionHandler m17373c() {
            return f15327a;
        }

        @Override // io.sentry.UncaughtExceptionHandler
        /* JADX INFO: renamed from: a */
        public void mo17371a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }

        @Override // io.sentry.UncaughtExceptionHandler
        /* JADX INFO: renamed from: b */
        public Thread.UncaughtExceptionHandler mo17372b() {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo17371a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

    /* JADX INFO: renamed from: b */
    Thread.UncaughtExceptionHandler mo17372b();
}
