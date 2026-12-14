package I2;

/** ExtensionEditorViewModel.kt */
public final class v$n extends kotlin.jvm.internal.r implements t7.a {
    public final I2.v e;
    public final String i;

    public v$n(I2.v item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = I2.v.r();
        item.info("Saving extension");
        I2.v item2 = this.e;
        f5.a item3 = I2.v.s(item2);
        String text = this.i;
        I2.v item4 = this.e;
        I2.v$n$a item5 = new I2.v$n$a(text, item4);
        item3.d((kotlin.jvm.functions.Function1) item5);
    }
}
