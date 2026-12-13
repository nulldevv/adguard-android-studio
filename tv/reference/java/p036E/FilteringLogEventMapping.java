package p036E;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.HttpHeader;
import com.adguard.corelibs.proxy.HttpHeaders;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.corelibs.proxy.TlsInfoEvent;
import com.adguard.dnslibs.proxy.DnsBlockingReason;
import com.adguard.dnslibs.proxy.DnsRequestProcessedEvent;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p023C4.C0173e;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p332i2.ResourceType;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.j, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEventMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010 \u001a\u00020\u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, m19802d2 = {"Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "tlsInfo", "LE/h$o;", "e", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LE/h$o;", "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;", "Lkotlin/Function1;", "", "", "upstreamById", "LE/h$k;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Lkotlin/jvm/functions/Function1;)LE/h$k;", "Lcom/adguard/corelibs/network/Protocol;", "LE/o;", "g", "(Lcom/adguard/corelibs/network/Protocol;)LE/o;", "f", "(LE/o;)Lcom/adguard/corelibs/network/Protocol;", "protocol", "domain", "c", "(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;", "responseCode", "Lcom/adguard/corelibs/proxy/HttpHeaders;", "responseHeaders", "b", "(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String;", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;", "", "a", "(Ljava/util/EnumSet;)Z", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class FilteringLogEventMapping {

    /* JADX INFO: renamed from: E.j$a */
    /* JADX INFO: compiled from: FilteringLogEventMapping.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f813a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f814b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f815c;

        static {
            int[] iArr = new int[RequestStatus.values().length];
            try {
                iArr[RequestStatus.BLOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestStatus.ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestStatus.MODIFIED_META.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RequestStatus.MODIFIED_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RequestStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RequestStatus.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f813a = iArr;
            int[] iArr2 = new int[Protocol.values().length];
            try {
                iArr2[Protocol.HTTP1.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Protocol.HTTP2.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Protocol.HTTP3.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Protocol.TLS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Protocol.TCP.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Protocol.UDP.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Protocol.GQUIC.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[Protocol.IQUIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[Protocol.STUN_TURN.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            f814b = iArr2;
            int[] iArr3 = new int[ProxyRequestType.values().length];
            try {
                iArr3[ProxyRequestType.WebRequest.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[ProxyRequestType.TunnelRequest.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ProxyRequestType.Connection.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            f815c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m1027a(EnumSet<AppliedStealthmodeOptions> enumSet) {
        if (enumSet != null && !enumSet.isEmpty()) {
            List listM22214u0 = _Arrays.m22214u0(new AppliedStealthmodeOptions[]{AppliedStealthmodeOptions.NONE});
            Iterator<T> it = enumSet.iterator();
            while (it.hasNext()) {
                if (!listM22214u0.contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final String m1028b(int i9, HttpHeaders httpHeaders) {
        HttpHeader httpHeaderPrevious;
        if (httpHeaders == null || i9 < 300 || i9 >= 400) {
            return null;
        }
        List<HttpHeader> headers = httpHeaders.getHeaders();
        Intrinsics.m19858e(headers, "getHeaders(...)");
        ListIterator<HttpHeader> listIterator = headers.listIterator(headers.size());
        do {
            if (!listIterator.hasPrevious()) {
                httpHeaderPrevious = null;
                break;
            }
            httpHeaderPrevious = listIterator.previous();
        } while (!StringsJVM.m7142x(httpHeaderPrevious.getName(), "location", true));
        HttpHeader httpHeader = httpHeaderPrevious;
        if (httpHeader != null) {
            return httpHeader.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m1029c(Protocol protocol, String str) {
        Intrinsics.m19859f(protocol, "protocol");
        if (str == null) {
            return null;
        }
        switch (a.f814b[protocol.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return "https://" + str;
            case 5:
                return "tcp://" + str;
            case 6:
                return "udp://" + str;
            case 7:
                return "gquic://" + str;
            case 8:
                return "iquic://" + str;
            case 9:
                return "stun://" + str;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final FilteringLogEvents.k m1030d(DnsRequestProcessedEvent dnsRequestProcessedEvent, Function1<? super Integer, String> upstreamById) {
        String status;
        Intrinsics.m19859f(dnsRequestProcessedEvent, "<this>");
        Intrinsics.m19859f(upstreamById, "upstreamById");
        String domain = dnsRequestProcessedEvent.getDomain();
        Intrinsics.m19856c(domain);
        HashMap map = null;
        String str = StringsJVM.m7143y(domain) ^ true ? domain : null;
        String str2 = "dns://" + str + "/";
        String type = dnsRequestProcessedEvent.getType();
        Intrinsics.m19858e(type, "getType(...)");
        String answer = dnsRequestProcessedEvent.getAnswer();
        if (!(!(answer == null || StringsJVM.m7143y(answer)))) {
            answer = null;
        }
        String str3 = ((answer == null || (status = Strings2.m7195e1(answer, '\n')) == null) && ((status = dnsRequestProcessedEvent.getStatus()) == null || !(StringsJVM.m7143y(status) ^ true))) ? null : status;
        String originalAnswer = dnsRequestProcessedEvent.getOriginalAnswer();
        String str4 = (originalAnswer == null || !(StringsJVM.m7143y(originalAnswer) ^ true)) ? null : originalAnswer;
        Integer upstreamId = dnsRequestProcessedEvent.getUpstreamId();
        DnsRequestInfo dnsRequestInfo = new DnsRequestInfo("com.adguard.dns", str, str2, type, str3, str4, upstreamId != null ? upstreamById.invoke(upstreamId) : null, dnsRequestProcessedEvent.getElapsed(), dnsRequestProcessedEvent.getStartTime(), dnsRequestProcessedEvent.getBytesSent(), dnsRequestProcessedEvent.getBytesReceived());
        List<String> rules = dnsRequestProcessedEvent.getRules();
        if (rules != null) {
            map = new HashMap();
            int i9 = 0;
            for (Object obj : rules) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                String str5 = (String) obj;
                Integer numValueOf = Integer.valueOf(dnsRequestProcessedEvent.getFilterListIds()[i9]);
                Object arrayList = map.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(numValueOf, arrayList);
                }
                Intrinsics.m19856c(str5);
                ((List) arrayList).add(str5);
                i9 = i10;
            }
        }
        DnsBlockingReason blockingReason = dnsRequestProcessedEvent.getBlockingReason();
        if (blockingReason == null) {
            blockingReason = DnsBlockingReason.NONE;
        }
        if (blockingReason != DnsBlockingReason.NONE) {
            return new FilteringLogEvents.BlockedDnsRequest(dnsRequestInfo, map, blockingReason);
        }
        if (map == null || map.isEmpty()) {
            return new FilteringLogEvents.RegularDnsRequest(dnsRequestInfo);
        }
        return dnsRequestProcessedEvent.isWhitelist() ? new FilteringLogEvents.AllowedDnsRequest(dnsRequestInfo, map) : new FilteringLogEvents.BlockedDnsRequest(dnsRequestInfo, map, blockingReason);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0112  */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX INFO: renamed from: e */
    public static final FilteringLogEvents.o m1031e(RequestProcessedEvent requestProcessedEvent, TlsInfoEvent tlsInfoEvent) {
        String str;
        String strM651t;
        String str2;
        String strM1029c;
        EnumSet<AppliedStealthmodeOptions> enumSet;
        EnumSet<AppliedStealthmodeOptions> enumSet2;
        TlsInfo tlsInfo;
        ProxyRequestInfo proxyRequestInfo;
        RequestStatus requestStatus;
        int i9;
        FilteringLogEvents.o blockedProxyRequest;
        Intrinsics.m19859f(requestProcessedEvent, "<this>");
        String str3 = requestProcessedEvent.host;
        if (str3 == null || str3.length() == 0) {
            InetSocketAddress inetSocketAddress = requestProcessedEvent.remoteAddress;
            if (inetSocketAddress != null) {
                strM651t = C0173e.f493n.m651t(inetSocketAddress);
            } else {
                str = null;
            }
            String appName = requestProcessedEvent.appName;
            Intrinsics.m19858e(appName, "appName");
            Protocol protocol = requestProcessedEvent.protocol;
            Intrinsics.m19858e(protocol, "protocol");
            long j9 = requestProcessedEvent.sessionId;
            String str4 = requestProcessedEvent.httpMethod;
            str2 = requestProcessedEvent.requestUrl;
            if (str2 != null || str2.length() == 0) {
                Protocol protocol2 = requestProcessedEvent.protocol;
                Intrinsics.m19858e(protocol2, "protocol");
                strM1029c = m1029c(protocol2, str);
            } else {
                strM1029c = requestProcessedEvent.requestUrl;
            }
            String str5 = strM1029c;
            InetSocketAddress inetSocketAddress2 = requestProcessedEvent.remoteAddress;
            String str6 = requestProcessedEvent.referrerUrl;
            String strM1028b = m1028b(requestProcessedEvent.responseStatusCode, requestProcessedEvent.responseHeaders);
            boolean z9 = requestProcessedEvent.thirdParty;
            EnumSet<ModifiedMetaReason> enumSet3 = requestProcessedEvent.modifiedMetaReason;
            EnumSet<ModifiedContentReason> enumSet4 = requestProcessedEvent.modifiedContentReason;
            long j10 = requestProcessedEvent.startTime;
            long j11 = requestProcessedEvent.elapsed;
            long j12 = requestProcessedEvent.bytesSent;
            long j13 = requestProcessedEvent.bytesReceived;
            EnumSet<ResourceType> enumSet5 = requestProcessedEvent.resourceType;
            EnumSet<RequestStatus> enumSet6 = requestProcessedEvent.requestStatus;
            RequestProcessedEvent.AppliedRules appliedRules = requestProcessedEvent.appliedRules;
            enumSet = requestProcessedEvent.appliedStealthmodeOptions;
            if (m1027a(enumSet)) {
                enumSet2 = null;
            } else {
                enumSet2 = enumSet;
            }
            InetSocketAddress inetSocketAddress3 = requestProcessedEvent.remoteAddress;
            String str7 = requestProcessedEvent.language;
            if (tlsInfoEvent != null) {
                byte[] cert = tlsInfoEvent.cert;
                Intrinsics.m19858e(cert, "cert");
                int i10 = tlsInfoEvent.tlsVersion;
                String cipher = tlsInfoEvent.cipher;
                Intrinsics.m19858e(cipher, "cipher");
                tlsInfo = new TlsInfo(cert, i10, cipher, tlsInfoEvent.ech, tlsInfoEvent.quic);
            } else {
                tlsInfo = null;
            }
            proxyRequestInfo = new ProxyRequestInfo(appName, protocol, j9, str4, str5, inetSocketAddress2, str, str6, strM1028b, z9, enumSet3, enumSet4, j10, j11, j12, j13, enumSet5, enumSet6, appliedRules, enumSet2, inetSocketAddress3, str7, tlsInfo);
            requestStatus = requestProcessedEvent.mainRequestStatus;
            if (requestStatus == null) {
                i9 = -1;
            } else {
                i9 = a.f813a[requestStatus.ordinal()];
            }
            switch (i9) {
                case 1:
                    blockedProxyRequest = new FilteringLogEvents.BlockedProxyRequest(proxyRequestInfo, requestProcessedEvent.requestBlockedReason, requestProcessedEvent.safebrowsingHit);
                    break;
                case 2:
                    return new FilteringLogEvents.AllowedProxyRequest(proxyRequestInfo);
                case 3:
                    return new FilteringLogEvents.MetaModifiedProxyRequest(proxyRequestInfo);
                case 4:
                    return new FilteringLogEvents.ContentModifiedProxyRequest(proxyRequestInfo);
                case 5:
                    blockedProxyRequest = new FilteringLogEvents.FailedProxyRequest(proxyRequestInfo, requestProcessedEvent.requestFailedReason);
                    break;
                case 6:
                    return new FilteringLogEvents.RegularProxyRequest(proxyRequestInfo);
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return blockedProxyRequest;
        }
        strM651t = requestProcessedEvent.host;
        str = strM651t;
        String appName2 = requestProcessedEvent.appName;
        Intrinsics.m19858e(appName2, "appName");
        Protocol protocol3 = requestProcessedEvent.protocol;
        Intrinsics.m19858e(protocol3, "protocol");
        long j14 = requestProcessedEvent.sessionId;
        String str8 = requestProcessedEvent.httpMethod;
        str2 = requestProcessedEvent.requestUrl;
        if (str2 != null) {
            Protocol protocol4 = requestProcessedEvent.protocol;
            Intrinsics.m19858e(protocol4, "protocol");
            strM1029c = m1029c(protocol4, str);
        } else {
            Protocol protocol5 = requestProcessedEvent.protocol;
            Intrinsics.m19858e(protocol5, "protocol");
            strM1029c = m1029c(protocol5, str);
        }
        String str9 = strM1029c;
        InetSocketAddress inetSocketAddress4 = requestProcessedEvent.remoteAddress;
        String str10 = requestProcessedEvent.referrerUrl;
        String strM1028b2 = m1028b(requestProcessedEvent.responseStatusCode, requestProcessedEvent.responseHeaders);
        boolean z10 = requestProcessedEvent.thirdParty;
        EnumSet<ModifiedMetaReason> enumSet7 = requestProcessedEvent.modifiedMetaReason;
        EnumSet<ModifiedContentReason> enumSet8 = requestProcessedEvent.modifiedContentReason;
        long j15 = requestProcessedEvent.startTime;
        long j16 = requestProcessedEvent.elapsed;
        long j17 = requestProcessedEvent.bytesSent;
        long j18 = requestProcessedEvent.bytesReceived;
        EnumSet<ResourceType> enumSet9 = requestProcessedEvent.resourceType;
        EnumSet<RequestStatus> enumSet10 = requestProcessedEvent.requestStatus;
        RequestProcessedEvent.AppliedRules appliedRules2 = requestProcessedEvent.appliedRules;
        enumSet = requestProcessedEvent.appliedStealthmodeOptions;
        if (m1027a(enumSet)) {
            enumSet2 = enumSet;
        } else {
            enumSet2 = null;
        }
        InetSocketAddress inetSocketAddress5 = requestProcessedEvent.remoteAddress;
        String str11 = requestProcessedEvent.language;
        if (tlsInfoEvent != null) {
            byte[] cert2 = tlsInfoEvent.cert;
            Intrinsics.m19858e(cert2, "cert");
            int i11 = tlsInfoEvent.tlsVersion;
            String cipher2 = tlsInfoEvent.cipher;
            Intrinsics.m19858e(cipher2, "cipher");
            tlsInfo = new TlsInfo(cert2, i11, cipher2, tlsInfoEvent.ech, tlsInfoEvent.quic);
        } else {
            tlsInfo = null;
        }
        proxyRequestInfo = new ProxyRequestInfo(appName2, protocol3, j14, str8, str9, inetSocketAddress4, str, str10, strM1028b2, z10, enumSet7, enumSet8, j15, j16, j17, j18, enumSet9, enumSet10, appliedRules2, enumSet2, inetSocketAddress5, str11, tlsInfo);
        requestStatus = requestProcessedEvent.mainRequestStatus;
        if (requestStatus == null) {
            i9 = -1;
        } else {
            i9 = a.f813a[requestStatus.ordinal()];
        }
        switch (i9) {
            case 1:
                blockedProxyRequest = new FilteringLogEvents.BlockedProxyRequest(proxyRequestInfo, requestProcessedEvent.requestBlockedReason, requestProcessedEvent.safebrowsingHit);
                break;
            case 2:
                return new FilteringLogEvents.AllowedProxyRequest(proxyRequestInfo);
            case 3:
                return new FilteringLogEvents.MetaModifiedProxyRequest(proxyRequestInfo);
            case 4:
                return new FilteringLogEvents.ContentModifiedProxyRequest(proxyRequestInfo);
            case 5:
                blockedProxyRequest = new FilteringLogEvents.FailedProxyRequest(proxyRequestInfo, requestProcessedEvent.requestFailedReason);
                break;
            case 6:
                return new FilteringLogEvents.RegularProxyRequest(proxyRequestInfo);
            default:
                throw new NoWhenBranchMatchedException();
        }
        return blockedProxyRequest;
    }

    /* JADX INFO: renamed from: f */
    public static final Protocol m1032f(ProxyRequestType proxyRequestType) {
        Intrinsics.m19859f(proxyRequestType, "<this>");
        int i9 = a.f815c[proxyRequestType.ordinal()];
        if (i9 == 1) {
            return Protocol.HTTP2;
        }
        if (i9 == 2) {
            return Protocol.TCP;
        }
        if (i9 == 3) {
            return Protocol.UDP;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: g */
    public static final ProxyRequestType m1033g(Protocol protocol) {
        Intrinsics.m19859f(protocol, "<this>");
        switch (a.f814b[protocol.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return ProxyRequestType.WebRequest;
            case 4:
            case 5:
                return ProxyRequestType.TunnelRequest;
            case 6:
            case 7:
            case 8:
            case 9:
                return ProxyRequestType.Connection;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
