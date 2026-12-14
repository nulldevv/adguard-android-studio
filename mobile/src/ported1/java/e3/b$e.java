package e3;

/** IntegrationEmbryo.kt */
public final class b$e extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$e(Object object) {
        super(1, object, e3.b.class, "onQueryDataChanged", "onQueryDataChanged(B)V", 0);
    }

    public final void b(byte value) {
        Object object = this.receiver;
        e3.b item = (e3.b) object;
        item.fa(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
