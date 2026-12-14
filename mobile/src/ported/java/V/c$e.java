package V;

/** FilteringSettingsImpExData.kt */
public final class c$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final V.c$e e;

    static {
        V.c$e item = new V.c$e();
        e = item;
    }

    public c$e() {
        super(2);
    }

    public final void a(c4.b arrayView, String item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        arrayView.g(item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
