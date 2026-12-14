package M;

/** ExportAssistantImpl.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final M.d$c$a e;

    static {
        M.d$c$a item = new M.d$c$a();
        e = item;
    }

    public d$c$a() {
        super(2);
    }

    public final void a(c4.b arrayView, T.a item) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) item, "item");
        arrayView.a((X3.b) item);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        T.a item2 = (T.a) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
