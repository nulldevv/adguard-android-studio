package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$Y0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$Y0(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(Integer integer) {
        o2.a0 item = this.e;
        l1.a item2 = o2.a0.q(item);
        boolean flag = item2.M7(integer);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Integer integer = (Integer) object;
        Boolean item = this.a(integer);
        return item;
    }
}
