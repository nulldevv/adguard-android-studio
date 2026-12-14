package s;

/** SentryApiImpl.kt */
public final class g {
    private g() {}

    public static final void a(w2.e item, Throwable throwable) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) throwable, "throwable");
        boolean flag = item.isEnabled();
        if (!flag) {
            return;
        }
        io.sentry.r1.i(throwable);
    }
}
