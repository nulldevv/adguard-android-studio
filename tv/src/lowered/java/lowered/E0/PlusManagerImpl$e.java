package lowered.E0;

/** PlusManagerImpl.kt (E0.b$e) */
public final class PlusManagerImpl$e {
    /** LE0/b; */
    public Object e;

    /** <init>(LE0/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E0.PlusManagerImpl$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LH0/i; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.PlusManagerImpl$e) self).e;
                    o0 = api.E0.PlusManagerImpl.z0(o0);
                    i0 = ((api.H0.PlusManagerBackendSupporter) o0).b();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.E0.PlusManagerImpl$e) self).e;
                    o1 = api.E0.PlusManagerImpl.O0(o1);
                    o2 = api.E0.PlusManager$c.a;
                    o3 = api.E0.PlusManager$c.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.p2.Bus) o1).b(o3, o2);
                case 2:
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    o1 = ((api.E0.PlusManagerImpl$e) self).e;
                    o1 = api.E0.PlusManagerImpl.S1(o1);
                    o2 = ((api.E0.PlusManagerImpl$e) self).e;
                    bridge.Runtime.lock(o1);
                case 4:
                    try {
                        o2 = api.E0.PlusManagerImpl.R1(o2);
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.E0.PlusManager$d.class);
                        ((api.E0.PlusManager$d) o3).z0();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o1);
                    block = 11; continue;
                case 10:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
                case 11:
                    o1 = ((api.E0.PlusManagerImpl$e) self).e;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.E0.PlusManager$a$b$a.a;
                    block = 14; continue;
                case 13:
                    o0 = api.E0.PlusManager$a$a.a;
                case 14:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.E0.PlusManagerImpl.Z1(o1, o0, o3, i2, o3);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.PlusManagerImpl$e) self).a();
        return o0;
    }
}
