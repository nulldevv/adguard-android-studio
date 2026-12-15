package lowered.androidx.sqlite.db;

/** SupportSQLiteOpenHelper.kt (androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) */
public final class SupportSQLiteOpenHelper$Configuration$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Companion) self).$init();
        return;
    }

    /** builder(Landroid/content/Context;)Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Builder; */
    public static Object builder(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder.$allocate();
        ((api.androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration$Builder) o0).$init(context);
        return o0;
    }
}
