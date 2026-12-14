package W;

/** FilteringLogImpExData.kt */
public final class a$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final W.a$k e;

    static {
        W.a$k item = new W.a$k();
        e = item;
    }

    public a$k() {
        super(2);
    }

    public final void a(c4.b arrayView, String app) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) app, "app");
        arrayView.g(app);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
