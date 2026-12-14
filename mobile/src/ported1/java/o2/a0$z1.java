package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$z1 extends kotlin.jvm.internal.r implements t7.a {
    public final o2.a0 e;
    public final int i;
    public final t7.a j;

    public a0$z1(o2.a0 item, int value, t7.a item2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = item2;
    }

    public final o2.F0 a() {
        o2.a0 item = this.e;
        int value = this.i;
        t7.a item2 = this.j;
        Object object = item2.invoke();
        o2.F0 item3 = (o2.F0) object;
        return o2.a0.z(item, value, item3);
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
