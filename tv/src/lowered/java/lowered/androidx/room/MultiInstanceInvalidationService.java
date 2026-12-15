package lowered.androidx.room;

/** MultiInstanceInvalidationService.kt (androidx.room.MultiInstanceInvalidationService) */
public final class MultiInstanceInvalidationService {
    /** Landroidx/room/IMultiInstanceInvalidationService$Stub; */
    public Object binder;
    /** Landroid/os/RemoteCallbackList; */
    public Object callbackList;
    /** Ljava/util/Map; */
    public Object clientNames;
    public int maxClientId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.app.Service) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.room.MultiInstanceInvalidationService) self).clientNames = o0;
        o0 = api.androidx.room.MultiInstanceInvalidationService$callbackList$1.$allocate();
        ((api.androidx.room.MultiInstanceInvalidationService$callbackList$1) o0).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationService) self).callbackList = o0;
        o0 = api.androidx.room.MultiInstanceInvalidationService$binder$1.$allocate();
        ((api.androidx.room.MultiInstanceInvalidationService$binder$1) o0).$init(self);
        ((api.androidx.room.MultiInstanceInvalidationService) self).binder = o0;
        return;
    }

    /** getCallbackList$room_runtime_release()Landroid/os/RemoteCallbackList; */
    public static Object getCallbackList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationService) self).callbackList;
        return o0;
    }

    /** getClientNames$room_runtime_release()Ljava/util/Map; */
    public static Object getClientNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.MultiInstanceInvalidationService) self).clientNames;
        return o0;
    }

    /** getMaxClientId$room_runtime_release()I */
    public static int getMaxClientId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.room.MultiInstanceInvalidationService) self).maxClientId;
        return i0;
    }

    /** onBind(Landroid/content/Intent;)Landroid/os/IBinder; */
    public static Object onBind(Object self, Object intent) throws Throwable {
        Object o0 = null;
        o0 = "intent";
        api.kotlin.jvm.internal.Intrinsics.f(intent, o0);
        intent = ((api.androidx.room.MultiInstanceInvalidationService) self).binder;
        return intent;
    }

    /** setMaxClientId$room_runtime_release(I)V */
    public static void setMaxClientId(Object self, int arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationService) self).maxClientId = arg1;
        return;
    }
}
