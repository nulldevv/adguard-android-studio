package lowered.androidx.room;

/** EntityInsertionAdapter.kt (androidx.room.EntityInsertionAdapter) */
public abstract class EntityInsertionAdapter {

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public abstract void bind(Object statement, Object entity);

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object database) throws Throwable {
        Object o0 = null;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.f(database, o0);
        ((api.androidx.room.SharedSQLiteStatement) self).$init(database);
        return;
    }

    /** insert(Ljava/lang/Iterable;)V */
    public static void insert(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        entities = ((api.java.lang.Iterable) entities).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) entities).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) entities).next();
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o1);
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insert(Ljava/lang/Object;)V */
    public static void insert2(Object self, Object entity) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, entity);
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 3:
                    entity = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entity;
            }
        }
    }

    /** insert([Ljava/lang/Object;)V */
    public static void insert3(Object self, Object entities) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(entities);
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((Object[]) entities)[i2];
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o3);
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnId(Ljava/lang/Object;)J */
    public static long insertAndReturnId(Object self, Object entity) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, entity);
                        l1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return l1;
                case 3:
                    entity = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entity;
            }
        }
    }

    /** insertAndReturnIdsArray(Ljava/util/Collection;)[J */
    public static Object insertAndReturnIdsArray(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        i1 = ((api.java.util.Collection) entities).size();
                        o1 = new long[i1];
                        entities = ((api.java.lang.Iterable) entities).iterator();
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) entities).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) entities).next();
                        i4 = i2 + 1;
                        if (i2 >= 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        api.n6.q.w();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        entities = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o3);
                        l5 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        ((long[]) o1)[i2] = l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    i2 = i4;
                    block = 2; continue;
                case 8:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o1;
                case 9:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnIdsArray([Ljava/lang/Object;)[J */
    public static Object insertAndReturnIdsArray2(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(entities);
                        o1 = new long[i1];
                        i2 = java.lang.reflect.Array.getLength(entities);
                        i3 = 0;
                        o3 = null;
                        i4 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i3 >= i2) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o5 = ((Object[]) entities)[i3];
                        i6 = i4 + 1;
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o5);
                        l7 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        ((long[]) o1)[i4] = l7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i3 = i3 + 1;
                    i4 = i6;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnIdsArrayBox(Ljava/util/Collection;)[Ljava/lang/Long; */
    public static Object insertAndReturnIdsArrayBox(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA1 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                    o1 = ((api.java.util.Collection) entities).iterator();
                case 1:
                    try {
                        iA1 = ((api.java.util.Collection) entities).size();
                        o2 = new api.java.lang.Long[iA1];
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i3 >= iA1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o4);
                        l4 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((Object[]) o2)[i3] = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o2;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnIdsArrayBox([Ljava/lang/Object;)[Ljava/lang/Long; */
    public static Object insertAndReturnIdsArrayBox2(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA1 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                    o1 = api.kotlin.jvm.internal.ArrayIterator$c.a(entities);
                case 1:
                    try {
                        iA1 = java.lang.reflect.Array.getLength(entities);
                        o2 = new api.java.lang.Long[iA1];
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i3 >= iA1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o4);
                        l4 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((Object[]) o2)[i3] = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o2;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnIdsList(Ljava/util/Collection;)Ljava/util/List; */
    public static Object insertAndReturnIdsList(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        o1 = api.n6.q.c();
                        entities = ((api.java.lang.Iterable) entities).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) entities).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) entities).next();
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o2);
                        l2 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        o2 = api.java.lang.Long.valueOf(l2);
                        ((api.java.util.List) o1).add(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        entities = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        entities = api.n6.q.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return entities;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** insertAndReturnIdsList([Ljava/lang/Object;)Ljava/util/List; */
    public static Object insertAndReturnIdsList2(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        o1 = api.n6.q.c();
                        i2 = java.lang.reflect.Array.getLength(entities);
                        i3 = 0;
                        o3 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i3 >= i2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((Object[]) entities)[i3];
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o4);
                        l4 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.List) o1).add(o4);
                        i3 = i3 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        entities = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        entities = api.n6.q.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return entities;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }
}
