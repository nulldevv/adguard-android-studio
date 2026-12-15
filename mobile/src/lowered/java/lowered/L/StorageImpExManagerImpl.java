package lowered.L;

/** StorageImpExManagerImpl.kt (L.r) */
public final class StorageImpExManagerImpl {
    /** LL/r$b; */
    public static Object G;
    /** LC3/n; */
    public static Object H;
    /** LM/c; */
    public Object exportAssistant;
    /** LL/f; */
    public Object fileExtensionResolver;
    /** LL/k; */
    public Object migrationStorageFactory;
    /** LL/h; */
    public Object migrationManagerFactory;
    /** LL/e; */
    public Object exportTerminalProvider;
    /** LL/o; */
    public Object importTerminalsProvider;
    /** LD1/a; */
    public Object configurations;
    /** La1/a; */
    public Object settingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lm/b; */
    public Object automationManager;
    /** Ls/b; */
    public Object conflictCaseManager;
    /** LH/x; */
    public Object firewallManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** LC/d; */
    public Object extensionsManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Ll1/a; */
    public Object vpnSettingsManager;
    /** LO0/a; */
    public Object privateBrowserManager;
    /** LW/c; */
    public Object filteringLogImpexParamsProvider;
    /** LW/b; */
    public Object filteringLogImpexParamsApplier;
    /** Lq4/a; */
    public Object ufsAdapter;
    /** Lm3/L; */
    public Object syncExecutor;
    /** Lx5/g; */
    public Object dateProvider;
    /** LM/a; */
    public Object categorizationAssistant;
    /** LM/g; */
    public Object timelinePointIdentificationAssistant;
    /** LM/e; */
    public Object importAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L.StorageImpExManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L.StorageImpExManagerImpl$b) o0).$init(o1);
        api.L.StorageImpExManagerImpl.G = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.L.StorageImpExManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.L.StorageImpExManagerImpl.H = o0;
        return;
    }

    /** <init>(LD1/a;La1/a;LK0/a;Lm/b;Ls/b;LH/x;LJ/i;Ln0/b;Lp0/a;LI0/d;LY0/c;LZ0/a;LC/d;Lcom/adguard/android/management/filtering/a;Ly/c;Lj1/c;Ll1/a;LO0/a;LW/c;LW/b;Lq4/a;Lm3/L;Lx5/g;LM/a;LM/g;LM/e;LM/c;LL/f;LL/k;LL/h;LL/e;LL/o;)V */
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
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "conflictCaseManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "uiSettingsManager";
        o15 = uiSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "vpnSettingsManager";
        o15 = vpnSettingsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "privateBrowserManager";
        o15 = privateBrowserManager;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "filteringLogImpexParamsProvider";
        o15 = filteringLogImpexParamsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "filteringLogImpexParamsApplier";
        o15 = filteringLogImpexParamsApplier;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "ufsAdapter";
        o15 = ufsAdapter;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "syncExecutor";
        o15 = syncExecutor;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "dateProvider";
        o15 = dateProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "categorizationAssistant";
        o15 = categorizationAssistant;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "timelinePointIdentificationAssistant";
        o15 = timelinePointIdentificationAssistant;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "importAssistant";
        o15 = importAssistant;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "exportAssistant";
        o15 = exportAssistant;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "fileExtensionResolver";
        o15 = fileExtensionResolver;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "migrationStorageFactory";
        o15 = migrationStorageFactory;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "migrationManagerFactory";
        o15 = migrationManagerFactory;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "exportTerminalProvider";
        o15 = exportTerminalProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "importTerminalsProvider";
        o15 = importTerminalsProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        o15 = uiSettingsManager;
        ((api.L.StorageImpExManagerImpl) o0).configurations = o1;
        ((api.L.StorageImpExManagerImpl) o0).settingsManager = o2;
        ((api.L.StorageImpExManagerImpl) o0).plusManager = o3;
        ((api.L.StorageImpExManagerImpl) o0).automationManager = o4;
        ((api.L.StorageImpExManagerImpl) o0).conflictCaseManager = o5;
        ((api.L.StorageImpExManagerImpl) o0).firewallManager = o6;
        ((api.L.StorageImpExManagerImpl) o0).httpsFilteringManager = o7;
        ((api.L.StorageImpExManagerImpl) o0).integrationManager = o8;
        ((api.L.StorageImpExManagerImpl) o0).localizationManager = o9;
        ((api.L.StorageImpExManagerImpl) o0).outboundProxyManager = o10;
        ((api.L.StorageImpExManagerImpl) o0).protectionSettingsManager = o11;
        ((api.L.StorageImpExManagerImpl) o0).samsungPayManager = o12;
        ((api.L.StorageImpExManagerImpl) o0).extensionsManager = o13;
        ((api.L.StorageImpExManagerImpl) o0).filteringManager = o14;
        o1 = dnsFilteringManager;
        ((api.L.StorageImpExManagerImpl) o0).dnsFilteringManager = o1;
        ((api.L.StorageImpExManagerImpl) o0).uiSettingsManager = o15;
        o1 = vpnSettingsManager;
        o2 = privateBrowserManager;
        ((api.L.StorageImpExManagerImpl) o0).vpnSettingsManager = o1;
        ((api.L.StorageImpExManagerImpl) o0).privateBrowserManager = o2;
        o1 = filteringLogImpexParamsProvider;
        o2 = filteringLogImpexParamsApplier;
        ((api.L.StorageImpExManagerImpl) o0).filteringLogImpexParamsProvider = o1;
        ((api.L.StorageImpExManagerImpl) o0).filteringLogImpexParamsApplier = o2;
        o1 = ufsAdapter;
        o2 = syncExecutor;
        ((api.L.StorageImpExManagerImpl) o0).ufsAdapter = o1;
        ((api.L.StorageImpExManagerImpl) o0).syncExecutor = o2;
        o1 = dateProvider;
        o3 = categorizationAssistant;
        ((api.L.StorageImpExManagerImpl) o0).dateProvider = o1;
        ((api.L.StorageImpExManagerImpl) o0).categorizationAssistant = o3;
        o1 = timelinePointIdentificationAssistant;
        o3 = importAssistant;
        ((api.L.StorageImpExManagerImpl) o0).timelinePointIdentificationAssistant = o1;
        ((api.L.StorageImpExManagerImpl) o0).importAssistant = o3;
        o1 = exportAssistant;
        o3 = fileExtensionResolver;
        ((api.L.StorageImpExManagerImpl) o0).exportAssistant = o1;
        ((api.L.StorageImpExManagerImpl) o0).fileExtensionResolver = o3;
        o1 = migrationStorageFactory;
        o3 = migrationManagerFactory;
        ((api.L.StorageImpExManagerImpl) o0).migrationStorageFactory = o1;
        ((api.L.StorageImpExManagerImpl) o0).migrationManagerFactory = o3;
        o1 = exportTerminalProvider;
        o3 = importTerminalsProvider;
        ((api.L.StorageImpExManagerImpl) o0).exportTerminalProvider = o1;
        ((api.L.StorageImpExManagerImpl) o0).importTerminalsProvider = o3;
        o1 = api.L.StorageImpExManagerImpl$a.e;
        ((api.m3.SerialWorkExecutor$L) o2).b(o1);
        return;
    }

    /** A(LL/r;)LL/k; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).migrationStorageFactory;
        return arg1;
    }

    /** B(LL/r;)LI0/d; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).outboundProxyManager;
        return arg1;
    }

    /** C(LL/r;)LK0/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).plusManager;
        return arg1;
    }

    /** D(LL/r;)LO0/a; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).privateBrowserManager;
        return arg1;
    }

    /** E(LL/r;)LY0/c; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).protectionSettingsManager;
        return arg1;
    }

    /** F(LL/r;)LZ0/a; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).samsungPayManager;
        return arg1;
    }

    /** G(LL/r;)La1/a; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).settingsManager;
        return arg1;
    }

    /** H(LL/r;)LM/g; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).timelinePointIdentificationAssistant;
        return arg1;
    }

    /** I(LL/r;)Lq4/a; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).ufsAdapter;
        return arg1;
    }

    /** J(LL/r;)Lj1/c; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).uiSettingsManager;
        return arg1;
    }

    /** K(LL/r;)Ll1/a; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).vpnSettingsManager;
        return arg1;
    }

    /** h(LL/r;)Lm/b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).automationManager;
        return arg1;
    }

    /** i(LL/r;)LM/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).categorizationAssistant;
        return arg1;
    }

    /** j(LL/r;)Ls/b; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).conflictCaseManager;
        return arg1;
    }

    /** k(LL/r;)Ly/c; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).dnsFilteringManager;
        return arg1;
    }

    /** l(LL/r;)LM/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).exportAssistant;
        return arg1;
    }

    /** m(LL/r;)LL/e; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).exportTerminalProvider;
        return arg1;
    }

    /** n(LL/r;)LC/d; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).extensionsManager;
        return arg1;
    }

    /** o(LL/r;)LL/f; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).fileExtensionResolver;
        return arg1;
    }

    /** p(LL/r;)LW/b; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).filteringLogImpexParamsApplier;
        return arg1;
    }

    /** q(LL/r;)LW/c; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).filteringLogImpexParamsProvider;
        return arg1;
    }

    /** r(LL/r;)Lcom/adguard/android/management/filtering/a; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).filteringManager;
        return arg1;
    }

    /** s(LL/r;)LH/x; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).firewallManager;
        return arg1;
    }

    /** t(LL/r;)LJ/i; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).httpsFilteringManager;
        return arg1;
    }

    /** u(LL/r;)LM/e; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).importAssistant;
        return arg1;
    }

    /** v(LL/r;)LL/o; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).importTerminalsProvider;
        return arg1;
    }

    /** w(LL/r;)Ln0/b; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).integrationManager;
        return arg1;
    }

    /** x()LC3/n; */
    public static Object x() throws Throwable {
        Object o0 = null;
        o0 = api.L.StorageImpExManagerImpl.H;
        return o0;
    }

    /** y(LL/r;)Lp0/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).localizationManager;
        return arg1;
    }

    /** z(LL/r;)LL/h; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.L.StorageImpExManagerImpl) arg1).migrationManagerFactory;
        return arg1;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.L.StorageImpExManagerImpl) self).dateProvider;
        o1 = "ddMM_HHmmss";
        o0 = ((api.x5.DateStringProvider) o0).a(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "adguard_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "settings";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.L.StorageImpExManagerImpl) self).configurations;
        o3 = ((api.D1.Configurations) o3).b();
        ((api.java.lang.StringBuilder) o1).append(o3);
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = api.B5.FileType.Zip;
        o0 = ((api.B5.FileType) o0).getExtensionWithDot();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** b(Lj0/e;)V */
    public static void b(Object self, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = ((api.L.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.L.StorageImpExManagerImpl$g.$allocate();
        ((api.L.StorageImpExManagerImpl$g) o1).$init(self, requisite);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }

    /** c(Landroid/net/Uri;)Lj0/a; */
    public static Object c(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.L.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.L.StorageImpExManagerImpl$d.$allocate();
        ((api.L.StorageImpExManagerImpl$d) o1).$init(uri, self);
        uri = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        uri = bridge.Runtime.cast(uri, api.j0.CollectRequisiteExportResult.class);
        o0 = api.L.StorageImpExManagerImpl.H;
        o1 = ((api.j0.CollectRequisiteExportResult) uri).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'collect the data to export\' is processed, result: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).info(o1);
        return uri;
    }

    /** d(Landroid/net/Uri;)Lj0/b; */
    public static Object d(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.L.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.L.StorageImpExManagerImpl$e.$allocate();
        ((api.L.StorageImpExManagerImpl$e) o1).$init(uri, self);
        uri = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        uri = bridge.Runtime.cast(uri, api.j0.CollectRequisiteImportResult.class);
        o0 = api.L.StorageImpExManagerImpl.H;
        o1 = ((api.j0.CollectRequisiteImportResult) uri).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Request \'collect the data to import\' is processed, result: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).info(o1);
        return uri;
    }

    /** e(Landroid/net/Uri;)V */
    public static void e(Object self, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = ((api.L.StorageImpExManagerImpl) self).ufsAdapter;
        ((api.l4.FileSystemAdapter) o0).l(uri);
        return;
    }

    /** f(Lj0/e;)V */
    public static void f(Object self, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = ((api.L.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.L.StorageImpExManagerImpl$c.$allocate();
        ((api.L.StorageImpExManagerImpl$c) o1).$init(requisite);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }

    /** g(Landroid/net/Uri;Lj0/d;)Lj0/c; */
    public static Object g(Object self, Object uri, Object requisiteForExport) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = "requisiteForExport";
        api.kotlin.jvm.internal.Intrinsics.g(requisiteForExport, o0);
        o0 = ((api.L.StorageImpExManagerImpl) self).syncExecutor;
        o1 = api.L.StorageImpExManagerImpl$f.$allocate();
        ((api.L.StorageImpExManagerImpl$f) o1).$init(self, requisiteForExport, uri);
        uri = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        uri = bridge.Runtime.cast(uri, api.j0.ExportState.class);
        requisiteForExport = api.L.StorageImpExManagerImpl.H;
        o0 = ((api.j0.ExportState) uri).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'export settings\' is processed, export state: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) requisiteForExport).info(o0);
        return uri;
    }
}
