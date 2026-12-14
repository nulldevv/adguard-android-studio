package lowered.W3;

/** W3.f */
public final class f {
    /** LW3/f; */
    public static Object a;
    /** LC3/a; */
    public static Object b;
    /** Le7/g; */
    public static Object c;
    /** Ljava/lang/Object; */
    public static Object d;
    /** LW3/f$a; */
    public static Object e;
    /** Lm3/B; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.W3.f.$allocate();
        ((api.W3.f) o0).$init();
        api.W3.f.a = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.W3.f.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.W3.f.b = o0;
        o0 = api.W3.f$c.e;
        o0 = api.e7.h.b(o0);
        api.W3.f.c = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.W3.f.d = o0;
        o0 = api.W3.f$a.Initial;
        api.W3.f.e = o0;
        o0 = api.m3.B.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.B) o0).$init(o1);
        api.W3.f.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LC3/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.W3.f.b;
        return o0;
    }

    /** b()Lm3/B; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.W3.f.f;
        return o0;
    }

    /** c()Ljava/lang/Object; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.W3.f.d;
        return o0;
    }

    /** d(LW3/f$a;)V */
    public static void d(Object arg1) throws Throwable {
        api.W3.f.e = arg1;
        return;
    }

    /** e(Ljava/lang/Throwable;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W3.f$a.Failed;
        api.W3.f.e = o0;
        o0 = api.W3.f.f;
        o1 = api.m3.s.$allocate();
        o2 = api.W3.f$b.$allocate();
        ((api.W3.f$b) o2).$init(arg1);
        ((api.m3.s) o1).$init(o2);
        ((api.m3.B) o0).b(o1);
        return;
    }

    /** f()Lm3/L; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.W3.f.c;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.L.class);
        return o0;
    }

    /** g(LW3/e;)Lm3/s; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configurator";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.W3.f.d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.W3.f.b;
                        o2 = ((api.W3.e) arg1).getName();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Request \'spawn\' received, configurator\'s name: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o1).info(o2);
                        o2 = api.W3.f.e;
                        o3 = api.W3.f$a.Initial;
                        if (o2 == o3) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.W3.f.e;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Spawning cannot be performed because the respawner is not in the initial state, current state: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.a) o1).info(arg1);
                        arg1 = api.W3.f.f;
                        arg1 = ((api.m3.B) arg1).a();
                        arg1 = bridge.Runtime.cast(arg1, api.m3.s.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 29; continue;
                case 5:
                    try {
                        o2 = api.W3.f$a.Spawning;
                        api.W3.f.e = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = "Spawning is starting...";
                        ((api.C3.a) o1).info(o2);
                        o2 = "Configuring Boot DI...";
                        ((api.C3.a) o1).info(o2);
                        o2 = "Boot DI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 7:
                    try {
                        ((api.W3.e) arg1).b();
                        o2 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 8:
                    try {
                        o2 = "Boot DI configured";
                        ((api.C3.a) o1).info(o2);
                        o2 = "Scheduling the Boot modules";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 9:
                    try {
                        o3 = api.W3.f.a;
                        o4 = ((api.W3.f) o3).f();
                        o5 = api.W3.f$d.$allocate();
                        ((api.W3.f$d) o5).$init(arg1);
                        ((api.m3.P) o4).d(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 10:
                    try {
                        o2 = "Configuring User Space DI...";
                        ((api.C3.a) o1).info(o2);
                        o2 = "User Space DI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 11:
                    try {
                        ((api.W3.e) arg1).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 12:
                    try {
                        o2 = "User Space DI configured";
                        ((api.C3.a) o1).info(o2);
                        o1 = "Scheduling the User Space modules";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.W3.f) o3).f();
                        o3 = api.W3.f$e.$allocate();
                        ((api.W3.f$e) o3).$init(arg1);
                        arg1 = api.m3.F.b(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 14:
                    try {
                        o1 = api.W3.f.f;
                        o2 = api.W3.f.e;
                        o3 = api.W3.f$a.Active;
                        if (o2 == o3) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 15:
                    try {
                        i2 = 1;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 16:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 17:
                    try {
                        if (i2 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 18:
                    try {
                        o2 = arg1;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 19:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        ((api.m3.B) o1).b(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 22:
                    arg1 = caughtError;
                    block = 28; continue;
                case 23:
                    arg1 = caughtError;
                case 24:
                    try {
                        o2 = api.W3.f.b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o2).error(o1, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 25:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.f.b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 26:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.f.b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 27:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.f.b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 28:
                    try {
                        o1 = api.W3.f.a;
                        ((api.W3.f) o1).e(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 29:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
