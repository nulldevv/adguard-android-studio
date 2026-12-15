package lowered.k0;

/** TimelineTerminal_N87.kt (k0.e) */
public final class TimelineTerminal_N87 {
    /** Lk0/e$a; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object context;
    /** Ll4/c; */
    public Object fsAdapter;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** LX3/a; */
    public Object filtersI18DtoAdapter;
    /** LX3/a; */
    public Object filtersTagI18DtoAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.TimelineTerminal_N87$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.TimelineTerminal_N87$a) o0).$init(o1);
        api.k0.TimelineTerminal_N87.o = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.k0.TimelineTerminal_N87.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.k0.TimelineTerminal_N87.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object fsAdapter, Object zipperFactory, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(zipperFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.F1.TimelinePoints$k.$allocate();
        ((api.F1.TimelinePoints$k) o0).$init();
        zipperFactory = ((api.r4.AndroidZipperFactory) zipperFactory).a(fsAdapter);
        i1 = 87;
        ((api.k0.TimelineZipTerminal) self).$init(i1, o0, zipperFactory);
        ((api.k0.TimelineTerminal_N87) self).context = context;
        ((api.k0.TimelineTerminal_N87) self).fsAdapter = fsAdapter;
        ((api.k0.TimelineTerminal_N87) self).jsonSerializer = jsonSerializer;
        ((api.k0.TimelineTerminal_N87) self).threading = threading;
        context = api.b4.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.k0.TimelineTerminal_N87$c.e;
        ((api.b4.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.k0.TimelineTerminal_N87) self).filtersI18DtoAdapter = context;
        context = api.b4.ObjectValueMapDeserializers$a.$allocate();
        fsAdapter = api.k0.TimelineTerminal_N87$d.e;
        ((api.b4.ObjectValueMapDeserializers$a) context).$init(fsAdapter);
        ((api.k0.TimelineTerminal_N87) self).filtersTagI18DtoAdapter = context;
        return;
    }

    /** A(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).s0(arg2, arg3, arg4);
        return iA0;
    }

    /** A0(Ljava/util/List;)LX3/b; */
    public static Object A0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k0.TimelineTerminal_N87$U.$allocate();
        ((api.k0.TimelineTerminal_N87$U) o0).$init(arg1);
        return o0;
    }

    /** B(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).v0(arg2, arg3, arg4);
        return iA0;
    }

    /** C(Lk0/e;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int C(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).w0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** D(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).z0(arg2, arg3, arg4);
        return iA0;
    }

    /** T(Ln4/g;Ll4/c;Lo4/b;Ljava/lang/String;)V */
    public static void T(Object self, Object adapterFactory, Object storageFsAdapter, Object basePrefsAdapter, Object json) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k0.TimelineTerminal_N87) self).jsonSerializer;
        o1 = api.k0.TimelineTerminal_N87$f.$allocate();
        ((api.k0.TimelineTerminal_N87$f) o1).$init(self, basePrefsAdapter, adapterFactory, storageFsAdapter);
        ((api.X3.JsonSerializer) o0).a(json, o1);
        return;
    }

    /** U(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int U(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AutomationEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "automation_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 5; continue;
                case 2:
                    o0 = "AutomationPinCode";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "automation_pin_code";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, o0, name);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** V(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z */
    public static int V(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).m(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** W(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int W(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ShownNotificationUniqueIds";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = api.k0.TimelineTerminal_N87$g.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 4; continue; }
                case 2:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 4; continue; }
                case 3:
                    name = api.f7.q.d1(name);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    name = null;
                case 5:
                    view = "shown_app_conflict_notifications";
                    iA1 = ((api.k0.TimelineTerminal_N87) self).u0(basePrefsAdapter, view, name);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** X(Lo4/b;Ll4/c;Ljava/util/List;)V */
    public static void X(Object self, Object basePrefsAdapter, Object storageFsAdapter, Object dnsFiltersJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) dnsFiltersJsonDto).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 15; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.L1.DnsFilterJsonDto_N93_3707ec4543.class);
                    o7 = ((api.L1.DnsFilterJsonDto_N93_3707ec4543) o6).a();
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    o20 = o5;
                    block = 14; continue;
                case 4:
                    i19 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    i10 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getDisplayOrder();
                    o11 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getName();
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o12 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getDescription();
                    o13 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getVersion();
                    o8 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getGroup();
                    if (o8 != null) { block = 8; continue; }
                case 7:
                    o8 = api.L1.FilterGroup_N93_3707ec4543.Custom;
                case 8:
                    o14 = o8;
                    o15 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getSubscriptionUrl();
                    o16 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getHomepage();
                    o17 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getTags();
                    o18 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getLastTimeDownloaded();
                    o9 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getEnabled();
                    if (o9 == null) { block = 3; continue; }
                case 9:
                    o7 = ((api.L1.DnsFilterMetaJsonDto_N93_3707ec4543) o7).getRulesCount();
                    if (o7 == null) { block = 11; continue; }
                case 10:
                    i7 = ((api.java.lang.Integer) o7).intValue();
                    block = 12; continue;
                case 11:
                    i7 = 0;
                    o7 = null;
                case 12:
                    o8 = api.L1.Filter_N93_3707ec4543.$allocate();
                    dnsFiltersJsonDto = o8;
                    o20 = o5;
                    o5 = o9;
                    i9 = i19;
                    ((api.L1.Filter_N93_3707ec4543) o8).$init(i9, i10, o11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.java.util.ArrayList) o2).add(o8);
                    o8 = api.L1.DnsFilterMeta_N93_3707ec4543.$allocate();
                    o9 = api.java.lang.Integer.valueOf(i19);
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.L1.DnsFilterMeta_N93_3707ec4543) o8).$init(o9, o5, o7);
                    ((api.java.util.ArrayList) o3).add(o8);
                    o5 = ((api.L1.DnsFilterJsonDto_N93_3707ec4543) o6).b();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    o6 = api.java.lang.Integer.valueOf(i19);
                    ((api.java.util.Map) o4).put(o6, o5);
                case 14:
                    o5 = o20;
                    block = 1; continue;
                case 15:
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 16:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    ((api.java.lang.Number) o6).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = storageFsAdapter;
                    ((api.k0.TimelineTerminal_N87) o0).Z(o6, o5);
                    block = 16; continue;
                case 18:
                    o2 = api.f7.q.Z0(o2);
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i4 = 0;
                    o4 = null;
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    o5 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o5).$init(o2);
                    block = 21; continue;
                case 20:
                    o5 = o4;
                case 21:
                    o2 = "dns_filters_list";
                    ((api.k0.TimelineTerminal_N87) o0).j0(o1, o2, o5);
                    o2 = api.f7.q.Z0(o3);
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 23; continue; }
                case 22:
                    o4 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o4).$init(o2);
                case 23:
                    o2 = "dns_filters_meta";
                    ((api.k0.TimelineTerminal_N87) o0).j0(o1, o2, o4);
                    return;
            }
        }
    }

    /** Y(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int Y(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    o1 = "selected_dns_server_id";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    switch (i0) {
                        case -1950346284: block = 153; continue;
                        case -1833960146: block = 150; continue;
                        case -1696832019: block = 143; continue;
                        case -1411029174: block = 135; continue;
                        case -1204975513: block = 132; continue;
                        case -1135967391: block = 129; continue;
                        case -1102267548: block = 126; continue;
                        case -966908437: block = 123; continue;
                        case -966908435: block = 120; continue;
                        case -900058323: block = 112; continue;
                        case -725490054: block = 109; continue;
                        case -697922671: block = 105; continue;
                        case -578398954: block = 97; continue;
                        case -569887324: block = 90; continue;
                        case -494443329: block = 85; continue;
                        case -399191859: block = 82; continue;
                        case -79086618: block = 79; continue;
                        case 122916850: block = 76; continue;
                        case 204817305: block = 73; continue;
                        case 417669018: block = 70; continue;
                        case 494481701: block = 63; continue;
                        case 541220049: block = 60; continue;
                        case 653609677: block = 52; continue;
                        case 680382554: block = 49; continue;
                        case 844904926: block = 46; continue;
                        case 1045458521: block = 43; continue;
                        case 1197948320: block = 40; continue;
                        case 1405309627: block = 37; continue;
                        case 1504828784: block = 30; continue;
                        case 1531300551: block = 22; continue;
                        case 1811678380: block = 19; continue;
                        case 1861950196: block = 11; continue;
                        case 1935286962: block = 5; continue;
                        case 2135564549: block = 2; continue;
                    }
                case 1:
                    block = 160; continue;
                case 2:
                    storageFsAdapter = "DnsEnableUpstreamsValidation";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 160; continue;
                case 4:
                    storageFsAdapter = "enable_upstreams_validation";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 5:
                    o0 = "DnsFilters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 160; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N87$m.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 160; continue; }
                case 8:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 160; continue; }
                case 9:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 160; continue; }
                case 10:
                    ((api.k0.TimelineTerminal_N87) self).X(basePrefsAdapter, storageFsAdapter, name);
                    i3 = 1;
                    block = 160; continue;
                case 11:
                    storageFsAdapter = "DnsAllUserRules";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 160; continue;
                case 13:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$k.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 17; continue; }
                case 14:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 17; continue; }
                case 15:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    storageFsAdapter = api.f7.q.m();
                case 18:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "dns_user_rules";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 19:
                    storageFsAdapter = "DnsModuleEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    block = 160; continue;
                case 21:
                    storageFsAdapter = "dns_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 22:
                    storageFsAdapter = "DnsDisabledUserRules";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    block = 160; continue;
                case 24:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$l.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 28; continue; }
                case 25:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 28; continue; }
                case 26:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    storageFsAdapter = api.f7.q.m();
                case 29:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "disabled_dns_user_rules";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 30:
                    storageFsAdapter = "FallbackUpstreamsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 32; continue; }
                case 31:
                    block = 160; continue;
                case 32:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 160; continue; }
                case 33:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).J(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 35; continue; }
                case 34:
                    iA1 = ((api.L1.DnsFallbackUpstreamsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 35:
                    if (o2 == null) { block = 160; continue; }
                case 36:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_fallback_upstreams_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 160; continue;
                case 37:
                    storageFsAdapter = "DnsEnableFallbackForNonFallbackDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 39; continue; }
                case 38:
                    block = 160; continue;
                case 39:
                    storageFsAdapter = "enable_fallback_for_non_fallback_domains";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 40:
                    storageFsAdapter = "DnsFilteringEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    block = 160; continue;
                case 42:
                    storageFsAdapter = "dns_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 43:
                    storageFsAdapter = "DnsIgnoreUnavailableProxy";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 45; continue; }
                case 44:
                    block = 160; continue;
                case 45:
                    storageFsAdapter = "dns_ignore_unavailable_outbound_proxy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 46:
                    storageFsAdapter = "SelectedServer";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 48; continue; }
                case 47:
                    block = 160; continue;
                case 48:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$n.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).k(name, storageFsAdapter);
                    storageFsAdapter = bridge.Runtime.cast(storageFsAdapter, api.java.lang.Integer.class);
                    i3 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o1, storageFsAdapter);
                    block = 160; continue;
                case 49:
                    storageFsAdapter = "DnsUserFiltersEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 51; continue; }
                case 50:
                    block = 160; continue;
                case 51:
                    storageFsAdapter = "dns_user_filter_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 52:
                    storageFsAdapter = "FallbackDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 54; continue; }
                case 53:
                    block = 160; continue;
                case 54:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$j.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 58; continue; }
                case 55:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 58; continue; }
                case 56:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 58; continue; }
                case 57:
                    block = 59; continue;
                case 58:
                    storageFsAdapter = api.f7.q.m();
                case 59:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "dns_fallback_domains";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 60:
                    storageFsAdapter = "DnsEnableServfailOnUpstreamsFailure";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 62; continue; }
                case 61:
                    block = 160; continue;
                case 62:
                    storageFsAdapter = "enable_servfail_on_upstreams_failure";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 63:
                    storageFsAdapter = "AdBlockRulesBlockingMode";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 65; continue; }
                case 64:
                    block = 160; continue;
                case 65:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 160; continue; }
                case 66:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).F(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 68; continue; }
                case 67:
                    iA1 = ((api.L1.BlockingMode_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 68:
                    if (o2 == null) { block = 160; continue; }
                case 69:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_ad_blocking_rules_blocking_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 160; continue;
                case 70:
                    storageFsAdapter = "DnsCacheSize";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 72; continue; }
                case 71:
                    block = 160; continue;
                case 72:
                    storageFsAdapter = "dns_cache_size";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).m0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 73:
                    storageFsAdapter = "SelectedServerId";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 75; continue; }
                case 74:
                    block = 160; continue;
                case 75:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).b(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o1, storageFsAdapter);
                    block = 160; continue;
                case 76:
                    storageFsAdapter = "RequestTimeout";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 78; continue; }
                case 77:
                    block = 160; continue;
                case 78:
                    storageFsAdapter = "dns_request_timeout";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).m0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 79:
                    storageFsAdapter = "DnsBlockEch";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 81; continue; }
                case 80:
                    block = 160; continue;
                case 81:
                    storageFsAdapter = "dns_block_ech";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 82:
                    storageFsAdapter = "DnsTryHttp3ForDoH";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 84; continue; }
                case 83:
                    block = 160; continue;
                case 84:
                    storageFsAdapter = "try_http_3_for_doh";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 85:
                    storageFsAdapter = "CustomServers";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 87; continue; }
                case 86:
                    block = 160; continue;
                case 87:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$o.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 160; continue; }
                case 88:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 160; continue; }
                case 89:
                    name = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) name).$init(storageFsAdapter);
                    storageFsAdapter = "dns_custom_servers";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 90:
                    storageFsAdapter = "HostsRulesBlockingMode";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 92; continue; }
                case 91:
                    block = 160; continue;
                case 92:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 160; continue; }
                case 93:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).F(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 95; continue; }
                case 94:
                    iA1 = ((api.L1.BlockingMode_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 95:
                    if (o2 == null) { block = 160; continue; }
                case 96:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_hosts_rules_blocking_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 160; continue;
                case 97:
                    storageFsAdapter = "FallbackUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 99; continue; }
                case 98:
                    block = 160; continue;
                case 99:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$h.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 103; continue; }
                case 100:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 103; continue; }
                case 101:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 103; continue; }
                case 102:
                    block = 104; continue;
                case 103:
                    storageFsAdapter = api.f7.q.m();
                case 104:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "dns_fallback_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 105:
                    storageFsAdapter = "PreferredServersByUser";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 107; continue; }
                case 106:
                    block = 160; continue;
                case 107:
                    storageFsAdapter = api.b4.PrimitiveValueMapDeserializer.j;
                    storageFsAdapter = ((api.b4.PrimitiveValueMapDeserializer$a) storageFsAdapter).c();
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).q(name, storageFsAdapter);
                    storageFsAdapter = bridge.Runtime.cast(storageFsAdapter, api.java.util.Map.class);
                    if (storageFsAdapter == null) { block = 160; continue; }
                case 108:
                    name = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) name).$init(storageFsAdapter);
                    storageFsAdapter = "preferred_servers_by_user";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 109:
                    storageFsAdapter = "PostQuantumCryptographyEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 111; continue; }
                case 110:
                    block = 160; continue;
                case 111:
                    storageFsAdapter = "post_quantum_cryptography_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 112:
                    storageFsAdapter = "OutboundProxyDnsUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 114; continue; }
                case 113:
                    block = 160; continue;
                case 114:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$p.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 118; continue; }
                case 115:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 118; continue; }
                case 116:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 118; continue; }
                case 117:
                    block = 119; continue;
                case 118:
                    storageFsAdapter = api.f7.q.m();
                case 119:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "dns_outbound_proxy_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 120:
                    storageFsAdapter = "CustomBlockingIpv6";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 122; continue; }
                case 121:
                    block = 160; continue;
                case 122:
                    storageFsAdapter = "dns_custom_blocking_ipv6";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 123:
                    storageFsAdapter = "CustomBlockingIpv4";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 125; continue; }
                case 124:
                    block = 160; continue;
                case 125:
                    storageFsAdapter = "dns_custom_blocking_ipv4";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 126:
                    storageFsAdapter = "DetectSearchDomains";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 128; continue; }
                case 127:
                    block = 160; continue;
                case 128:
                    storageFsAdapter = "dns_detect_search_domains";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 129:
                    storageFsAdapter = "BlockedResponseTtlSecs";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 131; continue; }
                case 130:
                    block = 160; continue;
                case 131:
                    storageFsAdapter = "dns_blocked_response_ttl_secs";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).m0(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 132:
                    storageFsAdapter = "FilterSecureDnsEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 134; continue; }
                case 133:
                    block = 160; continue;
                case 134:
                    storageFsAdapter = "filter_secure_dns_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 135:
                    storageFsAdapter = "BootstrapUpstreams";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 137; continue; }
                case 136:
                    block = 160; continue;
                case 137:
                    storageFsAdapter = api.k0.TimelineTerminal_N87$i.e;
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).m(name, storageFsAdapter);
                    if (storageFsAdapter == null) { block = 141; continue; }
                case 138:
                    storageFsAdapter = api.f7.q.i0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 141; continue; }
                case 139:
                    storageFsAdapter = api.f7.q.Z0(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 141; continue; }
                case 140:
                    block = 142; continue;
                case 141:
                    storageFsAdapter = api.f7.q.m();
                case 142:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).A0(storageFsAdapter);
                    name = "dns_bootstrap_upstreams";
                    i3 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, storageFsAdapter);
                    block = 160; continue;
                case 143:
                    storageFsAdapter = "DnsBootstrapUpstreamsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 145; continue; }
                case 144:
                    block = 160; continue;
                case 145:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 160; continue; }
                case 146:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).I(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 148; continue; }
                case 147:
                    iA1 = ((api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 148:
                    if (o2 == null) { block = 160; continue; }
                case 149:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "dns_bootstrap_upstreams_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                    block = 160; continue;
                case 150:
                    storageFsAdapter = "UseSystemDnsResolverForAutomaticDns";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 152; continue; }
                case 151:
                    block = 160; continue;
                case 152:
                    storageFsAdapter = "dns_use_system_dns_resolver_for_automatic_dns";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i3 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 160; continue;
                case 153:
                    storageFsAdapter = "FilterSecureDnsType";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 155; continue; }
                case 154:
                    block = 160; continue;
                case 155:
                    storageFsAdapter = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (storageFsAdapter instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 160; continue; }
                case 156:
                    storageFsAdapter = ((api.k0.TimelineTerminal_N87) self).K(storageFsAdapter);
                    if (storageFsAdapter == null) { block = 158; continue; }
                case 157:
                    iA1 = ((api.L1.FilterSecureDnsType_N93_3707ec4543) storageFsAdapter).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 158:
                    if (o2 == null) { block = 160; continue; }
                case 159:
                    storageFsAdapter = api.e4.StorageKeyImpl.$allocate();
                    name = "filter_secure_dns_type";
                    ((api.e4.StorageKeyImpl) storageFsAdapter).$init(name);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(storageFsAdapter, o2);
                    i3 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(storageFsAdapter);
                case 160:
                    return i3;
            }
        }
    }

    /** a0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int a0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = api.k0.TimelineTerminal_N87$q.$allocate();
                    ((api.k0.TimelineTerminal_N87$q) o1).$init(o0);
                    view = ((api.c4.DeserializedJsonView) view).k(name, o1);
                    view = bridge.Runtime.cast(view, api.e7.Unit.class);
                    i1 = 0;
                    o1 = null;
                    if (view != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA3 = ((api.java.lang.String) name).$hashCode();
                    i2 = -1348367499;
                    if (iA3 == i2) { block = 12; continue; }
                case 3:
                    i2 = 0x1b618063;
                    if (iA3 == i2) { block = 9; continue; }
                case 4:
                    i2 = 0x51aa268a;
                    if (iA3 == i2) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    view = "AdBlockingPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    name = api.k0.TimelineTerminal_N87$b$a.a;
                    i1 = ((api.k0.TimelineTerminal_N87) self).o0(basePrefsAdapter, name, o0);
                    block = 14; continue;
                case 9:
                    view = "HttpsFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 != 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    name = api.k0.TimelineTerminal_N87$b$b.a;
                    i1 = ((api.k0.TimelineTerminal_N87) self).o0(basePrefsAdapter, name, o0);
                    block = 14; continue;
                case 12:
                    view = "TrafficFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) name).$equals(view);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    name = api.k0.TimelineTerminal_N87$b$c.a;
                    i1 = ((api.k0.TimelineTerminal_N87) self).o0(basePrefsAdapter, name, o0);
                case 14:
                    return i1;
            }
        }
    }

    /** b0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int b0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.k0.TimelineTerminal_N87) self).c0(storageFsAdapter, basePrefsAdapter, name, view);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.k0.TimelineTerminal_N87) self).d0(basePrefsAdapter, name, view);
                case 2:
                    return iA1;
            }
        }
    }

    /** c0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int c0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1663608157: block = 65; continue;
                        case -1612867189: block = 62; continue;
                        case -1393523620: block = 59; continue;
                        case -1379045936: block = 48; continue;
                        case -1265279657: block = 45; continue;
                        case -1043668225: block = 42; continue;
                        case -882182084: block = 39; continue;
                        case -81652294: block = 36; continue;
                        case 480831379: block = 33; continue;
                        case 810105819: block = 26; continue;
                        case 839785282: block = 23; continue;
                        case 1359497912: block = 20; continue;
                        case 1656767113: block = 17; continue;
                        case 1679868922: block = 14; continue;
                        case 1854662715: block = 11; continue;
                        case 1882309362: block = 8; continue;
                        case 1931723278: block = 5; continue;
                        case 2090183017: block = 2; continue;
                    }
                case 1:
                    block = 66; continue;
                case 2:
                    storageFsAdapter = "CustomUserAgent";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 66; continue;
                case 4:
                    storageFsAdapter = "custom_user_agent";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 5:
                    storageFsAdapter = "ThirdPartyCookieValue";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 66; continue;
                case 7:
                    storageFsAdapter = "third_party_cookie_value";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 8:
                    storageFsAdapter = "HideRefererFromThirdParties";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 66; continue;
                case 10:
                    storageFsAdapter = "hide_referer_from_third_parties";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 11:
                    storageFsAdapter = "StealthModeEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 66; continue;
                case 13:
                    storageFsAdapter = "stealth_mode_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 14:
                    storageFsAdapter = "BrowsingSecurityEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 66; continue;
                case 16:
                    storageFsAdapter = "browsing_security_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 17:
                    storageFsAdapter = "AdBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 66; continue;
                case 19:
                    storageFsAdapter = "ad_blocking_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 20:
                    storageFsAdapter = "HideUserAgent";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 66; continue;
                case 22:
                    storageFsAdapter = "hide_user_agent";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 23:
                    storageFsAdapter = "BlockLocation";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 66; continue;
                case 25:
                    storageFsAdapter = "block_location";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 26:
                    o0 = "Filters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 66; continue;
                case 28:
                    o0 = api.k0.TimelineTerminal_N87$r.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 32; continue; }
                case 29:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 32; continue; }
                case 30:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 32; continue; }
                case 31:
                    ((api.k0.TimelineTerminal_N87) self).e0(storageFsAdapter, basePrefsAdapter, name);
                    block = 68; continue;
                case 32:
                    i1 = i2;
                    block = 68; continue;
                case 33:
                    storageFsAdapter = "AnnoyancesBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 35; continue; }
                case 34:
                    block = 66; continue;
                case 35:
                    storageFsAdapter = "annoyances_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 36:
                    storageFsAdapter = "SelfDestructingFirstPartyCookie";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 38; continue; }
                case 37:
                    block = 66; continue;
                case 38:
                    storageFsAdapter = "self_destructing_first_party_cookie";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 39:
                    storageFsAdapter = "CustomIpAddress";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 41; continue; }
                case 40:
                    block = 66; continue;
                case 41:
                    storageFsAdapter = "custom_ip_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 42:
                    storageFsAdapter = "LanguageSpecificAdBlockingEnabled";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 44; continue; }
                case 43:
                    block = 66; continue;
                case 44:
                    storageFsAdapter = "language_specific_ad_blocking";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 45:
                    storageFsAdapter = "FirstPartyCookieValue";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 47; continue; }
                case 46:
                    block = 66; continue;
                case 47:
                    storageFsAdapter = "first_party_cookie_value";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 48:
                    o0 = "AnnoyancesAndSocialFilters";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 66; continue;
                case 50:
                    o0 = api.e4.StorageKeyImpl.$allocate();
                    o3 = "filters_list";
                    ((api.e4.StorageKeyImpl) o0).$init(o3);
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.o4.PreferencesAdapter) basePrefsAdapter).n(o0, o3);
                    if (o0 == null) { block = 54; continue; }
                case 51:
                    o0 = api.e4.StorageKeyImpl.$allocate();
                    o4 = "filters_list_meta";
                    ((api.e4.StorageKeyImpl) o0).$init(o4);
                    o0 = ((api.o4.PreferencesAdapter) basePrefsAdapter).n(o0, o3);
                    if (o0 != null) { block = 53; continue; }
                case 52:
                    block = 54; continue;
                case 53:
                    view = o3;
                case 54:
                    if (view == null) { block = 32; continue; }
                case 55:
                    o0 = api.k0.TimelineTerminal_N87$s.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 32; continue; }
                case 56:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 32; continue; }
                case 57:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 32; continue; }
                case 58:
                    ((api.k0.TimelineTerminal_N87) self).e0(storageFsAdapter, basePrefsAdapter, name);
                    block = 68; continue;
                case 59:
                    storageFsAdapter = "CustomReferer";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 61; continue; }
                case 60:
                    block = 66; continue;
                case 61:
                    storageFsAdapter = "custom_referer";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 62:
                    storageFsAdapter = "HideIpAddress";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 64; continue; }
                case 63:
                    block = 66; continue;
                case 64:
                    storageFsAdapter = "hide_ip_address";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 68; continue;
                case 65:
                    storageFsAdapter = "SelfDestructingThirdPartyCookie";
                    iA1 = ((api.java.lang.String) name).$equals(storageFsAdapter);
                    if (iA1 != 0) { block = 67; continue; }
                case 66:
                    block = 32; continue;
                case 67:
                    storageFsAdapter = "self_destructing_third_party_cookie";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                case 68:
                    return i1;
            }
        }
    }

    /** d0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int d0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1935559206: block = 86; continue;
                        case -1898873786: block = 79; continue;
                        case -1781848486: block = 76; continue;
                        case -1642086086: block = 73; continue;
                        case -1567362140: block = 70; continue;
                        case -1545023773: block = 67; continue;
                        case -1375750985: block = 64; continue;
                        case -1008458900: block = 59; continue;
                        case -931911010: block = 56; continue;
                        case -808246413: block = 53; continue;
                        case -602295978: block = 50; continue;
                        case -455568495: block = 47; continue;
                        case 265752977: block = 42; continue;
                        case 613826002: block = 39; continue;
                        case 663372976: block = 31; continue;
                        case 1151390368: block = 28; continue;
                        case 1398631983: block = 25; continue;
                        case 1535316654: block = 22; continue;
                        case 1586123627: block = 14; continue;
                        case 1618153790: block = 11; continue;
                        case 1820748095: block = 8; continue;
                        case 1941215519: block = 5; continue;
                        case 2099496388: block = 2; continue;
                    }
                case 1:
                    block = 89; continue;
                case 2:
                    o0 = "ClientHelloSplitFragmentSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 89; continue;
                case 4:
                    o0 = "client_hello_split_fragment_size";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 5:
                    o0 = "HttpSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 89; continue;
                case 7:
                    o0 = "http_split_fragment_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 8:
                    o0 = "HttpSpaceJuggling";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 89; continue;
                case 10:
                    o0 = "http_space_juggling";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 11:
                    o0 = "HideSearchQuery";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 89; continue;
                case 13:
                    o0 = "hide_search_query";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 14:
                    o0 = "AllUserRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 89; continue;
                case 16:
                    o0 = api.k0.TimelineTerminal_N87$t.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 20; continue; }
                case 17:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 20; continue; }
                case 18:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    name = api.f7.q.m();
                case 21:
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    view = "all_user_filter_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 89; continue;
                case 22:
                    o0 = "DisableThirdPartyRequestsAuthorization";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 89; continue;
                case 24:
                    o0 = "disable_third_party_requests_authorization";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 25:
                    o0 = "SplitDelayMs";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 89; continue;
                case 27:
                    o0 = "split_delay_ms";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 28:
                    o0 = "SendDoNotTrackSignals";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    block = 89; continue;
                case 30:
                    o0 = "send_do_not_track_signals";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 31:
                    o0 = "DisabledUserRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 33; continue; }
                case 32:
                    block = 89; continue;
                case 33:
                    o0 = api.k0.TimelineTerminal_N87$u.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 37; continue; }
                case 34:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 37; continue; }
                case 35:
                    name = api.f7.q.Z0(name);
                    if (name == null) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    name = api.f7.q.m();
                case 38:
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    view = "disabled_user_filter_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 89; continue;
                case 39:
                    o0 = "DisableCacheForThirdPartyRequests";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    block = 89; continue;
                case 41:
                    o0 = "disable_cache_for_third_party_requests";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 42:
                    o0 = "AllAllowListRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 89; continue;
                case 44:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 46; continue; }
                case 45:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 46:
                    name = "all_allow_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                    block = 89; continue;
                case 47:
                    o0 = "UserFiltersEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    block = 89; continue;
                case 49:
                    o0 = "user_filter_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 50:
                    o0 = "RemoveXClientDataHeader";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 89; continue;
                case 52:
                    o0 = "remove_x_client_data_header";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 53:
                    o0 = "BlockPushApi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 55; continue; }
                case 54:
                    block = 89; continue;
                case 55:
                    o0 = "block_push_api";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 56:
                    o0 = "ClientHelloSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 58; continue; }
                case 57:
                    block = 89; continue;
                case 58:
                    o0 = "client_hello_split_fragment_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 59:
                    o0 = "DisabledAllowListRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 61; continue; }
                case 60:
                    block = 89; continue;
                case 61:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 63; continue; }
                case 62:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 63:
                    name = "disabled_allow_list_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                    block = 89; continue;
                case 64:
                    o0 = "IncreaseFirstPacketSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 66; continue; }
                case 65:
                    block = 89; continue;
                case 66:
                    o0 = "increase_first_packet_size";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 67:
                    o0 = "HttpSplitFragmentSize";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 69; continue; }
                case 68:
                    block = 89; continue;
                case 69:
                    o0 = "http_split_fragment_size";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 70:
                    o0 = "ProtectFromDpi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 72; continue; }
                case 71:
                    block = 89; continue;
                case 72:
                    o0 = "protect_from_dpi";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 73:
                    o0 = "BlockWebRtc";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 75; continue; }
                case 74:
                    block = 89; continue;
                case 75:
                    o0 = "block_web_rtc";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 76:
                    o0 = "WriteHar";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 78; continue; }
                case 77:
                    block = 89; continue;
                case 78:
                    o0 = "write_har";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 89; continue;
                case 79:
                    o0 = "ClientHelloSplitStrategy";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 81; continue; }
                case 80:
                    block = 89; continue;
                case 81:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 89; continue; }
                case 82:
                    name = ((api.k0.TimelineTerminal_N87) self).G(name);
                    if (name == null) { block = 84; continue; }
                case 83:
                    iA2 = ((api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c) name).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA2);
                case 84:
                    if (o2 == null) { block = 89; continue; }
                case 85:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "client_hello_split_strategy";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o2);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 89; continue;
                case 86:
                    o0 = "AllowListEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 88; continue; }
                case 87:
                    block = 89; continue;
                case 88:
                    o0 = "allow_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                case 89:
                    return i1;
            }
        }
    }

    /** e0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void e0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object filterJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i6 = 0, i9 = 0, i10 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) filterJsonDto).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 13; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.L1.FilterJsonDto_N93_3707ec4543.class);
                    o7 = ((api.L1.FilterJsonDto_N93_3707ec4543) o6).a();
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    filterJsonDto = o5;
                    block = 12; continue;
                case 4:
                    i19 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    i10 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getDisplayOrder();
                    o11 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getName();
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o12 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getDescription();
                    o13 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getVersion();
                    o14 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getGroup();
                    if (o14 != null) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    o15 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getSubscriptionUrl();
                    o16 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getHomepage();
                    o17 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getTags();
                    o18 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getLastTimeDownloaded();
                    o9 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getEnabled();
                    if (o9 == null) { block = 3; continue; }
                case 9:
                    o8 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getTrusted();
                    if (o8 == null) { block = 3; continue; }
                case 10:
                    filterJsonDto = o5;
                    o5 = api.L1.Filter_N93_3707ec4543.$allocate();
                    o1 = o8;
                    o8 = o5;
                    o0 = o9;
                    i9 = i19;
                    ((api.L1.Filter_N93_3707ec4543) o8).$init(i9, i10, o11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.java.util.ArrayList) o2).add(o5);
                    o5 = api.L1.FilterMeta_N93_3707ec4543.$allocate();
                    o8 = api.java.lang.Integer.valueOf(i19);
                    ((api.L1.FilterMeta_N93_3707ec4543) o5).$init(o8, o0, o1);
                    ((api.java.util.ArrayList) o3).add(o5);
                    o0 = ((api.L1.FilterJsonDto_N93_3707ec4543) o6).b();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i1 = ((api.L1.FilterMetaJsonDto_N93_3707ec4543) o7).getId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o4).put(o1, o0);
                case 12:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o5 = filterJsonDto;
                    block = 1; continue;
                case 13:
                    o0 = ((api.java.util.Map) o4).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    ((api.java.lang.Number) o4).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o4 = self;
                    o5 = storageFsAdapter;
                    ((api.k0.TimelineTerminal_N87) o4).Z(o5, o1);
                    block = 14; continue;
                case 16:
                    o4 = self;
                    o0 = api.f7.q.Z0(o2);
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o2 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o2).$init(o0);
                    block = 19; continue;
                case 18:
                    o2 = o1;
                case 19:
                    o0 = "filters_list";
                    o5 = basePrefsAdapter;
                    ((api.k0.TimelineTerminal_N87) o4).j0(o5, o0, o2);
                    o0 = api.f7.q.Z0(o3);
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o1 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o1).$init(o0);
                case 21:
                    o0 = "filters_list_meta";
                    ((api.k0.TimelineTerminal_N87) o4).j0(o5, o0, o1);
                    return;
            }
        }
    }

    /** f0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int f0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1632715263: block = 25; continue;
                        case -533922183: block = 22; continue;
                        case -140632378: block = 17; continue;
                        case 1721879490: block = 14; continue;
                        case 1826773631: block = 10; continue;
                        case 1845294900: block = 7; continue;
                        case 2078698892: block = 2; continue;
                    }
                case 1:
                    block = 27; continue;
                case 2:
                    o0 = "FirewallNotificationRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 27; continue;
                case 4:
                    o0 = api.k0.TimelineTerminal_N87$w.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 27; continue; }
                case 5:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 27; continue; }
                case 6:
                    view = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) view).$init(name);
                    name = "firewall_notification_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                    block = 27; continue;
                case 7:
                    o0 = "FirewallCustomRuleEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 27; continue;
                case 9:
                    o0 = "firewall_custom_rules_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 10:
                    o0 = "FirewallGlobalRule";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    o0 = api.L1.GlobalFirewallRule_N93_3707ec4543.m;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.L1.GlobalFirewallRule_N93_3707ec4543.class);
                    if (name == null) { block = 27; continue; }
                case 13:
                    view = "firewall_global_rule";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 27; continue;
                case 14:
                    o0 = "FirewallGlobalRuleEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    o0 = "firewall_global_rule_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 17:
                    o0 = "FirewallCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 27; continue;
                case 19:
                    o0 = api.k0.TimelineTerminal_N87$v.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 27; continue; }
                case 20:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 27; continue; }
                case 21:
                    view = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) view).$init(name);
                    name = "firewall_custom_rules";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                    block = 27; continue;
                case 22:
                    o0 = "FirewallNotificationsEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    o0 = "firewall_notifications_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 27; continue;
                case 25:
                    o0 = "FirewallEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = "firewall_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                case 27:
                    return i1;
            }
        }
    }

    /** g0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int g0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -2093848306: block = 104; continue;
                        case -2065320196: block = 99; continue;
                        case -1947366317: block = 94; continue;
                        case -1891643749: block = 89; continue;
                        case -1840795798: block = 86; continue;
                        case -1620724894: block = 81; continue;
                        case -1564895680: block = 76; continue;
                        case -1437312914: block = 71; continue;
                        case -1343830287: block = 66; continue;
                        case -1235221214: block = 63; continue;
                        case -1232157973: block = 58; continue;
                        case -770747638: block = 55; continue;
                        case -626732451: block = 50; continue;
                        case -522746526: block = 47; continue;
                        case -307987529: block = 42; continue;
                        case -68725469: block = 37; continue;
                        case -57110646: block = 32; continue;
                        case 307888925: block = 29; continue;
                        case 328948993: block = 26; continue;
                        case 439839274: block = 21; continue;
                        case 707706526: block = 16; continue;
                        case 1372288743: block = 13; continue;
                        case 1592581662: block = 10; continue;
                        case 1665844174: block = 5; continue;
                        case 2052184229: block = 2; continue;
                    }
                case 1:
                    block = 112; continue;
                case 2:
                    o0 = "HttpsAllowListEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 112; continue;
                case 4:
                    o0 = "https_allow_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 5:
                    o0 = "DisabledHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 112; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N87$C.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 8:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 9:
                    view = "disabled_https_allow_list_default_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 10:
                    o0 = "ShowUniqueUrlsOnly";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 112; continue;
                case 12:
                    o0 = "show_unique_urls_only";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 13:
                    o0 = "EnableEch";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 112; continue;
                case 15:
                    o0 = "enable_ech";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 16:
                    o0 = "ExcludedSubdomainsHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 112; continue;
                case 18:
                    o0 = api.k0.TimelineTerminal_N87$I.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 19:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 20:
                    view = "excluded_subdomains_https_block_list_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 21:
                    o0 = "FilterApps";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 112; continue;
                case 23:
                    o0 = api.k0.TimelineTerminal_N87$x.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 24:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 25:
                    view = "filter_apps";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 26:
                    o0 = "HttpsBlocklistEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 112; continue;
                case 28:
                    o0 = "https_block_list_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 29:
                    o0 = "HttpsFilterWithEvCertificate";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 112; continue;
                case 31:
                    o0 = "filter_with_ev_certificate";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 32:
                    o0 = "HttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    block = 112; continue;
                case 34:
                    o0 = api.k0.TimelineTerminal_N87$D.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 35:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 36:
                    view = "https_allow_list_custom_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 37:
                    o0 = "FilterCompanies";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    block = 112; continue;
                case 39:
                    o0 = api.k0.TimelineTerminal_N87$y.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 40:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 41:
                    view = "filter_companies";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 42:
                    o0 = "FilterEventTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 112; continue;
                case 44:
                    o0 = api.k0.TimelineTerminal_N87$K.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 45:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 46:
                    view = "filter_event_types";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 47:
                    o0 = "HttpsFilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    block = 112; continue;
                case 49:
                    o0 = "https_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 50:
                    o0 = "FilterRequestsTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 112; continue;
                case 52:
                    o0 = api.k0.TimelineTerminal_N87$H.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 53:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 54:
                    view = "filter_requests_types";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 55:
                    o0 = "OcspCheckEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 57; continue; }
                case 56:
                    block = 112; continue;
                case 57:
                    o0 = "enable_ocsp";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 58:
                    o0 = "DeletedHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    block = 112; continue;
                case 60:
                    o0 = api.k0.TimelineTerminal_N87$B.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 61:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 62:
                    view = "deleted_https_allow_list_default_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 63:
                    o0 = "Http3FilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 112; continue;
                case 65:
                    o0 = "http_3_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 66:
                    o0 = "FilterRequestsOrigins";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 112; continue;
                case 68:
                    o0 = api.k0.TimelineTerminal_N87$J.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 69:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 70:
                    view = "filter_requests_origins";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 71:
                    o0 = "DisabledHttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 73; continue; }
                case 72:
                    block = 112; continue;
                case 73:
                    o0 = api.k0.TimelineTerminal_N87$E.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 74:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 75:
                    view = "disabled_https_allow_list_custom_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 76:
                    o0 = "HttpsBlockList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 78; continue; }
                case 77:
                    block = 112; continue;
                case 78:
                    o0 = api.k0.TimelineTerminal_N87$A.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 79:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 80:
                    view = "https_block_list";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 81:
                    o0 = "ExcludedSubdomainsHttpsAllowlistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 83; continue; }
                case 82:
                    block = 112; continue;
                case 83:
                    o0 = api.k0.TimelineTerminal_N87$G.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 84:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 85:
                    view = "excluded_subdomains_https_allow_list_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 86:
                    o0 = "RedirectDnsOverHttps";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 88; continue; }
                case 87:
                    block = 112; continue;
                case 88:
                    o0 = "redirect_dns_over_https";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 112; continue;
                case 89:
                    o0 = "DisabledHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 91; continue; }
                case 90:
                    block = 112; continue;
                case 91:
                    o0 = api.k0.TimelineTerminal_N87$F.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 92:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 93:
                    view = "disabled_https_block_list_rules";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 94:
                    o0 = "FilterResourceTypes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 96; continue; }
                case 95:
                    block = 112; continue;
                case 96:
                    o0 = api.k0.TimelineTerminal_N87$L.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 97:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 98:
                    view = "filter_resource_types";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 99:
                    o0 = "HttpsAllowList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 101; continue; }
                case 100:
                    block = 112; continue;
                case 101:
                    o0 = api.k0.TimelineTerminal_N87$z.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 112; continue; }
                case 102:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 112; continue; }
                case 103:
                    view = "https_allow_list";
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, view, name);
                    block = 112; continue;
                case 104:
                    o0 = "HttpsMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 106; continue; }
                case 105:
                    block = 112; continue;
                case 106:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 112; continue; }
                case 107:
                    name = ((api.k0.TimelineTerminal_N87) self).M(name);
                    if (name == null) { block = 109; continue; }
                case 108:
                    iA2 = ((api.L1.HttpsFilteringMode_N93_3707ec4543) name).getCode();
                    name = api.java.lang.Integer.valueOf(iA2);
                    block = 110; continue;
                case 109:
                    iA2 = 0;
                    name = null;
                case 110:
                    if (name == null) { block = 112; continue; }
                case 111:
                    view = api.e4.StorageKeyImpl.$allocate();
                    o0 = "https_filtering_mode";
                    ((api.e4.StorageKeyImpl) view).$init(o0);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(view, name);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(view);
                case 112:
                    return i1;
            }
        }
    }

    /** h0(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z */
    public static int h0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).t(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** i0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int i0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "IntegrationEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "integration_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** j0(Lo4/b;Ljava/lang/String;LX3/b;)Z */
    public static int j0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        arg2 = api.k0.TimelineTerminal_N87$M.$allocate();
        ((api.k0.TimelineTerminal_N87$M) arg2).$init(self);
        ((api.o4.PreferencesAdapter) arg1).i(o0, arg3, arg2);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** k0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int k0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "LicenseKey";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    if (name == null) { block = 3; continue; }
                case 2:
                    view = api.L1.PlusState_N93_3707ec4543.$allocate();
                    ((api.L1.PlusState_N93_3707ec4543) view).$init(name);
                    name = "plus_cached_state";
                    ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** l(Lk0/e;)LX3/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.k0.TimelineTerminal_N87) arg1).jsonSerializer;
        return arg1;
    }

    /** l0(Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int l0(Object self, Object adapterFactory, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o4.PreferencesInfo$a.$allocate();
                    o1 = "localizations";
                    o2 = ((api.k0.TimelineTerminal_N87) self).context;
                    ((api.o4.PreferencesInfo$a) o0).$init(o1, o2);
                    adapterFactory = ((api.n4.AdapterFactory) adapterFactory).e(o0);
                    o0 = "FiltersLocalizations";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.k0.TimelineTerminal_N87) self).filtersI18DtoAdapter;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.java.util.Map.class);
                    if (name == null) { block = 23; continue; }
                case 2:
                    name = ((api.java.util.Map) name).entrySet();
                    name = ((api.java.util.Set) name).iterator();
                case 3:
                    iA3 = ((api.java.util.Iterator) name).hasNext();
                    if (iA3 == 0) { block = 23; continue; }
                case 4:
                    view = ((api.java.util.Iterator) name).next();
                    view = bridge.Runtime.cast(view, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) view).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    view = ((api.java.util.Map$Entry) view).getValue();
                    view = bridge.Runtime.cast(view, api.java.util.Map.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    view = api.x3.MapExtensions.b(view);
                    if (view == null) { block = 6; continue; }
                case 5:
                    o3 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o3).$init(view);
                    block = 7; continue;
                case 6:
                    o3 = o2;
                case 7:
                    ((api.k0.TimelineTerminal_N87) self).j0(adapterFactory, o0, o3);
                    block = 3; continue;
                case 8:
                    o0 = "TagsLocalizations";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 9:
                    o0 = ((api.k0.TimelineTerminal_N87) self).filtersTagI18DtoAdapter;
                    name = ((api.c4.DeserializedJsonView) view).q(name, o0);
                    name = bridge.Runtime.cast(name, api.java.util.Map.class);
                    if (name == null) { block = 23; continue; }
                case 10:
                    name = ((api.java.util.Map) name).entrySet();
                    name = ((api.java.util.Set) name).iterator();
                case 11:
                    iA3 = ((api.java.util.Iterator) name).hasNext();
                    if (iA3 == 0) { block = 23; continue; }
                case 12:
                    view = ((api.java.util.Iterator) name).next();
                    view = bridge.Runtime.cast(view, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) view).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    view = ((api.java.util.Map$Entry) view).getValue();
                    view = bridge.Runtime.cast(view, api.java.util.Map.class);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    view = ((api.java.util.Map) view).entrySet();
                    view = ((api.java.util.Set) view).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) view).hasNext();
                    if (i4 == 0) { block = 18; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) view).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getValue();
                    o5 = bridge.Runtime.cast(o5, api.L1.LocalizationInfo_N93_3707ec4543.class);
                    o6 = ((api.L1.LocalizationInfo_N93_3707ec4543) o5).b();
                    i6 = ((api.java.lang.CharSequence) o6).length();
                    if (i6 <= 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o5 = ((api.L1.LocalizationInfo_N93_3707ec4543) o5).a();
                    i5 = ((api.java.lang.CharSequence) o5).length();
                    if (i5 <= 0) { block = 13; continue; }
                case 17:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) o3).put(o5, o4);
                    block = 13; continue;
                case 18:
                    view = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) view).$init();
                    o4 = "tag_";
                    ((api.java.lang.StringBuilder) view).append(o4);
                    ((api.java.lang.StringBuilder) view).append(i0);
                    view = ((api.java.lang.StringBuilder) view).$toString();
                    o0 = api.x3.MapExtensions.b(o3);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = api.b4.ObjectValueMapSerializer.$allocate();
                    ((api.b4.ObjectValueMapSerializer) o0).$init(o3);
                    block = 21; continue;
                case 20:
                    o0 = o2;
                case 21:
                    ((api.k0.TimelineTerminal_N87) self).j0(adapterFactory, view, o0);
                    block = 11; continue;
                case 22:
                    i1 = 0;
                    o1 = null;
                case 23:
                    return i1;
            }
        }
    }

    /** m(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int m(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).U(arg2, arg3, arg4);
        return iA0;
    }

    /** m0(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z */
    public static int m0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).b(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** n(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int n(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).W(arg2, arg3, arg4);
        return iA0;
    }

    /** n0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int n0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1870776082: block = 18; continue;
                        case -1813543654: block = 13; continue;
                        case -1024398301: block = 10; continue;
                        case -531851740: block = 5; continue;
                        case -485306993: block = 2; continue;
                    }
                case 1:
                    block = 21; continue;
                case 2:
                    o0 = "OutboundProxyAllowToFilterDnsRequests";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    o0 = "outbound_proxy_allow_to_filter_dns_requests";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 21; continue;
                case 5:
                    o0 = "OutboundProxyPermissionsList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 21; continue;
                case 7:
                    o0 = api.k0.TimelineTerminal_N87$O.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 21; continue; }
                case 8:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 21; continue; }
                case 9:
                    view = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) view).$init(name);
                    name = "outbound_proxy_permissions_list";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                    block = 21; continue;
                case 10:
                    o0 = "OutboundProxyEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    o0 = "outbound_proxy_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 21; continue;
                case 13:
                    o0 = "OutboundProxiesList";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 21; continue;
                case 15:
                    o0 = api.k0.TimelineTerminal_N87$N.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 21; continue; }
                case 16:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 21; continue; }
                case 17:
                    view = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) view).$init(name);
                    name = "proxies";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                    block = 21; continue;
                case 18:
                    o0 = "SelectedProxyId";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o0 = "selected_proxy_id";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                case 21:
                    return i1;
            }
        }
    }

    /** o(Lk0/e;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int o(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).Y(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** p(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).a0(arg2, arg3, arg4);
        return iA0;
    }

    /** p0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -366887118: block = 25; continue;
                        case -275196905: block = 22; continue;
                        case -185230922: block = 19; continue;
                        case -122043862: block = 11; continue;
                        case 1340603706: block = 8; continue;
                        case 1733307273: block = 5; continue;
                        case 1848844562: block = 2; continue;
                    }
                case 1:
                    block = 28; continue;
                case 2:
                    o0 = "CanShowCreateShortcutXiaomiDialog";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 28; continue;
                case 4:
                    o0 = "can_show_create_shortcut_xiaomi_dialog";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 5:
                    o0 = "BrowserDefaultDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 28; continue;
                case 7:
                    o0 = "browser_default_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 8:
                    o0 = "SearchSuggestionsEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    o0 = "search_suggestions_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 11:
                    o0 = "SearchEngine";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 28; continue;
                case 13:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 28; continue; }
                case 14:
                    name = ((api.k0.TimelineTerminal_N87) self).Q(name);
                    if (name == null) { block = 16; continue; }
                case 15:
                    iA2 = ((api.L1.SearchEngine_N93_3707ec4543) name).getCode();
                    name = api.java.lang.Integer.valueOf(iA2);
                    block = 17; continue;
                case 16:
                    iA2 = 0;
                    name = null;
                case 17:
                    if (name == null) { block = 28; continue; }
                case 18:
                    view = api.e4.StorageKeyImpl.$allocate();
                    o0 = "search_engine";
                    ((api.e4.StorageKeyImpl) view).$init(o0);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(view, name);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(view);
                    block = 28; continue;
                case 19:
                    o0 = "EnabledSearchSuggestionsDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    o0 = "enable_search_suggestion_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 22:
                    o0 = "CountOfOpeningPrivateBrowser";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    o0 = "count_of_opening_private_browser";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 28; continue;
                case 25:
                    o0 = "CreateShortcutDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o0 = "create_shortcut_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                case 28:
                    return i1;
            }
        }
    }

    /** q(Lk0/e;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).b0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** q0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int q0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2012585053: block = 59; continue;
                        case -1909420932: block = 56; continue;
                        case -1672698893: block = 51; continue;
                        case -1655354125: block = 48; continue;
                        case -1478161482: block = 45; continue;
                        case -1207528711: block = 40; continue;
                        case -831741496: block = 37; continue;
                        case -459334018: block = 34; continue;
                        case -430185623: block = 27; continue;
                        case -260249097: block = 24; continue;
                        case 567478651: block = 19; continue;
                        case 629623186: block = 16; continue;
                        case 1162838826: block = 13; continue;
                        case 1351807813: block = 10; continue;
                        case 1527844847: block = 7; continue;
                        case 1823484631: block = 2; continue;
                    }
                case 1:
                    block = 64; continue;
                case 2:
                    o0 = "PortRanges";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 64; continue;
                case 4:
                    o0 = api.k0.TimelineTerminal_N87$R.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 64; continue; }
                case 5:
                    name = api.f7.q.i0(name);
                    if (name == null) { block = 64; continue; }
                case 6:
                    view = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) view).$init(name);
                    name = "port_ranges";
                    i1 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, name, view);
                    block = 64; continue;
                case 7:
                    o0 = "ProxyPort";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 64; continue;
                case 9:
                    o0 = "proxy_port";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 10:
                    o0 = "TcpKeepAliveTimeoutSeconds";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 64; continue;
                case 12:
                    o0 = "tcp_keep_alive_timeout_seconds";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 13:
                    o0 = "TcpKeepAliveProbes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 64; continue;
                case 15:
                    o0 = "tcp_keep_alive_probes";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 16:
                    o0 = "VpnRevocationRecoveryRescheduleDelay";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 64; continue;
                case 18:
                    o0 = "vpn_revocation_recovery_reschedule_delay";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).m0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 19:
                    o0 = "ExcludedIPv6Routes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 64; continue;
                case 21:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 23; continue; }
                case 22:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 23:
                    name = "excluded_ipv6_routes";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 24:
                    o0 = "TcpKeepAliveIdleTimeSeconds";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 64; continue;
                case 26:
                    o0 = "tcp_keep_alive_idle_time_seconds";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 27:
                    o0 = "RoutingMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 64; continue;
                case 29:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 64; continue; }
                case 30:
                    name = ((api.k0.TimelineTerminal_N87) self).P(name);
                    if (name == null) { block = 32; continue; }
                case 31:
                    iA2 = ((api.L1.RoutingMode_N93_3707ec4543) name).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA2);
                case 32:
                    if (o2 == null) { block = 64; continue; }
                case 33:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "routing_mode";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o2);
                    i1 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 64; continue;
                case 34:
                    o0 = "IPv6FilteringEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 36; continue; }
                case 35:
                    block = 64; continue;
                case 36:
                    o0 = "ipv6_filtering_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 37:
                    o0 = "RemovedHtmlLogEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 39; continue; }
                case 38:
                    block = 64; continue;
                case 39:
                    o0 = "removed_html_log_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 40:
                    o0 = "ExcludedIPv4Routes";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 42; continue; }
                case 41:
                    block = 64; continue;
                case 42:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 44; continue; }
                case 43:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 44:
                    name = "excluded_ipv4_routes";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 45:
                    o0 = "ScriptletsDebuggingEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    block = 64; continue;
                case 47:
                    o0 = "scriptlets_debugging_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 48:
                    o0 = "ReconfigureAutoProxyOnNetworkChange";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 64; continue;
                case 50:
                    o0 = "reconfigure_auto_proxy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 51:
                    o0 = "QuicBypassPackages";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 53; continue; }
                case 52:
                    block = 64; continue;
                case 53:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 55; continue; }
                case 54:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 55:
                    name = "quic_bypass_packages";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                    block = 64; continue;
                case 56:
                    o0 = "VpnRevocationRecoveryDelay";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 58; continue; }
                case 57:
                    block = 64; continue;
                case 58:
                    o0 = "vpn_revocation_recovery_delay";
                    name = ((api.c4.DeserializedJsonView) view).a(name);
                    i1 = ((api.k0.TimelineTerminal_N87) self).m0(basePrefsAdapter, o0, name);
                    block = 64; continue;
                case 59:
                    o0 = "ExcludedPackagesAndUids";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 61; continue; }
                case 60:
                    block = 64; continue;
                case 61:
                    o3 = ((api.c4.DeserializedJsonView) view).p(name);
                    if (o3 == null) { block = 63; continue; }
                case 62:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "\\n";
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                case 63:
                    name = "excluded_packages_and_uids";
                    i1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, name, o2);
                case 64:
                    return i1;
            }
        }
    }

    /** r(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).f0(arg2, arg3, arg4);
        return iA0;
    }

    /** r0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int r0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "DetectSamsungPayEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "enable_samsung_pay_detection";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    basePrefsAdapter = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** s(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int s(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).g0(arg2, arg3, arg4);
        return iA0;
    }

    /** s0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int s0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1975699855: block = 75; continue;
                        case -1956897094: block = 72; continue;
                        case -1928028795: block = 69; continue;
                        case -1627612330: block = 66; continue;
                        case -1343837015: block = 63; continue;
                        case -1296960478: block = 60; continue;
                        case -640791597: block = 57; continue;
                        case -428964007: block = 50; continue;
                        case 41961434: block = 43; continue;
                        case 80774569: block = 36; continue;
                        case 357817650: block = 33; continue;
                        case 384196909: block = 30; continue;
                        case 697002946: block = 27; continue;
                        case 768772180: block = 24; continue;
                        case 1024657998: block = 21; continue;
                        case 1088983260: block = 18; continue;
                        case 1373599342: block = 15; continue;
                        case 1963249589: block = 12; continue;
                        case 2060375744: block = 5; continue;
                        case 2094288197: block = 2; continue;
                    }
                case 1:
                    block = 78; continue;
                case 2:
                    o0 = "HighContrastTheme";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 78; continue;
                case 4:
                    o0 = "high_contrast_theme";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 5:
                    o0 = "LogLevel";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 78; continue;
                case 7:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 78; continue; }
                case 8:
                    name = ((api.k0.TimelineTerminal_N87) self).N(name);
                    if (name == null) { block = 10; continue; }
                case 9:
                    iA2 = ((api.L1.LogLevel_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 10:
                    if (o1 == null) { block = 78; continue; }
                case 11:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "log_level";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 78; continue;
                case 12:
                    o0 = "ProtectionHasBeenStartedOnce";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 78; continue;
                case 14:
                    o0 = "protection_has_been_started_once";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 15:
                    o0 = "UpdateOnlyViaWiFi";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 78; continue;
                case 17:
                    o0 = "update_via_wi_fi";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 18:
                    o0 = "OnboardingFirstShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 78; continue;
                case 20:
                    o0 = "onboarding_first_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 21:
                    o0 = "WatchdogPeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 78; continue;
                case 23:
                    o0 = "watchdog_period";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 24:
                    o0 = "WatchdogEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 78; continue;
                case 26:
                    o0 = "watchdog_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 27:
                    o0 = "OnboardingSecondShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 78; continue;
                case 29:
                    o0 = "onboarding_second_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 30:
                    o0 = "UpdateNotificationShowsCount";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    block = 78; continue;
                case 32:
                    o0 = "update_notification_shows_count";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 33:
                    o0 = "AutomaticCrashReporting";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 78; continue;
                case 35:
                    o0 = "automatic_crash_reporting";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 36:
                    o0 = "Theme";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 78; continue;
                case 38:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 78; continue; }
                case 39:
                    name = ((api.k0.TimelineTerminal_N87) self).R(name);
                    if (name == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.L1.Theme_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 78; continue; }
                case 42:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "theme";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 78; continue;
                case 43:
                    o0 = "UpdateChannel";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 78; continue;
                case 45:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 78; continue; }
                case 46:
                    name = ((api.k0.TimelineTerminal_N87) self).S(name);
                    if (name == null) { block = 48; continue; }
                case 47:
                    iA2 = ((api.L1.UpdateChannel_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 48:
                    if (o1 == null) { block = 78; continue; }
                case 49:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "update_channel";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 78; continue;
                case 50:
                    o0 = "AutoUpdatePeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 78; continue;
                case 52:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 78; continue; }
                case 53:
                    name = ((api.k0.TimelineTerminal_N87) self).E(name);
                    if (name == null) { block = 55; continue; }
                case 54:
                    iA2 = ((api.L1.AutoUpdatePeriod_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 55:
                    if (o1 == null) { block = 78; continue; }
                case 56:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "auto_update_period";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 78; continue;
                case 57:
                    o0 = "AutoStart";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    block = 78; continue;
                case 59:
                    o0 = "auto_start";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 60:
                    o0 = "TechnicalAndInteractionData";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 62; continue; }
                case 61:
                    block = 78; continue;
                case 62:
                    o0 = "technical_and_interaction_data";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 63:
                    o0 = "AutoUpdateEnabled";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 78; continue;
                case 65:
                    o0 = "auto_update_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 66:
                    o0 = "UseSimplifiedUiMode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 78; continue;
                case 68:
                    o0 = "simplified_ui_mode";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 69:
                    o0 = "LanguageCode";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 71; continue; }
                case 70:
                    block = 78; continue;
                case 71:
                    o0 = "language_code";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 72:
                    o0 = "PrivacyPolicy";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    block = 78; continue;
                case 74:
                    o0 = "privacy_policy";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 78; continue;
                case 75:
                    o0 = "UserEmail";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 77; continue; }
                case 76:
                    block = 78; continue;
                case 77:
                    o0 = "user_email";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, o0, name);
                case 78:
                    return i2;
            }
        }
    }

    /** t(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int t(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).i0(arg2, arg3, arg4);
        return iA0;
    }

    /** t0(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int t0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).j(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** u(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int u(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).k0(arg2, arg3, arg4);
        return iA0;
    }

    /** u0(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z */
    public static int u0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.StorageKeyImpl.$allocate();
        ((api.e4.StorageKeyImpl) o0).$init(arg2);
        ((api.o4.PreferencesAdapter) arg1).o(o0, arg3);
        iA1 = ((api.o4.PreferencesAdapter) arg1).l(o0);
        return iA1;
    }

    /** v(Lk0/e;Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int v(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).l0(arg2, arg3, arg4);
        return iA0;
    }

    /** v0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int v0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2010731887: block = 98; continue;
                        case -1907252965: block = 91; continue;
                        case -1514427420: block = 88; continue;
                        case -1219011918: block = 81; continue;
                        case -1154135671: block = 74; continue;
                        case -1070977254: block = 66; continue;
                        case -876440325: block = 63; continue;
                        case -405346138: block = 60; continue;
                        case -105624848: block = 53; continue;
                        case 226787640: block = 50; continue;
                        case 302075354: block = 43; continue;
                        case 384945284: block = 36; continue;
                        case 498521688: block = 29; continue;
                        case 506030805: block = 26; continue;
                        case 1530175078: block = 23; continue;
                        case 1926977582: block = 16; continue;
                        case 2131370891: block = 9; continue;
                        case 2141713389: block = 2; continue;
                    }
                case 1:
                    block = 105; continue;
                case 2:
                    o0 = "SelectedStatisticsDatePeriod";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 105; continue;
                case 4:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 5:
                    name = ((api.k0.TimelineTerminal_N87) self).H(name);
                    if (name == null) { block = 7; continue; }
                case 6:
                    iA2 = ((api.L1.DatePeriod_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 7:
                    if (o1 == null) { block = 105; continue; }
                case 8:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_date_period";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 9:
                    o0 = "SelectedSortedByOnAllDomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 105; continue;
                case 11:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 12:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 14; continue; }
                case 13:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 14:
                    if (o1 == null) { block = 105; continue; }
                case 15:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_on_all_domains_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 16:
                    o0 = "SelectedNetworkTypeForRequestsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 105; continue;
                case 18:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 19:
                    name = ((api.k0.TimelineTerminal_N87) self).O(name);
                    if (name == null) { block = 21; continue; }
                case 20:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 21:
                    if (o1 == null) { block = 105; continue; }
                case 22:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_requests_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 23:
                    o0 = "PrivateBrowserCardShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    block = 105; continue;
                case 25:
                    o0 = "private_browser_card_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 26:
                    o0 = "ExitDialogShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 105; continue;
                case 28:
                    o0 = "exit_dialog_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 29:
                    o0 = "SelectedSortedByForDomainsOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 105; continue;
                case 31:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 32:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 34; continue; }
                case 33:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 34:
                    if (o1 == null) { block = 105; continue; }
                case 35:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_for_domains_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 36:
                    o0 = "SelectedStatisticsSortedByForCompanies";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 105; continue;
                case 38:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 39:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 105; continue; }
                case 42:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_sorted_by_for_companies";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 43:
                    o0 = "SelectedStatisticsSortedByForApplications";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 105; continue;
                case 45:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 46:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 48; continue; }
                case 47:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 48:
                    if (o1 == null) { block = 105; continue; }
                case 49:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_statistics_sorted_by_for_applications";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 50:
                    o0 = "ShowDeveloperToolsOnHomeScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 105; continue;
                case 52:
                    o0 = "show_developer_tools_on_home_screen";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 53:
                    o0 = "SelectedSortedByForApplicationsOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 55; continue; }
                case 54:
                    block = 105; continue;
                case 55:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 56:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 58; continue; }
                case 57:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 58:
                    if (o1 == null) { block = 105; continue; }
                case 59:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_for_applications_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 60:
                    o0 = "ForeverDismissedHttpsFilteringSnackbar";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 62; continue; }
                case 61:
                    block = 105; continue;
                case 62:
                    o0 = "forever_dismissed_https_filtering_snackbar";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 63:
                    o0 = "PrivateBrowserOnboardingShouldBeShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 105; continue;
                case 65:
                    o0 = "private_browser_onboarding_should_be_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 66:
                    o0 = "HiddenHomeCards";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 105; continue;
                case 68:
                    o0 = api.k0.TimelineTerminal_N87$S.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 70; continue; }
                case 69:
                    name = api.f7.q.i0(name);
                    if (name != null) { block = 71; continue; }
                case 70:
                    name = api.f7.q.m();
                case 71:
                    iA3 = ((api.java.util.List) name).isEmpty();
                    o0 = "hidden_home_cards";
                    if (iA3 == 0) { block = 73; continue; }
                case 72:
                    name = api.e4.StorageKeyImpl.$allocate();
                    ((api.e4.StorageKeyImpl) name).$init(o0);
                    view = "[]";
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).j(name, view);
                    i2 = 1;
                    block = 105; continue;
                case 73:
                    name = ((api.k0.TimelineTerminal_N87) self).A0(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 74:
                    o0 = "SelectedNetworkTypeForDataUsageOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 76; continue; }
                case 75:
                    block = 105; continue;
                case 76:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 77:
                    name = ((api.k0.TimelineTerminal_N87) self).O(name);
                    if (name == null) { block = 79; continue; }
                case 78:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 79:
                    if (o1 == null) { block = 105; continue; }
                case 80:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_data_usage_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 81:
                    o0 = "SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 83; continue; }
                case 82:
                    block = 105; continue;
                case 83:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 84:
                    name = ((api.k0.TimelineTerminal_N87) self).O(name);
                    if (name == null) { block = 86; continue; }
                case 85:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 86:
                    if (o1 == null) { block = 105; continue; }
                case 87:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_data_usage_on_company_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 88:
                    o0 = "IntegrationDialogWasShown";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 90; continue; }
                case 89:
                    block = 105; continue;
                case 90:
                    o0 = "integration_dialog_was_shown";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    i2 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 105; continue;
                case 91:
                    o0 = "SelectedNetworkTypeForDnsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 93; continue; }
                case 92:
                    block = 105; continue;
                case 93:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 94:
                    name = ((api.k0.TimelineTerminal_N87) self).O(name);
                    if (name == null) { block = 96; continue; }
                case 95:
                    iA2 = ((api.L1.NetworkTypeForUI_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 96:
                    if (o1 == null) { block = 105; continue; }
                case 97:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_network_type_for_dns_on_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                    block = 105; continue;
                case 98:
                    o0 = "SelectedSortedByOnAllSubdomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 100; continue; }
                case 99:
                    block = 105; continue;
                case 100:
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA3 = (name instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 105; continue; }
                case 101:
                    name = ((api.k0.TimelineTerminal_N87) self).L(name);
                    if (name == null) { block = 103; continue; }
                case 102:
                    iA2 = ((api.L1.GroupedStatisticsSortedBy_N93_3707ec4543) name).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 103:
                    if (o1 == null) { block = 105; continue; }
                case 104:
                    name = api.e4.StorageKeyImpl.$allocate();
                    view = "selected_sorted_by_on_all_subdomains_statistics_screen";
                    ((api.e4.StorageKeyImpl) name).$init(view);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(name, o1);
                    i2 = ((api.o4.PreferencesAdapter) basePrefsAdapter).l(name);
                case 105:
                    return i2;
            }
        }
    }

    /** w(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).n0(arg2, arg3, arg4);
        return iA0;
    }

    /** w0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int w0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "UserscriptsEnabled";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    storageFsAdapter = "userscripts_enabled";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, storageFsAdapter, name);
                    block = 12; continue;
                case 2:
                    o0 = "Userscripts";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(name, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    o0 = api.k0.TimelineTerminal_N87$T.e;
                    name = ((api.c4.DeserializedJsonView) view).m(name, o0);
                    if (name == null) { block = 5; continue; }
                case 4:
                    name = api.f7.q.i0(name);
                    block = 6; continue;
                case 5:
                    iA3 = 0;
                    name = null;
                case 6:
                    if (name != null) { block = 8; continue; }
                case 7:
                    view = api.f7.q.m();
                    block = 9; continue;
                case 8:
                    view = name;
                case 9:
                    ((api.k0.TimelineTerminal_N87) self).x0(storageFsAdapter, basePrefsAdapter, view);
                    if (name == null) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    block = 12; continue;
                case 11:
                    iA1 = i1;
                case 12:
                    return iA1;
            }
        }
    }

    /** x(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int x(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).p0(arg2, arg3, arg4);
        return iA0;
    }

    /** x0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void x0(Object self, Object storageFsAdapter, Object basePrefsAdapter, Object userscriptsJsonDto) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i3 = 0, iA3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    userscriptsJsonDto = ((api.java.lang.Iterable) userscriptsJsonDto).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) userscriptsJsonDto).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) userscriptsJsonDto).next();
                    o1 = bridge.Runtime.cast(o1, api.L1.UserscriptJsonDto_N93_3707ec4543.class);
                    o2 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o1).a();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o4 = ((api.L1.UserscriptMeta_N93_3707ec4543) o2).c();
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o7 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o1).c();
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o8 = ((api.L1.UserscriptJsonDto_N93_3707ec4543) o1).b();
                    if (o8 != null) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o6 = ((api.L1.UserscriptMeta_N93_3707ec4543) o2).a();
                    if (o6 == null) { block = 1; continue; }
                case 11:
                    o5 = ((api.L1.UserscriptMeta_N93_3707ec4543) o2).d();
                    o1 = ((api.L1.UserscriptMeta_N93_3707ec4543) o2).b();
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    l1 = ((api.java.lang.Long) o1).longValue();
                    block = 14; continue;
                case 13:
                    l1 = 0L;
                case 14:
                    i3 = ((api.k0.TimelineTerminal_N87) self).Z(storageFsAdapter, o8);
                    if (i3 == 0) { block = 1; continue; }
                case 15:
                    i3 = ((api.k0.TimelineTerminal_N87) self).Z(storageFsAdapter, o7);
                    if (i3 != 0) { block = 17; continue; }
                case 16:
                    block = 1; continue;
                case 17:
                    o10 = api.L1.UserscriptInfo_N93_3707ec4543.$allocate();
                    o9 = api.java.lang.Long.valueOf(l1);
                    o3 = o10;
                    ((api.L1.UserscriptInfo_N93_3707ec4543) o3).$init(o4, o5, o6, o7, o8, o9);
                    ((api.java.util.ArrayList) o0).add(o10);
                    block = 1; continue;
                case 18:
                    storageFsAdapter = api.f7.q.Z0(o0);
                    storageFsAdapter = api.x3.CollectionExtensions.b(storageFsAdapter);
                    storageFsAdapter = bridge.Runtime.cast(storageFsAdapter, api.java.util.List.class);
                    if (storageFsAdapter == null) { block = 20; continue; }
                case 19:
                    userscriptsJsonDto = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) userscriptsJsonDto).$init(storageFsAdapter);
                    block = 21; continue;
                case 20:
                    iA3 = 0;
                    userscriptsJsonDto = null;
                case 21:
                    storageFsAdapter = "userscript_infos";
                    ((api.k0.TimelineTerminal_N87) self).j0(basePrefsAdapter, storageFsAdapter, userscriptsJsonDto);
                    return;
            }
        }
    }

    /** y(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int y(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).q0(arg2, arg3, arg4);
        return iA0;
    }

    /** y0(LN/a;Lo4/b;)V */
    public static void y0(Object self, Object manifest, Object basePrefsAdapter) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (manifest != null) { block = 2; continue; }
                case 1:
                    manifest = api.k0.TimelineTerminal_N87.p;
                    basePrefsAdapter = "Manifest has not been parsed but should be";
                    ((api.C3.Logger) manifest).warn(basePrefsAdapter);
                    return;
                case 2:
                    manifest = ((api.N.Manifest_V2) manifest).getId();
                    if (manifest != null) { block = 4; continue; }
                case 3:
                    manifest = api.k0.TimelineTerminal_N87.p;
                    basePrefsAdapter = "Manifest doesn\'t contain ID but should";
                    ((api.C3.Logger) manifest).warn(basePrefsAdapter);
                    return;
                case 4:
                    manifest = api.e4.StorageKeyImpl.$allocate();
                    o0 = "point_id";
                    ((api.e4.StorageKeyImpl) manifest).$init(o0);
                    o0 = ((api.k0.BaseTimelineTerminal) self).getPoint();
                    i0 = ((api.n4.TimelinePoint) o0).b();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.o4.PreferencesAdapter) basePrefsAdapter).t(manifest, o0);
                    return;
            }
        }
    }

    /** z(Lk0/e;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int z(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.TimelineTerminal_N87) arg1).r0(arg2, arg3, arg4);
        return iA0;
    }

    /** z0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int z0(Object self, Object basePrefsAdapter, Object name, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) name).$hashCode();
                    switch (i0) {
                        case -1726071238: block = 23; continue;
                        case -932968223: block = 20; continue;
                        case -723014803: block = 17; continue;
                        case -134703504: block = 14; continue;
                        case 307141508: block = 11; continue;
                        case 657308277: block = 8; continue;
                        case 1029500569: block = 5; continue;
                        case 1838847195: block = 2; continue;
                    }
                case 1:
                    block = 24; continue;
                case 2:
                    o0 = "VpnIpv4Address";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 24; continue;
                case 4:
                    o0 = "ipv4_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 5:
                    o0 = "VpnIpv6Address";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 24; continue;
                case 7:
                    o0 = "ipv6_address";
                    name = ((api.c4.DeserializedJsonView) view).p(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).t0(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 8:
                    o0 = "VpnForceIPv4ComplexRoute";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 24; continue;
                case 10:
                    o0 = "force_ipv4_complex_route";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 11:
                    o0 = "VpnForceIPv4DefaultRoute";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    o0 = "force_ipv4_default_route";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 14:
                    o0 = "VpnIncludeGateway";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    o0 = "include_gateway";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 17:
                    o0 = "VpnWritePcap";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 24; continue;
                case 19:
                    o0 = "write_pcap";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 20:
                    o0 = "VpnAutoPauseVpn";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    o0 = "vpn_auto_pause";
                    name = ((api.c4.DeserializedJsonView) view).g(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).V(basePrefsAdapter, o0, name);
                    block = 26; continue;
                case 23:
                    o0 = "VpnMtu";
                    i0 = ((api.java.lang.String) name).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    iA1 = 0;
                    basePrefsAdapter = null;
                    block = 26; continue;
                case 25:
                    o0 = "mtu";
                    name = ((api.c4.DeserializedJsonView) view).b(name);
                    iA1 = ((api.k0.TimelineTerminal_N87) self).h0(basePrefsAdapter, o0, name);
                case 26:
                    return iA1;
            }
        }
    }

    /** E(Ljava/lang/String;)LL1/a; */
    public static Object E(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -841968682: block = 17; continue;
                        case 68476: block = 14; continue;
                        case 2255364: block = 11; continue;
                        case 752400547: block = 8; continue;
                        case 828390253: block = 5; continue;
                        case 897966129: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "ThreeHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.ThreeHours;
                    block = 20; continue;
                case 5:
                    o0 = "SixHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.SixHours;
                    block = 20; continue;
                case 8:
                    o0 = "TwoDays";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.TwoDays;
                    block = 20; continue;
                case 11:
                    o0 = "Hour";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.Hour;
                    block = 20; continue;
                case 14:
                    o0 = "Day";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.Day;
                    block = 20; continue;
                case 17:
                    o0 = "TwelveHours";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.L1.AutoUpdatePeriod_N93_3707ec4543.TwelveHours;
                case 20:
                    return string;
            }
        }
    }

    /** F(Ljava/lang/String;)LL1/b; */
    public static Object F(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -429709356: block = 10; continue;
                        case 1313264398: block = 7; continue;
                        case 1743775404: block = 4; continue;
                        case 1803529904: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    o0 = "REFUSED";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 3:
                    string = api.L1.BlockingMode_N93_3707ec4543.REFUSED;
                    block = 13; continue;
                case 4:
                    o0 = "UNSPECIFIED_ADDRESS";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.BlockingMode_N93_3707ec4543.UNSPECIFIED_ADDRESS;
                    block = 13; continue;
                case 7:
                    o0 = "NXDOMAIN";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.BlockingMode_N93_3707ec4543.NXDOMAIN;
                    block = 13; continue;
                case 10:
                    o0 = "ADDRESS";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.BlockingMode_N93_3707ec4543.ADDRESS;
                case 13:
                    return string;
            }
        }
    }

    /** G(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N93/ClientHelloSplitStrategy_N93_9cf44d868c; */
    public static Object G(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1813962579: block = 17; continue;
                        case -256157565: block = 14; continue;
                        case -120101967: block = 11; continue;
                        case 67893076: block = 8; continue;
                        case 551792564: block = 5; continue;
                        case 1310089267: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "TcpFixed";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.TcpFixed;
                    block = 20; continue;
                case 5:
                    o0 = "SniStart";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniStart;
                    block = 20; continue;
                case 8:
                    o0 = "Fixed";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.Fixed;
                    block = 20; continue;
                case 11:
                    o0 = "SniRandom";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniRandom;
                    block = 20; continue;
                case 14:
                    o0 = "SniMiddle";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniMiddle;
                    block = 20; continue;
                case 17:
                    o0 = "SniEnd";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c.SniEnd;
                case 20:
                    return string;
            }
        }
    }

    /** H(Ljava/lang/String;)LL1/c; */
    public static Object H(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1394683958: block = 11; continue;
                        case -294458006: block = 8; continue;
                        case 80981793: block = 5; continue;
                        case 752492526: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    o0 = "AllTime";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    string = api.L1.DatePeriod_N93_3707ec4543.AllTime;
                    block = 14; continue;
                case 5:
                    o0 = "Today";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    string = api.L1.DatePeriod_N93_3707ec4543.Today;
                    block = 14; continue;
                case 8:
                    o0 = "LastMonth";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    string = api.L1.DatePeriod_N93_3707ec4543.LastMonth;
                    block = 14; continue;
                case 11:
                    o0 = "LastWeek";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    string = null;
                    block = 14; continue;
                case 13:
                    string = api.L1.DatePeriod_N93_3707ec4543.LastWeek;
                case 14:
                    return string;
            }
        }
    }

    /** I(Ljava/lang/String;)LL1/d; */
    public static Object I(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Automatic";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543.Automatic;
                    block = 5; continue;
                case 2:
                    o0 = "CustomDns";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.DnsBootstrapUpstreamsType_N93_3707ec4543.CustomDns;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** J(Ljava/lang/String;)LL1/e; */
    public static Object J(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -679469096;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = -617328117;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x252358;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "None";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.None;
                    block = 12; continue;
                case 7:
                    o0 = "Automatic";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.Automatic;
                    block = 12; continue;
                case 9:
                    o0 = "CustomDns";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.DnsFallbackUpstreamsType_N93_3707ec4543.CustomDns;
                case 12:
                    return string;
            }
        }
    }

    /** K(Ljava/lang/String;)LL1/o; */
    public static Object K(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "FilterOnTheFly";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.FilterSecureDnsType_N93_3707ec4543.FilterOnTheFly;
                    block = 5; continue;
                case 2:
                    o0 = "RedirectToDnsProxy";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.FilterSecureDnsType_N93_3707ec4543.RedirectToDnsProxy;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** L(Ljava/lang/String;)LL1/s; */
    public static Object L(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -2063502841;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -1017545527;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x4841ef0b;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "MostRequested";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostRequested;
                    block = 13; continue;
                case 7:
                    o0 = "MostBlocked";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostBlocked;
                    block = 13; continue;
                case 10:
                    o0 = "MostTracked";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.GroupedStatisticsSortedBy_N93_3707ec4543.MostTracked;
                case 13:
                    return string;
            }
        }
    }

    /** M(Ljava/lang/String;)LL1/t; */
    public static Object M(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AllExceptDomainsFromList";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.HttpsFilteringMode_N93_3707ec4543.AllExceptDomainsFromList;
                    block = 5; continue;
                case 2:
                    o0 = "OnlyDomainsFromList";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.HttpsFilteringMode_N93_3707ec4543.OnlyDomainsFromList;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** N(Ljava/lang/String;)LL1/v; */
    public static Object N(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Default";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    string = api.L1.LogLevel_N93_3707ec4543.Default;
                    block = 5; continue;
                case 2:
                    o0 = "Debug";
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(string, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    string = api.L1.LogLevel_N93_3707ec4543.Debug;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    string = null;
                case 5:
                    return string;
            }
        }
    }

    /** O(Ljava/lang/String;)LL1/w; */
    public static Object O(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -851952246;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x101cc;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x291f55;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "WiFi";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.WiFi;
                    block = 12; continue;
                case 7:
                    o0 = "Any";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.Any;
                    block = 12; continue;
                case 9:
                    o0 = "Cellular";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.NetworkTypeForUI_N93_3707ec4543.Cellular;
                case 12:
                    return string;
            }
        }
    }

    /** P(Ljava/lang/String;)LL1/G; */
    public static Object P(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -643608097;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x50138628;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 0x752619a9;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "LocalVpn";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 5:
                    string = api.L1.RoutingMode_N93_3707ec4543.LocalVpn;
                    block = 12; continue;
                case 6:
                    o0 = "ManualProxy";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    string = api.L1.RoutingMode_N93_3707ec4543.ManualProxy;
                    block = 12; continue;
                case 9:
                    o0 = "AutoProxy";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    string = null;
                    block = 12; continue;
                case 11:
                    string = api.L1.RoutingMode_N93_3707ec4543.AutoProxy;
                case 12:
                    return string;
            }
        }
    }

    /** Q(Ljava/lang/String;)LL1/H; */
    public static Object Q(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1654014959: block = 17; continue;
                        case 2070624: block = 14; continue;
                        case 63946235: block = 11; continue;
                        case 85186592: block = 8; continue;
                        case 1774242234: block = 5; continue;
                        case 2138589785: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "Google";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    string = api.L1.SearchEngine_N93_3707ec4543.Google;
                    block = 20; continue;
                case 5:
                    o0 = "DuckDuckGo";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    string = api.L1.SearchEngine_N93_3707ec4543.DuckDuckGo;
                    block = 20; continue;
                case 8:
                    o0 = "Yahoo";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    string = api.L1.SearchEngine_N93_3707ec4543.Yahoo;
                    block = 20; continue;
                case 11:
                    o0 = "Baidu";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    string = api.L1.SearchEngine_N93_3707ec4543.Baidu;
                    block = 20; continue;
                case 14:
                    o0 = "Bing";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    string = api.L1.SearchEngine_N93_3707ec4543.Bing;
                    block = 20; continue;
                case 17:
                    o0 = "Yandex";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    string = null;
                    block = 20; continue;
                case 19:
                    string = api.L1.SearchEngine_N93_3707ec4543.Yandex;
                case 20:
                    return string;
            }
        }
    }

    /** R(Ljava/lang/String;)LL1/K; */
    public static Object R(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    switch (i0) {
                        case -1803461041: block = 11; continue;
                        case 2122646: block = 8; continue;
                        case 73417974: block = 5; continue;
                        case 657699568: block = 2; continue;
                    }
                case 1:
                    block = 13; continue;
                case 2:
                    o0 = "SystemDynamic";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    string = api.L1.Theme_N93_3707ec4543.SystemDynamic;
                    block = 14; continue;
                case 5:
                    o0 = "Light";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    string = api.L1.Theme_N93_3707ec4543.Light;
                    block = 14; continue;
                case 8:
                    o0 = "Dark";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    string = api.L1.Theme_N93_3707ec4543.Dark;
                    block = 14; continue;
                case 11:
                    o0 = "System";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    string = api.L1.Theme_N93_3707ec4543.System;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    string = null;
                case 14:
                    return string;
            }
        }
    }

    /** S(Ljava/lang/String;)LL1/L; */
    public static Object S(Object self, Object string) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) string).$hashCode();
                    i1 = -1539719193;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -684760187;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x1f8a10;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "Beta";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Beta;
                    block = 13; continue;
                case 7:
                    o0 = "Nightly";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Nightly;
                    block = 13; continue;
                case 10:
                    o0 = "Release";
                    iA1 = ((api.java.lang.String) string).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    string = null;
                    block = 13; continue;
                case 12:
                    string = api.L1.UpdateChannel_N93_3707ec4543.Release;
                case 13:
                    return string;
            }
        }
    }

    /** Z(Ll4/c;Ljava/lang/String;)Z */
    public static int Z(Object self, Object storageFsAdapter, Object path) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k0.TimelineZipTerminal) self).k(path);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.k0.BaseTimelineTerminal) self).d(path, o0, storageFsAdapter);
                    return iA1;
                case 2:
                    iA1 = 0;
                    storageFsAdapter = null;
                    return iA1;
            }
        }
    }

    /** c(Landroid/net/Uri;)LL/j; */
    public static Object c(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = api.L.ImpExMigrationStorageImpl.$allocate();
                    o1 = ((api.k0.TimelineTerminal_N87) self).fsAdapter;
                    o2 = ((api.k0.TimelineTerminal_N87) self).threading;
                    ((api.L.ImpExMigrationStorageImpl) o0).$init(o1, o2);
                case 1:
                    try {
                        o1 = ((api.L.ImpExMigrationStorageImpl) o0).b();
                        o2 = ((api.n4.AdapterFactory) o1).d();
                        o3 = api.o4.PreferencesInfo$a.$allocate();
                        o4 = "base";
                        o5 = ((api.k0.TimelineTerminal_N87) self).context;
                        ((api.o4.PreferencesInfo$a) o3).$init(o4, o5);
                        o3 = ((api.n4.AdapterFactory) o1).e(o3);
                        i4 = ((api.k0.TimelineZipTerminal) self).i(uri);
                        if (i4 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.k0.TimelineTerminal_N87.p;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to load ZIP structure from URI: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(uri);
                        uri = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).error(uri);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.k0.TimelineZipTerminal) self).e();
                    return o0;
                case 4:
                    uri = caughtError;
                    block = 16; continue;
                case 5:
                    try {
                        uri = api.k0.TimelineTerminal_N87$e.e;
                        uri = ((api.k0.TimelineZipTerminal) self).f(uri);
                        uri = api.f7.q.n0(uri);
                        uri = bridge.Runtime.cast(uri, api.r4.ZipEntryInfo.class);
                        if (uri == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        uri = ((api.r4.ZipEntryInfo) uri).a();
                        uri = ((api.k0.TimelineZipTerminal) self).k(uri);
                        if (uri == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.k0.TimelineTerminal_N87) self).jsonSerializer;
                        o5 = api.N.Manifest_V2.$allocate();
                        ((api.N.Manifest_V2) o5).$init();
                        uri = ((api.X3.JsonSerializer) o4).b(uri, o5);
                        uri = bridge.Runtime.cast(uri, api.N.Manifest_V2.class);
                        ((api.k0.TimelineTerminal_N87) self).y0(uri, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        uri = "json";
                        uri = ((api.k0.TimelineZipTerminal) self).g(uri);
                        uri = ((api.java.lang.Iterable) uri).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i4 = ((api.java.util.Iterator) uri).hasNext();
                        if (i4 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o4 = ((api.java.util.Iterator) uri).next();
                        o4 = bridge.Runtime.cast(o4, api.r4.ZipEntryInfo.class);
                        o5 = api.java.io.File.$allocate();
                        o6 = ((api.r4.ZipEntryInfo) o4).a();
                        ((api.java.io.File) o5).$init(o6);
                        o5 = api.q7.i.m(o5);
                        o6 = api.B5.FileType.Json;
                        o6 = ((api.B5.FileType) o6).getExtension();
                        i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                        if (i5 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.r4.ZipEntryInfo) o4).a();
                        o4 = ((api.k0.TimelineZipTerminal) self).k(o4);
                        if (o4 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        ((api.k0.TimelineTerminal_N87) self).T(o1, o2, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    block = 9; continue;
                case 15:
                    ((api.k0.TimelineZipTerminal) self).e();
                    return o0;
                case 16:
                    ((api.k0.TimelineZipTerminal) self).e();
                    throw (Throwable) uri;
            }
        }
    }

    /** o0(Lo4/b;Lk0/e$b;Ljava/util/Map;)Z */
    public static int o0(Object self, Object basePrefsAdapter, Object strategy, Object map) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = basePrefsAdapter;
                    o2 = api.f7.L.w(map);
                    o3 = api.e4.StorageKeyImpl.$allocate();
                    o4 = "filtering_permissions_list";
                    ((api.e4.StorageKeyImpl) o3).$init(o4);
                    o5 = api.k0.TimelineTerminal_N87$Q.$allocate();
                    ((api.k0.TimelineTerminal_N87$Q) o5).$init(o0);
                    i6 = 0;
                    o6 = null;
                    o3 = ((api.o4.PreferencesAdapter) o1).c(o3, o6, o5);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    o3 = api.f7.q.b1(o3);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                case 4:
                    o5 = api.k0.TimelineTerminal_N87$P.$allocate();
                    o7 = strategy;
                    ((api.k0.TimelineTerminal_N87$P) o5).$init(o7);
                    o7 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 6:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.class);
                    o9 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o8).getPackageNames();
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 7:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 10; continue; }
                case 8:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.Map) o2).containsKey(o10);
                    if (i11 == 0) { block = 7; continue; }
                case 9:
                    o9 = ((api.java.util.Map) o2).get(o10);
                    block = 11; continue;
                case 10:
                    o9 = o6;
                case 11:
                    ((api.kotlin.jvm.functions.Function2) o5).invoke(o8, o9);
                    o8 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o8).getPackageNames();
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 12:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 5; continue; }
                case 13:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Map) o2).remove(o9);
                    block = 12; continue;
                case 14:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 15:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o7).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Boolean.class);
                    o15 = api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.$allocate();
                    o10 = api.f7.q.e(o8);
                    i14 = 14;
                    i8 = 0;
                    o8 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = o15;
                    strategy = o2;
                    o2 = o15;
                    o15 = o8;
                    ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.kotlin.jvm.functions.Function2) o5).invoke(o2, o7);
                    ((api.java.util.Collection) o6).add(o2);
                    o2 = strategy;
                    block = 15; continue;
                case 17:
                    ((api.java.util.List) o3).addAll(o6);
                    o2 = api.e4.StorageKeyImpl.$allocate();
                    ((api.e4.StorageKeyImpl) o2).$init(o4);
                    o4 = ((api.e4.StorageKeyImpl) o2).getValue();
                    o5 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o5).$init(o3);
                    ((api.k0.TimelineTerminal_N87) o0).j0(o1, o4, o5);
                    i1 = ((api.o4.PreferencesAdapter) o1).l(o2);
                    return i1;
            }
        }
    }
}
