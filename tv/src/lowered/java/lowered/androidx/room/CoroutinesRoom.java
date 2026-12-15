package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom) */
public final class CoroutinesRoom {
    /** Landroidx/room/CoroutinesRoom$Companion; */
    public static Object Companion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.room.CoroutinesRoom$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.CoroutinesRoom$Companion) o0).$init(o1);
        api.androidx.room.CoroutinesRoom.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFlow(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)La8/e; */
    public static Object createFlow(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.CoroutinesRoom.Companion;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion) o0).createFlow(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** execute(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object; */
    public static Object execute(Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        o0 = api.androidx.room.CoroutinesRoom.Companion;
        o1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion) o0).execute(o1, i2, o3, o4, o5);
        return arg1;
    }

    /** execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object; */
    public static Object execute$2(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.CoroutinesRoom.Companion;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion) o0).execute(arg1, arg2, arg3, arg4);
        return arg1;
    }
}
