package lowered.androidx.room;

/** RoomDatabaseExt.kt (androidx.room.RoomDatabaseKt$createTransactionContext$1) */
public final class RoomDatabaseKt$createTransactionContext$1 {
    /** Ljava/lang/Object; */
    public Object L$0;
    /** Ljava/lang/Object; */
    public Object L$1;
    public int label;
    /** Ljava/lang/Object; */
    public Object result;

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l7.ContinuationImpl$d) self).$init(arg1);
        return;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) self).result = arg1;
        iA1 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) self).label;
        i0 = -2147483648;
        iA1 = iA1 | i0;
        ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) self).label = iA1;
        iA1 = 0;
        arg1 = null;
        arg1 = api.androidx.room.RoomDatabaseKt.access$createTransactionContext(arg1, self);
        return arg1;
    }
}
