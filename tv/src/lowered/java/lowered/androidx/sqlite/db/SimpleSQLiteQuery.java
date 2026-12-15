package lowered.androidx.sqlite.db;

/** SimpleSQLiteQuery.kt (androidx.sqlite.db.SimpleSQLiteQuery) */
public final class SimpleSQLiteQuery {
    /** Landroidx/sqlite/db/SimpleSQLiteQuery$Companion; */
    public static Object Companion;
    /** [Ljava/lang/Object; */
    public Object[] bindArgs;
    public String query;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) o0).$init(o1);
        api.androidx.sqlite.db.SimpleSQLiteQuery.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object query) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).$init(query, o0);
        return;
    }

    /** <init>(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object query, Object bindArgs) throws Throwable {
        Object o0 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).query = query;
        ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).bindArgs = bindArgs;
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteProgram;[Ljava/lang/Object;)V */
    public static void bind(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
        ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) o0).bind(arg1, arg2);
        return;
    }

    /** bindTo(Landroidx/sqlite/db/SupportSQLiteProgram;)V */
    public static void bindTo(Object self, Object statement) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "statement";
        api.kotlin.jvm.internal.Intrinsics.f(statement, o0);
        o0 = api.androidx.sqlite.db.SimpleSQLiteQuery.Companion;
        o1 = ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).bindArgs;
        ((api.androidx.sqlite.db.SimpleSQLiteQuery$Companion) o0).bind(statement, o1);
        return;
    }

    /** getArgCount()I */
    public static int getArgCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).bindArgs;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getSql()Ljava/lang/String; */
    public static Object getSql(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.sqlite.db.SimpleSQLiteQuery) self).query;
        return o0;
    }
}
