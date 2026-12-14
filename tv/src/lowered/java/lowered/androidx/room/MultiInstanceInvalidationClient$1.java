package lowered.androidx.room;

/** androidx.room.MultiInstanceInvalidationClient$1 */
public final class MultiInstanceInvalidationClient$1 {
    /** Landroidx/room/MultiInstanceInvalidationClient; */
    public Object this$0;

    /** <init>(Landroidx/room/MultiInstanceInvalidationClient;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationClient$1) self).this$0 = arg1;
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(arg2);
        return;
    }

    /** isRemote$room_runtime_release()Z */
    public static int isRemote$room_runtime_release(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onInvalidated(Ljava/util/Set;)V */
    public static void onInvalidated(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient$1) self).this$0;
                    o0 = ((api.androidx.room.MultiInstanceInvalidationClient) o0).getStopped();
                    i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.androidx.room.MultiInstanceInvalidationClient$1) self).this$0;
                        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) o0).getService();
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.room.MultiInstanceInvalidationClient$1) self).this$0;
                        i1 = ((api.androidx.room.MultiInstanceInvalidationClient) o1).getClientId();
                        i2 = 0;
                        o2 = null;
                        o2 = new api.java.lang.String[i2];
                        arg1 = ((api.java.util.Collection) arg1).toArray(o2);
                        o2 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
                        api.kotlin.jvm.internal.p.d(arg1, o2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                        ((api.androidx.room.IMultiInstanceInvalidationService) o0).broadcastInvalidation(i1, arg1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    o0 = "ROOM";
                    o1 = "Cannot broadcast invalidation";
                    api.io.sentry.android.core.w0.g(o0, o1, arg1);
                case 6:
                    return;
            }
        }
    }
}
