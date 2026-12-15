package lowered.h4;

/** DatabaseAdapterImpl.kt (h4.b) */
public final class DatabaseAdapterImpl {
    /** Lh4/b$b; */
    public static Object m;
    /** LC3/n; */
    public static Object n;
    /** Lh4/c; */
    public Object dbInfo;
    /** Ll4/c; */
    public Object fsAdapter;
    /** Le4/f; */
    public Object systemCallConfiguration;
    /** Lm3/L; */
    public Object serial;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public Object driver;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h4.DatabaseAdapterImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h4.DatabaseAdapterImpl$b) o0).$init(o1);
        api.h4.DatabaseAdapterImpl.m = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.h4.DatabaseAdapterImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.h4.DatabaseAdapterImpl.n = o0;
        return;
    }

    /** <init>(Lh4/c;Ll4/c;Le4/f;Lm3/L;)V */
    public static void initialize(Object self, Object dbInfo, Object fsAdapter, Object systemCallConfiguration, Object serial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.h4.DatabaseAdapterImpl) self).dbInfo = dbInfo;
        ((api.h4.DatabaseAdapterImpl) self).fsAdapter = fsAdapter;
        ((api.h4.DatabaseAdapterImpl) self).systemCallConfiguration = systemCallConfiguration;
        ((api.h4.DatabaseAdapterImpl) self).serial = serial;
        dbInfo = api.h4.DatabaseAdapterImpl$a.$allocate();
        ((api.h4.DatabaseAdapterImpl$a) dbInfo).$init(self);
        ((api.e4.SystemCallConfiguration) systemCallConfiguration).a(dbInfo);
        return;
    }

    /** <init>(Lh4/c;Ll4/c;Le4/f;Lm3/N;)V */
    public static void initialize$2(Object self, Object dbInfo, Object fsAdapter, Object systemCallConfiguration, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dbInfo";
        api.kotlin.jvm.internal.Intrinsics.g(dbInfo, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.Intrinsics.g(systemCallConfiguration, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = ((api.h4.DatabaseInfo) dbInfo).a();
        o0 = ((api.l4.Url) o0).c();
        o1 = api.java.util.Locale.ROOT;
        o0 = ((api.java.lang.String) o0).toLowerCase(o1);
        o1 = "toLowerCase(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "-database-adapter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        threading = ((api.m3.Threading) threading).b(o0);
        ((api.h4.DatabaseAdapterImpl) self).$init(dbInfo, fsAdapter, systemCallConfiguration, threading);
        return;
    }

    /** D()LC3/n; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.h4.DatabaseAdapterImpl.n;
        return o0;
    }

    /** K(Lh4/b;)Le4/f; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).systemCallConfiguration;
        return arg1;
    }

    /** N(Lh4/b;Lh4/d;Ljava/lang/String;)Lh4/g; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).S0(arg2, arg3);
        return arg1;
    }

    /** R(Lh4/b;Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        ((api.h4.DatabaseAdapterImpl) arg1).driver = arg2;
        return;
    }

    /** X(Lh4/b;Lh4/d;)Ljava/lang/Boolean; */
    public static Object X(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).T0(arg2);
        return arg1;
    }

    /** f(Lh4/b;Lh4/d;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.DatabaseAdapterImpl) arg1).s0(arg2);
        return iA0;
    }

    /** f0(Lh4/b;Li4/a;)Ljava/lang/String; */
    public static Object f0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).U0(arg2);
        return arg1;
    }

    /** i(Lh4/b;Lh4/d;Ljava/lang/String;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.DatabaseAdapterImpl) arg1).x0(arg2, arg3);
        return iA0;
    }

    /** l0(Lh4/b;Li4/c;)Ljava/lang/String; */
    public static Object l0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).V0(arg2);
        return arg1;
    }

    /** n(Lh4/b;Ljava/lang/String;)Z */
    public static int n(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.h4.DatabaseAdapterImpl) arg1).E0(arg2);
        return iA0;
    }

    /** p(Lh4/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).Q0();
        return arg1;
    }

    /** v(Lh4/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.h4.DatabaseAdapterImpl) arg1).driver;
        return arg1;
    }

    /** A(Lh4/d;Ljava/lang/String;)Le4/e; */
    public static Object A(Object self, Object tableInfo, Object sql) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.g(tableInfo, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = api.h4.DatabaseAdapterImpl$o.$allocate();
        ((api.h4.DatabaseAdapterImpl$o) o0).$init(self, tableInfo, sql);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).I0(o0);
        return tableInfo;
    }

    /** C0(Ljava/util/List;)Z */
    public static int C0(Object self, Object statements) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "statements";
        api.kotlin.jvm.internal.Intrinsics.g(statements, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$c.$allocate();
        ((api.h4.DatabaseAdapterImpl$c) o1).$init(self, statements);
        statements = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        statements = bridge.Runtime.cast(statements, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) statements).booleanValue();
        return iA1;
    }

    /** E(Lh4/d;)Z */
    public static int E(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.g(tableInfo, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$f.$allocate();
        ((api.h4.DatabaseAdapterImpl$f) o1).$init(self, tableInfo);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** E0(Ljava/lang/String;)Z */
    public static int E0(Object self, Object sql) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).Q0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    sql = null;
                    return iA1;
                case 2:
                    iA1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).d(sql);
                    return iA1;
            }
        }
    }

    /** I0(Lt7/a;)Le4/e; */
    public static Object I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h4.DatabaseAdapterImpl) self).serial;
        o1 = api.h4.DatabaseAdapterImpl$j.$allocate();
        ((api.h4.DatabaseAdapterImpl$j) o1).$init(self, arg1);
        arg1 = api.m3.ReportedFailures$F.a(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.e4.StorageValue.class);
        return arg1;
    }

    /** M0(Ljava/lang/String;)Z */
    public static int M0(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$i.$allocate();
        ((api.h4.DatabaseAdapterImpl$i) o1).$init(self, sql);
        sql = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        sql = bridge.Runtime.cast(sql, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) sql).booleanValue();
        return iA1;
    }

    /** N0(Lk4/a;)Z */
    public static int N0(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$r.$allocate();
        ((api.h4.DatabaseAdapterImpl$r) o1).$init(query, self);
        query = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        query = bridge.Runtime.cast(query, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) query).booleanValue();
        return iA1;
    }

    /** P0(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object; */
    public static Object P0(Object self, Object defaultValue, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h4.DatabaseAdapterImpl) self).serial;
        o1 = api.h4.DatabaseAdapterImpl$k.$allocate();
        ((api.h4.DatabaseAdapterImpl$k) o1).$init(self, defaultValue, arg2);
        defaultValue = api.m3.ReportedFailures$F.a(o0, o1);
        return defaultValue;
    }

    /** Q0()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).driver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).dbInfo;
                    o0 = ((api.h4.DatabaseInfo) o0).a();
                    o0 = ((api.l4.Url) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.h4.DatabaseAdapterImpl) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o1).f(o0);
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver.$allocate();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).$init();
                    o1 = ((api.h4.DatabaseAdapterImpl) self).dbInfo;
                    o1 = ((api.h4.DatabaseInfo) o1).a();
                    o1 = ((api.l4.Url) o1).a();
                    i2 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).f(o1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.h4.DatabaseAdapterImpl.n;
                    o2 = api.h4.DatabaseAdapterImpl$l.$allocate();
                    ((api.h4.DatabaseAdapterImpl$l) o2).$init(o1);
                    ((api.C3.Logger) o0).e(o2);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 6:
                    ((api.h4.DatabaseAdapterImpl) self).driver = o0;
                    o2 = api.h4.DatabaseAdapterImpl.n;
                    o3 = api.h4.DatabaseAdapterImpl$m.$allocate();
                    ((api.h4.DatabaseAdapterImpl$m) o3).$init(o1);
                    ((api.C3.Logger) o2).d(o3);
                    return o0;
            }
        }
    }

    /** R0(Ljava/lang/String;)Lh4/g; */
    public static Object R0(Object self, Object sql) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).driver;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    sql = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(sql);
                    if (sql == null) { block = 3; continue; }
                case 2:
                    o0 = api.h4.RowIteratorImpl.$allocate();
                    ((api.h4.RowIteratorImpl) o0).$init(sql);
                    return o0;
                case 3:
                    iA1 = 0;
                    sql = null;
                    return sql;
            }
        }
    }

    /** S0(Lh4/d;Ljava/lang/String;)Lh4/g; */
    public static Object S0(Object self, Object tableInfo, Object sql) throws Throwable {
        ((api.h4.DatabaseAdapterImpl) self).s0(tableInfo);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).R0(sql);
        return tableInfo;
    }

    /** T0(Lh4/d;)Ljava/lang/Boolean; */
    public static Object T0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).Q0();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.h4.DatabaseTableInfo) tableInfo).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "SELECT name FROM sqlite_master WHERE type=\'table\' AND name=\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o0 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(o2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i1 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).g();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement) o0).f();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.h4.DatabaseAdapterImpl.n;
                    o2 = api.h4.DatabaseAdapterImpl$q.$allocate();
                    ((api.h4.DatabaseAdapterImpl$q) o2).$init(tableInfo);
                    ((api.C3.Logger) o0).e(o2);
                case 6:
                    tableInfo = api.java.lang.Boolean.valueOf(i1);
                    return tableInfo;
            }
        }
    }

    /** U0(Li4/a;)Ljava/lang/String; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.i4.ColumnConstraint$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "PRIMARY KEY";
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.i4.ColumnConstraint$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "NOT NULL";
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.i4.ColumnConstraint$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "AUTOINCREMENT";
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.i4.ColumnConstraint$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.i4.ColumnConstraint$b.class);
                    arg1 = ((api.i4.ColumnConstraint$b) arg1).getValue();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DEFAULT \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V0(Li4/c;)Ljava/lang/String; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.i4.ColumnType$a ? 1 : 0);
                    o1 = "INTEGER";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.i4.ColumnType$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = "TEXT";
                    block = 5; continue;
                case 4:
                    iA1 = (arg1 instanceof api.i4.ColumnType$b ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.e7.Unit.a;
        o1 = api.h4.DatabaseAdapterImpl$e.$allocate();
        ((api.h4.DatabaseAdapterImpl$e) o1).$init(self);
        ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        return;
    }

    /** k0(Lh4/d;)Le4/e; */
    public static Object k0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.g(tableInfo, o0);
        o0 = api.h4.DatabaseAdapterImpl$p.$allocate();
        ((api.h4.DatabaseAdapterImpl$p) o0).$init(self, tableInfo);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).I0(o0);
        return tableInfo;
    }

    /** m0(Lh4/d;)Z */
    public static int m0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.g(tableInfo, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$h.$allocate();
        ((api.h4.DatabaseAdapterImpl$h) o1).$init(self, tableInfo);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** p0(Lh4/d;)Ljava/lang/String; */
    public static Object p0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseTableInfo) tableInfo).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.i4.ColumnInfo.class);
                    o3 = ((api.i4.ColumnInfo) o3).getConstraints();
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 1; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.i4.ColumnConstraint.class);
                    i4 = (o4 instanceof api.i4.ColumnConstraint$d ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    ((api.java.util.ArrayList) o5).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.i4.ColumnInfo.class);
                    o1 = ((api.i4.ColumnInfo) o1).getName();
                    ((api.java.util.Collection) o5).add(o1);
                    block = 10; continue;
                case 12:
                    i0 = ((api.java.util.List) o5).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = 0;
                    o1 = null;
                case 15:
                    o6 = ((api.h4.DatabaseTableInfo) tableInfo).a();
                    o12 = api.h4.DatabaseAdapterImpl$d.$allocate();
                    o0 = self;
                    ((api.h4.DatabaseAdapterImpl$d) o12).$init(self, i1);
                    i13 = 30;
                    i14 = 0;
                    o14 = null;
                    o7 = ", ";
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o2 = api.f7.q.u0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
                    o3 = ")";
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    i12 = 62;
                    i13 = 0;
                    o13 = null;
                    o6 = ", ";
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = api.f7.q.u0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ", PRIMARY KEY (";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 18; continue;
                case 17:
                    o1 = "";
                case 18:
                    o4 = ((api.h4.DatabaseTableInfo) tableInfo).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "CREATE TABLE IF NOT EXISTS ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " (";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    return o1;
            }
        }
    }

    /** s0(Lh4/d;)Z */
    public static int s0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h4.DatabaseAdapterImpl) self).T0(tableInfo);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    tableInfo = ((api.h4.DatabaseAdapterImpl) self).p0(tableInfo);
                    iA1 = ((api.h4.DatabaseAdapterImpl) self).E0(tableInfo);
                    return iA1;
            }
        }
    }

    /** u0(Lh4/d;Ljava/lang/String;)Z */
    public static int u0(Object self, Object tableInfo, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.g(tableInfo, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.g(sql, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.h4.DatabaseAdapterImpl$g.$allocate();
        ((api.h4.DatabaseAdapterImpl$g) o1).$init(self, tableInfo, sql);
        tableInfo = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** x0(Lh4/d;Ljava/lang/String;)Z */
    public static int x0(Object self, Object tableInfo, Object sql) throws Throwable {
        int iA1 = 0;
        ((api.h4.DatabaseAdapterImpl) self).s0(tableInfo);
        iA1 = ((api.h4.DatabaseAdapterImpl) self).E0(sql);
        return iA1;
    }

    /** z0(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z */
    public static int z0(Object self, Object name, Object parameterTypes, Object returnType, int deterministic, Object function) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "parameterTypes";
        api.kotlin.jvm.internal.Intrinsics.g(parameterTypes, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.Intrinsics.g(returnType, o0);
        o0 = "function";
        api.kotlin.jvm.internal.Intrinsics.g(function, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o8 = api.h4.DatabaseAdapterImpl$n.$allocate();
        o1 = o8;
        o2 = self;
        o3 = name;
        o4 = parameterTypes;
        o5 = returnType;
        i6 = deterministic;
        o7 = function;
        ((api.h4.DatabaseAdapterImpl$n) o1).$init(o2, o3, o4, o5, i6, o7);
        name = ((api.h4.DatabaseAdapterImpl) self).P0(o0, o8);
        name = bridge.Runtime.cast(name, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) name).booleanValue();
        return iA1;
    }
}
