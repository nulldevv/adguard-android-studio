package lowered.J;

/** StorageImpExManagerImpl.kt (J.p) */
public final class StorageImpExManagerImpl {
    /** LJ/p$b; */
    public static Object G;
    /** LF2/n; */
    public static Object H;
    /** LK/c; */
    public Object exportAssistant;
    /** LJ/e; */
    public Object fileExtensionResolver;
    /** LJ/j; */
    public Object migrationStorageFactory;
    /** LJ/g; */
    public Object migrationManagerFactory;
    /** LJ/d; */
    public Object exportTerminalProvider;
    /** LJ/n; */
    public Object importTerminalsProvider;
    /** Ls1/a; */
    public Object configurations;
    /** LU0/a; */
    public Object settingsManager;
    /** LE0/a; */
    public Object plusManager;
    /** Lk/b; */
    public Object automationManager;
    /** Lq/b; */
    public Object conflictCaseManager;
    /** LF/x; */
    public Object firewallManager;
    /** LH/g; */
    public Object httpsFilteringManager;
    /** Li0/c; */
    public Object integrationManager;
    /** Lk0/a; */
    public Object localizationManager;
    /** LC0/d; */
    public Object outboundProxyManager;
    /** LS0/a; */
    public Object protectionSettingsManager;
    /** LT0/a; */
    public Object samsungPayManager;
    /** LA/f; */
    public Object extensionsManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** Ld1/c; */
    public Object uiSettingsManager;
    /** Lf1/a; */
    public Object vpnSettingsManager;
    /** LI0/a; */
    public Object privateBrowserManager;
    /** LS/c; */
    public Object filteringLogImpexParamsProvider;
    /** LS/b; */
    public Object filteringLogImpexParamsApplier;
    /** Lt3/a; */
    public Object ufsAdapter;
    /** Lp2/K; */
    public Object syncExecutor;
    /** Lt4/g; */
    public Object dateProvider;
    /** LK/a; */
    public Object categorizationAssistant;
    /** LK/g; */
    public Object timelinePointIdentificationAssistant;
    /** LK/e; */
    public Object importAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.J.StorageImpExManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J.StorageImpExManagerImpl$b) o0).$init(o1);
        api.J.StorageImpExManagerImpl.G = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.J.StorageImpExManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.J.StorageImpExManagerImpl.H = o0;
        return;
    }

    /** <init>(Ls1/a;LU0/a;LE0/a;Lk/b;Lq/b;LF/x;LH/g;Li0/c;Lk0/a;LC0/d;LS0/a;LT0/a;LA/f;Lcom/adguard/android/management/filtering/a;Lw/b;Ld1/c;Lf1/a;LI0/a;LS/c;LS/b;Lt3/a;Lp2/K;Lt4/g;LK/a;LK/g;LK/e;LK/c;LJ/e;LJ/j;LJ/g;LJ/d;LJ/n;)V */
    public static void initialize(Object self, Object configurations, Object settingsManager, Object plusManager, Object automationManager, Object conflictCaseManager, Object firewallManager, Object httpsFilteringManager, Object integrationManager, Object localizationManager, Object outboundProxyManager, Object protectionSettingsManager, Object samsungPayManager, Object extensionsManager, Object filteringManager, Object dnsFilteringManager, Object uiSettingsManager, Object vpnSettingsManager, Object privateBrowserManager, Object filteringLogImpexParamsProvider, Object filteringLogImpexParamsApplier, Object ufsAdapter, Object syncExecutor, Object dateProvider, Object categorizationAssistant, Object timelinePointIdentificationAssistant, Object importAssistant, Object exportAssistant, Object fileExtensionResolver, Object migrationStorageFactory, Object migrationManagerFactory, Object exportTerminalProvider, Object importTerminalsProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o0 = self;
        o1 = configurations;
        o2 = settingsManager;
        o3 = plusManager;
        o4 = automationManager;
        o5 = conflictCaseManager;
        o6 = firewallManager;
        o7 = httpsFilteringManager;
        o8 = integrationManager;
        o9 = localizationManager;
        o10 = outboundProxyManager;
        o11 = protectionSettingsManager;
        o12 = samsungPayManager;
        o13 = extensionsManager;
        o14 = filteringManager;
        o15 = dnsFilteringManager;
        o0 = uiSettingsManager;
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
        o0 = "conflictCaseManager";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o11, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.f(o12, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(o14, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "uiSettingsManager";
        o15 = uiSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "vpnSettingsManager";
        o15 = vpnSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "privateBrowserManager";
        o15 = privateBrowserManager;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "filteringLogImpexParamsProvider";
        o15 = filteringLogImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "filteringLogImpexParamsApplier";
        o15 = filteringLogImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "ufsAdapter";
        o15 = ufsAdapter;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "syncExecutor";
        o15 = syncExecutor;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "dateProvider";
        o15 = dateProvider;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "categorizationAssistant";
        o15 = categorizationAssistant;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "timelinePointIdentificationAssistant";
        o15 = timelinePointIdentificationAssistant;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "importAssistant";
        o15 = importAssistant;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "exportAssistant";
        o15 = exportAssistant;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "fileExtensionResolver";
        o15 = fileExtensionResolver;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "migrationStorageFactory";
        o15 = migrationStorageFactory;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "migrationManagerFactory";
        o15 = migrationManagerFactory;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "exportTerminalProvider";
        o15 = exportTerminalProvider;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "importTerminalsProvider";
        o15 = importTerminalsProvider;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        o15 = uiSettingsManager;
        ((api.J.StorageImpExManagerImpl) o0).configurations = o1;
        ((api.J.StorageImpExManagerImpl) o0).settingsManager = o2;
        ((api.J.StorageImpExManagerImpl) o0).plusManager = o3;
        ((api.J.StorageImpExManagerImpl) o0).automationManager = o4;
        ((api.J.StorageImpExManagerImpl) o0).conflictCaseManager = o5;
        ((api.J.StorageImpExManagerImpl) o0).firewallManager = o6;
        ((api.J.StorageImpExManagerImpl) o0).httpsFilteringManager = o7;
        ((api.J.StorageImpExManagerImpl) o0).integrationManager = o8;
        ((api.J.StorageImpExManagerImpl) o0).localizationManager = o9;
        ((api.J.StorageImpExManagerImpl) o0).outboundProxyManager = o10;
        ((api.J.StorageImpExManagerImpl) o0).protectionSettingsManager = o11;
        ((api.J.StorageImpExManagerImpl) o0).samsungPayManager = o12;
        ((api.J.StorageImpExManagerImpl) o0).extensionsManager = o13;
        ((api.J.StorageImpExManagerImpl) o0).filteringManager = o14;
        o1 = dnsFilteringManager;
        ((api.J.StorageImpExManagerImpl) o0).dnsFilteringManager = o1;
        ((api.J.StorageImpExManagerImpl) o0).uiSettingsManager = o15;
        o1 = vpnSettingsManager;
        o2 = privateBrowserManager;
        ((api.J.StorageImpExManagerImpl) o0).vpnSettingsManager = o1;
        ((api.J.StorageImpExManagerImpl) o0).privateBrowserManager = o2;
        o1 = filteringLogImpexParamsProvider;
        o2 = filteringLogImpexParamsApplier;
        ((api.J.StorageImpExManagerImpl) o0).filteringLogImpexParamsProvider = o1;
        ((api.J.StorageImpExManagerImpl) o0).filteringLogImpexParamsApplier = o2;
        o1 = ufsAdapter;
        o2 = syncExecutor;
        ((api.J.StorageImpExManagerImpl) o0).ufsAdapter = o1;
        ((api.J.StorageImpExManagerImpl) o0).syncExecutor = o2;
        o1 = dateProvider;
        o3 = categorizationAssistant;
        ((api.J.StorageImpExManagerImpl) o0).dateProvider = o1;
        ((api.J.StorageImpExManagerImpl) o0).categorizationAssistant = o3;
        o1 = timelinePointIdentificationAssistant;
        o3 = importAssistant;
        ((api.J.StorageImpExManagerImpl) o0).timelinePointIdentificationAssistant = o1;
        ((api.J.StorageImpExManagerImpl) o0).importAssistant = o3;
        o1 = exportAssistant;
        o3 = fileExtensionResolver;
        ((api.J.StorageImpExManagerImpl) o0).exportAssistant = o1;
        ((api.J.StorageImpExManagerImpl) o0).fileExtensionResolver = o3;
        o1 = migrationStorageFactory;
        o3 = migrationManagerFactory;
        ((api.J.StorageImpExManagerImpl) o0).migrationStorageFactory = o1;
        ((api.J.StorageImpExManagerImpl) o0).migrationManagerFactory = o3;
        o1 = exportTerminalProvider;
        o3 = importTerminalsProvider;
        ((api.J.StorageImpExManagerImpl) o0).exportTerminalProvider = o1;
        ((api.J.StorageImpExManagerImpl) o0).importTerminalsProvider = o3;
        o1 = api.J.StorageImpExManagerImpl$a.e;
        ((api.p2.SerialWorkExecutor$K) o2).b(o1);
        return;
    }

    /** c(LJ/p;)Lk/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).automationManager;
        return arg1;
    }

    /** d(LJ/p;)LK/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).categorizationAssistant;
        return arg1;
    }

    /** e(LJ/p;)Lq/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).conflictCaseManager;
        return arg1;
    }

    /** f(LJ/p;)Lw/b; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).dnsFilteringManager;
        return arg1;
    }

    /** g(LJ/p;)LK/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).exportAssistant;
        return arg1;
    }

    /** h(LJ/p;)LJ/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).exportTerminalProvider;
        return arg1;
    }

    /** i(LJ/p;)LA/f; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).extensionsManager;
        return arg1;
    }

    /** j(LJ/p;)LJ/e; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).fileExtensionResolver;
        return arg1;
    }

    /** k(LJ/p;)LS/c; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).filteringLogImpexParamsProvider;
        return arg1;
    }

    /** l(LJ/p;)Lcom/adguard/android/management/filtering/a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).filteringManager;
        return arg1;
    }

    /** m(LJ/p;)LF/x; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).firewallManager;
        return arg1;
    }

    /** n(LJ/p;)LH/g; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).httpsFilteringManager;
        return arg1;
    }

    /** o(LJ/p;)Li0/c; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).integrationManager;
        return arg1;
    }

    /** p()LF2/n; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.J.StorageImpExManagerImpl.H;
        return o0;
    }

    /** q(LJ/p;)Lk0/a; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).localizationManager;
        return arg1;
    }

    /** r(LJ/p;)LJ/j; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).migrationStorageFactory;
        return arg1;
    }

    /** s(LJ/p;)LC0/d; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).outboundProxyManager;
        return arg1;
    }

    /** t(LJ/p;)LE0/a; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).plusManager;
        return arg1;
    }

    /** u(LJ/p;)LI0/a; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).privateBrowserManager;
        return arg1;
    }

    /** v(LJ/p;)LS0/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).protectionSettingsManager;
        return arg1;
    }

    /** w(LJ/p;)LT0/a; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).samsungPayManager;
        return arg1;
    }

    /** x(LJ/p;)LU0/a; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).settingsManager;
        return arg1;
    }

    /** y(LJ/p;)Ld1/c; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).uiSettingsManager;
        return arg1;
    }

    /** z(LJ/p;)Lf1/a; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.J.StorageImpExManagerImpl) arg1).vpnSettingsManager;
        return arg1;
    }

    /** a(Landroid/net/Uri;)Lf0/a; */
    public static Object a(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.J.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.J.StorageImpExManagerImpl$c.$allocate();
        ((api.J.StorageImpExManagerImpl$c) o1).$init(uri, self);
        uri = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        uri = bridge.Runtime.cast(uri, api.f0.CollectRequisiteExportResult.class);
        o0 = api.J.StorageImpExManagerImpl.H;
        o1 = ((api.f0.CollectRequisiteExportResult) uri).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'collect the data to export\' is processed, result: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.F2.Logger) o0).info(o1);
        return uri;
    }

    /** b(Landroid/net/Uri;Lf0/c;)Lf0/b; */
    public static Object b(Object self, Object uri, Object requisiteForExport) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
        o0 = "requisiteForExport";
        api.kotlin.jvm.internal.Intrinsics.f(requisiteForExport, o0);
        o0 = ((api.J.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.J.StorageImpExManagerImpl$d.$allocate();
        ((api.J.StorageImpExManagerImpl$d) o1).$init(self, requisiteForExport, uri);
        uri = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        uri = bridge.Runtime.cast(uri, api.f0.ExportState.class);
        requisiteForExport = api.J.StorageImpExManagerImpl.H;
        o0 = ((api.f0.ExportState) uri).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'export settings\' is processed, export state: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.Logger) requisiteForExport).info(o0);
        return uri;
    }
}
