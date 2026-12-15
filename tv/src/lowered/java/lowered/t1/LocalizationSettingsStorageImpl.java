package lowered.t1;

/** LocalizationSettingsStorageImpl.kt (t1.I) */
public final class LocalizationSettingsStorageImpl {
    /** Lt1/I$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** Lr3/b; */
    public Object prefsAdapter;
    /** La3/c; */
    public Object jsonSerializer;
    /** Ljava/util/HashMap; */
    public Object prefsLocalizationsCache;
    /** Ljava/lang/Object; */
    public Object filtersSynchronizer;
    /** Ljava/lang/Object; */
    public Object tagsSynchronizer;
    /** Ljava/lang/Integer; */
    public Object localizationUpdateCounter;
    /** Ljava/lang/Integer; */
    public Object dnsLocalizationUpdateCounter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.LocalizationSettingsStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.LocalizationSettingsStorageImpl$a) o0).$init(o1);
        api.t1.LocalizationSettingsStorageImpl.h = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t1.LocalizationSettingsStorage.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t1.LocalizationSettingsStorageImpl.i = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;)V */
    public static void initialize(Object self, Object prefsAdapter, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(prefsAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.t1.LocalizationSettingsStorageImpl) self).jsonSerializer = jsonSerializer;
        prefsAdapter = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) prefsAdapter).$init();
        ((api.t1.LocalizationSettingsStorageImpl) self).prefsLocalizationsCache = prefsAdapter;
        prefsAdapter = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) prefsAdapter).$init();
        ((api.t1.LocalizationSettingsStorageImpl) self).filtersSynchronizer = prefsAdapter;
        prefsAdapter = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) prefsAdapter).$init();
        ((api.t1.LocalizationSettingsStorageImpl) self).tagsSynchronizer = prefsAdapter;
        return;
    }

    /** j(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.t1.LocalizationSettingsStorageImpl.r(arg1, arg2, arg3);
        return;
    }

    /** k(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.t1.LocalizationSettingsStorageImpl.s(arg1, arg2, arg3);
        return;
    }

    /** l(Lt1/I;)La3/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.t1.LocalizationSettingsStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** m(Lt1/I;)Lr3/b; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.t1.LocalizationSettingsStorageImpl) arg1).prefsAdapter;
        return arg1;
    }

    /** n(Lt1/I;)Ljava/util/HashMap; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.t1.LocalizationSettingsStorageImpl) arg1).prefsLocalizationsCache;
        return arg1;
    }

    /** r(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** s(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void s(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).filtersSynchronizer;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.LocalizationSettingsStorageImpl) self).p();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.n6.q.x(o1, i3);
                        i3 = api.n6.L.d(i3);
                        i4 = 16;
                        i3 = api.H6.l.c(i3, i4);
                        ((api.java.util.LinkedHashMap) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        o4 = ((api.t1.LocalizationSettingsStorageImpl) self).o(i4);
                        ((api.java.util.Map) o2).put(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** b(Ljava/util/Map;)V */
    public static void b(Object self, Object newLocalizations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.Intrinsics.f(newLocalizations, o0);
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).tagsSynchronizer;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.t1.LocalizationSettingsStorageImpl$e.$allocate();
                        ((api.t1.LocalizationSettingsStorageImpl$e) o1).$init(self);
                        o2 = api.t1.H.$allocate();
                        ((api.t1.H) o2).$init(o1);
                        ((api.java.util.Map) newLocalizations).forEach(o2);
                        newLocalizations = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    newLocalizations = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) newLocalizations;
            }
        }
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).tagsSynchronizer;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.t1.LocalizationSettingsStorageImpl) self).q();
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        i3 = 10;
                        i3 = api.n6.q.x(o1, i3);
                        i3 = api.n6.L.d(i3);
                        i4 = 16;
                        i3 = api.H6.l.c(i3, i4);
                        ((api.java.util.LinkedHashMap) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        o4 = ((api.t1.LocalizationSettingsStorageImpl) self).o(i4);
                        ((api.java.util.Map) o2).put(o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** d(Ljava/lang/Integer;)V */
    public static void setDnsLocalizationUpdateCounter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsLocalizationUpdateCounter;
        ((api.r3.PreferencesAdapter) o0).n(o1, arg1);
        return;
    }

    /** e(Ljava/util/Map;)V */
    public static void e(Object self, Object newLocalizations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.Intrinsics.f(newLocalizations, o0);
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).tagsSynchronizer;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.t1.LocalizationSettingsStorageImpl$c.$allocate();
                        ((api.t1.LocalizationSettingsStorageImpl$c) o1).$init(self);
                        o2 = api.t1.G.$allocate();
                        ((api.t1.G) o2).$init(o1);
                        ((api.java.util.Map) newLocalizations).forEach(o2);
                        newLocalizations = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    newLocalizations = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) newLocalizations;
            }
        }
    }

    /** f()Ljava/lang/Integer; */
    public static Object getDnsLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsLocalizationUpdateCounter;
        o2 = ((api.t1.LocalizationSettingsStorageImpl) self).dnsLocalizationUpdateCounter;
        o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LocalizationUpdateCounter;
        o2 = ((api.t1.LocalizationSettingsStorageImpl) self).localizationUpdateCounter;
        o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
        return o0;
    }

    /** h(Ljava/util/Map;)V */
    public static void h(Object self, Object newLocalizations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newLocalizations";
                    api.kotlin.jvm.internal.Intrinsics.f(newLocalizations, o0);
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).filtersSynchronizer;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        newLocalizations = ((api.java.util.Map) newLocalizations).entrySet();
                        newLocalizations = ((api.java.util.Set) newLocalizations).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) newLocalizations).hasNext();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) newLocalizations).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                        i2 = ((api.java.lang.Number) o2).intValue();
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                        o3 = api.java.util.LinkedHashMap.$allocate();
                        i4 = ((api.java.util.Map) o1).size();
                        i4 = api.n6.L.d(i4);
                        ((api.java.util.LinkedHashMap) o3).$init(i4);
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                        o5 = ((api.java.util.Map$Entry) o5).getKey();
                        o6 = o5;
                        o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                        o7 = "_";
                        o8 = "-";
                        i10 = 4;
                        i11 = 0;
                        o11 = null;
                        i9 = 0;
                        o9 = null;
                        o5 = api.V7.o.E(o6, o7, o8, i9, i10, o11);
                        o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o4).getValue();
                        ((api.java.util.Map) o3).put(o5, o4);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        newLocalizations = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.o1.LocalizationsStorageKey$h.$allocate();
                        ((api.o1.LocalizationsStorageKey$h) o1).$init(i2);
                        o2 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
                        o4 = api.t1.LocalizationSettingsStorageImpl$d.$allocate();
                        ((api.t1.LocalizationSettingsStorageImpl$d) o4).$init(self);
                        ((api.r3.PreferencesAdapter) o2).s(o1, o3, o4);
                        o2 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsLocalizationsCache;
                        o1 = ((api.o1.LocalizationsStorageKey$h) o1).getValue();
                        ((api.java.util.Map) o2).put(o1, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        newLocalizations = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) newLocalizations;
            }
        }
    }

    /** i(Ljava/lang/Integer;)V */
    public static void setLocalizationUpdateCounter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.LocalizationUpdateCounter;
        ((api.r3.PreferencesAdapter) o0).n(o1, arg1);
        return;
    }

    /** o(I)Ljava/util/Map; */
    public static Object o(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o1.LocalizationsStorageKey$h.$allocate();
                    ((api.o1.LocalizationsStorageKey$h) o0).$init(id);
                    oA1 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
                    o1 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsLocalizationsCache;
                    o2 = ((api.o1.LocalizationsStorageKey$h) o0).getValue();
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o2 = api.t1.LocalizationSettingsStorageImpl$b.$allocate();
                    ((api.t1.LocalizationSettingsStorageImpl$b) o2).$init(self);
                    oA1 = ((api.r3.PreferencesAdapter) oA1).o(o0, o1, o2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.util.Map.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsLocalizationsCache;
                    o0 = ((api.o1.LocalizationsStorageKey$h) o0).getValue();
                    ((api.java.util.Map) o1).put(o0, oA1);
                    block = 3; continue;
                case 2:
                    id = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** p()Ljava/util/List; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
                    o0 = ((api.r3.PreferencesAdapter) o0).l();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 2;
                    o4 = "filter_";
                    i5 = 0;
                    o5 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.h3.StorageKey.class);
                    o6 = ((api.h3.StorageKey) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.V7.o.K(o6, o4, i7, i3, o5);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h3.StorageKey.class);
                    o2 = ((api.h3.StorageKey) o2).getValue();
                    o2 = api.V7.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.V7.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** q()Ljava/util/List; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.LocalizationSettingsStorageImpl) self).prefsAdapter;
                    o0 = ((api.r3.PreferencesAdapter) o0).l();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 2;
                    o4 = "tag_";
                    i5 = 0;
                    o5 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.h3.StorageKey.class);
                    o6 = ((api.h3.StorageKey) o6).getValue();
                    i7 = 0;
                    o7 = null;
                    i3 = api.V7.o.K(o6, o4, i7, i3, o5);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h3.StorageKey.class);
                    o2 = ((api.h3.StorageKey) o2).getValue();
                    o2 = api.V7.o.Q0(o2, o4, o5, i3, o5);
                    o2 = api.V7.o.m(o2);
                    if (o2 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 8:
                    return o0;
            }
        }
    }
}
