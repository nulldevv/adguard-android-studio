package u;

/** CrashReportingManager.kt */
public final class a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$c(Object object) {
        super(1, object, u.a.class, "onExceptionReceived", "onExceptionReceived(Lcom/adguard/mobile/multikit/common/utils/time/ExceptionOccurred;)V", 0);
    }

    public final void b(L5.c p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        u.a item = (u.a) object;
        u.a.q(item, p0);
    }

    public Object invoke(Object object) {
        L5.c item = (L5.c) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
