package J7;

/** typeParameterUtils.kt */
public final class h0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final J7.h0$a e;

    static {
        J7.h0$a item = new J7.h0$a();
        e = item;
    }

    public h0$a() {
        super(1);
    }

    public final Boolean a(J7.m it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof J7.a;
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        J7.m item = (J7.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
