package j2;

/** IntegrationEmbryo.kt */
public final class b$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$e(Object object) {
        super(1, object, j2.b.class, "onQueryDataChanged", "onQueryDataChanged(B)V", 0);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        this.t(value);
        m6.E item = m6.E.a;
        return item;
    }

    public final void t(byte value) {
        Object object = this.receiver;
        j2.b item = (j2.b) object;
        item.e2(value);
    }
}
