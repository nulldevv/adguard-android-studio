package v2;

/** BaiduSuggestionResponse.kt */
public final class a$b$a implements X3.a {
    public a$b$a() {}

    public a$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        v2.a$b item2 = this.b(item);
        return item2;
    }

    public v2.a$b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("q");
        return new v2.a$b(text);
    }
}
