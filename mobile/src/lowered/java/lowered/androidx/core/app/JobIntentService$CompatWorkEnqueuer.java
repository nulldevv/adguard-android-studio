package lowered.androidx.core.app;

/** JobIntentService.java (androidx.core.app.JobIntentService$CompatWorkEnqueuer) */
public final class JobIntentService$CompatWorkEnqueuer {
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/os/PowerManager$WakeLock; */
    public Object mLaunchWakeLock;
    public boolean mLaunchingService;
    /** Landroid/os/PowerManager$WakeLock; */
    public Object mRunWakeLock;
    public boolean mServiceProcessing;

    /** <init>(Landroid/content/Context;Landroid/content/ComponentName;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.androidx.core.app.JobIntentService$WorkEnqueuer) self).$init(arg2);
        o0 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mContext = o0;
        o0 = "power";
        arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.PowerManager.class);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.android.content.ComponentName) arg2).getClassName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ":launch";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 1;
        o0 = ((api.android.os.PowerManager) arg1).newWakeLock(i1, o0);
        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchWakeLock = o0;
        i2 = 0;
        o2 = null;
        ((api.android.os.PowerManager$WakeLock) o0).setReferenceCounted(i2);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg2 = ((api.android.content.ComponentName) arg2).getClassName();
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ":run";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.android.os.PowerManager) arg1).newWakeLock(i1, arg2);
        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mRunWakeLock = arg1;
        ((api.android.os.PowerManager$WakeLock) arg1).setReferenceCounted(i2);
        return;
    }

    /** enqueueWork(Landroid/content/Intent;)V */
    public static void enqueueWork(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init$2(arg1);
                    arg1 = ((api.androidx.core.app.JobIntentService$WorkEnqueuer) self).mComponentName;
                    ((api.android.content.Intent) o0).setComponent(arg1);
                    arg1 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mContext;
                    arg1 = ((api.android.content.Context) arg1).startService(o0);
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        iA1 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchingService;
                        if (iA1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        iA1 = 1;
                        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchingService = iA1;
                        iA1 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mServiceProcessing;
                        if (iA1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchWakeLock;
                        l0 = 60000L;
                        ((api.android.os.PowerManager$WakeLock) arg1).acquire(l0);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
                case 9:
                    return;
            }
        }
    }

    /** serviceProcessingFinished()V */
    public static void serviceProcessingFinished(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mServiceProcessing;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchingService;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchWakeLock;
                        l1 = 60000L;
                        ((api.android.os.PowerManager$WakeLock) o0).acquire(l1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mServiceProcessing = i0;
                        o0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mRunWakeLock;
                        ((api.android.os.PowerManager$WakeLock) o0).release();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** serviceProcessingStarted()V */
    public static void serviceProcessingStarted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mServiceProcessing;
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = 1;
                        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mServiceProcessing = i0;
                        o0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mRunWakeLock;
                        l1 = 600000L;
                        ((api.android.os.PowerManager$WakeLock) o0).acquire(l1);
                        o0 = ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchWakeLock;
                        ((api.android.os.PowerManager$WakeLock) o0).release();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** serviceStartReceived()V */
    public static void serviceStartReceived(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.androidx.core.app.JobIntentService$CompatWorkEnqueuer) self).mLaunchingService = i0;
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }
}
