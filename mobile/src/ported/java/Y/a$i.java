package Y;

/** HttpsFilteringSettingsImpExData.kt */
public final class a$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final Y.a$i e;

    static {
        Y.a$i item = new Y.a$i();
        e = item;
    }

    public a$i() {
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
