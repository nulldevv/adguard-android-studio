package h3;

/** StorageKeyImpl.kt */
public final class d$a implements a3.a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        h3.d item2 = this.b(item);
        return item2;
    }

    public h3.d b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.c();
        if (text != null) {
            return new h3.d(text);
        }
        return new h3.d("");
    }
}
