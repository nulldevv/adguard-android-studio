package A1;

/** FilteringLogStorageImpl.kt */
public final class d$l$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final A1.d$l$a$a e;

    static {
        A1.d$l$a$a item = new A1.d$l$a$a();
        e = item;
    }

    public d$l$a$a() {
        super(2);
    }

    public final void a(c4.b v, d3.a item) {
        kotlin.jvm.internal.p.g((Object) v, "v");
        kotlin.jvm.internal.p.g((Object) item, "item");
        String text = ((Enum) item).name();
        v.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        d3.a item2 = (d3.a) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
