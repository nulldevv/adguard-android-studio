package lowered.androidx.room.paging;

/** LimitOffsetDataSource.java (androidx.room.paging.LimitOffsetDataSource$1) */
public final class LimitOffsetDataSource$1 {
    /** Landroidx/room/paging/LimitOffsetDataSource; */
    public Object this$0;

    /** <init>(Landroidx/room/paging/LimitOffsetDataSource;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.paging.LimitOffsetDataSource$1) self).this$0 = arg1;
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(arg2);
        return;
    }

    /** onInvalidated(Ljava/util/Set;)V */
    public static void onInvalidated(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.room.paging.LimitOffsetDataSource$1) self).this$0;
        ((api.androidx.room.paging.LimitOffsetDataSource) arg1).invalidate();
        return;
    }
}
