package E;

/** FilteringLogEvents.kt */
public final class h$i$C$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final E.h$i$C$a e;

    static {
        E.h$i$C$a item = new E.h$i$C$a();
        e = item;
    }

    public h$i$C$a() {
        super(2);
    }

    public final void a(f3.b arr, String item) {
        kotlin.jvm.internal.p.f((Object) arr, "arr");
        kotlin.jvm.internal.p.f((Object) item, "item");
        arr.d(item);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
