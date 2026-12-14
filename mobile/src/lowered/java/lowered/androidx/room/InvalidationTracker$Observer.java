package lowered.androidx.room;

/** androidx.room.InvalidationTracker$Observer */
public abstract class InvalidationTracker$Observer {
    /** [Ljava/lang/String; */
    public String[] tables;

    /** onInvalidated(Ljava/util/Set;)V */
    public abstract void onInvalidated(Object arg1);

    /** <init>(Ljava/lang/String;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "firstTable";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rest";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.f7.q.c();
        api.f7.q.D(o0, arg2);
        ((api.java.util.List) o0).add(arg1);
        arg1 = api.f7.q.a(o0);
        iA2 = 0;
        arg2 = null;
        arg2 = new api.java.lang.String[iA2];
        arg1 = ((api.java.util.Collection) arg1).toArray(arg2);
        arg2 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(arg1);
        return;
    }

    /** <init>([Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tables";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.InvalidationTracker$Observer) self).tables = arg1;
        return;
    }

    /** getTables$room_runtime_release()[Ljava/lang/String; */
    public static Object getTables$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$Observer) self).tables;
        return o0;
    }

    /** isRemote$room_runtime_release()Z */
    public static int isRemote$room_runtime_release(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
