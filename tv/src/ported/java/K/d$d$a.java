package K;

/** ExportAssistantImpl.kt */
public final class d$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final K.d$d$a e;

    static {
        K.d$d$a item = new K.d$d$a();
        e = item;
    }

    public d$d$a() {
        super(2);
    }

    public final void a(f3.b arrayView, R.a item) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) item, "item");
        arrayView.o((a3.b) item);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        R.a item2 = (R.a) object2;
        this.a(item, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
