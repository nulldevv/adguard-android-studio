package lowered.k3;

/** DatabaseAdapterImpl.kt (k3.b) */
public final class DatabaseAdapterImpl {
    /** Lk3/b$b; */
    public static Object m;
    /** LF2/n; */
    public static Object n;
    /** Lk3/c; */
    public Object dbInfo;
    /** Lo3/a; */
    public Object fsAdapter;
    /** Lh3/f; */
    public Object systemCallConfiguration;
    /** Lp2/K; */
    public Object serial;
    /** Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public Object driver;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k3.DatabaseAdapterImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k3.DatabaseAdapterImpl$b) o0).$init(o1);
        api.k3.DatabaseAdapterImpl.m = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.k3.DatabaseAdapterImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.k3.DatabaseAdapterImpl.n = o0;
        return;
    }

    /** <init>(Lk3/c;Lo3/a;Lh3/f;Lp2/K;)V */
    public static void initialize(Object self, Object dbInfo, Object fsAdapter, Object systemCallConfiguration, Object serial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.k3.DatabaseAdapterImpl) self).dbInfo = dbInfo;
        ((api.k3.DatabaseAdapterImpl) self).fsAdapter = fsAdapter;
        ((api.k3.DatabaseAdapterImpl) self).systemCallConfiguration = systemCallConfiguration;
        ((api.k3.DatabaseAdapterImpl) self).serial = serial;
        dbInfo = api.k3.DatabaseAdapterImpl$a.$allocate();
        ((api.k3.DatabaseAdapterImpl$a) dbInfo).$init(self);
        ((api.h3.SystemCallConfiguration) systemCallConfiguration).a(dbInfo);
        return;
    }

    /** <init>(Lk3/c;Lo3/a;Lh3/f;Lp2/M;)V */
    public static void initialize$2(Object self, Object dbInfo, Object fsAdapter, Object systemCallConfiguration, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dbInfo";
        api.kotlin.jvm.internal.Intrinsics.f(dbInfo, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        o0 = "systemCallConfiguration";
        api.kotlin.jvm.internal.Intrinsics.f(systemCallConfiguration, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = ((api.k3.DatabaseInfo) dbInfo).a();
        o0 = ((api.o3.Url) o0).c();
        o1 = api.java.util.Locale.ROOT;
        o0 = ((api.java.lang.String) o0).toLowerCase(o1);
        o1 = "toLowerCase(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "-database-adapter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        threading = ((api.p2.Threading) threading).b(o0);
        ((api.k3.DatabaseAdapterImpl) self).$init(dbInfo, fsAdapter, systemCallConfiguration, threading);
        return;
    }

    /** B()LF2/n; */
    public static Object B() throws Throwable {
        Object o0 = null;
        o0 = api.k3.DatabaseAdapterImpl.n;
        return o0;
    }

    /** J(Lk3/b;)Lh3/f; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).systemCallConfiguration;
        return arg1;
    }

    /** N(Lk3/b;Lk3/d;Ljava/lang/String;)Lk3/g; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).N0(arg2, arg3);
        return arg1;
    }

    /** S(Lk3/b;Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver;)V */
    public static void S(Object arg1, Object arg2) throws Throwable {
        ((api.k3.DatabaseAdapterImpl) arg1).driver = arg2;
        return;
    }

    /** T(Lk3/b;Lk3/d;)Ljava/lang/Boolean; */
    public static Object T(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).O0(arg2);
        return arg1;
    }

    /** W(Lk3/b;Ll3/a;)Ljava/lang/String; */
    public static Object W(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).P0(arg2);
        return arg1;
    }

    /** f(Lk3/b;Lk3/d;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.DatabaseAdapterImpl) arg1).s0(arg2);
        return iA0;
    }

    /** g0(Lk3/b;Ll3/c;)Ljava/lang/String; */
    public static Object g0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).Q0(arg2);
        return arg1;
    }

    /** i(Lk3/b;Lk3/d;Ljava/lang/String;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.DatabaseAdapterImpl) arg1).v0(arg2, arg3);
        return iA0;
    }

    /** m(Lk3/b;Ljava/lang/String;)Z */
    public static int m(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k3.DatabaseAdapterImpl) arg1).A0(arg2);
        return iA0;
    }

    /** o(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).L0();
        return arg1;
    }

    /** u(Lk3/b;)Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.k3.DatabaseAdapterImpl) arg1).driver;
        return arg1;
    }

    /** A0(Ljava/lang/String;)Z */
    public static int A0(Object self, Object sql) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).L0();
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

    /** D0(LB6/a;)Lh3/e; */
    public static Object D0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k3.DatabaseAdapterImpl) self).serial;
        o1 = api.k3.DatabaseAdapterImpl$j.$allocate();
        ((api.k3.DatabaseAdapterImpl$j) o1).$init(self, arg1);
        arg1 = api.p2.ReportedFailures$E.a(o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.h3.StorageValue.class);
        return arg1;
    }

    /** F0(Ljava/lang/String;)Z */
    public static int F0(Object self, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$i.$allocate();
        ((api.k3.DatabaseAdapterImpl$i) o1).$init(self, sql);
        sql = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        sql = bridge.Runtime.cast(sql, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) sql).booleanValue();
        return iA1;
    }

    /** G0(Lk3/d;)Z */
    public static int G0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.f(tableInfo, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$h.$allocate();
        ((api.k3.DatabaseAdapterImpl$h) o1).$init(self, tableInfo);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** H0(Ljava/lang/Object;LB6/a;)Ljava/lang/Object; */
    public static Object H0(Object self, Object defaultValue, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k3.DatabaseAdapterImpl) self).serial;
        o1 = api.k3.DatabaseAdapterImpl$k.$allocate();
        ((api.k3.DatabaseAdapterImpl$k) o1).$init(self, defaultValue, arg2);
        defaultValue = api.p2.ReportedFailures$E.a(o0, o1);
        return defaultValue;
    }

    /** K0(Lk3/d;Ljava/lang/String;)Z */
    public static int K0(Object self, Object tableInfo, Object sql) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.f(tableInfo, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$g.$allocate();
        ((api.k3.DatabaseAdapterImpl$g) o1).$init(self, tableInfo, sql);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** L0()Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDriver; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).driver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).dbInfo;
                    o0 = ((api.k3.DatabaseInfo) o0).a();
                    o0 = ((api.o3.Url) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.k3.DatabaseAdapterImpl) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o1).n(o0);
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver.$allocate();
                    ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).$init();
                    o1 = ((api.k3.DatabaseAdapterImpl) self).dbInfo;
                    o1 = ((api.k3.DatabaseInfo) o1).a();
                    o1 = ((api.o3.Url) o1).a();
                    i2 = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).f(o1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.k3.DatabaseAdapterImpl.n;
                    o2 = api.k3.DatabaseAdapterImpl$l.$allocate();
                    ((api.k3.DatabaseAdapterImpl$l) o2).$init(o1);
                    ((api.F2.Logger) o0).b(o2);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 6:
                    ((api.k3.DatabaseAdapterImpl) self).driver = o0;
                    o2 = api.k3.DatabaseAdapterImpl.n;
                    o3 = api.k3.DatabaseAdapterImpl$m.$allocate();
                    ((api.k3.DatabaseAdapterImpl$m) o3).$init(o1);
                    ((api.F2.Logger) o2).e(o3);
                    return o0;
            }
        }
    }

    /** M0(Ljava/lang/String;)Lk3/g; */
    public static Object M0(Object self, Object sql) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).driver;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    sql = ((api.com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) o0).g(sql);
                    if (sql == null) { block = 3; continue; }
                case 2:
                    o0 = api.k3.RowIteratorImpl.$allocate();
                    ((api.k3.RowIteratorImpl) o0).$init(sql);
                    return o0;
                case 3:
                    iA1 = 0;
                    sql = null;
                    return sql;
            }
        }
    }

    /** N0(Lk3/d;Ljava/lang/String;)Lk3/g; */
    public static Object N0(Object self, Object tableInfo, Object sql) throws Throwable {
        ((api.k3.DatabaseAdapterImpl) self).s0(tableInfo);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).M0(sql);
        return tableInfo;
    }

    /** O0(Lk3/d;)Ljava/lang/Boolean; */
    public static Object O0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).L0();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.k3.DatabaseTableInfo) tableInfo).b();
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
                    o0 = api.k3.DatabaseAdapterImpl.n;
                    o2 = api.k3.DatabaseAdapterImpl$q.$allocate();
                    ((api.k3.DatabaseAdapterImpl$q) o2).$init(tableInfo);
                    ((api.F2.Logger) o0).b(o2);
                case 6:
                    tableInfo = api.java.lang.Boolean.valueOf(i1);
                    return tableInfo;
            }
        }
    }

    /** P0(Ll3/a;)Ljava/lang/String; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l3.ColumnConstraint$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "PRIMARY KEY";
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.l3.ColumnConstraint$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "NOT NULL";
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.l3.ColumnConstraint$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "AUTOINCREMENT";
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.l3.ColumnConstraint$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.l3.ColumnConstraint$b.class);
                    arg1 = ((api.l3.ColumnConstraint$b) arg1).getValue();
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
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q0(Ll3/c;)Ljava/lang/String; */
    public static Object Q0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l3.ColumnType$a ? 1 : 0);
                    o1 = "INTEGER";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.l3.ColumnType$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = "TEXT";
                    block = 5; continue;
                case 4:
                    iA1 = (arg1 instanceof api.l3.ColumnType$b ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** R(Lk3/d;Ljava/lang/String;)Lh3/e; */
    public static Object R(Object self, Object tableInfo, Object sql) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.f(tableInfo, o0);
        o0 = "sql";
        api.kotlin.jvm.internal.Intrinsics.f(sql, o0);
        o0 = api.k3.DatabaseAdapterImpl$o.$allocate();
        ((api.k3.DatabaseAdapterImpl$o) o0).$init(self, tableInfo, sql);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).D0(o0);
        return tableInfo;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m6.Unit.a;
        o1 = api.k3.DatabaseAdapterImpl$e.$allocate();
        ((api.k3.DatabaseAdapterImpl$e) o1).$init(self);
        ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        return;
    }

    /** f0(Ljava/lang/String;Ljava/util/List;Lm3/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z */
    public static int f0(Object self, Object name, Object parameterTypes, Object returnType, int deterministic, Object function) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0, iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "parameterTypes";
        api.kotlin.jvm.internal.Intrinsics.f(parameterTypes, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.Intrinsics.f(returnType, o0);
        o0 = "function";
        api.kotlin.jvm.internal.Intrinsics.f(function, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o8 = api.k3.DatabaseAdapterImpl$n.$allocate();
        o1 = o8;
        o2 = self;
        o3 = name;
        o4 = parameterTypes;
        o5 = returnType;
        i6 = deterministic;
        o7 = function;
        ((api.k3.DatabaseAdapterImpl$n) o1).$init(o2, o3, o4, o5, i6, o7);
        name = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o8);
        name = bridge.Runtime.cast(name, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) name).booleanValue();
        return iA1;
    }

    /** l0(Ln3/a;)Z */
    public static int l0(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.f(query, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$r.$allocate();
        ((api.k3.DatabaseAdapterImpl$r) o1).$init(query, self);
        query = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        query = bridge.Runtime.cast(query, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) query).booleanValue();
        return iA1;
    }

    /** o0(Lk3/d;)Ljava/lang/String; */
    public static Object o0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseTableInfo) tableInfo).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.l3.ColumnInfo.class);
                    o3 = ((api.l3.ColumnInfo) o3).getConstraints();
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
                    o4 = bridge.Runtime.cast(o4, api.l3.ColumnConstraint.class);
                    i4 = (o4 instanceof api.l3.ColumnConstraint$d ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(o1, i0);
                    ((api.java.util.ArrayList) o5).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l3.ColumnInfo.class);
                    o1 = ((api.l3.ColumnInfo) o1).getName();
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
                    o6 = ((api.k3.DatabaseTableInfo) tableInfo).a();
                    o12 = api.k3.DatabaseAdapterImpl$d.$allocate();
                    o0 = self;
                    ((api.k3.DatabaseAdapterImpl$d) o12).$init(self, i1);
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
                    o2 = api.n6.q.v0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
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
                    o1 = api.n6.q.v0(o5, o6, o7, o8, i9, o10, o11, i12, o13);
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
                    o4 = ((api.k3.DatabaseTableInfo) tableInfo).b();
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

    /** r0(Lk3/d;)Z */
    public static int r0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.f(tableInfo, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$f.$allocate();
        ((api.k3.DatabaseAdapterImpl$f) o1).$init(self, tableInfo);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        tableInfo = bridge.Runtime.cast(tableInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) tableInfo).booleanValue();
        return iA1;
    }

    /** s0(Lk3/d;)Z */
    public static int s0(Object self, Object tableInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k3.DatabaseAdapterImpl) self).O0(tableInfo);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    tableInfo = ((api.k3.DatabaseAdapterImpl) self).o0(tableInfo);
                    iA1 = ((api.k3.DatabaseAdapterImpl) self).A0(tableInfo);
                    return iA1;
            }
        }
    }

    /** t(Lk3/d;)Lh3/e; */
    public static Object t(Object self, Object tableInfo) throws Throwable {
        Object o0 = null;
        o0 = "tableInfo";
        api.kotlin.jvm.internal.Intrinsics.f(tableInfo, o0);
        o0 = api.k3.DatabaseAdapterImpl$p.$allocate();
        ((api.k3.DatabaseAdapterImpl$p) o0).$init(self, tableInfo);
        tableInfo = ((api.k3.DatabaseAdapterImpl) self).D0(o0);
        return tableInfo;
    }

    /** v0(Lk3/d;Ljava/lang/String;)Z */
    public static int v0(Object self, Object tableInfo, Object sql) throws Throwable {
        int iA1 = 0;
        ((api.k3.DatabaseAdapterImpl) self).s0(tableInfo);
        iA1 = ((api.k3.DatabaseAdapterImpl) self).A0(sql);
        return iA1;
    }

    /** y0(Ljava/util/List;)Z */
    public static int y0(Object self, Object statements) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "statements";
        api.kotlin.jvm.internal.Intrinsics.f(statements, o0);
        o0 = api.java.lang.Boolean.FALSE;
        o1 = api.k3.DatabaseAdapterImpl$c.$allocate();
        ((api.k3.DatabaseAdapterImpl$c) o1).$init(self, statements);
        statements = ((api.k3.DatabaseAdapterImpl) self).H0(o0, o1);
        statements = bridge.Runtime.cast(statements, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) statements).booleanValue();
        return iA1;
    }
}
