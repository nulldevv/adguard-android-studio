package k;

/** RawData.kt */
public final class b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final k.b$e e;

    static {
        k.b$e item = new k.b$e();
        e = item;
    }

    public b$e() {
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
