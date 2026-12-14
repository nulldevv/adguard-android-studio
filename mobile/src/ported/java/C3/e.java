package C3;

/** InternalLogger.kt */
public abstract class e {
    public final C3.c a;
    public final C3.c b;

    public e() {
        C3.c item = new C3.c();
        this.a = item;
        C3.c item2 = new C3.c();
        this.b = item2;
    }

    public void a() {

    }

    public final void b() {
        this.a();
    }

    public final C3.c c() {
        return this.b;
    }

    public final C3.c d() {
        return this.a;
    }

    public final void e(C3.i logLevel, String threadName, String label, String message) {
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        kotlin.jvm.internal.p.g((Object) threadName, "threadName");
        kotlin.jvm.internal.p.g((Object) label, "label");
        kotlin.jvm.internal.p.g((Object) message, "message");
        this.f(logLevel, threadName, label, message);
    }

    public abstract void f(C3.i item, String text, String text2, String text3);
}
