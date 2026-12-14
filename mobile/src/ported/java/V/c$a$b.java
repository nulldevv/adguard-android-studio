package V;

/** FilteringSettingsImpExData.kt */
public final class c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final V.c$a$b e;

    static {
        V.c$a$b item = new V.c$a$b();
        e = item;
    }

    public c$a$b() {
        super(1);
    }

    public final String a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        return arrayView.e();
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        String text = this.a(item);
        return text;
    }
}
