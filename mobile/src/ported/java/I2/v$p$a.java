package I2;

/** ExtensionEditorViewModel.kt */
public final class v$p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.v e;
    public final String i;

    public v$p$a(I2.v item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final I2.v$b a(I2.v$b configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        I2.v item = this.e;
        String text = this.i;
        I2.v.v(item, text);
        String text2 = this.i;
        configuration.h(text2);
        I2.v item2 = this.e;
        return I2.v.m(item2, configuration);
    }

    public Object invoke(Object object) {
        I2.v$b item = (I2.v$b) object;
        I2.v$b item2 = this.a(item);
        return item2;
    }
}
