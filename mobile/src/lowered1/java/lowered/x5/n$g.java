package lowered.x5;

/** x5.n$g */
public final class n$g {
    /** Lx5/n; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Lt7/a; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    public boolean l;

    /** <init>(Lx5/n;Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.x5.n$g) self).e = arg1;
        ((api.x5.n$g) self).i = arg2;
        ((api.x5.n$g) self).j = arg3;
        ((api.x5.n$g) self).k = arg4;
        ((api.x5.n$g) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.x5.n$g) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.n$g) self).e;
                    o0 = api.x5.n.e(o0);
                    o1 = ((api.x5.n$g) self).e;
                    o2 = ((api.x5.n$g) self).i;
                    o3 = ((api.x5.n$g) self).k;
                    i4 = ((api.x5.n$g) self).l;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.x5.n.b(o1, o2);
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.x5.n.a(o1, o2, o3, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    o1 = caughtError;
                    block = 11; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.x5.n$g) self).e;
                    o1 = ((api.x5.n$g) self).i;
                    o2 = ((api.x5.n$g) self).j;
                    o0 = api.x5.n.d(o0, o1, o2);
                    o0 = ((api.m3.s) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.C5.b.class);
                    o0 = ((api.C5.b) o0).a();
                    o1 = ((api.x5.n$g) self).e;
                    o1 = api.x5.n.e(o1);
                    o2 = ((api.x5.n$g) self).e;
                    o3 = ((api.x5.n$g) self).i;
                    o4 = ((api.x5.n$g) self).k;
                    i5 = ((api.x5.n$g) self).l;
                    bridge.Runtime.lock(o1);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    try {
                        api.x5.n.f(o2, o3, o0);
                        block = 8; continue;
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
                        o6 = api.x5.n.c(o2);
                        ((api.java.util.HashMap) o6).remove(o3);
                        api.x5.n.a(o2, o0, o4, i5);
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o1);
                    return;
                case 10:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
