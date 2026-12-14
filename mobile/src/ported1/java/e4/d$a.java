package e4;

/** StorageKeyImpl.kt */
public final class d$a implements X3.a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        e4.d item2 = this.b(item);
        return item2;
    }

    public e4.d b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.c();
        if (text != null) {
            return new e4.d(text);
        }
        return new e4.d("");
    }
}
