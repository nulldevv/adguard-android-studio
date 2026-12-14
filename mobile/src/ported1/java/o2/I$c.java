package o2;

/** GenericRows.kt */
public final class I$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public I$c(Object object) {
        super(1, object, p5.j.class, "setMiddleSummary", "setMiddleSummary(Ljava/lang/CharSequence;)V", 0);
    }

    public final void b(CharSequence charSequence) {
        Object object = this.receiver;
        p5.j item = (p5.j) object;
        item.setMiddleSummary(charSequence);
    }

    public Object invoke(Object object) {
        CharSequence charSequence = (CharSequence) object;
        this.b(charSequence);
        e7.E item = e7.E.a;
        return item;
    }
}
