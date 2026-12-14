package E;

/** FilteringLogEvents.kt */
public final class h$u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final E.h$u$a e;

    static {
        E.h$u$a item = new E.h$u$a();
        e = item;
    }

    public h$u$a() {
        super(2);
    }

    public final void a(f3.b arrayView, Enum item) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        String text = item.name();
        arrayView.d(text);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        Enum item2 = (Enum) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
