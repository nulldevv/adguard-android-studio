package o2;

/** LowLevelSettingActions.kt */
public final class O$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.O$m e;

    static {
        o2.O$m item = new o2.O$m();
        e = item;
    }

    public O$m() {
        super(1);
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return x3.e.e((CharSequence) it, "\n", false, 2, (Object) null);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
