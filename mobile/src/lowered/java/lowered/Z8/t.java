package lowered.Z8;

/** Z8.t */
public final class t {
    /** LZ8/t$b; */
    public static Object c;
    /** LZ8/t; */
    public static Object d;
    public boolean a;
    public long b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z8.t$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z8.t$b) o0).$init(o1);
        api.Z8.t.c = o0;
        o0 = api.Z8.t$a.$allocate();
        ((api.Z8.t$a) o0).$init();
        api.Z8.t.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    i0 = ((api.java.lang.Thread) o0).isInterrupted();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.Z8.t) self).a;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    l0 = ((api.Z8.t) self).b;
                    l2 = api.java.lang.System.nanoTime();
                    l0 = l0 - l2;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.io.InterruptedIOException.$allocate();
                    o1 = "deadline reached";
                    ((api.java.io.InterruptedIOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    return;
                case 6:
                    o0 = api.java.io.InterruptedIOException.$allocate();
                    o1 = "interrupted";
                    ((api.java.io.InterruptedIOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
