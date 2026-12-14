package R6;

/** typeParameterUtils.kt */
public final class h0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final R6.h0$c e;

    static {
        R6.h0$c item = new R6.h0$c();
        e = item;
    }

    public h0$c() {
        super(1);
    }

    public final U7.h a(R6.m it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        R6.a item = (R6.a) it;
        java.util.List list = item.getTypeParameters();
        kotlin.jvm.internal.p.e((Object) list, "getTypeParameters(...)");
        return n6.q.Z((Iterable) list);
    }

    public Object invoke(Object object) {
        R6.m item = (R6.m) object;
        U7.h item2 = this.a(item);
        return item2;
    }
}
