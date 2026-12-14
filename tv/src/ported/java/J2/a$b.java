package J2;

/** DeviceScreenStateAssistant.kt */
public final class a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$b(Object object) {
        super(1, object, J2.a.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
    }

    public Object invoke(Object object) {
        Y2.a$b item = (Y2.a$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(Y2.a$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        J2.a item = (J2.a) object;
        J2.a.a(item, p0);
    }
}
