package lowered.r0;

/** Adaptation_N88.kt (r0.a) */
public final class Adaptation_N88 {
    /** Lr0/a$a; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object context;
    /** Lm6/g; */
    public Object fsAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r0.Adaptation_N88$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r0.Adaptation_N88$a) o0).$init(o1);
        api.r0.Adaptation_N88.f = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.r0.Adaptation_N88.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.r0.Adaptation_N88.g = o0;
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
        ((api.r0.Adaptation_N88) self).context = context;
        context = api.r0.Adaptation_N88$c.$allocate();
        ((api.r0.Adaptation_N88$c) context).$init(adapterFactory);
        adapterFactory = api.m6.h.a(context);
        ((api.r0.Adaptation_N88) self).fsAdapter = adapterFactory;
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.r0.Adaptation_N88.g;
        o1 = "Applying adaptation N88: fixing statistics with abnormally large values";
        ((api.F2.Logger) o0).info(o1);
        o0 = ((api.r0.Adaptation_N88) self).f();
        return o0;
    }

    /** d(Lk3/a;)V */
    public static void d(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = api.H4.TimeCalculator.a;
                    i3 = -1;
                    l3 = ((api.H4.TimeCalculator) o2).a(l0, i3);
                    i5 = -7;
                    l5 = ((api.H4.TimeCalculator) o2).a(l0, i5);
                    i7 = -30;
                    l7 = ((api.H4.TimeCalculator) o2).a(l0, i7);
                    o2 = api.r0.Adaptation_N88.g;
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Time boundaries: now=";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(l0);
                    o0 = ", dayAgo=";
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    ((api.java.lang.StringBuilder) o9).append(l3);
                    o0 = ", weekAgo=";
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    ((api.java.lang.StringBuilder) o9).append(l5);
                    o0 = ", monthAgo=";
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    ((api.java.lang.StringBuilder) o9).append(l7);
                    o0 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.F2.Logger) o2).info(o0);
                    l0 = ((api.r0.Adaptation_N88) self).h(dbAdapter);
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Oldest record timestamp: ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(l0);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.F2.Logger) o2).info(o9);
                    o2 = api.r0.Adaptation_N88$b.$allocate();
                    ((api.r0.Adaptation_N88$b) o2).$init(l5, l3);
                    o3 = api.r0.Adaptation_N88$b.$allocate();
                    ((api.r0.Adaptation_N88$b) o3).$init(l7, l5);
                    o2 = new api.r0.Adaptation_N88$b[] {(api.r0.Adaptation_N88$b) o2, (api.r0.Adaptation_N88$b) o3};
                    o2 = api.n6.q.s(o2);
                    i3 = Long.compare(l0, l7);
                    if (i3 >= 0) { block = 2; continue; }
                case 1:
                    o3 = api.r0.Adaptation_N88$b.$allocate();
                    ((api.r0.Adaptation_N88$b) o3).$init(l0, l7);
                    ((api.java.util.List) o2).add(o3);
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.r0.Adaptation_N88$b.class);
                    i3 = ((api.r0.Adaptation_N88) self).e(o3, dbAdapter);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 3; continue;
                case 6:
                    ((api.r0.Adaptation_N88) self).k(o0, dbAdapter);
                    iA1 = ((api.r0.Adaptation_N88) self).j(dbAdapter);
                    o0 = api.r0.Adaptation_N88.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Total records remaining after cleanup: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    dbAdapter = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).info(dbAdapter);
                    return;
            }
        }
    }

    /** e(Lr0/a$b;Lk3/a;)Z */
    public static int e(Object self, Object timePeriod, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i7 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.r0.Adaptation_N88.g;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Checking period ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(timePeriod);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) o2).info(o3);
                        l3 = ((api.r0.Adaptation_N88$b) timePeriod).b();
                        l5 = ((api.r0.Adaptation_N88$b) timePeriod).a();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "SELECT SUM(bytes_received) as total_sum FROM statistics WHERE average_time >= ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(l3);
                        o3 = " AND average_time < ";
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append(l5);
                        o3 = ((api.java.lang.StringBuilder) o7).$toString();
                        o3 = api.V7.o.g(o3);
                        o4 = api.r1.StatisticsTableInfo.c;
                        dbAdapter = ((api.k3.DatabaseAdapter) dbAdapter).R(o4, o3);
                        dbAdapter = ((api.h3.StorageValue) dbAdapter).a();
                        dbAdapter = bridge.Runtime.cast(dbAdapter, api.k3.RowIterator.class);
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    l3 = 0L;
                    if (dbAdapter == null) { block = 17; continue; }
                case 3:
                    try {
                        o5 = ((api.k3.RowIterator) dbAdapter).X();
                        if (o5 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o6 = "total_sum";
                        o5 = ((api.k3.Row) o5).a(o6);
                        if (o5 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l5 = ((api.java.lang.Long) o5).longValue();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        timePeriod = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        l5 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o7 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i7 = 0;
                    o7 = null;
                case 10:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o7);
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 18; continue;
                case 12:
                    timePeriod = caughtError;
                    block = 23; continue;
                case 13:
                    timePeriod = caughtError;
                    block = 24; continue;
                case 14:
                    try {
                        throw (Throwable) timePeriod;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o2 = caughtError;
                case 16:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, timePeriod);
                        throw (Throwable) o2;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        l5 = l3;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        l7 = ((api.r0.Adaptation_N88$b) timePeriod).a();
                        lA1 = ((api.r0.Adaptation_N88$b) timePeriod).b();
                        l7 = l7 - lA1;
                        iA1 = 0x5265c00;
                        lA1 = (long) iA1;
                        l7 = l7 / lA1;
                        timePeriod = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) timePeriod).$init();
                        dbAdapter = "Total bytes received: ";
                        ((api.java.lang.StringBuilder) timePeriod).append(dbAdapter);
                        ((api.java.lang.StringBuilder) timePeriod).append(l5);
                        dbAdapter = ". Days in period: ";
                        ((api.java.lang.StringBuilder) timePeriod).append(dbAdapter);
                        ((api.java.lang.StringBuilder) timePeriod).append(l7);
                        timePeriod = ((api.java.lang.StringBuilder) timePeriod).$toString();
                        ((api.F2.Logger) o2).info(timePeriod);
                        iA1 = Long.compare(l7, l3);
                        if (iA1 <= 0) { block = 20; continue; }
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        l5 = l5 / l7;
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        iA1 = 0x100000;
                        lA1 = (long) iA1;
                        lA1 = l5 / lA1;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Daily average Mb: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(lA1);
                        timePeriod = ". Limit Mb: 71680";
                        ((api.java.lang.StringBuilder) o3).append(timePeriod);
                        timePeriod = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) o2).info(timePeriod);
                    } catch (caught.api.android.database.sqlite.SQLiteException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    lA1 = 75161927680L;
                    iA1 = Long.compare(l5, lA1);
                    if (iA1 < 0) { block = 26; continue; }
                case 22:
                    block = 25; continue;
                case 23:
                    dbAdapter = api.r0.Adaptation_N88.g;
                    o1 = "General error while querying statistics table, skipping the cleanup";
                    ((api.F2.Logger) dbAdapter).error(o1, timePeriod);
                    block = 26; continue;
                case 24:
                    dbAdapter = api.r0.Adaptation_N88.g;
                    o0 = "SQLiteException while querying statistics table";
                    ((api.F2.Logger) dbAdapter).warn(o0, timePeriod);
                case 25:
                    i0 = i1;
                case 26:
                    return i0;
            }
        }
    }

    /** f()Lq3/b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q3.Adaptation) self).getAdapterFactory();
                    o1 = api.k3.DatabaseInfo.$allocate();
                    o2 = ((api.r0.Adaptation_N88) self).getFsAdapter();
                    o2 = ((api.o3.FileSystemAdapter) o2).q();
                    o3 = "databases";
                    o2 = ((api.o3.Url) o2).b(o3);
                    o3 = "base.db";
                    o2 = ((api.o3.Url) o2).b(o3);
                    ((api.k3.DatabaseInfo) o1).$init(o2);
                    o0 = ((api.q3.AdapterFactory) o0).c(o1);
                    o1 = "statistics";
                    i1 = ((api.r0.Adaptation_N88) self).i(o1, o0);
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.r0.Adaptation_N88) self).d(o0);
                    o0 = api.q3.AdaptationResult$a.a;
                    block = 3; continue;
                case 2:
                    o0 = api.r0.Adaptation_N88.g;
                    o1 = "Statistics table is empty, no cleanup needed";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.q3.AdaptationResult$a.a;
                case 3:
                    return o0;
            }
        }
    }

    /** g()Lo3/a; */
    public static Object getFsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r0.Adaptation_N88) self).fsAdapter;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.o3.FileSystemAdapter.class);
        return o0;
    }

    /** h(Lk3/a;)J */
    public static long h(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "SELECT MIN(average_time) as oldest_timestamp FROM statistics";
                    l1 = 0L;
                case 1:
                    try {
                        o3 = api.r1.StatisticsTableInfo.c;
                        dbAdapter = ((api.k3.DatabaseAdapter) dbAdapter).R(o3, o0);
                        dbAdapter = ((api.h3.StorageValue) dbAdapter).a();
                        dbAdapter = bridge.Runtime.cast(dbAdapter, api.k3.RowIterator.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    if (dbAdapter == null) { block = 16; continue; }
                case 3:
                    try {
                        o0 = ((api.k3.RowIterator) dbAdapter).X();
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = "oldest_timestamp";
                        o0 = ((api.k3.Row) o0).a(o3);
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        l3 = ((api.java.lang.Long) o0).longValue();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        l3 = l1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    l1 = l3;
                    block = 16; continue;
                case 12:
                    dbAdapter = caughtError;
                    block = 17; continue;
                case 13:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o3 = caughtError;
                case 15:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    return l1;
                case 17:
                    o0 = api.r0.Adaptation_N88.g;
                    o3 = "Error while querying statistics table";
                    ((api.F2.Logger) o0).error(o3, dbAdapter);
                    return l1;
            }
        }
    }

    /** i(Ljava/lang/String;Lk3/a;)I */
    public static int i(Object self, Object tableName, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "SELECT COUNT(*) as row_count FROM ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(tableName);
                        tableName = ((api.java.lang.StringBuilder) o0).$toString();
                        o0 = api.r1.StatisticsTableInfo.c;
                        tableName = ((api.k3.DatabaseAdapter) dbAdapter).R(o0, tableName);
                        tableName = ((api.h3.StorageValue) tableName).a();
                        tableName = bridge.Runtime.cast(tableName, api.k3.RowIterator.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 1:
                    iA2 = 0;
                    dbAdapter = null;
                    if (tableName == null) { block = 15; continue; }
                case 2:
                    try {
                        o0 = ((api.k3.RowIterator) tableName).X();
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = "row_count";
                        o0 = ((api.k3.Row) o0).b(o1);
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        iA2 = ((api.java.lang.Integer) o0).intValue();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        dbAdapter = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    try {
                        api.z6.AutoCloseableJVM.a(tableName, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 15; continue;
                case 10:
                    tableName = caughtError;
                    block = 14; continue;
                case 11:
                    try {
                        throw (Throwable) dbAdapter;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o0 = caughtError;
                case 13:
                    try {
                        api.z6.AutoCloseableJVM.a(tableName, dbAdapter);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    dbAdapter = api.r0.Adaptation_N88.g;
                    o0 = "Error while querying statistics table";
                    ((api.F2.Logger) dbAdapter).error(o0, tableName);
                    iA2 = -1;
                case 15:
                    return iA2;
            }
        }
    }

    /** j(Lk3/a;)I */
    public static int j(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "SELECT COUNT(*) as total_count FROM statistics";
                        o2 = api.r1.StatisticsTableInfo.c;
                        dbAdapter = ((api.k3.DatabaseAdapter) dbAdapter).R(o2, o1);
                        dbAdapter = ((api.h3.StorageValue) dbAdapter).a();
                        dbAdapter = bridge.Runtime.cast(dbAdapter, api.k3.RowIterator.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    if (dbAdapter == null) { block = 16; continue; }
                case 3:
                    try {
                        o1 = ((api.k3.RowIterator) dbAdapter).X();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = "total_count";
                        o1 = ((api.k3.Row) o1).b(o2);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.java.lang.Integer) o1).intValue();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 16; continue;
                case 11:
                    dbAdapter = caughtError;
                    block = 15; continue;
                case 12:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o2 = caughtError;
                case 14:
                    try {
                        api.z6.AutoCloseableJVM.a(dbAdapter, o1);
                        throw (Throwable) o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    o1 = api.r0.Adaptation_N88.g;
                    o2 = "Error getting total record count";
                    ((api.F2.Logger) o1).error(o2, dbAdapter);
                case 16:
                    return i0;
            }
        }
    }

    /** k(Ljava/util/List;Lk3/a;)V */
    public static void k(Object self, Object arg1, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.r0.Adaptation_N88.g;
                    i1 = ((api.java.util.List) arg1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Removing ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " problematic time periods";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).info(o1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "statistics_temp_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(l1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                case 3:
                    try {
                        o2 = "BEGIN TRANSACTION";
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(o2);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "ALTER TABLE statistics RENAME TO ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(o2);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "CREATE TABLE statistics AS SELECT * FROM ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o3 = " WHERE 0=1";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(o2);
                        o4 = " AND ";
                        o9 = api.r0.Adaptation_N88$d.e;
                        i10 = 30;
                        i11 = 0;
                        o11 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        o3 = arg1;
                        arg1 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "INSERT INTO statistics SELECT * FROM ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o3 = " WHERE ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(arg1);
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        o2 = "DROP TABLE IF EXISTS ";
                        ((api.java.lang.StringBuilder) arg1).append(o2);
                        ((api.java.lang.StringBuilder) arg1).append(o1);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(arg1);
                        arg1 = "COMMIT";
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(arg1);
                        arg1 = "Successfully removed invalid time periods";
                        ((api.F2.Logger) o0).info(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    o0 = api.r0.Adaptation_N88.g;
                    o2 = ((api.java.lang.Throwable) arg1).getMessage();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to remove invalid data: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o0).error(o2, arg1);
                    arg1 = "ROLLBACK";
                    ((api.k3.DatabaseAdapter) dbAdapter).F0(arg1);
                    ((api.r0.Adaptation_N88) self).l(o1, dbAdapter);
                case 6:
                    return;
            }
        }
    }

    /** l(Ljava/lang/String;Lk3/a;)V */
    public static void l(Object self, Object tempTableName, Object dbAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.r0.Adaptation_N88$e.$allocate();
                        ((api.r0.Adaptation_N88$e) o0).$init(dbAdapter);
                        o1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(tempTableName);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                        i1 = ((api.java.lang.Boolean) o1).booleanValue();
                        if (i1 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        tempTableName = api.r0.Adaptation_N88.g;
                        dbAdapter = "Recovery not needed, temp table doesn\'t exist";
                        ((api.F2.Logger) tempTableName).info(dbAdapter);
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        tempTableName = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o1 = "statistics";
                        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = api.r0.Adaptation_N88.g;
                        o1 = "Dropping partially recreated main table";
                        ((api.F2.Logger) o0).info(o1);
                        o0 = api.r1.StatisticsTableInfo.c;
                        ((api.k3.DatabaseAdapter) dbAdapter).G0(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "ALTER TABLE ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(tempTableName);
                        tempTableName = " RENAME TO statistics";
                        ((api.java.lang.StringBuilder) o0).append(tempTableName);
                        tempTableName = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.k3.DatabaseAdapter) dbAdapter).F0(tempTableName);
                        tempTableName = api.r0.Adaptation_N88.g;
                        dbAdapter = "Recovery successful";
                        ((api.F2.Logger) tempTableName).info(dbAdapter);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    dbAdapter = api.r0.Adaptation_N88.g;
                    o0 = ((api.java.lang.Throwable) tempTableName).getMessage();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Recovery failed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) dbAdapter).error(o0, tempTableName);
                case 8:
                    return;
            }
        }
    }
}
