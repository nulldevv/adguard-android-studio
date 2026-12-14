package N8;

/** Indent.kt */
public final class q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N8.q$a e;

    static {
        N8.q$a item = new N8.q$a();
        e = item;
    }

    public q$a() {
        super(1);
    }

    public final String a(String line) {
        kotlin.jvm.internal.p.g((Object) line, "line");
        return line;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
