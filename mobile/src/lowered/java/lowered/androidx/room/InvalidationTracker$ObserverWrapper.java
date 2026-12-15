package lowered.androidx.room;

/** InvalidationTracker.kt (androidx.room.InvalidationTracker$ObserverWrapper) */
public final class InvalidationTracker$ObserverWrapper {
    /** Landroidx/room/InvalidationTracker$Observer; */
    public Object observer;
    /** Ljava/util/Set; */
    public Object singleTableSet;
    /** [I */
    public int[] tableIds;
    /** [Ljava/lang/String; */
    public String[] tableNames;

    /** <init>(Landroidx/room/InvalidationTracker$Observer;[I[Ljava/lang/String;)V */
    public static void initialize(Object self, Object observer, Object tableIds, Object tableNames) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
                    o0 = "tableIds";
                    api.kotlin.jvm.internal.Intrinsics.g(tableIds, o0);
                    o0 = "tableNames";
                    api.kotlin.jvm.internal.Intrinsics.g(tableNames, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).observer = observer;
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableIds = tableIds;
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableNames = tableNames;
                    iA1 = java.lang.reflect.Array.getLength(tableNames);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = i1;
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    iA1 = iA1 ^ i1;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    observer = ((Object[]) tableNames)[i0];
                    observer = api.f7.V.c(observer);
                    block = 6; continue;
                case 5:
                    observer = api.f7.V.d();
                case 6:
                    ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).singleTableSet = observer;
                    iA1 = java.lang.reflect.Array.getLength(tableIds);
                    iA2 = java.lang.reflect.Array.getLength(tableNames);
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    observer = api.java.lang.IllegalStateException.$allocate();
                    tableIds = "Check failed.";
                    tableIds = ((api.java.lang.Object) tableIds).$toString();
                    ((api.java.lang.IllegalStateException) observer).$init(tableIds);
                    throw (Throwable) observer;
            }
        }
    }

    /** getObserver$room_runtime_release()Landroidx/room/InvalidationTracker$Observer; */
    public static Object getObserver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).observer;
        return o0;
    }

    /** getTableIds$room_runtime_release()[I */
    public static Object getTableIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableIds;
        return o0;
    }

    /** notifyByTableInvalidStatus$room_runtime_release(Ljava/util/Set;)V */
    public static void notifyByTableInvalidStatus(Object self, Object invalidatedTablesIds) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "invalidatedTablesIds";
                    api.kotlin.jvm.internal.Intrinsics.g(invalidatedTablesIds, o0);
                    o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableIds;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 8; continue; }
                case 2:
                    o0 = api.f7.V.b();
                    o1 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableIds;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i5 = i3;
                case 3:
                    if (i3 >= i4) { block = 7; continue; }
                case 4:
                    i6 = ((int[]) o1)[i3];
                    i7 = i5 + 1;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    i6 = ((api.java.util.Set) invalidatedTablesIds).contains(o6);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    o6 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableNames;
                    o5 = ((Object[]) o6)[i5];
                    ((api.java.util.Set) o0).add(o5);
                case 6:
                    i3 = i3 + 1;
                    i5 = i7;
                    block = 3; continue;
                case 7:
                    invalidatedTablesIds = api.f7.V.a(o0);
                    block = 12; continue;
                case 8:
                    i0 = ((int[]) o0)[i3];
                    o0 = api.java.lang.Integer.valueOf(i0);
                    iA1 = ((api.java.util.Set) invalidatedTablesIds).contains(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    invalidatedTablesIds = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).singleTableSet;
                    block = 12; continue;
                case 10:
                    invalidatedTablesIds = api.f7.V.d();
                    block = 12; continue;
                case 11:
                    invalidatedTablesIds = api.f7.V.d();
                case 12:
                    i0 = ((api.java.util.Collection) invalidatedTablesIds).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).observer;
                    ((api.androidx.room.InvalidationTracker$Observer) o0).onInvalidated(invalidatedTablesIds);
                case 14:
                    return;
            }
        }
    }

    /** notifyByTableNames$room_runtime_release([Ljava/lang/String;)V */
    public static void notifyByTableNames(Object self, Object tables) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "tables";
                    api.kotlin.jvm.internal.Intrinsics.g(tables, o0);
                    o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableNames;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 1;
                    if (i0 == 0) { block = 17; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    o0 = api.f7.V.b();
                    i3 = java.lang.reflect.Array.getLength(tables);
                    i4 = i2;
                case 3:
                    if (i4 >= i3) { block = 10; continue; }
                case 4:
                    o5 = ((Object[]) tables)[i4];
                    o6 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableNames;
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = i2;
                case 5:
                    if (i8 >= i7) { block = 9; continue; }
                case 6:
                    o9 = ((Object[]) o6)[i8];
                    i10 = api.N8.o.x(o9, o5, i1);
                    if (i10 == 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.Set) o0).add(o9);
                case 8:
                    i8 = i8 + 1;
                    block = 5; continue;
                case 9:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 10:
                    tables = api.f7.V.a(o0);
                    block = 18; continue;
                case 11:
                    i0 = java.lang.reflect.Array.getLength(tables);
                    i3 = i2;
                case 12:
                    if (i3 >= i0) { block = 16; continue; }
                case 13:
                    o4 = ((Object[]) tables)[i3];
                    o5 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).tableNames;
                    o5 = ((Object[]) o5)[i2];
                    i4 = api.N8.o.x(o4, o5, i1);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    tables = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).singleTableSet;
                    block = 18; continue;
                case 15:
                    i3 = i3 + 1;
                    block = 12; continue;
                case 16:
                    tables = api.f7.V.d();
                    block = 18; continue;
                case 17:
                    tables = api.f7.V.d();
                case 18:
                    i0 = ((api.java.util.Collection) tables).isEmpty();
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.androidx.room.InvalidationTracker$ObserverWrapper) self).observer;
                    ((api.androidx.room.InvalidationTracker$Observer) o0).onInvalidated(tables);
                case 20:
                    return;
            }
        }
    }
}
