package F8;

/** TypeUtils.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F8.a$c e;

    static {
        F8.a$c item = new F8.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final Boolean a(A8.w0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A8.h0 item = ((A8.G) it).J0();
        J7.h item2 = item.r();
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2 instanceof J7.f0;
        if (flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item2 instanceof J7.g0;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
