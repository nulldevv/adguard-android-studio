package lowered.x8;

/** ResolverConfig.java (x8.z0) */
public final class ResolverConfig {
    /** Lx8/z0; */
    public static Object d;
    /** Ljava/lang/Class; */
    public static Object e;
    /** Ljava/lang/Class; */
    public static Object f;
    /** [Ljava/lang/String; */
    public String[] a;
    /** [Lx8/j0; */
    public Object[] b;
    public int c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        api.x8.ResolverConfig.s();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.x8.ResolverConfig) self).a = o0;
                    ((api.x8.ResolverConfig) self).b = o0;
                    i0 = -1;
                    ((api.x8.ResolverConfig) self).c = i0;
                    i1 = ((api.x8.ResolverConfig) self).j();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.x8.ResolverConfig) self).l();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.x8.ResolverConfig) self).a;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.x8.ResolverConfig) self).b;
                    if (o1 != null) { block = 18; continue; }
                case 6:
                    o1 = "os.name";
                    o1 = api.java.lang.System.getProperty(o1);
                    o2 = "java.vendor";
                    o2 = api.java.lang.System.getProperty(o2);
                    o3 = "Windows";
                    i3 = ((api.java.lang.String) o1).indexOf(o3);
                    if (i3 == i0) { block = 13; continue; }
                case 7:
                    o2 = "95";
                    i2 = ((api.java.lang.String) o1).indexOf(o2);
                    if (i2 != i0) { block = 12; continue; }
                case 8:
                    o2 = "98";
                    i2 = ((api.java.lang.String) o1).indexOf(o2);
                    if (i2 != i0) { block = 12; continue; }
                case 9:
                    o2 = "ME";
                    i1 = ((api.java.lang.String) o1).indexOf(o2);
                    if (i1 == i0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.x8.ResolverConfig) self).h();
                    block = 18; continue;
                case 12:
                    ((api.x8.ResolverConfig) self).f();
                    block = 18; continue;
                case 13:
                    o3 = "NetWare";
                    i1 = ((api.java.lang.String) o1).indexOf(o3);
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.x8.ResolverConfig) self).i();
                    block = 18; continue;
                case 15:
                    o1 = "Android";
                    i1 = ((api.java.lang.String) o2).indexOf(o1);
                    if (i1 == i0) { block = 17; continue; }
                case 16:
                    ((api.x8.ResolverConfig) self).g();
                    block = 18; continue;
                case 17:
                    ((api.x8.ResolverConfig) self).m();
                case 18:
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.NoClassDefFoundError.$allocate();
                    ((api.java.lang.NoClassDefFoundError) o0).$init();
                    arg1 = ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** p()Lx8/z0; */
    public static Object p() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.ResolverConfig.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.x8.ResolverConfig.d;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** s()V */
    public static void s() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x8.ResolverConfig.$allocate();
                    ((api.x8.ResolverConfig) o0).$init();
                    o1 = api.x8.ResolverConfig.e;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "org.xbill.DNS.ResolverConfig";
                    o1 = api.x8.ResolverConfig.c(o1);
                    api.x8.ResolverConfig.e = o1;
                case 2:
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        api.x8.ResolverConfig.d = o0;
                        bridge.Runtime.unlock(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    throw (Throwable) o0;
            }
        }
    }

    /** a(Ljava/lang/String;Ljava/util/List;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "verbose";
                    i0 = api.x8.Options.a(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "adding search ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 2:
                    try {
                        o0 = api.x8.Name.m;
                        arg1 = api.x8.Name.o(arg1, o0);
                    } catch (caught.x8.TextParseException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    i0 = ((api.java.util.List) arg2).contains(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.java.util.List) arg2).add(arg1);
                case 6:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "verbose";
                    i0 = api.x8.Options.a(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "adding server ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                case 4:
                    ((api.java.util.List) arg2).add(arg1);
                    return;
            }
        }
    }

    /** d(Ljava/util/List;Ljava/util/List;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.ResolverConfig) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = new api.java.lang.String[i1];
                    arg1 = ((api.java.util.List) arg1).toArray(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    ((api.x8.ResolverConfig) self).a = arg1;
                case 3:
                    arg1 = ((api.x8.ResolverConfig) self).b;
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.util.List) arg2).size();
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = new api.x8.Name[i1];
                    arg1 = ((api.java.util.List) arg2).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.x8.Name[].class);
                    ((api.x8.ResolverConfig) self).b = arg1;
                case 6:
                    return;
            }
        }
    }

    /** e(I)V */
    public static void e(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.ResolverConfig) self).c;
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    if (arg1 <= 0) { block = 3; continue; }
                case 2:
                    ((api.x8.ResolverConfig) self).c = arg1;
                case 3:
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "winipcfg.out";
                case 1:
                    try {
                        o1 = api.java.lang.Runtime.getRuntime();
                        o2 = api.java.lang.StringBuffer.$allocate();
                        ((api.java.lang.StringBuffer) o2).$init();
                        o3 = "winipcfg /all /batch ";
                        ((api.java.lang.StringBuffer) o2).append(o3);
                        ((api.java.lang.StringBuffer) o2).append(o0);
                        o2 = ((api.java.lang.StringBuffer) o2).$toString();
                        o1 = ((api.java.lang.Runtime) o1).exec(o2);
                        ((api.java.lang.Process) o1).waitFor();
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(o0);
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(o1);
                        o1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o2, o1);
                        ((api.x8.ResolverConfig) self).n(o1);
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(o0);
                        ((api.java.io.File) o1).delete();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 1:
                    try {
                        o2 = "android.os.SystemProperties";
                        o2 = api.java.lang.Class.forName(o2);
                        o3 = "get";
                        o4 = api.x8.ResolverConfig.f;
                        if (o4 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        o4 = "java.lang.String";
                        o4 = api.x8.ResolverConfig.c(o4);
                        api.x8.ResolverConfig.f = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o2).getMethod(o3, o4);
                        o3 = "net.dns1";
                        o4 = "net.dns2";
                        o5 = "net.dns3";
                        o6 = "net.dns4";
                        o3 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
                        i4 = 0;
                        o4 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i5 = 4;
                        if (i4 >= i5) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o5 = ((Object[]) o3)[i4];
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        i6 = 0;
                        o6 = null;
                        o5 = ((api.java.lang.reflect.Method) o2).invoke(o6, o5);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        if (o5 == null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o6 = "^\\d+(\\.\\d+){3}$";
                        i6 = ((api.java.lang.String) o5).matches(o6);
                        if (i6 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        o6 = "^[0-9a-f]+(:[0-9a-f]*)+:[0-9a-f]+$";
                        i6 = ((api.java.lang.String) o5).matches(o6);
                        if (i6 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        i6 = ((api.java.util.ArrayList) o0).contains(o5);
                        if (i6 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        ((api.java.util.ArrayList) o0).add(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 11:
                    ((api.x8.ResolverConfig) self).d(o0, o1);
                    return;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.Runtime.getRuntime();
                        o1 = "ipconfig /all";
                        o0 = ((api.java.lang.Runtime) o0).exec(o1);
                        o1 = ((api.java.lang.Process) o0).getInputStream();
                        ((api.x8.ResolverConfig) self).n(o1);
                        ((api.java.lang.Process) o0).destroy();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = "sys:/etc/resolv.cfg";
        ((api.x8.ResolverConfig) self).k(o0);
        return;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    o3 = "dns.server";
                    o3 = api.java.lang.System.getProperty(o3);
                    o4 = ",";
                    if (o3 == null) { block = 4; continue; }
                case 1:
                    o5 = api.java.util.StringTokenizer.$allocate();
                    ((api.java.util.StringTokenizer) o5).$init(o3, o4);
                case 2:
                    i3 = ((api.java.util.StringTokenizer) o5).hasMoreTokens();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.StringTokenizer) o5).nextToken();
                    ((api.x8.ResolverConfig) self).b(o3, o0);
                    block = 2; continue;
                case 4:
                    o3 = "dns.search";
                    o3 = api.java.lang.System.getProperty(o3);
                    if (o3 == null) { block = 8; continue; }
                case 5:
                    o5 = api.java.util.StringTokenizer.$allocate();
                    ((api.java.util.StringTokenizer) o5).$init(o3, o4);
                case 6:
                    i3 = ((api.java.util.StringTokenizer) o5).hasMoreTokens();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.StringTokenizer) o5).nextToken();
                    ((api.x8.ResolverConfig) self).a(o3, o2);
                    block = 6; continue;
                case 8:
                    ((api.x8.ResolverConfig) self).d(o0, o2);
                    o0 = ((api.x8.ResolverConfig) self).a;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.x8.ResolverConfig) self).b;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i1 = 1;
                case 11:
                    return i1;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o0).$init$2(arg1);
                        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(o0, arg1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 1:
                    o0 = api.java.io.InputStreamReader.$allocate();
                    ((api.java.io.InputStreamReader) o0).$init(arg1);
                    arg1 = api.java.io.BufferedReader.$allocate();
                    ((api.java.io.BufferedReader) arg1).$init(o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    i1 = -1;
                case 2:
                    try {
                        o3 = ((api.java.io.BufferedReader) arg1).readLine();
                        if (o3 == null) { block = 21; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 3:
                    try {
                        o4 = "nameserver";
                        i4 = ((api.java.lang.String) o3).startsWith(o4);
                        if (i4 == 0) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 4:
                    try {
                        o4 = api.java.util.StringTokenizer.$allocate();
                        ((api.java.util.StringTokenizer) o4).$init(o3);
                        ((api.java.util.StringTokenizer) o4).nextToken();
                        o3 = ((api.java.util.StringTokenizer) o4).nextToken();
                        ((api.x8.ResolverConfig) self).b(o3, o0);
                        block = 2; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 5:
                    try {
                        o4 = "domain";
                        i4 = ((api.java.lang.String) o3).startsWith(o4);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 6:
                    try {
                        o4 = api.java.util.StringTokenizer.$allocate();
                        ((api.java.util.StringTokenizer) o4).$init(o3);
                        ((api.java.util.StringTokenizer) o4).nextToken();
                        i3 = ((api.java.util.StringTokenizer) o4).hasMoreTokens();
                        if (i3 != 0) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 7:
                    try {
                        block = 2; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 8:
                    try {
                        i3 = ((api.java.util.List) o2).isEmpty();
                        if (i3 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 9:
                    try {
                        o3 = ((api.java.util.StringTokenizer) o4).nextToken();
                        ((api.x8.ResolverConfig) self).a(o3, o2);
                        block = 2; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 10:
                    try {
                        o4 = "search";
                        i4 = ((api.java.lang.String) o3).startsWith(o4);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 11:
                    try {
                        i4 = ((api.java.util.List) o2).isEmpty();
                        if (i4 != 0) { block = 13; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 12:
                    try {
                        ((api.java.util.List) o2).clear();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 13:
                    try {
                        o4 = api.java.util.StringTokenizer.$allocate();
                        ((api.java.util.StringTokenizer) o4).$init(o3);
                        ((api.java.util.StringTokenizer) o4).nextToken();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 14:
                    try {
                        i3 = ((api.java.util.StringTokenizer) o4).hasMoreTokens();
                        if (i3 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.java.util.StringTokenizer) o4).nextToken();
                        ((api.x8.ResolverConfig) self).a(o3, o2);
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 16:
                    try {
                        o4 = "options";
                        i4 = ((api.java.lang.String) o3).startsWith(o4);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 17:
                    try {
                        o4 = api.java.util.StringTokenizer.$allocate();
                        ((api.java.util.StringTokenizer) o4).$init(o3);
                        ((api.java.util.StringTokenizer) o4).nextToken();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 18:
                    try {
                        i3 = ((api.java.util.StringTokenizer) o4).hasMoreTokens();
                        if (i3 == 0) { block = 2; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 19:
                    try {
                        o3 = ((api.java.util.StringTokenizer) o4).nextToken();
                        o5 = "ndots:";
                        i5 = ((api.java.lang.String) o3).startsWith(o5);
                        if (i5 == 0) { block = 18; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        i1 = ((api.x8.ResolverConfig) self).r(o3);
                        block = 18; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    try {
                        ((api.java.io.BufferedReader) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    ((api.x8.ResolverConfig) self).d(o0, o2);
                    ((api.x8.ResolverConfig) self).e(i1);
                case 23:
                    return;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                case 1:
                    try {
                        o3 = "sun.net.dns.ResolverConfiguration";
                        o3 = api.java.lang.Class.forName(o3);
                        o4 = "open";
                        i5 = 0;
                        o5 = null;
                        o4 = ((api.java.lang.Class) o3).getDeclaredMethod(o4, o5);
                        o4 = ((api.java.lang.reflect.Method) o4).invoke(o5, o5);
                        o6 = "nameservers";
                        o6 = ((api.java.lang.Class) o3).getMethod(o6, o5);
                        o6 = ((api.java.lang.reflect.Method) o6).invoke(o4, o5);
                        o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                        o7 = "searchlist";
                        o3 = ((api.java.lang.Class) o3).getMethod(o7, o5);
                        o3 = ((api.java.lang.reflect.Method) o3).invoke(o4, o5);
                        o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    i4 = ((api.java.util.List) o6).size();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = ((api.java.util.List) o6).size();
                    if (i1 <= 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.List) o6).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.x8.ResolverConfig) self).b(o4, o0);
                    block = 6; continue;
                case 8:
                    i1 = ((api.java.util.List) o3).size();
                    if (i1 <= 0) { block = 12; continue; }
                case 9:
                    o1 = ((api.java.util.List) o3).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.x8.ResolverConfig) self).a(o3, o2);
                    block = 10; continue;
                case 12:
                    ((api.x8.ResolverConfig) self).d(o0, o2);
                    i0 = 1;
                    return i0;
                case 13:
                    return i1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        o0 = "/etc/resolv.conf";
        ((api.x8.ResolverConfig) self).k(o0);
        return;
    }

    /** n(Ljava/io/InputStream;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "org.xbill.DNS.windows.parse.buffer";
                    i1 = 8192;
                    o0 = api.java.lang.Integer.getInteger(o0, i1);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = api.java.io.BufferedInputStream.$allocate();
                    ((api.java.io.BufferedInputStream) o1).$init(arg1, i0);
                    ((api.java.io.BufferedInputStream) o1).mark(i0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.x8.ResolverConfig) self).o(o1, arg1);
                    arg1 = ((api.x8.ResolverConfig) self).a;
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    try {
                        ((api.java.io.BufferedInputStream) o1).reset();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = api.java.util.Locale.$allocate();
                    o0 = "";
                    ((api.java.util.Locale) arg1).$init(o0, o0);
                    ((api.x8.ResolverConfig) self).o(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** o(Ljava/io/InputStream;Ljava/util/Locale;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i3 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = ":";
                    o3 = api.x8.ResolverConfig.e;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o3 = "org.xbill.DNS.ResolverConfig";
                    o3 = api.x8.ResolverConfig.c(o3);
                    api.x8.ResolverConfig.e = o3;
                case 2:
                    o3 = ((api.java.lang.Class) o3).getPackage();
                    o3 = ((api.java.lang.Package) o3).getName();
                    o4 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o4).$init();
                    ((api.java.lang.StringBuffer) o4).append(o3);
                    o3 = ".windows.DNSServer";
                    ((api.java.lang.StringBuffer) o4).append(o3);
                    o3 = ((api.java.lang.StringBuffer) o4).$toString();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.ResourceBundle.getBundle(o3, o1);
                    block = 5; continue;
                case 4:
                    o1 = api.java.util.ResourceBundle.getBundle(o3);
                case 5:
                    o3 = "host_name";
                    o3 = ((api.java.util.ResourceBundle) o1).getString(o3);
                    o4 = "primary_dns_suffix";
                    o4 = ((api.java.util.ResourceBundle) o1).getString(o4);
                    o5 = "dns_suffix";
                    o5 = ((api.java.util.ResourceBundle) o1).getString(o5);
                    o6 = "dns_servers";
                    o1 = ((api.java.util.ResourceBundle) o1).getString(o6);
                    o6 = api.java.io.BufferedReader.$allocate();
                    o7 = api.java.io.InputStreamReader.$allocate();
                    o8 = arg1;
                    ((api.java.io.InputStreamReader) o7).$init(o8);
                    ((api.java.io.BufferedReader) o6).$init(o7);
                case 6:
                    try {
                        o7 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o7).$init();
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 7:
                    try {
                        i10 = 0;
                        o10 = null;
                        i11 = 0;
                        o11 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 8:
                    try {
                        o12 = ((api.java.io.BufferedReader) o6).readLine();
                        if (o12 == null) { block = 44; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 9:
                    try {
                        o13 = api.java.util.StringTokenizer.$allocate();
                        ((api.java.util.StringTokenizer) o13).$init(o12);
                        i14 = ((api.java.util.StringTokenizer) o13).hasMoreTokens();
                        if (i14 != 0) { block = 11; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 10:
                    try {
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 11:
                    try {
                        o14 = ((api.java.util.StringTokenizer) o13).nextToken();
                        i15 = ((api.java.lang.String) o12).indexOf(o2);
                        i9 = -1;
                        if (i15 == i9) { block = 13; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 12:
                    try {
                        i10 = 0;
                        o10 = null;
                        i11 = 0;
                        o11 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 13:
                    try {
                        i15 = ((api.java.lang.String) o12).indexOf(o3);
                        arg2 = o3;
                        i3 = 1;
                        if (i15 == i9) { block = 22; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 14:
                    try {
                        i9 = ((api.java.util.StringTokenizer) o13).hasMoreTokens();
                        if (i9 == 0) { block = 17; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 15:
                    try {
                        o14 = ((api.java.util.StringTokenizer) o13).nextToken();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 16:
                    block = 14; continue;
                case 17:
                    i9 = 0;
                    o9 = null;
                case 18:
                    try {
                        o9 = api.x8.Name.o(o14, o9);
                    } catch (caught.x8.TextParseException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 19:
                    try {
                        i9 = ((api.x8.Name) o9).r();
                        if (i9 != i3) { block = 21; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 20:
                    try {
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 21:
                    try {
                        ((api.x8.ResolverConfig) o0).a(o14, o8);
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 22:
                    try {
                        i15 = ((api.java.lang.String) o12).indexOf(o4);
                        if (i15 == i9) { block = 29; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 23:
                    try {
                        i9 = ((api.java.util.StringTokenizer) o13).hasMoreTokens();
                        if (i9 == 0) { block = 25; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 24:
                    try {
                        o14 = ((api.java.util.StringTokenizer) o13).nextToken();
                        block = 23; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 25:
                    try {
                        i9 = ((api.java.lang.String) o14).$equals(o2);
                        if (i9 == 0) { block = 27; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 26:
                    try {
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 27:
                    try {
                        ((api.x8.ResolverConfig) o0).a(o14, o8);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 28:
                    try {
                        i10 = i3;
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 29:
                    try {
                        if (i10 != 0) { block = 39; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 30:
                    try {
                        i15 = ((api.java.lang.String) o12).indexOf(o5);
                        if (i15 == i9) { block = 32; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 31:
                    try {
                        block = 39; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 32:
                    try {
                        if (i11 != 0) { block = 34; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 33:
                    try {
                        i12 = ((api.java.lang.String) o12).indexOf(o1);
                        if (i12 == i9) { block = 42; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 34:
                    try {
                        i9 = ((api.java.util.StringTokenizer) o13).hasMoreTokens();
                        if (i9 == 0) { block = 36; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 35:
                    try {
                        o14 = ((api.java.util.StringTokenizer) o13).nextToken();
                        block = 34; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 36:
                    try {
                        i9 = ((api.java.lang.String) o14).$equals(o2);
                        if (i9 == 0) { block = 38; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 37:
                    try {
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 38:
                    try {
                        ((api.x8.ResolverConfig) o0).b(o14, o7);
                        i11 = i3;
                        block = 42; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 39:
                    try {
                        i9 = ((api.java.util.StringTokenizer) o13).hasMoreTokens();
                        if (i9 == 0) { block = 41; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 40:
                    try {
                        o14 = ((api.java.util.StringTokenizer) o13).nextToken();
                        block = 39; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 41:
                    try {
                        i9 = ((api.java.lang.String) o14).$equals(o2);
                        if (i9 == 0) { block = 43; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        o3 = arg2;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        ((api.x8.ResolverConfig) o0).a(o14, o8);
                        block = 28; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    try {
                        ((api.x8.ResolverConfig) o0).d(o7, o8);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    return;
            }
        }
    }

    /** q()I */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.ResolverConfig) self).c;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    return i0;
            }
        }
    }

    /** r(Ljava/lang/String;)I */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 1:
                    try {
                        i0 = api.java.lang.Integer.parseInt(arg1);
                        if (i0 < 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = "verbose";
                        i1 = api.x8.Options.a(o1);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.lang.System.out;
                        o2 = api.java.lang.StringBuffer.$allocate();
                        ((api.java.lang.StringBuffer) o2).$init();
                        o3 = "setting ndots ";
                        ((api.java.lang.StringBuffer) o2).append(o3);
                        ((api.java.lang.StringBuffer) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuffer) o2).$toString();
                        ((api.java.io.PrintStream) o1).println(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return i0;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** t()[Lx8/j0; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.x8.ResolverConfig) self).b;
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.ResolverConfig) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
            }
        }
    }

    /** v()[Ljava/lang/String; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.x8.ResolverConfig) self).a;
        return o0;
    }
}
