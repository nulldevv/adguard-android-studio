package S;

/** ConflictCaseSettingsImpExData.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S.c$b e;

    static {
        S.c$b item = new S.c$b();
        e = item;
    }

    public c$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String id) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) id, "id");
        arrayView.g(id);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
