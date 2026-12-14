package V7;

/** Indent.kt */
public final class q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final V7.q$a e;

    static {
        V7.q$a item = new V7.q$a();
        e = item;
    }

    public q$a() {
        super(1);
    }

    public final String a(String line) {
        kotlin.jvm.internal.p.f((Object) line, "line");
        return line;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
