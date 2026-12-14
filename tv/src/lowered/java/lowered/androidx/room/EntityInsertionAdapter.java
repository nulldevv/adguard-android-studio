package lowered.androidx.room;

/** androidx.room.EntityInsertionAdapter */
public abstract class EntityInsertionAdapter {

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public abstract void bind(Object arg1, Object arg2);

    /** <init>(Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "database";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.room.SharedSQLiteStatement) self).$init(arg1);
        return;
    }

    /** insert(Ljava/lang/Iterable;)V */
    public static void insert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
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
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, o1);
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insert(Ljava/lang/Object;)V */
    public static void insert$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                case 1:
                    try {
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, arg1);
                        ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insert([Ljava/lang/Object;)V */
    public static void insert$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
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
                        i1 = java.lang.reflect.Array.getLength(arg1);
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
                        o3 = ((Object[]) arg1)[i2];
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnId(Ljava/lang/Object;)J */
    public static long insertAndReturnId(Object self, Object arg1) throws Throwable {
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
                        ((api.androidx.room.EntityInsertionAdapter) self).bind(o0, arg1);
                        l1 = ((api.androidx.sqlite.db.SupportSQLiteStatement) o0).executeInsert();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return l1;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsArray(Ljava/util/Collection;)[J */
    public static Object insertAndReturnIdsArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l5 = 0L;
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
                        i1 = ((api.java.util.Collection) arg1).size();
                        o1 = new long[i1];
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) arg1).next();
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
                        arg1 = caughtError;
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
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsArray([Ljava/lang/Object;)[J */
    public static Object insertAndReturnIdsArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l7 = 0L;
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
                        o1 = new long[i1];
                        i2 = java.lang.reflect.Array.getLength(arg1);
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
                        o5 = ((Object[]) arg1)[i3];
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsArrayBox(Ljava/util/Collection;)[Ljava/lang/Long; */
    public static Object insertAndReturnIdsArrayBox(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA1 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                    o1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    try {
                        iA1 = ((api.java.util.Collection) arg1).size();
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o2;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsArrayBox([Ljava/lang/Object;)[Ljava/lang/Long; */
    public static Object insertAndReturnIdsArrayBox$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, iA1 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entities";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.androidx.room.SharedSQLiteStatement) self).acquire();
                    o1 = api.kotlin.jvm.internal.c.a(arg1);
                case 1:
                    try {
                        iA1 = java.lang.reflect.Array.getLength(arg1);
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
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return o2;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsList(Ljava/util/Collection;)Ljava/util/List; */
    public static Object insertAndReturnIdsList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        long l2 = 0L;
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
                        o1 = api.n6.q.c();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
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
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.n6.q.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return arg1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** insertAndReturnIdsList([Ljava/lang/Object;)Ljava/util/List; */
    public static Object insertAndReturnIdsList$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        long l4 = 0L;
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
                        o1 = api.n6.q.c();
                        i2 = java.lang.reflect.Array.getLength(arg1);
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
                        o4 = ((Object[]) arg1)[i3];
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
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.n6.q.a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    return arg1;
                case 7:
                    ((api.androidx.room.SharedSQLiteStatement) self).release(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
