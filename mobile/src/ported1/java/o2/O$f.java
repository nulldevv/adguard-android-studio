package o2;

/** LowLevelSettingActions.kt */
public final class O$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$f e;

    static {
        o2.O$f item = new o2.O$f();
        e = item;
    }

    public O$f() {
        super(1);
    }

    public final String a(String text) {
        if (text != null) {
            return text;
        }
        return "";
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
