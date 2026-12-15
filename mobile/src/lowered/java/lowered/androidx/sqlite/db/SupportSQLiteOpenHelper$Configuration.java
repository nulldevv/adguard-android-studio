package lowered.androidx.sqlite.db;

/** SupportSQLiteOpenHelper.kt (androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) */
public final class SupportSQLiteOpenHelper$Configuration {
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Companion; */
    public static Object Companion;
    public boolean allowDataLossOnRecovery;
    /** Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback; */
    public Object callback;
    /** Landroid/content/Context; */
    public Object context;
    public String name;
    public boolean useNoBackupDirectory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) o0).$init(o1);
        api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;ZZ)V */
    public static void initialize(Object self, Object context, Object name, Object callback, int useNoBackupDirectory, int allowDataLossOnRecovery) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) self).context = context;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) self).name = name;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) self).callback = callback;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) self).useNoBackupDirectory = useNoBackupDirectory;
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) self).allowDataLossOnRecovery = allowDataLossOnRecovery;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;ZZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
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
                    ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration) o1).$init(o2, o3, o4, i5, i6);
                    return;
            }
        }
    }

    /** builder(Landroid/content/Context;)Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Builder; */
    public static Object builder(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.Companion;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) o0).builder(arg1);
        return arg1;
    }
}
