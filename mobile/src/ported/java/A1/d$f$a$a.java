package A1;

/** FilteringLogStorageImpl.kt */
public final class d$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final A1.d$f$a$a e;

    static {
        A1.d$f$a$a item = new A1.d$f$a$a();
        e = item;
    }

    public d$f$a$a() {
        super(2);
    }

    public final void a(c4.b v, G.e item) {
        kotlin.jvm.internal.p.g((Object) v, "v");
        kotlin.jvm.internal.p.g((Object) item, "item");
        String text = item.toJsonString();
        v.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        G.e item2 = (G.e) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
