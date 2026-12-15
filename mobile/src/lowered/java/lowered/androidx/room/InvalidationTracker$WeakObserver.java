package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker$WeakObserver) */
public final class InvalidationTracker$WeakObserver {
    /** Ljava/lang/ref/WeakReference; */
    public Object delegateRef;
    /** Landroidx/room/InvalidationTracker; */
    public Object tracker;

    /** <init>(Landroidx/room/InvalidationTracker;Landroidx/room/InvalidationTracker$Observer;)V */
    public static void initialize(Object self, Object tracker, Object delegate) throws Throwable {
        Object o0 = null;
        o0 = "tracker";
        api.kotlin.jvm.internal.Intrinsics.g(tracker, o0);
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
        o0 = ((api.androidx.room.InvalidationTracker$Observer) delegate).getTables();
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(o0);
        ((api.androidx.room.InvalidationTracker$WeakObserver) self).tracker = tracker;
        tracker = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) tracker).$init(delegate);
        ((api.androidx.room.InvalidationTracker$WeakObserver) self).delegateRef = tracker;
        return;
    }

    /** getDelegateRef()Ljava/lang/ref/WeakReference; */
    public static Object getDelegateRef(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$WeakObserver) self).delegateRef;
        return o0;
    }

    /** getTracker()Landroidx/room/InvalidationTracker; */
    public static Object getTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$WeakObserver) self).tracker;
        return o0;
    }

    /** onInvalidated(Ljava/util/Set;)V */
    public static void onInvalidated(Object self, Object tables) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.Intrinsics.g(tables, o0);
                    o0 = ((api.androidx.room.InvalidationTracker$WeakObserver) self).delegateRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.InvalidationTracker$Observer.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    tables = ((api.androidx.room.InvalidationTracker$WeakObserver) self).tracker;
                    ((api.androidx.room.InvalidationTracker) tables).removeObserver(self);
                    block = 3; continue;
                case 2:
                    ((api.androidx.room.InvalidationTracker$Observer) o0).onInvalidated(tables);
                case 3:
                    return;
            }
        }
    }
}
