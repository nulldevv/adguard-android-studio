package p570o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p315e.C7996l;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: o2.u0, reason: use source file name */
/* JADX INFO: compiled from: SettingCategories.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b%\u0010\b¨\u00066"}, m34209d2 = {"Lo2/u0;", "", "<init>", "()V", "Lo2/v0;", "b", "Lo2/v0;", "s", "()Lo2/v0;", "root", "c", "g", "general", DateTokenConverter.CONVERTER_KEY, "u", "updates", "e", "advanced", "f", "automation", "filtering", "h", "q", "network", IntegerTokenConverter.CONVERTER_KEY, "httpsFiltering", "j", "httpsFilteredWebsites", "k", "r", "proxy", "l", "t", "support", "m", "a", "aboutApp", "n", "extensions", "o", "filters", "Lo2/v0$a;", "p", "Lo2/v0$a;", "lowLevelScreen", "lowLevelDnsFiltering", "lowLevelFiltering", "lowLevelHttpsFiltering", "lowLevelOutboundProxy", "lowLevelProtection", "v", "lowLevelLocalVpn", "w", "lowLevelMiscellaneous", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingCategories {

    /* JADX INFO: renamed from: a */
    public static final SettingCategories f38571a = new SettingCategories();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SettingCategory root = new SettingCategory("root", new SettingText.Resource(C7996l.f30570vs, null, 2, null), null, null, null, 28, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final SettingCategory general;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final SettingCategory updates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final SettingCategory advanced;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final SettingCategory automation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final SettingCategory filtering;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final SettingCategory network;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final SettingCategory httpsFiltering;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final SettingCategory httpsFilteredWebsites;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final SettingCategory proxy;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final SettingCategory support;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final SettingCategory aboutApp;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final SettingCategory extensions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final SettingCategory filters;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final SettingCategory.Screen lowLevelScreen;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final SettingCategory lowLevelDnsFiltering;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final SettingCategory lowLevelFiltering;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final SettingCategory lowLevelHttpsFiltering;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final SettingCategory lowLevelOutboundProxy;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final SettingCategory lowLevelProtection;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final SettingCategory lowLevelLocalVpn;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final SettingCategory lowLevelMiscellaneous;

    static {
        SettingText.Resource resource = new SettingText.Resource(C7996l.f30467tb, null, 2, null);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        general = new SettingCategory("general", resource, settingRoutes.m35488g(), new SettingKey.Static(StaticSettingId.RootGeneralSettings), null, 16, null);
        updates = new SettingCategory("updates", new SettingText.Resource(C7996l.f29177P4, null, 2, null), settingRoutes.m35496o(), new SettingKey.Static(StaticSettingId.GeneralUpdates), null, 16, null);
        advanced = new SettingCategory("advanced", new SettingText.Resource(C7996l.f30602wh, null, 2, null), settingRoutes.m35483b(), new SettingKey.Static(StaticSettingId.GeneralAdvanced), null, 16, null);
        automation = new SettingCategory("automation", new SettingText.Resource(C7996l.f30518uj, null, 2, null), settingRoutes.m35484c(), new SettingKey.Static(StaticSettingId.AdvancedAutomation), null, 16, null);
        filtering = new SettingCategory("filtering", new SettingText.Resource(C7996l.f30433sk, null, 2, null), settingRoutes.m35486e(), new SettingKey.Static(StaticSettingId.RootFilteringSettings), null, 16, null);
        network = new SettingCategory("network", new SettingText.Resource(C7996l.f30740zq, null, 2, null), settingRoutes.m35493l(), new SettingKey.Static(StaticSettingId.FilteringNetworkSettings), null, 16, null);
        httpsFiltering = new SettingCategory("https_filtering", new SettingText.Resource(C7996l.f30649xl, null, 2, null), settingRoutes.m35490i(), new SettingKey.Static(StaticSettingId.NetworkHttpsFiltering), null, 16, null);
        httpsFilteredWebsites = new SettingCategory("https_filtered_websites", new SettingText.Resource(C7996l.f29234Qe, null, 2, null), settingRoutes.m35489h(), new SettingKey.Static(StaticSettingId.HttpsFilteredWebsites), null, 16, null);
        proxy = new SettingCategory("proxy", new SettingText.Resource(C7996l.f30096kr, null, 2, null), settingRoutes.m35494m(), new SettingKey.Static(StaticSettingId.NetworkProxy), null, 16, null);
        support = new SettingCategory("support", new SettingText.Resource(C7996l.f30312ps, null, 2, null), settingRoutes.m35495n(), new SettingKey.Static(StaticSettingId.RootSupport), null, 16, null);
        aboutApp = new SettingCategory("about_app", new SettingText.Resource(C7996l.f29380Ty, null, 2, null), settingRoutes.m35482a(), new SettingKey.Static(StaticSettingId.RootAboutApp), null, 16, null);
        extensions = new SettingCategory("extensions", new SettingText.Resource(C7996l.f30476tk, null, 2, null), settingRoutes.m35485d(), new SettingKey.Static(StaticSettingId.FilteringExtensions), null, 16, null);
        filters = new SettingCategory("filters", new SettingText.Resource(C7996l.f29055M8, null, 2, null), settingRoutes.m35487f(), new SettingKey.Static(StaticSettingId.FilteringFilters), null, 16, null);
        SettingCategory.Screen screen = new SettingCategory.Screen(new SettingText.Resource(C7996l.f30559vh, null, 2, null), new SettingText.Resource(C7996l.f30516uh, null, 2, null));
        lowLevelScreen = screen;
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f29795dq, null, 2, null);
        SettingRoute settingRouteM35492k = settingRoutes.m35492k();
        StaticSettingId staticSettingId = StaticSettingId.AdvancedLowLevel;
        lowLevelDnsFiltering = new SettingCategory("low_level_dns_filtering", resource2, settingRouteM35492k, new SettingKey.Static(staticSettingId), screen);
        lowLevelFiltering = new SettingCategory("low_level_filtering", new SettingText.Resource(C7996l.f29838eq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
        lowLevelHttpsFiltering = new SettingCategory("low_level_https_filtering", new SettingText.Resource(C7996l.f29881fq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
        lowLevelOutboundProxy = new SettingCategory("low_level_outbound_proxy", new SettingText.Resource(C7996l.f30010iq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
        lowLevelProtection = new SettingCategory("low_level_protection", new SettingText.Resource(C7996l.f30052jq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
        lowLevelLocalVpn = new SettingCategory("low_level_local_vpn", new SettingText.Resource(C7996l.f29924gq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
        lowLevelMiscellaneous = new SettingCategory("low_level_miscellaneous", new SettingText.Resource(C7996l.f29967hq, null, 2, null), settingRoutes.m35492k(), new SettingKey.Static(staticSettingId), screen);
    }

    /* JADX INFO: renamed from: a */
    public final SettingCategory m36154a() {
        return aboutApp;
    }

    /* JADX INFO: renamed from: b */
    public final SettingCategory m36155b() {
        return advanced;
    }

    /* JADX INFO: renamed from: c */
    public final SettingCategory m36156c() {
        return automation;
    }

    /* JADX INFO: renamed from: d */
    public final SettingCategory m36157d() {
        return extensions;
    }

    /* JADX INFO: renamed from: e */
    public final SettingCategory m36158e() {
        return filtering;
    }

    /* JADX INFO: renamed from: f */
    public final SettingCategory m36159f() {
        return filters;
    }

    /* JADX INFO: renamed from: g */
    public final SettingCategory m36160g() {
        return general;
    }

    /* JADX INFO: renamed from: h */
    public final SettingCategory m36161h() {
        return httpsFilteredWebsites;
    }

    /* JADX INFO: renamed from: i */
    public final SettingCategory m36162i() {
        return httpsFiltering;
    }

    /* JADX INFO: renamed from: j */
    public final SettingCategory m36163j() {
        return lowLevelDnsFiltering;
    }

    /* JADX INFO: renamed from: k */
    public final SettingCategory m36164k() {
        return lowLevelFiltering;
    }

    /* JADX INFO: renamed from: l */
    public final SettingCategory m36165l() {
        return lowLevelHttpsFiltering;
    }

    /* JADX INFO: renamed from: m */
    public final SettingCategory m36166m() {
        return lowLevelLocalVpn;
    }

    /* JADX INFO: renamed from: n */
    public final SettingCategory m36167n() {
        return lowLevelMiscellaneous;
    }

    /* JADX INFO: renamed from: o */
    public final SettingCategory m36168o() {
        return lowLevelOutboundProxy;
    }

    /* JADX INFO: renamed from: p */
    public final SettingCategory m36169p() {
        return lowLevelProtection;
    }

    /* JADX INFO: renamed from: q */
    public final SettingCategory m36170q() {
        return network;
    }

    /* JADX INFO: renamed from: r */
    public final SettingCategory m36171r() {
        return proxy;
    }

    /* JADX INFO: renamed from: s */
    public final SettingCategory m36172s() {
        return root;
    }

    /* JADX INFO: renamed from: t */
    public final SettingCategory m36173t() {
        return support;
    }

    /* JADX INFO: renamed from: u */
    public final SettingCategory m36174u() {
        return updates;
    }
}
