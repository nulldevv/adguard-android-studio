package lowered.V;

/** FilteringSettingsImpExData.kt (V.c) */
public final class FilteringSettingsImpExData {
    /** LV/c$a; */
    public static Object Y;
    /** Ljava/lang/Boolean; */
    public Object disableCacheForThirdPartyRequests;
    /** Ljava/lang/Boolean; */
    public Object removeXClientDataHeader;
    /** Ljava/lang/Boolean; */
    public Object protectFromDpi;
    /** Ljava/lang/Boolean; */
    public Object clientHelloSplitFragmentEnabled;
    /** Ljava/lang/Integer; */
    public Object clientHelloSplitFragmentSize;
    /** Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public Object clientHelloSplitStrategy;
    /** Ljava/lang/Boolean; */
    public Object httpSplitFragmentEnabled;
    /** Ljava/lang/Integer; */
    public Object httpSplitFragmentSize;
    /** Ljava/lang/Integer; */
    public Object splitDelayMs;
    /** Ljava/lang/Boolean; */
    public Object httpSpaceJuggling;
    /** Ljava/lang/Boolean; */
    public Object increaseFirstPacketSize;
    /** Ljava/lang/Boolean; */
    public Object sendDoNotTrackSignals;
    /** Ljava/lang/Boolean; */
    public Object hideSearchQuery;
    /** Ljava/lang/Boolean; */
    public Object writeHar;
    /** Ljava/util/Map; */
    public Object blockAdsPermissions;
    /** Ljava/util/Map; */
    public Object trafficFilteringPermissions;
    /** Ljava/lang/Boolean; */
    public Object userFiltersEnabled;
    /** Ljava/util/List; */
    public Object allUserRules;
    /** Ljava/util/List; */
    public Object disabledUserRules;
    /** Ljava/lang/Boolean; */
    public Object allowListEnabled;
    public String allAllowListRules;
    public String disabledAllowListRules;
    /** Ljava/util/List; */
    public Object filtersWithPaths;
    /** Ljava/util/List; */
    public Object annoyancesAndSocialFilters;
    /** Ljava/lang/Boolean; */
    public Object adBlockingEnabled;
    /** Ljava/lang/Boolean; */
    public Object annoyancesBlockingEnabled;
    /** Ljava/lang/Boolean; */
    public Object browsingSecurityEnabled;
    /** Ljava/lang/Boolean; */
    public Object languageSpecificAdBlockingEnabled;
    /** Ljava/lang/Boolean; */
    public Object stealthModeEnabled;
    /** Ljava/lang/Boolean; */
    public Object selfDestructingFirstPartyCookie;
    /** Ljava/lang/Integer; */
    public Object firstPartyCookieValue;
    /** Ljava/lang/Boolean; */
    public Object selfDestructingThirdPartyCookie;
    /** Ljava/lang/Integer; */
    public Object thirdPartyCookieValue;
    /** Ljava/lang/Boolean; */
    public Object hideUserAgent;
    public String customUserAgent;
    /** Ljava/lang/Boolean; */
    public Object hideIpAddress;
    public String customIpAddress;
    /** Ljava/lang/Boolean; */
    public Object hideRefererFromThirdParties;
    public String customReferer;
    /** Ljava/lang/Boolean; */
    public Object blockLocation;
    /** Ljava/lang/Boolean; */
    public Object blockPushApi;
    /** Ljava/lang/Boolean; */
    public Object blockWebRtc;
    /** Ljava/lang/Boolean; */
    public Object disableThirdPartyRequestsAuthorization;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V.FilteringSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V.FilteringSettingsImpExData$a) o0).$init(o1);
        api.V.FilteringSettingsImpExData.Y = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object adBlockingEnabled, Object annoyancesBlockingEnabled, Object browsingSecurityEnabled, Object languageSpecificAdBlockingEnabled, Object stealthModeEnabled, Object selfDestructingFirstPartyCookie, Object firstPartyCookieValue, Object selfDestructingThirdPartyCookie, Object thirdPartyCookieValue, Object hideUserAgent, Object customUserAgent, Object hideIpAddress, Object customIpAddress, Object hideRefererFromThirdParties, Object customReferer, Object blockLocation, Object blockPushApi, Object blockWebRtc, Object disableThirdPartyRequestsAuthorization, Object disableCacheForThirdPartyRequests, Object removeXClientDataHeader, Object protectFromDpi, Object clientHelloSplitFragmentEnabled, Object clientHelloSplitFragmentSize, Object clientHelloSplitStrategy, Object httpSplitFragmentEnabled, Object httpSplitFragmentSize, Object splitDelayMs, Object httpSpaceJuggling, Object increaseFirstPacketSize, Object sendDoNotTrackSignals, Object hideSearchQuery, Object writeHar, Object blockAdsPermissions, Object trafficFilteringPermissions, Object userFiltersEnabled, Object allUserRules, Object disabledUserRules, Object allowListEnabled, Object allAllowListRules, Object disabledAllowListRules, Object filtersWithPaths, Object annoyancesAndSocialFilters) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = adBlockingEnabled;
        ((api.V.FilteringSettingsImpExData) o0).adBlockingEnabled = o1;
        o1 = annoyancesBlockingEnabled;
        ((api.V.FilteringSettingsImpExData) o0).annoyancesBlockingEnabled = o1;
        o1 = browsingSecurityEnabled;
        ((api.V.FilteringSettingsImpExData) o0).browsingSecurityEnabled = o1;
        o1 = languageSpecificAdBlockingEnabled;
        ((api.V.FilteringSettingsImpExData) o0).languageSpecificAdBlockingEnabled = o1;
        o1 = stealthModeEnabled;
        ((api.V.FilteringSettingsImpExData) o0).stealthModeEnabled = o1;
        o1 = selfDestructingFirstPartyCookie;
        ((api.V.FilteringSettingsImpExData) o0).selfDestructingFirstPartyCookie = o1;
        o1 = firstPartyCookieValue;
        ((api.V.FilteringSettingsImpExData) o0).firstPartyCookieValue = o1;
        o1 = selfDestructingThirdPartyCookie;
        ((api.V.FilteringSettingsImpExData) o0).selfDestructingThirdPartyCookie = o1;
        o1 = thirdPartyCookieValue;
        ((api.V.FilteringSettingsImpExData) o0).thirdPartyCookieValue = o1;
        o1 = hideUserAgent;
        ((api.V.FilteringSettingsImpExData) o0).hideUserAgent = o1;
        o1 = customUserAgent;
        ((api.V.FilteringSettingsImpExData) o0).customUserAgent = o1;
        o1 = hideIpAddress;
        ((api.V.FilteringSettingsImpExData) o0).hideIpAddress = o1;
        o1 = customIpAddress;
        ((api.V.FilteringSettingsImpExData) o0).customIpAddress = o1;
        o1 = hideRefererFromThirdParties;
        ((api.V.FilteringSettingsImpExData) o0).hideRefererFromThirdParties = o1;
        o1 = customReferer;
        ((api.V.FilteringSettingsImpExData) o0).customReferer = o1;
        o1 = blockLocation;
        ((api.V.FilteringSettingsImpExData) o0).blockLocation = o1;
        o1 = blockPushApi;
        ((api.V.FilteringSettingsImpExData) o0).blockPushApi = o1;
        o1 = blockWebRtc;
        ((api.V.FilteringSettingsImpExData) o0).blockWebRtc = o1;
        o1 = disableThirdPartyRequestsAuthorization;
        ((api.V.FilteringSettingsImpExData) o0).disableThirdPartyRequestsAuthorization = o1;
        o1 = disableCacheForThirdPartyRequests;
        ((api.V.FilteringSettingsImpExData) o0).disableCacheForThirdPartyRequests = o1;
        o1 = removeXClientDataHeader;
        ((api.V.FilteringSettingsImpExData) o0).removeXClientDataHeader = o1;
        o1 = protectFromDpi;
        ((api.V.FilteringSettingsImpExData) o0).protectFromDpi = o1;
        o1 = clientHelloSplitFragmentEnabled;
        ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentEnabled = o1;
        o1 = clientHelloSplitFragmentSize;
        ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentSize = o1;
        o1 = clientHelloSplitStrategy;
        ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitStrategy = o1;
        o1 = httpSplitFragmentEnabled;
        ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentEnabled = o1;
        o1 = httpSplitFragmentSize;
        ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentSize = o1;
        o1 = splitDelayMs;
        ((api.V.FilteringSettingsImpExData) o0).splitDelayMs = o1;
        o1 = httpSpaceJuggling;
        ((api.V.FilteringSettingsImpExData) o0).httpSpaceJuggling = o1;
        o1 = increaseFirstPacketSize;
        ((api.V.FilteringSettingsImpExData) o0).increaseFirstPacketSize = o1;
        o1 = sendDoNotTrackSignals;
        ((api.V.FilteringSettingsImpExData) o0).sendDoNotTrackSignals = o1;
        o1 = hideSearchQuery;
        ((api.V.FilteringSettingsImpExData) o0).hideSearchQuery = o1;
        o1 = writeHar;
        ((api.V.FilteringSettingsImpExData) o0).writeHar = o1;
        o1 = blockAdsPermissions;
        ((api.V.FilteringSettingsImpExData) o0).blockAdsPermissions = o1;
        o1 = trafficFilteringPermissions;
        ((api.V.FilteringSettingsImpExData) o0).trafficFilteringPermissions = o1;
        o1 = userFiltersEnabled;
        ((api.V.FilteringSettingsImpExData) o0).userFiltersEnabled = o1;
        o1 = allUserRules;
        ((api.V.FilteringSettingsImpExData) o0).allUserRules = o1;
        o1 = disabledUserRules;
        ((api.V.FilteringSettingsImpExData) o0).disabledUserRules = o1;
        o1 = allowListEnabled;
        ((api.V.FilteringSettingsImpExData) o0).allowListEnabled = o1;
        o1 = allAllowListRules;
        ((api.V.FilteringSettingsImpExData) o0).allAllowListRules = o1;
        o1 = disabledAllowListRules;
        ((api.V.FilteringSettingsImpExData) o0).disabledAllowListRules = o1;
        o1 = filtersWithPaths;
        ((api.V.FilteringSettingsImpExData) o0).filtersWithPaths = o1;
        o1 = annoyancesAndSocialFilters;
        ((api.V.FilteringSettingsImpExData) o0).annoyancesAndSocialFilters = o1;
        return;
    }

    /** b(LV/c;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILjava/lang/Object;)LV/c; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21, Object arg22, Object arg23, Object arg24, Object arg25, Object arg26, Object arg27, Object arg28, Object arg29, Object arg30, Object arg31, Object arg32, Object arg33, Object arg34, Object arg35, Object arg36, Object arg37, Object arg38, Object arg39, Object arg40, Object arg41, Object arg42, Object arg43, Object arg44, int arg45, int arg46, Object arg47) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg45;
                    i2 = arg46;
                    i3 = i1 & 1;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.V.FilteringSettingsImpExData) o0).adBlockingEnabled;
                    block = 3; continue;
                case 2:
                    o3 = arg2;
                case 3:
                    i4 = i1 & 2;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.V.FilteringSettingsImpExData) o0).annoyancesBlockingEnabled;
                    block = 6; continue;
                case 5:
                    o4 = arg3;
                case 6:
                    i5 = i1 & 4;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.V.FilteringSettingsImpExData) o0).browsingSecurityEnabled;
                    block = 9; continue;
                case 8:
                    o5 = arg4;
                case 9:
                    i6 = i1 & 8;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = ((api.V.FilteringSettingsImpExData) o0).languageSpecificAdBlockingEnabled;
                    block = 12; continue;
                case 11:
                    o6 = arg5;
                case 12:
                    i7 = i1 & 16;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o7 = ((api.V.FilteringSettingsImpExData) o0).stealthModeEnabled;
                    block = 15; continue;
                case 14:
                    o7 = arg6;
                case 15:
                    i8 = i1 & 32;
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    o8 = ((api.V.FilteringSettingsImpExData) o0).selfDestructingFirstPartyCookie;
                    block = 18; continue;
                case 17:
                    o8 = arg7;
                case 18:
                    i9 = i1 & 64;
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    o9 = ((api.V.FilteringSettingsImpExData) o0).firstPartyCookieValue;
                    block = 21; continue;
                case 20:
                    o9 = arg8;
                case 21:
                    i10 = i1 & 128;
                    if (i10 == 0) { block = 23; continue; }
                case 22:
                    o10 = ((api.V.FilteringSettingsImpExData) o0).selfDestructingThirdPartyCookie;
                    block = 24; continue;
                case 23:
                    o10 = arg9;
                case 24:
                    i11 = i1 & 256;
                    if (i11 == 0) { block = 26; continue; }
                case 25:
                    o11 = ((api.V.FilteringSettingsImpExData) o0).thirdPartyCookieValue;
                    block = 27; continue;
                case 26:
                    o11 = arg10;
                case 27:
                    i12 = i1 & 512;
                    if (i12 == 0) { block = 29; continue; }
                case 28:
                    o12 = ((api.V.FilteringSettingsImpExData) o0).hideUserAgent;
                    block = 30; continue;
                case 29:
                    o12 = arg11;
                case 30:
                    i13 = i1 & 1024;
                    if (i13 == 0) { block = 32; continue; }
                case 31:
                    o13 = ((api.V.FilteringSettingsImpExData) o0).customUserAgent;
                    block = 33; continue;
                case 32:
                    o13 = arg12;
                case 33:
                    i14 = i1 & 2048;
                    if (i14 == 0) { block = 35; continue; }
                case 34:
                    o14 = ((api.V.FilteringSettingsImpExData) o0).hideIpAddress;
                    block = 36; continue;
                case 35:
                    o14 = arg13;
                case 36:
                    i15 = i1 & 4096;
                    if (i15 == 0) { block = 38; continue; }
                case 37:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).customIpAddress;
                    block = 39; continue;
                case 38:
                    o15 = arg14;
                case 39:
                    arg14 = o15;
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).hideRefererFromThirdParties;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).customReferer;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = o15;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).blockLocation;
                    block = 48; continue;
                case 47:
                    o15 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = o15;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).blockPushApi;
                    block = 51; continue;
                case 50:
                    o15 = arg18;
                case 51:
                    i16 = 0x20000;
                    i16 = i1 & i16;
                    arg18 = o15;
                    if (i16 == 0) { block = 53; continue; }
                case 52:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).blockWebRtc;
                    block = 54; continue;
                case 53:
                    o15 = arg19;
                case 54:
                    i16 = 0x40000;
                    i16 = i1 & i16;
                    arg19 = o15;
                    if (i16 == 0) { block = 56; continue; }
                case 55:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).disableThirdPartyRequestsAuthorization;
                    block = 57; continue;
                case 56:
                    o15 = arg20;
                case 57:
                    i16 = 0x80000;
                    i16 = i1 & i16;
                    arg20 = o15;
                    if (i16 == 0) { block = 59; continue; }
                case 58:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).disableCacheForThirdPartyRequests;
                    block = 60; continue;
                case 59:
                    o15 = arg21;
                case 60:
                    i16 = 0x100000;
                    i16 = i1 & i16;
                    arg21 = o15;
                    if (i16 == 0) { block = 62; continue; }
                case 61:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).removeXClientDataHeader;
                    block = 63; continue;
                case 62:
                    o15 = arg22;
                case 63:
                    i16 = 0x200000;
                    i16 = i1 & i16;
                    arg22 = o15;
                    if (i16 == 0) { block = 65; continue; }
                case 64:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).protectFromDpi;
                    block = 66; continue;
                case 65:
                    o15 = arg23;
                case 66:
                    i16 = 0x400000;
                    i16 = i1 & i16;
                    arg23 = o15;
                    if (i16 == 0) { block = 68; continue; }
                case 67:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentEnabled;
                    block = 69; continue;
                case 68:
                    o15 = arg24;
                case 69:
                    i16 = 0x800000;
                    i16 = i1 & i16;
                    arg24 = o15;
                    if (i16 == 0) { block = 71; continue; }
                case 70:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentSize;
                    block = 72; continue;
                case 71:
                    o15 = arg25;
                case 72:
                    i16 = 0x1000000;
                    i16 = i1 & i16;
                    arg25 = o15;
                    if (i16 == 0) { block = 74; continue; }
                case 73:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitStrategy;
                    block = 75; continue;
                case 74:
                    o15 = arg26;
                case 75:
                    i16 = 0x2000000;
                    i16 = i1 & i16;
                    arg26 = o15;
                    if (i16 == 0) { block = 77; continue; }
                case 76:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentEnabled;
                    block = 78; continue;
                case 77:
                    o15 = arg27;
                case 78:
                    i16 = 0x4000000;
                    i16 = i1 & i16;
                    arg27 = o15;
                    if (i16 == 0) { block = 80; continue; }
                case 79:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentSize;
                    block = 81; continue;
                case 80:
                    o15 = arg28;
                case 81:
                    i16 = 0x8000000;
                    i16 = i1 & i16;
                    arg28 = o15;
                    if (i16 == 0) { block = 83; continue; }
                case 82:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).splitDelayMs;
                    block = 84; continue;
                case 83:
                    o15 = arg29;
                case 84:
                    i16 = 0x10000000;
                    i16 = i1 & i16;
                    arg29 = o15;
                    if (i16 == 0) { block = 86; continue; }
                case 85:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).httpSpaceJuggling;
                    block = 87; continue;
                case 86:
                    o15 = arg30;
                case 87:
                    i16 = 0x20000000;
                    i16 = i1 & i16;
                    arg30 = o15;
                    if (i16 == 0) { block = 89; continue; }
                case 88:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).increaseFirstPacketSize;
                    block = 90; continue;
                case 89:
                    o15 = arg31;
                case 90:
                    i16 = 0x40000000;
                    i16 = i1 & i16;
                    arg31 = o15;
                    if (i16 == 0) { block = 92; continue; }
                case 91:
                    o15 = ((api.V.FilteringSettingsImpExData) o0).sendDoNotTrackSignals;
                    block = 93; continue;
                case 92:
                    o15 = arg32;
                case 93:
                    i16 = -2147483648;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 95; continue; }
                case 94:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).hideSearchQuery;
                    block = 96; continue;
                case 95:
                    o1 = arg33;
                case 96:
                    i16 = i2 & 1;
                    arg33 = o1;
                    if (i16 == 0) { block = 98; continue; }
                case 97:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).writeHar;
                    block = 99; continue;
                case 98:
                    o1 = arg34;
                case 99:
                    i16 = i2 & 2;
                    arg34 = o1;
                    if (i16 == 0) { block = 101; continue; }
                case 100:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).blockAdsPermissions;
                    block = 102; continue;
                case 101:
                    o1 = arg35;
                case 102:
                    i16 = i2 & 4;
                    arg35 = o1;
                    if (i16 == 0) { block = 104; continue; }
                case 103:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).trafficFilteringPermissions;
                    block = 105; continue;
                case 104:
                    o1 = arg36;
                case 105:
                    i16 = i2 & 8;
                    arg36 = o1;
                    if (i16 == 0) { block = 107; continue; }
                case 106:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).userFiltersEnabled;
                    block = 108; continue;
                case 107:
                    o1 = arg37;
                case 108:
                    i16 = i2 & 16;
                    arg37 = o1;
                    if (i16 == 0) { block = 110; continue; }
                case 109:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).allUserRules;
                    block = 111; continue;
                case 110:
                    o1 = arg38;
                case 111:
                    i16 = i2 & 32;
                    arg38 = o1;
                    if (i16 == 0) { block = 113; continue; }
                case 112:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).disabledUserRules;
                    block = 114; continue;
                case 113:
                    o1 = arg39;
                case 114:
                    i16 = i2 & 64;
                    arg39 = o1;
                    if (i16 == 0) { block = 116; continue; }
                case 115:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).allowListEnabled;
                    block = 117; continue;
                case 116:
                    o1 = arg40;
                case 117:
                    arg40 = o1;
                    i1 = i2 & 128;
                    if (i1 == 0) { block = 119; continue; }
                case 118:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).allAllowListRules;
                    block = 120; continue;
                case 119:
                    o1 = arg41;
                case 120:
                    arg41 = o1;
                    i1 = i2 & 256;
                    if (i1 == 0) { block = 122; continue; }
                case 121:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).disabledAllowListRules;
                    block = 123; continue;
                case 122:
                    o1 = arg42;
                case 123:
                    arg42 = o1;
                    i1 = i2 & 512;
                    if (i1 == 0) { block = 125; continue; }
                case 124:
                    o1 = ((api.V.FilteringSettingsImpExData) o0).filtersWithPaths;
                    block = 126; continue;
                case 125:
                    o1 = arg43;
                case 126:
                    i2 = i2 & 1024;
                    if (i2 == 0) { block = 128; continue; }
                case 127:
                    o2 = ((api.V.FilteringSettingsImpExData) o0).annoyancesAndSocialFilters;
                    block = 129; continue;
                case 128:
                    o2 = arg44;
                case 129:
                    arg2 = o3;
                    arg3 = o4;
                    arg4 = o5;
                    arg5 = o6;
                    arg6 = o7;
                    arg7 = o8;
                    arg8 = o9;
                    arg9 = o10;
                    arg10 = o11;
                    arg11 = o12;
                    arg12 = o13;
                    arg13 = o14;
                    arg32 = o15;
                    arg43 = o1;
                    arg44 = o2;
                    o0 = ((api.V.FilteringSettingsImpExData) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, arg22, arg23, arg24, arg25, arg26, arg27, arg28, arg29, arg30, arg31, arg32, arg33, arg34, arg35, arg36, arg37, arg38, arg39, arg40, arg41, arg42, arg43, arg44);
                    return o0;
            }
        }
    }

    /** A()Ljava/lang/Boolean; */
    public static Object getHideRefererFromThirdParties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).hideRefererFromThirdParties;
        return o0;
    }

    /** B()Ljava/lang/Boolean; */
    public static Object getHideSearchQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).hideSearchQuery;
        return o0;
    }

    /** C()Ljava/lang/Boolean; */
    public static Object getHideUserAgent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).hideUserAgent;
        return o0;
    }

    /** D()Ljava/lang/Boolean; */
    public static Object getHttpSpaceJuggling(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).httpSpaceJuggling;
        return o0;
    }

    /** E()Ljava/lang/Boolean; */
    public static Object getHttpSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentEnabled;
        return o0;
    }

    /** F()Ljava/lang/Integer; */
    public static Object getHttpSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentSize;
        return o0;
    }

    /** G()Ljava/lang/Boolean; */
    public static Object getIncreaseFirstPacketSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).increaseFirstPacketSize;
        return o0;
    }

    /** H()Ljava/lang/Boolean; */
    public static Object getLanguageSpecificAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).languageSpecificAdBlockingEnabled;
        return o0;
    }

    /** I()Ljava/lang/Boolean; */
    public static Object getProtectFromDpi(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).protectFromDpi;
        return o0;
    }

    /** J()Ljava/lang/Boolean; */
    public static Object getRemoveXClientDataHeader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).removeXClientDataHeader;
        return o0;
    }

    /** K()Ljava/lang/Boolean; */
    public static Object getSelfDestructingFirstPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).selfDestructingFirstPartyCookie;
        return o0;
    }

    /** L()Ljava/lang/Boolean; */
    public static Object getSelfDestructingThirdPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).selfDestructingThirdPartyCookie;
        return o0;
    }

    /** M()Ljava/lang/Boolean; */
    public static Object getSendDoNotTrackSignals(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).sendDoNotTrackSignals;
        return o0;
    }

    /** N()Ljava/lang/Integer; */
    public static Object getSplitDelayMs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).splitDelayMs;
        return o0;
    }

    /** O()Ljava/lang/Boolean; */
    public static Object getStealthModeEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).stealthModeEnabled;
        return o0;
    }

    /** P()Ljava/lang/Integer; */
    public static Object getThirdPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).thirdPartyCookieValue;
        return o0;
    }

    /** Q()Ljava/util/Map; */
    public static Object getTrafficFilteringPermissions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).trafficFilteringPermissions;
        return o0;
    }

    /** R()Ljava/lang/Boolean; */
    public static Object getUserFiltersEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).userFiltersEnabled;
        return o0;
    }

    /** S()Ljava/lang/Boolean; */
    public static Object getWriteHar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).writeHar;
        return o0;
    }

    /** a(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)LV/c; */
    public static Object a(Object self, Object adBlockingEnabled, Object annoyancesBlockingEnabled, Object browsingSecurityEnabled, Object languageSpecificAdBlockingEnabled, Object stealthModeEnabled, Object selfDestructingFirstPartyCookie, Object firstPartyCookieValue, Object selfDestructingThirdPartyCookie, Object thirdPartyCookieValue, Object hideUserAgent, Object customUserAgent, Object hideIpAddress, Object customIpAddress, Object hideRefererFromThirdParties, Object customReferer, Object blockLocation, Object blockPushApi, Object blockWebRtc, Object disableThirdPartyRequestsAuthorization, Object disableCacheForThirdPartyRequests, Object removeXClientDataHeader, Object protectFromDpi, Object clientHelloSplitFragmentEnabled, Object clientHelloSplitFragmentSize, Object clientHelloSplitStrategy, Object httpSplitFragmentEnabled, Object httpSplitFragmentSize, Object splitDelayMs, Object httpSpaceJuggling, Object increaseFirstPacketSize, Object sendDoNotTrackSignals, Object hideSearchQuery, Object writeHar, Object blockAdsPermissions, Object trafficFilteringPermissions, Object userFiltersEnabled, Object allUserRules, Object disabledUserRules, Object allowListEnabled, Object allAllowListRules, Object disabledAllowListRules, Object filtersWithPaths, Object annoyancesAndSocialFilters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null;
        o1 = adBlockingEnabled;
        o2 = annoyancesBlockingEnabled;
        o3 = browsingSecurityEnabled;
        o4 = languageSpecificAdBlockingEnabled;
        o5 = stealthModeEnabled;
        o6 = selfDestructingFirstPartyCookie;
        o7 = firstPartyCookieValue;
        o8 = selfDestructingThirdPartyCookie;
        o9 = thirdPartyCookieValue;
        o10 = hideUserAgent;
        o11 = customUserAgent;
        o12 = hideIpAddress;
        o13 = customIpAddress;
        o14 = hideRefererFromThirdParties;
        o15 = customReferer;
        o16 = blockLocation;
        o17 = blockPushApi;
        o18 = blockWebRtc;
        o19 = disableThirdPartyRequestsAuthorization;
        o20 = disableCacheForThirdPartyRequests;
        o21 = removeXClientDataHeader;
        o22 = protectFromDpi;
        o23 = clientHelloSplitFragmentEnabled;
        o24 = clientHelloSplitFragmentSize;
        o25 = clientHelloSplitStrategy;
        o26 = httpSplitFragmentEnabled;
        o27 = httpSplitFragmentSize;
        o28 = splitDelayMs;
        o29 = httpSpaceJuggling;
        o30 = increaseFirstPacketSize;
        o31 = sendDoNotTrackSignals;
        o32 = hideSearchQuery;
        o33 = writeHar;
        o34 = blockAdsPermissions;
        o35 = trafficFilteringPermissions;
        o36 = userFiltersEnabled;
        o37 = allUserRules;
        o38 = disabledUserRules;
        o39 = allowListEnabled;
        o40 = allAllowListRules;
        o41 = disabledAllowListRules;
        o42 = filtersWithPaths;
        o43 = annoyancesAndSocialFilters;
        o44 = api.V.FilteringSettingsImpExData.$allocate();
        o0 = o44;
        ((api.V.FilteringSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43);
        return o44;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).adBlockingEnabled;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getAllAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).allAllowListRules;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).allUserRules;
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
                    i1 = (other instanceof api.V.FilteringSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.V.FilteringSettingsImpExData.class);
                    o1 = ((api.V.FilteringSettingsImpExData) self).adBlockingEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).adBlockingEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.V.FilteringSettingsImpExData) self).annoyancesBlockingEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).annoyancesBlockingEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.V.FilteringSettingsImpExData) self).browsingSecurityEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).browsingSecurityEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.V.FilteringSettingsImpExData) self).languageSpecificAdBlockingEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).languageSpecificAdBlockingEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.V.FilteringSettingsImpExData) self).stealthModeEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).stealthModeEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.V.FilteringSettingsImpExData) self).selfDestructingFirstPartyCookie;
                    o3 = ((api.V.FilteringSettingsImpExData) other).selfDestructingFirstPartyCookie;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.V.FilteringSettingsImpExData) self).firstPartyCookieValue;
                    o3 = ((api.V.FilteringSettingsImpExData) other).firstPartyCookieValue;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.V.FilteringSettingsImpExData) self).selfDestructingThirdPartyCookie;
                    o3 = ((api.V.FilteringSettingsImpExData) other).selfDestructingThirdPartyCookie;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.V.FilteringSettingsImpExData) self).thirdPartyCookieValue;
                    o3 = ((api.V.FilteringSettingsImpExData) other).thirdPartyCookieValue;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideUserAgent;
                    o3 = ((api.V.FilteringSettingsImpExData) other).hideUserAgent;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.V.FilteringSettingsImpExData) self).customUserAgent;
                    o3 = ((api.V.FilteringSettingsImpExData) other).customUserAgent;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideIpAddress;
                    o3 = ((api.V.FilteringSettingsImpExData) other).hideIpAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.V.FilteringSettingsImpExData) self).customIpAddress;
                    o3 = ((api.V.FilteringSettingsImpExData) other).customIpAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideRefererFromThirdParties;
                    o3 = ((api.V.FilteringSettingsImpExData) other).hideRefererFromThirdParties;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.V.FilteringSettingsImpExData) self).customReferer;
                    o3 = ((api.V.FilteringSettingsImpExData) other).customReferer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockLocation;
                    o3 = ((api.V.FilteringSettingsImpExData) other).blockLocation;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockPushApi;
                    o3 = ((api.V.FilteringSettingsImpExData) other).blockPushApi;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockWebRtc;
                    o3 = ((api.V.FilteringSettingsImpExData) other).blockWebRtc;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.V.FilteringSettingsImpExData) self).disableThirdPartyRequestsAuthorization;
                    o3 = ((api.V.FilteringSettingsImpExData) other).disableThirdPartyRequestsAuthorization;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.V.FilteringSettingsImpExData) self).disableCacheForThirdPartyRequests;
                    o3 = ((api.V.FilteringSettingsImpExData) other).disableCacheForThirdPartyRequests;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.V.FilteringSettingsImpExData) self).removeXClientDataHeader;
                    o3 = ((api.V.FilteringSettingsImpExData) other).removeXClientDataHeader;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    o1 = ((api.V.FilteringSettingsImpExData) self).protectFromDpi;
                    o3 = ((api.V.FilteringSettingsImpExData) other).protectFromDpi;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).clientHelloSplitFragmentEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentSize;
                    o3 = ((api.V.FilteringSettingsImpExData) other).clientHelloSplitFragmentSize;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 52; continue; }
                case 51:
                    return i2;
                case 52:
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitStrategy;
                    o3 = ((api.V.FilteringSettingsImpExData) other).clientHelloSplitStrategy;
                    if (o1 == o3) { block = 54; continue; }
                case 53:
                    return i2;
                case 54:
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).httpSplitFragmentEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 56; continue; }
                case 55:
                    return i2;
                case 56:
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentSize;
                    o3 = ((api.V.FilteringSettingsImpExData) other).httpSplitFragmentSize;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 58; continue; }
                case 57:
                    return i2;
                case 58:
                    o1 = ((api.V.FilteringSettingsImpExData) self).splitDelayMs;
                    o3 = ((api.V.FilteringSettingsImpExData) other).splitDelayMs;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    return i2;
                case 60:
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSpaceJuggling;
                    o3 = ((api.V.FilteringSettingsImpExData) other).httpSpaceJuggling;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 62; continue; }
                case 61:
                    return i2;
                case 62:
                    o1 = ((api.V.FilteringSettingsImpExData) self).increaseFirstPacketSize;
                    o3 = ((api.V.FilteringSettingsImpExData) other).increaseFirstPacketSize;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 64; continue; }
                case 63:
                    return i2;
                case 64:
                    o1 = ((api.V.FilteringSettingsImpExData) self).sendDoNotTrackSignals;
                    o3 = ((api.V.FilteringSettingsImpExData) other).sendDoNotTrackSignals;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 66; continue; }
                case 65:
                    return i2;
                case 66:
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideSearchQuery;
                    o3 = ((api.V.FilteringSettingsImpExData) other).hideSearchQuery;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 68; continue; }
                case 67:
                    return i2;
                case 68:
                    o1 = ((api.V.FilteringSettingsImpExData) self).writeHar;
                    o3 = ((api.V.FilteringSettingsImpExData) other).writeHar;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 70; continue; }
                case 69:
                    return i2;
                case 70:
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockAdsPermissions;
                    o3 = ((api.V.FilteringSettingsImpExData) other).blockAdsPermissions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 72; continue; }
                case 71:
                    return i2;
                case 72:
                    o1 = ((api.V.FilteringSettingsImpExData) self).trafficFilteringPermissions;
                    o3 = ((api.V.FilteringSettingsImpExData) other).trafficFilteringPermissions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 74; continue; }
                case 73:
                    return i2;
                case 74:
                    o1 = ((api.V.FilteringSettingsImpExData) self).userFiltersEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).userFiltersEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 76; continue; }
                case 75:
                    return i2;
                case 76:
                    o1 = ((api.V.FilteringSettingsImpExData) self).allUserRules;
                    o3 = ((api.V.FilteringSettingsImpExData) other).allUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 78; continue; }
                case 77:
                    return i2;
                case 78:
                    o1 = ((api.V.FilteringSettingsImpExData) self).disabledUserRules;
                    o3 = ((api.V.FilteringSettingsImpExData) other).disabledUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 80; continue; }
                case 79:
                    return i2;
                case 80:
                    o1 = ((api.V.FilteringSettingsImpExData) self).allowListEnabled;
                    o3 = ((api.V.FilteringSettingsImpExData) other).allowListEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 82; continue; }
                case 81:
                    return i2;
                case 82:
                    o1 = ((api.V.FilteringSettingsImpExData) self).allAllowListRules;
                    o3 = ((api.V.FilteringSettingsImpExData) other).allAllowListRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 84; continue; }
                case 83:
                    return i2;
                case 84:
                    o1 = ((api.V.FilteringSettingsImpExData) self).disabledAllowListRules;
                    o3 = ((api.V.FilteringSettingsImpExData) other).disabledAllowListRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 86; continue; }
                case 85:
                    return i2;
                case 86:
                    o1 = ((api.V.FilteringSettingsImpExData) self).filtersWithPaths;
                    o3 = ((api.V.FilteringSettingsImpExData) other).filtersWithPaths;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 88; continue; }
                case 87:
                    return i2;
                case 88:
                    o1 = ((api.V.FilteringSettingsImpExData) self).annoyancesAndSocialFilters;
                    other = ((api.V.FilteringSettingsImpExData) other).annoyancesAndSocialFilters;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 90; continue; }
                case 89:
                    return i2;
                case 90:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object getAllowListEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).allowListEnabled;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object getAnnoyancesAndSocialFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).annoyancesAndSocialFilters;
        return o0;
    }

    /** h()Ljava/lang/Boolean; */
    public static Object getAnnoyancesBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).annoyancesBlockingEnabled;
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
                    o0 = ((api.V.FilteringSettingsImpExData) self).adBlockingEnabled;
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
                    o2 = ((api.V.FilteringSettingsImpExData) self).annoyancesBlockingEnabled;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).browsingSecurityEnabled;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).languageSpecificAdBlockingEnabled;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).stealthModeEnabled;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).selfDestructingFirstPartyCookie;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).firstPartyCookieValue;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).selfDestructingThirdPartyCookie;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).thirdPartyCookieValue;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).hideUserAgent;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).customUserAgent;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).hideIpAddress;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).customIpAddress;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).hideRefererFromThirdParties;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).customReferer;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).blockLocation;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    i2 = i1;
                    block = 48; continue;
                case 47:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 48:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).blockPushApi;
                    if (o2 != null) { block = 50; continue; }
                case 49:
                    i2 = i1;
                    block = 51; continue;
                case 50:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 51:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).blockWebRtc;
                    if (o2 != null) { block = 53; continue; }
                case 52:
                    i2 = i1;
                    block = 54; continue;
                case 53:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 54:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).disableThirdPartyRequestsAuthorization;
                    if (o2 != null) { block = 56; continue; }
                case 55:
                    i2 = i1;
                    block = 57; continue;
                case 56:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 57:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).disableCacheForThirdPartyRequests;
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    i2 = i1;
                    block = 60; continue;
                case 59:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 60:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).removeXClientDataHeader;
                    if (o2 != null) { block = 62; continue; }
                case 61:
                    i2 = i1;
                    block = 63; continue;
                case 62:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 63:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).protectFromDpi;
                    if (o2 != null) { block = 65; continue; }
                case 64:
                    i2 = i1;
                    block = 66; continue;
                case 65:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 66:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentEnabled;
                    if (o2 != null) { block = 68; continue; }
                case 67:
                    i2 = i1;
                    block = 69; continue;
                case 68:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 69:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentSize;
                    if (o2 != null) { block = 71; continue; }
                case 70:
                    i2 = i1;
                    block = 72; continue;
                case 71:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 72:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitStrategy;
                    if (o2 != null) { block = 74; continue; }
                case 73:
                    i2 = i1;
                    block = 75; continue;
                case 74:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 75:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentEnabled;
                    if (o2 != null) { block = 77; continue; }
                case 76:
                    i2 = i1;
                    block = 78; continue;
                case 77:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 78:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentSize;
                    if (o2 != null) { block = 80; continue; }
                case 79:
                    i2 = i1;
                    block = 81; continue;
                case 80:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 81:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).splitDelayMs;
                    if (o2 != null) { block = 83; continue; }
                case 82:
                    i2 = i1;
                    block = 84; continue;
                case 83:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 84:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).httpSpaceJuggling;
                    if (o2 != null) { block = 86; continue; }
                case 85:
                    i2 = i1;
                    block = 87; continue;
                case 86:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 87:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).increaseFirstPacketSize;
                    if (o2 != null) { block = 89; continue; }
                case 88:
                    i2 = i1;
                    block = 90; continue;
                case 89:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 90:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).sendDoNotTrackSignals;
                    if (o2 != null) { block = 92; continue; }
                case 91:
                    i2 = i1;
                    block = 93; continue;
                case 92:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 93:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).hideSearchQuery;
                    if (o2 != null) { block = 95; continue; }
                case 94:
                    i2 = i1;
                    block = 96; continue;
                case 95:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 96:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).writeHar;
                    if (o2 != null) { block = 98; continue; }
                case 97:
                    i2 = i1;
                    block = 99; continue;
                case 98:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 99:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).blockAdsPermissions;
                    if (o2 != null) { block = 101; continue; }
                case 100:
                    i2 = i1;
                    block = 102; continue;
                case 101:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 102:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).trafficFilteringPermissions;
                    if (o2 != null) { block = 104; continue; }
                case 103:
                    i2 = i1;
                    block = 105; continue;
                case 104:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 105:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).userFiltersEnabled;
                    if (o2 != null) { block = 107; continue; }
                case 106:
                    i2 = i1;
                    block = 108; continue;
                case 107:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 108:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).allUserRules;
                    if (o2 != null) { block = 110; continue; }
                case 109:
                    i2 = i1;
                    block = 111; continue;
                case 110:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 111:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).disabledUserRules;
                    if (o2 != null) { block = 113; continue; }
                case 112:
                    i2 = i1;
                    block = 114; continue;
                case 113:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 114:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).allowListEnabled;
                    if (o2 != null) { block = 116; continue; }
                case 115:
                    i2 = i1;
                    block = 117; continue;
                case 116:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 117:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).allAllowListRules;
                    if (o2 != null) { block = 119; continue; }
                case 118:
                    i2 = i1;
                    block = 120; continue;
                case 119:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 120:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).disabledAllowListRules;
                    if (o2 != null) { block = 122; continue; }
                case 121:
                    i2 = i1;
                    block = 123; continue;
                case 122:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 123:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).filtersWithPaths;
                    if (o2 != null) { block = 125; continue; }
                case 124:
                    i2 = i1;
                    block = 126; continue;
                case 125:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 126:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.V.FilteringSettingsImpExData) self).annoyancesAndSocialFilters;
                    if (o2 != null) { block = 128; continue; }
                case 127:
                    block = 129; continue;
                case 128:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 129:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/Map; */
    public static Object getBlockAdsPermissions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).blockAdsPermissions;
        return o0;
    }

    /** j()Ljava/lang/Boolean; */
    public static Object getBlockLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).blockLocation;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object getBlockPushApi(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).blockPushApi;
        return o0;
    }

    /** l()Ljava/lang/Boolean; */
    public static Object getBlockWebRtc(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).blockWebRtc;
        return o0;
    }

    /** m()Ljava/lang/Boolean; */
    public static Object getBrowsingSecurityEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).browsingSecurityEnabled;
        return o0;
    }

    /** n()Ljava/lang/Boolean; */
    public static Object getClientHelloSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentEnabled;
        return o0;
    }

    /** o()Ljava/lang/Integer; */
    public static Object getClientHelloSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentSize;
        return o0;
    }

    /** p()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object getClientHelloSplitStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitStrategy;
        return o0;
    }

    /** q()Ljava/lang/String; */
    public static Object getCustomIpAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).customIpAddress;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object getCustomReferer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).customReferer;
        return o0;
    }

    /** s()Ljava/lang/String; */
    public static Object getCustomUserAgent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).customUserAgent;
        return o0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.L.DataKey.AdBlockingEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).adBlockingEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.AnnoyancesBlockingEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).annoyancesBlockingEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.BrowsingSecurityEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).browsingSecurityEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.LanguageSpecificAdBlockingEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).languageSpecificAdBlockingEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.StealthModeEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).stealthModeEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.SelfDestructingFirstPartyCookie;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).selfDestructingFirstPartyCookie;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.FirstPartyCookieValue;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).firstPartyCookieValue;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.SelfDestructingThirdPartyCookie;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).selfDestructingThirdPartyCookie;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ThirdPartyCookieValue;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).thirdPartyCookieValue;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.HideUserAgent;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideUserAgent;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.CustomUserAgent;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).customUserAgent;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.HideIpAddress;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideIpAddress;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.CustomIpAddress;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).customIpAddress;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.HideRefererFromThirdParties;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideRefererFromThirdParties;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.CustomReferer;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).customReferer;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.BlockLocation;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockLocation;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.BlockPushApi;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockPushApi;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.BlockWebRtc;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).blockWebRtc;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.DisableThirdPartyRequestsAuthorization;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).disableThirdPartyRequestsAuthorization;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.DisableCacheForThirdPartyRequests;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).disableCacheForThirdPartyRequests;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.RemoveXClientDataHeader;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).removeXClientDataHeader;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ProtectFromDpi;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).protectFromDpi;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ClientHelloSplitFragmentEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.ClientHelloSplitFragmentSize;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitFragmentSize;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.ClientHelloSplitStrategy;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).clientHelloSplitStrategy;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.java.lang.Enum) o1).name();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.HttpSplitFragmentEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.HttpSplitFragmentSize;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSplitFragmentSize;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.SplitDelayMs;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).splitDelayMs;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.HttpSpaceJuggling;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).httpSpaceJuggling;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.IncreaseFirstPacketSize;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).increaseFirstPacketSize;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.SendDoNotTrackSignals;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).sendDoNotTrackSignals;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.HideSearchQuery;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).hideSearchQuery;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.WriteHar;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).writeHar;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.UserFiltersEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).userFiltersEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.AllowListEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).allowListEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.AllAllowListRules;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).allAllowListRules;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = api.L.DataKey.DisabledAllowListRules;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.V.FilteringSettingsImpExData) self).disabledAllowListRules;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = ((api.V.FilteringSettingsImpExData) self).blockAdsPermissions;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.L.DataKey.AdBlockingPermissionsList;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.V.FilteringSettingsImpExData$b.$allocate();
                    ((api.V.FilteringSettingsImpExData$b) o2).$init(o0);
                    ((api.c4.SerializedJsonView) view).b(o1, o2);
                case 5:
                    o0 = ((api.V.FilteringSettingsImpExData) self).trafficFilteringPermissions;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = api.L.DataKey.TrafficFilteringPermissionsList;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.V.FilteringSettingsImpExData$c.$allocate();
                    ((api.V.FilteringSettingsImpExData$c) o2).$init(o0);
                    ((api.c4.SerializedJsonView) view).b(o1, o2);
                case 7:
                    o0 = ((api.V.FilteringSettingsImpExData) self).allUserRules;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = api.L.DataKey.AllUserRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.V.FilteringSettingsImpExData$d.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 9:
                    o0 = ((api.V.FilteringSettingsImpExData) self).disabledUserRules;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = api.L.DataKey.DisabledUserRules;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o2 = api.V.FilteringSettingsImpExData$e.e;
                    ((api.c4.SerializedJsonView) view).h(o1, o0, o2);
                case 11:
                    return;
            }
        }
    }

    /** t()Ljava/lang/Boolean; */
    public static Object getDisableCacheForThirdPartyRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).disableCacheForThirdPartyRequests;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null;
        o0 = self;
        o1 = ((api.V.FilteringSettingsImpExData) o0).adBlockingEnabled;
        o2 = ((api.V.FilteringSettingsImpExData) o0).annoyancesBlockingEnabled;
        o3 = ((api.V.FilteringSettingsImpExData) o0).browsingSecurityEnabled;
        o4 = ((api.V.FilteringSettingsImpExData) o0).languageSpecificAdBlockingEnabled;
        o5 = ((api.V.FilteringSettingsImpExData) o0).stealthModeEnabled;
        o6 = ((api.V.FilteringSettingsImpExData) o0).selfDestructingFirstPartyCookie;
        o7 = ((api.V.FilteringSettingsImpExData) o0).firstPartyCookieValue;
        o8 = ((api.V.FilteringSettingsImpExData) o0).selfDestructingThirdPartyCookie;
        o9 = ((api.V.FilteringSettingsImpExData) o0).thirdPartyCookieValue;
        o10 = ((api.V.FilteringSettingsImpExData) o0).hideUserAgent;
        o11 = ((api.V.FilteringSettingsImpExData) o0).customUserAgent;
        o12 = ((api.V.FilteringSettingsImpExData) o0).hideIpAddress;
        o13 = ((api.V.FilteringSettingsImpExData) o0).customIpAddress;
        o14 = ((api.V.FilteringSettingsImpExData) o0).hideRefererFromThirdParties;
        o15 = ((api.V.FilteringSettingsImpExData) o0).customReferer;
        o16 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).blockLocation;
        o17 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).blockPushApi;
        o18 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).blockWebRtc;
        o19 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).disableThirdPartyRequestsAuthorization;
        o20 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).disableCacheForThirdPartyRequests;
        o21 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).removeXClientDataHeader;
        o22 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).protectFromDpi;
        o23 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentEnabled;
        o24 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitFragmentSize;
        o25 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).clientHelloSplitStrategy;
        o26 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentEnabled;
        o27 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).httpSplitFragmentSize;
        o28 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).splitDelayMs;
        o29 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).httpSpaceJuggling;
        o30 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).increaseFirstPacketSize;
        o31 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).sendDoNotTrackSignals;
        o32 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).hideSearchQuery;
        o33 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).writeHar;
        o34 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).blockAdsPermissions;
        o35 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).trafficFilteringPermissions;
        o36 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).userFiltersEnabled;
        o37 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).allUserRules;
        o38 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).disabledUserRules;
        o39 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).allowListEnabled;
        o40 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).allAllowListRules;
        o41 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).disabledAllowListRules;
        o42 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).filtersWithPaths;
        o43 = o15;
        o15 = ((api.V.FilteringSettingsImpExData) o0).annoyancesAndSocialFilters;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o44 = o15;
        o15 = "FilteringSettingsImpExData(adBlockingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", annoyancesBlockingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", browsingSecurityEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", languageSpecificAdBlockingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", stealthModeEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", selfDestructingFirstPartyCookie=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o6);
        o1 = ", firstPartyCookieValue=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", selfDestructingThirdPartyCookie=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", thirdPartyCookieValue=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", hideUserAgent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", customUserAgent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o11);
        o1 = ", hideIpAddress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", customIpAddress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o13);
        o1 = ", hideRefererFromThirdParties=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", customReferer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", blockLocation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", blockPushApi=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", blockWebRtc=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disableThirdPartyRequestsAuthorization=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disableCacheForThirdPartyRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o21;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", removeXClientDataHeader=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o22;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", protectFromDpi=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o23;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", clientHelloSplitFragmentEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o24;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", clientHelloSplitFragmentSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o25;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", clientHelloSplitStrategy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o26;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", httpSplitFragmentEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o27;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", httpSplitFragmentSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o28;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", splitDelayMs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o29;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", httpSpaceJuggling=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o30;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", increaseFirstPacketSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o31;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", sendDoNotTrackSignals=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o32;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", hideSearchQuery=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o33;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", writeHar=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o34;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", blockAdsPermissions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o35;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", trafficFilteringPermissions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o36;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", userFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o37;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", allUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o38;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disabledUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o39;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", allowListEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o40;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", allAllowListRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o41;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", disabledAllowListRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o42;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", filtersWithPaths=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o43;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", annoyancesAndSocialFilters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o44;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Ljava/lang/Boolean; */
    public static Object getDisableThirdPartyRequestsAuthorization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).disableThirdPartyRequestsAuthorization;
        return o0;
    }

    /** v()Ljava/lang/String; */
    public static Object getDisabledAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).disabledAllowListRules;
        return o0;
    }

    /** w()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).disabledUserRules;
        return o0;
    }

    /** x()Ljava/util/List; */
    public static Object getFiltersWithPaths(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).filtersWithPaths;
        return o0;
    }

    /** y()Ljava/lang/Integer; */
    public static Object getFirstPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).firstPartyCookieValue;
        return o0;
    }

    /** z()Ljava/lang/Boolean; */
    public static Object getHideIpAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V.FilteringSettingsImpExData) self).hideIpAddress;
        return o0;
    }
}
