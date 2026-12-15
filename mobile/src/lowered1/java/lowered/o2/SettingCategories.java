package lowered.o2;

/** SettingCategories.kt (o2.u0) */
public final class SettingCategories {
    /** Lo2/u0; */
    public static Object a;
    /** Lo2/v0; */
    public static Object root;
    /** Lo2/v0; */
    public static Object general;
    /** Lo2/v0; */
    public static Object updates;
    /** Lo2/v0; */
    public static Object advanced;
    /** Lo2/v0; */
    public static Object automation;
    /** Lo2/v0; */
    public static Object filtering;
    /** Lo2/v0; */
    public static Object network;
    /** Lo2/v0; */
    public static Object httpsFiltering;
    /** Lo2/v0; */
    public static Object httpsFilteredWebsites;
    /** Lo2/v0; */
    public static Object proxy;
    /** Lo2/v0; */
    public static Object support;
    /** Lo2/v0; */
    public static Object aboutApp;
    /** Lo2/v0; */
    public static Object extensions;
    /** Lo2/v0; */
    public static Object filters;
    /** Lo2/v0$a; */
    public static Object lowLevelScreen;
    /** Lo2/v0; */
    public static Object lowLevelDnsFiltering;
    /** Lo2/v0; */
    public static Object lowLevelFiltering;
    /** Lo2/v0; */
    public static Object lowLevelHttpsFiltering;
    /** Lo2/v0; */
    public static Object lowLevelOutboundProxy;
    /** Lo2/v0; */
    public static Object lowLevelProtection;
    /** Lo2/v0; */
    public static Object lowLevelLocalVpn;
    /** Lo2/v0; */
    public static Object lowLevelMiscellaneous;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i16 = 0, i17 = 0, i18 = 0, i24 = 0, i25 = 0, i26 = 0;
        o0 = api.o2.SettingCategories.$allocate();
        ((api.o2.SettingCategories) o0).$init();
        api.o2.SettingCategories.a = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o3 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.vs;
        i9 = 0;
        o9 = null;
        i10 = 2;
        ((api.o2.SettingText$g) o3).$init(i1, o9, i10, o9);
        i7 = 28;
        i8 = 0;
        o8 = null;
        o2 = "root";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = o0;
        ((api.o2.SettingCategory) o1).$init(o2, o3, o4, o5, o6, i7, o8);
        api.o2.SettingCategories.root = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.tb;
        ((api.o2.SettingText$g) o13).$init(i1, o9, i10, o9);
        o1 = api.o2.SettingRoutes.a;
        o14 = ((api.o2.SettingRoutes) o1).getGeneral();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.RootGeneralSettings;
        ((api.o2.SettingKey$d) o15).$init(o2);
        i17 = 16;
        i18 = 0;
        o18 = null;
        o12 = "general";
        i16 = 0;
        o16 = null;
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.general = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.P4;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getUpdates();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.GeneralUpdates;
        ((api.o2.SettingKey$d) o3).$init(o4);
        i25 = 16;
        i26 = 0;
        o26 = null;
        o20 = "updates";
        i24 = 0;
        o24 = null;
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.updates = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.wh;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getAdvanced();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.GeneralAdvanced;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "advanced";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.advanced = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.uj;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getAutomation();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.AdvancedAutomation;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o20 = "automation";
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.automation = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.sk;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getFiltering();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.RootFilteringSettings;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "filtering";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.filtering = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.zq;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getNetwork();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.FilteringNetworkSettings;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o20 = "network";
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.network = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.xl;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getHttpsFiltering();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.NetworkHttpsFiltering;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "https_filtering";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.httpsFiltering = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Qe;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getHttpsFilteredWebsites();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.HttpsFilteredWebsites;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o20 = "https_filtered_websites";
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.httpsFilteredWebsites = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.kr;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getProxy();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.NetworkProxy;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "proxy";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.proxy = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.ps;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getSupport();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.RootSupport;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o20 = "support";
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.support = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.Ty;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getAboutApp();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.RootAboutApp;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "about_app";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.aboutApp = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.tk;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o22 = ((api.o2.SettingRoutes) o1).getExtensions();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.FilteringExtensions;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o20 = "extensions";
        o19 = o0;
        o21 = o2;
        o23 = o3;
        ((api.o2.SettingCategory) o19).$init(o20, o21, o22, o23, o24, i25, o26);
        api.o2.SettingCategories.extensions = o0;
        o0 = api.o2.SettingCategory.$allocate();
        o13 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.M8;
        ((api.o2.SettingText$g) o13).$init(i2, o9, i10, o9);
        o14 = ((api.o2.SettingRoutes) o1).getFilters();
        o15 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.FilteringFilters;
        ((api.o2.SettingKey$d) o15).$init(o2);
        o12 = "filters";
        o11 = o0;
        ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
        api.o2.SettingCategories.filters = o0;
        o0 = api.o2.SettingCategory$a.$allocate();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.vh;
        ((api.o2.SettingText$g) o2).$init(i3, o9, i10, o9);
        o3 = api.o2.SettingText$g.$allocate();
        i4 = api.e.l.uh;
        ((api.o2.SettingText$g) o3).$init(i4, o9, i10, o9);
        ((api.o2.SettingCategory$a) o0).$init(o2, o3);
        api.o2.SettingCategories.lowLevelScreen = o0;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.dq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        o11 = api.o2.StaticSettingId.AdvancedLowLevel;
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_dns_filtering";
        o2 = o8;
        o7 = o0;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelDnsFiltering = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.eq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_filtering";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelFiltering = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.fq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_https_filtering";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelHttpsFiltering = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.iq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_outbound_proxy";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelOutboundProxy = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.jq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_protection";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelProtection = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.gq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_local_vpn";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelLocalVpn = o8;
        o8 = api.o2.SettingCategory.$allocate();
        o4 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.hq;
        ((api.o2.SettingText$g) o4).$init(i2, o9, i10, o9);
        o5 = ((api.o2.SettingRoutes) o1).getLowLevel();
        o6 = api.o2.SettingKey$d.$allocate();
        ((api.o2.SettingKey$d) o6).$init(o11);
        o3 = "low_level_miscellaneous";
        o2 = o8;
        ((api.o2.SettingCategory) o2).$init(o3, o4, o5, o6, o7);
        api.o2.SettingCategories.lowLevelMiscellaneous = o8;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lo2/v0; */
    public static Object getAboutApp(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.aboutApp;
        return o0;
    }

