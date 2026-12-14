package H3;

/** DnsProvidersParser.kt */
public final class a$g$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final H3.a$g$a$b e;

    static {
        H3.a$g$a$b item = new H3.a$g$a$b();
        e = item;
    }

    public a$g$a$b() {
        super(1);
    }

    public final String a(c4.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        String text = it.e();
        if (text != null) {
            return text;
        }
        return "";
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        String text = this.a(item);
        return text;
    }
}
