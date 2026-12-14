package H3;

/** DnsProvidersParser.kt */
public final class a$c$a implements X3.a {
    public a$c$a() {}

    public a$c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        H3.a$c item2 = this.b(item);
        return item2;
    }

    public H3.a$c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("name");
        String text2 = view.p("description");
        return new H3.a$c(text, text2);
    }
}
