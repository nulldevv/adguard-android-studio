package lowered.androidx.room;

/** androidx.room.RoomDatabase$MigrationContainer */
public final class RoomDatabase$MigrationContainer {
    /** Ljava/util/Map; */
    public Object migrations;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.room.RoomDatabase$MigrationContainer) self).migrations = o0;
        return;
    }

    /** addMigration(Landroidx/room/migration/Migration;)V */
    public static void addMigration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.migration.Migration) arg1).startVersion;
                    i1 = ((api.androidx.room.migration.Migration) arg1).endVersion;
                    o2 = ((api.androidx.room.RoomDatabase$MigrationContainer) self).migrations;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o3 = ((api.java.util.Map) o2).get(o0);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    o3 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o3).$init();
                    ((api.java.util.Map) o2).put(o0, o3);
                case 2:
                    o3 = bridge.Runtime.cast(o3, api.java.util.TreeMap.class);
                    o0 = api.java.lang.Integer.valueOf(i1);
                    i0 = ((api.java.util.Map) o3).containsKey(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Overriding migration ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.java.util.TreeMap) o3).get(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o2 = " with ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = "ROOM";
                    api.io.sentry.android.core.w0.f(o2, o0);
                case 4:
                    o0 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o3).put(o0, arg1);
                    return;
            }
        }
    }

    /** findUpMigrationPath(Ljava/util/List;ZII)Ljava/util/List; */
    public static Object findUpMigrationPath(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    if (arg3 >= arg4) { block = 21; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    if (arg3 <= arg4) { block = 21; continue; }
                case 4:
                    o0 = ((api.androidx.room.RoomDatabase$MigrationContainer) self).migrations;
                    o1 = api.java.lang.Integer.valueOf(arg3);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.TreeMap.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.TreeMap) o0).descendingKeySet();
                    block = 9; continue;
                case 8:
                    o2 = ((api.java.util.TreeMap) o0).keySet();
                case 9:
                    o2 = ((api.java.util.Set) o2).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 18; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    o4 = "targetVersion";
                    if (arg2 == 0) { block = 15; continue; }
                case 12:
                    i5 = arg3 + 1;
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    i4 = ((api.java.lang.Integer) o3).intValue();
                    if (i5 > i4) { block = 10; continue; }
                case 13:
                    if (i4 > arg4) { block = 10; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    i4 = ((api.java.lang.Integer) o3).intValue();
                    if (arg4 > i4) { block = 10; continue; }
                case 16:
                    if (i4 >= arg3) { block = 10; continue; }
                case 17:
                    oA3 = ((api.java.util.TreeMap) o0).get(o3);
                    api.kotlin.jvm.internal.p.c(oA3);
                    ((api.java.util.List) arg1).add(oA3);
                    arg3 = ((api.java.lang.Integer) o3).intValue();
                    i0 = 1;
                    block = 19; continue;
                case 18:
                    i0 = 0;
                    o0 = null;
                case 19:
                    if (i0 != 0) { block = 0; continue; }
                case 20:
                    return o1;
                case 21:
                    return arg1;
            }
        }
    }

    /** addMigrations(Ljava/util/List;)V */
    public static void addMigrations(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "migrations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.migration.Migration.class);
                    ((api.androidx.room.RoomDatabase$MigrationContainer) self).addMigration(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** addMigrations([Landroidx/room/migration/Migration;)V */
    public static void addMigrations$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "migrations";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.androidx.room.RoomDatabase$MigrationContainer) self).addMigration(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** contains(II)Z */
    public static int contains(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.room.RoomDatabase$MigrationContainer) self).getMigrations();
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    i1 = ((api.java.util.Map) o0).containsKey(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.n6.L.h();
                case 3:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.java.util.Map) oA1).containsKey(oA2);
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** findMigrationPath(II)Ljava/util/List; */
    public static Object findMigrationPath(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    oA1 = api.n6.q.m();
                    return oA1;
                case 2:
                    if (arg2 <= arg1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    oA1 = ((api.androidx.room.RoomDatabase$MigrationContainer) self).findUpMigrationPath(o1, i0, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** getMigrations()Ljava/util/Map; */
    public static Object getMigrations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.room.RoomDatabase$MigrationContainer) self).migrations;
        return o0;
    }
}
