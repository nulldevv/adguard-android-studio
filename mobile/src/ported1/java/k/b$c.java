package k;

/** RawData.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final k.b$c e;

    static {
        k.b$c item = new k.b$c();
        e = item;
    }

    public b$c() {
        super(2);
    }

    public final void a(c4.b arr, String item) {
        kotlin.jvm.internal.p.g((Object) arr, "arr");
        kotlin.jvm.internal.p.g((Object) item, "item");
        arr.g(item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
