package A1;

/** FilteringLogStorageImpl.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A1.d$c$a e;

    static {
        A1.d$c$a item = new A1.d$c$a();
        e = item;
    }

    public d$c$a() {
        super(1);
    }

    public final java.util.List a(c4.a arrayView) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        A1.d$c$a$a item = A1.d$c$a$a.e;
        return arrayView.h((kotlin.jvm.functions.Function1) item);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        java.util.List list = this.a(item);
        return list;
    }
}
