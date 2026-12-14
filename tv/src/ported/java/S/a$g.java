package S;

/** FilteringLogImpExData.kt */
public final class a$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S.a$g e;

    static {
        S.a$g item = new S.a$g();
        e = item;
    }

    public a$g() {
        super(2);
    }

    public final void a(f3.b arrayView, E.g type) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) type, "type");
        String text = type.toJsonString();
        arrayView.d(text);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        E.g item2 = (E.g) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
