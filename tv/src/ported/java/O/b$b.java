package O;

/** ConflictCaseSettingsImpExData.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final O.b$b e;

    static {
        O.b$b item = new O.b$b();
        e = item;
    }

    public b$b() {
        super(2);
    }

    public final void a(f3.b arrayView, String id) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) id, "id");
        arrayView.d(id);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
