package lowered.G;

/** FilteringLogEventMapping.kt (G.l) */
public final class FilteringLogEventMapping {

    /** a(Ljava/util/EnumSet;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions[] {(api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions) o0};
                    o0 = api.f7.i.y0(o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i1 = ((api.java.util.Collection) o0).contains(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA0 = 1;
                case 8:
                    return iA0;
            }
        }
    }

    /** b(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String; */
    public static Object b(int responseCode, Object responseHeaders) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (responseHeaders != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = 300;
                    if (responseCode < i1) { block = 12; continue; }
                case 3:
                    i1 = 400;
                    if (responseCode < i1) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    oA0 = ((api.com.adguard.corelibs.proxy.HttpHeaders) responseHeaders).getHeaders();
                    responseHeaders = "getHeaders(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA0, responseHeaders);
                    iA1 = ((api.java.util.List) oA0).size();
                    oA0 = ((api.java.util.List) oA0).listIterator(iA1);
                case 6:
                    iA1 = ((api.java.util.ListIterator) oA0).hasPrevious();
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    responseHeaders = ((api.java.util.ListIterator) oA0).previous();
                    o1 = responseHeaders;
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.HttpHeader.class);
                    o1 = ((api.com.adguard.corelibs.proxy.HttpHeader) o1).getName();
                    o2 = "location";
                    i3 = 1;
                    i1 = api.N8.o.x(o1, o2, i3);
                    if (i1 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    responseHeaders = o0;
                case 10:
                    responseHeaders = bridge.Runtime.cast(responseHeaders, api.com.adguard.corelibs.proxy.HttpHeader.class);
                    if (responseHeaders == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.adguard.corelibs.proxy.HttpHeader) responseHeaders).getValue();
                case 12:
                    return o0;
            }
        }
    }

    /** c(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object protocol, Object domain) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protocol";
                    api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
                    if (domain != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    protocol = null;
                    return protocol;
                case 2:
                    o0 = api.G.FilteringLogEventMapping$a.b;
                    iA0 = ((api.java.lang.Enum) protocol).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 9; continue;
                        case 2: block = 9; continue;
                        case 3: block = 9; continue;
                        case 4: block = 9; continue;
                        case 5: block = 8; continue;
                        case 6: block = 7; continue;
                        case 7: block = 6; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                    }
                case 3:
                    protocol = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) protocol).$init();
                    throw (Throwable) protocol;
                case 4:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "stun://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                    block = 10; continue;
                case 5:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "iquic://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                    block = 10; continue;
                case 6:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "gquic://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                    block = 10; continue;
                case 7:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "udp://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                    block = 10; continue;
                case 8:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "tcp://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                    block = 10; continue;
                case 9:
                    protocol = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) protocol).$init();
                    o0 = "https://";
                    ((api.java.lang.StringBuilder) protocol).append(o0);
                    ((api.java.lang.StringBuilder) protocol).append(domain);
                    protocol = ((api.java.lang.StringBuilder) protocol).$toString();
                case 10:
                    return protocol;
            }
        }
    }

    /** d(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Lkotlin/jvm/functions/Function1;)LG/h$k; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i15 = 0;
        long l1 = 0L, l7 = 0L, l16 = 0L, l18 = 0L, l19 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = "<this>";
                    o4 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o3);
                    o3 = "upstreamById";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o3);
                    o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getDomain();
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i5 = api.N8.o.y(o3);
                    i5 = i5 ^ i2;
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    o9 = o3;
                    block = 3; continue;
                case 2:
                    o9 = o6;
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "dns://";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o9);
                    o5 = "/";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o10 = ((api.java.lang.StringBuilder) o3).$toString();
                    o11 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getType();
                    o3 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o3);
                    o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getAnswer();
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    i5 = api.N8.o.y(o3);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i5 = i1;
                    block = 8; continue;
                case 7:
                    i5 = i2;
                case 8:
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o3 = o6;
                case 11:
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o5 = new char[i2];
                    i7 = 10;
                    ((char[]) o5)[i1] = (char) i7;
                    o3 = api.N8.o.e1(o3, o5);
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o12 = o3;
                    block = 18; continue;
                case 14:
                    o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getStatus();
                    if (o3 == null) { block = 17; continue; }
                case 15:
                    i5 = api.N8.o.y(o3);
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    block = 13; continue;
                case 17:
                    o12 = o6;
                case 18:
                    o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getOriginalAnswer();
                    if (o3 == null) { block = 21; continue; }
                case 19:
                    i5 = api.N8.o.y(o3);
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o13 = o3;
                    block = 22; continue;
                case 21:
                    o13 = o6;
                case 22:
                    o3 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getUpstreamId();
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o14 = o0;
                    block = 25; continue;
                case 24:
                    o14 = o6;
                case 25:
                    i15 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getElapsed();
                    l16 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getStartTime();
                    i0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesSent();
                    l7 = (long) i0;
                    i0 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBytesReceived();
                    l1 = (long) i0;
                    o0 = api.G.DnsRequestInfo.$allocate();
                    o18 = "com.adguard.dns";
                    l19 = l7;
                    o7 = o0;
                    o8 = o18;
                    l18 = l19;
                    l20 = l1;
                    ((api.G.DnsRequestInfo) o7).$init(o8, o9, o10, o11, o12, o13, o14, i15, l16, l18, l20);
                    o1 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getRules();
                    if (o1 == null) { block = 33; continue; }
                case 26:
                    o6 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o6).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                    i3 = 0;
                    o3 = null;
                case 27:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 33; continue; }
                case 28:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i5 = 1;
                    i7 = i3 + 1;
                    if (i3 >= 0) { block = 30; continue; }
                case 29:
                    api.f7.q.w();
                case 30:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o8 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getFilterListIds();
                    i3 = ((int[]) o8)[i3];
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o8 = ((api.java.util.Map) o6).get(o3);
                    if (o8 != null) { block = 32; continue; }
                case 31:
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    ((api.java.util.Map) o6).put(o3, o8);
                case 32:
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.java.util.List) o8).add(o2);
                    i3 = i7;
                    block = 27; continue;
                case 33:
                    o1 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).getBlockingReason();
                    if (o1 != null) { block = 35; continue; }
                case 34:
                    o1 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.NONE;
                case 35:
                    o2 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.NONE;
                    if (o1 == o2) { block = 37; continue; }
                case 36:
                    o2 = api.G.FilteringLogEvents$e.$allocate();
                    ((api.G.FilteringLogEvents$e) o2).$init(o0, o6, o1);
                    block = 44; continue;
                case 37:
                    if (o6 == null) { block = 43; continue; }
                case 38:
                    i2 = ((api.java.util.Map) o6).isEmpty();
                    if (i2 == 0) { block = 40; continue; }
                case 39:
                    block = 43; continue;
                case 40:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsRequestProcessedEvent) arg1).isWhitelist();
                    if (i2 == 0) { block = 42; continue; }
                case 41:
                    o2 = api.G.FilteringLogEvents$a.$allocate();
                    ((api.G.FilteringLogEvents$a) o2).$init(o0, o6);
                    block = 44; continue;
                case 42:
                    o2 = api.G.FilteringLogEvents$e.$allocate();
                    ((api.G.FilteringLogEvents$e) o2).$init(o0, o6, o1);
                    block = 44; continue;
                case 43:
                    o2 = api.G.FilteringLogEvents$p.$allocate();
                    ((api.G.FilteringLogEvents$p) o2).$init(o0);
                case 44:
                    return o2;
            }
        }
    }

    /** e(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LG/h$o; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null, o18 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o36 = null, o37 = null, o38 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i12 = 0, i15 = 0, i28 = 0, i29 = 0, i32 = 0, i34 = 0, i35 = 0;
        long l2 = 0L, l3 = 0L, l7 = 0L, l18 = 0L, l19 = 0L, l20 = 0L, l21 = 0L, l22 = 0L, l23 = 0L, l24 = 0L, l25 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).host;
                    if (o2 == null) { block = 5; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o2).length();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).host;
                case 4:
                    o12 = o2;
                    block = 8; continue;
                case 5:
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o4 = api.G5.Networker.n;
                    o2 = ((api.G5.Networker) o4).z(o2);
                    block = 4; continue;
                case 7:
                    i12 = 0;
                    o12 = null;
                case 8:
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName;
                    o2 = "appName";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o2);
                    o6 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).protocol;
                    o2 = "protocol";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o2);
                    l7 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).sessionId;
                    o9 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).httpMethod;
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl;
                    if (o4 == null) { block = 13; continue; }
                case 9:
                    i4 = ((api.java.lang.CharSequence) o4).length();
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl;
                case 12:
                    o10 = o2;
                    block = 14; continue;
                case 13:
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).protocol;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
                    o2 = api.G.FilteringLogEventMapping.c(o4, o12);
                    block = 12; continue;
                case 14:
                    o11 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress;
                    o13 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl;
                    i2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).responseStatusCode;
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).responseHeaders;
                    o14 = api.G.FilteringLogEventMapping.b(i2, o4);
                    i15 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).thirdParty;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).modifiedMetaReason;
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).modifiedContentReason;
                    o17 = o4;
                    l3 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).startTime;
                    o18 = o2;
                    l19 = l3;
                    l2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).elapsed;
                    l21 = l2;
                    l2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesSent;
                    l23 = l2;
                    l2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).bytesReceived;
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).resourceType;
                    l25 = l2;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestStatus;
                    o3 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules;
                    o27 = o4;
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedStealthmodeOptions;
                    i28 = api.G.FilteringLogEventMapping.a(o4);
                    if (i28 != 0) { block = 16; continue; }
                case 15:
                    o29 = o4;
                    block = 17; continue;
                case 16:
                    i29 = 0;
                    o29 = null;
                case 17:
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress;
                    o28 = o3;
                    o3 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).language;
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    o16 = api.G.TlsInfo$s.$allocate();
                    o36 = o4;
                    o4 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) o1).cert;
                    o0 = "cert";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    i0 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) o1).tlsVersion;
                    o37 = o3;
                    o3 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) o1).cipher;
                    o38 = o2;
                    o2 = "cipher";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    i2 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) o1).ech;
                    i1 = ((api.com.adguard.corelibs.proxy.TlsInfoEvent) o1).quic;
                    o30 = o16;
                    o31 = o4;
                    i32 = i0;
                    o33 = o3;
                    i34 = i2;
                    i35 = i1;
                    ((api.G.TlsInfo$s) o30).$init(o31, i32, o33, i34, i35);
                    o32 = o16;
                    block = 20; continue;
                case 19:
                    o38 = o2;
                    o37 = o3;
                    o36 = o4;
                    i32 = 0;
                    o32 = null;
                case 20:
                    o0 = api.G.ProxyRequestInfo.$allocate();
                    o1 = o17;
                    l2 = l19;
                    o30 = o36;
                    o4 = o0;
                    o16 = o18;
                    l18 = l2;
                    l20 = l21;
                    l22 = l23;
                    l24 = l25;
                    o26 = o27;
                    o27 = o38;
                    o31 = o37;
                    ((api.G.ProxyRequestInfo) o4).$init(o5, o6, l7, o9, o10, o11, o12, o13, o14, i15, o16, o17, l18, l20, l22, l24, o26, o27, o28, o29, o30, o31, o32);
                    o1 = arg1;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).mainRequestStatus;
                    if (o2 != null) { block = 22; continue; }
                case 21:
                    i2 = -1;
                    block = 23; continue;
                case 22:
                    o3 = api.G.FilteringLogEventMapping$a.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o3)[i2];
                case 23:
                    switch (i2) {
                        case 1: block = 31; continue;
                        case 2: block = 30; continue;
                        case 3: block = 29; continue;
                        case 4: block = 28; continue;
                        case 5: block = 26; continue;
                        case 6: block = 25; continue;
                    }
                case 24:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 25:
                    o1 = api.G.FilteringLogEvents$q.$allocate();
                    ((api.G.FilteringLogEvents$q) o1).$init(o0);
                    block = 32; continue;
                case 26:
                    o2 = api.G.FilteringLogEvents$l.$allocate();
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).requestFailedReason;
                    ((api.G.FilteringLogEvents$l) o2).$init(o0, o1);
                case 27:
                    o1 = o2;
                    block = 32; continue;
                case 28:
                    o1 = api.G.FilteringLogEvents$j.$allocate();
                    ((api.G.FilteringLogEvents$j) o1).$init(o0);
                    block = 32; continue;
                case 29:
                    o1 = api.G.FilteringLogEvents$m.$allocate();
                    ((api.G.FilteringLogEvents$m) o1).$init(o0);
                    block = 32; continue;
                case 30:
                    o1 = api.G.FilteringLogEvents$b.$allocate();
                    ((api.G.FilteringLogEvents$b) o1).$init(o0);
                    block = 32; continue;
                case 31:
                    o2 = api.G.FilteringLogEvents$g.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).requestBlockedReason;
                    i1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).safebrowsingHit;
                    ((api.G.FilteringLogEvents$g) o2).$init(o0, o3, i1);
                    block = 27; continue;
                case 32:
                    return o1;
            }
        }
    }

    /** f(LG/q;)Lcom/adguard/corelibs/network/Protocol; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.G.FilteringLogEventMapping$a.c;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.corelibs.network.Protocol.UDP;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.com.adguard.corelibs.network.Protocol.TCP;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.adguard.corelibs.network.Protocol.HTTP2;
                case 7:
                    return arg1;
            }
        }
    }

    /** g(Lcom/adguard/corelibs/network/Protocol;)LG/q; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.G.FilteringLogEventMapping$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 4; continue;
                        case 2: block = 4; continue;
                        case 3: block = 4; continue;
                        case 4: block = 3; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.G.ProxyRequestType.Connection;
                    block = 5; continue;
                case 3:
                    arg1 = api.G.ProxyRequestType.TunnelRequest;
                    block = 5; continue;
                case 4:
                    arg1 = api.G.ProxyRequestType.WebRequest;
                case 5:
                    return arg1;
            }
        }
    }
}
