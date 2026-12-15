package lowered.A1;

/** FilteringLogStorageImpl.kt (A1.d) */
public final class FilteringLogStorageImpl {
    /** Lo4/b; */
    public Object prefsAdapter;
    /** Lh4/a; */
    public Object dbAdapter;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Ljava/util/Set; */
    public Object filterRequestsTypes;
    /** Ljava/util/Set; */
    public Object filterRequestsOrigins;
    /** Ljava/util/Set; */
    public Object filterEventTypes;
    /** Ljava/util/Set; */
    public Object filterResourceTypes;
    /** Ljava/util/Set; */
    public Object filterApps;
    /** Ljava/util/Set; */
    public Object filterCompanies;
    /** Ljava/lang/Boolean; */
    public Object showUniqueUrlsOnly;

    /** <init>(Lo4/b;Lh4/a;LX3/c;)V */
    public static void initialize(Object self, Object prefsAdapter, Object dbAdapter, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(prefsAdapter, o0);
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(dbAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A1.FilteringLogStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.A1.FilteringLogStorageImpl) self).dbAdapter = dbAdapter;
        ((api.A1.FilteringLogStorageImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(LA1/d;)LX3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A1.FilteringLogStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** D(Ljava/util/Set;)V */
    public static void setFilterApps(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterApps;
        o2 = api.A1.FilteringLogStorageImpl$b.$allocate();
        ((api.A1.FilteringLogStorageImpl$b) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** K1()Ljava/util/Set; */
    public static Object getFilterCompanies(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterCompanies;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterCompanies;
        o3 = api.A1.FilteringLogStorageImpl$c.$allocate();
        ((api.A1.FilteringLogStorageImpl$c) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** L1()V */
    public static void L1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).dbAdapter;
        o1 = api.C1.FilteringLogTableInfo.c;
        o2 = "DELETE FROM filtering_log";
        ((api.h4.DatabaseAdapter) o0).u0(o1, o2);
        return;
    }

    /** O2(Ljava/util/Set;)V */
    public static void setFilterEventTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterEventTypes;
        o2 = api.A1.FilteringLogStorageImpl$f.$allocate();
        ((api.A1.FilteringLogStorageImpl$f) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** R0()Ljava/util/Set; */
    public static Object getFilterResourceTypes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterResourceTypes;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterResourceTypes;
        o3 = api.A1.FilteringLogStorageImpl$k.$allocate();
        ((api.A1.FilteringLogStorageImpl$k) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** S2()Ljava/util/Set; */
    public static Object getFilterEventTypes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterEventTypes;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterEventTypes;
        o3 = api.A1.FilteringLogStorageImpl$e.$allocate();
        ((api.A1.FilteringLogStorageImpl$e) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** T2()Ljava/util/Set; */
    public static Object getFilterRequestsOrigins(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterRequestsOrigins;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterRequestsOrigins;
        o3 = api.A1.FilteringLogStorageImpl$g.$allocate();
        ((api.A1.FilteringLogStorageImpl$g) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** U0()Ljava/util/Set; */
    public static Object getFilterApps(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterApps;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterApps;
        o3 = api.A1.FilteringLogStorageImpl$a.$allocate();
        ((api.A1.FilteringLogStorageImpl$a) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** U2(Ljava/lang/Boolean;)V */
    public static void setShowUniqueUrlsOnly(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.ShowUniqueUrlsOnly;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** V2(Ljava/util/List;)V */
    public static void V2(Object self, Object ids) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ids";
                    api.kotlin.jvm.internal.Intrinsics.g(ids, o0);
                    i0 = ((api.java.util.List) ids).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 500;
                    ids = api.f7.q.a0(ids, i0);
                    ids = ((api.java.lang.Iterable) ids).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) ids).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) ids).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = ((api.A1.FilteringLogStorageImpl) self).dbAdapter;
                    o2 = api.C1.FilteringLogTableInfo.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DELETE FROM filtering_log WHERE id IN (";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.h4.DatabaseAdapter) o1).u0(o2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** W2()Ljava/util/Set; */
    public static Object getFilterRequestsTypes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterRequestsTypes;
        o2 = ((api.A1.FilteringLogStorageImpl) self).filterRequestsTypes;
        o3 = api.A1.FilteringLogStorageImpl$i.$allocate();
        ((api.A1.FilteringLogStorageImpl$i) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** X2(II)Ljava/util/List; */
    public static Object X2(Object self, int limit, int offset) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT * FROM filtering_log LIMIT ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(limit);
                    oA1 = " OFFSET ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(offset);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    o0 = ((api.A1.FilteringLogStorageImpl) self).dbAdapter;
                    o1 = api.C1.FilteringLogTableInfo.c;
                    oA1 = ((api.h4.DatabaseAdapter) o0).A(o1, oA1);
                    oA1 = ((api.e4.StorageValue) oA1).a();
                    oA1 = bridge.Runtime.cast(oA1, api.h4.RowIterator.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.f7.q.m();
                    return oA1;
                case 2:
                    try {
                        o0 = ((api.java.lang.Iterable) oA1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.h4.Row.class);
                        o2 = "event";
                        o2 = ((api.h4.Row) o1).d(o2);
                        if (o2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o3 = "id";
                        o1 = ((api.h4.Row) o1).a(o3);
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        l3 = ((api.java.lang.Long) o1).longValue();
                        o1 = api.B1.PersistentFilteringLogData.$allocate();
                        ((api.B1.PersistentFilteringLogData) o1).$init(o2);
                        ((api.B1.PersistentFilteringLogData) o1).c(l3);
                        ((api.java.util.List) oA2).add(o1);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        oA2 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    i0 = 0;
                    o0 = null;
                    api.r7.AutoCloseableJVM.a(oA1, o0);
                    return oA2;
                case 11:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o0 = caughtError;
                    api.r7.AutoCloseableJVM.a(oA1, oA2);
                    throw (Throwable) o0;
            }
        }
    }

    /** Y2(Ljava/util/List;)V */
    public static void Y2(Object self, Object list) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(list, o0);
                    o0 = api.C1.FilteringLogTableInfo.c;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(list, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    list = ((api.java.lang.Iterable) list).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) list).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) list).next();
                    o2 = bridge.Runtime.cast(o2, api.B1.PersistentFilteringLogData.class);
                    o3 = api.i4.ColumnValue$c.$allocate();
                    l4 = ((api.B1.PersistentFilteringLogData) o2).b();
                    ((api.i4.ColumnValue$c) o3).$init(l4);
                    o4 = "id";
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    o4 = api.i4.ColumnValue$e.$allocate();
                    o2 = ((api.B1.PersistentFilteringLogData) o2).a();
                    ((api.i4.ColumnValue$e) o4).$init(o2);
                    o2 = "event";
                    o2 = api.e7.Tuples$t.a(o2, o4);
                    o2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o3, (api.e7.Tuples$n) o2};
                    o2 = api.f7.L.k(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    list = api.f7.q.b1(o1);
                    o1 = api.k4.UpsertQuery.$allocate();
                    ((api.k4.UpsertQuery) o1).$init(o0, list);
                    list = ((api.A1.FilteringLogStorageImpl) self).dbAdapter;
                    ((api.h4.DatabaseAdapter) list).N0(o1);
                    return;
            }
        }
    }

    /** Z2(Ljava/util/Set;)V */
    public static void setFilterRequestsOrigins(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterRequestsOrigins;
        o2 = api.A1.FilteringLogStorageImpl$h.$allocate();
        ((api.A1.FilteringLogStorageImpl$h) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** a3(Ljava/util/Set;)V */
    public static void setFilterRequestsTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterRequestsTypes;
        o2 = api.A1.FilteringLogStorageImpl$j.$allocate();
        ((api.A1.FilteringLogStorageImpl$j) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** c2(Ljava/util/Set;)V */
    public static void setFilterCompanies(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterCompanies;
        o2 = api.A1.FilteringLogStorageImpl$d.$allocate();
        ((api.A1.FilteringLogStorageImpl$d) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** e2(Ljava/util/Set;)V */
    public static void setFilterResourceTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterResourceTypes;
        o2 = api.A1.FilteringLogStorageImpl$l.$allocate();
        ((api.A1.FilteringLogStorageImpl$l) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** z()Ljava/lang/Boolean; */
    public static Object getShowUniqueUrlsOnly(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.A1.FilteringLogStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.ShowUniqueUrlsOnly;
        o2 = ((api.A1.FilteringLogStorageImpl) self).showUniqueUrlsOnly;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }
}
