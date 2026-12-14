package I1;

/** OptionalHolder_N90_53d8b62d.kt */
public final class c$a$a implements X3.a {
    public final X3.a e;

    public c$a$a(X3.a item) {
        this.e = item;
    }

    public Object a(c4.a item) {
        I1.c item2 = this.b(item);
        return item2;
    }

    public I1.c b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        X3.a item = this.e;
        I1.c$a$a$a item2 = new I1.c$a$a$a(item);
        Object object = view.k("value", (kotlin.jvm.functions.Function1) item2);
        X3.b item3 = (X3.b) object;
        return new I1.c(item3);
    }
}
