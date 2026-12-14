package C3;

/** AsyncLoggerDecorator.kt */
public final class a$d {
    public final String a;
    public final kotlin.jvm.functions.Function1 b;
    public final m3.c c;
    public final C3.a d;

    public a$d(C3.a item, String threadName, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) threadName, "threadName");
        kotlin.jvm.internal.p.g((Object) block, "block");
        this.d = item;
        this.a = threadName;
        this.b = block;
        m3.c item2 = new m3.c(0);
        this.c = item2;
    }

    public final boolean a() {
        m3.c item = this.c;
        int value = item.c(1);
        if (value != 0) {
            return false;
        }
        return true;
    }

    public final void b() {
        m3.c item = this.c;
        int value = item.c(1);
        if (value != 0) {
            return;
        }
        C3.a item2 = this.d;
        String text = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        C3.a.r(item2, text, function1, true);
    }
}
