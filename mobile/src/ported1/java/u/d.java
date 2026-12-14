package u;

/** R8$$SyntheticClass */
public final class d implements io.sentry.r1$a {
    public final kotlin.jvm.functions.Function1 a;
    public final t7.a b;

    public d(kotlin.jvm.functions.Function1 function1, t7.a item) {
        this.a = function1;
        this.b = item;
    }

    public final void a(io.sentry.q2 item) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        t7.a item2 = this.b;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = (io.sentry.android.core.SentryAndroidOptions) item;
        u.f.e(function1, item2, sentryAndroidOptions);
    }
}