    /** b()Lo2/v0; */
    public static Object getAdvanced(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.advanced;
        return o0;
    }

    /** c()Lo2/v0; */
    public static Object getAutomation(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.automation;
        return o0;
    }

    /** d()Lo2/v0; */
    public static Object getExtensions(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.extensions;
        return o0;
    }

    /** e()Lo2/v0; */
    public static Object getFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.filtering;
        return o0;
    }

    /** f()Lo2/v0; */
    public static Object getFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.filters;
        return o0;
    }

    /** g()Lo2/v0; */
    public static Object getGeneral(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.general;
        return o0;
    }

    /** h()Lo2/v0; */
    public static Object getHttpsFilteredWebsites(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.httpsFilteredWebsites;
        return o0;
    }

    /** i()Lo2/v0; */
    public static Object getHttpsFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.httpsFiltering;
        return o0;
    }

    /** j()Lo2/v0; */
    public static Object getLowLevelDnsFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelDnsFiltering;
        return o0;
    }

    /** k()Lo2/v0; */
    public static Object getLowLevelFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelFiltering;
        return o0;
    }

    /** l()Lo2/v0; */
    public static Object getLowLevelHttpsFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelHttpsFiltering;
        return o0;
    }

    /** m()Lo2/v0; */
    public static Object getLowLevelLocalVpn(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelLocalVpn;
        return o0;
    }

    /** n()Lo2/v0; */
    public static Object getLowLevelMiscellaneous(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelMiscellaneous;
        return o0;
    }

    /** o()Lo2/v0; */
    public static Object getLowLevelOutboundProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelOutboundProxy;
        return o0;
    }

    /** p()Lo2/v0; */
    public static Object getLowLevelProtection(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.lowLevelProtection;
        return o0;
    }

    /** q()Lo2/v0; */
    public static Object getNetwork(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.network;
        return o0;
    }

    /** r()Lo2/v0; */
    public static Object getProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.proxy;
        return o0;
    }

    /** s()Lo2/v0; */
    public static Object getRoot(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.root;
        return o0;
    }

    /** t()Lo2/v0; */
    public static Object getSupport(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.support;
        return o0;
    }

    /** u()Lo2/v0; */
    public static Object getUpdates(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingCategories.updates;
        return o0;
    }
}
