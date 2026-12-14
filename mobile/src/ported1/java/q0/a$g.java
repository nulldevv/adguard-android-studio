package q0;

/** LogDataManager.kt */
public final class a$g {
    public long a;
    public final kotlin.jvm.functions.Function1 b;
    public long c;
    public int d;

    public a$g(long value, kotlin.jvm.functions.Function1 sendEvent) {
        kotlin.jvm.internal.p.g((Object) sendEvent, "sendEvent");
        this.a = value;
        this.b = sendEvent;
    }

    public a$g(long value, kotlin.jvm.functions.Function1 function1, int value2, kotlin.jvm.internal.h item) {
        this(((value2 & 1) != 0 ? 0L : value), function1);
    }

    public final void a() {
        kotlin.jvm.functions.Function1 function1 = this.b;
        q0.a$f item = new q0.a$f(100);
        function1.invoke((Object) item);
    }

    public final void b() {
        kotlin.jvm.functions.Function1 function1 = this.b;
        q0.a$f item = new q0.a$f(-1);
        function1.invoke((Object) item);
    }

    public final void c(long value) {
        this.a = value;
    }

    public final void d() {
        kotlin.jvm.functions.Function1 function1 = this.b;
        q0.a$f item = new q0.a$f(0);
        function1.invoke((Object) item);
    }

    public final void e(long value) {
        long value2 = this.c;
        long value3 = (value2 + value);
        this.c = value3;
        long value4 = (long) 100;
        long value5 = (value3 * value4);
        long value6 = this.a;
        long value7 = (value5 / value6);
        int value8 = (int) value7;
        int value9 = this.d;
        if (value8 == value9) {
            return;
        }
        this.d = value8;
        kotlin.jvm.functions.Function1 function1 = this.b;
        q0.a$f item = new q0.a$f(value8);
        function1.invoke((Object) item);
    }
}
