package lowered.com.adguard.android.management;

/** com.adguard.android.management.ApplicationLifecycleManager */
public final class ApplicationLifecycleManager {
    /** Lp2/e; */
    public Object e;
    /** Lp2/M; */
    public Object i;
    public boolean j;

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).e = arg1;
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).i = arg2;
        arg1 = ((api.p2.M) arg2).a();
        arg2 = api.com.adguard.android.management.ApplicationLifecycleManager$a.$allocate();
        ((api.com.adguard.android.management.ApplicationLifecycleManager$a) arg2).$init(self);
        api.p2.L.a(arg1, arg2);
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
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
                        i0 = ((api.com.adguard.android.management.ApplicationLifecycleManager) self).j;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).j = arg1;
                        o0 = ((api.com.adguard.android.management.ApplicationLifecycleManager) self).e;
                        o1 = api.com.adguard.android.management.ApplicationLifecycleManager$b.$allocate();
                        ((api.com.adguard.android.management.ApplicationLifecycleManager$b) o1).$init(arg1);
                        oA1 = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                        oA1 = api.kotlin.jvm.internal.G.b(oA1);
                        ((api.p2.e) o0).b(oA1, o1);
                        oA1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).b(i0);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).b(i0);
        return;
    }
}
