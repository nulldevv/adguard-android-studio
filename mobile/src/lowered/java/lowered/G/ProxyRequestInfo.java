package lowered.G;

/** ProxyRequestInfo.kt (G.p) */
public final class ProxyRequestInfo {
    public String packageName;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object protocol;
    public long sessionId;
    public String httpMethod;
    public String requestUrl;
    /** Ljava/net/InetSocketAddress; */
    public Object destinationAddress;
    public String domain;
    public String referrerUrl;
    public String redirectUrl;
    public boolean thirdPartyRequest;
    /** Ljava/util/EnumSet; */
    public Object modifiedMetaReasons;
    /** Ljava/util/EnumSet; */
    public Object modifiedContentReasons;
    public long creationTime;
    public long elapsedTime;
    public long sent;
    public long received;
    /** Ljava/util/EnumSet; */
    public Object resourceTypes;
    /** Ljava/util/EnumSet; */
    public Object statuses;
    /** Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules; */
    public Object appliedRules;
    /** Ljava/util/EnumSet; */
    public Object appliedStealthModeOptions;
    /** Ljava/net/InetSocketAddress; */
    public Object remoteAddress;
    public String language;
    /** LG/s; */
    public Object _tlsInfo;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o30 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        long l3 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        o0 = self;
        i29 = 0x7fffff;
        i30 = 0;
        o30 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        l3 = 0L;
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
        l14 = 0L;
        l16 = 0L;
        l18 = 0L;
        l20 = 0L;
        i22 = 0;
        o22 = null;
        i23 = 0;
        o23 = null;
        i24 = 0;
        o24 = null;
        i25 = 0;
        o25 = null;
        i26 = 0;
        o26 = null;
        i27 = 0;
        o27 = null;
        i28 = 0;
        o28 = null;
        ((api.G.ProxyRequestInfo) o0).$init(o1, o2, l3, o5, o6, o7, o8, o9, o10, i11, o12, o13, l14, l16, l18, l20, o22, o23, o24, o25, o26, o27, o28, i29, o30);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;)V */
    public static void initialize$2(Object self, Object packageName, Object protocol, long sessionId, Object httpMethod, Object requestUrl, Object destinationAddress, Object domain, Object referrerUrl, Object redirectUrl, int thirdPartyRequest, Object modifiedMetaReasons, Object modifiedContentReasons, long creationTime, long elapsedTime, long sent, long received, Object resourceTypes, Object statuses, Object appliedRules, Object appliedStealthModeOptions, Object remoteAddress, Object language, Object _tlsInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        o1 = packageName;
        o2 = protocol;
        o3 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o3);
        o3 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o3);
        ((api.java.lang.Object) self).$init();
        ((api.G.ProxyRequestInfo) o0).packageName = o1;
        ((api.G.ProxyRequestInfo) o0).protocol = o2;
        l1 = sessionId;
        ((api.G.ProxyRequestInfo) o0).sessionId = l1;
        o1 = httpMethod;
        ((api.G.ProxyRequestInfo) o0).httpMethod = o1;
        o1 = requestUrl;
        ((api.G.ProxyRequestInfo) o0).requestUrl = o1;
        o1 = destinationAddress;
        ((api.G.ProxyRequestInfo) o0).destinationAddress = o1;
        o1 = domain;
        ((api.G.ProxyRequestInfo) o0).domain = o1;
        o1 = referrerUrl;
        ((api.G.ProxyRequestInfo) o0).referrerUrl = o1;
        o1 = redirectUrl;
        ((api.G.ProxyRequestInfo) o0).redirectUrl = o1;
        i1 = thirdPartyRequest;
        ((api.G.ProxyRequestInfo) o0).thirdPartyRequest = i1;
        o1 = modifiedMetaReasons;
        ((api.G.ProxyRequestInfo) o0).modifiedMetaReasons = o1;
        o1 = modifiedContentReasons;
        ((api.G.ProxyRequestInfo) o0).modifiedContentReasons = o1;
        l1 = creationTime;
        ((api.G.ProxyRequestInfo) o0).creationTime = l1;
        l1 = elapsedTime;
        ((api.G.ProxyRequestInfo) o0).elapsedTime = l1;
        l1 = sent;
        ((api.G.ProxyRequestInfo) o0).sent = l1;
        l1 = received;
        ((api.G.ProxyRequestInfo) o0).received = l1;
        o1 = resourceTypes;
        ((api.G.ProxyRequestInfo) o0).resourceTypes = o1;
        o1 = statuses;
        ((api.G.ProxyRequestInfo) o0).statuses = o1;
        o1 = appliedRules;
        ((api.G.ProxyRequestInfo) o0).appliedRules = o1;
        o1 = appliedStealthModeOptions;
        ((api.G.ProxyRequestInfo) o0).appliedStealthModeOptions = o1;
        o1 = remoteAddress;
        ((api.G.ProxyRequestInfo) o0).remoteAddress = o1;
        o1 = language;
        ((api.G.ProxyRequestInfo) o0).language = o1;
        o1 = _tlsInfo;
        ((api.G.ProxyRequestInfo) o0)._tlsInfo = o1;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, long arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10, Object arg11, Object arg12, long arg13, long arg14, long arg15, long arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21, Object arg22, Object arg23, int arg24, Object arg25) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, oA3 = null, oA11 = null, oA14 = null, oA29 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, iA12 = 0;
        long l6 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, lA4 = 0L, lA15 = 0L, lA17 = 0L, lA19 = 0L, lA21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg24;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "";
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i2 = i0 & 2;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.com.adguard.corelibs.network.Protocol.UDP;
                    block = 6; continue;
                case 5:
                    o2 = arg2;
                case 6:
                    i3 = i0 & 4;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    l6 = 0L;
                    block = 9; continue;
                case 8:
                    l6 = arg3;
                case 9:
                    i3 = i0 & 8;
                    i8 = 0;
                    o8 = null;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = o8;
                    block = 12; continue;
                case 11:
                    o3 = arg4;
                case 12:
                    i9 = i0 & 16;
                    if (i9 == 0) { block = 14; continue; }
                case 13:
                    o9 = o8;
                    block = 15; continue;
                case 14:
                    o9 = arg5;
                case 15:
                    i10 = i0 & 32;
                    if (i10 == 0) { block = 17; continue; }
                case 16:
                    o10 = o8;
                    block = 18; continue;
                case 17:
                    o10 = arg6;
                case 18:
                    i11 = i0 & 64;
                    if (i11 == 0) { block = 20; continue; }
                case 19:
                    o11 = o8;
                    block = 21; continue;
                case 20:
                    o11 = arg7;
                case 21:
                    i12 = i0 & 128;
                    if (i12 == 0) { block = 23; continue; }
                case 22:
                    o12 = o8;
                    block = 24; continue;
                case 23:
                    o12 = arg8;
                case 24:
                    i13 = i0 & 256;
                    if (i13 == 0) { block = 26; continue; }
                case 25:
                    o13 = o8;
                    block = 27; continue;
                case 26:
                    o13 = arg9;
                case 27:
                    i14 = i0 & 512;
                    if (i14 == 0) { block = 29; continue; }
                case 28:
                    i14 = 0;
                    o14 = null;
                    block = 30; continue;
                case 29:
                    i14 = arg10;
                case 30:
                    i15 = i0 & 1024;
                    if (i15 == 0) { block = 32; continue; }
                case 31:
                    o15 = o8;
                    block = 33; continue;
                case 32:
                    o15 = arg11;
                case 33:
                    i4 = i0 & 2048;
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    o4 = o8;
                    block = 36; continue;
                case 35:
                    o4 = arg12;
                case 36:
                    i5 = i0 & 4096;
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    l16 = 0L;
                    block = 39; continue;
                case 38:
                    l16 = arg13;
                case 39:
                    i5 = i0 & 8192;
                    if (i5 == 0) { block = 41; continue; }
                case 40:
                    l18 = 0L;
                    block = 42; continue;
                case 41:
                    l18 = arg14;
                case 42:
                    i5 = i0 & 16384;
                    if (i5 == 0) { block = 44; continue; }
                case 43:
                    l20 = 0L;
                    block = 45; continue;
                case 44:
                    l20 = arg15;
                case 45:
                    i5 = 32768;
                    i5 = i5 & i0;
                    if (i5 == 0) { block = 47; continue; }
                case 46:
                    l22 = 0L;
                    block = 48; continue;
                case 47:
                    l22 = arg16;
                case 48:
                    i5 = 0x10000;
                    i5 = i5 & i0;
                    if (i5 == 0) { block = 50; continue; }
                case 49:
                    o5 = o8;
                    block = 51; continue;
                case 50:
                    o5 = arg17;
                case 51:
                    i24 = 0x20000;
                    i24 = i0 & i24;
                    if (i24 == 0) { block = 53; continue; }
                case 52:
                    o24 = o8;
                    block = 54; continue;
                case 53:
                    o24 = arg18;
                case 54:
                    i25 = 0x40000;
                    i25 = i0 & i25;
                    if (i25 == 0) { block = 56; continue; }
                case 55:
                    o25 = o8;
                    block = 57; continue;
                case 56:
                    o25 = arg19;
                case 57:
                    i26 = 0x80000;
                    i26 = i0 & i26;
                    if (i26 == 0) { block = 59; continue; }
                case 58:
                    o26 = o8;
                    block = 60; continue;
                case 59:
                    o26 = arg20;
                case 60:
                    i27 = 0x100000;
                    i27 = i0 & i27;
                    if (i27 == 0) { block = 62; continue; }
                case 61:
                    o27 = o8;
                    block = 63; continue;
                case 62:
                    o27 = arg21;
                case 63:
                    i28 = 0x200000;
                    i28 = i0 & i28;
                    if (i28 == 0) { block = 65; continue; }
                case 64:
                    o28 = o8;
                    block = 66; continue;
                case 65:
                    o28 = arg22;
                case 66:
                    i29 = 0x400000;
                    i0 = i0 & i29;
                    if (i0 == 0) { block = 68; continue; }
                case 67:
                    block = 69; continue;
                case 68:
                    o8 = arg23;
                case 69:
                    arg1 = self;
                    arg2 = o1;
                    oA3 = o2;
                    lA4 = l6;
                    arg5 = o3;
                    arg6 = o9;
                    arg7 = o10;
                    arg8 = o11;
                    arg9 = o12;
                    oA11 = o13;
                    iA12 = i14;
                    arg12 = o15;
                    oA14 = o4;
                    lA15 = l16;
                    lA17 = l18;
                    lA19 = l20;
                    lA21 = l22;
                    arg18 = o5;
                    arg19 = o24;
                    arg20 = o25;
                    arg21 = o26;
                    arg22 = o27;
                    arg23 = o28;
                    oA29 = o8;
                    ((api.G.ProxyRequestInfo) arg1).$init(arg2, oA3, lA4, arg5, arg6, arg7, arg8, arg9, oA11, iA12, arg12, oA14, lA15, lA17, lA19, lA21, arg18, arg19, arg20, arg21, arg22, arg23, oA29);
                    return;
            }
        }
    }

    /** b(LG/p;Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;ILjava/lang/Object;)LG/p; */
    public static Object b(Object arg1, Object arg2, Object arg3, long arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, Object arg12, Object arg13, long arg14, long arg15, long arg16, long arg17, Object arg18, Object arg19, Object arg20, Object arg21, Object arg22, Object arg23, Object arg24, int arg25, Object arg26) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l4 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg25;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.G.ProxyRequestInfo) o0).packageName;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.G.ProxyRequestInfo) o0).protocol;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    l4 = ((api.G.ProxyRequestInfo) o0).sessionId;
                    block = 9; continue;
                case 8:
                    l4 = arg4;
                case 9:
                    i6 = i1 & 8;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = ((api.G.ProxyRequestInfo) o0).httpMethod;
                    block = 12; continue;
                case 11:
                    o6 = arg5;
                case 12:
                    i7 = i1 & 16;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o7 = ((api.G.ProxyRequestInfo) o0).requestUrl;
                    block = 15; continue;
                case 14:
                    o7 = arg6;
                case 15:
                    i8 = i1 & 32;
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    o8 = ((api.G.ProxyRequestInfo) o0).destinationAddress;
                    block = 18; continue;
                case 17:
                    o8 = arg7;
                case 18:
                    i9 = i1 & 64;
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    o9 = ((api.G.ProxyRequestInfo) o0).domain;
                    block = 21; continue;
                case 20:
                    o9 = arg8;
                case 21:
                    i10 = i1 & 128;
                    if (i10 == 0) { block = 23; continue; }
                case 22:
                    o10 = ((api.G.ProxyRequestInfo) o0).referrerUrl;
                    block = 24; continue;
                case 23:
                    o10 = arg9;
                case 24:
                    i11 = i1 & 256;
                    if (i11 == 0) { block = 26; continue; }
                case 25:
                    o11 = ((api.G.ProxyRequestInfo) o0).redirectUrl;
                    block = 27; continue;
                case 26:
                    o11 = arg10;
                case 27:
                    i12 = i1 & 512;
                    if (i12 == 0) { block = 29; continue; }
                case 28:
                    i12 = ((api.G.ProxyRequestInfo) o0).thirdPartyRequest;
                    block = 30; continue;
                case 29:
                    i12 = arg11;
                case 30:
                    i13 = i1 & 1024;
                    if (i13 == 0) { block = 32; continue; }
                case 31:
                    o13 = ((api.G.ProxyRequestInfo) o0).modifiedMetaReasons;
                    block = 33; continue;
                case 32:
                    o13 = arg12;
                case 33:
                    i14 = i1 & 2048;
                    if (i14 == 0) { block = 35; continue; }
                case 34:
                    o14 = ((api.G.ProxyRequestInfo) o0).modifiedContentReasons;
                    block = 36; continue;
                case 35:
                    o14 = arg13;
                case 36:
                    i15 = i1 & 4096;
                    arg13 = o14;
                    if (i15 == 0) { block = 38; continue; }
                case 37:
                    l14 = ((api.G.ProxyRequestInfo) o0).creationTime;
                    block = 39; continue;
                case 38:
                    l14 = arg14;
                case 39:
                    arg14 = l14;
                    i14 = i1 & 8192;
                    if (i14 == 0) { block = 41; continue; }
                case 40:
                    l14 = ((api.G.ProxyRequestInfo) o0).elapsedTime;
                    block = 42; continue;
                case 41:
                    l14 = arg15;
                case 42:
                    arg15 = l14;
                    i14 = i1 & 16384;
                    if (i14 == 0) { block = 44; continue; }
                case 43:
                    l14 = ((api.G.ProxyRequestInfo) o0).sent;
                    block = 45; continue;
                case 44:
                    l14 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = l14;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    l14 = ((api.G.ProxyRequestInfo) o0).received;
                    block = 48; continue;
                case 47:
                    l14 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = l14;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    o14 = ((api.G.ProxyRequestInfo) o0).resourceTypes;
                    block = 51; continue;
                case 50:
                    o14 = arg18;
                case 51:
                    i15 = 0x20000;
                    i15 = i15 & i1;
                    if (i15 == 0) { block = 53; continue; }
                case 52:
                    o15 = ((api.G.ProxyRequestInfo) o0).statuses;
                    block = 54; continue;
                case 53:
                    o15 = arg19;
                case 54:
                    i16 = 0x40000;
                    i16 = i1 & i16;
                    arg19 = o15;
                    if (i16 == 0) { block = 56; continue; }
                case 55:
                    o15 = ((api.G.ProxyRequestInfo) o0).appliedRules;
                    block = 57; continue;
                case 56:
                    o15 = arg20;
                case 57:
                    i16 = 0x80000;
                    i16 = i1 & i16;
                    arg20 = o15;
                    if (i16 == 0) { block = 59; continue; }
                case 58:
                    o15 = ((api.G.ProxyRequestInfo) o0).appliedStealthModeOptions;
                    block = 60; continue;
                case 59:
                    o15 = arg21;
                case 60:
                    i16 = 0x100000;
                    i16 = i1 & i16;
                    arg21 = o15;
                    if (i16 == 0) { block = 62; continue; }
                case 61:
                    o15 = ((api.G.ProxyRequestInfo) o0).remoteAddress;
                    block = 63; continue;
                case 62:
                    o15 = arg22;
                case 63:
                    i16 = 0x200000;
                    i16 = i1 & i16;
                    arg22 = o15;
                    if (i16 == 0) { block = 65; continue; }
                case 64:
                    o15 = ((api.G.ProxyRequestInfo) o0).language;
                    block = 66; continue;
                case 65:
                    o15 = arg23;
                case 66:
                    i16 = 0x400000;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 68; continue; }
                case 67:
                    o1 = ((api.G.ProxyRequestInfo) o0)._tlsInfo;
                    block = 69; continue;
                case 68:
                    o1 = arg24;
                case 69:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = l4;
                    arg5 = o6;
                    arg6 = o7;
                    arg7 = o8;
                    arg8 = o9;
                    arg9 = o10;
                    arg10 = o11;
                    arg11 = i12;
                    arg12 = o13;
                    arg18 = o14;
                    arg23 = o15;
                    arg24 = o1;
                    o0 = ((api.G.ProxyRequestInfo) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, arg22, arg23, arg24);
                    return o0;
            }
        }
    }

    /** a(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;)LG/p; */
    public static Object a(Object self, Object packageName, Object protocol, long sessionId, Object httpMethod, Object requestUrl, Object destinationAddress, Object domain, Object referrerUrl, Object redirectUrl, int thirdPartyRequest, Object modifiedMetaReasons, Object modifiedContentReasons, long creationTime, long elapsedTime, long sent, long received, Object resourceTypes, Object statuses, Object appliedRules, Object appliedStealthModeOptions, Object remoteAddress, Object language, Object _tlsInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i11 = 0;
        long l3 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        o1 = packageName;
        o2 = protocol;
        l3 = sessionId;
        o5 = httpMethod;
        o6 = requestUrl;
        o7 = destinationAddress;
        o8 = domain;
        o9 = referrerUrl;
        o10 = redirectUrl;
        i11 = thirdPartyRequest;
        o12 = modifiedMetaReasons;
        o13 = modifiedContentReasons;
        l14 = creationTime;
        l16 = elapsedTime;
        l18 = sent;
        l20 = received;
        o22 = resourceTypes;
        o23 = statuses;
        o24 = appliedRules;
        o25 = appliedStealthModeOptions;
        o26 = remoteAddress;
        o27 = language;
        o28 = _tlsInfo;
        o0 = "packageName";
        o29 = o1;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "protocol";
        o1 = protocol;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o30 = api.G.ProxyRequestInfo.$allocate();
        o0 = o30;
        o1 = o29;
        ((api.G.ProxyRequestInfo) o0).$init(o1, o2, l3, o5, o6, o7, o8, o9, o10, i11, o12, o13, l14, l16, l18, l20, o22, o23, o24, o25, o26, o27, o28);
        return o30;
    }

    /** c()Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules; */
    public static Object getAppliedRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).appliedRules;
        return o0;
    }

    /** d()Ljava/util/EnumSet; */
    public static Object getAppliedStealthModeOptions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).appliedStealthModeOptions;
        return o0;
    }

    /** e()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.ProxyRequestInfo) self).creationTime;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.G.ProxyRequestInfo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.ProxyRequestInfo.class);
                    o1 = ((api.G.ProxyRequestInfo) self).packageName;
                    o3 = ((api.G.ProxyRequestInfo) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.ProxyRequestInfo) self).protocol;
                    o3 = ((api.G.ProxyRequestInfo) other).protocol;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.G.ProxyRequestInfo) self).sessionId;
                    l5 = ((api.G.ProxyRequestInfo) other).sessionId;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.ProxyRequestInfo) self).httpMethod;
                    o3 = ((api.G.ProxyRequestInfo) other).httpMethod;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.ProxyRequestInfo) self).requestUrl;
                    o3 = ((api.G.ProxyRequestInfo) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.G.ProxyRequestInfo) self).destinationAddress;
                    o3 = ((api.G.ProxyRequestInfo) other).destinationAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.ProxyRequestInfo) self).domain;
                    o3 = ((api.G.ProxyRequestInfo) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.G.ProxyRequestInfo) self).referrerUrl;
                    o3 = ((api.G.ProxyRequestInfo) other).referrerUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.G.ProxyRequestInfo) self).redirectUrl;
                    o3 = ((api.G.ProxyRequestInfo) other).redirectUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.G.ProxyRequestInfo) self).thirdPartyRequest;
                    i3 = ((api.G.ProxyRequestInfo) other).thirdPartyRequest;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.G.ProxyRequestInfo) self).modifiedMetaReasons;
                    o3 = ((api.G.ProxyRequestInfo) other).modifiedMetaReasons;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.G.ProxyRequestInfo) self).modifiedContentReasons;
                    o3 = ((api.G.ProxyRequestInfo) other).modifiedContentReasons;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    l3 = ((api.G.ProxyRequestInfo) self).creationTime;
                    l5 = ((api.G.ProxyRequestInfo) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    l3 = ((api.G.ProxyRequestInfo) self).elapsedTime;
                    l5 = ((api.G.ProxyRequestInfo) other).elapsedTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    l3 = ((api.G.ProxyRequestInfo) self).sent;
                    l5 = ((api.G.ProxyRequestInfo) other).sent;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    l3 = ((api.G.ProxyRequestInfo) self).received;
                    l5 = ((api.G.ProxyRequestInfo) other).received;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.G.ProxyRequestInfo) self).resourceTypes;
                    o3 = ((api.G.ProxyRequestInfo) other).resourceTypes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.G.ProxyRequestInfo) self).statuses;
                    o3 = ((api.G.ProxyRequestInfo) other).statuses;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.G.ProxyRequestInfo) self).appliedRules;
                    o3 = ((api.G.ProxyRequestInfo) other).appliedRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.G.ProxyRequestInfo) self).appliedStealthModeOptions;
                    o3 = ((api.G.ProxyRequestInfo) other).appliedStealthModeOptions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.G.ProxyRequestInfo) self).remoteAddress;
                    o3 = ((api.G.ProxyRequestInfo) other).remoteAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    o1 = ((api.G.ProxyRequestInfo) self).language;
                    o3 = ((api.G.ProxyRequestInfo) other).language;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    o1 = ((api.G.ProxyRequestInfo) self)._tlsInfo;
                    other = ((api.G.ProxyRequestInfo) other)._tlsInfo;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    return i0;
            }
        }
    }

    /** f()Ljava/net/InetSocketAddress; */
    public static Object getDestinationAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).destinationAddress;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).domain;
        return o0;
    }

    /** h()J */
    public static long getElapsedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.ProxyRequestInfo) self).elapsedTime;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.ProxyRequestInfo) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).protocol;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.ProxyRequestInfo) self).sessionId;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).httpMethod;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).requestUrl;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).destinationAddress;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.net.InetSocketAddress) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).domain;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).referrerUrl;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).redirectUrl;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    i1 = i2;
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.G.ProxyRequestInfo) self).thirdPartyRequest;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).modifiedMetaReasons;
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    i1 = i2;
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).modifiedContentReasons;
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    i1 = i2;
                    block = 24; continue;
                case 23:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 24:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.ProxyRequestInfo) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.ProxyRequestInfo) self).elapsedTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.ProxyRequestInfo) self).sent;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.ProxyRequestInfo) self).received;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).resourceTypes;
                    if (o1 != null) { block = 26; continue; }
                case 25:
                    i1 = i2;
                    block = 27; continue;
                case 26:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 27:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).statuses;
                    if (o1 != null) { block = 29; continue; }
                case 28:
                    i1 = i2;
                    block = 30; continue;
                case 29:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 30:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).appliedRules;
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    i1 = i2;
                    block = 33; continue;
                case 32:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 33:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).appliedStealthModeOptions;
                    if (o1 != null) { block = 35; continue; }
                case 34:
                    i1 = i2;
                    block = 36; continue;
                case 35:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 36:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).remoteAddress;
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    i1 = i2;
                    block = 39; continue;
                case 38:
                    i1 = ((api.java.net.InetSocketAddress) o1).$hashCode();
                case 39:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self).language;
                    if (o1 != null) { block = 41; continue; }
                case 40:
                    i1 = i2;
                    block = 42; continue;
                case 41:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 42:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.ProxyRequestInfo) self)._tlsInfo;
                    if (o1 != null) { block = 44; continue; }
                case 43:
                    block = 45; continue;
                case 44:
                    i2 = ((api.G.TlsInfo$s) o1).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getHttpMethod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).httpMethod;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object getLanguage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).language;
        return o0;
    }

    /** k()Ljava/util/EnumSet; */
    public static Object getModifiedContentReasons(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).modifiedContentReasons;
        return o0;
    }

    /** l()Ljava/util/EnumSet; */
    public static Object getModifiedMetaReasons(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).modifiedMetaReasons;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).packageName;
        return o0;
    }

    /** n()Lcom/adguard/corelibs/network/Protocol; */
    public static Object getProtocol(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).protocol;
        return o0;
    }

    /** o()J */
    public static long getReceived(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.ProxyRequestInfo) self).received;
        return l0;
    }

    /** p()Ljava/lang/String; */
    public static Object getRedirectUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).redirectUrl;
        return o0;
    }

    /** q()Ljava/lang/String; */
    public static Object getReferrerUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).referrerUrl;
        return o0;
    }

    /** r()Ljava/net/InetSocketAddress; */
    public static Object getRemoteAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).remoteAddress;
        return o0;
    }

    /** s()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).requestUrl;
        return o0;
    }

    /** t()Ljava/util/EnumSet; */
    public static Object getResourceTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).resourceTypes;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null;
        int i11 = 0;
        long l1 = 0L, l3 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L;
        o0 = self;
        o1 = ((api.G.ProxyRequestInfo) o0).packageName;
        o2 = ((api.G.ProxyRequestInfo) o0).protocol;
        l3 = ((api.G.ProxyRequestInfo) o0).sessionId;
        o5 = ((api.G.ProxyRequestInfo) o0).httpMethod;
        o6 = ((api.G.ProxyRequestInfo) o0).requestUrl;
        o7 = ((api.G.ProxyRequestInfo) o0).destinationAddress;
        o8 = ((api.G.ProxyRequestInfo) o0).domain;
        o9 = ((api.G.ProxyRequestInfo) o0).referrerUrl;
        o10 = ((api.G.ProxyRequestInfo) o0).redirectUrl;
        i11 = ((api.G.ProxyRequestInfo) o0).thirdPartyRequest;
        o12 = ((api.G.ProxyRequestInfo) o0).modifiedMetaReasons;
        o13 = ((api.G.ProxyRequestInfo) o0).modifiedContentReasons;
        l14 = ((api.G.ProxyRequestInfo) o0).creationTime;
        l16 = l14;
        l14 = ((api.G.ProxyRequestInfo) o0).elapsedTime;
        l18 = l14;
        l14 = ((api.G.ProxyRequestInfo) o0).sent;
        l20 = l14;
        l14 = ((api.G.ProxyRequestInfo) o0).received;
        l22 = l14;
        o14 = ((api.G.ProxyRequestInfo) o0).resourceTypes;
        o15 = ((api.G.ProxyRequestInfo) o0).statuses;
        o24 = o15;
        o15 = ((api.G.ProxyRequestInfo) o0).appliedRules;
        o25 = o15;
        o15 = ((api.G.ProxyRequestInfo) o0).appliedStealthModeOptions;
        o26 = o15;
        o15 = ((api.G.ProxyRequestInfo) o0).remoteAddress;
        o27 = o15;
        o15 = ((api.G.ProxyRequestInfo) o0).language;
        o28 = o15;
        o15 = ((api.G.ProxyRequestInfo) o0)._tlsInfo;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o29 = o15;
        o15 = "ProxyRequestInfo(packageName=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", protocol=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", sessionId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l3);
        o1 = ", httpMethod=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o5);
        o1 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o6);
        o1 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", domain=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o8);
        o1 = ", referrerUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o9);
        o1 = ", redirectUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o10);
        o1 = ", thirdPartyRequest=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i11);
        o1 = ", modifiedMetaReasons=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", modifiedContentReasons=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", creationTime=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l16;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l18;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", sent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l20;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", received=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l22;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", resourceTypes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", statuses=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o24;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", appliedRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o25;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", appliedStealthModeOptions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o26;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", remoteAddress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o27;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", language=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o28;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", _tlsInfo=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o29;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()J */
    public static long getSent(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.ProxyRequestInfo) self).sent;
        return l0;
    }

    /** v()J */
    public static long getSessionId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.ProxyRequestInfo) self).sessionId;
        return l0;
    }

    /** w()Ljava/util/EnumSet; */
    public static Object getStatuses(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).statuses;
        return o0;
    }

    /** x()Z */
    public static int getThirdPartyRequest(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.ProxyRequestInfo) self).thirdPartyRequest;
        return i0;
    }

    /** y()LG/s; */
    public static Object getTlsInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self)._tlsInfo;
        o0 = api.G.TlsInfo$t.a(o0);
        return o0;
    }

    /** z()LG/q; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.ProxyRequestInfo) self).protocol;
        o0 = api.G.FilteringLogEventMapping.g(o0);
        return o0;
    }
}
