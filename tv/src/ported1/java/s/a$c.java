package s;

/** CrashReportingManager.kt */
public final class a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$c(Object object) {
        super(1, object, s.a.class, "onExceptionReceived", "onExceptionReceived(Lcom/adguard/mobile/multikit/common/utils/time/ExceptionOccurred;)V", 0);
    }

    public Object invoke(Object object) {
        H4.c item = (H4.c) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(H4.c p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        s.a item = (s.a) object;
        s.a.q(item, p0);
    }
}
