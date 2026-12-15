package lowered.androidx.sqlite.db;

/** SupportSQLiteQueryBuilder.kt (androidx.sqlite.db.SupportSQLiteQueryBuilder) */
public final class SupportSQLiteQueryBuilder {
    /** Landroidx/sqlite/db/SupportSQLiteQueryBuilder$Companion; */
    public static Object Companion;
    /** Ljava/util/regex/Pattern; */
    public static Object limitPattern;
    /** [Ljava/lang/Object; */
    public Object[] bindArgs;
    /** [Ljava/lang/String; */
    public String[] columns;
    public boolean distinct;
    public String groupBy;
    public String having;
    public String limit;
    public String orderBy;
    public String selection;
    public String table;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.sqlite.db.SupportSQLiteQueryBuilder$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder$Companion) o0).$init(o1);
        api.androidx.sqlite.db.SupportSQLiteQueryBuilder.Companion = o0;
        o0 = "\\s*\\d+\\s*(,\\s*\\d+\\s*)?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.androidx.sqlite.db.SupportSQLiteQueryBuilder.limitPattern = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object table) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).table = table;
        return;
    }

    /** <init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).$init(arg1);
        return;
    }

    /** appendClause(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V */
    public static void appendClause(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg3).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                case 4:
                    return;
            }
        }
    }

    /** appendColumns(Ljava/lang/StringBuilder;[Ljava/lang/String;)V */
    public static void appendColumns(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA2 = 32;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                    return;
            }
        }
    }

    /** builder(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object builder(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.sqlite.db.SupportSQLiteQueryBuilder.Companion;
        arg1 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder$Companion) o0).builder(arg1);
        return arg1;
    }

    /** columns([Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object columns(Object self, Object columns) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).columns = columns;
        return self;
    }

    /** create()Landroidx/sqlite/db/SupportSQLiteQuery; */
    public static Object create(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).groupBy;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).having;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "HAVING clauses are only permitted when using a groupBy clause";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 120;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "SELECT ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).distinct;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = "DISTINCT ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 8:
                    o1 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).columns;
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendColumns(o0, o1);
                    block = 13; continue;
                case 12:
                    o1 = "* ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 13:
                    o1 = "FROM ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).table;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " WHERE ";
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).selection;
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendClause(o0, o1, o2);
                    o1 = " GROUP BY ";
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).groupBy;
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendClause(o0, o1, o2);
                    o1 = " HAVING ";
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).having;
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendClause(o0, o1, o2);
                    o1 = " ORDER BY ";
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).orderBy;
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendClause(o0, o1, o2);
                    o1 = " LIMIT ";
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).limit;
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).appendClause(o0, o1, o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "StringBuilder(capacity).\u2026builderAction).toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
                    o2 = ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).bindArgs;
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery) o1).$init(o0, o2);
                    return o1;
            }
        }
    }

    /** distinct()Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object distinct(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).distinct = i0;
        return self;
    }

    /** groupBy(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object groupBy(Object self, Object groupBy) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).groupBy = groupBy;
        return self;
    }

    /** having(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object having(Object self, Object having) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).having = having;
        return self;
    }

    /** limit(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object limit(Object self, Object limit) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "limit";
                    api.kotlin.jvm.internal.Intrinsics.f(limit, o0);
                    o0 = api.androidx.sqlite.db.SupportSQLiteQueryBuilder.limitPattern;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(limit);
                    i0 = ((api.java.util.regex.Matcher) o0).matches();
                    i1 = ((api.java.lang.CharSequence) limit).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).limit = limit;
                    return self;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "invalid LIMIT clauses:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(limit);
                    limit = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    limit = ((api.java.lang.Object) limit).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(limit);
                    throw (Throwable) o0;
            }
        }
    }

    /** orderBy(Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object orderBy(Object self, Object orderBy) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).orderBy = orderBy;
        return self;
    }

    /** selection(Ljava/lang/String;[Ljava/lang/Object;)Landroidx/sqlite/db/SupportSQLiteQueryBuilder; */
    public static Object selection(Object self, Object selection, Object bindArgs) throws Throwable {
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).selection = selection;
        ((api.androidx.sqlite.db.SupportSQLiteQueryBuilder) self).bindArgs = bindArgs;
        return self;
    }
}
