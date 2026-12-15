package lowered.androidx.work.impl;

/** WorkDatabasePathHelper.kt (androidx.work.impl.WorkDatabasePathHelper) */
public final class WorkDatabasePathHelper {
    /** Landroidx/work/impl/WorkDatabasePathHelper; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.WorkDatabasePathHelper.$allocate();
        ((api.androidx.work.impl.WorkDatabasePathHelper) o0).$init();
        api.androidx.work.impl.WorkDatabasePathHelper.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getNoBackupPath(Landroid/content/Context;)Ljava/io/File; */
    public static Object getNoBackupPath(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.File.$allocate();
        o1 = api.androidx.work.impl.Api21Impl.INSTANCE;
        context = ((api.androidx.work.impl.Api21Impl) o1).getNoBackupFilesDir(context);
        o1 = "androidx.work.workdb";
        ((api.java.io.File) o0).$init(context, o1);
        return o0;
    }

    /** migrateDatabase(Landroid/content/Context;)V */
    public static void migrateDatabase(Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = api.androidx.work.impl.WorkDatabasePathHelper.INSTANCE;
                    o1 = ((api.androidx.work.impl.WorkDatabasePathHelper) o0).getDefaultDatabasePath(context);
                    i1 = ((api.java.io.File) o1).exists();
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.WorkDatabasePathHelperKt.access$getTAG$p();
                    o3 = "Migrating WorkDatabase to the no-backup directory";
                    ((api.androidx.work.Logger) o1).debug(o2, o3);
                    context = ((api.androidx.work.impl.WorkDatabasePathHelper) o0).migrationPaths(context);
                    context = ((api.java.util.Map) context).entrySet();
                    context = ((api.java.util.Set) context).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) context).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) context).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 == 0) { block = 2; continue; }
                case 4:
                    i2 = ((api.java.io.File) o0).exists();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.WorkDatabasePathHelperKt.access$getTAG$p();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Over-writing contents of ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).warning(o3, o4);
                case 6:
                    i2 = ((api.java.io.File) o1).renameTo(o0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Migrated ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = "to ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 9; continue;
                case 8:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Renaming ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " to ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " failed";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 9:
                    o1 = api.androidx.work.Logger.get();
                    o2 = api.androidx.work.impl.WorkDatabasePathHelperKt.access$getTAG$p();
                    ((api.androidx.work.Logger) o1).debug(o2, o0);
                    block = 2; continue;
                case 10:
                    return;
            }
        }
    }

    /** getDatabasePath(Landroid/content/Context;)Ljava/io/File; */
    public static Object getDatabasePath(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        context = ((api.androidx.work.impl.WorkDatabasePathHelper) self).getNoBackupPath(context);
        return context;
    }

    /** getDefaultDatabasePath(Landroid/content/Context;)Ljava/io/File; */
    public static Object getDefaultDatabasePath(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "androidx.work.workdb";
        arg1 = ((api.android.content.Context) arg1).getDatabasePath(o0);
        o0 = "context.getDatabasePath(WORK_DATABASE_NAME)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** migrationPaths(Landroid/content/Context;)Ljava/util/Map; */
    public static Object migrationPaths(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = ((api.androidx.work.impl.WorkDatabasePathHelper) self).getDefaultDatabasePath(context);
                    context = ((api.androidx.work.impl.WorkDatabasePathHelper) self).getDatabasePath(context);
                    o1 = api.androidx.work.impl.WorkDatabasePathHelperKt.access$getDATABASE_EXTRA_FILES$p();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = api.n6.L.d(i2);
                    i3 = 16;
                    i2 = api.H6.l.c(i2, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i2) { block = 3; continue; }
                case 2:
                    o5 = ((Object[]) o1)[i4];
                    o6 = api.java.io.File.$allocate();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = ((api.java.io.File) o0).getPath();
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.io.File) o6).$init(o7);
                    o7 = api.java.io.File.$allocate();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = ((api.java.io.File) context).getPath();
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.java.io.File) o7).$init(o5);
                    o5 = api.m6.Tuples$t.a(o6, o7);
                    o6 = ((api.m6.Tuples$n) o5).c();
                    o5 = ((api.m6.Tuples$n) o5).d();
                    ((api.java.util.Map) o3).put(o6, o5);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    context = api.m6.Tuples$t.a(o0, context);
                    context = api.n6.L.p(o3, context);
                    return context;
            }
        }
    }
}
