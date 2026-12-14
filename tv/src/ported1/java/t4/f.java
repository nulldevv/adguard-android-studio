package t4;

/** CurrentThread.android.kt */
public final class f {
    public static final t4.f a;

    static {
        t4.f item = new t4.f();
        a = item;
    }

    public f() {}

    public final String a() {
        Thread thread = Thread.currentThread();
        String text = thread.getName();
        kotlin.jvm.internal.p.e((Object) text, "getName(...)");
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
