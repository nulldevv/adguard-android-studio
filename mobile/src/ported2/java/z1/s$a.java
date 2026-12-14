package z1;

/** Webmaster.kt */
public final class s$a implements X3.a {
    public s$a() {}

    public s$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        z1.s item2 = this.b(item);
        return item2;
    }

    public z1.s b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = view.p("aid");
        Integer integer = view.b("cid");
        return new z1.s(text, integer);
    }
}
