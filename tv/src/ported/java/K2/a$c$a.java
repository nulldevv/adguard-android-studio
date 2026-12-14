package K2;

/** DnsProvidersParser.kt */
public final class a$c$a implements a3.a {
    public a$c$a() {}

    public a$c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        K2.a$c item2 = this.b(item);
        return item2;
    }

    public K2.a$c b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("name");
        String text2 = view.o("description");
        return new K2.a$c(text, text2);
    }
}
