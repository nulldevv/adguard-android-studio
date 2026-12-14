package x1;

/** OptionalHolder_N90_53d8b62d.kt */
public final class c$a$a implements a3.a {
    public final a3.a e;

    public c$a$a(a3.a item) {
        this.e = item;
    }

    public Object a(f3.a item) {
        x1.c item2 = this.b(item);
        return item2;
    }

    public x1.c b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        a3.a item = this.e;
        x1.c$a$a$a item2 = new x1.c$a$a$a(item);
        Object object = view.k("value", (kotlin.jvm.functions.Function1) item2);
        a3.b item3 = (a3.b) object;
        return new x1.c(item3);
    }
}
