package I2;

/** ExtensionEditorViewModel.kt */
public final class v$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final I2.v i;

    public v$k$a(String text, I2.v item) {
        super(1);
        this.e = text;
        this.i = item;
    }

    public final I2.v$b a(I2.v$b configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        String text = this.e;
        boolean flag = N8.o.y((CharSequence) text);
        I2.v item = this.i;
        String text2 = this.e;
        I2.v.v(item, text2);
        I2.v item2 = this.i;
        String text3 = I2.v.q(item2);
        String text4 = N8.o.g(text3);
        String text5 = this.e;
        String text6 = N8.o.g(text5);
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text4, (Object) text6);
        boolean flag3 = (flag2 ^ true);
        if (!flag3) {
            I2.v$f$b item3 = I2.v$f$b.a;
            configuration.g((I2.v$f) item3);
            I2.v item4 = this.i;
            return I2.v.m(item4, configuration);
        }
        if (flag) {
            I2.v$f$b item5 = I2.v$f$b.a;
            configuration.g((I2.v$f) item5);
            I2.v item6 = this.i;
            return I2.v.m(item6, configuration);
        }
        I2.v$g item7 = configuration.d();
        boolean flag4 = item7 instanceof I2.v$g$b;
        if (flag4) {
            I2.v$f$b item8 = I2.v$f$b.a;
            configuration.g((I2.v$f) item8);
            I2.v item9 = this.i;
            return I2.v.m(item9, configuration);
        }
        String text7 = this.e;
        configuration.h(text7);
        I2.v$f$d item10 = I2.v$f$d.a;
        configuration.g((I2.v$f) item10);
        I2.v item11 = this.i;
        return I2.v.m(item11, configuration);
    }

    public Object invoke(Object object) {
        I2.v$b item = (I2.v$b) object;
        I2.v$b item2 = this.a(item);
        return item2;
    }
}
