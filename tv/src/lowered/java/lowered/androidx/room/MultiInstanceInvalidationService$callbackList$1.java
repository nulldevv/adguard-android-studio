package lowered.androidx.room;

/** androidx.room.MultiInstanceInvalidationService$callbackList$1 */
public final class MultiInstanceInvalidationService$callbackList$1 {
    /** Landroidx/room/MultiInstanceInvalidationService; */
    public Object this$0;

    /** <init>(Landroidx/room/MultiInstanceInvalidationService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationService$callbackList$1) self).this$0 = arg1;
        ((api.android.os.RemoteCallbackList) self).$init();
        return;
    }

    /** onCallbackDied(Landroid/os/IInterface;Ljava/lang/Object;)V */
    public static void onCallbackDied(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.IMultiInstanceInvalidationCallback.class);
        ((api.androidx.room.MultiInstanceInvalidationService$callbackList$1) self).onCallbackDied(arg1, arg2);
        return;
    }

    /** onCallbackDied(Landroidx/room/IMultiInstanceInvalidationCallback;Ljava/lang/Object;)V */
    public static void onCallbackDied$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "callback";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "cookie";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        arg1 = ((api.androidx.room.MultiInstanceInvalidationService$callbackList$1) self).this$0;
        arg1 = ((api.androidx.room.MultiInstanceInvalidationService) arg1).getClientNames$room_runtime_release();
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
        ((api.java.util.Map) arg1).remove(arg2);
        return;
    }
}
