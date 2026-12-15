package lowered.Y;

/** HttpsFilteringSettingsImpExData.kt (Y.a) */
public final class HttpsFilteringSettingsImpExData {
    /** LY/a$a; */
    public static Object z;
    /** Ljava/lang/Boolean; */
    public Object httpsFilteringEnabled;
    /** Ljava/lang/Boolean; */
    public Object filterWithEvCertificate;
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object mode;
    /** Ljava/lang/Boolean; */
    public Object allowlistEnabled;
    /** Ljava/lang/Boolean; */
    public Object blocklistEnabled;
    /** Ljava/util/List; */
    public Object allowList;
    /** Ljava/util/List; */
    public Object blockList;
    /** Ljava/util/List; */
    public Object deletedAllowlistDefaultRules;
    /** Ljava/util/List; */
    public Object disabledAllowlistDefaultRules;
    /** Ljava/util/List; */
    public Object allowlistCustomRules;
    /** Ljava/util/List; */
    public Object disabledAllowlistCustomRules;
    /** Ljava/util/List; */
    public Object disabledBlocklistRules;
    /** Ljava/util/List; */
    public Object excludedSubdomainsAllowlistRules;
    /** Ljava/util/List; */
    public Object excludedSubdomainsBlocklistRules;
    /** Ljava/lang/Boolean; */
    public Object enableEch;
    /** Ljava/lang/Boolean; */
    public Object http3FilteringEnabled;
    /** Ljava/lang/Boolean; */
    public Object ocspCheckEnabled;
    /** Ljava/util/Map; */
    public Object filteringPermissions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y.HttpsFilteringSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Y.HttpsFilteringSettingsImpExData$a) o0).$init(o1);
        api.Y.HttpsFilteringSettingsImpExData.z = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V */
    public static void initialize(Object self, Object httpsFilteringEnabled, Object filterWithEvCertificate, Object mode, Object allowlistEnabled, Object blocklistEnabled, Object allowList, Object blockList, Object deletedAllowlistDefaultRules, Object disabledAllowlistDefaultRules, Object allowlistCustomRules, Object disabledAllowlistCustomRules, Object disabledBlocklistRules, Object excludedSubdomainsAllowlistRules, Object excludedSubdomainsBlocklistRules, Object enableEch, Object http3FilteringEnabled, Object ocspCheckEnabled, Object filteringPermissions) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = httpsFilteringEnabled;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).httpsFilteringEnabled = o1;
        o1 = filterWithEvCertificate;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).filterWithEvCertificate = o1;
        o1 = mode;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).mode = o1;
        o1 = allowlistEnabled;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistEnabled = o1;
        o1 = blocklistEnabled;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).blocklistEnabled = o1;
        o1 = allowList;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).allowList = o1;
        o1 = blockList;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).blockList = o1;
        o1 = deletedAllowlistDefaultRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).deletedAllowlistDefaultRules = o1;
        o1 = disabledAllowlistDefaultRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistDefaultRules = o1;
        o1 = allowlistCustomRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistCustomRules = o1;
        o1 = disabledAllowlistCustomRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistCustomRules = o1;
        o1 = disabledBlocklistRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledBlocklistRules = o1;
        o1 = excludedSubdomainsAllowlistRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsAllowlistRules = o1;
        o1 = excludedSubdomainsBlocklistRules;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsBlocklistRules = o1;
        o1 = enableEch;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).enableEch = o1;
        o1 = http3FilteringEnabled;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).http3FilteringEnabled = o1;
        o1 = ocspCheckEnabled;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).ocspCheckEnabled = o1;
        o1 = filteringPermissions;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).filteringPermissions = o1;
        return;
    }

    /** b(LY/a;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;ILjava/lang/Object;)LY/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, int arg20, Object arg21) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg20;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) o0).httpsFilteringEnabled;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) o0).filterWithEvCertificate;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.Y.HttpsFilteringSettingsImpExData) o0).mode;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistEnabled;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.Y.HttpsFilteringSettingsImpExData) o0).blocklistEnabled;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowList;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.Y.HttpsFilteringSettingsImpExData) o0).blockList;
                    block = 21; continue;
                case 20:
                    o8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.Y.HttpsFilteringSettingsImpExData) o0).deletedAllowlistDefaultRules;
                    block = 24; continue;
                case 23:
                    o9 = arg9;
                case 24:
                    i10 = i1 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistDefaultRules;
                    block = 27; continue;
                case 26:
                    o10 = arg10;
                case 27:
                    i11 = i1 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistCustomRules;
                    block = 30; continue;
                case 29:
                    o11 = arg11;
                case 30:
                    i12 = i1 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    o12 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistCustomRules;
                    block = 33; continue;
                case 32:
                    o12 = arg12;
                case 33:
                    i13 = i1 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    o13 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledBlocklistRules;
                    block = 36; continue;
                case 35:
                    o13 = arg13;
                case 36:
                    i14 = i1 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    o14 = ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsAllowlistRules;
                    block = 39; continue;
                case 38:
                    o14 = arg14;
                case 39:
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsBlocklistRules;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).enableEch;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = o15;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).http3FilteringEnabled;
                    block = 48; continue;
                case 47:
                    o15 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = o15;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).ocspCheckEnabled;
                    block = 51; continue;
                case 50:
                    o15 = arg18;
                case 51:
                    i16 = 0x20000;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 53; continue; }
                case 52:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) o0).filteringPermissions;
                    block = 54; continue;
                case 53:
                    o1 = arg19;
                case 54:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    arg12 = o12;
                    arg13 = o13;
                    arg14 = o14;
                    arg18 = o15;
                    arg19 = o1;
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19);
                    return o0;
            }
        }
    }

    /** a(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)LY/a; */
    public static Object a(Object self, Object httpsFilteringEnabled, Object filterWithEvCertificate, Object mode, Object allowlistEnabled, Object blocklistEnabled, Object allowList, Object blockList, Object deletedAllowlistDefaultRules, Object disabledAllowlistDefaultRules, Object allowlistCustomRules, Object disabledAllowlistCustomRules, Object disabledBlocklistRules, Object excludedSubdomainsAllowlistRules, Object excludedSubdomainsBlocklistRules, Object enableEch, Object http3FilteringEnabled, Object ocspCheckEnabled, Object filteringPermissions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        o1 = httpsFilteringEnabled;
        o2 = filterWithEvCertificate;
        o3 = mode;
        o4 = allowlistEnabled;
        o5 = blocklistEnabled;
        o6 = allowList;
        o7 = blockList;
        o8 = deletedAllowlistDefaultRules;
        o9 = disabledAllowlistDefaultRules;
        o10 = allowlistCustomRules;
        o11 = disabledAllowlistCustomRules;
        o12 = disabledBlocklistRules;
        o13 = excludedSubdomainsAllowlistRules;
        o14 = excludedSubdomainsBlocklistRules;
        o15 = enableEch;
        o16 = http3FilteringEnabled;
        o17 = ocspCheckEnabled;
        o18 = filteringPermissions;
        o19 = api.Y.HttpsFilteringSettingsImpExData.$allocate();
        o0 = o19;
        ((api.Y.HttpsFilteringSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18);
        return o19;
    }

    /** c()Ljava/util/List; */
    public static Object getAllowList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowList;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object getAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistCustomRules;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getAllowlistEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistEnabled;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.Y.HttpsFilteringSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.Y.HttpsFilteringSettingsImpExData.class);
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).httpsFilteringEnabled;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).httpsFilteringEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).filterWithEvCertificate;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).filterWithEvCertificate;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).mode;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).mode;
                    if (o1 == o3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistEnabled;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).allowlistEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).blocklistEnabled;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).blocklistEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowList;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).allowList;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).blockList;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).blockList;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).deletedAllowlistDefaultRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).deletedAllowlistDefaultRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistDefaultRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).disabledAllowlistDefaultRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistCustomRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).allowlistCustomRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistCustomRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).disabledAllowlistCustomRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledBlocklistRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).disabledBlocklistRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsAllowlistRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).excludedSubdomainsAllowlistRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsBlocklistRules;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).excludedSubdomainsBlocklistRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).enableEch;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).enableEch;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).http3FilteringEnabled;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).http3FilteringEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).ocspCheckEnabled;
                    o3 = ((api.Y.HttpsFilteringSettingsImpExData) other).ocspCheckEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).filteringPermissions;
                    other = ((api.Y.HttpsFilteringSettingsImpExData) other).filteringPermissions;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object getBlockList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).blockList;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getBlocklistEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).blocklistEnabled;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object getDeletedAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).deletedAllowlistDefaultRules;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).httpsFilteringEnabled;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).filterWithEvCertificate;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).mode;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistEnabled;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).blocklistEnabled;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowList;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).blockList;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).deletedAllowlistDefaultRules;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistDefaultRules;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistCustomRules;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistCustomRules;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledBlocklistRules;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsAllowlistRules;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsBlocklistRules;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).enableEch;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).http3FilteringEnabled;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    i2 = i1;
                    block = 48; continue;
                case 47:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).ocspCheckEnabled;
                    if (o2 != null) { block = 50; continue; }
                case 49:
                    i2 = i1;
                    block = 51; continue;
                case 50:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 51:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Y.HttpsFilteringSettingsImpExData) self).filteringPermissions;
                    if (o2 != null) { block = 53; continue; }
                case 52:
                    block = 54; continue;
                case 53:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 54:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object getDisabledAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistCustomRules;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object getDisabledAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistDefaultRules;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object getDisabledBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledBlocklistRules;
        return o0;
    }

    /** l()Ljava/lang/Boolean; */
    public static Object getEnableEch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).enableEch;
        return o0;
    }

    /** m()Ljava/util/List; */
    public static Object getExcludedSubdomainsAllowlistRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsAllowlistRules;
        return o0;
    }

    /** n()Ljava/util/List; */
    public static Object getExcludedSubdomainsBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsBlocklistRules;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object getFilterWithEvCertificate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).filterWithEvCertificate;
        return o0;
    }

    /** p()Ljava/util/Map; */
    public static Object getFilteringPermissions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).filteringPermissions;
        return o0;
    }

    /** q()Ljava/lang/Boolean; */
    public static Object getHttp3FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).http3FilteringEnabled;
        return o0;
    }

    /** r()Ljava/lang/Boolean; */
    public static Object getHttpsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).httpsFilteringEnabled;
        return o0;
    }

    /** s()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object getMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).mode;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.L.DataKey.HttpsFilteringEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).httpsFilteringEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.HttpsFilterWithEvCertificate;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).filterWithEvCertificate;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.HttpsAllowListEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.HttpsBlocklistEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).blocklistEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.EnableEch;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).enableEch;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.Http3FilteringEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).http3FilteringEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.OcspCheckEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) self).ocspCheckEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowList;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.L.DataKey.HttpsAllowList;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$b.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 2:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).blockList;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.L.DataKey.HttpsBlockList;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$d.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 4:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).deletedAllowlistDefaultRules;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.L.DataKey.DeletedHttpsAllowlistDefaultRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$e.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 6:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistDefaultRules;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.L.DataKey.DisabledHttpsAllowlistDefaultRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$f.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 8:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).allowlistCustomRules;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.L.DataKey.HttpsAllowlistCustomRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$g.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 10:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledAllowlistCustomRules;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.L.DataKey.DisabledHttpsAllowlistCustomRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$h.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 12:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).disabledBlocklistRules;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = api.L.DataKey.DisabledHttpsBlocklistRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$i.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 14:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsAllowlistRules;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.L.DataKey.ExcludedSubdomainsHttpsAllowlistRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$j.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 16:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).excludedSubdomainsBlocklistRules;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o1 = api.L.DataKey.ExcludedSubdomainsHttpsBlocklistRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$k.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 18:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).filteringPermissions;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o1 = api.L.DataKey.HttpsFilteringPermissionsList;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.Y.HttpsFilteringSettingsImpExData$c.$allocate();
                    ((api.Y.HttpsFilteringSettingsImpExData$c) o2).$init(o0);
                    ((api.c4.SerializedJsonView) view).b(o1, o2);
                case 20:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).mode;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = api.L.DataKey.HttpsMode;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 22:
                    return;
            }
        }
    }

    /** t()Ljava/lang/Boolean; */
    public static Object getOcspCheckEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y.HttpsFilteringSettingsImpExData) self).ocspCheckEnabled;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        o0 = self;
        o1 = ((api.Y.HttpsFilteringSettingsImpExData) o0).httpsFilteringEnabled;
        o2 = ((api.Y.HttpsFilteringSettingsImpExData) o0).filterWithEvCertificate;
        o3 = ((api.Y.HttpsFilteringSettingsImpExData) o0).mode;
        o4 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistEnabled;
        o5 = ((api.Y.HttpsFilteringSettingsImpExData) o0).blocklistEnabled;
        o6 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowList;
        o7 = ((api.Y.HttpsFilteringSettingsImpExData) o0).blockList;
        o8 = ((api.Y.HttpsFilteringSettingsImpExData) o0).deletedAllowlistDefaultRules;
        o9 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistDefaultRules;
        o10 = ((api.Y.HttpsFilteringSettingsImpExData) o0).allowlistCustomRules;
        o11 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledAllowlistCustomRules;
        o12 = ((api.Y.HttpsFilteringSettingsImpExData) o0).disabledBlocklistRules;
        o13 = ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsAllowlistRules;
        o14 = ((api.Y.HttpsFilteringSettingsImpExData) o0).excludedSubdomainsBlocklistRules;
        o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).enableEch;
        o16 = o15;
        o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).http3FilteringEnabled;
        o17 = o15;
        o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).ocspCheckEnabled;
        o18 = o15;
        o15 = ((api.Y.HttpsFilteringSettingsImpExData) o0).filteringPermissions;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o19 = o15;
        o15 = "HttpsFilteringSettingsImpExData(httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filterWithEvCertificate=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", mode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", allowlistEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", blocklistEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", allowList=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o6);
        o1 = ", blockList=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", deletedAllowlistDefaultRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", disabledAllowlistDefaultRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", allowlistCustomRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", disabledAllowlistCustomRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", disabledBlocklistRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", excludedSubdomainsAllowlistRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", excludedSubdomainsBlocklistRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", enableEch=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", http3FilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", ocspCheckEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filteringPermissions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
