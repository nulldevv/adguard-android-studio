package lowered.androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt (androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) */
public final class FrameworkSQLiteOpenHelper {
    /** Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$Companion; */
    public static Object Companion;
    public static final String TAG = "SupportSQLite";
    public boolean allowDataLossOnRecovery;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback; */
    public Object callback;
    /** Landroid/content/Context; */
    public Object context;
    /** Le7/g; */
    public Object lazyDelegate;
    public String name;
    public boolean useNoBackupDirectory;
    public boolean writeAheadLoggingEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$Companion) o0).$init(o1);
        api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i7 = 24;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) o1).$init(o2, o3, o4, i5, i6, i7, o8);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) o1).$init(o2, o3, o4, i5, i6, i7, o8);
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;ZZ)V */
    public static void initialize$3(Object self, Object context, Object name, Object callback, int useNoBackupDirectory, int allowDataLossOnRecovery) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).context = context;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).name = name;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).callback = callback;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).useNoBackupDirectory = useNoBackupDirectory;
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).allowDataLossOnRecovery = allowDataLossOnRecovery;
        context = api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$lazyDelegate$1.$allocate();
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$lazyDelegate$1) context).$init(self);
        context = api.e7.h.b(context);
        ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).lazyDelegate = context;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;ZZILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0, i6 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    i5 = i0;
                    block = 3; continue;
                case 2:
                    i5 = arg4;
                case 3:
                    arg4 = arg6 & 16;
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    i6 = i0;
                    block = 6; continue;
                case 5:
                    i6 = arg5;
                case 6:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) o1).$init(o2, o3, o4, i5, i6);
                    return;
            }
        }
    }

    /** access$getAllowDataLossOnRecovery$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Z */
    public static int access$getAllowDataLossOnRecovery$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).allowDataLossOnRecovery;
        return iA0;
    }

    /** access$getCallback$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback; */
    public static Object access$getCallback$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).callback;
        return arg1;
    }

    /** access$getContext$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Landroid/content/Context; */
    public static Object access$getContext$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).context;
        return arg1;
    }

    /** access$getName$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Ljava/lang/String; */
    public static Object access$getName$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).name;
        return arg1;
    }

    /** access$getUseNoBackupDirectory$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Z */
    public static int access$getUseNoBackupDirectory$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).useNoBackupDirectory;
        return iA0;
    }

    /** access$getWriteAheadLoggingEnabled$p(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Z */
    public static int access$getWriteAheadLoggingEnabled$p(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).writeAheadLoggingEnabled;
        return iA0;
    }

    /** getDelegate()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).lazyDelegate;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.class);
        return o0;
    }

    /** getDelegate$delegate(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Ljava/lang/Object; */
    public static Object getDelegate$delegate(Object arg1) throws Throwable {
        arg1 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) arg1).lazyDelegate;
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).lazyDelegate;
                    i0 = ((api.e7.Lazy$g) o0).isInitialized();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).getDelegate();
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) o0).close();
                case 2:
                    return;
            }
        }
    }

    /** getDatabaseName()Ljava/lang/String; */
    public static Object getDatabaseName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).name;
        return o0;
    }

    /** getReadableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getReadableDatabase(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).getDelegate();
        i1 = 0;
        o1 = null;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) o0).getSupportDatabase(i1);
        return o0;
    }

    /** getWritableDatabase()Landroidx/sqlite/db/SupportSQLiteDatabase; */
    public static Object getWritableDatabase(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).getDelegate();
        i1 = 1;
        o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper) o0).getSupportDatabase(i1);
        return o0;
    }

    /** setWriteAheadLoggingEnabled(Z)V */
    public static void setWriteAheadLoggingEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).lazyDelegate;
                    i0 = ((api.e7.Lazy$g) o0).isInitialized();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).getDelegate();
                    api.androidx.sqlite.db.SupportSQLiteCompat$Api16Impl.setWriteAheadLoggingEnabled(o0, enabled);
                case 2:
                    ((api.androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper) self).writeAheadLoggingEnabled = enabled;
                    return;
            }
        }
    }
}
