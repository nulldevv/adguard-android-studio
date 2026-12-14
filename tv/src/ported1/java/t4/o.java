package t4;

/** OsInfo.android.kt */
public final class o {
    public static final t4.o a;

    static {
        t4.o item = new t4.o();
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
        kotlin.jvm.internal.p.e((Object) text, "RELEASE");
        return text;
    }
}
