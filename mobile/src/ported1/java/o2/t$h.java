package o2;

/** FiltersCatalog.kt */
public final class t$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.t$h e;

    static {
        o2.t$h item = new o2.t$h();
        e = item;
    }

    public t$h() {
        super(2);
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        o2.w0$f item2 = o2.w0$f.a;
        o2.N0$c item3 = new o2.N0$c((o2.w0) item2);
        return item3;
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
