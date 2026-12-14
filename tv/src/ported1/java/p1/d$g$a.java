package p1;

/** FilteringLogStorageImpl.kt */
public final class d$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$g$a e;

    static {
        p1.d$g$a item = new p1.d$g$a();
        e = item;
    }

    public d$g$a() {
        super(1);
    }

    public final java.util.List a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        p1.d$g$a$a item = p1.d$g$a$a.e;
        return arrayView.h((kotlin.jvm.functions.Function1) item);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
