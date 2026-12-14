package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$P0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$P0(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(Long item) {
        o2.a0 item2 = this.e;
        Y0.c item3 = o2.a0.n(item2);
        boolean flag = item3.q8(item);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Long item = (Long) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
