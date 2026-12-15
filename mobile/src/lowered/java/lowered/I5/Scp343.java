package lowered.I5;

/** Scp343.kt (I5.c) */
public final class Scp343 {
    /** LI5/c; */
    public static Object a;
    public static String MAGISK_ROOT_NAME;
    public static String KERNELSU_ROOT_NAME;
    /** LC3/n; */
    public static Object LOG;
    /** Lx5/u; */
    public static Object threader;
    /** LI5/a; */
    public static Object longtimeRootShell;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.I5.Scp343.$allocate();
        ((api.I5.Scp343) o0).$init();
        api.I5.Scp343.a = o0;
        o0 = "MAGISK";
        api.I5.Scp343.MAGISK_ROOT_NAME = o0;
        o0 = "KERNELSU";
        api.I5.Scp343.KERNELSU_ROOT_NAME = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I5.Scp343.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I5.Scp343.LOG = o0;
        o0 = api.x5.ThreaderFactory.$allocate();
        ((api.x5.ThreaderFactory) o0).$init();
        o0 = ((api.x5.ThreaderFactory) o0).a();
        api.I5.Scp343.threader = o0;
        o0 = api.I5.RootShell.$allocate();
        ((api.I5.RootShell) o0).$init();
        api.I5.Scp343.longtimeRootShell = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/nio/CharBuffer;)LI5/d$a; */
    public static Object a(Object self, Object command, Object buffer) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.Intrinsics.g(command, o0);
                    o0 = "buffer";
                    api.kotlin.jvm.internal.Intrinsics.g(buffer, o0);
                    ((api.java.nio.CharBuffer) buffer).clear();
                    o0 = ((api.I5.Scp343) self).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    command = api.I5.ShellResult$a.$allocate();
                    ((api.I5.ShellResult$a) command).$init(buffer);
                    return command;
                case 2:
                    o0 = api.I5.Scp343.longtimeRootShell;
                    command = ((api.I5.RootShell) o0).i(command, buffer);
                    return command;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/util/List; */
    public static Object b(Object self, Object command) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.Intrinsics.g(command, o0);
                    o0 = ((api.I5.Scp343) self).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    command = api.f7.q.m();
                    return command;
                case 2:
                    o0 = api.I5.Scp343.longtimeRootShell;
                    command = ((api.I5.RootShell) o0).j(command);
                    command = ((api.I5.ShellResult) command).get();
                    command = bridge.Runtime.cast(command, api.java.util.List.class);
                    return command;
            }
        }
    }

    /** c([Ljava/lang/String;J)Ljava/util/List; */
    public static Object c(Object self, Object commandsArray, long sleepTime) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "commandsArray";
                    api.kotlin.jvm.internal.Intrinsics.g(commandsArray, o0);
                    o0 = ((api.I5.Scp343) self).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    commandsArray = api.f7.q.m();
                    return commandsArray;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(commandsArray);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) commandsArray)[i2];
                    o4 = api.I5.Scp343.longtimeRootShell;
                    o3 = ((api.I5.RootShell) o4).j(o3);
                    o4 = api.I5.Scp343.threader;
                    ((api.x5.Threader) o4).b(sleepTime);
                    o3 = ((api.I5.ShellResult) o3).get();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Collection.class);
                    ((api.java.util.ArrayList) o0).addAll(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** d([Ljava/lang/String;LI5/d$c;)V */
    public static void d(Object self, Object commandsArray, Object listener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "commandsArray";
                    api.kotlin.jvm.internal.Intrinsics.g(commandsArray, o0);
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.I5.Scp343) self).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(commandsArray);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((Object[]) commandsArray)[i2];
                    o3 = api.I5.Scp343.longtimeRootShell;
                    o1 = ((api.I5.RootShell) o3).k(o1, listener);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.I5.ShellResult) o1).get();
                case 7:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;)LI5/c$a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                case 1:
                    try {
                        o2 = api.I5.Scp343.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Executing command ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o2).debug(o3);
                        o2 = api.java.lang.Runtime.getRuntime();
                        o3 = "su -v";
                        o2 = ((api.java.lang.Runtime) o2).exec(o3);
                        i1 = ((api.java.lang.Process) o2).waitFor();
                        o2 = ((api.java.lang.Process) o2).getInputStream();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o2);
                        o3 = api.java.nio.charset.Charset.defaultCharset();
                        o4 = "defaultCharset(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                        o3 = api.x3.InputStreamExtensions.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.Closeable.a(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o3;
                    block = 11; continue;
                case 5:
                    o2 = caughtError;
                    block = 10; continue;
                case 6:
                    o3 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o4 = caughtError;
                case 9:
                    try {
                        api.q7.Closeable.a(o2, o3);
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o3 = api.I5.Scp343.LOG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "An error occurred while executing command \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o3).debug(arg1, o2);
                case 11:
                    arg1 = api.I5.Scp343$a.$allocate();
                    ((api.I5.Scp343$a) arg1).$init(i1, o0);
                    return arg1;
            }
        }
    }

    /** f()LI5/b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "su -v";
                    o0 = ((api.I5.Scp343) self).e(o0);
                    o1 = ((api.I5.Scp343$a) o0).b();
                    i2 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.I5.Scp343$a) o0).b();
                    o3 = api.I5.Scp343.MAGISK_ROOT_NAME;
                    i1 = api.N8.o.N(o1, o3, i2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.I5.RootState$c.$allocate();
                    o1 = api.I5.RootState$b$a$b.a;
                    ((api.I5.RootState$c) o0).$init(o1);
                    return o0;
                case 3:
                    o1 = ((api.I5.Scp343$a) o0).b();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.I5.Scp343$a) o0).b();
                    o3 = api.I5.Scp343.KERNELSU_ROOT_NAME;
                    i1 = api.N8.o.N(o1, o3, i2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.I5.RootState$c.$allocate();
                    o1 = api.I5.RootState$b$a$a.a;
                    ((api.I5.RootState$c) o0).$init(o1);
                    return o0;
                case 6:
                    i0 = ((api.I5.Scp343$a) o0).a();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.I5.RootState$c.$allocate();
                    o1 = api.I5.RootState$b$b.a;
                    ((api.I5.RootState$c) o0).$init(o1);
                    return o0;
                case 8:
                    o0 = "/system/bin/which su";
                    o1 = "which su";
                    o2 = "/system/xbin/which su";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.f7.q.p(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.I5.Scp343.a;
                    o1 = ((api.I5.Scp343) o2).e(o1);
                    i1 = ((api.I5.Scp343$a) o1).a();
                    if (i1 != 0) { block = 9; continue; }
                case 11:
                    o0 = api.I5.RootState$c.$allocate();
                    o1 = api.I5.RootState$b$b.a;
                    ((api.I5.RootState$c) o0).$init(o1);
                    return o0;
                case 12:
                    o0 = api.I5.RootState$a.a;
                    return o0;
            }
        }
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I5.Scp343) self).f();
                    o1 = api.I5.RootState$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        o0 = api.I5.Scp343.longtimeRootShell;
                        o2 = "id";
                        o0 = ((api.I5.RootShell) o0).j(o2);
                        o2 = ((api.I5.ShellResult) o0).get();
                        o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                        i0 = ((api.I5.ShellResult) o0).isCancelled();
                        if (i0 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        if (i2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = "uid=0";
                        i4 = 2;
                        i5 = 0;
                        o5 = null;
                        i2 = api.N8.o.P(o2, o3, i1, i4, o5);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i0 = 1;
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = api.java.io.IOException.$allocate();
                        o2 = "Command id canceled";
                        ((api.java.io.IOException) o0).$init(o2);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    o2 = api.I5.Scp343.LOG;
                    o3 = "Root check failed:";
                    ((api.C3.Logger) o2).warn(o3, o0);
                case 10:
                    return i1;
            }
        }
    }
}
