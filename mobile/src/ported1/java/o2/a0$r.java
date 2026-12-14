package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$r(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.a0 item = this.e;
        j1.c item2 = o2.a0.p(item);
        item2.U4(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
