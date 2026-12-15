package lowered.l0;

/** LogDataManager.kt (l0.a) */
public final class LogDataManager {
    /** Ll0/a$d; */
    public static Object q;
    /** LF2/n; */
    public static Object r;
    /** Lm6/g; */
    public static Object s;
    /** Ljava/util/Set; */
    public static Object t;
    /** Ll0/b; */
    public Object sections;
    /** LJ/o; */
    public Object impExManager;
    /** Lh/m; */
    public Object pcapManager;
    /** Ls1/a; */
    public Object configurations;
    /** LI2/e; */
    public Object connectivityManager;
    /** Lz2/f; */
    public Object privateDnsConflictManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** LH/g; */
    public Object httpsFilteringManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lh/k; */
    public Object loggerConfigurator;
    /** Lt3/a; */
    public Object fsAdapter;
    /** Lp2/e; */
    public Object bus;
    /** Lt4/t; */
    public Object threader;
    /** La3/c; */
    public Object jsonSerializer;
    /** Lp2/M; */
    public Object threading;
    /** Lu3/a; */
    public Object zipper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.l0.LogDataManager$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.l0.LogDataManager$d) o0).$init(o1);
        api.l0.LogDataManager.q = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.l0.LogDataManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.l0.LogDataManager.r = o0;
        o0 = api.l0.LogDataManager$c.e;
        o0 = api.m6.h.a(o0);
        api.l0.LogDataManager.s = o0;
        o0 = api.l0.LogDataManager$e$g.$allocate();
        o1 = api.J.Category.values();
        o1 = api.n6.i.G0(o1);
        ((api.l0.LogDataManager$e$g) o0).$init(o1);
        i1 = 9;
        o1 = new api.l0.LogDataManager$e[i1];
        o2 = api.l0.LogDataManager$e$e.a;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$f.a;
        i3 = 1;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$i.a;
        i3 = 2;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$c.a;
        i3 = 3;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$b.a;
        i3 = 4;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$h.a;
        i3 = 5;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$d.a;
        i3 = 6;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.LogDataManager$e$a.a;
        i3 = 7;
        ((Object[]) o1)[i3] = o2;
        i2 = 8;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.V.i(o1);
        api.l0.LogDataManager.t = o0;
        return;
    }

    /** <init>(Ll0/b;LJ/o;Lh/m;Ls1/a;LI2/e;Lz2/f;Lw/b;LH/g;Lh/d;Lh/k;Lt3/a;Lp2/e;Lu3/b;Lt4/t;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object sections, Object impExManager, Object pcapManager, Object configurations, Object connectivityManager, Object privateDnsConflictManager, Object dnsFilteringManager, Object httpsFilteringManager, Object appsProvider, Object loggerConfigurator, Object fsAdapter, Object bus, Object zipperFactory, Object threader, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o0 = self;
        o1 = sections;
        o2 = impExManager;
        o3 = pcapManager;
        o4 = configurations;
        o5 = connectivityManager;
        o6 = privateDnsConflictManager;
        o7 = dnsFilteringManager;
        o8 = httpsFilteringManager;
        o9 = appsProvider;
        o10 = loggerConfigurator;
        o11 = fsAdapter;
        o12 = bus;
        o13 = zipperFactory;
        o14 = threader;
        o15 = jsonSerializer;
        o0 = "sections";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "impExManager";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o0 = "pcapManager";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
        o0 = "loggerConfigurator";
        api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(o11, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(o12, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.f(o14, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(o15, o0);
        o0 = "threading";
        o13 = threading;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        ((api.l0.LogDataManager) o0).sections = o1;
        ((api.l0.LogDataManager) o0).impExManager = o2;
        ((api.l0.LogDataManager) o0).pcapManager = o3;
        ((api.l0.LogDataManager) o0).configurations = o4;
        ((api.l0.LogDataManager) o0).connectivityManager = o5;
        ((api.l0.LogDataManager) o0).privateDnsConflictManager = o6;
        ((api.l0.LogDataManager) o0).dnsFilteringManager = o7;
        ((api.l0.LogDataManager) o0).httpsFilteringManager = o8;
        ((api.l0.LogDataManager) o0).appsProvider = o9;
        ((api.l0.LogDataManager) o0).loggerConfigurator = o10;
        ((api.l0.LogDataManager) o0).fsAdapter = o11;
        ((api.l0.LogDataManager) o0).bus = o12;
        ((api.l0.LogDataManager) o0).threader = o14;
        ((api.l0.LogDataManager) o0).jsonSerializer = o15;
        ((api.l0.LogDataManager) o0).threading = o13;
        o1 = zipperFactory;
        o1 = ((api.u3.AndroidZipperFactory) o1).a(o11);
        ((api.l0.LogDataManager) o0).zipper = o1;
        o1 = ((api.p2.Threading) threading).getBackground();
        o2 = api.l0.LogDataManager$a.e;
        ((api.p2.WorkExecutor$O) o1).a(o2);
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.l0.LogDataManager.r;
        return o0;
    }

    /** b()Lm6/g; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.l0.LogDataManager.s;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l0.LogDataManager) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = api.G4.MarkdownBuilder.$allocate();
                    ((api.G4.MarkdownBuilder) o1).$init();
                    o2 = "Installed Apps";
                    o1 = ((api.G4.MarkdownBuilder) o1).e(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o3).a();
                    o5 = ((api.h.AppsProvider$d) o3).b();
                    i3 = ((api.h.AppsProvider$d) o3).c();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "app_name: ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ", package_name: ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ", uid: ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.G4.MarkdownBuilder) o1).f(o2);
                    o0 = ((api.G4.StringBuilderBase) o0).$toString();
                    return o0;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.l0.SettingsBundleToExportWithLogs.$allocate();
        o1 = ((api.l0.LogDataManager) self).sections;
        o2 = ((api.l0.LogDataManager) self).jsonSerializer;
        ((api.l0.SettingsBundleToExportWithLogs) o0).$init(o1, o2);
        o1 = api.G4.MarkdownBuilder.$allocate();
        ((api.G4.MarkdownBuilder) o1).$init();
        o1 = ((api.l0.LogDataManager) self).g(o1);
        o1 = ((api.l0.LogDataManager) self).h(o1);
        o1 = ((api.l0.LogDataManager) self).i(o1);
        o2 = "General application Settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getGeneralSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Dev only";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getDevSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "UI Settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getUiSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Filters";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getFiltersSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Filtering settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getFilteringSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Stealth mode settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getStealthSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "HTTPS Filtering info";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getHttpsFilteringInfoSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Outbound Proxy";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getOutboundProxySection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Protection settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getProtectionSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Samsung Pay detection";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getSamsungPayDetectionSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "App conflicts";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getConflictsSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Widgets settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getWidgetSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "VPN service";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getVpnServiceSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Providers";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getProvidersSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "DNS filtering";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getDnsFilteringSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "DNS filters";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getDnsFiltersSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Userscripts";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getExtensionsSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Statistics";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getStatisticsSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Firewall";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getFirewallSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Plus settings";
        o3 = ((api.l0.SettingsBundleToExportWithLogs) o0).getPlusSection();
        o1 = ((api.l0.LogDataManager) self).j(o1, o2, o3);
        o2 = "Integration settings";
        o0 = ((api.l0.SettingsBundleToExportWithLogs) o0).getIntegrationSection();
        o0 = ((api.l0.LogDataManager) self).j(o1, o2, o0);
        o0 = ((api.G4.StringBuilderBase) o0).$toString();
        return o0;
    }

    /** e(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File; */
    public static Object e(Object self, Object context, Object fileName, Object exportConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fileName";
                    api.kotlin.jvm.internal.Intrinsics.f(fileName, o0);
                    o0 = "exportConfig";
                    api.kotlin.jvm.internal.Intrinsics.f(exportConfig, o0);
                    i0 = 0;
                    o0 = null;
                    if (context != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.l0.LogDataManager) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o1).e();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o2 = api.x4.FileType.Zip;
                    o2 = ((api.x4.FileType) o2).getExtension();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    fileName = ".";
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    fileName = ((api.java.lang.StringBuilder) o3).$toString();
                    fileName = ((api.o3.Url) o1).b(fileName);
                    o1 = ((api.l0.LogDataManager) self).fsAdapter;
                    i1 = ((api.o3.FileSystemAdapter) o1).r(fileName);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o1).i(fileName);
                case 6:
                    o1 = api.java.io.File.$allocate();
                    fileName = ((api.o3.Url) fileName).a();
                    ((api.java.io.File) o1).$init(fileName);
                case 7:
                    try {
                        fileName = api.android.net.Uri.fromFile(o1);
                        ((api.l0.LogDataManager) self).f(context, fileName, o0, exportConfig);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    o0 = o1;
                    block = 10; continue;
                case 9:
                    context = caughtError;
                    fileName = api.l0.LogDataManager.r;
                    exportConfig = "The error occurred while exporting logs";
                    ((api.F2.Logger) fileName).error(exportConfig, context);
                case 10:
                    return o0;
            }
        }
    }

    /** f(Landroid/content/Context;Landroid/net/Uri;Ll0/a$f;Ljava/util/Set;)V */
    public static void f(Object self, Object context, Object uri, Object progressHolder, Object exportConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    progressHolder = api.l0.LogDataManager.r;
                    o0 = "Logs export is starting...";
                    ((api.F2.Logger) progressHolder).info(o0);
                    if (context == null) { block = 41; continue; }
                case 1:
                    progressHolder = api.java.io.File.$allocate();
                    context = ((api.android.content.Context) context).getCacheDir();
                    o0 = "temp_sanitized_logs";
                    ((api.java.io.File) progressHolder).$init(context, o0);
                    iA1 = ((api.java.io.File) progressHolder).exists();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    api.y6.i.l(progressHolder);
                case 3:
                    ((api.java.io.File) progressHolder).mkdirs();
                case 4:
                    try {
                        context = ((api.l0.LogDataManager) self).l(exportConfig);
                        exportConfig = ((api.java.lang.Iterable) context).iterator();
                        l0 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Iterator) exportConfig).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Iterator) exportConfig).next();
                        o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$k.class);
                        l2 = ((api.l0.LogDataManager$k) o2).a();
                        l0 = l0 + l2;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        context = caughtError;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        exportConfig = api.l0.LogDataManager.r;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "The log files size in bytes: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(l0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) exportConfig).info(o0);
                        exportConfig = api.n6.q.c();
                        o0 = ((api.java.lang.Iterable) context).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.l0.LogDataManager$k.class);
                        i2 = (o1 instanceof api.l0.LogDataManager$g ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    o3 = "/";
                    if (i2 == 0) { block = 16; continue; }
                case 12:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$g.class);
                        o2 = ((api.l0.LogDataManager$g) o2).getFiles();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.o3.Url.class);
                        o4 = ((api.l0.LogDataManager) self).k(o4, progressHolder);
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        o5 = api.u3.Zippable$b.$allocate();
                        o6 = ((api.java.io.File) o4).getAbsolutePath();
                        o7 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                        o7 = o1;
                        o7 = bridge.Runtime.cast(o7, api.l0.LogDataManager$g.class);
                        o7 = ((api.l0.LogDataManager$g) o7).getKey();
                        o4 = ((api.java.io.File) o4).getName();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        ((api.java.lang.StringBuilder) o8).append(o3);
                        ((api.java.lang.StringBuilder) o8).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.u3.Zippable$b) o5).$init(o6, o4);
                        ((api.java.util.List) exportConfig).add(o5);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i2 = (o1 instanceof api.l0.LogDataManager$h ? 1 : 0);
                        if (i2 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$h.class);
                        o2 = ((api.l0.LogDataManager$h) o2).getFiles();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.o3.Url.class);
                        o5 = ((api.o3.Url) o4).c();
                        o6 = o1;
                        o6 = bridge.Runtime.cast(o6, api.l0.LogDataManager$h.class);
                        o6 = ((api.l0.LogDataManager$h) o6).getKey();
                        if (o6 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        o6 = o1;
                        o6 = bridge.Runtime.cast(o6, api.l0.LogDataManager$h.class);
                        o6 = ((api.l0.LogDataManager$h) o6).getKey();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        o6 = api.u3.Zippable$b.$allocate();
                        o4 = ((api.o3.Url) o4).a();
                        ((api.u3.Zippable$b) o6).$init(o4, o5);
                        ((api.java.util.List) exportConfig).add(o6);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        i2 = (o1 instanceof api.l0.LogDataManager$i ? 1 : 0);
                        if (i2 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$i.class);
                        o2 = ((api.l0.LogDataManager$i) o2).getUrl();
                        o2 = ((api.o3.Url) o2).c();
                        o4 = o1;
                        o4 = bridge.Runtime.cast(o4, api.l0.LogDataManager$i.class);
                        o4 = ((api.l0.LogDataManager$i) o4).getKey();
                        if (o4 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 24:
                    try {
                        o4 = o1;
                        o4 = bridge.Runtime.cast(o4, api.l0.LogDataManager$i.class);
                        o4 = ((api.l0.LogDataManager$i) o4).getKey();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 25:
                    try {
                        o3 = api.u3.Zippable$b.$allocate();
                        o1 = bridge.Runtime.cast(o1, api.l0.LogDataManager$i.class);
                        o1 = ((api.l0.LogDataManager$i) o1).getUrl();
                        o1 = ((api.o3.Url) o1).a();
                        ((api.u3.Zippable$b) o3).$init(o1, o2);
                        ((api.java.util.List) exportConfig).add(o3);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 26:
                    try {
                        i2 = (o1 instanceof api.l0.LogDataManager$j ? 1 : 0);
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 27:
                    try {
                        o2 = api.u3.Zippable$c.$allocate();
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.l0.LogDataManager$j.class);
                        o3 = ((api.l0.LogDataManager$j) o3).c();
                        o1 = bridge.Runtime.cast(o1, api.l0.LogDataManager$j.class);
                        o1 = ((api.l0.LogDataManager$j) o1).b();
                        ((api.u3.Zippable$c) o2).$init(o3, o1);
                        ((api.java.util.List) exportConfig).add(o2);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 28:
                    try {
                        o1 = api.n6.q.a(exportConfig);
                        o0 = ((api.l0.LogDataManager) self).zipper;
                        o3 = api.u3.ZipCompression.BestCompression;
                        i5 = 8;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = uri;
                        iA2 = api.u3.AndroidZipper$a.a(o0, o1, o2, o3, o4, i5, o6);
                        if (iA2 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 29:
                    try {
                        context = ((api.java.lang.Iterable) context).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 30:
                    try {
                        iA2 = ((api.java.util.Iterator) context).hasNext();
                        if (iA2 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 31:
                    try {
                        uri = ((api.java.util.Iterator) context).next();
                        uri = bridge.Runtime.cast(uri, api.l0.LogDataManager$k.class);
                        iA4 = (uri instanceof api.l0.LogDataManager$b ? 1 : 0);
                        if (iA4 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 32:
                    try {
                        uri = bridge.Runtime.cast(uri, api.l0.LogDataManager$b.class);
                        ((api.l0.LogDataManager$b) uri).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 33:
                    block = 30; continue;
                case 34:
                    iA1 = ((api.java.io.File) progressHolder).exists();
                    if (iA1 == 0) { block = 36; continue; }
                case 35:
                    api.y6.i.l(progressHolder);
                case 36:
                    return;
                case 37:
                    try {
                        context = api.java.io.IOException.$allocate();
                        uri = "Failed to create ZIP archive";
                        ((api.java.io.IOException) context).$init(uri);
                        throw (Throwable) context;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 38:
                    iA2 = ((api.java.io.File) progressHolder).exists();
                    if (iA2 == 0) { block = 40; continue; }
                case 39:
                    api.y6.i.l(progressHolder);
                case 40:
                    throw (Throwable) context;
                case 41:
                    context = api.java.io.IOException.$allocate();
                    uri = "Context is null";
                    ((api.java.io.IOException) context).$init(uri);
                    throw (Throwable) context;
            }
        }
    }

    /** g(LG4/a;)LG4/a; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "Application information";
        ((api.G4.MarkdownBuilder) arg1).e(o0);
        o0 = ((api.l0.LogDataManager) self).configurations;
        o0 = ((api.s1.Configurations) o0).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "app_version = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.l0.LogDataManager) self).configurations;
        o1 = ((api.s1.Configurations) o1).c();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "version_title = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = api.com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        o3 = "getCoreLibsVersions(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        o2 = ((api.l0.LogDataManager) self).m(o2);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "core_libs_versions = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = "dns_libs_versions = 2.10.2";
        o4 = "multikit_version = 4.0.24";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4};
        o0 = api.n6.q.p(o0);
        ((api.G4.MarkdownBuilder) arg1).f(o0);
        return arg1;
    }

    /** h(LG4/a;)LG4/a; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "Current device information";
        ((api.G4.MarkdownBuilder) arg1).e(o0);
        o0 = api.android.os.Build.BRAND;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "brand = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.android.os.Build.MANUFACTURER;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "manufacturer = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = api.android.os.Build.MODEL;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "model = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = api.android.os.Build$VERSION.RELEASE;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "version = ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = ((api.java.lang.StringBuilder) o4).$toString();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3};
        o0 = api.n6.q.p(o0);
        ((api.G4.MarkdownBuilder) arg1).f(o0);
        o0 = api.android.os.Build$VERSION.SECURITY_PATCH;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "security_patch = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.G4.MarkdownBuilder) arg1).g(o0);
        return arg1;
    }

    /** i(LG4/a;)LG4/a; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = "Environment information";
        ((api.G4.MarkdownBuilder) arg1).e(o0);
        o0 = ((api.l0.LogDataManager) self).connectivityManager;
        o0 = ((api.I2.ConnectivityManager) o0).j();
        o0 = ((api.I2.ConnectivityManager$c) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "connectivity_state = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.l0.LogDataManager) self).privateDnsConflictManager;
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = api.z2.PrivateDnsConflictManager$a.a(o1, i4, i2, o3);
        o1 = ((api.z2.c) o1).getMessage();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "private_dns = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = ((api.l0.LogDataManager) self).dnsFilteringManager;
        o2 = ((api.w.DnsFilteringManager) o2).I();
        o3 = ((api.w.DnsFilteringManager$c) o2).a();
        i10 = 62;
        i11 = 0;
        o11 = null;
        o4 = ", ";
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        o2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "system_dns = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = ((api.l0.LogDataManager) self).httpsFilteringManager;
        o3 = ((api.H.HttpsFilteringManager) o3).I();
        o3 = ((api.H.HttpsFilteringManager$b) o3).a();
        o3 = ((api.l0.LogDataManager) self).n(o3);
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "https_filtering = ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = ((api.java.lang.StringBuilder) o4).$toString();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3};
        o0 = api.n6.q.p(o0);
        ((api.G4.MarkdownBuilder) arg1).f(o0);
        return arg1;
    }

    /** j(LG4/a;Ljava/lang/String;Ljava/util/Map;)LG4/a; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.G4.MarkdownBuilder) arg1).e(arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.Map) arg3).size();
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 3:
                    ((api.G4.MarkdownBuilder) arg1).f(arg2);
                    return arg1;
            }
        }
    }

    /** k(Lo3/c;Ljava/io/File;)Ljava/io/File; */
    public static Object k(Object self, Object originalUrl, Object tempDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.Url) originalUrl).c();
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(tempDir, o0);
                    tempDir = api.l0.LogDataManager.q;
                    tempDir = api.l0.LogDataManager$d.a(tempDir);
                    o0 = "";
                    tempDir = ((api.java.util.regex.Pattern) tempDir).matcher(o0);
                    o0 = "matcher(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(tempDir, o0);
                    o0 = ((api.l0.LogDataManager) self).fsAdapter;
                    o0 = ((api.o3.FileSystemAdapter) o0).h(originalUrl);
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    tempDir = api.l0.LogDataManager.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to open input stream for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(originalUrl);
                    originalUrl = ", skipping file";
                    ((api.java.lang.StringBuilder) o0).append(originalUrl);
                    originalUrl = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) tempDir).warn(originalUrl);
                    return o2;
                case 2:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(o0);
                        ((api.java.io.BufferedReader) o3).$init(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.io.BufferedWriter.$allocate();
                        o4 = api.io.sentry.instrumentation.file.SentryFileWriter.$allocate();
                        ((api.io.sentry.instrumentation.file.SentryFileWriter) o4).$init(o1);
                        ((api.java.io.BufferedWriter) o0).$init(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.io.BufferedReader) o3).readLine();
                        if (o4 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(o4);
                        ((api.java.util.regex.Matcher) tempDir).reset(o4);
                        o4 = "$1: [stripped]";
                        o4 = ((api.java.util.regex.Matcher) tempDir).replaceAll(o4);
                        ((api.java.io.Writer) o0).write(o4);
                        ((api.java.io.BufferedWriter) o0).newLine();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        tempDir = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        tempDir = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        api.y6.Closeable.a(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        api.y6.Closeable.a(o3, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 20; continue;
                case 11:
                    tempDir = caughtError;
                    block = 19; continue;
                case 12:
                    tempDir = caughtError;
                    block = 16; continue;
                case 13:
                    try {
                        throw (Throwable) tempDir;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o1 = caughtError;
                case 15:
                    try {
                        api.y6.Closeable.a(o0, tempDir);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) tempDir;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    o0 = caughtError;
                case 18:
                    try {
                        api.y6.Closeable.a(o3, tempDir);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    o0 = api.l0.LogDataManager.r;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed to sanitize log file ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(originalUrl);
                    originalUrl = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).error(originalUrl, tempDir);
                    o1 = o2;
                case 20:
                    return o1;
            }
        }
    }

    /** l(Ljava/util/Set;)Ljava/util/List; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 45; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$e.class);
                    o3 = api.l0.LogDataManager$e$e.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.l0.LogDataManager) self).loggerConfigurator;
                    o2 = ((api.h.LoggerConfigurator) o2).e();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o3).c(o2);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.n6.q.m();
                case 6:
                    o3 = api.l0.LogDataManager$g.$allocate();
                    o4 = "log";
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$g) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 7:
                    o3 = api.l0.LogDataManager$e$f.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    o2 = ((api.l0.LogDataManager) self).pcapManager;
                    o2 = ((api.h.PcapManager) o2).b();
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = api.n6.q.x(o2, i1);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.l0.LogDataManager) self).fsAdapter;
                    o5 = ((api.o3.FileSystemAdapter) o6).j(o5);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 9; continue;
                case 11:
                    o2 = api.l0.LogDataManager$h.$allocate();
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$h) o2).$init(o3, o4, o5);
                case 12:
                    o3 = o2;
                    block = 43; continue;
                case 13:
                    o3 = api.l0.LogDataManager$e$c.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    o2 = api.l0.LogDataManager.q;
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l0.LogDataManager$d) o2).b(o3);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o3).c(o2);
                    o3 = api.l0.Comparisons$l.$allocate();
                    ((api.l0.Comparisons$l) o3).$init();
                    o2 = api.n6.q.S0(o2, o3);
                    i3 = 3;
                    o2 = api.n6.q.V0(o2, i3);
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.n6.q.m();
                case 17:
                    o3 = api.l0.LogDataManager$h.$allocate();
                    o4 = "dump";
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 18:
                    o3 = api.l0.LogDataManager$e$h.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 23; continue; }
                case 19:
                    o2 = api.l0.LogDataManager.q;
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l0.LogDataManager$d) o2).g(o3);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o3).c(o2);
                    if (o2 != null) { block = 22; continue; }
                case 21:
                    o2 = api.n6.q.m();
                case 22:
                    o3 = api.l0.LogDataManager$h.$allocate();
                    o4 = "android preferences";
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 23:
                    o3 = api.l0.LogDataManager$e$b.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 28; continue; }
                case 24:
                    o2 = api.l0.LogDataManager.q;
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l0.LogDataManager$d) o2).c(o3);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.l0.LogDataManager) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o3).c(o2);
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    o2 = api.n6.q.m();
                case 27:
                    o3 = api.l0.LogDataManager$h.$allocate();
                    o4 = "har";
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 28:
                    o3 = api.l0.LogDataManager$e$i.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o2 = ((api.l0.LogDataManager) self).d();
                    o3 = api.l0.LogDataManager$j.$allocate();
                    o4 = "state.md";
                    ((api.l0.LogDataManager$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 30:
                    o3 = api.l0.LogDataManager$e$d.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    o2 = ((api.l0.LogDataManager) self).c();
                    o3 = api.l0.LogDataManager$j.$allocate();
                    o4 = "installed_apps.txt";
                    ((api.l0.LogDataManager$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 32:
                    o3 = api.l0.LogDataManager$e$a.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    o2 = ((api.l0.LogDataManager) self).threader;
                    o2 = ((api.t4.Threader) o2).a();
                    o3 = api.l0.LogDataManager$j.$allocate();
                    o4 = "thread_dump.txt";
                    ((api.l0.LogDataManager$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 34:
                    i3 = (o2 instanceof api.l0.LogDataManager$e$g ? 1 : 0);
                    if (i3 == 0) { block = 44; continue; }
                case 35:
                    o3 = "settings";
                    o5 = ".zip";
                    o3 = api.java.io.File.createTempFile(o3, o5);
                    o2 = bridge.Runtime.cast(o2, api.l0.LogDataManager$e$g.class);
                    o2 = ((api.l0.LogDataManager$e$g) o2).a();
                    o5 = ((api.l0.LogDataManager) self).impExManager;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o6 = api.android.net.Uri.fromFile(o3);
                    o5 = ((api.J.StorageImpExManager) o5).a(o6);
                    o6 = api.l0.LogDataManager.r;
                    o7 = ((api.f0.CollectRequisiteExportResult) o5).a();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Export requisite collecting result is: ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.F2.Logger) o6).debug(o7);
                    i7 = (o5 instanceof api.f0.CollectRequisiteExportResult$a ? 1 : 0);
                    if (i7 == 0) { block = 37; continue; }
                case 36:
                    o5 = bridge.Runtime.cast(o5, api.f0.CollectRequisiteExportResult$a.class);
                    block = 38; continue;
                case 37:
                    o5 = o4;
                case 38:
                    if (o5 == null) { block = 41; continue; }
                case 39:
                    o7 = ((api.l0.LogDataManager) self).impExManager;
                    o8 = api.android.net.Uri.fromFile(o3);
                    o9 = api.f0.RequisiteForExport.$allocate();
                    o10 = ((api.f0.CollectRequisiteExportResult$a) o5).b();
                    o10 = ((api.f0.RequisiteForExport) o10).c();
                    o5 = ((api.f0.CollectRequisiteExportResult$a) o5).b();
                    o5 = ((api.f0.RequisiteForExport) o5).b();
                    o2 = api.n6.q.b1(o2);
                    ((api.f0.RequisiteForExport) o9).$init(o10, o5, o2);
                    o2 = ((api.J.StorageImpExManager) o7).b(o8, o9);
                    if (o2 == null) { block = 41; continue; }
                case 40:
                    o2 = ((api.f0.ExportState) o2).a();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "Storage export result is: ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.Logger) o6).debug(o2);
                    block = 42; continue;
                case 41:
                    o2 = "Failed to export settings to the logs";
                    ((api.F2.Logger) o6).error(o2);
                case 42:
                    o2 = api.l0.LogDataManager$i.$allocate();
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    o3 = ((api.java.io.File) o3).getAbsolutePath();
                    o6 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o6);
                    o3 = ((api.o3.FileSystemAdapter) o5).j(o3);
                    o5 = ((api.l0.LogDataManager) self).fsAdapter;
                    ((api.l0.LogDataManager$i) o2).$init(o3, o4, o5);
                    block = 12; continue;
                case 43:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 44:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 45:
                    return o0;
            }
        }
    }

    /** m(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).core;
        o1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).contentScript;
        o2 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).scriptletsLibrary;
        o3 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).stealthScript;
        arg1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).userScriptWrapper;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "[core=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = " contentScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = " scriptletsLibrary=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o2);
        o0 = " stealthScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o0 = " userScriptWrapper=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o4).$toString();
        return arg1;
    }

    /** n(LH/i;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.HttpsFilteringState) arg1).getHttpsFilteringEnabled();
                    o1 = ((api.H.HttpsFilteringState) arg1).getCertificateInfo();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.H.CertificateInfo) o1).g();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    o3 = ((api.H.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.H.CertificateInfo) o3).e();
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    o4 = ((api.H.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o4 = ((api.H.CertificateInfo) o4).f();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l4 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 10; continue;
                case 9:
                    o4 = o2;
                case 10:
                    o5 = ((api.H.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o5 = ((api.H.CertificateInfo) o5).c();
                    block = 13; continue;
                case 12:
                    o5 = o2;
                case 13:
                    arg1 = ((api.H.HttpsFilteringState) arg1).getCertificateInfo();
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.H.CertificateInfo) arg1).d();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    l6 = ((api.java.util.Date) arg1).getTime();
                    o2 = api.java.lang.Long.valueOf(l6);
                case 16:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "enabled: ";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o0 = ", cert_state: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    o0 = ", personal_name: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o0 = ", personal_validation_date: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o4);
                    o0 = ", intermediate_name: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    o0 = ", intermediate_validation_date: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }
}
