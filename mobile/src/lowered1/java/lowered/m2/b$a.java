package lowered.m2;

/** m2.b$a */
public final class b$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [I */
    public static int[] d;
    /** [I */
    public static int[] e;
    /** [I */
    public static int[] f;
    /** [I */
    public static int[] g;
    /** [I */
    public static int[] h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.HIDING_IP;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.PREVENTING_WEBRTC_IP_LEAK;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.HIDING_REFERRER;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.REMOVING_XCLIENT_DATA_HEADER;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i5 = 5;
                case 9:
                    try {
                        o6 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_BROWSER_LOCATION_API;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    i6 = 6;
                case 11:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.HIDING_USER_AGENT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    i7 = 7;
                case 13:
                    try {
                        o8 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.SENDING_DO_NOT_TRACK_SIGNALS;
                        i8 = ((api.java.lang.Enum) o8).ordinal();
                        ((int[]) o0)[i8] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    i8 = 8;
                case 15:
                    try {
                        o9 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_BROWSER_PUSH_API;
                        i9 = ((api.java.lang.Enum) o9).ordinal();
                        ((int[]) o0)[i9] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    i9 = 9;
                case 17:
                    try {
                        o10 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.DISABLING_THIRD_PARTY_CACHE;
                        i10 = ((api.java.lang.Enum) o10).ordinal();
                        ((int[]) o0)[i10] = i9;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    i10 = 10;
                case 19:
                    try {
                        o11 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_AUTHORIZATION;
                        i11 = ((api.java.lang.Enum) o11).ordinal();
                        ((int[]) o0)[i11] = i10;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    i11 = 11;
                case 21:
                    try {
                        o12 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_FIRST_PARTY_COOKIES;
                        i12 = ((api.java.lang.Enum) o12).ordinal();
                        ((int[]) o0)[i12] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    i12 = 12;
                case 23:
                    try {
                        o13 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_COOKIES;
                        i13 = ((api.java.lang.Enum) o13).ordinal();
                        ((int[]) o0)[i13] = i12;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    i13 = 13;
                case 25:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.ANTI_DPI;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i13;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.NONE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        i15 = 14;
                        ((int[]) o0)[i14] = i15;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 27:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_BROWSER_FLASH;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        i15 = 15;
                        ((int[]) o0)[i14] = i15;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.BLOCKING_BROWSER_JAVA;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        i15 = 16;
                        ((int[]) o0)[i14] = i15;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    api.m2.b$a.a = o0;
                    o0 = api.G.q.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 30:
                    try {
                        o14 = api.G.q.WebRequest;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 31:
                    try {
                        o14 = api.G.q.TunnelRequest;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o14 = api.G.q.Connection;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 33:
                    api.m2.b$a.b = o0;
                    o0 = api.com.adguard.corelibs.proxy.ModifiedContentReason.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 34:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.REPLACE_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.HTML_ELEM_REMOVED;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.COSMETIC_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.HLS_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 38:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.JSONPRUNE_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.XMLPRUNE_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 40; continue;
                    }
                case 40:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.SERVICE_WORKER_INJECT;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 41:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedContentReason.NONE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 42:
                    api.m2.b$a.c = o0;
                    o0 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 43:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.CSP_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.COOKIE_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.STEALTHMODE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 46; continue;
                    }
                case 46:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.PARENTAL_CONTROL;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 47:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.REMOVEHEADER_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 48:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.REMOVEPARAM_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 49; continue;
                    }
                case 49:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.PERMISSIONS_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 50; continue;
                    }
                case 50:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.REFERRERPOLICY_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 51; continue;
                    }
                case 51:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.URLTRANSFORM_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i9;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 52; continue;
                    }
                case 52:
                    try {
                        o14 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.NONE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i10;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 53:
                    api.m2.b$a.d = o0;
                    o0 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 54:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.NONE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 55:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.MOZILLA_DOH_DETECTION;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 56; continue;
                    }
                case 56:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.DDR;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 57; continue;
                    }
                case 57:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.IPV6;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 58; continue;
                    }
                case 58:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.QUERY_MATCHED_BY_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 59; continue;
                    }
                case 59:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.CNAME_MATCHED_BY_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 60; continue;
                    }
                case 60:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.IP_MATCHED_BY_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 61; continue;
                    }
                case 61:
                    try {
                        o14 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.HTTPS_MATCHED_BY_RULE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 62; continue;
                    }
                case 62:
                    api.m2.b$a.e = o0;
                    o0 = api.d3.a.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 63:
                    try {
                        o14 = api.d3.a.OTHER;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 64; continue;
                    }
                case 64:
                    try {
                        o14 = api.d3.a.IMAGE;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 65; continue;
                    }
                case 65:
                    try {
                        o14 = api.d3.a.SCRIPT;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 66; continue;
                    }
                case 66:
                    try {
                        o14 = api.d3.a.STYLESHEET;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 67; continue;
                    }
                case 67:
                    try {
                        o14 = api.d3.a.OBJECT;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 68; continue;
                    }
                case 68:
                    try {
                        o14 = api.d3.a.XML_HTTP_REQUEST;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 69; continue;
                    }
                case 69:
                    try {
                        o14 = api.d3.a.MEDIA;
                        i14 = ((api.java.lang.Enum) o14).ordinal();
                        ((int[]) o0)[i14] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 70; continue;
                    }
                case 70:
                    try {
                        o7 = api.d3.a.FONT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i8;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 71; continue;
                    }
                case 71:
                    try {
                        o7 = api.d3.a.DOCUMENT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i9;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 72; continue;
                    }
                case 72:
                    try {
                        o7 = api.d3.a.WEBSOCKET;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i10;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 73; continue;
                    }
                case 73:
                    try {
                        o7 = api.d3.a.PING;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i11;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 74; continue;
                    }
                case 74:
                    try {
                        o7 = api.d3.a.SUBDOCUMENT;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i12;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 75; continue;
                    }
                case 75:
                    try {
                        o7 = api.d3.a.ANY;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i13;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 76:
                    api.m2.b$a.f = o0;
                    o0 = api.com.adguard.corelibs.proxy.RequestBlockedReason.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 77:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.NONE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 78; continue;
                    }
                case 78:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.APP_REJECTED;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 79; continue;
                    }
                case 79:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.RULE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 80; continue;
                    }
                case 80:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.NETWORK_RULE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 81; continue;
                    }
                case 81:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.ESTABLISHED_QUIC;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 82; continue;
                    }
                case 82:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestBlockedReason.HTTP3_DISABLED;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 83; continue;
                    }
                case 83:
                    api.m2.b$a.g = o0;
                    o0 = api.com.adguard.corelibs.proxy.RequestFailedReason.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 84:
                    try {
                        o6 = api.com.adguard.corelibs.proxy.RequestFailedReason.NONE;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 85; continue;
                    }
                case 85:
                    try {
                        o1 = api.com.adguard.corelibs.proxy.RequestFailedReason.UNKNOWN_CA;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 86; continue;
                    }
                case 86:
                    try {
                        o1 = api.com.adguard.corelibs.proxy.RequestFailedReason.CLIENT_CERT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 87; continue;
                    }
                case 87:
                    try {
                        o1 = api.com.adguard.corelibs.proxy.RequestFailedReason.LOCAL_TLS_ERROR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 88; continue;
                    }
                case 88:
                    try {
                        o1 = api.com.adguard.corelibs.proxy.RequestFailedReason.REMOTE_TLS_ERROR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 89; continue;
                    }
                case 89:
                    api.m2.b$a.h = o0;
                    return;
            }
        }
    }
}
