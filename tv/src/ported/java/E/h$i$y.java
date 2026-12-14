package E;

/** FilteringLogEvents.kt */
public final class h$i$y extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules e;

    public h$i$y(com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules) {
        super(1);
        this.e = appliedRules;
    }

    public final void a(f3.b rulesView) {
        kotlin.jvm.internal.p.f((Object) rulesView, "rulesView");
        E.h$i item = E.h.e;
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules = this.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule = appliedRules.url;
        E.h$i.i(item, rulesView, "url", nativeFilterRule);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules2 = this.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule2 = appliedRules2.referrer;
        E.h$i.i(item, rulesView, "referrer", nativeFilterRule2);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules3 = this.e;
        com.adguard.filter.NativeFilterRule nativeFilterRule3 = appliedRules3.basicContent;
        E.h$i.i(item, rulesView, "basicContent", nativeFilterRule3);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules4 = this.e;
        com.adguard.filter.NativeFilterRule[] array = appliedRules4.replace;
        E.h$i.j(item, rulesView, "replace", array);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules5 = this.e;
        com.adguard.filter.NativeFilterRule[] array2 = appliedRules5.urltransform;
        E.h$i.j(item, rulesView, "urltransform", array2);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules6 = this.e;
        com.adguard.filter.NativeFilterRule[] array3 = appliedRules6.csp;
        E.h$i.j(item, rulesView, "csp", array3);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules7 = this.e;
        com.adguard.filter.NativeFilterRule[] array4 = appliedRules7.cookie;
        E.h$i.j(item, rulesView, "cookie", array4);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules8 = this.e;
        com.adguard.filter.NativeFilterRule[] array5 = appliedRules8.stealth;
        E.h$i.j(item, rulesView, "stealth", array5);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules9 = this.e;
        com.adguard.filter.NativeFilterRule[] array6 = appliedRules9.badfilter;
        E.h$i.j(item, rulesView, "badfilter", array6);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules10 = this.e;
        com.adguard.filter.NativeFilterRule[] array7 = appliedRules10.removeparam;
        E.h$i.j(item, rulesView, "removeparam", array7);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules11 = this.e;
        com.adguard.filter.NativeFilterRule[] array8 = appliedRules11.removeheader;
        E.h$i.j(item, rulesView, "removeheader", array8);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules12 = this.e;
        com.adguard.filter.NativeFilterRule[] array9 = appliedRules12.hls;
        E.h$i.j(item, rulesView, "hls", array9);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules13 = this.e;
        com.adguard.filter.NativeFilterRule[] array10 = appliedRules13.jsonprune;
        E.h$i.j(item, rulesView, "jsonprune", array10);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules14 = this.e;
        com.adguard.filter.NativeFilterRule[] array11 = appliedRules14.permissions;
        E.h$i.j(item, rulesView, "permissions", array11);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules15 = this.e;
        com.adguard.filter.NativeFilterRule[] array12 = appliedRules15.referrerpolicy;
        E.h$i.j(item, rulesView, "referrerpolicy", array12);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules16 = this.e;
        com.adguard.filter.NativeFilterRule[] array13 = appliedRules16.extension;
        E.h$i.j(item, rulesView, "extension", array13);
        com.adguard.corelibs.proxy.RequestProcessedEvent.AppliedRules appliedRules17 = this.e;
        com.adguard.filter.NativeFilterRule[] array14 = appliedRules17.xmlprune;
        E.h$i.j(item, rulesView, "xmlprune", array14);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
