package lowered.s0;

/** Adaptation_N89.kt (s0.a) */
public final class Adaptation_N89 {
    /** Ls0/a$a; */
    public static Object d;
    public static String e;
    /** LF2/n; */
    public static Object f;
    /** Ljava/util/Set; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = api.s0.Adaptation_N89$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s0.Adaptation_N89$a) o0).$init(o1);
        api.s0.Adaptation_N89.d = o0;
        o0 = "base.db";
        api.s0.Adaptation_N89.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.s0.Adaptation_N89.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.s0.Adaptation_N89.f = o0;
        o6 = "blocked_trackers";
        o7 = "total_requests";
        o1 = "bytes_received";
        o2 = "bytes_sent";
        o3 = "bytes_saved";
        o4 = "blocked_ads";
        o5 = "blocked_threats";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        o0 = api.n6.V.i(o0);
        api.s0.Adaptation_N89.g = o0;
        return;
    }

    /** <init>(Lq3/g;Landroid/content/Context;)V */
    public static void initialize(Object self, Object adapterFactory, Object context) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(adapterFactory, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.q3.Adaptation) self).$init(adapterFactory);
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.s0.Adaptation_N89.f;
        o1 = "Applying adaptation N89: fixing negative values in statistics records";
        ((api.F2.Logger) o0).info(o1);
        o0 = api.k3.DatabaseInfo.$allocate();
        o1 = ((api.q3.Adaptation) self).getAdapterFactory();
        o1 = ((api.q3.AdapterFactory) o1).d();
        o1 = ((api.o3.FileSystemAdapter) o1).q();
        o2 = "databases";
        o1 = ((api.o3.Url) o1).b(o2);
        o2 = api.s0.Adaptation_N89.e;
        o1 = ((api.o3.Url) o1).b(o2);
        ((api.k3.DatabaseInfo) o0).$init(o1);
        o1 = ((api.q3.Adaptation) self).getAdapterFactory();
        o0 = ((api.q3.AdapterFactory) o1).c(o0);
        o0 = ((api.s0.Adaptation_N89) self).f(o0);
        return o0;
    }

    /** d(Lk3/a;)Ls0/a$b; */
    public static Object d(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r1.StatisticsTableInfo.c;
                    o1 = ((api.k3.DatabaseAdapter) dbAdapter).t(o0);
                    o1 = ((api.h3.StorageValue) o1).a();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    dbAdapter = api.s0.Adaptation_N89$b$e.a;
                    return dbAdapter;
                case 2:
                    o1 = "SELECT COUNT(*) as count FROM statistics";
                    dbAdapter = ((api.k3.DatabaseAdapter) dbAdapter).R(o0, o1);
                    dbAdapter = ((api.h3.StorageValue) dbAdapter).a();
                    dbAdapter = bridge.Runtime.cast(dbAdapter, api.k3.RowIterator.class);
                    if (dbAdapter != null) { block = 4; continue; }
                case 3:
                    dbAdapter = api.s0.Adaptation_N89$b$a.a;
                    return dbAdapter;
                case 4:
                    try {
                        o0 = ((api.k3.RowIterator) dbAdapter).X();
                        i1 = 0;
                        o1 = null;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o2 = "count";
                        o0 = ((api.k3.Row) o0).b(o2);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i0 = ((api.java.lang.Number) o0).intValue();
                        o2 = api.s0.Adaptation_N89$b$d.$allocate();
                        ((api.s0.Adaptation_N89$b$d) o2).$init(i0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o2 = api.s0.Adaptation_N89$b$b.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    api.z6.AutoCloseableJVM.a(dbAdapter, o1);
                    return o2;
                case 12:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o1 = caughtError;
                    api.z6.AutoCloseableJVM.a(dbAdapter, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e(Lk3/a;)Z */
    public static int e(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.s0.Adaptation_N89.g;
                        o1 = " OR ";
                        o6 = api.s0.Adaptation_N89$c.e;
                        i7 = 30;
                        i8 = 0;
                        o8 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        o0 = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "SELECT EXISTS(SELECT 1 FROM statistics WHERE ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ") as has_negatives";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = api.r1.StatisticsTableInfo.c;
                        dbAdapter = ((api.k3.DatabaseAdapter) dbAdapter).R(o1, o0);
                        dbAdapter = ((api.h3.StorageValue) dbAdapter).a();
                        dbAdapter = bridge.Runtime.cast(dbAdapter, api.k3.RowIterator.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 1:
                    i0 = 0;
                    o0 = null;
                    if (dbAdapter != null) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    try {
                        o1 = ((api.k3.RowIterator) dbAdapter).X();
                        if (o1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o2 = "has_negatives";
                        o1 = ((api.k3.Row) o1).b(o2);
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i1 = ((api.java.lang.Integer) o1).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    i2 = 1;
                    if (i1 != i2) { block = 10; continue; }
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    block = 14; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return i0;
                case 13:
                    dbAdapter = caughtError;
                    block = 17; continue;
                case 14:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o1 = caughtError;
                case 16:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o0);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    o0 = api.s0.Adaptation_N89.f;
                    o1 = "Error checking for negative values";
                    ((api.F2.Logger) o0).error(o1, dbAdapter);
                    throw (Throwable) dbAdapter;
            }
        }
    }

    /** f(Lk3/a;)Lq3/b; */
    public static Object f(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s0.Adaptation_N89) self).d(dbAdapter);
                    i1 = (o0 instanceof api.s0.Adaptation_N89$b$d ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o1 = api.s0.Adaptation_N89.f;
                    o0 = bridge.Runtime.cast(o0, api.s0.Adaptation_N89$b$d.class);
                    i2 = ((api.s0.Adaptation_N89$b$d) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Statistics table exists with ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " records";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).info(o2);
                    i0 = ((api.s0.Adaptation_N89$b$d) o0).a();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    dbAdapter = "Statistics table is empty, no cleanup needed";
                    ((api.F2.Logger) o1).info(dbAdapter);
                    dbAdapter = api.q3.AdaptationResult$a.a;
                    return dbAdapter;
                case 3:
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    dbAdapter = "Statistic table row count is negative. Not proceeding with cleanup";
                    ((api.F2.Logger) o1).warn(dbAdapter);
                    dbAdapter = api.q3.AdaptationResult$c.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Statistic table row count is negative: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.q3.AdaptationResult$c) dbAdapter).$init(o0);
                    return dbAdapter;
                case 5:
                    try {
                        iA1 = ((api.s0.Adaptation_N89) self).g(i0, dbAdapter);
                        if (iA1 < 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o2 = "Successfully cleaned up ";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(iA1);
                        dbAdapter = " records with negative values";
                        ((api.java.lang.StringBuilder) o0).append(dbAdapter);
                        dbAdapter = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.F2.Logger) o1).info(dbAdapter);
                        dbAdapter = api.q3.AdaptationResult$a.a;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        dbAdapter = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        dbAdapter = "Cleanup process completed but couldn\'t get number of cleaned records";
                        ((api.F2.Logger) o1).warn(dbAdapter);
                        dbAdapter = api.q3.AdaptationResult$c.$allocate();
                        o0 = "Cleanup completed with unknown result";
                        ((api.q3.AdaptationResult$c) dbAdapter).$init(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.s0.Adaptation_N89.f;
                    o1 = "Failed to clean up records with negative values";
                    ((api.F2.Logger) o0).error(o1, dbAdapter);
                    o0 = api.q3.AdaptationResult$c.$allocate();
                    dbAdapter = ((api.java.lang.Throwable) dbAdapter).getMessage();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Exception during cleanup: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(dbAdapter);
                    dbAdapter = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.q3.AdaptationResult$c) o0).$init(dbAdapter);
                    dbAdapter = o0;
                case 11:
                    return dbAdapter;
                case 12:
                    dbAdapter = api.s0.Adaptation_N89$b$e.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, dbAdapter);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    dbAdapter = api.s0.Adaptation_N89.f;
                    o0 = "Statistics table does not exist, no cleanup needed";
                    ((api.F2.Logger) dbAdapter).info(o0);
                    dbAdapter = api.q3.AdaptationResult$a.a;
                    return dbAdapter;
                case 14:
                    dbAdapter = api.s0.Adaptation_N89$b$a.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, dbAdapter);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    dbAdapter = api.s0.Adaptation_N89.f;
                    o0 = "Couldn\'t properly get the row count in statistics table";
                    ((api.F2.Logger) dbAdapter).warn(o0);
                    dbAdapter = api.q3.AdaptationResult$c.$allocate();
                    o0 = "Couldn\'t get row count from the table";
                    ((api.q3.AdaptationResult$c) dbAdapter).$init(o0);
                    return dbAdapter;
                case 16:
                    dbAdapter = api.s0.Adaptation_N89$b$c.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, dbAdapter);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    dbAdapter = api.s0.Adaptation_N89$b$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, dbAdapter);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    dbAdapter = api.s0.Adaptation_N89.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error checking statistics table: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) dbAdapter).error(o1);
                    dbAdapter = api.q3.AdaptationResult$c.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error checking statistics database: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.q3.AdaptationResult$c) dbAdapter).$init(o0);
                    return dbAdapter;
                case 20:
                    dbAdapter = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) dbAdapter).$init();
                    throw (Throwable) dbAdapter;
            }
        }
    }

    /** g(ILk3/a;)I */
    public static int g(Object self, int rowCountBefore, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s0.Adaptation_N89) self).e(dbAdapter);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.s0.Adaptation_N89.f;
                    dbAdapter = "No records with negative values found, skipping cleanup";
                    ((api.F2.Logger) oA1).info(dbAdapter);
                    rowCountBefore = 0;
                    oA1 = null;
                    return rowCountBefore;
                case 2:
                    o0 = api.s0.Adaptation_N89.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting cleanup for records with negative values. Total records: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(rowCountBefore);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    o2 = api.s0.Adaptation_N89.g;
                    o8 = api.s0.Adaptation_N89$d.e;
                    i9 = 30;
                    i10 = 0;
                    o10 = null;
                    o3 = " OR ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    o2 = api.r1.StatisticsTableInfo.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DELETE FROM statistics WHERE ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    i1 = ((api.k3.DatabaseAdapter) dbAdapter).K0(o2, o1);
                    i2 = -1;
                    if (i1 == 0) { block = 14; continue; }
                case 3:
                    dbAdapter = ((api.s0.Adaptation_N89) self).d(dbAdapter);
                    i1 = (dbAdapter instanceof api.s0.Adaptation_N89$b$d ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    dbAdapter = bridge.Runtime.cast(dbAdapter, api.s0.Adaptation_N89$b$d.class);
                    iA2 = ((api.s0.Adaptation_N89$b$d) dbAdapter).a();
                    i2 = rowCountBefore - iA2;
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = "Successfully removed ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append(i2);
                    o1 = " records with negative values. Remaining records: ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append(iA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.F2.Logger) o0).info(oA1);
                    block = 15; continue;
                case 5:
                    oA1 = api.s0.Adaptation_N89$b$b.a;
                    rowCountBefore = api.kotlin.jvm.internal.Intrinsics.a(dbAdapter, oA1);
                    if (rowCountBefore == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    oA1 = api.s0.Adaptation_N89$b$c.a;
                    rowCountBefore = api.kotlin.jvm.internal.Intrinsics.a(dbAdapter, oA1);
                    if (rowCountBefore == 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    oA1 = api.s0.Adaptation_N89$b$e.a;
                    rowCountBefore = api.kotlin.jvm.internal.Intrinsics.a(dbAdapter, oA1);
                    if (rowCountBefore == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    oA1 = api.s0.Adaptation_N89$b$a.a;
                    rowCountBefore = api.kotlin.jvm.internal.Intrinsics.a(dbAdapter, oA1);
                    if (rowCountBefore == 0) { block = 13; continue; }
                case 12:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o1 = "Couldn\'t properly get the row count in statistics table. Reason: ";
                    ((api.java.lang.StringBuilder) oA1).append(o1);
                    ((api.java.lang.StringBuilder) oA1).append$2(dbAdapter);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.F2.Logger) o0).warn(oA1);
                    return i2;
                case 13:
                    oA1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 14:
                    oA1 = "Failed to remove records with negative values, attempting to recover";
                    ((api.F2.Logger) o0).warn(oA1);
                case 15:
                    return i2;
            }
        }
    }
}
