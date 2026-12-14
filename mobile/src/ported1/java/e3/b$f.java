package e3;

/** IntegrationEmbryo.kt */
public final class b$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public b$f(Object object) {
        super(2, object, e3.b.class, "onBundleReceived", "onBundleReceived(BLandroid/os/Bundle;)V", 0);
    }

    public final void b(byte value, android.os.Bundle p1) {
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        e3.b item = (e3.b) object;
        item.C7(value, p1);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        byte value = number.byteValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
