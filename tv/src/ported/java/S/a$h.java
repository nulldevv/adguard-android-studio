package S;

/** FilteringLogImpExData.kt */
public final class a$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S.a$h e;

    static {
        S.a$h item = new S.a$h();
        e = item;
    }

    public a$h() {
        super(2);
    }

    public final void a(f3.b arrayView, E.f origin) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) origin, "origin");
        String text = origin.toJsonString();
        arrayView.d(text);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        E.f item2 = (E.f) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
