package T0;

/** PauseAutoResumeTrigger.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, T0.c.class, "onScreenStateChanged", "onScreenStateChanged(Lcom/adguard/mobile/multikit/common/receiver/ScreenStateReceiver$ScreenStateChanged;)V", 0);
    }

    public final void b(V3.a$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        T0.c item = (T0.c) object;
        T0.c.b(item, p0);
    }

    public Object invoke(Object object) {
        V3.a$b item = (V3.a$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
