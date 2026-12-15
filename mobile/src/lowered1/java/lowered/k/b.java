package lowered.k;

/** RawData.kt (k.b) */
public final class b {
    /** Lk/b$a; */
    public static Object E;
    /** Ljava/lang/Boolean; */
    public Object disableIntegration;
    /** Ljava/lang/Boolean; */
    public Object disableSecurityRelatedFeatures;
    /** Ljava/lang/Boolean; */
    public Object disablePauseProtection;
    /** Ljava/lang/Boolean; */
    public Object simplifiedUiMode;
    public String license;
    /** Ljava/lang/Boolean; */
    public Object overridePreSetFilters;
    /** Ljava/util/List; */
    public Object preSetFilters;
    /** Ljava/lang/Boolean; */
    public Object overrideCustomFilters;
    /** Ljava/util/List; */
    public Object customFilters;
    /** Ljava/util/List; */
    public Object dnsFilters;
    /** Ljava/lang/Boolean; */
    public Object overrideDnsFilters;
    /** Ljava/lang/Integer; */
    public Object dnsServerId;
    /** Ljava/lang/Integer; */
    public Object stealthModeLevel;
    /** Ljava/util/List; */
    public Object disabledApps;
    /** Ljava/lang/Boolean; */
    public Object browsingSecurityEnabled;
    /** Ljava/lang/Boolean; */
    public Object overrideUserRules;
    /** Ljava/util/List; */
    public Object userRules;
    /** Ljava/lang/Boolean; */
    public Object overrideDnsUserRules;
    /** Ljava/util/List; */
    public Object dnsUserRules;
    /** Ljava/util/List; */
    public Object allowListRules;
    /** Ljava/lang/Boolean; */
    public Object disableYoutubePlayer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k.RawData$a$b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k.RawData$a$b$a) o0).$init(o1);
        api.k.b.E = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        o0 = self;
        i22 = 0x1fffff;
        i23 = 0;
        o23 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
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
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        ((api.k.b) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, i22, o23);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object license, Object overridePreSetFilters, Object preSetFilters, Object overrideCustomFilters, Object customFilters, Object dnsFilters, Object overrideDnsFilters, Object dnsServerId, Object stealthModeLevel, Object disabledApps, Object browsingSecurityEnabled, Object overrideUserRules, Object userRules, Object overrideDnsUserRules, Object dnsUserRules, Object allowListRules, Object disableYoutubePlayer, Object disableIntegration, Object disableSecurityRelatedFeatures, Object disablePauseProtection, Object simplifiedUiMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = self;
        i1 = 1;
        i2 = 0;
        o2 = null;
        ((api.k.RawData$a) self).$init(i1, o2);
        o1 = license;
        ((api.k.b) o0).license = o1;
        o1 = overridePreSetFilters;
        ((api.k.b) o0).overridePreSetFilters = o1;
        o1 = preSetFilters;
        ((api.k.b) o0).preSetFilters = o1;
        o1 = overrideCustomFilters;
        ((api.k.b) o0).overrideCustomFilters = o1;
        o1 = customFilters;
        ((api.k.b) o0).customFilters = o1;
        o1 = dnsFilters;
        ((api.k.b) o0).dnsFilters = o1;
        o1 = overrideDnsFilters;
        ((api.k.b) o0).overrideDnsFilters = o1;
        o1 = dnsServerId;
        ((api.k.b) o0).dnsServerId = o1;
        o1 = stealthModeLevel;
        ((api.k.b) o0).stealthModeLevel = o1;
        o1 = disabledApps;
        ((api.k.b) o0).disabledApps = o1;
        o1 = browsingSecurityEnabled;
        ((api.k.b) o0).browsingSecurityEnabled = o1;
        o1 = overrideUserRules;
        ((api.k.b) o0).overrideUserRules = o1;
        o1 = userRules;
        ((api.k.b) o0).userRules = o1;
        o1 = overrideDnsUserRules;
        ((api.k.b) o0).overrideDnsUserRules = o1;
        o1 = dnsUserRules;
        ((api.k.b) o0).dnsUserRules = o1;
        o1 = allowListRules;
        ((api.k.b) o0).allowListRules = o1;
        o1 = disableYoutubePlayer;
        ((api.k.b) o0).disableYoutubePlayer = o1;
        o1 = disableIntegration;
        ((api.k.b) o0).disableIntegration = o1;
        o1 = disableSecurityRelatedFeatures;
        ((api.k.b) o0).disableSecurityRelatedFeatures = o1;
        o1 = disablePauseProtection;
        ((api.k.b) o0).disablePauseProtection = o1;
        o1 = simplifiedUiMode;
        ((api.k.b) o0).simplifiedUiMode = o1;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21, int arg22, Object arg23) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, oA22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg22;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i3 = i0 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = 0;
                    o3 = null;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = 0;
                    o4 = null;
                    block = 9; continue;
                case 8:
                    o4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    i5 = 0;
                    o5 = null;
                    block = 12; continue;
                case 11:
                    o5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    i6 = 0;
                    o6 = null;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    i7 = 0;
                    o7 = null;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    i8 = 0;
                    o8 = null;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    i9 = 0;
                    o9 = null;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    i10 = 0;
                    o10 = null;
                    block = 27; continue;
                case 26:
                    o10 = arg9;
                case 27:
                    i11 = i0 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    i11 = 0;
                    o11 = null;
                    block = 30; continue;
                case 29:
                    o11 = arg10;
                case 30:
                    i12 = i0 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    i12 = 0;
                    o12 = null;
                    block = 33; continue;
                case 32:
                    o12 = arg11;
                case 33:
                    i13 = i0 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    i13 = 0;
                    o13 = null;
                    block = 36; continue;
                case 35:
                    o13 = arg12;
                case 36:
                    i14 = i0 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    i14 = 0;
                    o14 = null;
                    block = 39; continue;
                case 38:
                    o14 = arg13;
                case 39:
                    i15 = i0 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    i15 = 0;
                    o15 = null;
                    block = 42; continue;
                case 41:
                    o15 = arg14;
                case 42:
                    i2 = i0 & 16384;
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    i2 = 0;
                    o2 = null;
                    block = 45; continue;
                case 44:
                    o2 = arg15;
                case 45:
                    i16 = 32768;
                    i16 = i0 & i16;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    i16 = 0;
                    o16 = null;
                    block = 48; continue;
                case 47:
                    o16 = arg16;
                case 48:
                    i17 = 0x10000;
                    i17 = i0 & i17;
                    if (i17 == 0) { block = 50; continue; }
                case 49:
                    i17 = 0;
                    o17 = null;
                    block = 51; continue;
                case 50:
                    o17 = arg17;
                case 51:
                    i18 = 0x20000;
                    i18 = i0 & i18;
                    if (i18 == 0) { block = 53; continue; }
                case 52:
                    i18 = 0;
                    o18 = null;
                    block = 54; continue;
                case 53:
                    o18 = arg18;
                case 54:
                    i19 = 0x40000;
                    i19 = i0 & i19;
                    if (i19 == 0) { block = 56; continue; }
                case 55:
                    i19 = 0;
                    o19 = null;
                    block = 57; continue;
                case 56:
                    o19 = arg19;
                case 57:
                    i20 = 0x80000;
                    i20 = i0 & i20;
                    if (i20 == 0) { block = 59; continue; }
                case 58:
                    i20 = 0;
                    o20 = null;
                    block = 60; continue;
                case 59:
                    o20 = arg20;
                case 60:
                    i21 = 0x100000;
                    i0 = i0 & i21;
                    if (i0 == 0) { block = 62; continue; }
                case 61:
                    i0 = 0;
                    o0 = null;
                    block = 63; continue;
                case 62:
                    o0 = arg21;
                case 63:
                    arg1 = self;
                    arg2 = o1;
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
                    arg15 = o15;
                    arg16 = o2;
                    arg17 = o16;
                    arg18 = o17;
                    arg19 = o18;
                    arg20 = o19;
                    arg21 = o20;
                    oA22 = o0;
                    ((api.k.b) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, oA22);
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).allowListRules;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object getBrowsingSecurityEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).browsingSecurityEnabled;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object getCustomFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).customFilters;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getDisableIntegration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).disableIntegration;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getDisablePauseProtection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).disablePauseProtection;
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
                    i1 = (other instanceof api.k.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.k.b.class);
                    o1 = ((api.k.b) self).license;
                    o3 = ((api.k.b) other).license;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.k.b) self).overridePreSetFilters;
                    o3 = ((api.k.b) other).overridePreSetFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.k.b) self).preSetFilters;
                    o3 = ((api.k.b) other).preSetFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.k.b) self).overrideCustomFilters;
                    o3 = ((api.k.b) other).overrideCustomFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.k.b) self).customFilters;
                    o3 = ((api.k.b) other).customFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.k.b) self).dnsFilters;
                    o3 = ((api.k.b) other).dnsFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.k.b) self).overrideDnsFilters;
                    o3 = ((api.k.b) other).overrideDnsFilters;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.k.b) self).dnsServerId;
                    o3 = ((api.k.b) other).dnsServerId;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.k.b) self).stealthModeLevel;
                    o3 = ((api.k.b) other).stealthModeLevel;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.k.b) self).disabledApps;
                    o3 = ((api.k.b) other).disabledApps;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.k.b) self).browsingSecurityEnabled;
                    o3 = ((api.k.b) other).browsingSecurityEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.k.b) self).overrideUserRules;
                    o3 = ((api.k.b) other).overrideUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.k.b) self).userRules;
                    o3 = ((api.k.b) other).userRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.k.b) self).overrideDnsUserRules;
                    o3 = ((api.k.b) other).overrideDnsUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.k.b) self).dnsUserRules;
                    o3 = ((api.k.b) other).dnsUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.k.b) self).allowListRules;
                    o3 = ((api.k.b) other).allowListRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.k.b) self).disableYoutubePlayer;
                    o3 = ((api.k.b) other).disableYoutubePlayer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.k.b) self).disableIntegration;
                    o3 = ((api.k.b) other).disableIntegration;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.k.b) self).disableSecurityRelatedFeatures;
                    o3 = ((api.k.b) other).disableSecurityRelatedFeatures;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.k.b) self).disablePauseProtection;
                    o3 = ((api.k.b) other).disablePauseProtection;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.k.b) self).simplifiedUiMode;
                    other = ((api.k.b) other).simplifiedUiMode;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getDisableSecurityRelatedFeatures(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).disableSecurityRelatedFeatures;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getDisableYoutubePlayer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).disableYoutubePlayer;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object getDisabledApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).disabledApps;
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
                    o0 = ((api.k.b) self).license;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).overridePreSetFilters;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).preSetFilters;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).overrideCustomFilters;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).customFilters;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).dnsFilters;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).overrideDnsFilters;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).dnsServerId;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).stealthModeLevel;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).disabledApps;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).browsingSecurityEnabled;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).overrideUserRules;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).userRules;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).overrideDnsUserRules;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).dnsUserRules;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).allowListRules;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    i2 = i1;
                    block = 48; continue;
                case 47:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).disableYoutubePlayer;
                    if (o2 != null) { block = 50; continue; }
                case 49:
                    i2 = i1;
                    block = 51; continue;
                case 50:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 51:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).disableIntegration;
                    if (o2 != null) { block = 53; continue; }
                case 52:
                    i2 = i1;
                    block = 54; continue;
                case 53:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 54:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).disableSecurityRelatedFeatures;
                    if (o2 != null) { block = 56; continue; }
                case 55:
                    i2 = i1;
                    block = 57; continue;
                case 56:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 57:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).disablePauseProtection;
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    i2 = i1;
                    block = 60; continue;
                case 59:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 60:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.k.b) self).simplifiedUiMode;
                    if (o2 != null) { block = 62; continue; }
                case 61:
                    block = 63; continue;
                case 62:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 63:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object getDnsFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).dnsFilters;
        return o0;
    }

    /** j()Ljava/lang/Integer; */
    public static Object getDnsServerId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).dnsServerId;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object getDnsUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).dnsUserRules;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object getLicense(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).license;
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object getOverrideCustomFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).overrideCustomFilters;
        return o0;
    }

    /** n()Ljava/lang/Boolean; */
    public static Object getOverrideDnsFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).overrideDnsFilters;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object getOverrideDnsUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).overrideDnsUserRules;
        return o0;
    }

    /** p()Ljava/lang/Boolean; */
    public static Object getOverridePreSetFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).overridePreSetFilters;
        return o0;
    }

    /** q()Ljava/lang/Boolean; */
    public static Object getOverrideUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).overrideUserRules;
        return o0;
    }

    /** r()Ljava/util/List; */
    public static Object getPreSetFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).preSetFilters;
        return o0;
    }

    /** s()Ljava/lang/Boolean; */
    public static Object getSimplifiedUiMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).simplifiedUiMode;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.k.RawData$a) self).$parent$serialize(view);
                    o0 = ((api.k.b) self).license;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "license";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = ((api.k.b) self).overridePreSetFilters;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "cb_filter_default_override";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 4:
                    o0 = ((api.k.b) self).preSetFilters;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "cb_filter_default";
                    ((api.c4.SerializedJsonView) view).p(o1, o0);
                case 6:
                    o0 = ((api.k.b) self).overrideCustomFilters;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "cb_filter_custom_override";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 8:
                    o0 = ((api.k.b) self).customFilters;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "cb_filter_custom";
                    ((api.c4.SerializedJsonView) view).p(o1, o0);
                case 10:
                    o0 = ((api.k.b) self).dnsFilters;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = "dns_filter_list";
                    ((api.c4.SerializedJsonView) view).p(o1, o0);
                case 12:
                    o0 = ((api.k.b) self).overrideDnsFilters;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = "dns_filter_list_override";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 14:
                    o0 = ((api.k.b) self).dnsServerId;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "dns_server_id";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                case 16:
                    o0 = ((api.k.b) self).stealthModeLevel;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "stealth_mode";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                case 18:
                    o0 = ((api.k.b) self).disabledApps;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o1 = "disabled_apps";
                    o2 = api.k.RawData$b.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 20:
                    o0 = ((api.k.b) self).browsingSecurityEnabled;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = "browsing_security";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 22:
                    o0 = ((api.k.b) self).overrideUserRules;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = "user_rules_override";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 24:
                    o0 = ((api.k.b) self).userRules;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o1 = "user_rules";
                    o2 = api.k.RawData$c.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 26:
                    o0 = ((api.k.b) self).overrideDnsUserRules;
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    o1 = "dns_user_rules_override";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 28:
                    o0 = ((api.k.b) self).dnsUserRules;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    o1 = "dns_user_rules";
                    o2 = api.k.RawData$d.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 30:
                    o0 = ((api.k.b) self).allowListRules;
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    o1 = "allowlist_rules";
                    o2 = api.k.RawData$e.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 32:
                    o0 = ((api.k.b) self).disableYoutubePlayer;
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    o1 = "disable_youtube_feature";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 34:
                    o0 = ((api.k.b) self).disableIntegration;
                    if (o0 == null) { block = 36; continue; }
                case 35:
                    o1 = "disable_integration_feature";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 36:
                    o0 = ((api.k.b) self).disableSecurityRelatedFeatures;
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    o1 = "disable_security_related_features";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 38:
                    o0 = ((api.k.b) self).disablePauseProtection;
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    o1 = "disable_pause_protection_feature";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 40:
                    o0 = ((api.k.b) self).simplifiedUiMode;
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    o1 = "simplified_ui_mode";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 42:
                    return;
            }
        }
    }

    /** t()Ljava/lang/Integer; */
    public static Object getStealthModeLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).stealthModeLevel;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        o0 = self;
        o1 = ((api.k.b) o0).license;
        o2 = ((api.k.b) o0).overridePreSetFilters;
        o3 = ((api.k.b) o0).preSetFilters;
        o4 = ((api.k.b) o0).overrideCustomFilters;
        o5 = ((api.k.b) o0).customFilters;
        o6 = ((api.k.b) o0).dnsFilters;
        o7 = ((api.k.b) o0).overrideDnsFilters;
        o8 = ((api.k.b) o0).dnsServerId;
        o9 = ((api.k.b) o0).stealthModeLevel;
        o10 = ((api.k.b) o0).disabledApps;
        o11 = ((api.k.b) o0).browsingSecurityEnabled;
        o12 = ((api.k.b) o0).overrideUserRules;
        o13 = ((api.k.b) o0).userRules;
        o14 = ((api.k.b) o0).overrideDnsUserRules;
        o15 = ((api.k.b) o0).dnsUserRules;
        o16 = o15;
        o15 = ((api.k.b) o0).allowListRules;
        o17 = o15;
        o15 = ((api.k.b) o0).disableYoutubePlayer;
        o18 = o15;
        o15 = ((api.k.b) o0).disableIntegration;
        o19 = o15;
        o15 = ((api.k.b) o0).disableSecurityRelatedFeatures;
        o20 = o15;
        o15 = ((api.k.b) o0).disablePauseProtection;
        o21 = o15;
        o15 = ((api.k.b) o0).simplifiedUiMode;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o22 = o15;
        o15 = "RawDataV1(license=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", overridePreSetFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", preSetFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", overrideCustomFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", customFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", dnsFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o6);
        o1 = ", overrideDnsFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", dnsServerId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", stealthModeLevel=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", disabledApps=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", browsingSecurityEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", overrideUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", userRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", overrideDnsUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", dnsUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", allowListRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disableYoutubePlayer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disableIntegration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disableSecurityRelatedFeatures=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disablePauseProtection=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o21;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", simplifiedUiMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o22;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Ljava/util/List; */
    public static Object getUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k.b) self).userRules;
        return o0;
    }
}
