package K;

/** ExportAssistantImpl.kt */
public final class d$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final K.d$e$a e;

    static {
        K.d$e$a item = new K.d$e$a();
        e = item;
    }

    public d$e$a() {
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
