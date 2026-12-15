package lowered.androidx.room;

/** EntityDeletionOrUpdateAdapter.kt (androidx.room.EntityDeletionOrUpdateAdapter) */
public abstract class EntityDeletionOrUpdateAdapter {

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public abstract void bind(Object statement, Object entity);

    /** createQuery()Ljava/lang/String; */
    public abstract String createQuery();

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object database) throws Throwable {
        Object o0 = null;
        o0 = "database";
        api.kotlin.jvm.internal.Intrinsics.g(database, o0);
        ((api.androidx.room.SharedSQLiteStatement) self).$init(database);
        return;
    }

    /** handle(Ljava/lang/Object;)I */
    public static int handle(Object self, Object entity) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        ((api.androidx.room.EntityDeletionOrUpdateAdapter) self).bind(o0, entity);
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeUpdateDelete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return iA1;
                case 3:
                    entity = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entity;
            }
        }
    }

    /** handleMultiple(Ljava/lang/Iterable;)I */
    public static int handleMultiple(Object self, Object entities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        entities = ((api.java.lang.Iterable) entities).iterator();
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) entities).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) entities).next();
                        ((api.androidx.room.EntityDeletionOrUpdateAdapter) self).bind(o0, o2);
                        i2 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeUpdateDelete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i1 = i1 + i2;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return i1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }

    /** handleMultiple([Ljava/lang/Object;)I */
    public static int handleMultiple2(Object self, Object entities) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(entities);
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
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
                        o4 = ((Object[]) entities)[i2];
                        ((api.androidx.room.EntityDeletionOrUpdateAdapter) self).bind(o0, o4);
                        i4 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeUpdateDelete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 2; continue;
                case 5:
                    entities = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return i3;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) entities;
            }
        }
    }
}
