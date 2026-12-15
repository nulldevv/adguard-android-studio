package lowered.com.adguard.android.management.filtering;

/** FilteringManager.kt (com.adguard.android.management.filtering.a$c$f) */
public final class FilteringManager$c$f {
    /** Lcom/adguard/android/management/filtering/a$c$d; */
    public Object firstPartyCookieParams;
    /** Lcom/adguard/android/management/filtering/a$c$g; */
    public Object thirdPartyCookieParams;
    /** Lcom/adguard/android/management/filtering/a$c$c; */
    public Object customUserAgentParams;
    /** Lcom/adguard/android/management/filtering/a$c$a; */
    public Object customIPAddressParams;
    /** Lcom/adguard/android/management/filtering/a$c$b; */
    public Object customRefererParams;
    public boolean blockLocation;
    public boolean blockPushApi;
    public boolean blockWebRtc;
    public boolean disableThirdPartyRequestsAuthorization;
    public boolean disableCacheForThirdPartyRequests;
    public boolean removeXClientDataHeader;
    /** Lcom/adguard/android/management/filtering/a$c$e; */
    public Object protectFromDpiParams;
    public int splitDelayMs;
    public boolean sendDoNotTrackSignals;
    public boolean hideSearchQuery;

    /** <init>(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V */
    public static void initialize(Object self, Object firstPartyCookieParams, Object thirdPartyCookieParams, Object customUserAgentParams, Object customIPAddressParams, Object customRefererParams, int blockLocation, int blockPushApi, int blockWebRtc, int disableThirdPartyRequestsAuthorization, int disableCacheForThirdPartyRequests, int removeXClientDataHeader, Object protectFromDpiParams, int splitDelayMs, int sendDoNotTrackSignals, int hideSearchQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = self;
        o1 = firstPartyCookieParams;
        o2 = thirdPartyCookieParams;
        o3 = customUserAgentParams;
        o4 = customIPAddressParams;
        o5 = customRefererParams;
        o6 = protectFromDpiParams;
        o7 = "firstPartyCookieParams";
        api.kotlin.jvm.internal.Intrinsics.f(firstPartyCookieParams, o7);
        o7 = "thirdPartyCookieParams";
        api.kotlin.jvm.internal.Intrinsics.f(thirdPartyCookieParams, o7);
        o7 = "customUserAgentParams";
        api.kotlin.jvm.internal.Intrinsics.f(customUserAgentParams, o7);
        o7 = "customIPAddressParams";
        api.kotlin.jvm.internal.Intrinsics.f(customIPAddressParams, o7);
        o7 = "customRefererParams";
        api.kotlin.jvm.internal.Intrinsics.f(customRefererParams, o7);
        o7 = "protectFromDpiParams";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).firstPartyCookieParams = o1;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).thirdPartyCookieParams = o2;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customUserAgentParams = o3;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customIPAddressParams = o4;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customRefererParams = o5;
        i1 = blockLocation;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockLocation = i1;
        i1 = blockPushApi;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockPushApi = i1;
        i1 = blockWebRtc;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockWebRtc = i1;
        i1 = disableThirdPartyRequestsAuthorization;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).disableThirdPartyRequestsAuthorization = i1;
        i1 = disableCacheForThirdPartyRequests;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).disableCacheForThirdPartyRequests = i1;
        i1 = removeXClientDataHeader;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).removeXClientDataHeader = i1;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).protectFromDpiParams = o6;
        i1 = splitDelayMs;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).splitDelayMs = i1;
        i1 = sendDoNotTrackSignals;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).sendDoNotTrackSignals = i1;
        i1 = hideSearchQuery;
        ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).hideSearchQuery = i1;
        return;
    }

    /** a()Z */
    public static int getBlockLocation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockLocation;
        return i0;
    }

    /** b()Z */
    public static int getBlockPushApi(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockPushApi;
        return i0;
    }

    /** c()Z */
    public static int getBlockWebRtc(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockWebRtc;
        return i0;
    }

    /** d()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object getCustomIPAddressParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customIPAddressParams;
        return o0;
    }

    /** e()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object getCustomRefererParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customRefererParams;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.com.adguard.android.management.filtering.FilteringManager$c$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.com.adguard.android.management.filtering.FilteringManager$c$f.class);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).firstPartyCookieParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).firstPartyCookieParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).thirdPartyCookieParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).thirdPartyCookieParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customUserAgentParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).customUserAgentParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customIPAddressParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).customIPAddressParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customRefererParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).customRefererParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockLocation;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).blockLocation;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockPushApi;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).blockPushApi;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockWebRtc;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).blockWebRtc;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableThirdPartyRequestsAuthorization;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).disableThirdPartyRequestsAuthorization;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableCacheForThirdPartyRequests;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).disableCacheForThirdPartyRequests;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).removeXClientDataHeader;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).removeXClientDataHeader;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).protectFromDpiParams;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).protectFromDpiParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).splitDelayMs;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).splitDelayMs;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).sendDoNotTrackSignals;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).sendDoNotTrackSignals;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).hideSearchQuery;
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) other).hideSearchQuery;
                    if (i1 == iA1) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    return i0;
            }
        }
    }

    /** f()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object getCustomUserAgentParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customUserAgentParams;
        return o0;
    }

    /** g()Z */
    public static int getDisableCacheForThirdPartyRequests(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableCacheForThirdPartyRequests;
        return i0;
    }

    /** h()Z */
    public static int getDisableThirdPartyRequestsAuthorization(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableThirdPartyRequestsAuthorization;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).firstPartyCookieParams;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).thirdPartyCookieParams;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customUserAgentParams;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customIPAddressParams;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).customRefererParams;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockLocation;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockPushApi;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).blockWebRtc;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableThirdPartyRequestsAuthorization;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).disableCacheForThirdPartyRequests;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).removeXClientDataHeader;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).protectFromDpiParams;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).splitDelayMs;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).sendDoNotTrackSignals;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).hideSearchQuery;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** i()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object getFirstPartyCookieParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).firstPartyCookieParams;
        return o0;
    }

    /** j()Z */
    public static int getHideSearchQuery(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).hideSearchQuery;
        return i0;
    }

    /** k()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object getProtectFromDpiParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).protectFromDpiParams;
        return o0;
    }

    /** l()Z */
    public static int getRemoveXClientDataHeader(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).removeXClientDataHeader;
        return i0;
    }

    /** m()Z */
    public static int getSendDoNotTrackSignals(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).sendDoNotTrackSignals;
        return i0;
    }

    /** n()I */
    public static int getSplitDelayMs(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).splitDelayMs;
        return i0;
    }

    /** o()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object getThirdPartyCookieParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) self).thirdPartyCookieParams;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o12 = null, o15 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o0 = self;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).firstPartyCookieParams;
        o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).thirdPartyCookieParams;
        o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customUserAgentParams;
        o4 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customIPAddressParams;
        o5 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).customRefererParams;
        i6 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockLocation;
        i7 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockPushApi;
        i8 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).blockWebRtc;
        i9 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).disableThirdPartyRequestsAuthorization;
        i10 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).disableCacheForThirdPartyRequests;
        i11 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).removeXClientDataHeader;
        o12 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).protectFromDpiParams;
        i13 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).splitDelayMs;
        i14 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).sendDoNotTrackSignals;
        i15 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o0).hideSearchQuery;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i16 = i15;
        o15 = "StealthModeParams(firstPartyCookieParams=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", thirdPartyCookieParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", customUserAgentParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", customIPAddressParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", customRefererParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", blockLocation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i6);
        o1 = ", blockPushApi=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i7);
        o1 = ", blockWebRtc=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i8);
        o1 = ", disableThirdPartyRequestsAuthorization=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i9);
        o1 = ", disableCacheForThirdPartyRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i10);
        o1 = ", removeXClientDataHeader=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i11);
        o1 = ", protectFromDpiParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", splitDelayMs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(i13);
        o1 = ", sendDoNotTrackSignals=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i14);
        o1 = ", hideSearchQuery=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i16;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
