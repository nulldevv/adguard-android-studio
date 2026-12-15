package lowered.com.adguard.android.management;

/** ApplicationLifecycleManager.kt (com.adguard.android.management.ApplicationLifecycleManager) */
public final class ApplicationLifecycleManager {
    /** Lm3/e; */
    public Object bus;
    /** Lm3/N; */
    public Object threading;
    public boolean foreground;

    /** <init>(Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).bus = bus;
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).threading = threading;
        bus = ((api.m3.Threading) threading).getMain();
        threading = api.com.adguard.android.management.ApplicationLifecycleManager$a.$allocate();
        ((api.com.adguard.android.management.ApplicationLifecycleManager$a) threading).$init(self);
        api.m3.SerialWorkExecutor$M.a(bus, threading);
        return;
    }

    /** a()Z */
    public static int getForeground(Object self) throws Throwable {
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
                        i0 = ((api.com.adguard.android.management.ApplicationLifecycleManager) self).foreground;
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
    public static void setForeground(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).foreground = arg1;
                        o0 = ((api.com.adguard.android.management.ApplicationLifecycleManager) self).bus;
                        o1 = api.com.adguard.android.management.ApplicationLifecycleManager$b.$allocate();
                        ((api.com.adguard.android.management.ApplicationLifecycleManager$b) o1).$init(arg1);
                        oA1 = api.com.adguard.android.management.ApplicationLifecycleManager$b.class;
                        oA1 = api.kotlin.jvm.internal.Reflection.b(oA1);
                        ((api.m3.Bus$e) o0).a(oA1, o1);
                        oA1 = api.e7.Unit.a;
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
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).setForeground(i0);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.management.ApplicationLifecycleManager) self).setForeground(i0);
        return;
    }
}
