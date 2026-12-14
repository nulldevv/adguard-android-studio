package s;

/** R8$$SyntheticClass */
public final class d implements io.sentry.r1$a {
    public final kotlin.jvm.functions.Function1 a;
    public final B6.a b;

    public d(kotlin.jvm.functions.Function1 function1, B6.a item) {
        this.a = function1;
        this.b = item;
    }

    public final void a(io.sentry.q2 item) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        B6.a item2 = this.b;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = (io.sentry.android.core.SentryAndroidOptions) item;
        s.f.e(function1, item2, sentryAndroidOptions);
    }
}
