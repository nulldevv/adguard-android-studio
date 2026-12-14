package R6;

/** typeParameterUtils.kt */
public final class h0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final R6.h0$b e;

    static {
        R6.h0$b item = new R6.h0$b();
        e = item;
    }

    public h0$b() {
        super(1);
    }

    public final Boolean a(R6.m it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof R6.l;
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        R6.m item = (R6.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
