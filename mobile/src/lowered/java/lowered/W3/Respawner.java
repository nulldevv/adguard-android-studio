package lowered.W3;

/** Respawner.kt (W3.f) */
public final class Respawner {
    /** LW3/f; */
    public static Object a;
    /** LC3/a; */
    public static Object LOG;
    /** Le7/g; */
    public static Object serial;
    /** Ljava/lang/Object; */
    public static Object sync;
    /** LW3/f$a; */
    public static Object state;
    /** Lm3/B; */
    public static Object spawnFuture;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.W3.Respawner.$allocate();
        ((api.W3.Respawner) o0).$init();
        api.W3.Respawner.a = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.W3.Respawner.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.W3.Respawner.LOG = o0;
        o0 = api.W3.Respawner$c.e;
        o0 = api.e7.h.b(o0);
        api.W3.Respawner.serial = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.W3.Respawner.sync = o0;
        o0 = api.W3.Respawner$a.Initial;
        api.W3.Respawner.state = o0;
        o0 = api.m3.OptionalAtomicHolder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.OptionalAtomicHolder) o0).$init(o1);
        api.W3.Respawner.spawnFuture = o0;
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
        o0 = api.W3.Respawner.LOG;
        return o0;
    }

    /** b()Lm3/B; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.W3.Respawner.spawnFuture;
        return o0;
    }

    /** c()Ljava/lang/Object; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.W3.Respawner.sync;
        return o0;
    }

    /** d(LW3/f$a;)V */
    public static void d(Object arg1) throws Throwable {
        api.W3.Respawner.state = arg1;
        return;
    }

    /** e(Ljava/lang/Throwable;)V */
    public static void e(Object self, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W3.Respawner$a.Failed;
        api.W3.Respawner.state = o0;
        o0 = api.W3.Respawner.spawnFuture;
        o1 = api.m3.Future.$allocate();
        o2 = api.W3.Respawner$b.$allocate();
        ((api.W3.Respawner$b) o2).$init(failure);
        ((api.m3.Future) o1).$init(o2);
        ((api.m3.OptionalAtomicHolder) o0).setValue(o1);
        return;
    }

    /** f()Lm3/L; */
    public static Object getSerial(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.W3.Respawner.serial;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.SerialWorkExecutor$L.class);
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.W3.Respawner.sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.W3.Respawner.LOG;
                        o2 = ((api.W3.RespawnConfigurator) arg1).getName();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Request \'spawn\' received, configurator\'s name: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o2 = api.W3.Respawner.state;
                        o3 = api.W3.Respawner$a.Initial;
                        if (o2 == o3) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.W3.Respawner.state;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Spawning cannot be performed because the respawner is not in the initial state, current state: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).info(arg1);
                        arg1 = api.W3.Respawner.spawnFuture;
                        arg1 = ((api.m3.OptionalAtomicHolder) arg1).getValue();
                        arg1 = bridge.Runtime.cast(arg1, api.m3.Future.class);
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
                        o2 = api.W3.Respawner$a.Spawning;
                        api.W3.Respawner.state = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = "Spawning is starting...";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o2 = "Configuring Boot DI...";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o2 = "Boot DI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 7:
                    try {
                        ((api.W3.RespawnConfigurator) arg1).b();
                        o2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 8:
                    try {
                        o2 = "Boot DI configured";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o2 = "Scheduling the Boot modules";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 9:
                    try {
                        o3 = api.W3.Respawner.a;
                        o4 = ((api.W3.Respawner) o3).getSerial();
                        o5 = api.W3.Respawner$d.$allocate();
                        ((api.W3.Respawner$d) o5).$init(arg1);
                        ((api.m3.WorkExecutor$P) o4).d(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 10:
                    try {
                        o2 = "Configuring User Space DI...";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o2 = "User Space DI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 11:
                    try {
                        ((api.W3.RespawnConfigurator) arg1).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 12:
                    try {
                        o2 = "User Space DI configured";
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        o1 = "Scheduling the User Space modules";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.W3.Respawner) o3).getSerial();
                        o3 = api.W3.Respawner$e.$allocate();
                        ((api.W3.Respawner$e) o3).$init(arg1);
                        arg1 = api.m3.ReportedFailures$F.b(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 14:
                    try {
                        o1 = api.W3.Respawner.spawnFuture;
                        o2 = api.W3.Respawner.state;
                        o3 = api.W3.Respawner$a.Active;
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
                        ((api.m3.OptionalAtomicHolder) o1).setValue(o2);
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
                        o2 = api.W3.Respawner.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o2).error(o1, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 25:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.Respawner.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 26:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.Respawner.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 27:
                    try {
                        arg1 = caughtError;
                        o1 = api.W3.Respawner.LOG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = " has failed; spawning cannot be retried";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).error(o2, arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 28:
                    try {
                        o1 = api.W3.Respawner.a;
                        ((api.W3.Respawner) o1).e(arg1);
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
