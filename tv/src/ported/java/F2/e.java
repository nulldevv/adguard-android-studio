package F2;

/** InternalLogger.kt */
public abstract class e {
    public final F2.c a;
    public final F2.c b;

    public e() {
        F2.c item = new F2.c();
        this.a = item;
        F2.c item2 = new F2.c();
        this.b = item2;
    }

    public void a() {

    }

    public final void b() {
        this.a();
    }

    public final F2.c c() {
        return this.b;
    }

    public final F2.c d() {
        return this.a;
    }

    public final void e(F2.i logLevel, String threadName, String label, String message) {
        kotlin.jvm.internal.p.f((Object) logLevel, "logLevel");
        kotlin.jvm.internal.p.f((Object) threadName, "threadName");
        kotlin.jvm.internal.p.f((Object) label, "label");
        kotlin.jvm.internal.p.f((Object) message, "message");
        this.f(logLevel, threadName, label, message);
    }

    public abstract void f(F2.i item, String text, String text2, String text3);
}
