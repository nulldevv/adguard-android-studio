package lowered.q0;

/** LogDataManager.kt (q0.a) */
public final class LogDataManager {
    /** Lq0/a$d; */
    public static Object q;
    /** LC3/n; */
    public static Object r;
    /** Le7/g; */
    public static Object s;
    /** Ljava/util/Set; */
    public static Object t;
    /** Lq0/b; */
    public Object sections;
    /** LL/q; */
    public Object impExManager;
    /** Lh/m; */
    public Object pcapManager;
    /** LD1/a; */
    public Object configurations;
    /** LF3/e; */
    public Object connectivityManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lh/k; */
    public Object loggerConfigurator;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lm3/e; */
    public Object bus;
    /** Lx5/u; */
    public Object threader;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** Lr4/a; */
    public Object zipper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.q0.LogDataManager$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q0.LogDataManager$d) o0).$init(o1);
        api.q0.LogDataManager.q = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.q0.LogDataManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.q0.LogDataManager.r = o0;
        o0 = api.q0.LogDataManager$c.e;
        o0 = api.e7.h.b(o0);
        api.q0.LogDataManager.s = o0;
        o0 = api.q0.LogDataManager$h$g.$allocate();
        o1 = api.L.Category.values();
        o1 = api.f7.i.L0(o1);
        ((api.q0.LogDataManager$h$g) o0).$init(o1);
        i1 = 9;
        o1 = new api.q0.LogDataManager$h[i1];
        o2 = api.q0.LogDataManager$h$e.a;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$f.a;
        i3 = 1;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$i.a;
        i3 = 2;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$c.a;
        i3 = 3;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$b.a;
        i3 = 4;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$h.a;
        i3 = 5;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$d.a;
        i3 = 6;
        ((Object[]) o1)[i3] = o2;
        o2 = api.q0.LogDataManager$h$a.a;
        i3 = 7;
        ((Object[]) o1)[i3] = o2;
        i2 = 8;
        ((Object[]) o1)[i2] = o0;
        o0 = api.f7.V.i(o1);
        api.q0.LogDataManager.t = o0;
        return;
    }

    /** <init>(Lq0/b;LL/q;Lh/m;LD1/a;LF3/e;Lw3/f;Ly/c;LJ/i;Lh/d;Lh/k;Lq4/a;Lm3/e;Lr4/b;Lx5/u;LX3/c;Lm3/N;)V */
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
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "impExManager";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "pcapManager";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "loggerConfigurator";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "threading";
        o13 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        ((api.q0.LogDataManager) o0).sections = o1;
        ((api.q0.LogDataManager) o0).impExManager = o2;
        ((api.q0.LogDataManager) o0).pcapManager = o3;
        ((api.q0.LogDataManager) o0).configurations = o4;
        ((api.q0.LogDataManager) o0).connectivityManager = o5;
        ((api.q0.LogDataManager) o0).privateDnsConflictManager = o6;
        ((api.q0.LogDataManager) o0).dnsFilteringManager = o7;
        ((api.q0.LogDataManager) o0).httpsFilteringManager = o8;
        ((api.q0.LogDataManager) o0).appsProvider = o9;
        ((api.q0.LogDataManager) o0).loggerConfigurator = o10;
        ((api.q0.LogDataManager) o0).fsAdapter = o11;
        ((api.q0.LogDataManager) o0).bus = o12;
        ((api.q0.LogDataManager) o0).threader = o14;
        ((api.q0.LogDataManager) o0).jsonSerializer = o15;
        ((api.q0.LogDataManager) o0).threading = o13;
        o1 = zipperFactory;
        o1 = ((api.r4.AndroidZipperFactory) o1).a(o11);
        ((api.q0.LogDataManager) o0).zipper = o1;
        o1 = ((api.m3.Threading) threading).getBackground();
        o2 = api.q0.LogDataManager$a.e;
        ((api.m3.WorkExecutor$P) o1).d(o2);
        return;
    }

    /** a(Lq0/a;Landroid/content/Context;Landroid/net/Uri;Lq0/a$g;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.q0.LogDataManager) arg1).j(arg2, arg3, arg4);
        return;
    }

    /** b(Lq0/a;Landroid/content/Context;Landroid/net/Uri;Lq0/a$k;Ljava/util/Set;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.q0.LogDataManager) arg1).n(arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lq0/a;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.q0.LogDataManager) arg1).bus;
        return arg1;
    }

    /** d(Lq0/a;)Lq4/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.q0.LogDataManager) arg1).fsAdapter;
        return arg1;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.q0.LogDataManager.r;
        return o0;
    }

    /** f()Le7/g; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.q0.LogDataManager.s;
        return o0;
    }

    /** m(Lq0/a;Landroid/content/Context;Landroid/net/Uri;Ljava/util/Set;ILjava/lang/Object;)V */
    public static void m(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.q0.LogDataManager.t;
                case 2:
                    ((api.q0.LogDataManager) arg1).l(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q0.LogDataManager) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = api.K5.MarkdownBuilder.$allocate();
                    ((api.K5.MarkdownBuilder) o1).$init();
                    o2 = "Installed Apps";
                    o1 = ((api.K5.MarkdownBuilder) o1).e(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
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
                    o0 = ((api.K5.MarkdownBuilder) o1).f(o2);
                    o0 = ((api.K5.StringBuilderBase) o0).$toString();
                    return o0;
            }
        }
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.q0.SettingsBundleToExportWithLogs.$allocate();
        o1 = ((api.q0.LogDataManager) self).sections;
        o2 = ((api.q0.LogDataManager) self).jsonSerializer;
        ((api.q0.SettingsBundleToExportWithLogs) o0).$init(o1, o2);
        o1 = api.K5.MarkdownBuilder.$allocate();
        ((api.K5.MarkdownBuilder) o1).$init();
        o1 = ((api.q0.LogDataManager) self).p(o1);
        o1 = ((api.q0.LogDataManager) self).q(o1);
        o1 = ((api.q0.LogDataManager) self).r(o1);
        o2 = "General application Settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getGeneralSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Dev only";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getDevSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "UI Settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getUiSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Filters";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getFiltersSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Filtering settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getFilteringSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Stealth mode settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getStealthSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "HTTPS Filtering info";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getHttpsFilteringInfoSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Outbound Proxy";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getOutboundProxySection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Protection settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getProtectionSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Samsung Pay detection";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getSamsungPayDetectionSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "App conflicts";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getConflictsSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Widgets settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getWidgetSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "VPN service";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getVpnServiceSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Providers";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getProvidersSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "DNS filtering";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getDnsFilteringSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "DNS filters";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getDnsFiltersSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Userscripts";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getExtensionsSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Statistics";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getStatisticsSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Firewall";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getFirewallSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Plus settings";
        o3 = ((api.q0.SettingsBundleToExportWithLogs) o0).getPlusSection();
        o1 = ((api.q0.LogDataManager) self).s(o1, o2, o3);
        o2 = "Integration settings";
        o0 = ((api.q0.SettingsBundleToExportWithLogs) o0).getIntegrationSection();
        o0 = ((api.q0.LogDataManager) self).s(o1, o2, o0);
        o0 = ((api.K5.StringBuilderBase) o0).$toString();
        return o0;
    }

    /** i(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File; */
    public static Object i(Object self, Object context, Object fileName, Object exportConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fileName";
                    api.kotlin.jvm.internal.Intrinsics.g(fileName, o0);
                    o0 = "exportConfig";
                    api.kotlin.jvm.internal.Intrinsics.g(exportConfig, o0);
                    i0 = 0;
                    o0 = null;
                    if (context != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.q0.LogDataManager) self).fsAdapter;
                    o1 = ((api.l4.FileSystemAdapter) o1).d();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o2 = api.B5.FileType.Zip;
                    o2 = ((api.B5.FileType) o2).getExtension();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    fileName = ".";
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    fileName = ((api.java.lang.StringBuilder) o3).$toString();
                    fileName = ((api.l4.Url) o1).b(fileName);
                    o1 = ((api.q0.LogDataManager) self).fsAdapter;
                    i1 = ((api.l4.FileSystemAdapter) o1).o(fileName);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o1).g(fileName);
                case 6:
                    o1 = api.java.io.File.$allocate();
                    fileName = ((api.l4.Url) fileName).a();
                    ((api.java.io.File) o1).$init(fileName);
                case 7:
                    try {
                        fileName = api.android.net.Uri.fromFile(o1);
                        ((api.q0.LogDataManager) self).n(context, fileName, o0, exportConfig);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    o0 = o1;
                    block = 10; continue;
                case 9:
                    context = caughtError;
                    fileName = api.q0.LogDataManager.r;
                    exportConfig = "The error occurred while exporting logs";
                    ((api.C3.Logger) fileName).error(exportConfig, context);
                case 10:
                    return o0;
            }
        }
    }

    /** j(Landroid/content/Context;Landroid/net/Uri;Lq0/a$g;)V */
    public static void j(Object self, Object context, Object uri, Object progressHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q0.LogDataManager.r;
                    o1 = "Database export is starting...";
                    ((api.C3.Logger) o0).info(o1);
                    if (context == null) { block = 31; continue; }
                case 1:
                    if (progressHolder == null) { block = 3; continue; }
                case 2:
                    ((api.q0.LogDataManager$g) progressHolder).d();
                case 3:
                    try {
                        o0 = "base.db";
                        context = ((api.android.content.Context) context).getDatabasePath(o0);
                        i0 = 0;
                        o0 = null;
                        if (context == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        context = ((api.java.io.File) context).getParent();
                        if (context == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(context);
                        iA1 = ((api.java.io.File) o1).exists();
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.java.io.File) o1).isDirectory();
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        context = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o1 = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        if (o1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o0 = ((api.java.io.File) o1).listFiles();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        if (o0 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        iA1 = java.lang.reflect.Array.getLength(o0);
                        i1 = 0;
                        o1 = null;
                        l2 = 0L;
                        i4 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        if (i4 >= iA1) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o5 = ((Object[]) o0)[i4];
                        l5 = ((api.java.io.File) o5).length();
                        l2 = l2 + l5;
                        i4 = i4 + 1;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        context = api.q0.LogDataManager.r;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "The database files size in bytes: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(l2);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) context).info(o4);
                        if (progressHolder != null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        ((api.q0.LogDataManager$g) progressHolder).c(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        o6 = api.java.util.ArrayList.$allocate();
                        iA1 = java.lang.reflect.Array.getLength(o0);
                        ((api.java.util.ArrayList) o6).$init(iA1);
                        iA1 = java.lang.reflect.Array.getLength(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        if (i1 >= iA1) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        o2 = ((Object[]) o0)[i1];
                        if (progressHolder == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        l3 = ((api.java.io.File) o2).length();
                        ((api.q0.LogDataManager$g) progressHolder).e(l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        o3 = api.r4.Zippable$b.$allocate();
                        o4 = ((api.java.io.File) o2).getAbsolutePath();
                        o5 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                        o2 = ((api.java.io.File) o2).getName();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o7 = "log/";
                        ((api.java.lang.StringBuilder) o5).append(o7);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.r4.Zippable$b) o3).$init(o4, o2);
                        ((api.java.util.Collection) o6).add(o3);
                        i1 = i1 + 1;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.q0.LogDataManager) self).zipper;
                        o8 = api.r4.ZipCompression.BestCompression;
                        i10 = 8;
                        i11 = 0;
                        o11 = null;
                        i9 = 0;
                        o9 = null;
                        o7 = uri;
                        iA1 = api.r4.AndroidZipper$a.a(o5, o6, o7, o8, o9, i10, o11);
                        if (iA1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        if (progressHolder == null) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        ((api.q0.LogDataManager$g) progressHolder).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        context = api.java.io.IOException.$allocate();
                        uri = "Failed to create ZIP archive";
                        ((api.java.io.IOException) context).$init(uri);
                        throw (Throwable) context;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    try {
                        context = api.java.io.IOException.$allocate();
                        uri = "There is no DB directory";
                        ((api.java.io.IOException) context).$init(uri);
                        throw (Throwable) context;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 30:
                    uri = api.q0.LogDataManager.r;
                    progressHolder = "Failed to export database";
                    ((api.C3.Logger) uri).error(progressHolder, context);
                    throw (Throwable) context;
                case 31:
                    context = api.java.io.IOException.$allocate();
                    uri = "Context is null";
                    ((api.java.io.IOException) context).$init(uri);
                    throw (Throwable) context;
            }
        }
    }

    /** k(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void k(Object self, Object context, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q0.LogDataManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.q0.LogDataManager$q.$allocate();
        ((api.q0.LogDataManager$q) o1).$init(self, context, uri);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Set;)V */
    public static void l(Object self, Object context, Object uri, Object exportConfig) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "exportConfig";
        api.kotlin.jvm.internal.Intrinsics.g(exportConfig, o0);
        o0 = ((api.q0.LogDataManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.q0.LogDataManager$r.$allocate();
        ((api.q0.LogDataManager$r) o1).$init(self, context, uri, exportConfig);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Landroid/content/Context;Landroid/net/Uri;Lq0/a$k;Ljava/util/Set;)V */
    public static void n(Object self, Object context, Object uri, Object progressHolder, Object exportConfig) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q0.LogDataManager.r;
                    o1 = "Logs export is starting...";
                    ((api.C3.Logger) o0).info(o1);
                    if (context == null) { block = 53; continue; }
                case 1:
                    if (progressHolder == null) { block = 3; continue; }
                case 2:
                    ((api.q0.LogDataManager$k) progressHolder).d();
                case 3:
                    o0 = api.java.io.File.$allocate();
                    context = ((api.android.content.Context) context).getCacheDir();
                    o1 = "temp_sanitized_logs";
                    ((api.java.io.File) o0).$init(context, o1);
                    iA1 = ((api.java.io.File) o0).exists();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    api.q7.i.l(o0);
                case 5:
                    ((api.java.io.File) o0).mkdirs();
                case 6:
                    try {
                        context = ((api.q0.LogDataManager) self).u(exportConfig);
                        exportConfig = ((api.java.lang.Iterable) context).iterator();
                        l1 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i3 = ((api.java.util.Iterator) exportConfig).hasNext();
                        if (i3 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.java.util.Iterator) exportConfig).next();
                        o3 = bridge.Runtime.cast(o3, api.q0.LogDataManager$p.class);
                        l3 = ((api.q0.LogDataManager$p) o3).a();
                        l1 = l1 + l3;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        context = caughtError;
                        block = 50; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        exportConfig = api.q0.LogDataManager.r;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "The log files size in bytes: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(l1);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) exportConfig).info(o3);
                        if (progressHolder != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        ((api.q0.LogDataManager$k) progressHolder).c(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        exportConfig = api.f7.q.c();
                        o1 = ((api.java.lang.Iterable) context).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.q0.LogDataManager$p.class);
                        i3 = (o2 instanceof api.q0.LogDataManager$l ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    o4 = "/";
                    if (i3 == 0) { block = 23; continue; }
                case 17:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.q0.LogDataManager$l.class);
                        o3 = ((api.q0.LogDataManager$l) o3).getFiles();
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        i5 = ((api.java.util.Iterator) o3).hasNext();
                        if (i5 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        o5 = ((api.java.util.Iterator) o3).next();
                        o5 = bridge.Runtime.cast(o5, api.l4.Url.class);
                        o6 = ((api.q0.LogDataManager) self).t(o5, o0);
                        if (o6 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    try {
                        o7 = api.r4.Zippable$b.$allocate();
                        o8 = ((api.java.io.File) o6).getAbsolutePath();
                        o9 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o8, o9);
                        o9 = o2;
                        o9 = bridge.Runtime.cast(o9, api.q0.LogDataManager$l.class);
                        o9 = ((api.q0.LogDataManager$l) o9).getKey();
                        o6 = ((api.java.io.File) o6).getName();
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        ((api.java.lang.StringBuilder) o10).append(o9);
                        ((api.java.lang.StringBuilder) o10).append(o4);
                        ((api.java.lang.StringBuilder) o10).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o10).$toString();
                        ((api.r4.Zippable$b) o7).$init(o8, o6);
                        ((api.java.util.List) exportConfig).add(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 21:
                    try {
                        if (progressHolder == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        o6 = ((api.q0.LogDataManager) self).fsAdapter;
                        l5 = ((api.l4.FileSystemAdapter) o6).q(o5);
                        ((api.q0.LogDataManager$k) progressHolder).e(l5);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        i3 = (o2 instanceof api.q0.LogDataManager$m ? 1 : 0);
                        if (i3 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.q0.LogDataManager$m.class);
                        o3 = ((api.q0.LogDataManager$m) o3).getFiles();
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 25:
                    try {
                        i5 = ((api.java.util.Iterator) o3).hasNext();
                        if (i5 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    try {
                        o5 = ((api.java.util.Iterator) o3).next();
                        o5 = bridge.Runtime.cast(o5, api.l4.Url.class);
                        o6 = ((api.l4.Url) o5).c();
                        o7 = o2;
                        o7 = bridge.Runtime.cast(o7, api.q0.LogDataManager$m.class);
                        o7 = ((api.q0.LogDataManager$m) o7).getKey();
                        if (o7 == null) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 27:
                    try {
                        o7 = o2;
                        o7 = bridge.Runtime.cast(o7, api.q0.LogDataManager$m.class);
                        o7 = ((api.q0.LogDataManager$m) o7).getKey();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        ((api.java.lang.StringBuilder) o8).append(o4);
                        ((api.java.lang.StringBuilder) o8).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o8).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 28:
                    try {
                        o7 = api.r4.Zippable$b.$allocate();
                        o8 = ((api.l4.Url) o5).a();
                        ((api.r4.Zippable$b) o7).$init(o8, o6);
                        ((api.java.util.List) exportConfig).add(o7);
                        if (progressHolder == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    try {
                        o6 = ((api.q0.LogDataManager) self).fsAdapter;
                        l5 = ((api.l4.FileSystemAdapter) o6).q(o5);
                        ((api.q0.LogDataManager$k) progressHolder).e(l5);
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 30:
                    try {
                        i3 = (o2 instanceof api.q0.LogDataManager$n ? 1 : 0);
                        if (i3 == 0) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 31:
                    try {
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.q0.LogDataManager$n.class);
                        o3 = ((api.q0.LogDataManager$n) o3).getUrl();
                        o3 = ((api.l4.Url) o3).c();
                        o5 = o2;
                        o5 = bridge.Runtime.cast(o5, api.q0.LogDataManager$n.class);
                        o5 = ((api.q0.LogDataManager$n) o5).getKey();
                        if (o5 == null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 32:
                    try {
                        o5 = o2;
                        o5 = bridge.Runtime.cast(o5, api.q0.LogDataManager$n.class);
                        o5 = ((api.q0.LogDataManager$n) o5).getKey();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o5);
                        ((api.java.lang.StringBuilder) o6).append(o4);
                        ((api.java.lang.StringBuilder) o6).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 33:
                    try {
                        o4 = api.r4.Zippable$b.$allocate();
                        o5 = o2;
                        o5 = bridge.Runtime.cast(o5, api.q0.LogDataManager$n.class);
                        o5 = ((api.q0.LogDataManager$n) o5).getUrl();
                        o5 = ((api.l4.Url) o5).a();
                        ((api.r4.Zippable$b) o4).$init(o5, o3);
                        ((api.java.util.List) exportConfig).add(o4);
                        if (progressHolder == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 34:
                    try {
                        o3 = ((api.q0.LogDataManager) self).fsAdapter;
                        o2 = bridge.Runtime.cast(o2, api.q0.LogDataManager$n.class);
                        o2 = ((api.q0.LogDataManager$n) o2).getUrl();
                        l2 = ((api.l4.FileSystemAdapter) o3).q(o2);
                        ((api.q0.LogDataManager$k) progressHolder).e(l2);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 35:
                    try {
                        i3 = (o2 instanceof api.q0.LogDataManager$o ? 1 : 0);
                        if (i3 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 36:
                    try {
                        o3 = api.r4.Zippable$c.$allocate();
                        o4 = o2;
                        o4 = bridge.Runtime.cast(o4, api.q0.LogDataManager$o.class);
                        o4 = ((api.q0.LogDataManager$o) o4).c();
                        o5 = o2;
                        o5 = bridge.Runtime.cast(o5, api.q0.LogDataManager$o.class);
                        o5 = ((api.q0.LogDataManager$o) o5).b();
                        ((api.r4.Zippable$c) o3).$init(o4, o5);
                        ((api.java.util.List) exportConfig).add(o3);
                        if (progressHolder == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 37:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.q0.LogDataManager$o.class);
                        o2 = ((api.q0.LogDataManager$o) o2).c();
                        i3 = 3;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        l2 = api.x3.CharSequenceExtensions.b(o2, i5, i5, i3, o4);
                        ((api.q0.LogDataManager$k) progressHolder).e(l2);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 38:
                    try {
                        o2 = api.f7.q.a(exportConfig);
                        o1 = ((api.q0.LogDataManager) self).zipper;
                        o4 = api.r4.ZipCompression.BestCompression;
                        i6 = 8;
                        i7 = 0;
                        o7 = null;
                        i5 = 0;
                        o5 = null;
                        o3 = uri;
                        iA2 = api.r4.AndroidZipper$a.a(o1, o2, o3, o4, o5, i6, o7);
                        if (iA2 == 0) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 39:
                    try {
                        if (progressHolder == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 40:
                    try {
                        ((api.q0.LogDataManager$k) progressHolder).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 41:
                    try {
                        context = ((api.java.lang.Iterable) context).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 42:
                    try {
                        iA2 = ((api.java.util.Iterator) context).hasNext();
                        if (iA2 == 0) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 43:
                    try {
                        uri = ((api.java.util.Iterator) context).next();
                        uri = bridge.Runtime.cast(uri, api.q0.LogDataManager$p.class);
                        iA3 = (uri instanceof api.q0.LogDataManager$b ? 1 : 0);
                        if (iA3 == 0) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 44:
                    try {
                        uri = bridge.Runtime.cast(uri, api.q0.LogDataManager$b.class);
                        ((api.q0.LogDataManager$b) uri).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 45:
                    block = 42; continue;
                case 46:
                    iA1 = ((api.java.io.File) o0).exists();
                    if (iA1 == 0) { block = 48; continue; }
                case 47:
                    api.q7.i.l(o0);
                case 48:
                    return;
                case 49:
                    try {
                        context = api.java.io.IOException.$allocate();
                        uri = "Failed to create ZIP archive";
                        ((api.java.io.IOException) context).$init(uri);
                        throw (Throwable) context;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 50:
                    iA2 = ((api.java.io.File) o0).exists();
                    if (iA2 == 0) { block = 52; continue; }
                case 51:
                    api.q7.i.l(o0);
                case 52:
                    throw (Throwable) context;
                case 53:
                    context = api.java.io.IOException.$allocate();
                    uri = "Context is null";
                    ((api.java.io.IOException) context).$init(uri);
                    throw (Throwable) context;
            }
        }
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "ddMM_HHmmss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.java.text.DateFormat) o0).format(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "adguard_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "logs";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.q0.LogDataManager) self).configurations;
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

    /** p(LK5/a;)LK5/a; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "Application information";
        ((api.K5.MarkdownBuilder) arg1).e(o0);
        o0 = ((api.q0.LogDataManager) self).configurations;
        o0 = ((api.D1.Configurations) o0).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "app_version = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.q0.LogDataManager) self).configurations;
        o1 = ((api.D1.Configurations) o1).c();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "version_title = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = api.com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        o3 = "getCoreLibsVersions(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        o2 = ((api.q0.LogDataManager) self).v(o2);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "core_libs_versions = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = "dns_libs_versions = 2.10.2";
        o4 = "multikit_version = 4.0.24";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4};
        o0 = api.f7.q.p(o0);
        ((api.K5.MarkdownBuilder) arg1).f(o0);
        return arg1;
    }

    /** q(LK5/a;)LK5/a; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "Current device information";
        ((api.K5.MarkdownBuilder) arg1).e(o0);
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
        o0 = api.f7.q.p(o0);
        ((api.K5.MarkdownBuilder) arg1).f(o0);
        o0 = api.android.os.Build$VERSION.SECURITY_PATCH;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "security_patch = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.K5.MarkdownBuilder) arg1).g(o0);
        return arg1;
    }

    /** r(LK5/a;)LK5/a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = "Environment information";
        ((api.K5.MarkdownBuilder) arg1).e(o0);
        o0 = ((api.q0.LogDataManager) self).connectivityManager;
        o0 = ((api.F3.ConnectivityManager) o0).j();
        o0 = ((api.F3.ConnectivityManager$c) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "connectivity_state = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.q0.LogDataManager) self).privateDnsConflictManager;
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = api.w3.PrivateDnsConflictManager$a.a(o1, i4, i2, o3);
        o1 = ((api.w3.c) o1).getMessage();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "private_dns = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = ((api.q0.LogDataManager) self).dnsFilteringManager;
        o2 = ((api.y.DnsFilteringManager) o2).G1();
        o3 = ((api.y.DnsFilteringManager$d) o2).a();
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
        o2 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "system_dns = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = ((api.q0.LogDataManager) self).httpsFilteringManager;
        o3 = ((api.J.HttpsFilteringManager) o3).G1();
        o3 = ((api.J.HttpsFilteringManager$d) o3).a();
        o3 = ((api.q0.LogDataManager) self).w(o3);
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "https_filtering = ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = ((api.java.lang.StringBuilder) o4).$toString();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3};
        o0 = api.f7.q.p(o0);
        ((api.K5.MarkdownBuilder) arg1).f(o0);
        return arg1;
    }

    /** s(LK5/a;Ljava/lang/String;Ljava/util/Map;)LK5/a; */
    public static Object s(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.K5.MarkdownBuilder) arg1).e(arg2);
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
                    ((api.K5.MarkdownBuilder) arg1).f(arg2);
                    return arg1;
            }
        }
    }

    /** t(Ll4/e;Ljava/io/File;)Ljava/io/File; */
    public static Object t(Object self, Object originalUrl, Object tempDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l4.Url) originalUrl).c();
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(tempDir, o0);
                    tempDir = api.q0.LogDataManager.q;
                    tempDir = api.q0.LogDataManager$d.a(tempDir);
                    o0 = "";
                    tempDir = ((api.java.util.regex.Pattern) tempDir).matcher(o0);
                    o0 = "matcher(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(tempDir, o0);
                    o0 = ((api.q0.LogDataManager) self).fsAdapter;
                    o0 = ((api.l4.FileSystemAdapter) o0).n(originalUrl);
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    tempDir = api.q0.LogDataManager.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to open input stream for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(originalUrl);
                    originalUrl = ", skipping file";
                    ((api.java.lang.StringBuilder) o0).append(originalUrl);
                    originalUrl = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) tempDir).warn(originalUrl);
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
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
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
                        tempDir = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        api.q7.Closeable.a(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        api.q7.Closeable.a(o3, o2);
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
                        api.q7.Closeable.a(o0, tempDir);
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
                        api.q7.Closeable.a(o3, tempDir);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    o0 = api.q0.LogDataManager.r;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed to sanitize log file ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(originalUrl);
                    originalUrl = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).error(originalUrl, tempDir);
                    o1 = o2;
                case 20:
                    return o1;
            }
        }
    }

    /** u(Ljava/util/Set;)Ljava/util/List; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 45; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.q0.LogDataManager$h.class);
                    o3 = api.q0.LogDataManager$h$e.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.q0.LogDataManager) self).loggerConfigurator;
                    o2 = ((api.h.LoggerConfigurator) o2).e();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l4.FileSystemAdapter) o3).r(o2);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.f7.q.m();
                case 6:
                    o3 = api.q0.LogDataManager$l.$allocate();
                    o4 = "log";
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$l) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 7:
                    o3 = api.q0.LogDataManager$h$f.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    o2 = ((api.q0.LogDataManager) self).pcapManager;
                    o2 = ((api.h.PcapManager) o2).b();
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.q0.LogDataManager) self).fsAdapter;
                    o5 = ((api.l4.FileSystemAdapter) o6).k(o5);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 9; continue;
                case 11:
                    o2 = api.q0.LogDataManager$m.$allocate();
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$m) o2).$init(o3, o4, o5);
                case 12:
                    o3 = o2;
                    block = 43; continue;
                case 13:
                    o3 = api.q0.LogDataManager$h$c.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    o2 = api.q0.LogDataManager.q;
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.q0.LogDataManager$d) o2).b(o3);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l4.FileSystemAdapter) o3).r(o2);
                    o3 = api.q0.Comparisons$s.$allocate();
                    ((api.q0.Comparisons$s) o3).$init();
                    o2 = api.f7.q.S0(o2, o3);
                    i3 = 3;
                    o2 = api.f7.q.V0(o2, i3);
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.f7.q.m();
                case 17:
                    o3 = api.q0.LogDataManager$m.$allocate();
                    o4 = "dump";
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$m) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 18:
                    o3 = api.q0.LogDataManager$h$h.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 23; continue; }
                case 19:
                    o2 = api.q0.LogDataManager.q;
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.q0.LogDataManager$d) o2).g(o3);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l4.FileSystemAdapter) o3).r(o2);
                    if (o2 != null) { block = 22; continue; }
                case 21:
                    o2 = api.f7.q.m();
                case 22:
                    o3 = api.q0.LogDataManager$m.$allocate();
                    o4 = "android preferences";
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$m) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 23:
                    o3 = api.q0.LogDataManager$h$b.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 28; continue; }
                case 24:
                    o2 = api.q0.LogDataManager.q;
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.q0.LogDataManager$d) o2).c(o3);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.q0.LogDataManager) self).fsAdapter;
                    o2 = ((api.l4.FileSystemAdapter) o3).r(o2);
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    o2 = api.f7.q.m();
                case 27:
                    o3 = api.q0.LogDataManager$m.$allocate();
                    o4 = "har";
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$m) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 28:
                    o3 = api.q0.LogDataManager$h$i.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o2 = ((api.q0.LogDataManager) self).h();
                    o3 = api.q0.LogDataManager$o.$allocate();
                    o4 = "state.md";
                    ((api.q0.LogDataManager$o) o3).$init(o4, o2);
                    block = 43; continue;
                case 30:
                    o3 = api.q0.LogDataManager$h$d.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    o2 = ((api.q0.LogDataManager) self).g();
                    o3 = api.q0.LogDataManager$o.$allocate();
                    o4 = "installed_apps.txt";
                    ((api.q0.LogDataManager$o) o3).$init(o4, o2);
                    block = 43; continue;
                case 32:
                    o3 = api.q0.LogDataManager$h$a.a;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    o2 = ((api.q0.LogDataManager) self).threader;
                    o2 = ((api.x5.Threader) o2).a();
                    o3 = api.q0.LogDataManager$o.$allocate();
                    o4 = "thread_dump.txt";
                    ((api.q0.LogDataManager$o) o3).$init(o4, o2);
                    block = 43; continue;
                case 34:
                    i3 = (o2 instanceof api.q0.LogDataManager$h$g ? 1 : 0);
                    if (i3 == 0) { block = 44; continue; }
                case 35:
                    o3 = "settings";
                    o5 = ".zip";
                    o3 = api.java.io.File.createTempFile(o3, o5);
                    o2 = bridge.Runtime.cast(o2, api.q0.LogDataManager$h$g.class);
                    o2 = ((api.q0.LogDataManager$h$g) o2).a();
                    o5 = ((api.q0.LogDataManager) self).impExManager;
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    o6 = api.android.net.Uri.fromFile(o3);
                    o5 = ((api.L.StorageImpExManager) o5).c(o6);
                    o6 = api.q0.LogDataManager.r;
                    o7 = ((api.j0.CollectRequisiteExportResult) o5).a();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Export requisite collecting result is: ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.C3.Logger) o6).debug(o7);
                    i7 = (o5 instanceof api.j0.CollectRequisiteExportResult$a ? 1 : 0);
                    if (i7 == 0) { block = 37; continue; }
                case 36:
                    o5 = bridge.Runtime.cast(o5, api.j0.CollectRequisiteExportResult$a.class);
                    block = 38; continue;
                case 37:
                    o5 = o4;
                case 38:
                    if (o5 == null) { block = 41; continue; }
                case 39:
                    o7 = ((api.q0.LogDataManager) self).impExManager;
                    o8 = api.android.net.Uri.fromFile(o3);
                    o9 = api.j0.RequisiteForExport.$allocate();
                    o10 = ((api.j0.CollectRequisiteExportResult$a) o5).b();
                    o10 = ((api.j0.RequisiteForExport) o10).c();
                    o5 = ((api.j0.CollectRequisiteExportResult$a) o5).b();
                    o5 = ((api.j0.RequisiteForExport) o5).b();
                    o2 = api.f7.q.b1(o2);
                    ((api.j0.RequisiteForExport) o9).$init(o10, o5, o2);
                    o2 = ((api.L.StorageImpExManager) o7).g(o8, o9);
                    if (o2 == null) { block = 41; continue; }
                case 40:
                    o2 = ((api.j0.ExportState) o2).a();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "Storage export result is: ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o6).debug(o2);
                    block = 42; continue;
                case 41:
                    o2 = "Failed to export settings to the logs";
                    ((api.C3.Logger) o6).error(o2);
                case 42:
                    o2 = api.q0.LogDataManager$n.$allocate();
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    o3 = ((api.java.io.File) o3).getAbsolutePath();
                    o6 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o6);
                    o3 = ((api.l4.FileSystemAdapter) o5).k(o3);
                    o5 = ((api.q0.LogDataManager) self).fsAdapter;
                    ((api.q0.LogDataManager$n) o2).$init(o3, o4, o5);
                    block = 12; continue;
                case 43:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 44:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 45:
                    return o0;
            }
        }
    }

    /** v(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String; */
    public static Object v(Object self, Object arg1) throws Throwable {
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

    /** w(LJ/l;)Ljava/lang/String; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.J.HttpsFilteringState) arg1).getHttpsFilteringEnabled();
                    o1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.J.CertificateInfo) o1).g();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    o3 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.J.CertificateInfo) o3).e();
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    o4 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o4 = ((api.J.CertificateInfo) o4).f();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l4 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 10; continue;
                case 9:
                    o4 = o2;
                case 10:
                    o5 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o5 = ((api.J.CertificateInfo) o5).c();
                    block = 13; continue;
                case 12:
                    o5 = o2;
                case 13:
                    arg1 = ((api.J.HttpsFilteringState) arg1).getCertificateInfo();
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.J.CertificateInfo) arg1).d();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    l6 = ((api.java.util.Date) arg1).getTime();
                    o2 = api.java.lang.Long.valueOf(l6);
                case 16:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "enabled: ";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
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
