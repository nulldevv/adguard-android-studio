package F8;

/** TypeUtils.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F8.a$a e;

    static {
        F8.a$a item = new F8.a$a();
        e = item;
    }

    public a$a() {
        super(1);
    }

    public final Boolean a(A8.w0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        A8.h0 item = ((A8.G) it).J0();
        J7.h item2 = item.r();
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = F8.a.s(item2);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        A8.w0 item = (A8.w0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
