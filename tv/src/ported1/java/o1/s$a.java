package o1;

/** Webmaster.kt */
public final class s$a implements a3.a {
    public s$a() {}

    public s$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        o1.s item2 = this.b(item);
        return item2;
    }

    public o1.s b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = view.o("aid");
        Integer integer = view.b("cid");
        return new o1.s(text, integer);
    }
}
