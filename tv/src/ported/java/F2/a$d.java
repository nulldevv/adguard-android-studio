package F2;

/** AsyncLoggerDecorator.kt */
public final class a$d {
    public final String a;
    public final kotlin.jvm.functions.Function1 b;
    public final p2.c c;
    public final F2.a d;

    public a$d(F2.a item, String threadName, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) threadName, "threadName");
        kotlin.jvm.internal.p.f((Object) block, "block");
        this.d = item;
        this.a = threadName;
        this.b = block;
        p2.c item2 = new p2.c(0);
        this.c = item2;
    }

    public final boolean a() {
        p2.c item = this.c;
        int value = item.c(1);
        if (value != 0) {
            return false;
        }
        return true;
    }

    public final void b() {
        p2.c item = this.c;
        int value = item.c(1);
        if (value != 0) {
            return;
        }
        F2.a item2 = this.d;
        String text = this.a;
        kotlin.jvm.functions.Function1 function1 = this.b;
        F2.a.p(item2, text, function1, true);
    }
}
