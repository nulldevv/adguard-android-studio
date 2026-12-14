package M;

/** ExportAssistantImpl.kt */
public final class d$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final M.d$e$a e;

    static {
        M.d$e$a item = new M.d$e$a();
        e = item;
    }

    public d$e$a() {
        super(2);
    }

    public final void a(c4.b arrayView, V.a item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        arrayView.a((X3.b) item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        V.a item2 = (V.a) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
