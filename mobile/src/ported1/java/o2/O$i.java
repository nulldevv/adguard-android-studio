package o2;

/** LowLevelSettingActions.kt */
public final class O$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$i e;

    static {
        o2.O$i item = new o2.O$i();
        e = item;
    }

    public O$i() {
        super(1);
    }

    public final String a(int value) {
        return String.valueOf(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        String text = this.a(value);
        return text;
    }
}
