package I2;

/** ApplySettingsViewModel.kt */
public final class j$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final I2.j$k e;

    static {
        I2.j$k item = new I2.j$k();
        e = item;
    }

    public j$k() {
        super(2);
    }

    public final Boolean a(I2.j$c key, boolean flag) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        boolean flag2 = key instanceof I2.j$c$q;
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object, Object object2) {
        I2.j$c item = (I2.j$c) object;
        Boolean item2 = (Boolean) object2;
        boolean flag = item2.booleanValue();
        Boolean item3 = this.a(item, flag);
        return item3;
    }
}
