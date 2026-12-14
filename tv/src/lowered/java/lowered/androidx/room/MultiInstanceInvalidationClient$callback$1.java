package lowered.androidx.room;

/** androidx.room.MultiInstanceInvalidationClient$callback$1 */
public final class MultiInstanceInvalidationClient$callback$1 {
    /** Landroidx/room/MultiInstanceInvalidationClient; */
    public Object this$0;

    /** <init>(Landroidx/room/MultiInstanceInvalidationClient;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.MultiInstanceInvalidationClient$callback$1) self).this$0 = arg1;
        ((api.androidx.room.IMultiInstanceInvalidationCallback$Stub) self).$init();
        return;
    }

    /** n0(Landroidx/room/MultiInstanceInvalidationClient;[Ljava/lang/String;)V */
    public static void n0(Object arg1, Object arg2) throws Throwable {
        api.androidx.room.MultiInstanceInvalidationClient$callback$1.onInvalidation$lambda$0(arg1, arg2);
        return;
    }

    /** onInvalidation$lambda$0(Landroidx/room/MultiInstanceInvalidationClient;[Ljava/lang/String;)V */
    public static void onInvalidation$lambda$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "$tables";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = ((api.androidx.room.MultiInstanceInvalidationClient) arg1).getInvalidationTracker();
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        ((api.androidx.room.InvalidationTracker) arg1).notifyObserversByTableNames(arg2);
        return;
    }

    /** onInvalidation([Ljava/lang/String;)V */
    public static void onInvalidation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "tables";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient$callback$1) self).this$0;
        o0 = ((api.androidx.room.MultiInstanceInvalidationClient) o0).getExecutor();
        o1 = ((api.androidx.room.MultiInstanceInvalidationClient$callback$1) self).this$0;
        o2 = api.androidx.room.f.$allocate();
        ((api.androidx.room.f) o2).$init(o1, arg1);
        ((api.java.util.concurrent.Executor) o0).execute(o2);
        return;
    }
}
