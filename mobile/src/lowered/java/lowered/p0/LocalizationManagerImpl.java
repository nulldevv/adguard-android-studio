package lowered.p0;

/** LocalizationManagerImpl.kt (p0.b) */
public final class LocalizationManagerImpl {
    /** Lp0/b$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** LE1/F; */
    public Object storage;
    /** LF5/f; */
    public Object localization;
    /** LD1/h; */
    public Object links;
    /** LQ3/a; */
    public Object httpClient;
    /** LX3/c; */
    public Object jsonSerializer;
    /** LD1/f; */
    public Object presetFilterLocalizationsSource;
    /** LD1/d; */
    public Object presetDnsFilterLocalizationsSource;
    /** Le7/g; */
    public Object defaultFiltersAndTagsLocalizations;
    /** Le7/g; */
    public Object defaultDnsTagLocalizations;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p0.LocalizationManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p0.LocalizationManagerImpl$a) o0).$init(o1);
        api.p0.LocalizationManagerImpl.l = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.p0.LocalizationManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.p0.LocalizationManagerImpl.m = o0;
        return;
    }

    /** <init>(LE1/F;LF5/f;LD1/h;LQ3/a;LX3/c;LD1/f;LD1/d;)V */
    public static void initialize(Object self, Object storage, Object localization, Object links, Object httpClient, Object jsonSerializer, Object presetFilterLocalizationsSource, Object presetDnsFilterLocalizationsSource) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "presetFilterLocalizationsSource";
        api.kotlin.jvm.internal.Intrinsics.g(presetFilterLocalizationsSource, o0);
        o0 = "presetDnsFilterLocalizationsSource";
        api.kotlin.jvm.internal.Intrinsics.g(presetDnsFilterLocalizationsSource, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p0.LocalizationManagerImpl) self).storage = storage;
        ((api.p0.LocalizationManagerImpl) self).localization = localization;
        ((api.p0.LocalizationManagerImpl) self).links = links;
        ((api.p0.LocalizationManagerImpl) self).httpClient = httpClient;
        ((api.p0.LocalizationManagerImpl) self).jsonSerializer = jsonSerializer;
        ((api.p0.LocalizationManagerImpl) self).presetFilterLocalizationsSource = presetFilterLocalizationsSource;
        ((api.p0.LocalizationManagerImpl) self).presetDnsFilterLocalizationsSource = presetDnsFilterLocalizationsSource;
        storage = api.p0.LocalizationManagerImpl$c.$allocate();
        ((api.p0.LocalizationManagerImpl$c) storage).$init(self);
        storage = api.e7.h.b(storage);
        ((api.p0.LocalizationManagerImpl) self).defaultFiltersAndTagsLocalizations = storage;
        storage = api.p0.LocalizationManagerImpl$b.$allocate();
        ((api.p0.LocalizationManagerImpl$b) storage).$init(self);
        storage = api.e7.h.b(storage);
        ((api.p0.LocalizationManagerImpl) self).defaultDnsTagLocalizations = storage;
        return;
    }

    /** D(Lp0/b;)LD1/f; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.p0.LocalizationManagerImpl) arg1).presetFilterLocalizationsSource;
        return arg1;
    }

    /** z(Lp0/b;)LD1/d; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.p0.LocalizationManagerImpl) arg1).presetDnsFilterLocalizationsSource;
        return arg1;
    }

    /** A5()I */
    public static int getLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.E1.LocalizationSettingsStorage) o0).h3();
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

    /** C7(Lr1/a;)V */
    public static void C7(Object self, Object localizations) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localizations";
        api.kotlin.jvm.internal.Intrinsics.g(localizations, o0);
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        o1 = ((api.r1.FilterLocalizationsJson) localizations).getFilters();
        ((api.E1.LocalizationSettingsStorage) o0).i3(o1);
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        localizations = ((api.r1.FilterLocalizationsJson) localizations).getTags();
        ((api.E1.LocalizationSettingsStorage) o0).Z2(localizations);
        return;
    }

    /** K1(La0/a;)V */
    public static void K1(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.a0.LocalizationSettingsImpExData) params).getFiltersLocalizations();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.MapExtensions.b(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.p0.LocalizationManagerImpl) self).storage;
                    ((api.E1.LocalizationSettingsStorage) o1).f3(o0);
                case 3:
                    params = ((api.a0.LocalizationSettingsImpExData) params).getTagsLocalization();
                    if (params == null) { block = 6; continue; }
                case 4:
                    params = api.x3.MapExtensions.b(params);
                    if (params == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    ((api.E1.LocalizationSettingsStorage) o0).g3(params);
                case 6:
                    return;
            }
        }
    }

    /** N6(I)V */
    public static void setDnsLocalizationUpdateCounter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.LocalizationSettingsStorage) o0).c3(oA1);
        return;
    }

    /** O2()Lr1/a; */
    public static Object getDefaultFiltersAndTagsLocalizations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).defaultFiltersAndTagsLocalizations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.r1.FilterLocalizationsJson.class);
        return o0;
    }

    /** P0(I)Lq1/a; */
    public static Object P0(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.E1.LocalizationSettingsStorage) o0).P0(id);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
                    o0 = ((api.r1.FilterLocalizationsJson) o0).getFilters();
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.LocalizationManagerImpl) self).s6(o0);
                    block = 5; continue;
                case 4:
                    id = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** R0()Ljava/util/Map; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        o0 = ((api.E1.LocalizationSettingsStorage) o0).Y2();
        o1 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o1 = ((api.r1.FilterLocalizationsJson) o1).getFilters();
        o2 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o2 = ((api.r1.FilterLocalizationsJson) o2).getFilters();
        o0 = ((api.p0.LocalizationManagerImpl) self).T9(o0, o1, o2);
        return o0;
    }

    /** S2()I */
    public static int getDnsLocalizationUpdateCounter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.E1.LocalizationSettingsStorage) o0).e3();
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

    /** T9(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map; */
    public static Object T9(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                    o1 = api.e7.Tuples$t.a(o2, o1);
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
                    arg1 = api.f7.L.s(o0);
                    arg1 = api.x3.MapExtensions.b(arg1);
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

    /** U0()Ljava/util/Map; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        o0 = ((api.E1.LocalizationSettingsStorage) o0).a3();
        o1 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o1 = ((api.r1.FilterLocalizationsJson) o1).getFilters();
        o2 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
        o2 = ((api.r1.FilterLocalizationsJson) o2).getTags();
        o0 = ((api.p0.LocalizationManagerImpl) self).T9(o0, o1, o2);
        return o0;
    }

    /** W2(I)Lq1/a; */
    public static Object W2(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.E1.LocalizationSettingsStorage) o0).W2(id);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.LocalizationManagerImpl) self).getDefaultDnsTagLocalizations();
                    o0 = ((api.r1.FilterLocalizationsJson) o0).getTags();
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.LocalizationManagerImpl) self).s6(o0);
                    block = 5; continue;
                case 4:
                    id = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** c2()La0/a; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.a0.LocalizationSettingsImpExData.$allocate();
        o1 = ((api.p0.LocalizationManagerImpl) self).R0();
        o2 = ((api.p0.LocalizationManagerImpl) self).U0();
        ((api.a0.LocalizationSettingsImpExData) o0).$init(o1, o2);
        return o0;
    }

    /** e2()Lr1/a; */
    public static Object getDefaultDnsTagLocalizations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).defaultDnsTagLocalizations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.r1.FilterLocalizationsJson.class);
        return o0;
    }

    /** hb()V */
    public static void hb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p0.LocalizationManagerImpl) self).getDnsLocalizationUpdateCounter();
                    i0 = i0 + 1;
                    ((api.p0.LocalizationManagerImpl) self).setDnsLocalizationUpdateCounter(i0);
                    i0 = ((api.p0.LocalizationManagerImpl) self).getDnsLocalizationUpdateCounter();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p0.LocalizationManagerImpl) self).httpClient;
                    o1 = ((api.p0.LocalizationManagerImpl) self).links;
                    o1 = ((api.D1.Links) o1).d0();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Q3.HttpClient$a.f(o0, o1, o3, i2, o3);
                    o1 = api.r1.FilterLocalizationsJson.j;
                    o2 = ((api.p0.LocalizationManagerImpl) self).jsonSerializer;
                    o0 = api.Q3.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.r1.FilterLocalizationsJson.class);
                    i1 = 0;
                    o1 = null;
                    ((api.p0.LocalizationManagerImpl) self).setDnsLocalizationUpdateCounter(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.p0.LocalizationManagerImpl.m;
                    o2 = "Passing DNS tags localization to storage";
                    ((api.C3.Logger) o1).debug(o2);
                    o1 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.r1.FilterLocalizationsJson) o0).getTags();
                    ((api.E1.LocalizationSettingsStorage) o1).d3(o0);
                case 4:
                    return;
            }
        }
    }

    /** j0(I)Lq1/a; */
    public static Object j0(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).storage;
                    o0 = ((api.E1.LocalizationSettingsStorage) o0).j0(id);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.p0.LocalizationManagerImpl) self).getDefaultFiltersAndTagsLocalizations();
                    o0 = ((api.r1.FilterLocalizationsJson) o0).getTags();
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    o0 = oA1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.p0.LocalizationManagerImpl) self).s6(o0);
                    block = 5; continue;
                case 4:
                    id = 0;
                    oA1 = null;
                case 5:
                    return oA1;
            }
        }
    }

    /** k8()V */
    public static void k8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p0.LocalizationManagerImpl) self).getLocalizationUpdateCounter();
                    i0 = i0 + 1;
                    ((api.p0.LocalizationManagerImpl) self).setLocalizationUpdateCounter(i0);
                    i0 = ((api.p0.LocalizationManagerImpl) self).getLocalizationUpdateCounter();
                    i1 = 10;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p0.LocalizationManagerImpl) self).httpClient;
                    o1 = ((api.p0.LocalizationManagerImpl) self).links;
                    o1 = ((api.D1.Links) o1).x();
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.Q3.HttpClient$a.f(o0, o1, o3, i2, o3);
                    o1 = api.r1.FilterLocalizationsJson.j;
                    o2 = ((api.p0.LocalizationManagerImpl) self).jsonSerializer;
                    o0 = api.Q3.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.r1.FilterLocalizationsJson.class);
                    i1 = 0;
                    o1 = null;
                    ((api.p0.LocalizationManagerImpl) self).setLocalizationUpdateCounter(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.p0.LocalizationManagerImpl.m;
                    o2 = "Passing filters localization to storage";
                    ((api.C3.Logger) o1).debug(o2);
                    ((api.p0.LocalizationManagerImpl) self).C7(o0);
                case 4:
                    return;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.a0.LocalizationSettingsImpExData.class);
        ((api.p0.LocalizationManagerImpl) self).K1(arg1);
        return;
    }

    /** o7(I)V */
    public static void setLocalizationUpdateCounter(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).storage;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.E1.LocalizationSettingsStorage) o0).j3(oA1);
        return;
    }

    /** s6(Ljava/util/Map;)Lq1/a; */
    public static Object s6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p0.LocalizationManagerImpl) self).localization;
                    o0 = ((api.F5.Localization) o0).a();
                    o1 = ((api.F5.LocaleInfo) o0).d();
                    o1 = ((api.java.util.Map) arg1).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.q1.LocalizationInfo.class);
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.F5.LocaleInfo) o0).c();
                    o1 = ((api.java.util.Map) arg1).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.q1.LocalizationInfo.class);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.F5.LocaleInfo) o0).a();
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.q1.LocalizationInfo.class);
                case 3:
                    return o1;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p0.LocalizationManagerImpl) self).c2();
        return o0;
    }
}
