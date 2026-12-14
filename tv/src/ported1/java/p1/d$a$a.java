package p1;

/** FilteringLogStorageImpl.kt */
public final class d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$a$a e;

    static {
        p1.d$a$a item = new p1.d$a$a();
        e = item;
    }

    public d$a$a() {
        super(1);
    }

    public final java.util.List a(f3.a arrayView) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        p1.d$a$a$a item = p1.d$a$a$a.e;
        return arrayView.h((kotlin.jvm.functions.Function1) item);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
