package lowered.androidx.room;

/** androidx.room.RoomTrackingLiveData$observer$1 */
public final class RoomTrackingLiveData$observer$1 {
    /** Landroidx/room/RoomTrackingLiveData; */
    public Object this$0;

    /** <init>([Ljava/lang/String;Landroidx/room/RoomTrackingLiveData;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.RoomTrackingLiveData$observer$1) self).this$0 = arg2;
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(arg1);
        return;
    }

    /** onInvalidated(Ljava/util/Set;)V */
    public static void onInvalidated(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tables";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        o0 = ((api.androidx.room.RoomTrackingLiveData$observer$1) self).this$0;
        o0 = ((api.androidx.room.RoomTrackingLiveData) o0).getInvalidationRunnable();
        ((api.androidx.arch.core.executor.TaskExecutor) arg1).executeOnMainThread(o0);
        return;
    }
}
