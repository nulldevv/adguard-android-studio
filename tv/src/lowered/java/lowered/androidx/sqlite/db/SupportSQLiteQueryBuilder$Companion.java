package lowered.androidx.sqlite.db;

/** SupportSQLiteQueryBuilder.kt (androidx.sqlite.db.SupportSQLiteQueryBuilder$Companion) */
public final class SupportSQLiteQueryBuilder$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder$Companion) self).$init();
        return;
    }

    /** builder(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object builder(Object self, Object tableName) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "tableName";
        api.kotlin.jvm.internal.Intrinsics.f(tableName, o0);
        o0 = api.androidx.sqlite.db.SupportSQLiteQueryBuilder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) o0).$init(tableName, o1);
        return o0;
    }
}
