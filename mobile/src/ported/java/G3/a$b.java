package G3;

/** DeviceScreenStateAssistant.kt */
public final class a$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$b(Object object) {
        super(1, object, G3.a.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
    }

    public final void b(V3.a$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        G3.a item = (G3.a) object;
        G3.a.a(item, p0);
    }

    public Object invoke(Object object) {
        V3.a$b item = (V3.a$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
