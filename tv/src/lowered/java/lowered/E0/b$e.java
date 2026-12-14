package lowered.E0;

/** E0.b$e */
public final class b$e {
    /** LE0/b; */
    public Object e;

    /** <init>(LE0/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E0.b$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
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
                    o0 = ((api.E0.b$e) self).e;
                    o0 = api.E0.b.z0(o0);
                    i0 = ((api.H0.e) o0).b();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.E0.b$e) self).e;
                    o1 = api.E0.b.O0(o1);
                    o2 = api.E0.a$c.a;
                    o3 = api.E0.a$c.class;
                    o3 = api.kotlin.jvm.internal.G.b(o3);
                    ((api.p2.e) o1).b(o3, o2);
                case 2:
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    o1 = ((api.E0.b$e) self).e;
                    o1 = api.E0.b.S1(o1);
                    o2 = ((api.E0.b$e) self).e;
                    bridge.Runtime.lock(o1);
                case 4:
                    try {
                        o2 = api.E0.b.R1(o2);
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
                        o3 = bridge.Runtime.cast(o3, api.E0.a$d.class);
                        ((api.E0.a$d) o3).z0();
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
                        o2 = api.m6.E.a;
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
                    o1 = ((api.E0.b$e) self).e;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.E0.a$a$b$a.a;
                    block = 14; continue;
                case 13:
                    o0 = api.E0.a$a$a.a;
                case 14:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.E0.b.Z1(o1, o0, o3, i2, o3);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.b$e) self).a();
        return o0;
    }
}
