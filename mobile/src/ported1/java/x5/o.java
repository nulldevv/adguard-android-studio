package x5;

/** OsInfo.android.kt */
public final class o {
    public static final x5.o a;

    static {
        x5.o item = new x5.o();
        a = item;
    }

    public o() {}

    public final String a() {
        return System.getProperty("os.arch");
    }

    public final String b() {
        return "Android";
    }

    public final String c() {
        String text = android.os.Build.VERSION.RELEASE;
        kotlin.jvm.internal.p.f((Object) text, "RELEASE");
        return text;
    }
}
