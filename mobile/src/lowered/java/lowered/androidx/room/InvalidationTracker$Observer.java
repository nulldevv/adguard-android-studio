package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker$Observer) */
public abstract class InvalidationTracker$Observer {
    /** [Ljava/lang/String; */
    public String[] tables;

    /** onInvalidated(Ljava/util/Set;)V */
    public abstract void onInvalidated(Object tables);

    /** <init>(Ljava/lang/String;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object firstTable, Object rest) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "firstTable";
        api.kotlin.jvm.internal.Intrinsics.g(firstTable, o0);
        o0 = "rest";
        api.kotlin.jvm.internal.Intrinsics.g(rest, o0);
        o0 = api.f7.q.c();
        api.f7.q.D(o0, rest);
        ((api.java.util.List) o0).add(firstTable);
        firstTable = api.f7.q.a(o0);
        iA2 = 0;
        rest = null;
        rest = new api.java.lang.String[iA2];
        firstTable = ((api.java.util.Collection) firstTable).toArray(rest);
        rest = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>";
        api.kotlin.jvm.internal.Intrinsics.e(firstTable, rest);
        firstTable = bridge.Runtime.cast(firstTable, api.java.lang.String[].class);
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(firstTable);
        return;
    }

    /** <init>([Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object tables) throws Throwable {
        Object o0 = null;
        o0 = "tables";
        api.kotlin.jvm.internal.Intrinsics.g(tables, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.InvalidationTracker$Observer) self).tables = tables;
        return;
    }

    /** getTables$room_runtime_release()[Ljava/lang/String; */
    public static Object getTables(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$Observer) self).tables;
        return o0;
    }

    /** isRemote$room_runtime_release()Z */
    public static int isRemote(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
