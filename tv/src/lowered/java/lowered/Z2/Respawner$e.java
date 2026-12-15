package lowered.Z2;

/** Respawner.kt (Z2.f$e) */
public final class Respawner$e {
    /** LZ2/e; */
    public Object e;

    /** <init>(LZ2/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.Z2.Respawner$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z2.Respawner$e) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.Z2.Respawner.a();
                        o1 = "Configuring User Space modules...";
                        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                        o0 = ((api.Z2.Respawner$e) self).e;
                        ((api.Z2.RespawnConfigurator) o0).e();
                        o0 = api.Z2.Respawner.a();
                        o1 = "User Space modules configured, warming up User Space modules...";
                        ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                        o0 = ((api.Z2.Respawner$e) self).e;
                        ((api.Z2.RespawnConfigurator) o0).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    o0 = api.Z2.Respawner.a();
                    o1 = "User Space modules warmed up. Spawning has been completed";
                    ((api.F2.AsyncLoggerDecorator) o0).info(o1);
                    o0 = api.Z2.Respawner.c();
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.Z2.Respawner$a.Active;
                        api.Z2.Respawner.d(o1);
                        o1 = api.Z2.Respawner.b();
                        i2 = 0;
                        o2 = null;
                        ((api.p2.OptionalAtomicHolder) o1).setValue(o2);
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 5:
                    o0 = caughtError;
                    o1 = api.Z2.Respawner.a();
                    o2 = "User Space modules have failed; spawning cannot be retried";
                    ((api.F2.AsyncLoggerDecorator) o1).error(o2, o0);
                    o1 = api.Z2.Respawner.c();
                    bridge.Runtime.lock(o1);
                case 6:
                    try {
                        o2 = api.Z2.Respawner$a.Failed;
                        api.Z2.Respawner.d(o2);
                        o2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
