package io.sentry;

/* JADX INFO: renamed from: io.sentry.c3, reason: use source file name */
/* JADX INFO: compiled from: UncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public interface UncaughtExceptionHandler {

    /* JADX INFO: renamed from: io.sentry.c3$a */
    /* JADX INFO: compiled from: UncaughtExceptionHandler.java */
    public static final class a implements UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        public static final a f35179a = new a();

        /* JADX INFO: renamed from: c */
        public static UncaughtExceptionHandler m31553c() {
            return f35179a;
        }

        @Override // io.sentry.UncaughtExceptionHandler
        /* JADX INFO: renamed from: a */
        public void mo31551a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }

        @Override // io.sentry.UncaughtExceptionHandler
        /* JADX INFO: renamed from: b */
        public Thread.UncaughtExceptionHandler mo31552b() {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo31551a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

    /* JADX INFO: renamed from: b */
    Thread.UncaughtExceptionHandler mo31552b();
}
