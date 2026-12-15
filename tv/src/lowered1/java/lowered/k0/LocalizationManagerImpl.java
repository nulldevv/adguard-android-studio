package lowered.k0;

/** LocalizationManagerImpl.kt (k0.b) */
public final class LocalizationManagerImpl {
    /** Lk0/b$a; */
    public static Object l;
    /** LF2/n; */
    public static Object m;
    /** Lt1/F; */
    public Object storage;
    /** LB4/f; */
    public Object localization;
    /** Ls1/h; */
    public Object links;
    /** LT2/a; */
    public Object httpClient;
    /** La3/c; */
    public Object jsonSerializer;
    /** Ls1/f; */
    public Object presetFilterLocalizationsSource;
    /** Ls1/d; */
    public Object presetDnsFilterLocalizationsSource;
    /** Lm6/g; */
    public Object defaultFiltersAndTagsLocalizations;
    /** Lm6/g; */
    public Object defaultDnsTagLocalizations;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.LocalizationManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.LocalizationManagerImpl$a) o0).$init(o1);
        api.k0.LocalizationManagerImpl.l = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.k0.LocalizationManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.k0.LocalizationManagerImpl.m = o0;
        return;
    }

    /** <init>(Lt1/F;LB4/f;Ls1/h;LT2/a;La3/c;Ls1/f;Ls1/d;)V */
    public static void initialize(Object self, Object storage, Object localization, Object links, Object httpClient, Object jsonSerializer, Object presetFilterLocalizationsSource, Object presetDnsFilterLocalizationsSource) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        o0 = "presetFilterLocalizationsSource";
        api.kotlin.jvm.internal.Intrinsics.f(presetFilterLocalizationsSource, o0);
        o0 = "presetDnsFilterLocalizationsSource";
        api.kotlin.jvm.internal.Intrinsics.f(presetDnsFilterLocalizationsSource, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k0.LocalizationManagerImpl) self).storage = storage;
        ((api.k0.LocalizationManagerImpl) self).localization = localization;
        ((api.k0.LocalizationManagerImpl) self).links = links;
        ((api.k0.LocalizationManagerImpl) self).httpClient = httpClient;
        ((api.k0.LocalizationManagerImpl) self).jsonSerializer = jsonSerializer;
        ((api.k0.LocalizationManagerImpl) self).presetFilterLocalizationsSource = presetFilterLocalizationsSource;
        ((api.k0.LocalizationManagerImpl) self).presetDnsFilterLocalizationsSource = presetDnsFilterLocalizationsSource;
        storage = api.k0.LocalizationManagerImpl$c.$allocate();
        ((api.k0.LocalizationManagerImpl$c) storage).$init(self);
        storage = api.m6.h.a(storage);
        ((api.k0.LocalizationManagerImpl) self).defaultFiltersAndTagsLocalizations = storage;
        storage = api.k0.LocalizationManagerImpl$b.$allocate();
        ((api.k0.LocalizationManagerImpl$b) storage).$init(self);
        storage = api.m6.h.a(storage);
        ((api.k0.LocalizationManagerImpl) self).defaultDnsTagLocalizations = storage;
        return;
    }

    /** O0(Lk0/b;)Ls1/f; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.k0.LocalizationManagerImpl) arg1).presetFilterLocalizationsSource;
        return arg1;
    }

    /** z0(Lk0/b;)Ls1/d; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.k0.LocalizationManagerImpl) arg1).presetDnsFilterLocalizationsSource;
        return arg1;
    }

    /** M1()V */
    public static void M1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k0.LocalizationManagerImpl) self).getDnsLocalizationUpdateCounter();
                    i0 = i0 + 1;
                    ((api.k0.LocalizationManagerImpl) self).setDnsLocalizationUpdateCounter(i0);
                    i0 = ((api.k0.LocalizationManagerImpl) self).getDnsLocalizationUpdateCounter();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.k0.LocalizationManagerImpl) self).httpClient;
                    o1 = ((api.k0.LocalizationManagerImpl) self).links;
                    o1 = ((api.s1.Links) o1).G();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.T2.HttpClient$a.f(o0, o1, o3, i2, o3);
                    o1 = api.j1.FilterLocalizationsJson.j;
                    o2 = ((api.k0.LocalizationManagerImpl) self).jsonSerializer;
                    o0 = api.T2.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.j1.FilterLocalizationsJson.class);
                    i1 = 0;
                    o1 = null;
                    ((api.k0.LocalizationManagerImpl) self).setDnsLocalizationUpdateCounter(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.k0.LocalizationManagerImpl.m;
                    o2 = "Passing DNS tags localization to storage";
                    ((api.F2.Logger) o1).debug(o2);
                    o1 = ((api.k0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.j1.FilterLocalizationsJson) o0).getTags();
                    ((api.t1.LocalizationSettingsStorage) o1).e(o0);
                case 4:
                    return;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).T1();
        return o0;
    }

    /** R1()Ljava/util/Map; */
    public static Object R1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        o0 = ((api.t1.LocalizationSettingsStorage) o0).a();
        o1 = ((api.k0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o1 = ((api.j1.FilterLocalizationsJson) o1).getFilters();
        o2 = ((api.k0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o2 = ((api.j1.FilterLocalizationsJson) o2).getFilters();
        o0 = ((api.k0.LocalizationManagerImpl) self).a2(o0, o1, o2);
        return o0;
    }

    /** S1()Ljava/util/Map; */
    public static Object S1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        o0 = ((api.t1.LocalizationSettingsStorage) o0).c();
        o1 = ((api.k0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o1 = ((api.j1.FilterLocalizationsJson) o1).getFilters();
        o2 = ((api.k0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o2 = ((api.j1.FilterLocalizationsJson) o2).getTags();
        o0 = ((api.k0.LocalizationManagerImpl) self).a2(o0, o1, o2);
        return o0;
    }

    /** T1()LW/a; */
    public static Object T1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W.LocalizationSettingsImpExData.$allocate();
        o1 = ((api.k0.LocalizationManagerImpl) self).R1();
        o2 = ((api.k0.LocalizationManagerImpl) self).S1();
        ((api.W.LocalizationSettingsImpExData) o0).$init(o1, o2);
        return o0;
    }

    /** U1()Lj1/a; */
    public static Object getDefaultFiltersAndTagsLocalizations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).defaultFiltersAndTagsLocalizations;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.j1.FilterLocalizationsJson.class);
        return o0;
    }

    /** V1()I */
    public static int getDnsLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.t1.LocalizationSettingsStorage) o0).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** W1()I */
    public static int getLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.t1.LocalizationSettingsStorage) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** X1(I)V */
    public static void setDnsLocalizationUpdateCounter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.t1.LocalizationSettingsStorage) o0).d(oA1);
        return;
    }

    /** Y1(I)V */
    public static void setLocalizationUpdateCounter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.t1.LocalizationSettingsStorage) o0).i(oA1);
        return;
    }

    /** Z1(Lj1/a;)V */
    public static void Z1(Object self, Object localizations) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localizations";
        api.kotlin.jvm.internal.Intrinsics.f(localizations, o0);
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        o1 = ((api.j1.FilterLocalizationsJson) localizations).getFilters();
        ((api.t1.LocalizationSettingsStorage) o0).h(o1);
        o0 = ((api.k0.LocalizationManagerImpl) self).storage;
        localizations = ((api.j1.FilterLocalizationsJson) localizations).getTags();
        ((api.t1.LocalizationSettingsStorage) o0).b(localizations);
        return;
    }

    /** a2(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map; */
    public static Object a2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.Integer.valueOf(i2);
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = api.m6.Tuples$t.a(o2, o1);
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (o1 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 9:
                    arg1 = api.n6.L.s(o0);
                    arg1 = api.A2.MapExtensions.b(arg1);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg3 = arg1;
                case 12:
                    return arg3;
            }
        }
    }

    /** q1()V */
    public static void q1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k0.LocalizationManagerImpl) self).getLocalizationUpdateCounter();
                    i0 = i0 + 1;
                    ((api.k0.LocalizationManagerImpl) self).setLocalizationUpdateCounter(i0);
                    i0 = ((api.k0.LocalizationManagerImpl) self).getLocalizationUpdateCounter();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.k0.LocalizationManagerImpl) self).httpClient;
                    o1 = ((api.k0.LocalizationManagerImpl) self).links;
                    o1 = ((api.s1.Links) o1).m();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.T2.HttpClient$a.f(o0, o1, o3, i2, o3);
                    o1 = api.j1.FilterLocalizationsJson.j;
                    o2 = ((api.k0.LocalizationManagerImpl) self).jsonSerializer;
                    o0 = api.T2.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.j1.FilterLocalizationsJson.class);
                    i1 = 0;
                    o1 = null;
                    ((api.k0.LocalizationManagerImpl) self).setLocalizationUpdateCounter(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.k0.LocalizationManagerImpl.m;
                    o2 = "Passing filters localization to storage";
                    ((api.F2.Logger) o1).debug(o2);
                    ((api.k0.LocalizationManagerImpl) self).Z1(o0);
                case 4:
                    return;
            }
        }
    }
}
