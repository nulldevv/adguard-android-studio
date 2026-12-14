package j2;

/** IntegrationEmbryo.kt */
public final class b$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public b$f(Object object) {
        super(2, object, j2.b.class, "onBundleReceived", "onBundleReceived(BLandroid/os/Bundle;)V", 0);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        byte value = number.byteValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.t(value, bundle);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(byte value, android.os.Bundle p1) {
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        Object object = this.receiver;
        j2.b item = (j2.b) object;
        item.c2(value, p1);
    }
}
