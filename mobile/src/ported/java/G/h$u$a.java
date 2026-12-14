package G;

/** FilteringLogEvents.kt */
public final class h$u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final G.h$u$a e;

    static {
        G.h$u$a item = new G.h$u$a();
        e = item;
    }

    public h$u$a() {
        super(2);
    }

    public final void a(c4.b arrayView, Enum item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        String text = item.name();
        arrayView.g(text);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        Enum item2 = (Enum) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
