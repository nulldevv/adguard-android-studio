package lowered.androidx.legacy.content;

/** WakefulBroadcastReceiver.java (androidx.legacy.content.WakefulBroadcastReceiver) */
public final class WakefulBroadcastReceiver {
    public static final String EXTRA_WAKE_LOCK_ID = "androidx.contentpager.content.wakelockid";
    public static int mNextId;
    /** Landroid/util/SparseArray; */
    public static Object sActiveWakeLocks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        api.androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks = o0;
        i0 = 1;
        api.androidx.legacy.content.WakefulBroadcastReceiver.mNextId = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** completeWakefulIntent(Landroid/content/Intent;)Z */
    public static int completeWakefulIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidx.contentpager.content.wakelockid";
                    i1 = 0;
                    o1 = null;
                    iA0 = ((api.android.content.Intent) arg1).getIntExtra(o0, i1);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.android.util.SparseArray) o0).get(iA0);
                        o1 = bridge.Runtime.cast(o1, api.android.os.PowerManager$WakeLock.class);
                        i2 = 1;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.android.os.PowerManager$WakeLock) o1).release();
                        ((api.android.util.SparseArray) o0).remove(iA0);
                        bridge.Runtime.unlock(o0);
                        return i2;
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
                        o1 = "WakefulBroadcastReceiv.";
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "No active wake lock id #";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(iA0);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o1, arg1);
                        bridge.Runtime.unlock(o0);
                        return i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** startWakefulService(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName; */
    public static Object startWakefulService(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.androidx.legacy.content.WakefulBroadcastReceiver.mNextId;
                        i2 = i1 + 1;
                        api.androidx.legacy.content.WakefulBroadcastReceiver.mNextId = i2;
                        i3 = 1;
                        if (i2 > 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.androidx.legacy.content.WakefulBroadcastReceiver.mNextId = i3;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = "androidx.contentpager.content.wakelockid";
                        ((api.android.content.Intent) arg2).putExtra$2(o2, i1);
                        arg2 = ((api.android.content.Context) arg1).startService(arg2);
                        if (arg2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA0 = 0;
                        arg1 = null;
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = "power";
                        arg1 = ((api.android.content.Context) arg1).getSystemService(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.PowerManager.class);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "androidx.core:wake:";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        o4 = ((api.android.content.ComponentName) arg2).flattenToShortString();
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        arg1 = ((api.android.os.PowerManager) arg1).newWakeLock(i3, o2);
                        i2 = 0;
                        o2 = null;
                        ((api.android.os.PowerManager$WakeLock) arg1).setReferenceCounted(i2);
                        l2 = 60000L;
                        ((api.android.os.PowerManager$WakeLock) arg1).acquire(l2);
                        ((api.android.util.SparseArray) o0).put(i1, arg1);
                        bridge.Runtime.unlock(o0);
                        return arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }
}
