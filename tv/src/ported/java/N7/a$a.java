package N7;

/** TypeUtils.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N7.a$a e;

    static {
        N7.a$a item = new N7.a$a();
        e = item;
    }

    public a$a() {
        super(1);
    }

    public final Boolean a(I7.w0 it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        I7.h0 item = ((I7.G) it).J0();
        R6.h item2 = item.q();
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = N7.a.s(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        I7.w0 item = (I7.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
