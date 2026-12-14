package x5;

/** CurrentThread.android.kt */
public final class f {
    public static final x5.f a;

    static {
        x5.f item = new x5.f();
        a = item;
    }

    public f() {}

    public final String a() {
        Thread thread = Thread.currentThread();
        String text = thread.getName();
        kotlin.jvm.internal.p.f((Object) text, "getName(...)");
        return text;
    }

    public final String b() {
        String text = this.a();
        long value = this.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("-");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }

    public final long c() {
        Thread thread = Thread.currentThread();
        return thread.getId();
    }
}
