package lowered.androidx.room;

/** androidx.room.EntityDeletionOrUpdateAdapter */
public abstract class EntityDeletionOrUpdateAdapter {

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public abstract void bind(Object arg1, Object arg2);

    /** createQuery()Ljava/lang/String; */
    public abstract String createQuery();

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "database";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.room.SharedSQLiteStatement) self).$init(arg1);
        return;
    }

    /** handle(Ljava/lang/Object;)I */
    public static int handle(Object self, Object arg1) throws Throwable {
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
                        ((api.androidx.room.EntityDeletionOrUpdateAdapter) self).bind(o0, arg1);
                        iA1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeUpdateDelete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleMultiple(Ljava/lang/Iterable;)I */
    public static int handleMultiple(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return i1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleMultiple([Ljava/lang/Object;)I */
    public static int handleMultiple$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg1);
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
                        o4 = ((Object[]) arg1)[i2];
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return i3;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
