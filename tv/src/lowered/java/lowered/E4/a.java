package lowered.E4;

/** E4.a */
public final class a {
    /** LE4/a$a; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    public String a;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object b;
    /** Ljava/lang/Process; */
    public Object c;
    /** Ljava/io/PrintWriter; */
    public Object d;
    /** LE4/a$b; */
    public Object e;
    /** Ljava/util/concurrent/ConcurrentLinkedQueue; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E4.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E4.a$a) o0).$init(o1);
        api.E4.a.g = o0;
        o0 = api.F2.q.a;
        o1 = api.E4.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.E4.a.h = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "[]///[]";
        ((api.E4.a) self).a = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        ((api.E4.a) self).b = o0;
        o0 = api.java.util.concurrent.ConcurrentLinkedQueue.$allocate();
        ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).$init();
        ((api.E4.a) self).f = o0;
        return;
    }

    /** a(LE4/a;Ljava/lang/String;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.E4.a) arg1).g(arg2, arg3);
        return;
    }

    /** b(LE4/a;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.E4.a) arg1).a;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.E4.a.h;
        return o0;
    }

    /** d(LE4/a;)Ljava/util/concurrent/ConcurrentLinkedQueue; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.E4.a) arg1).f;
        return arg1;
    }

    /** e(LE4/a;)Ljava/lang/Process; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.E4.a) arg1).c;
        return arg1;
    }

    /** f(LE4/a;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.E4.a) arg1).m();
        return;
    }

    /** g(Ljava/lang/String;Z)V */
    public static void g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.E4.a) self).f;
                        o0 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).peek();
                        o1 = "peek(...)";
                        api.kotlin.jvm.internal.p.e(o0, o1);
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.E4.f.class);
                    ((api.E4.f) o0).a(arg1);
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    oA2 = api.E4.a.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Text added to result: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) oA2).warn(arg1);
                    block = 6; continue;
                case 5:
                    oA2 = api.E4.a.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Text didn\'t add to result: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) oA2).warn(arg1);
                case 6:
                    return;
                case 7:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E4.a) self).f;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E4.f.class);
                    o1 = ((api.E4.a) self).f;
                    o1 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o1).poll();
                    o1 = bridge.Runtime.cast(o1, api.E4.f.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i2 = 1;
                    ((api.E4.f) o1).cancel(i2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/nio/CharBuffer;)LE4/f$a; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "buffer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.E4.f$a.$allocate();
        ((api.E4.f$a) o0).$init(arg2);
        arg1 = ((api.E4.a) self).l(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.E4.f$a.class);
        return arg1;
    }

    /** j(Ljava/lang/String;)LE4/f$b; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "command";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.E4.f$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E4.f$b) o0).$init(o1);
        arg1 = ((api.E4.a) self).l(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.E4.f$b.class);
        return arg1;
    }

    /** k(Ljava/lang/String;LE4/f$c;)LE4/f$b; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.E4.f$b.$allocate();
        ((api.E4.f$b) o0).$init(arg2);
        arg1 = ((api.E4.a) self).l(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.E4.f$b.class);
        return arg1;
    }

    /** l(Ljava/lang/String;LE4/f;)LE4/f; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.E4.a) self).c;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.java.lang.ProcessBuilder.$allocate();
                        i1 = 0;
                        o1 = null;
                        o1 = new api.java.lang.String[i1];
                        ((api.java.lang.ProcessBuilder) o0).$init(o1);
                        o1 = "su";
                        o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                        o0 = ((api.java.lang.ProcessBuilder) o0).command(o1);
                        i1 = 1;
                        o0 = ((api.java.lang.ProcessBuilder) o0).redirectErrorStream(i1);
                        o0 = ((api.java.lang.ProcessBuilder) o0).start();
                        ((api.E4.a) self).c = o0;
                        o2 = api.java.io.PrintWriter.$allocate();
                        o0 = ((api.java.lang.Process) o0).getOutputStream();
                        ((api.java.io.PrintWriter) o2).$init(o0, i1);
                        ((api.E4.a) self).d = o2;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.E4.a) self).e;
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.E4.a$b.$allocate();
                        o1 = ((api.E4.a) self).b;
                        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).incrementAndGet();
                        ((api.E4.a$b) o0).$init(self, i1);
                        ((api.E4.a) self).e = o0;
                        ((api.java.lang.Thread) o0).start();
                        o0 = api.E4.a.h;
                        o1 = ((api.E4.a) self).e;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.lang.Thread) o1).getName();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Root shell \"";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = "\" started.";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) o0).warn(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.E4.a) self).f;
                        ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).add(arg2);
                        o0 = ((api.E4.a) self).d;
                        if (o0 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.PrintWriter) o0).println(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.E4.a) self).d;
                        if (arg1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.E4.a) self).a;
                        ((api.java.io.PrintWriter) arg1).println(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    return arg2;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.E4.a) self).h();
                        o0 = ((api.E4.a) self).c;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.lang.Process) o0).destroy();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.E4.a) self).c = o0;
                        ((api.E4.a) self).e = o0;
                        o0 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
