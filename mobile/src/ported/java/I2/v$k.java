package I2;

/** ExtensionEditorViewModel.kt */
public final class v$k extends kotlin.jvm.internal.r implements t7.a {
    public final I2.v e;
    public final String i;

    public v$k(I2.v item, String text) {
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
        I2.v item = this.e;
        f5.a item2 = I2.v.s(item);
        String text = this.i;
        I2.v item3 = this.e;
        I2.v$k$a item4 = new I2.v$k$a(text, item3);
        item2.d((kotlin.jvm.functions.Function1) item4);
    }
}
