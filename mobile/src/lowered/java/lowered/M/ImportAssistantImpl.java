package lowered.M;

/** ImportAssistantImpl.kt (M.f) */
public final class ImportAssistantImpl {
    /** LM/f$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Lo4/d; */
    public Object preferencesInfoFactory;
    /** LQ/b; */
    public Object converter;
    /** LE1/U; */
    public Object storageFactory;
    /** LD/d; */
    public Object filteringDataResolver;
    /** Lj1/a; */
    public Object uiSettingsDataResolver;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.ImportAssistantImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M.ImportAssistantImpl$a) o0).$init(o1);
        api.M.ImportAssistantImpl.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.M.ImportAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.M.ImportAssistantImpl.h = o0;
        return;
    }

    /** <init>(Lo4/d;LQ/b;LE1/U;LD/d;Lj1/a;LX3/c;)V */
    public static void initialize(Object self, Object preferencesInfoFactory, Object converter, Object storageFactory, Object filteringDataResolver, Object uiSettingsDataResolver, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "preferencesInfoFactory";
        api.kotlin.jvm.internal.Intrinsics.g(preferencesInfoFactory, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
        o0 = "storageFactory";
        api.kotlin.jvm.internal.Intrinsics.g(storageFactory, o0);
        o0 = "filteringDataResolver";
        api.kotlin.jvm.internal.Intrinsics.g(filteringDataResolver, o0);
        o0 = "uiSettingsDataResolver";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsDataResolver, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M.ImportAssistantImpl) self).preferencesInfoFactory = preferencesInfoFactory;
        ((api.M.ImportAssistantImpl) self).converter = converter;
        ((api.M.ImportAssistantImpl) self).storageFactory = storageFactory;
        ((api.M.ImportAssistantImpl) self).filteringDataResolver = filteringDataResolver;
        ((api.M.ImportAssistantImpl) self).uiSettingsDataResolver = uiSettingsDataResolver;
        ((api.M.ImportAssistantImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** c(LM/f;)LX3/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.M.ImportAssistantImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** a(LL/j;)LL/d; */
    public static Object a(Object self, Object impexStorage) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "impexStorage";
        api.kotlin.jvm.internal.Intrinsics.g(impexStorage, o0);
        o0 = api.L.DataToImpEx.$allocate();
        ((api.L.DataToImpEx) o0).$init();
        impexStorage = ((api.L.ImpExMigrationStorage) impexStorage).b();
        o1 = ((api.M.ImportAssistantImpl) self).preferencesInfoFactory;
        o2 = "base";
        o1 = ((api.o4.PreferencesInfoFactory) o1).a(o2);
        o7 = ((api.n4.AdapterFactory) impexStorage).e(o1);
        o1 = ((api.M.ImportAssistantImpl) self).preferencesInfoFactory;
        o2 = "localizations";
        o1 = ((api.o4.PreferencesInfoFactory) o1).a(o2);
        o1 = ((api.n4.AdapterFactory) impexStorage).e(o1);
        impexStorage = ((api.n4.AdapterFactory) impexStorage).d();
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o6 = ((api.E1.StorageFactory) o2).h(o7);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).b(o7);
        o3 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o3 = ((api.E1.StorageFactory) o3).r(o7);
        ((api.M.ImportAssistantImpl) self).s(o0, o2, o3);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).f(o7);
        ((api.M.ImportAssistantImpl) self).o(o0, o2);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).q(o7);
        ((api.M.ImportAssistantImpl) self).d(o0, o2);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).s(o7);
        ((api.M.ImportAssistantImpl) self).e(o0, o2);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).i(o7);
        ((api.M.ImportAssistantImpl) self).j(o0, o2);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).n(o7);
        ((api.M.ImportAssistantImpl) self).k(o0, o2, o6);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o2 = ((api.E1.StorageFactory) o2).j(o7);
        ((api.M.ImportAssistantImpl) self).l(o0, o2);
        o2 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o1 = ((api.E1.StorageFactory) o2).p(o1);
        ((api.M.ImportAssistantImpl) self).m(o0, o1);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o1 = ((api.E1.StorageFactory) o1).o(o7);
        ((api.M.ImportAssistantImpl) self).n(o0, o1);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o1 = ((api.E1.StorageFactory) o1).d(o7, impexStorage);
        ((api.M.ImportAssistantImpl) self).q(o0, o1);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o1 = ((api.E1.StorageFactory) o1).c(o7);
        ((api.M.ImportAssistantImpl) self).r(o0, o1);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o1 = ((api.E1.StorageFactory) o1).m(o7, impexStorage);
        ((api.M.ImportAssistantImpl) self).g(o0, o1, impexStorage);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o3 = ((api.E1.StorageFactory) o1).g(o7);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o4 = ((api.E1.StorageFactory) o1).a(o7);
        o1 = self;
        o2 = o0;
        o5 = impexStorage;
        ((api.M.ImportAssistantImpl) o1).i(o2, o3, o4, o5, o6);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o3 = ((api.E1.StorageFactory) o1).k(o7);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o4 = ((api.E1.StorageFactory) o1).t(o7);
        o1 = ((api.M.ImportAssistantImpl) self).storageFactory;
        o5 = ((api.E1.StorageFactory) o1).v(o7);
        o1 = self;
        o6 = impexStorage;
        ((api.M.ImportAssistantImpl) o1).f(o2, o3, o4, o5, o6);
        impexStorage = ((api.M.ImportAssistantImpl) self).storageFactory;
        impexStorage = ((api.E1.StorageFactory) impexStorage).u(o7);
        ((api.M.ImportAssistantImpl) self).u(o0, impexStorage);
        impexStorage = ((api.M.ImportAssistantImpl) self).storageFactory;
        impexStorage = ((api.E1.StorageFactory) impexStorage).e(o7);
        ((api.M.ImportAssistantImpl) self).t(o0, impexStorage);
        impexStorage = ((api.M.ImportAssistantImpl) self).storageFactory;
        impexStorage = ((api.E1.StorageFactory) impexStorage).l(o7);
        ((api.M.ImportAssistantImpl) self).p(o0, impexStorage);
        ((api.M.ImportAssistantImpl) self).h(o0, o7);
        return o0;
    }

    /** b(LL/d;Lg0/b;Lc0/b;LR/b;LS/a;LX/b;LY/b;LZ/b;La0/b;Lb0/b;Le0/b;Lf0/b;LU/d;LV/d;LT/d;Li0/b;Lh0/b;Ld0/a;LW/b;)V */
    public static void b(Object self, Object data, Object settingsImpexParamsApplier, Object plusSettingsImpexParamsApplier, Object automationSettingsImpexParamsApplier, Object conflictCaseImpexParamsApplier, Object firewallSettingsImpexParamsApplier, Object httpsFilteringSettingsImpexParamsApplier, Object integrationSettingsImpexParamsApplier, Object localizationSettingsImpexParamsApplier, Object outboundProxySettingsImpexParamsApplier, Object protectionSettingsImpexParamsApplier, Object samsungPaySettingsImpexParamsApplier, Object extensionsSettingsImpexParamsApplier, Object filteringSettingsImpexParamsApplier, Object dnsSettingsImpexParamsApplier, Object vpnSettingsImpexParamsApplier, Object uiSettingsImpexParamsApplier, Object privateBrowserImpexParamsApplier, Object filteringLogImpexParamsApplier) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o0 = settingsImpexParamsApplier;
        o1 = plusSettingsImpexParamsApplier;
        o2 = automationSettingsImpexParamsApplier;
        o3 = conflictCaseImpexParamsApplier;
        o4 = firewallSettingsImpexParamsApplier;
        o5 = httpsFilteringSettingsImpexParamsApplier;
        o6 = integrationSettingsImpexParamsApplier;
        o7 = localizationSettingsImpexParamsApplier;
        o8 = outboundProxySettingsImpexParamsApplier;
        o9 = protectionSettingsImpexParamsApplier;
        o10 = samsungPaySettingsImpexParamsApplier;
        o11 = extensionsSettingsImpexParamsApplier;
        o12 = filteringSettingsImpexParamsApplier;
        o13 = dnsSettingsImpexParamsApplier;
        o14 = vpnSettingsImpexParamsApplier;
        o15 = uiSettingsImpexParamsApplier;
        o15 = "data";
        o14 = data;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o15);
        o15 = "settingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o15);
        o15 = "plusSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o15);
        o15 = "automationSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o15);
        o15 = "conflictCaseImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o15);
        o15 = "firewallSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o15);
        o15 = "httpsFilteringSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o15);
        o15 = "integrationSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o15);
        o15 = "localizationSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o15);
        o15 = "outboundProxySettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o15);
        o15 = "protectionSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o15);
        o15 = "samsungPaySettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o15);
        o15 = "extensionsSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o15);
        o15 = "filteringSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o15);
        o15 = "dnsSettingsImpexParamsApplier";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o15);
        o15 = "vpnSettingsImpexParamsApplier";
        o14 = vpnSettingsImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o15);
        o15 = "uiSettingsImpexParamsApplier";
        o14 = uiSettingsImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o15);
        o15 = "privateBrowserImpexParamsApplier";
        o14 = privateBrowserImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o15);
        o15 = "filteringLogImpexParamsApplier";
        o14 = filteringLogImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o15);
        o15 = ((api.L.DataToImpEx) data).p();
        ((api.Q.ImpexParamsApplier) o0).nb(o15);
        o0 = ((api.L.DataToImpEx) data).l();
        ((api.Q.ImpexParamsApplier) o1).nb(o0);
        o0 = ((api.L.DataToImpEx) data).a();
        ((api.Q.ImpexParamsApplier) o2).nb(o0);
        o0 = ((api.L.DataToImpEx) data).b();
        ((api.Q.ImpexParamsApplier) o3).nb(o0);
        o0 = ((api.L.DataToImpEx) data).g();
        ((api.Q.ImpexParamsApplier) o4).nb(o0);
        o0 = ((api.L.DataToImpEx) data).h();
        ((api.Q.ImpexParamsApplier) o5).nb(o0);
        o0 = ((api.L.DataToImpEx) data).i();
        ((api.Q.ImpexParamsApplier) o6).nb(o0);
        o0 = ((api.L.DataToImpEx) data).j();
        ((api.Q.ImpexParamsApplier) o7).nb(o0);
        o0 = ((api.L.DataToImpEx) data).k();
        ((api.Q.ImpexParamsApplier) o8).nb(o0);
        o0 = ((api.L.DataToImpEx) data).n();
        ((api.Q.ImpexParamsApplier) o9).nb(o0);
        o0 = ((api.L.DataToImpEx) data).o();
        ((api.Q.ImpexParamsApplier) o10).nb(o0);
        o0 = ((api.L.DataToImpEx) data).d();
        ((api.Q.ImpexParamsApplier) o11).nb(o0);
        o0 = ((api.L.DataToImpEx) data).f();
        ((api.Q.ImpexParamsApplier) o12).nb(o0);
        o0 = ((api.L.DataToImpEx) data).c();
        ((api.Q.ImpexParamsApplier) o13).nb(o0);
        o0 = ((api.L.DataToImpEx) data).r();
        o1 = vpnSettingsImpexParamsApplier;
        o2 = uiSettingsImpexParamsApplier;
        ((api.Q.ImpexParamsApplier) o1).nb(o0);
        o0 = ((api.L.DataToImpEx) data).q();
        ((api.Q.ImpexParamsApplier) o2).nb(o0);
        o0 = ((api.L.DataToImpEx) data).m();
        o1 = privateBrowserImpexParamsApplier;
        o2 = o14;
        ((api.Q.ImpexParamsApplier) o1).nb(o0);
        o0 = ((api.L.DataToImpEx) data).e();
        ((api.Q.ImpexParamsApplier) o2).nb(o0);
        return;
    }

    /** d(LL/d;LE1/a;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R.AutomationSettingsImpExData.$allocate();
        o1 = ((api.E1.AutomationSettingsStorage) arg2).N2();
        arg2 = ((api.E1.AutomationSettingsStorage) arg2).J();
        ((api.R.AutomationSettingsImpExData) o0).$init(o1, arg2);
        ((api.L.DataToImpEx) arg1).s(o0);
        return;
    }

    /** e(LL/d;LE1/c;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.S.ConflictCaseSettingsImpExData.$allocate();
        arg2 = ((api.E1.ConflictCaseSettingsStorage) arg2).a();
        ((api.S.ConflictCaseSettingsImpExData) o0).$init(arg2);
        ((api.L.DataToImpEx) arg1).t(o0);
        return;
    }

    /** f(LL/d;LE1/l;LE1/i;LH3/f;Ll4/c;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.DnsFiltersStorage) arg3).e();
                    i1 = 10;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i3 = api.f7.q.x(o0, i1);
                    i3 = api.f7.L.d(i3);
                    i4 = 16;
                    i3 = api.z7.l.c(i3, i4);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.o1.DnsFilterMeta.class);
                    i5 = ((api.o1.DnsFilterMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Map) o4).put(o5, o3);
                    block = 2; continue;
                case 4:
                    o0 = api.M.ImportAssistantImpl.h;
                    o3 = "Failed to get filters meta";
                    ((api.C3.Logger) o0).error(o3);
                    o4 = o2;
                case 5:
                    o0 = ((api.E1.DnsFiltersStorage) arg3).b();
                    if (o0 == null) { block = 22; continue; }
                case 6:
                    o3 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.Filter.class);
                    o6 = self;
                    o7 = ((api.M.ImportAssistantImpl) o6).filteringDataResolver;
                    o8 = ((api.p1.Filter) o5).getGroup();
                    o7 = ((api.D.FilteringDataResolver) o7).a(o8);
                    ((api.p1.Filter) o5).setGroup(o7);
                    block = 7; continue;
                case 9:
                    o6 = self;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 18; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.Filter.class);
                    if (o4 == null) { block = 15; continue; }
                case 12:
                    i7 = ((api.p1.Filter) o5).getId();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    o7 = ((api.java.util.Map) o4).get(o7);
                    o7 = bridge.Runtime.cast(o7, api.o1.DnsFilterMeta.class);
                    if (o7 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o8 = api.o1.DnsFilterWithMeta.$allocate();
                    ((api.o1.DnsFilterWithMeta) o8).$init(o5, o7);
                    block = 16; continue;
                case 15:
                    o7 = api.M.ImportAssistantImpl.h;
                    i5 = ((api.p1.Filter) o5).getId();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Failed to get DNS filter meta with id ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(i5);
                    o5 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.C3.Logger) o7).error(o5);
                    o8 = o2;
                case 16:
                    if (o8 == null) { block = 10; continue; }
                case 17:
                    ((api.java.util.Collection) o3).add(o8);
                    block = 10; continue;
                case 18:
                    o2 = api.java.util.ArrayList.$allocate();
                    i0 = api.f7.q.x(o3, i1);
                    ((api.java.util.ArrayList) o2).$init(i0);
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.o1.DnsFilterWithMeta.class);
                    o3 = ((api.l4.FileSystemAdapter) arg5).s();
                    o4 = api.L.CurrentImpExMigrationFileLayout.a;
                    i5 = ((api.o1.DnsFilterWithMeta) o1).b();
                    o4 = ((api.L.CurrentImpExMigrationFileLayout) o4).a(i5);
                    o3 = ((api.l4.Url) o3).b(o4);
                    o3 = ((api.l4.Url) o3).a();
                    o1 = api.e7.Tuples$t.a(o1, o3);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 19; continue;
                case 21:
                    o30 = o2;
                    block = 23; continue;
                case 22:
                    o6 = self;
                    o0 = api.M.ImportAssistantImpl.h;
                    o1 = "Failed to get DNS filters with paths";
                    ((api.C3.Logger) o0).error(o1);
                    block = 21; continue;
                case 23:
                    o0 = api.T.DnsSettingsImpExData.$allocate();
                    o7 = o0;
                    o8 = ((api.E1.DnsSettingsStorage) arg2).d2();
                    o9 = ((api.E1.DnsSettingsStorage) arg2).i3();
                    o10 = ((api.H3.DnsServersStorage) arg4).y3();
                    o12 = ((api.H3.DnsServersStorage) arg4).N1();
                    o13 = ((api.H3.DnsServersStorage) arg4).w3();
                    o14 = ((api.E1.DnsSettingsStorage) arg2).X1();
                    o15 = ((api.E1.DnsSettingsStorage) arg2).J0();
                    o16 = ((api.E1.DnsSettingsStorage) arg2).L();
                    o17 = ((api.E1.DnsSettingsStorage) arg2).P();
                    o18 = ((api.E1.DnsSettingsStorage) arg2).x2();
                    o19 = ((api.E1.DnsSettingsStorage) arg2).J1();
                    o20 = ((api.E1.DnsSettingsStorage) arg2).m3();
                    o21 = ((api.E1.DnsSettingsStorage) arg2).t();
                    o22 = ((api.E1.DnsSettingsStorage) arg2).f1();
                    o23 = ((api.E1.DnsSettingsStorage) arg2).W();
                    o24 = ((api.E1.DnsSettingsStorage) arg2).B();
                    o25 = ((api.E1.DnsSettingsStorage) arg2).W1();
                    o26 = ((api.E1.DnsFiltersStorage) arg3).d();
                    o27 = ((api.E1.DnsFiltersStorage) arg3).a();
                    o28 = ((api.E1.DnsFiltersStorage) arg3).c();
                    o29 = ((api.E1.DnsSettingsStorage) arg2).A0();
                    o31 = ((api.E1.DnsSettingsStorage) arg2).r0();
                    o32 = ((api.E1.DnsSettingsStorage) arg2).U();
                    o33 = ((api.E1.DnsSettingsStorage) arg2).r1();
                    o34 = ((api.E1.DnsSettingsStorage) arg2).G();
                    o35 = ((api.E1.DnsSettingsStorage) arg2).M2();
                    o36 = ((api.E1.DnsSettingsStorage) arg2).i2();
                    o37 = ((api.E1.DnsSettingsStorage) arg2).L2();
                    o38 = ((api.E1.DnsSettingsStorage) arg2).B1();
                    o39 = ((api.E1.DnsSettingsStorage) arg2).E3();
                    o40 = ((api.E1.DnsSettingsStorage) arg2).R();
                    i11 = 0;
                    o11 = null;
                    ((api.T.DnsSettingsImpExData) o7).$init(o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40);
                    o1 = arg1;
                    ((api.L.DataToImpEx) o1).u(o0);
                    return;
            }
        }
    }

    /** g(LL/d;LE1/n;Ll4/c;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.ExtensionsSettingsStorage) arg2).d();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.z1.ExtensionInfo.class);
                    o4 = api.L.CurrentImpExMigrationFileLayout.a;
                    o5 = ((api.z1.ExtensionInfo) o3).c();
                    o5 = ((api.L.CurrentImpExMigrationFileLayout) o4).c(o5);
                    o6 = ((api.z1.ExtensionInfo) o3).e();
                    o4 = ((api.L.CurrentImpExMigrationFileLayout) o4).d(o6);
                    o6 = api.L.LegacyImpExStoragePaths.a;
                    o7 = ((api.z1.ExtensionInfo) o3).c();
                    o8 = ((api.z1.ExtensionInfo) o3).d();
                    o7 = ((api.L.LegacyImpExStoragePaths) o6).a(o7, o8);
                    o8 = ((api.z1.ExtensionInfo) o3).e();
                    o9 = ((api.z1.ExtensionInfo) o3).d();
                    o6 = ((api.L.LegacyImpExStoragePaths) o6).c(o8, o9);
                    o8 = ((api.l4.FileSystemAdapter) arg3).s();
                    o5 = ((api.l4.Url) o8).b(o5);
                    o8 = ((api.l4.FileSystemAdapter) arg3).s();
                    o4 = ((api.l4.Url) o8).b(o4);
                    o8 = ((api.l4.FileSystemAdapter) arg3).s();
                    o7 = ((api.l4.Url) o8).b(o7);
                    o8 = ((api.l4.FileSystemAdapter) arg3).s();
                    o6 = ((api.l4.Url) o8).b(o6);
                    o5 = ((api.l4.FileSystemAdapter) arg3).p(o5);
                    if (o5 != null) { block = 7; continue; }
                case 4:
                    o5 = ((api.l4.FileSystemAdapter) arg3).p(o7);
                    if (o5 != null) { block = 7; continue; }
                case 5:
                    o4 = api.M.ImportAssistantImpl.h;
                    o3 = ((api.z1.ExtensionInfo) o3).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to get meta content ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).error(o3);
                case 6:
                    o3 = o1;
                    block = 13; continue;
                case 7:
                    o4 = ((api.l4.FileSystemAdapter) arg3).p(o4);
                    if (o4 != null) { block = 10; continue; }
                case 8:
                    o4 = ((api.l4.FileSystemAdapter) arg3).p(o6);
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o4 = api.M.ImportAssistantImpl.h;
                    o3 = ((api.z1.ExtensionInfo) o3).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to get source content ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).error(o3);
                    block = 6; continue;
                case 10:
                    o6 = ((api.M.ImportAssistantImpl) self).converter;
                    o4 = ((api.Q.ImpExDataConverter) o6).b(o3, o4, o5);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    o4 = api.M.ImportAssistantImpl.h;
                    o3 = ((api.z1.ExtensionInfo) o3).d();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Failed to convert userscript ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).error(o3);
                    block = 6; continue;
                case 12:
                    o5 = ((api.M.ImportAssistantImpl) self).converter;
                    o3 = ((api.z1.ExtensionInfo) o3).d();
                    o3 = api.e7.Tuples$t.a(o4, o3);
                    o3 = api.f7.q.e(o3);
                    o3 = ((api.Q.ImpExDataConverter) o5).d(o3);
                    o3 = api.f7.q.l0(o3);
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                case 13:
                    if (o3 == null) { block = 2; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 2; continue;
                case 15:
                    o1 = o2;
                case 16:
                    arg3 = api.U.ExtensionsSettingsImpExData.$allocate();
                    arg2 = ((api.E1.ExtensionsSettingsStorage) arg2).V0();
                    ((api.U.ExtensionsSettingsImpExData) arg3).$init(arg2, o1);
                    ((api.L.DataToImpEx) arg1).v(arg3);
                    return;
            }
        }
    }

    /** h(LL/d;Lo4/b;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterRequestsTypes;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.G.FilterRequestType.Companion;
                    o4 = ((api.G.FilterRequestType$a) o5).a(o4);
                    if (o4 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 2; continue;
                case 5:
                    o1 = api.f7.q.d1(o3);
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    ((api.W.FilteringLogImpExData) o0).setFilterRequestTypes(o1);
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterRequestsOrigins;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    if (o1 == null) { block = 13; continue; }
                case 8:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 10:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.G.FilterRequestOrigin.Companion;
                    o4 = ((api.G.FilterRequestOrigin$a) o5).a(o4);
                    if (o4 == null) { block = 9; continue; }
                case 11:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 9; continue;
                case 12:
                    o1 = api.f7.q.d1(o3);
                    block = 14; continue;
                case 13:
                    o1 = o2;
                case 14:
                    ((api.W.FilteringLogImpExData) o0).setFilterRequestOrigins(o1);
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterEventTypes;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    if (o1 == null) { block = 20; continue; }
                case 15:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 16:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 19; continue; }
                case 17:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.G.FilterEventType.Companion;
                    o4 = ((api.G.FilterEventType$a) o5).a(o4);
                    if (o4 == null) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 16; continue;
                case 19:
                    o1 = api.f7.q.d1(o3);
                    block = 21; continue;
                case 20:
                    o1 = o2;
                case 21:
                    ((api.W.FilteringLogImpExData) o0).setFilterEventTypes(o1);
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterResourceTypes;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    if (o1 == null) { block = 32; continue; }
                case 22:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 31; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.M.ImportAssistantImpl$b.a;
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 25:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 28; continue; }
                case 26:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.d3.ResourceType.class);
                    o7 = ((api.java.lang.Enum) o7).name();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o4);
                    if (i7 == 0) { block = 25; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o6 = o2;
                case 29:
                    o6 = bridge.Runtime.cast(o6, api.d3.ResourceType.class);
                    if (o6 == null) { block = 23; continue; }
                case 30:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 23; continue;
                case 31:
                    o1 = api.f7.q.d1(o3);
                    block = 33; continue;
                case 32:
                    o1 = o2;
                case 33:
                    ((api.W.FilteringLogImpExData) o0).setFilterResourceTypes(o1);
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterApps;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    if (o1 == null) { block = 35; continue; }
                case 34:
                    o1 = api.f7.q.d1(o1);
                    block = 36; continue;
                case 35:
                    o1 = o2;
                case 36:
                    ((api.W.FilteringLogImpExData) o0).setFilterApps(o1);
                    o0 = ((api.L.DataToImpEx) arg1).e();
                    o1 = api.z1.StorageKey.FilterCompanies;
                    o1 = ((api.M.ImportAssistantImpl) self).v(arg2, o1);
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    o1 = api.f7.q.d1(o1);
                    block = 39; continue;
                case 38:
                    o1 = o2;
                case 39:
                    ((api.W.FilteringLogImpExData) o0).setFilterCompanies(o1);
                    arg1 = ((api.L.DataToImpEx) arg1).e();
                    o0 = api.z1.StorageKey.ShowUniqueUrlsOnly;
                    arg2 = ((api.o4.PreferencesAdapter) arg2).s(o0, o2);
                    ((api.W.FilteringLogImpExData) arg1).setShowUniqueUrlsOnly(arg2);
                    return;
            }
        }
    }

    /** i(LL/d;LE1/r;LE1/t;Ll4/c;LE1/p;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.FilteringPermissionsStorage) arg5).a();
                    o1 = ((api.E1.FiltersStorage) arg3).e();
                    i2 = 10;
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i4 = api.f7.q.x(o1, i2);
                    i4 = api.f7.L.d(i4);
                    i5 = 16;
                    i4 = api.z7.l.c(i4, i5);
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o5).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.p1.FilterMeta.class);
                    i6 = ((api.p1.FilterMeta) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.Map) o5).put(o6, o4);
                    block = 2; continue;
                case 4:
                    o1 = api.M.ImportAssistantImpl.h;
                    o4 = "Failed to get filters meta";
                    ((api.C3.Logger) o1).error(o4);
                    o5 = o3;
                case 5:
                    o1 = ((api.E1.FiltersStorage) arg3).b();
                    if (o1 == null) { block = 10; continue; }
                case 6:
                    o4 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.p1.Filter.class);
                    o7 = self;
                    o8 = ((api.M.ImportAssistantImpl) o7).filteringDataResolver;
                    o9 = ((api.p1.Filter) o6).getGroup();
                    o8 = ((api.D.FilteringDataResolver) o8).a(o9);
                    ((api.p1.Filter) o6).setGroup(o8);
                    block = 7; continue;
                case 9:
                    o7 = self;
                    block = 11; continue;
                case 10:
                    o7 = self;
                    o1 = o3;
                case 11:
                    i4 = 0;
                    o4 = null;
                    if (o1 == null) { block = 21; continue; }
                case 12:
                    i6 = ((api.java.util.Collection) o1).isEmpty();
                    i8 = 1;
                    i6 = i6 ^ i8;
                    if (i6 == 0) { block = 21; continue; }
                case 13:
                    i6 = ((api.java.util.Collection) o1).isEmpty();
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 16:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 20; continue; }
                case 17:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.p1.Filter.class);
                    o10 = ((api.p1.Filter) o9).getGroup();
                    o11 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    if (o10 == o11) { block = 16; continue; }
                case 18:
                    o9 = ((api.p1.Filter) o9).getGroup();
                    o10 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    if (o9 != o10) { block = 21; continue; }
                case 19:
                    block = 16; continue;
                case 20:
                    i4 = i8;
                case 21:
                    if (i4 == 0) { block = 33; continue; }
                case 22:
                    if (o1 == null) { block = 33; continue; }
                case 23:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o8 = ((api.java.lang.Iterable) o1).iterator();
                case 24:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 32; continue; }
                case 25:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.p1.Filter.class);
                    if (o5 == null) { block = 29; continue; }
                case 26:
                    i10 = ((api.p1.Filter) o9).getId();
                    o10 = api.java.lang.Integer.valueOf(i10);
                    o10 = ((api.java.util.Map) o5).get(o10);
                    o10 = bridge.Runtime.cast(o10, api.p1.FilterMeta.class);
                    if (o10 != null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o11 = api.p1.FilterWithMeta.$allocate();
                    ((api.p1.FilterWithMeta) o11).$init(o9, o10);
                    block = 30; continue;
                case 29:
                    o10 = api.M.ImportAssistantImpl.h;
                    i9 = ((api.p1.Filter) o9).getId();
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    o12 = "Failed to get annoyances or social filter with meta with id ";
                    ((api.java.lang.StringBuilder) o11).append(o12);
                    ((api.java.lang.StringBuilder) o11).append(i9);
                    o9 = ((api.java.lang.StringBuilder) o11).$toString();
                    ((api.C3.Logger) o10).error(o9);
                    o11 = o3;
                case 30:
                    if (o11 == null) { block = 24; continue; }
                case 31:
                    ((api.java.util.Collection) o6).add(o11);
                    block = 24; continue;
                case 32:
                    o55 = o6;
                    block = 34; continue;
                case 33:
                    o55 = o3;
                case 34:
                    if (i4 == 0) { block = 36; continue; }
                case 35:
                    o54 = o3;
                    block = 51; continue;
                case 36:
                    if (o1 == null) { block = 50; continue; }
                case 37:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 38:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 46; continue; }
                case 39:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.p1.Filter.class);
                    if (o5 == null) { block = 43; continue; }
                case 40:
                    i8 = ((api.p1.Filter) o6).getId();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o8 = ((api.java.util.Map) o5).get(o8);
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterMeta.class);
                    if (o8 != null) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    o9 = api.p1.FilterWithMeta.$allocate();
                    ((api.p1.FilterWithMeta) o9).$init(o6, o8);
                    block = 44; continue;
                case 43:
                    o8 = api.M.ImportAssistantImpl.h;
                    i6 = ((api.p1.Filter) o6).getId();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Failed to get filter with meta with id ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(i6);
                    o6 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.Logger) o8).error(o6);
                    o9 = o3;
                case 44:
                    if (o9 == null) { block = 38; continue; }
                case 45:
                    ((api.java.util.Collection) o4).add(o9);
                    block = 38; continue;
                case 46:
                    o1 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o4, i2);
                    ((api.java.util.ArrayList) o1).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 47:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 49; continue; }
                case 48:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o6 = ((api.l4.FileSystemAdapter) arg4).s();
                    o8 = api.L.CurrentImpExMigrationFileLayout.a;
                    i9 = ((api.p1.FilterWithMeta) o5).b();
                    o8 = ((api.L.CurrentImpExMigrationFileLayout) o8).b(i9);
                    o6 = ((api.l4.Url) o6).b(o8);
                    o6 = ((api.l4.Url) o6).a();
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 47; continue;
                case 49:
                    o54 = o1;
                    block = 51; continue;
                case 50:
                    o1 = api.M.ImportAssistantImpl.h;
                    o4 = "Failed to get filters with paths";
                    ((api.C3.Logger) o1).error(o4);
                    block = 35; continue;
                case 51:
                    o13 = ((api.E1.FilteringSettingsStorage) arg2).p0();
                    o14 = ((api.E1.FilteringSettingsStorage) arg2).u();
                    o15 = ((api.E1.FilteringSettingsStorage) arg2).j3();
                    o16 = ((api.E1.FilteringSettingsStorage) arg2).T0();
                    o17 = ((api.E1.FilteringSettingsStorage) arg2).I2();
                    o18 = ((api.E1.FilteringSettingsStorage) arg2).O0();
                    o19 = ((api.E1.FilteringSettingsStorage) arg2).X0();
                    o20 = ((api.E1.FilteringSettingsStorage) arg2).C();
                    o21 = ((api.E1.FilteringSettingsStorage) arg2).H();
                    o22 = ((api.E1.FilteringSettingsStorage) arg2).V2();
                    o23 = ((api.E1.FilteringSettingsStorage) arg2).t3();
                    o24 = ((api.E1.FilteringSettingsStorage) arg2).h();
                    o25 = ((api.E1.FilteringSettingsStorage) arg2).t2();
                    o26 = ((api.E1.FilteringSettingsStorage) arg2).A3();
                    o27 = ((api.E1.FilteringSettingsStorage) arg2).k0();
                    o28 = ((api.E1.FilteringSettingsStorage) arg2).y1();
                    o29 = ((api.E1.FilteringSettingsStorage) arg2).m2();
                    o30 = ((api.E1.FilteringSettingsStorage) arg2).A();
                    o31 = ((api.E1.FilteringSettingsStorage) arg2).i0();
                    o32 = ((api.E1.FilteringSettingsStorage) arg2).G3();
                    o33 = ((api.E1.FilteringSettingsStorage) arg2).B2();
                    o34 = ((api.E1.FilteringSettingsStorage) arg2).g1();
                    o35 = ((api.E1.FilteringSettingsStorage) arg2).b0();
                    o36 = ((api.E1.FilteringSettingsStorage) arg2).p1();
                    o37 = ((api.E1.FilteringSettingsStorage) arg2).m1();
                    o38 = ((api.E1.FilteringSettingsStorage) arg2).S0();
                    o39 = ((api.E1.FilteringSettingsStorage) arg2).Q0();
                    o40 = ((api.E1.FilteringSettingsStorage) arg2).n1();
                    o41 = ((api.E1.FilteringSettingsStorage) arg2).x0();
                    o42 = ((api.E1.FilteringSettingsStorage) arg2).H2();
                    o43 = ((api.E1.FilteringSettingsStorage) arg2).H1();
                    o44 = ((api.E1.FilteringSettingsStorage) arg2).o();
                    o45 = ((api.E1.FilteringSettingsStorage) arg2).k1();
                    if (o0 == null) { block = 59; continue; }
                case 52:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 53:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 58; continue; }
                case 54:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentFilteringPermissionsBundle.class);
                    o6 = ((api.z1.PersistentFilteringPermissionsBundle) o5).getPackageNames();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.f7.q.x(o6, i2);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 55:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 57; continue; }
                case 56:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o10 = ((api.z1.PersistentFilteringPermissionsBundle) o5).getBlockAds();
                    o9 = api.e7.Tuples$t.a(o9, o10);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 55; continue;
                case 57:
                    api.f7.q.C(o1, o8);
                    block = 53; continue;
                case 58:
                    o1 = api.f7.L.s(o1);
                    o46 = o1;
                    block = 60; continue;
                case 59:
                    o46 = o3;
                case 60:
                    if (o0 == null) { block = 68; continue; }
                case 61:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 62:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 67; continue; }
                case 63:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistentFilteringPermissionsBundle.class);
                    o4 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getPackageNames();
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = api.f7.q.x(o4, i2);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 64:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 66; continue; }
                case 65:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o8 = ((api.z1.PersistentFilteringPermissionsBundle) o3).getFilterTraffic();
                    o6 = api.e7.Tuples$t.a(o6, o8);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 64; continue;
                case 66:
                    api.f7.q.C(o1, o5);
                    block = 62; continue;
                case 67:
                    o3 = api.f7.L.s(o1);
                case 68:
                    o47 = o3;
                    o48 = ((api.E1.FiltersStorage) arg3).d();
                    o49 = ((api.E1.FiltersStorage) arg3).a();
                    o50 = ((api.E1.FiltersStorage) arg3).c();
                    o51 = ((api.E1.FiltersStorage) arg3).j();
                    o52 = ((api.E1.FiltersStorage) arg3).C3();
                    o53 = ((api.E1.FiltersStorage) arg3).x3();
                    o0 = api.V.FilteringSettingsImpExData.$allocate();
                    o12 = o0;
                    ((api.V.FilteringSettingsImpExData) o12).$init(o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, o46, o47, o48, o49, o50, o51, o52, o53, o54, o55);
                    o1 = arg1;
                    ((api.L.DataToImpEx) o1).x(o0);
                    return;
            }
        }
    }

    /** j(LL/d;LE1/v;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.X.FirewallSettingsImpExData.$allocate();
        o1 = ((api.E1.FirewallSettingsStorage) arg2).G2();
        o2 = ((api.E1.FirewallSettingsStorage) arg2).O1();
        o3 = ((api.E1.FirewallSettingsStorage) arg2).Y2();
        o4 = ((api.E1.FirewallSettingsStorage) arg2).g3();
        o5 = ((api.E1.FirewallSettingsStorage) arg2).d3();
        o6 = ((api.E1.FirewallSettingsStorage) arg2).D2();
        o7 = ((api.E1.FirewallSettingsStorage) arg2).a3();
        o0 = o8;
        ((api.X.FirewallSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        ((api.L.DataToImpEx) arg1).y(o8);
        return;
    }

    /** k(LL/d;LE1/B;LE1/p;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i13 = 0, i14 = 0, i18 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.E1.HttpsFilteringSettingsStorage) arg2).W3();
                    o2 = ((api.E1.HttpsFilteringSettingsStorage) arg2).F();
                    o3 = ((api.E1.HttpsFilteringSettingsStorage) arg2).v1();
                    o4 = ((api.E1.HttpsFilteringSettingsStorage) arg2).T3();
                    o5 = ((api.E1.HttpsFilteringSettingsStorage) arg2).V3();
                    o6 = ((api.E1.HttpsFilteringSettingsStorage) arg2).Y3();
                    o7 = ((api.E1.HttpsFilteringSettingsStorage) arg2).b4();
                    o8 = ((api.E1.HttpsFilteringSettingsStorage) arg2).w2();
                    o9 = ((api.E1.HttpsFilteringSettingsStorage) arg2).Q3();
                    o10 = ((api.E1.HttpsFilteringSettingsStorage) arg2).E();
                    o11 = ((api.E1.HttpsFilteringSettingsStorage) arg2).N3();
                    o12 = ((api.E1.HttpsFilteringSettingsStorage) arg2).X3();
                    o13 = ((api.E1.HttpsFilteringSettingsStorage) arg2).L3();
                    o14 = ((api.E1.HttpsFilteringSettingsStorage) arg2).f4();
                    o15 = ((api.E1.HttpsFilteringSettingsStorage) arg2).M1();
                    o16 = ((api.E1.HttpsFilteringSettingsStorage) arg2).o2();
                    o17 = ((api.E1.HttpsFilteringSettingsStorage) arg2).D3();
                    o0 = ((api.E1.FilteringPermissionsStorage) arg3).a();
                    i18 = 0;
                    o18 = null;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    o19 = o15;
                    o15 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o15).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i20 = ((api.java.util.Iterator) o0).hasNext();
                    if (i20 == 0) { block = 7; continue; }
                case 3:
                    o20 = ((api.java.util.Iterator) o0).next();
                    o20 = bridge.Runtime.cast(o20, api.z1.PersistentFilteringPermissionsBundle.class);
                    arg2 = o0;
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o20).getPackageNames();
                    o21 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    o22 = o13;
                    i13 = 10;
                    i13 = api.f7.q.x(o0, i13);
                    ((api.java.util.ArrayList) o14).$init(i13);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i13 = ((api.java.util.Iterator) o0).hasNext();
                    if (i13 == 0) { block = 6; continue; }
                case 5:
                    o13 = ((api.java.util.Iterator) o0).next();
                    o13 = bridge.Runtime.cast(o13, api.java.lang.String.class);
                    arg3 = o0;
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o20).getFilterHttpsTraffic();
                    o0 = api.e7.Tuples$t.a(o13, o0);
                    ((api.java.util.Collection) o14).add(o0);
                    o0 = arg3;
                    block = 4; continue;
                case 6:
                    api.f7.q.C(o15, o14);
                    o0 = arg2;
                    o14 = o21;
                    o13 = o22;
                    block = 2; continue;
                case 7:
                    o22 = o13;
                    o21 = o14;
                    o0 = api.f7.L.s(o15);
                    if (o0 == null) { block = 17; continue; }
                case 8:
                    o13 = ((api.java.util.Map) o0).values();
                    o13 = api.f7.q.d1(o13);
                    i14 = ((api.java.util.Map) o0).isEmpty();
                    i14 = i14 ^ 1;
                    if (i14 == 0) { block = 17; continue; }
                case 9:
                    i14 = (o13 instanceof api.java.util.Collection ? 1 : 0);
                    if (i14 == 0) { block = 12; continue; }
                case 10:
                    i14 = ((api.java.util.Collection) o13).isEmpty();
                    if (i14 == 0) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    o13 = ((api.java.lang.Iterable) o13).iterator();
                case 13:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 17; continue; }
                case 14:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.Boolean.class);
                    if (o14 == null) { block = 13; continue; }
                case 15:
                    o18 = o0;
                    block = 17; continue;
                case 16:
                    o22 = o13;
                    o21 = o14;
                    o19 = o15;
                case 17:
                    o15 = api.Y.HttpsFilteringSettingsImpExData.$allocate();
                    o0 = o15;
                    o13 = o22;
                    o14 = o21;
                    o23 = o15;
                    o15 = o19;
                    ((api.Y.HttpsFilteringSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
                    o0 = arg1;
                    o1 = o23;
                    ((api.L.DataToImpEx) o0).z(o1);
                    return;
            }
        }
    }

    /** l(LL/d;LE1/D;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.Z.IntegrationSettingsImpExData.$allocate();
        arg2 = ((api.E1.IntegrationSettingsStorage) arg2).b();
        ((api.Z.IntegrationSettingsImpExData) o0).$init(arg2);
        ((api.L.DataToImpEx) arg1).A(o0);
        return;
    }

    /** m(LL/d;LE1/F;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.a0.LocalizationSettingsImpExData.$allocate();
        o1 = ((api.E1.LocalizationSettingsStorage) arg2).X2();
        arg2 = ((api.E1.LocalizationSettingsStorage) arg2).b3();
        ((api.a0.LocalizationSettingsImpExData) o0).$init(o1, arg2);
        ((api.L.DataToImpEx) arg1).B(o0);
        return;
    }

    /** n(LL/d;LE1/J;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.b0.OutboundProxySettingsImpExData.$allocate();
        o1 = ((api.E1.OutboundProxySettingsStorage) arg2).f0();
        o2 = ((api.E1.OutboundProxySettingsStorage) arg2).p2();
        o3 = ((api.E1.OutboundProxySettingsStorage) arg2).v2();
        o4 = ((api.E1.OutboundProxySettingsStorage) arg2).k();
        o5 = ((api.E1.OutboundProxySettingsStorage) arg2).q2();
        o0 = o6;
        ((api.b0.OutboundProxySettingsImpExData) o0).$init(o1, o2, o3, o4, o5);
        ((api.L.DataToImpEx) arg1).C(o6);
        return;
    }

    /** o(LL/d;LE1/L;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c0.PlusSettingsImpExData.$allocate();
                    arg2 = ((api.E1.PlusSettingsStorage) arg2).b();
                    i1 = (arg2 instanceof api.N0.PlusState$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.N0.PlusState$e.class);
                    block = 3; continue;
                case 2:
                    arg2 = o2;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.N0.PlusState$e) arg2).a();
                case 5:
                    ((api.c0.PlusSettingsImpExData) o0).$init(o2);
                    ((api.L.DataToImpEx) arg1).D(o0);
                    return;
            }
        }
    }

    /** p(LL/d;LE1/N;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.d0.PrivateBrowserSettingsImpExData.$allocate();
        o1 = ((api.E1.PrivateBrowserSettingsStorage) arg2).x1();
        o2 = ((api.E1.PrivateBrowserSettingsStorage) arg2).o0();
        o3 = ((api.E1.PrivateBrowserSettingsStorage) arg2).f3();
        o4 = ((api.E1.PrivateBrowserSettingsStorage) arg2).g();
        o5 = ((api.E1.PrivateBrowserSettingsStorage) arg2).S1();
        o6 = ((api.E1.PrivateBrowserSettingsStorage) arg2).v3();
        o7 = ((api.E1.PrivateBrowserSettingsStorage) arg2).A2();
        o0 = o8;
        ((api.d0.PrivateBrowserSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        ((api.L.DataToImpEx) arg1).E(o8);
        return;
    }

    /** q(LL/d;LE1/P;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        o15 = api.e0.ProtectionSettingsImpExData.$allocate();
        o0 = o15;
        o1 = ((api.E1.ProtectionSettingsStorage) arg2).x();
        o2 = ((api.E1.ProtectionSettingsStorage) arg2).Q1();
        o3 = ((api.E1.ProtectionSettingsStorage) arg2).T1();
        o4 = ((api.E1.ProtectionSettingsStorage) arg2).L1();
        o5 = ((api.E1.ProtectionSettingsStorage) arg2).s1();
        o6 = ((api.E1.ProtectionSettingsStorage) arg2).v0();
        o7 = ((api.E1.ProtectionSettingsStorage) arg2).F1();
        o8 = ((api.E1.ProtectionSettingsStorage) arg2).u0();
        o9 = ((api.E1.ProtectionSettingsStorage) arg2).y0();
        o10 = ((api.E1.ProtectionSettingsStorage) arg2).w3();
        o11 = ((api.E1.ProtectionSettingsStorage) arg2).h3();
        o12 = ((api.E1.ProtectionSettingsStorage) arg2).h1();
        o13 = ((api.E1.ProtectionSettingsStorage) arg2).X();
        o14 = ((api.E1.ProtectionSettingsStorage) arg2).O();
        o16 = ((api.E1.ProtectionSettingsStorage) arg2).K0();
        o17 = o15;
        o15 = o16;
        o16 = ((api.E1.ProtectionSettingsStorage) arg2).V();
        ((api.e0.ProtectionSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        o0 = arg1;
        o1 = o17;
        ((api.L.DataToImpEx) o0).F(o1);
        return;
    }

    /** r(LL/d;LE1/S;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.f0.SamsungPaySettingsImpExData.$allocate();
        arg2 = ((api.E1.SamsungPaySettingsStorage) arg2).B0();
        ((api.f0.SamsungPaySettingsImpExData) o0).$init(arg2);
        ((api.L.DataToImpEx) arg1).G(o0);
        return;
    }

    /** s(LL/d;LE1/x;LE1/g;)V */
    public static void s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        o15 = api.g0.SettingsImpExData.$allocate();
        o0 = o15;
        o1 = ((api.E1.GeneralSettingsStorage) arg2).l1();
        o2 = ((api.E1.GeneralSettingsStorage) arg2).h2();
        o3 = ((api.E1.GeneralSettingsStorage) arg2).f();
        o4 = ((api.E1.GeneralSettingsStorage) arg2).N();
        o5 = ((api.E1.GeneralSettingsStorage) arg2).z3();
        o6 = ((api.E1.GeneralSettingsStorage) arg2).e4();
        o7 = ((api.E1.GeneralSettingsStorage) arg2).g2();
        o8 = ((api.E1.GeneralSettingsStorage) arg2).P1();
        o9 = ((api.E1.GeneralSettingsStorage) arg2).e3();
        o10 = ((api.E1.GeneralSettingsStorage) arg2).J3();
        o11 = ((api.E1.GeneralSettingsStorage) arg2).e();
        o12 = ((api.E1.GeneralSettingsStorage) arg2).I1();
        o13 = ((api.E1.GeneralSettingsStorage) arg2).P2();
        o14 = ((api.E1.GeneralSettingsStorage) arg2).C2();
        o16 = ((api.E1.GeneralSettingsStorage) arg2).q2();
        o22 = o15;
        o15 = o16;
        o16 = ((api.E1.GeneralSettingsStorage) arg2).k2();
        o17 = ((api.E1.GeneralSettingsStorage) arg2).c1();
        o18 = ((api.E1.GeneralSettingsStorage) arg2).K2();
        o19 = ((api.E1.GeneralSettingsStorage) arg2).s3();
        o20 = ((api.E1.DistributionSettingsStorage) arg3).b();
        o21 = ((api.E1.GeneralSettingsStorage) arg2).T2();
        ((api.g0.SettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21);
        o0 = arg1;
        o1 = o22;
        ((api.L.DataToImpEx) o0).H(o1);
        return;
    }

    /** t(LL/d;LE1/W;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i0 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.E1.UiSettingsStorage) arg2).F2();
                    o2 = ((api.E1.UiSettingsStorage) arg2).n3();
                    o3 = ((api.E1.UiSettingsStorage) arg2).V1();
                    o4 = ((api.E1.UiSettingsStorage) arg2).s();
                    o5 = ((api.E1.UiSettingsStorage) arg2).d1();
                    o6 = ((api.E1.UiSettingsStorage) arg2).q0();
                    o7 = ((api.E1.UiSettingsStorage) arg2).a1();
                    o8 = ((api.E1.UiSettingsStorage) arg2).k3();
                    o9 = ((api.E1.UiSettingsStorage) arg2).n();
                    o10 = ((api.E1.UiSettingsStorage) arg2).r();
                    o11 = ((api.E1.UiSettingsStorage) arg2).c0();
                    o12 = ((api.E1.UiSettingsStorage) arg2).e0();
                    o13 = ((api.E1.UiSettingsStorage) arg2).l0();
                    o14 = ((api.E1.UiSettingsStorage) arg2).p3();
                    o15 = ((api.E1.UiSettingsStorage) arg2).N3();
                    o16 = ((api.E1.UiSettingsStorage) arg2).Q2();
                    o0 = ((api.E1.UiSettingsStorage) arg2).R3();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o19 = o14;
                    o17 = o15;
                    o15 = self;
                    o14 = ((api.M.ImportAssistantImpl) o15).uiSettingsDataResolver;
                    o15 = api.java.util.ArrayList.$allocate();
                    o20 = o13;
                    i13 = 10;
                    i13 = api.f7.q.x(o0, i13);
                    ((api.java.util.ArrayList) o15).$init(i13);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i13 = ((api.java.util.Iterator) o0).hasNext();
                    if (i13 == 0) { block = 4; continue; }
                case 3:
                    o13 = ((api.java.util.Iterator) o0).next();
                    o13 = bridge.Runtime.cast(o13, api.java.lang.String.class);
                    o13 = ((api.j1.UiSettingsDataResolver) o14).a(o13);
                    ((api.java.util.Collection) o15).add(o13);
                    block = 2; continue;
                case 4:
                    o21 = o15;
                    block = 6; continue;
                case 5:
                    o20 = o13;
                    o19 = o14;
                    o17 = o15;
                    i0 = 0;
                    o0 = null;
                    o21 = o0;
                case 6:
                    o18 = ((api.E1.UiSettingsStorage) arg2).E0();
                    o15 = api.h0.UiSettingsImpExData.$allocate();
                    o0 = o15;
                    o13 = o20;
                    o14 = o19;
                    o22 = o15;
                    o15 = o17;
                    o17 = o21;
                    ((api.h0.UiSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
                    o0 = arg1;
                    o1 = o22;
                    ((api.L.DataToImpEx) o0).I(o1);
                    return;
            }
        }
    }

    /** u(LL/d;LE1/Y;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.i0.VpnSettingsImpExData.$allocate();
        o1 = ((api.E1.VpnServiceSettingsStorage) arg2).m0();
        o2 = ((api.E1.VpnServiceSettingsStorage) arg2).l2();
        o3 = ((api.E1.VpnServiceSettingsStorage) arg2).Q();
        o4 = ((api.E1.VpnServiceSettingsStorage) arg2).v2();
        o5 = ((api.E1.VpnServiceSettingsStorage) arg2).l();
        o6 = ((api.E1.VpnServiceSettingsStorage) arg2).z0();
        o7 = ((api.E1.VpnServiceSettingsStorage) arg2).u2();
        o0 = o8;
        ((api.i0.VpnSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        ((api.L.DataToImpEx) arg1).J(o8);
        return;
    }

    /** v(Lo4/b;Lz1/p;)Ljava/util/List; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.ImportAssistantImpl$c.$allocate();
        ((api.M.ImportAssistantImpl$c) o0).$init(self);
        i1 = 0;
        o1 = null;
        arg1 = ((api.o4.PreferencesAdapter) arg1).c(arg2, o1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }
}
