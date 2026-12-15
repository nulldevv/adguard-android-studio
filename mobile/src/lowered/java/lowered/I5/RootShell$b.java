package lowered.I5;

/** RootShell.kt (I5.a$b) */
public final class RootShell$b {
    /** LI5/a; */
    public Object e;

    /** <init>(LI5/a;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.I5.RootShell$b) self).e = arg1;
        arg1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg1).$init();
        o0 = "ShellHandler-";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
        ((api.java.lang.Thread) self).$init(arg1);
        iA1 = 1;
        ((api.java.lang.Thread) self).setDaemon(iA1);
        return;
    }

    /** a(LI5/a$b;Ljava/lang/String;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.I5.RootShell$b) arg1).b(arg2);
        return;
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object self, Object line) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) line).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.I5.RootShell$b) self).e;
                    o0 = api.I5.RootShell.b(o0);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.P(line, o0, i3, i1, o2);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    line = ((api.I5.RootShell$b) self).e;
                    bridge.Runtime.lock(self);
                case 3:
                    try {
                        line = api.I5.RootShell.d(line);
                        line = ((api.java.util.concurrent.ConcurrentLinkedQueue) line).poll();
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    line = bridge.Runtime.cast(line, api.I5.ShellResult.class);
                    if (line == null) { block = 8; continue; }
                case 5:
                    ((api.I5.ShellResult) line).c();
                    block = 8; continue;
                case 6:
                    line = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) line;
                case 7:
                    o0 = ((api.I5.RootShell$b) self).e;
                    api.I5.RootShell.a(o0, line, i3);
                case 8:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.java.io.BufferedReader.$allocate();
                        o3 = api.java.io.InputStreamReader.$allocate();
                        o4 = ((api.I5.RootShell$b) self).e;
                        o4 = api.I5.RootShell.e(o4);
                        if (o4 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o4 = ((api.java.lang.Process) o4).getInputStream();
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o4 = o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.java.io.InputStreamReader) o3).$init(o4);
                        ((api.java.io.BufferedReader) o2).$init(o3);
                        o3 = api.I5.RootShell$b$a.$allocate();
                        ((api.I5.RootShell$b$a) o3).$init(self);
                        api.q7.ReadWrite$o.c(o2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o3 = ((api.java.lang.Throwable) o2).getMessage();
                    if (o3 == null) { block = 16; continue; }
                case 8:
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    o6 = "Stream closed";
                    i3 = api.N8.o.P(o3, o6, i4, i5, o1);
                    if (i3 != i0) { block = 16; continue; }
                case 9:
                    o2 = ((api.I5.RootShell$b) self).e;
                    o2 = api.I5.RootShell.e(o2);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Process) o2).waitFor();
                    o1 = api.java.lang.Integer.valueOf(i1);
                case 11:
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = ((api.java.lang.Integer) o1).intValue();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.I5.RootShell$b) self).e;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Root shell exited with non-zero exit status: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.I5.RootShell.a(o2, o1, i0);
                case 15:
                    return;
                case 16:
                    throw (Throwable) o2;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\" closed";
                    o1 = "Root shell \"";
                case 1:
                    try {
                        ((api.I5.RootShell$b) self).c();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    o2 = api.I5.RootShell.c();
                    o3 = ((api.java.lang.Thread) self).getName();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                case 3:
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).warn(o0);
                    o0 = ((api.I5.RootShell$b) self).e;
                    api.I5.RootShell.f(o0);
                    block = 8; continue;
                case 4:
                    o2 = caughtError;
                    block = 9; continue;
                case 5:
                    o2 = caughtError;
                case 6:
                    try {
                        o3 = ((api.I5.RootShell$b) self).e;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Root shell destroyed: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        i4 = 1;
                        api.I5.RootShell.a(o3, o2, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    o2 = api.I5.RootShell.c();
                    o3 = ((api.java.lang.Thread) self).getName();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    block = 3; continue;
                case 8:
                    return;
                case 9:
                    o3 = api.I5.RootShell.c();
                    o4 = ((api.java.lang.Thread) self).getName();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o3).warn(o0);
                    o0 = ((api.I5.RootShell$b) self).e;
                    api.I5.RootShell.f(o0);
                    throw (Throwable) o2;
            }
        }
    }
}
