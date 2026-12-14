package A;

/** ExtensionMeta.kt */
public final class c$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A.c$a$b e;

    static {
        A.c$a$b item = new A.c$a$b();
        e = item;
    }

    public c$a$b() {
        super(1);
    }

    public final String a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        return arrayView.e();
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        String text = this.a(item);
        return text;
    }
}
