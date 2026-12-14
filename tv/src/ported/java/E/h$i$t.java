package E;

/** FilteringLogEvents.kt */
public final class h$i$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final E.h$i$t e;

    static {
        E.h$i$t item = new E.h$i$t();
        e = item;
    }

    public h$i$t() {
        super(1);
    }

    public final com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules a(f3.a rulesView) {
        kotlin.jvm.internal.p.f((Object) rulesView, "rulesView");
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules = new com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules();
        E.h$i item = E.h.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule = E.h$i.d(item, rulesView, "url");
        appliedRules.url = nativeFilterRule;
        com.adguard.filter.NativeFilterRule nativeFilterRule2 = E.h$i.d(item, rulesView, "referrer");
        appliedRules.referrer = nativeFilterRule2;
        com.adguard.filter.NativeFilterRule nativeFilterRule3 = E.h$i.d(item, rulesView, "basicContent");
        appliedRules.basicContent = nativeFilterRule3;
        com.adguard.filter.NativeFilterRule[] array = E.h$i.e(item, rulesView, "replace");
        appliedRules.replace = array;
        com.adguard.filter.NativeFilterRule[] array2 = E.h$i.e(item, rulesView, "urltransform");
        appliedRules.urltransform = array2;
        com.adguard.filter.NativeFilterRule[] array3 = E.h$i.e(item, rulesView, "csp");
        appliedRules.csp = array3;
        com.adguard.filter.NativeFilterRule[] array4 = E.h$i.e(item, rulesView, "cookie");
        appliedRules.cookie = array4;
        com.adguard.filter.NativeFilterRule[] array5 = E.h$i.e(item, rulesView, "stealth");
        appliedRules.stealth = array5;
        com.adguard.filter.NativeFilterRule[] array6 = E.h$i.e(item, rulesView, "badfilter");
        appliedRules.badfilter = array6;
        com.adguard.filter.NativeFilterRule[] array7 = E.h$i.e(item, rulesView, "removeparam");
        appliedRules.removeparam = array7;
        com.adguard.filter.NativeFilterRule[] array8 = E.h$i.e(item, rulesView, "removeheader");
        appliedRules.removeheader = array8;
        com.adguard.filter.NativeFilterRule[] array9 = E.h$i.e(item, rulesView, "hls");
        appliedRules.hls = array9;
        com.adguard.filter.NativeFilterRule[] array10 = E.h$i.e(item, rulesView, "jsonprune");
        appliedRules.jsonprune = array10;
        com.adguard.filter.NativeFilterRule[] array11 = E.h$i.e(item, rulesView, "permissions");
        appliedRules.permissions = array11;
        com.adguard.filter.NativeFilterRule[] array12 = E.h$i.e(item, rulesView, "referrerpolicy");
        appliedRules.referrerpolicy = array12;
        com.adguard.filter.NativeFilterRule[] array13 = E.h$i.e(item, rulesView, "extension");
        appliedRules.extension = array13;
        com.adguard.filter.NativeFilterRule[] array14 = E.h$i.e(item, rulesView, "xmlprune");
        appliedRules.xmlprune = array14;
        return appliedRules;
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules = this.a(item);
        return appliedRules;
    }
}
