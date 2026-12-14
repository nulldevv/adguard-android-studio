package V;

/** FilteringSettingsImpExData.kt */
public final class c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final V.c$a$a e;

    static {
        V.c$a$a item = new V.c$a$a();
        e = item;
    }

    public c$a$a() {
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
