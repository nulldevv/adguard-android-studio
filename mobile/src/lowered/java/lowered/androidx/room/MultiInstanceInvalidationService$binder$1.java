package lowered.androidx.room;

/** androidx.room.MultiInstanceInvalidationService$binder$1 */
public final class MultiInstanceInvalidationService$binder$1 {
    /** Landroidx/room/MultiInstanceInvalidationService; */
    public Object this$0;

    /** <init>(Landroidx/room/MultiInstanceInvalidationService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0 = arg1;
        ((api.androidx.room.IMultiInstanceInvalidationService$Stub) self).$init();
        return;
    }

    /** broadcastInvalidation(I[Ljava/lang/String;)V */
    public static void broadcastInvalidation(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    o0 = ((api.androidx.room.MultiInstanceInvalidationService) o0).getCallbackList$room_runtime_release();
                    o1 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getClientNames$room_runtime_release();
                        o3 = api.java.lang.Integer.valueOf(arg1);
                        o2 = ((api.java.util.Map) o2).get(o3);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        oA1 = "ROOM";
                        arg2 = "Remote invalidation client ID not registered";
                        api.io.sentry.android.core.w0.f(oA1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    oA1 = caughtError;
                    block = 21; continue;
                case 5:
                    try {
                        o3 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        i3 = ((api.android.os.RemoteCallbackList) o3).beginBroadcast();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    i4 = 0;
                    o4 = null;
                case 7:
                    if (i4 >= i3) { block = 19; continue; }
                case 8:
                    try {
                        o5 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        o5 = ((api.android.os.RemoteCallbackList) o5).getBroadcastCookie(i4);
                        o6 = "null cannot be cast to non-null type kotlin.Int";
                        api.kotlin.jvm.internal.p.e(o5, o6);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                        i6 = ((api.java.lang.Integer) o5).intValue();
                        o7 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getClientNames$room_runtime_release();
                        o5 = ((api.java.util.Map) o7).get(o5);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        if (arg1 == i6) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        i5 = api.kotlin.jvm.internal.p.b(o2, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    try {
                        o5 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        o5 = ((api.android.os.RemoteCallbackList) o5).getBroadcastItem(i4);
                        o5 = bridge.Runtime.cast(o5, api.androidx.room.IMultiInstanceInvalidationCallback.class);
                        ((api.androidx.room.IMultiInstanceInvalidationCallback) o5).onInvalidation(arg2);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 17; continue;
                case 14:
                    oA1 = caughtError;
                    block = 18; continue;
                case 15:
                    o5 = caughtError;
                case 16:
                    try {
                        o6 = "ROOM";
                        o7 = "Error invoking a remote callback";
                        api.io.sentry.android.core.w0.g(o6, o7, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    i4 = i4 + 1;
                    block = 7; continue;
                case 18:
                    try {
                        arg2 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        ((api.android.os.RemoteCallbackList) arg2).finishBroadcast();
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        oA1 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        ((api.android.os.RemoteCallbackList) oA1).finishBroadcast();
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    bridge.Runtime.unlock(o0);
                    return;
                case 21:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** registerCallback(Landroidx/room/IMultiInstanceInvalidationCallback;Ljava/lang/String;)I */
    public static int registerCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    o1 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                    o2 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        i3 = ((api.androidx.room.MultiInstanceInvalidationService) o2).getMaxClientId$room_runtime_release();
                        i3 = i3 + 1;
                        ((api.androidx.room.MultiInstanceInvalidationService) o2).setMaxClientId$room_runtime_release(i3);
                        i3 = ((api.androidx.room.MultiInstanceInvalidationService) o2).getMaxClientId$room_runtime_release();
                        o4 = ((api.androidx.room.MultiInstanceInvalidationService) o2).getCallbackList$room_runtime_release();
                        o5 = api.java.lang.Integer.valueOf(i3);
                        iA1 = ((api.android.os.RemoteCallbackList) o4).register(arg1, o5);
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.Integer.valueOf(i3);
                        o0 = ((api.androidx.room.MultiInstanceInvalidationService) o2).getClientNames$room_runtime_release();
                        ((api.java.util.Map) o0).put(arg1, arg2);
                        i0 = i3;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.androidx.room.MultiInstanceInvalidationService) o2).getMaxClientId$room_runtime_release();
                        iA1 = iA1 + -1;
                        ((api.androidx.room.MultiInstanceInvalidationService) o2).setMaxClientId$room_runtime_release(iA1);
                        ((api.androidx.room.MultiInstanceInvalidationService) o2).getMaxClientId$room_runtime_release();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o1);
                    return i0;
                case 8:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterCallback(Landroidx/room/IMultiInstanceInvalidationCallback;I)V */
    public static void unregisterCallback(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    o0 = ((api.androidx.room.MultiInstanceInvalidationService) o0).getCallbackList$room_runtime_release();
                    o1 = ((api.androidx.room.MultiInstanceInvalidationService$binder$1) self).this$0;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getCallbackList$room_runtime_release();
                        ((api.android.os.RemoteCallbackList) o2).unregister(arg1);
                        arg1 = ((api.androidx.room.MultiInstanceInvalidationService) o1).getClientNames$room_runtime_release();
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        arg1 = ((api.java.util.Map) arg1).remove(oA2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
