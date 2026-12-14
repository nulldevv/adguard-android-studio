package G;

/** FilteringLogEvents.kt */
public final class h$i$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final G.h$i$t e;

    static {
        G.h$i$t item = new G.h$i$t();
        e = item;
    }

    public h$i$t() {
        super(1);
    }

    public final com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules a(c4.a rulesView) {
        kotlin.jvm.internal.p.g((Object) rulesView, "rulesView");
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules = new com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules();
        G.h$i item = G.h.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule = G.h$i.d(item, rulesView, "url");
        appliedRules.url = nativeFilterRule;
        com.adguard.filter.NativeFilterRule nativeFilterRule2 = G.h$i.d(item, rulesView, "referrer");
        appliedRules.referrer = nativeFilterRule2;
        com.adguard.filter.NativeFilterRule nativeFilterRule3 = G.h$i.d(item, rulesView, "basicContent");
        appliedRules.basicContent = nativeFilterRule3;
        com.adguard.filter.NativeFilterRule[] array = G.h$i.e(item, rulesView, "replace");
        appliedRules.replace = array;
        com.adguard.filter.NativeFilterRule[] array2 = G.h$i.e(item, rulesView, "urltransform");
        appliedRules.urltransform = array2;
        com.adguard.filter.NativeFilterRule[] array3 = G.h$i.e(item, rulesView, "csp");
        appliedRules.csp = array3;
        com.adguard.filter.NativeFilterRule[] array4 = G.h$i.e(item, rulesView, "cookie");
        appliedRules.cookie = array4;
        com.adguard.filter.NativeFilterRule[] array5 = G.h$i.e(item, rulesView, "stealth");
        appliedRules.stealth = array5;
        com.adguard.filter.NativeFilterRule[] array6 = G.h$i.e(item, rulesView, "badfilter");
        appliedRules.badfilter = array6;
        com.adguard.filter.NativeFilterRule[] array7 = G.h$i.e(item, rulesView, "removeparam");
        appliedRules.removeparam = array7;
        com.adguard.filter.NativeFilterRule[] array8 = G.h$i.e(item, rulesView, "removeheader");
        appliedRules.removeheader = array8;
        com.adguard.filter.NativeFilterRule[] array9 = G.h$i.e(item, rulesView, "hls");
        appliedRules.hls = array9;
        com.adguard.filter.NativeFilterRule[] array10 = G.h$i.e(item, rulesView, "jsonprune");
        appliedRules.jsonprune = array10;
        com.adguard.filter.NativeFilterRule[] array11 = G.h$i.e(item, rulesView, "permissions");
        appliedRules.permissions = array11;
        com.adguard.filter.NativeFilterRule[] array12 = G.h$i.e(item, rulesView, "referrerpolicy");
        appliedRules.referrerpolicy = array12;
        com.adguard.filter.NativeFilterRule[] array13 = G.h$i.e(item, rulesView, "extension");
        appliedRules.extension = array13;
        com.adguard.filter.NativeFilterRule[] array14 = G.h$i.e(item, rulesView, "xmlprune");
        appliedRules.xmlprune = array14;
        return appliedRules;
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules = this.a(item);
        return appliedRules;
    }
}
