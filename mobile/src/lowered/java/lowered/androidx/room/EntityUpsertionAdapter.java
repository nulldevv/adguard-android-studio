package lowered.androidx.room;

/** EntityUpsertionAdapter.kt (androidx.room.EntityUpsertionAdapter) */
public final class EntityUpsertionAdapter {
    /** Landroidx/room/EntityInsertionAdapter; */
    public Object insertionAdapter;
    /** Landroidx/room/EntityDeletionOrUpdateAdapter; */
    public Object updateAdapter;

    /** <init>(Landroidx/room/EntityInsertionAdapter;Landroidx/room/EntityDeletionOrUpdateAdapter;)V */
    public static void initialize(Object self, Object insertionAdapter, Object updateAdapter) throws Throwable {
        Object o0 = null;
        o0 = "insertionAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(insertionAdapter, o0);
        o0 = "updateAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(updateAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter = insertionAdapter;
        ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter = updateAdapter;
        return;
    }

    /** checkUniquenessException(Landroid/database/sqlite/SQLiteConstraintException;)V */
    public static void checkUniquenessException(Object self, Object ex) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) ex).getMessage();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = "1555";
                    i2 = 1;
                    i0 = api.N8.o.N(o0, o1, i2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    throw (Throwable) ex;
                case 4:
                    throw (Throwable) ex;
            }
        }
    }

    /** upsert(Ljava/lang/Iterable;)V */
    public static void upsert(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    entities = ((api.java.lang.Iterable) entities).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) entities).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) entities).next();
                case 3:
                    try {
                        o1 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        ((api.androidx.room.EntityInsertionAdapter) o1).insert(o0);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o1);
                    o1 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o1).handle(o0);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** upsert(Ljava/lang/Object;)V */
    public static void upsert2(Object self, Object entity) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        ((api.androidx.room.EntityInsertionAdapter) o0).insert(entity);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o0);
                    o0 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o0).handle(entity);
                case 3:
                    return;
            }
        }
    }

    /** upsert([Ljava/lang/Object;)V */
    public static void upsert3(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    i0 = java.lang.reflect.Array.getLength(entities);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((Object[]) entities)[i1];
                case 3:
                    try {
                        o3 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        ((api.androidx.room.EntityInsertionAdapter) o3).insert(o2);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o3 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o3);
                    o3 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o3).handle(o2);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** upsertAndReturnId(Ljava/lang/Object;)J */
    public static long upsertAndReturnId(Object self, Object entity) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        l0 = ((api.androidx.room.EntityInsertionAdapter) o0).insertAndReturnId(entity);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o0);
                    o0 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o0).handle(entity);
                    l0 = -1L;
                case 3:
                    return l0;
            }
        }
    }

    /** upsertAndReturnIdsArray(Ljava/util/Collection;)[J */
    public static Object upsertAndReturnIdsArray(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = ((api.java.util.Collection) entities).iterator();
                    iA1 = ((api.java.util.Collection) entities).size();
                    o1 = new long[iA1];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= iA1) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                case 3:
                    try {
                        o4 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        l3 = ((api.androidx.room.EntityInsertionAdapter) o4).insertAndReturnId(o3);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o4);
                    o4 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o4).handle(o3);
                    l3 = -1L;
                case 6:
                    ((long[]) o1)[i2] = l3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** upsertAndReturnIdsArray([Ljava/lang/Object;)[J */
    public static Object upsertAndReturnIdsArray2(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    i0 = java.lang.reflect.Array.getLength(entities);
                    o1 = new long[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    try {
                        o3 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        o4 = ((Object[]) entities)[i2];
                        l3 = ((api.androidx.room.EntityInsertionAdapter) o3).insertAndReturnId(o4);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o3);
                    o3 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    o4 = ((Object[]) entities)[i2];
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o3).handle(o4);
                    l3 = -1L;
                case 5:
                    ((long[]) o1)[i2] = l3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** upsertAndReturnIdsArrayBox(Ljava/util/Collection;)[Ljava/lang/Long; */
    public static Object upsertAndReturnIdsArrayBox(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = ((api.java.util.Collection) entities).iterator();
                    iA1 = ((api.java.util.Collection) entities).size();
                    o1 = new api.java.lang.Long[iA1];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= iA1) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                case 3:
                    try {
                        o4 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        l3 = ((api.androidx.room.EntityInsertionAdapter) o4).insertAndReturnId(o3);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o4);
                    o4 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o4).handle(o3);
                    l3 = -1L;
                case 6:
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** upsertAndReturnIdsArrayBox([Ljava/lang/Object;)[Ljava/lang/Long; */
    public static Object upsertAndReturnIdsArrayBox2(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    i0 = java.lang.reflect.Array.getLength(entities);
                    o1 = new api.java.lang.Long[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    try {
                        o3 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        o4 = ((Object[]) entities)[i2];
                        l3 = ((api.androidx.room.EntityInsertionAdapter) o3).insertAndReturnId(o4);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o3);
                    o3 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    o4 = ((Object[]) entities)[i2];
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o3).handle(o4);
                    l3 = -1L;
                case 5:
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** upsertAndReturnIdsList(Ljava/util/Collection;)Ljava/util/List; */
    public static Object upsertAndReturnIdsList(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = api.f7.q.c();
                    entities = ((api.java.lang.Iterable) entities).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) entities).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) entities).next();
                case 3:
                    try {
                        o2 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        l2 = ((api.androidx.room.EntityInsertionAdapter) o2).insertAndReturnId(o1);
                        o2 = api.java.lang.Long.valueOf(l2);
                        ((api.java.util.List) o0).add(o2);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o2);
                    o2 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o2).handle(o1);
                    l1 = -1L;
                    o1 = api.java.lang.Long.valueOf(l1);
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 6:
                    entities = api.f7.q.a(o0);
                    return entities;
            }
        }
    }

    /** upsertAndReturnIdsList([Ljava/lang/Object;)Ljava/util/List; */
    public static Object upsertAndReturnIdsList2(Object self, Object entities) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = api.f7.q.c();
                    i1 = java.lang.reflect.Array.getLength(entities);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 7; continue; }
                case 2:
                    o3 = ((Object[]) entities)[i2];
                case 3:
                    try {
                        o4 = ((api.androidx.room.EntityUpsertionAdapter) self).insertionAdapter;
                        l4 = ((api.androidx.room.EntityInsertionAdapter) o4).insertAndReturnId(o3);
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.List) o0).add(o4);
                    } catch (caught.api.android.database.sqlite.SQLiteConstraintException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = caughtError;
                    ((api.androidx.room.EntityUpsertionAdapter) self).checkUniquenessException(o4);
                    o4 = ((api.androidx.room.EntityUpsertionAdapter) self).updateAdapter;
                    ((api.androidx.room.EntityDeletionOrUpdateAdapter) o4).handle(o3);
                    l3 = -1L;
                    o3 = api.java.lang.Long.valueOf(l3);
                    ((api.java.util.List) o0).add(o3);
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    entities = api.f7.q.a(o0);
                    return entities;
            }
        }
    }
}
