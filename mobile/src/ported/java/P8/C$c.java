package P8;

/** CoroutineContext.kt */
public final class C$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final P8.C$c e;

    static {
        P8.C$c item = new P8.C$c();
        e = item;
    }

    public C$c() {
        super(2);
    }

    public final Boolean a(boolean flag, j7.g$b item) {
        if (flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item instanceof P8.B;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        j7.g$b item2 = (j7.g$b) object2;
        Boolean item3 = this.a(flag, item2);
        return item3;
    }
}
