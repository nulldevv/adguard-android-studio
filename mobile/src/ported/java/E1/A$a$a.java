package E1;

/** HomeStoryCardsStorageImpl.kt */
public final class A$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E1.A$a$a e;

    static {
        E1.A$a$a item = new E1.A$a$a();
        e = item;
    }

    public A$a$a() {
        super(1);
    }

    public final java.util.List a(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        E1.A$a$a$a item = E1.A$a$a$a.e;
        java.util.List list = view.h((kotlin.jvm.functions.Function1) item);
        if (list == null) {
            return null;
        }
        java.util.List list2 = f7.q.i0((Iterable) list);
        return list2;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
