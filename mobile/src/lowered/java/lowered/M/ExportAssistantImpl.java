package lowered.M;

/** ExportAssistantImpl.kt (M.d) */
public final class ExportAssistantImpl {
    /** LM/d$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Ll4/c; */
    public Object fsAdapter;
    /** LQ/b; */
    public Object converter;
    /** Lr4/b; */
    public Object zipperFactory;
    /** LX3/c; */
    public Object jsonSerializer;
    public String appVersion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.ExportAssistantImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M.ExportAssistantImpl$a) o0).$init(o1);
        api.M.ExportAssistantImpl.f = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.M.ExportAssistantImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.M.ExportAssistantImpl.g = o0;
        return;
    }

    /** <init>(Ll4/c;LQ/b;Lr4/b;LX3/c;Ljava/lang/String;)V */
    public static void initialize(Object self, Object fsAdapter, Object converter, Object zipperFactory, Object jsonSerializer, Object appVersion) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(zipperFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "appVersion";
        api.kotlin.jvm.internal.Intrinsics.g(appVersion, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M.ExportAssistantImpl) self).fsAdapter = fsAdapter;
        ((api.M.ExportAssistantImpl) self).converter = converter;
        ((api.M.ExportAssistantImpl) self).zipperFactory = zipperFactory;
        ((api.M.ExportAssistantImpl) self).jsonSerializer = jsonSerializer;
        ((api.M.ExportAssistantImpl) self).appVersion = appVersion;
        return;
    }

    /** a(Landroid/net/Uri;Lk0/b;LL/d;)Lj0/c; */
    public static Object a(Object self, Object uri, Object terminal, Object dataToExport) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = "terminal";
                    api.kotlin.jvm.internal.Intrinsics.g(terminal, o0);
                    o0 = "dataToExport";
                    api.kotlin.jvm.internal.Intrinsics.g(dataToExport, o0);
                    o0 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    o0 = ((api.l4.FileSystemAdapter) o0).b();
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "storage_export_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(l1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o0 = ((api.l4.Url) o0).b(o1);
                    o1 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    i1 = ((api.l4.FileSystemAdapter) o1).o(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o1).f(o0);
                case 2:
                    o1 = api.M.ExportAssistantImpl$b.$allocate();
                    o2 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    o3 = ((api.M.ExportAssistantImpl) self).jsonSerializer;
                    ((api.M.ExportAssistantImpl$b) o1).$init(o2, o0, o3);
                    o2 = ((api.L.DataToImpEx) dataToExport).p();
                    o3 = "settings";
                    ((api.M.ExportAssistantImpl$b) o1).a(o3, o2);
                    o2 = "plus_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).l();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "automation_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).a();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "conflict_case_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).b();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "firewall_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).g();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "https_filtering_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).h();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "integration_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).i();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "localization_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).j();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "outbound_proxy_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).k();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "protection_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).n();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "samsung_pay_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).o();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = ((api.L.DataToImpEx) dataToExport).d();
                    o3 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    ((api.M.ExportAssistantImpl) self).e(o2, o1, o3, o0);
                    o2 = ((api.L.DataToImpEx) dataToExport).f();
                    o3 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    ((api.M.ExportAssistantImpl) self).f(o2, o1, o3, o0);
                    o2 = ((api.L.DataToImpEx) dataToExport).c();
                    ((api.M.ExportAssistantImpl) self).d(o2, o1, o0);
                    o2 = "ui_settings_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).q();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "vpn_service_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).r();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "private_browser_settings";
                    o3 = ((api.L.DataToImpEx) dataToExport).m();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, o3);
                    o2 = "filtering_log_settings";
                    dataToExport = ((api.L.DataToImpEx) dataToExport).e();
                    ((api.M.ExportAssistantImpl$b) o1).a(o2, dataToExport);
                    dataToExport = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    o1 = api.B5.FileType.Manifest;
                    o1 = ((api.B5.FileType) o1).getExtensionWithDot();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Manifest";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = ((api.l4.Url) o0).b(o1);
                    terminal = ((api.M.ExportAssistantImpl) self).c(terminal);
                    ((api.l4.FileSystemAdapter) dataToExport).j(o1, terminal);
                    iA1 = ((api.M.ExportAssistantImpl) self).g(uri, o0);
                    terminal = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) terminal).m(o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    uri = api.j0.ExportState$c.b;
                    block = 5; continue;
                case 4:
                    uri = api.j0.ExportState$a.b;
                case 5:
                    return uri;
            }
        }
    }

    /** b(Lg0/c;Lc0/c;LR/c;LS/b;LX/c;LY/c;LZ/c;La0/c;Lb0/c;Le0/c;Lf0/c;LU/e;LV/e;LT/e;Lh0/c;Li0/c;Ld0/b;LW/c;)LL/d; */
    public static Object b(Object self, Object settingsImpexParamsProvider, Object plusSettingsImpexParamsProvider, Object automationSettingsImpexParamsProvider, Object conflictCaseImpexParamsProvider, Object firewallSettingsImpexParamsProvider, Object httpsFilteringSettingsImpexParamsProvider, Object integrationSettingsImpexParamsProvider, Object localizationSettingsImpexParamsProvider, Object outboundProxySettingsImpexParamsProvider, Object protectionSettingsImpexParamsProvider, Object samsungPaySettingsImpexParamsProvider, Object extensionsSettingsImpexParamsProvider, Object filteringSettingsImpexParamsProvider, Object dnsSettingsImpexParamsProvider, Object uiSettingsImpexParamsProvider, Object vpnSettingsImpexParamsProvider, Object privateBrowserImpexParamsProvider, Object filteringLogImpexParamsProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        o0 = "settingsImpexParamsProvider";
        o1 = settingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "plusSettingsImpexParamsProvider";
        o2 = plusSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "automationSettingsImpexParamsProvider";
        o3 = automationSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "conflictCaseImpexParamsProvider";
        o4 = conflictCaseImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "firewallSettingsImpexParamsProvider";
        o5 = firewallSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "httpsFilteringSettingsImpexParamsProvider";
        o6 = httpsFilteringSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "integrationSettingsImpexParamsProvider";
        o7 = integrationSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "localizationSettingsImpexParamsProvider";
        o8 = localizationSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "outboundProxySettingsImpexParamsProvider";
        o9 = outboundProxySettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "protectionSettingsImpexParamsProvider";
        o10 = protectionSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "samsungPaySettingsImpexParamsProvider";
        o11 = samsungPaySettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "extensionsSettingsImpexParamsProvider";
        o12 = extensionsSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "filteringSettingsImpexParamsProvider";
        o13 = filteringSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "dnsSettingsImpexParamsProvider";
        o14 = dnsSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "uiSettingsImpexParamsProvider";
        o15 = uiSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "vpnSettingsImpexParamsProvider";
        o1 = vpnSettingsImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "privateBrowserImpexParamsProvider";
        o1 = privateBrowserImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "filteringLogImpexParamsProvider";
        o1 = filteringLogImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = api.L.DataToImpEx.$allocate();
        ((api.L.DataToImpEx) o0).$init();
        o16 = ((api.Q.ImpexParamsProvider) settingsImpexParamsProvider).sb();
        o1 = o16;
        o1 = bridge.Runtime.cast(o1, api.g0.SettingsImpExData.class);
        ((api.L.DataToImpEx) o0).H(o1);
        o1 = ((api.Q.ImpexParamsProvider) filteringSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.V.FilteringSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).x(o1);
        o1 = ((api.Q.ImpexParamsProvider) dnsSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.T.DnsSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).u(o1);
        o1 = ((api.Q.ImpexParamsProvider) httpsFilteringSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.Y.HttpsFilteringSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).z(o1);
        o1 = ((api.Q.ImpexParamsProvider) outboundProxySettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.b0.OutboundProxySettingsImpExData.class);
        ((api.L.DataToImpEx) o0).C(o1);
        o1 = ((api.Q.ImpexParamsProvider) protectionSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.e0.ProtectionSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).F(o1);
        o1 = ((api.Q.ImpexParamsProvider) extensionsSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.U.ExtensionsSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).v(o1);
        o1 = ((api.Q.ImpexParamsProvider) firewallSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.X.FirewallSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).y(o1);
        o1 = ((api.Q.ImpexParamsProvider) samsungPaySettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.f0.SamsungPaySettingsImpExData.class);
        ((api.L.DataToImpEx) o0).G(o1);
        o1 = ((api.Q.ImpexParamsProvider) conflictCaseImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.S.ConflictCaseSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).t(o1);
        o1 = ((api.Q.ImpexParamsProvider) automationSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.R.AutomationSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).s(o1);
        o1 = ((api.Q.ImpexParamsProvider) plusSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.c0.PlusSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).D(o1);
        o1 = ((api.Q.ImpexParamsProvider) integrationSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.Z.IntegrationSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).A(o1);
        o1 = ((api.Q.ImpexParamsProvider) localizationSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.a0.LocalizationSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).B(o1);
        o1 = ((api.Q.ImpexParamsProvider) uiSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.h0.UiSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).I(o1);
        o1 = ((api.Q.ImpexParamsProvider) vpnSettingsImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.i0.VpnSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).J(o1);
        o1 = ((api.Q.ImpexParamsProvider) privateBrowserImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.d0.PrivateBrowserSettingsImpExData.class);
        ((api.L.DataToImpEx) o0).E(o1);
        o1 = ((api.Q.ImpexParamsProvider) filteringLogImpexParamsProvider).sb();
        o1 = bridge.Runtime.cast(o1, api.W.FilteringLogImpExData.class);
        ((api.L.DataToImpEx) o0).w(o1);
        return o0;
    }

    /** c(Lk0/b;)Ljava/lang/String; */
    public static Object c(Object self, Object terminal) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N.Manifest_V2.$allocate();
                    ((api.N.Manifest_V2) o0).$init();
                    iA1 = ((api.k0.TimelineTerminal) terminal).getId();
                    terminal = api.java.lang.Integer.valueOf(iA1);
                    ((api.N.Manifest_V2) o0).setId(terminal);
                    terminal = ((api.M.ExportAssistantImpl) self).appVersion;
                    ((api.N.Manifest_V2) o0).setVersion(terminal);
                    terminal = api.java.util.Date.$allocate();
                    ((api.java.util.Date) terminal).$init();
                    ((api.N.Manifest_V2) o0).setDateExported(terminal);
                    terminal = "Android";
                    ((api.N.Manifest_V2) o0).setPlatform(terminal);
                    terminal = ((api.M.ExportAssistantImpl) self).jsonSerializer;
                    terminal = ((api.X3.JsonSerializer) terminal).c(o0);
                    if (terminal != null) { block = 2; continue; }
                case 1:
                    terminal = "";
                case 2:
                    return terminal;
            }
        }
    }

    /** d(LT/c;LM/d$b;Ll4/e;)V */
    public static void d(Object self, Object settings, Object jsonSaver, Object rootDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dns_settings";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(o0, settings);
                    o0 = ((api.T.DnsSettingsImpExData) settings).getFiltersWithPaths();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.M.ExportAssistantImpl) self).converter;
                    o0 = ((api.Q.ImpExDataConverter) o2).a(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    settings = ((api.T.DnsSettingsImpExData) settings).getFiltersWithPaths();
                    if (settings == null) { block = 25; continue; }
                case 4:
                    settings = ((api.java.lang.Iterable) settings).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) settings).hasNext();
                    if (i3 == 0) { block = 25; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) settings).next();
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.o1.DnsFilterWithMeta.class);
                    o3 = ((api.e7.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = "DNS Filter ";
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = api.M.ExportAssistantImpl.g;
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " doesn\'t have absolute path";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o3).error(o4);
                    block = 5; continue;
                case 8:
                    if (o0 == null) { block = 24; continue; }
                case 9:
                    o6 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 11:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.T.DnsFilterImpExEntry.class);
                    o8 = ((api.T.DnsFilterImpExEntry) o8).a();
                    if (o8 == null) { block = 10; continue; }
                case 12:
                    i8 = ((api.T.DnsFilterMetaImpExEntry) o8).getId();
                    i9 = ((api.o1.DnsFilterWithMeta) o4).b();
                    if (i8 != i9) { block = 10; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o7 = o1;
                case 15:
                    o7 = bridge.Runtime.cast(o7, api.T.DnsFilterImpExEntry.class);
                    if (o7 == null) { block = 24; continue; }
                case 16:
                    o6 = ((api.T.DnsFilterImpExEntry) o7).b();
                    if (o6 != null) { block = 18; continue; }
                case 17:
                    block = 24; continue;
                case 18:
                    o7 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    o8 = ((api.l4.FileSystemAdapter) o7).k(o3);
                    o7 = ((api.l4.FileSystemAdapter) o7).p(o8);
                    if (o7 != null) { block = 20; continue; }
                case 19:
                    o3 = api.M.ExportAssistantImpl.g;
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " has empty content";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o3).error(o4);
                    block = 5; continue;
                case 20:
                    o5 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                    o6 = ((api.l4.Url) rootDir).b(o6);
                    i5 = ((api.l4.FileSystemAdapter) o5).j(o6, o7);
                    i6 = 1;
                    if (i5 != i6) { block = 22; continue; }
                case 21:
                    i3 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Set) o2).add(o3);
                    block = 5; continue;
                case 22:
                    if (i5 != 0) { block = 5; continue; }
                case 23:
                    o5 = api.M.ExportAssistantImpl.g;
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Failed to save DNS filters file id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = ", path ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o5).error(o3);
                    block = 5; continue;
                case 24:
                    o3 = api.M.ExportAssistantImpl.g;
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " doesn\'t have relative path";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o3).error(o4);
                    block = 5; continue;
                case 25:
                    if (o0 == null) { block = 33; continue; }
                case 26:
                    settings = ((api.java.lang.Iterable) o0).iterator();
                case 27:
                    iA3 = ((api.java.util.Iterator) settings).hasNext();
                    if (iA3 == 0) { block = 33; continue; }
                case 28:
                    rootDir = ((api.java.util.Iterator) settings).next();
                    rootDir = bridge.Runtime.cast(rootDir, api.T.DnsFilterImpExEntry.class);
                    o3 = ((api.T.DnsFilterImpExEntry) rootDir).a();
                    if (o3 == null) { block = 30; continue; }
                case 29:
                    i3 = ((api.T.DnsFilterMetaImpExEntry) o3).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 31; continue;
                case 30:
                    o3 = o1;
                case 31:
                    i3 = api.f7.q.b0(o2, o3);
                    if (i3 != 0) { block = 27; continue; }
                case 32:
                    ((api.T.DnsFilterImpExEntry) rootDir).c(o1);
                    block = 27; continue;
                case 33:
                    settings = api.M.ExportAssistantImpl$c.$allocate();
                    ((api.M.ExportAssistantImpl$c) settings).$init(o0);
                    rootDir = "dns_filters";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(rootDir, settings);
                    return;
            }
        }
    }

    /** e(LU/c;LM/d$b;Ll4/c;Ll4/e;)V */
    public static void e(Object self, Object settings, Object jsonSaver, Object fsAdapter, Object rootDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U.ExtensionsSettingsImpExData) settings).getExtensions();
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.U.ExtensionImpExEntry.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    o3 = ((api.U.ExtensionImpExEntry) o2).b();
                    if (o3 == null) { block = 8; continue; }
                case 4:
                    o3 = ((api.l4.Url) rootDir).b(o3);
                    o4 = ((api.l4.Url) o3).getParent();
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.l4.FileSystemAdapter) fsAdapter).o(o4);
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    ((api.l4.FileSystemAdapter) fsAdapter).f(o4);
                case 7:
                    ((api.l4.FileSystemAdapter) fsAdapter).g(o3);
                    o4 = ((api.C.Extension) o1).e();
                    ((api.l4.FileSystemAdapter) fsAdapter).j(o3, o4);
                case 8:
                    o2 = ((api.U.ExtensionImpExEntry) o2).c();
                    if (o2 == null) { block = 2; continue; }
                case 9:
                    o2 = ((api.l4.Url) rootDir).b(o2);
                    o3 = ((api.l4.Url) o2).getParent();
                    if (o3 == null) { block = 12; continue; }
                case 10:
                    i4 = ((api.l4.FileSystemAdapter) fsAdapter).o(o3);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    ((api.l4.FileSystemAdapter) fsAdapter).f(o3);
                case 12:
                    ((api.l4.FileSystemAdapter) fsAdapter).g(o2);
                    o1 = ((api.C.Extension) o1).f();
                    ((api.l4.FileSystemAdapter) fsAdapter).j(o2, o1);
                    block = 2; continue;
                case 13:
                    fsAdapter = "extensions_settings";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(fsAdapter, settings);
                    return;
            }
        }
    }

    /** f(LV/c;LM/d$b;Ll4/c;Ll4/e;)V */
    public static void f(Object self, Object settings, Object jsonSaver, Object fsAdapter, Object rootDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filtering_settings";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(o0, settings);
                    o0 = ((api.V.FilteringSettingsImpExData) settings).getFiltersWithPaths();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.M.ExportAssistantImpl) self).converter;
                    o0 = ((api.Q.ImpExDataConverter) o2).c(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.V.FilteringSettingsImpExData) settings).getAnnoyancesAndSocialFilters();
                    if (o2 == null) { block = 8; continue; }
                case 4:
                    o3 = ((api.M.ExportAssistantImpl) self).converter;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o5 = api.e7.Tuples$t.a(o5, o1);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 5; continue;
                case 7:
                    o2 = ((api.Q.ImpExDataConverter) o3).c(o4);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    o3 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o3).$init();
                    settings = ((api.V.FilteringSettingsImpExData) settings).getFiltersWithPaths();
                    if (settings == null) { block = 31; continue; }
                case 10:
                    settings = ((api.java.lang.Iterable) settings).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) settings).hasNext();
                    if (i4 == 0) { block = 31; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) settings).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o6 = "Filter ";
                    if (o4 != null) { block = 14; continue; }
                case 13:
                    o4 = api.M.ExportAssistantImpl.g;
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " doesn\'t have absolute path";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o4).error(o5);
                    block = 11; continue;
                case 14:
                    if (o0 == null) { block = 30; continue; }
                case 15:
                    o7 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 20; continue; }
                case 17:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.V.FilterImpExEntry.class);
                    o9 = ((api.V.FilterImpExEntry) o9).c();
                    if (o9 == null) { block = 16; continue; }
                case 18:
                    i9 = ((api.V.FilterMetaImpExEntry) o9).getId();
                    i10 = ((api.p1.FilterWithMeta) o5).b();
                    if (i9 != i10) { block = 16; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o8 = o1;
                case 21:
                    o8 = bridge.Runtime.cast(o8, api.V.FilterImpExEntry.class);
                    if (o8 == null) { block = 30; continue; }
                case 22:
                    o7 = ((api.V.FilterImpExEntry) o8).d();
                    if (o7 != null) { block = 24; continue; }
                case 23:
                    block = 30; continue;
                case 24:
                    o8 = ((api.l4.FileSystemAdapter) fsAdapter).k(o4);
                    o8 = ((api.l4.FileSystemAdapter) fsAdapter).p(o8);
                    if (o8 != null) { block = 26; continue; }
                case 25:
                    o4 = api.M.ExportAssistantImpl.g;
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " has empty content";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o4).error(o5);
                    block = 11; continue;
                case 26:
                    o6 = ((api.l4.Url) rootDir).b(o7);
                    i6 = ((api.l4.FileSystemAdapter) fsAdapter).j(o6, o8);
                    i7 = 1;
                    if (i6 != i7) { block = 28; continue; }
                case 27:
                    o4 = ((api.p1.FilterWithMeta) o5).a();
                    i4 = ((api.p1.Filter) o4).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Set) o3).add(o4);
                    block = 11; continue;
                case 28:
                    if (i6 != 0) { block = 11; continue; }
                case 29:
                    o6 = api.M.ExportAssistantImpl.g;
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to save filters file id ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = ", path ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o6).error(o4);
                    block = 11; continue;
                case 30:
                    o4 = api.M.ExportAssistantImpl.g;
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " doesn\'t have relative path";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o4).error(o5);
                    block = 11; continue;
                case 31:
                    if (o0 == null) { block = 39; continue; }
                case 32:
                    settings = ((api.java.lang.Iterable) o0).iterator();
                case 33:
                    iA3 = ((api.java.util.Iterator) settings).hasNext();
                    if (iA3 == 0) { block = 39; continue; }
                case 34:
                    fsAdapter = ((api.java.util.Iterator) settings).next();
                    fsAdapter = bridge.Runtime.cast(fsAdapter, api.V.FilterImpExEntry.class);
                    rootDir = ((api.V.FilterImpExEntry) fsAdapter).c();
                    if (rootDir == null) { block = 36; continue; }
                case 35:
                    iA4 = ((api.V.FilterMetaImpExEntry) rootDir).getId();
                    rootDir = api.java.lang.Integer.valueOf(iA4);
                    block = 37; continue;
                case 36:
                    rootDir = o1;
                case 37:
                    iA4 = api.f7.q.b0(o3, rootDir);
                    if (iA4 != 0) { block = 33; continue; }
                case 38:
                    ((api.V.FilterImpExEntry) fsAdapter).e(o1);
                    block = 33; continue;
                case 39:
                    settings = api.M.ExportAssistantImpl$d.$allocate();
                    ((api.M.ExportAssistantImpl$d) settings).$init(o0);
                    fsAdapter = "filters";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(fsAdapter, settings);
                    settings = api.M.ExportAssistantImpl$e.$allocate();
                    ((api.M.ExportAssistantImpl$e) settings).$init(o2);
                    fsAdapter = "annoyances_and_social_filters";
                    ((api.M.ExportAssistantImpl$b) jsonSaver).a(fsAdapter, settings);
                    return;
            }
        }
    }

    /** g(Landroid/net/Uri;Ll4/e;)Z */
    public static int g(Object self, Object uri, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                        o1 = ((api.l4.FileSystemAdapter) o1).e(uri);
                        o2 = api.g5.FileValidator.a;
                        o3 = api.B5.FileType.Zip;
                        o3 = ((api.B5.FileType) o3).getExtension();
                        ((api.g5.FileValidator) o2).a(o1, o3);
                        o1 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                        i1 = ((api.l4.FileSystemAdapter) o1).o(arg2);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        uri = api.M.ExportAssistantImpl.g;
                        arg2 = ((api.l4.Url) arg2).a();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Directory to zip doesn\'t exist, path: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.Logger) uri).warn(arg2);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        uri = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.M.ExportAssistantImpl) self).zipperFactory;
                        o2 = ((api.M.ExportAssistantImpl) self).fsAdapter;
                        o3 = ((api.r4.AndroidZipperFactory) o1).a(o2);
                        o4 = ((api.l4.Url) arg2).a();
                        o6 = "";
                        o7 = api.r4.ZipCompression.BestCompression;
                        i9 = 16;
                        i10 = 0;
                        o10 = null;
                        i8 = 0;
                        o8 = null;
                        o5 = uri;
                        iA1 = api.r4.AndroidZipper$a.b(o3, o4, o5, o6, o7, o8, i9, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return iA1;
                case 6:
                    arg2 = api.M.ExportAssistantImpl.g;
                    o1 = "The error occurred while zipping a cache dir";
                    ((api.C3.Logger) arg2).error(o1, uri);
                    return i0;
            }
        }
    }
}
