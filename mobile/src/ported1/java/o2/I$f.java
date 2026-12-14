package o2;

/** GenericRows.kt */
public final class I$f extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public I$f(Object object) {
        super(1, object, p5.j.class, "setMiddleNoteColorByAttr", "setMiddleNoteColorByAttr(I)V", 0);
    }

    public final void b(int value) {
        Object object = this.receiver;
        p5.j item = (p5.j) object;
        item.setMiddleNoteColorByAttr(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
