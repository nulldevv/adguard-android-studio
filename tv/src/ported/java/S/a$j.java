package S;

/** FilteringLogImpExData.kt */
public final class a$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final S.a$j e;

    static {
        S.a$j item = new S.a$j();
        e = item;
    }

    public a$j() {
        super(2);
    }

    public final void a(f3.b arrayView, i2.a type) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) type, "type");
        String text = ((Enum) type).name();
        arrayView.d(text);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        i2.a item2 = (i2.a) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
