package lowered.I5;

/** RootShell.kt (I5.a) */
public final class RootShell {
    /** LI5/a$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    public String commandDelimiter;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object nextShellNumber;
    /** Ljava/lang/Process; */
    public Object process;
    /** Ljava/io/PrintWriter; */
    public Object shellInput;
    /** LI5/a$b; */
    public Object handler;
    /** Ljava/util/concurrent/ConcurrentLinkedQueue; */
    public Object outputs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I5.RootShell$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I5.RootShell$a) o0).$init(o1);
        api.I5.RootShell.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I5.RootShell.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I5.RootShell.h = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "[]///[]";
        ((api.I5.RootShell) self).commandDelimiter = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        ((api.I5.RootShell) self).nextShellNumber = o0;
        o0 = api.java.util.concurrent.ConcurrentLinkedQueue.$allocate();
        ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).$init();
        ((api.I5.RootShell) self).outputs = o0;
        return;
    }

    /** a(LI5/a;Ljava/lang/String;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.I5.RootShell) arg1).g(arg2, arg3);
        return;
    }

    /** b(LI5/a;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I5.RootShell) arg1).commandDelimiter;
        return arg1;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.I5.RootShell.h;
        return o0;
    }

    /** d(LI5/a;)Ljava/util/concurrent/ConcurrentLinkedQueue; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I5.RootShell) arg1).outputs;
        return arg1;
    }

    /** e(LI5/a;)Ljava/lang/Process; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I5.RootShell) arg1).process;
        return arg1;
    }

    /** f(LI5/a;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.I5.RootShell) arg1).m();
        return;
    }

    /** g(Ljava/lang/String;Z)V */
    public static void g(Object self, Object text, int forceLog) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.I5.RootShell) self).outputs;
                        o0 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).peek();
                        o1 = "peek(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.I5.ShellResult.class);
                    ((api.I5.ShellResult) o0).a(text);
                    if (forceLog == 0) { block = 6; continue; }
                case 4:
                    oA2 = api.I5.RootShell.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Text added to result: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(text);
                    text = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) oA2).warn(text);
                    block = 6; continue;
                case 5:
                    oA2 = api.I5.RootShell.h;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Text didn\'t add to result: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(text);
                    text = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) oA2).warn(text);
                case 6:
                    return;
                case 7:
                    text = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) text;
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
                    o0 = ((api.I5.RootShell) self).outputs;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I5.ShellResult.class);
                    o1 = ((api.I5.RootShell) self).outputs;
                    o1 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o1).poll();
                    o1 = bridge.Runtime.cast(o1, api.I5.ShellResult.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i2 = 1;
                    ((api.I5.ShellResult) o1).cancel(i2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/nio/CharBuffer;)LI5/d$a; */
    public static Object i(Object self, Object command, Object buffer) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.Intrinsics.g(command, o0);
        o0 = "buffer";
        api.kotlin.jvm.internal.Intrinsics.g(buffer, o0);
        o0 = api.I5.ShellResult$a.$allocate();
        ((api.I5.ShellResult$a) o0).$init(buffer);
        command = ((api.I5.RootShell) self).l(command, o0);
        command = bridge.Runtime.cast(command, api.I5.ShellResult$a.class);
        return command;
    }

    /** j(Ljava/lang/String;)LI5/d$b; */
    public static Object j(Object self, Object command) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "command";
        api.kotlin.jvm.internal.Intrinsics.g(command, o0);
        o0 = api.I5.ShellResult$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I5.ShellResult$b) o0).$init(o1);
        command = ((api.I5.RootShell) self).l(command, o0);
        command = bridge.Runtime.cast(command, api.I5.ShellResult$b.class);
        return command;
    }

    /** k(Ljava/lang/String;LI5/d$c;)LI5/d$b; */
    public static Object k(Object self, Object command, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "command";
        api.kotlin.jvm.internal.Intrinsics.g(command, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = api.I5.ShellResult$b.$allocate();
        ((api.I5.ShellResult$b) o0).$init(listener);
        command = ((api.I5.RootShell) self).l(command, o0);
        command = bridge.Runtime.cast(command, api.I5.ShellResult$b.class);
        return command;
    }

    /** l(Ljava/lang/String;LI5/d;)LI5/d; */
    public static Object l(Object self, Object command, Object instance) throws Throwable {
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
                        o0 = ((api.I5.RootShell) self).process;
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
                        ((api.I5.RootShell) self).process = o0;
                        o2 = api.java.io.PrintWriter.$allocate();
                        o0 = ((api.java.lang.Process) o0).getOutputStream();
                        ((api.java.io.PrintWriter) o2).$init(o0, i1);
                        ((api.I5.RootShell) self).shellInput = o2;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        command = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.I5.RootShell) self).handler;
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.I5.RootShell$b.$allocate();
                        o1 = ((api.I5.RootShell) self).nextShellNumber;
                        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).incrementAndGet();
                        ((api.I5.RootShell$b) o0).$init(self, i1);
                        ((api.I5.RootShell) self).handler = o0;
                        ((api.java.lang.Thread) o0).start();
                        o0 = api.I5.RootShell.h;
                        o1 = ((api.I5.RootShell) self).handler;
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
                        ((api.C3.Logger) o0).warn(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.I5.RootShell) self).outputs;
                        ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).add(instance);
                        o0 = ((api.I5.RootShell) self).shellInput;
                        if (o0 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.PrintWriter) o0).println(command);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        command = ((api.I5.RootShell) self).shellInput;
                        if (command == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.I5.RootShell) self).commandDelimiter;
                        ((api.java.io.PrintWriter) command).println(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    return instance;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) command;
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
                        ((api.I5.RootShell) self).h();
                        o0 = ((api.I5.RootShell) self).process;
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
                        ((api.I5.RootShell) self).process = o0;
                        ((api.I5.RootShell) self).handler = o0;
                        o0 = api.e7.Unit.a;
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
