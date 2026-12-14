package I2;

/** ExtensionEditorViewModel.kt */
public final class v$m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.v$d e;
    public final I2.v$e i;
    public final I2.v j;

    public v$m$a(I2.v$d item, I2.v$e item2, I2.v item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final I2.v$b a(I2.v$b item) {
        I2.v$d item2 = this.e;
        I2.v$e item3 = this.i;
        I2.v item4 = this.j;
        String text = I2.v.n(item4);
        I2.v$g$a item5 = I2.v$g$a.a;
        I2.v$b item6 = new I2.v$b(item2, item3, text, (I2.v$g) item5, (I2.v$f) null);
        return item6;
    }

    public Object invoke(Object object) {
        I2.v$b item = (I2.v$b) object;
        I2.v$b item2 = this.a(item);
        return item2;
    }
}
