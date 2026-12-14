package K2;

/** DnsProvidersParser.kt */
public final class a$g$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final K2.a$g$a$b e;

    static {
        K2.a$g$a$b item = new K2.a$g$a$b();
        e = item;
    }

    public a$g$a$b() {
        super(1);
    }

    public final String a(f3.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        String text = it.e();
        if (text != null) {
            return text;
        }
        return "";
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        String text = this.a(item);
        return text;
    }
}
