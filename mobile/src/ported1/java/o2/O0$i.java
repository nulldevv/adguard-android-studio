package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.O0 e;

    public O0$i(o2.O0 item) {
        super(1);
        this.e = item;
    }

    public final X4.a a(boolean flag) {
        o2.O0 item = this.e;
        a1.a item2 = o2.O0.c(item);
        boolean flag2 = item2.c1();
        return X4.b.j(flag2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        X4.a item2 = this.a(flag);
        return item2;
    }
}
