package J7;

/** typeParameterUtils.kt */
public final class h0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final J7.h0$c e;

    static {
        J7.h0$c item = new J7.h0$c();
        e = item;
    }

    public h0$c() {
        super(1);
    }

    public final M8.h a(J7.m it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        J7.a item = (J7.a) it;
        java.util.List list = item.getTypeParameters();
        kotlin.jvm.internal.p.f((Object) list, "getTypeParameters(...)");
        return f7.q.Z((Iterable) list);
    }

    public Object invoke(Object object) {
        J7.m item = (J7.m) object;
        M8.h item2 = this.a(item);
        return item2;
    }
}
