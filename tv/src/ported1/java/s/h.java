package s;

/** SentryStartOptionsConfigImpl.kt */
public final class h implements w2.f {
    public final io.sentry.android.core.SentryAndroidOptions a;

    public h(io.sentry.android.core.SentryAndroidOptions options) {
        kotlin.jvm.internal.p.f((Object) options, "options");
        this.a = options;
    }

    public void a(String text) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setRelease(text);
    }

    public void b(boolean flag) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setAttachStacktrace(flag);
    }

    public void c(boolean flag) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setEnableAutoSessionTracking(flag);
    }

    public void d(String text) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setEnvironment(text);
    }

    public void e(boolean flag) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setAttachThreads(flag);
    }

    public void f(String text) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setDsn(text);
    }

    public void g(boolean flag) {
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.a;
        ((io.sentry.q2) sentryAndroidOptions).setSendClientReports(flag);
    }
}
