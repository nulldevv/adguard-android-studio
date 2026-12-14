package N7;

/** TypeUtils.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N7.a$c e;

    static {
        N7.a$c item = new N7.a$c();
        e = item;
    }

    public a$c() {
        super(1);
    }

    public final Boolean a(I7.w0 it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        I7.h0 item = ((I7.G) it).J0();
        R6.h item2 = item.q();
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2 instanceof R6.f0;
        if (flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item2 instanceof R6.g0;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
