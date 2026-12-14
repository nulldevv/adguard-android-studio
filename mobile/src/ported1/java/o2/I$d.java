package o2;

/** GenericRows.kt */
public final class I$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public I$d(Object object) {
        super(1, object, p5.j.class, "setMiddleSummaryColorByAttr", "setMiddleSummaryColorByAttr(I)V", 0);
    }

    public final void b(int value) {
        Object object = this.receiver;
        p5.j item = (p5.j) object;
        item.setMiddleSummaryColorByAttr(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
