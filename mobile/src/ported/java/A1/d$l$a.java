package A1;

/** FilteringLogStorageImpl.kt */
public final class d$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Set e;

    public d$l$a(java.util.Set set) {
        super(1);
        this.e = set;
    }

    public final void a(c4.b jsonView) {
        kotlin.jvm.internal.p.g((Object) jsonView, "jsonView");
        java.util.Set set = this.e;
        A1.d$l$a$a item = A1.d$l$a$a.e;
        jsonView.d((Iterable) set, (kotlin.jvm.functions.Function2) item);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
