package lowered.androidx.work.impl.utils;

/** WakeLocks.kt (androidx.work.impl.utils.WakeLocks) */
public final class WakeLocks {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "WakeLocks";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        o1 = "tagWithPrefix(\"WakeLocks\")";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.work.impl.utils.WakeLocks.TAG = o0;
        return;
    }

    /** checkWakeLocks()V */
    public static void checkWakeLocks() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = api.androidx.work.impl.utils.WakeLocksHolder.INSTANCE;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        o2 = ((api.androidx.work.impl.utils.WakeLocksHolder) o1).getWakeLocks();
                        ((api.java.util.Map) o0).putAll(o2);
                        o2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o1);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.android.os.PowerManager$WakeLock.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    i2 = ((api.android.os.PowerManager$WakeLock) o2).isHeld();
                    i3 = 1;
                    if (i2 != i3) { block = 3; continue; }
                case 6:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.utils.WakeLocks.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "WakeLock held for ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).warning(o3, o1);
                    block = 3; continue;
                case 7:
                    return;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** newWakeLock(Landroid/content/Context;Ljava/lang/String;)Landroid/os/PowerManager$WakeLock; */
    public static Object newWakeLock(Object context, Object tag) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "tag";
                    api.kotlin.jvm.internal.Intrinsics.g(tag, o0);
                    context = ((api.android.content.Context) context).getApplicationContext();
                    o0 = "power";
                    context = ((api.android.content.Context) context).getSystemService(o0);
                    o0 = "null cannot be cast to non-null type android.os.PowerManager";
                    api.kotlin.jvm.internal.Intrinsics.e(context, o0);
                    context = bridge.Runtime.cast(context, api.android.os.PowerManager.class);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "WorkManager: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(tag);
                    tag = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = 1;
                    context = ((api.android.os.PowerManager) context).newWakeLock(i0, tag);
                    o0 = api.androidx.work.impl.utils.WakeLocksHolder.INSTANCE;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.utils.WakeLocksHolder) o0).getWakeLocks();
                        tag = ((api.java.util.WeakHashMap) o1).put(context, tag);
                        tag = bridge.Runtime.cast(tag, api.java.lang.String.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    tag = "wakeLock";
                    api.kotlin.jvm.internal.Intrinsics.f(context, tag);
                    return context;
                case 3:
                    context = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) context;
            }
        }
    }
}
