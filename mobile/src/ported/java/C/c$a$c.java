package C;

/** ExtensionMeta.kt */
public final class c$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final C.c$a$c e;

    static {
        C.c$a$c item = new C.c$a$c();
        e = item;
    }

    public c$a$c() {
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
