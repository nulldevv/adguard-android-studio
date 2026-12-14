package q0;

/** LogDataManager.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.a {
    public static final q0.a$c e;

    static {
        q0.a$c item = new q0.a$c();
        e = item;
    }

    public a$c() {
        super(0);
    }

    public Object invoke() {
        java.util.regex.Pattern pattern = this.invokeTyped();
        return pattern;
    }

    public final java.util.regex.Pattern invokeTyped() {
        return java.util.regex.Pattern.compile("^(set-cookie|cookie|authorization):.*", 2);
    }
}
