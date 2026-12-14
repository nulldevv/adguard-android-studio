package u;

/** SentryApiImpl.kt */
public final class g {
    private g() {}

    public static final void a(t3.e item, Throwable throwable) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) throwable, "throwable");
        boolean flag = item.isEnabled();
        if (!flag) {
            return;
        }
        io.sentry.r1.i(throwable);
    }
}
