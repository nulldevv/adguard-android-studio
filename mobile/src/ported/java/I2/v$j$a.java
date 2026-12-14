package I2;

/** ExtensionEditorViewModel.kt */
public final class v$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.v e;

    public v$j$a(I2.v item) {
        super(1);
        this.e = item;
    }

    public final I2.v$b a(I2.v$b configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        configuration.g((I2.v$f) null);
        I2.v item = this.e;
        return I2.v.m(item, configuration);
    }

    public Object invoke(Object object) {
        I2.v$b item = (I2.v$b) object;
        I2.v$b item2 = this.a(item);
        return item2;
    }
}
