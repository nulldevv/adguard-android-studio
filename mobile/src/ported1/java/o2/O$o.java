package o2;

/** LowLevelSettingActions.kt */
public final class O$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$o e;

    static {
        o2.O$o item = new o2.O$o();
        e = item;
    }

    public O$o() {
        super(1);
    }

    public final String a(long value) {
        return String.valueOf(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        String text = this.a(value);
        return text;
    }
}
