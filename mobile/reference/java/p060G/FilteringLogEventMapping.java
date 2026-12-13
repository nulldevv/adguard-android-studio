package p060G;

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
import p066G5.C0661e;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p308d3.ResourceType;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.l, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogEventMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010 \u001a\u00020\u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "tlsInfo", "LG/h$o;", "e", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LG/h$o;", "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;", "Lkotlin/Function1;", "", "", "upstreamById", "LG/h$k;", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Lkotlin/jvm/functions/Function1;)LG/h$k;", "Lcom/adguard/corelibs/network/Protocol;", "LG/q;", "g", "(Lcom/adguard/corelibs/network/Protocol;)LG/q;", "f", "(LG/q;)Lcom/adguard/corelibs/network/Protocol;", "protocol", "domain", "c", "(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;", "responseCode", "Lcom/adguard/corelibs/proxy/HttpHeaders;", "responseHeaders", "b", "(ILcom/adguard/corelibs/proxy/HttpHeaders;)Ljava/lang/String;", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;", "", "a", "(Ljava/util/EnumSet;)Z", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FilteringLogEventMapping {

    /* JADX INFO: renamed from: G.l$a */
    /* JADX INFO: compiled from: FilteringLogEventMapping.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2315a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f2316b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f2317c;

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
            f2315a = iArr;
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
            f2316b = iArr2;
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
            f2317c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m3537a(EnumSet<AppliedStealthmodeOptions> enumSet) {
        if (enumSet != null && !enumSet.isEmpty()) {
            List listM28519y0 = _Arrays.m28519y0(new AppliedStealthmodeOptions[]{AppliedStealthmodeOptions.NONE});
            Iterator<T> it = enumSet.iterator();
            while (it.hasNext()) {
                if (!listM28519y0.contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final String m3538b(int i10, HttpHeaders httpHeaders) {
        HttpHeader httpHeaderPrevious;
        if (httpHeaders == null || i10 < 300 || i10 >= 400) {
            return null;
        }
        List<HttpHeader> headers = httpHeaders.getHeaders();
        Intrinsics3.m34266f(headers, "getHeaders(...)");
        ListIterator<HttpHeader> listIterator = headers.listIterator(headers.size());
        do {
            if (!listIterator.hasPrevious()) {
                httpHeaderPrevious = null;
                break;
            }
            httpHeaderPrevious = listIterator.previous();
        } while (!StringsJVM.m8996x(httpHeaderPrevious.getName(), "location", true));
        HttpHeader httpHeader = httpHeaderPrevious;
        if (httpHeader != null) {
            return httpHeader.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m3539c(Protocol protocol, String str) {
        Intrinsics3.m34267g(protocol, "protocol");
        if (str == null) {
            return null;
        }
        switch (a.f2316b[protocol.ordinal()]) {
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
    public static final FilteringLogEvents.k m3540d(DnsRequestProcessedEvent dnsRequestProcessedEvent, Function1<? super Integer, String> upstreamById) {
        String status;
        Intrinsics3.m34267g(dnsRequestProcessedEvent, "<this>");
        Intrinsics3.m34267g(upstreamById, "upstreamById");
        String domain = dnsRequestProcessedEvent.getDomain();
        Intrinsics3.m34264d(domain);
        HashMap map = null;
        String str = StringsJVM.m8997y(domain) ^ true ? domain : null;
        String str2 = "dns://" + str + "/";
        String type = dnsRequestProcessedEvent.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        String answer = dnsRequestProcessedEvent.getAnswer();
        if (!(!(answer == null || StringsJVM.m8997y(answer)))) {
            answer = null;
        }
        String str3 = ((answer == null || (status = Strings2.m9049e1(answer, '\n')) == null) && ((status = dnsRequestProcessedEvent.getStatus()) == null || !(StringsJVM.m8997y(status) ^ true))) ? null : status;
        String originalAnswer = dnsRequestProcessedEvent.getOriginalAnswer();
        String str4 = (originalAnswer == null || !(StringsJVM.m8997y(originalAnswer) ^ true)) ? null : originalAnswer;
        Integer upstreamId = dnsRequestProcessedEvent.getUpstreamId();
        DnsRequestInfo dnsRequestInfo = new DnsRequestInfo("com.adguard.dns", str, str2, type, str3, str4, upstreamId != null ? upstreamById.invoke(upstreamId) : null, dnsRequestProcessedEvent.getElapsed(), dnsRequestProcessedEvent.getStartTime(), dnsRequestProcessedEvent.getBytesSent(), dnsRequestProcessedEvent.getBytesReceived());
        List<String> rules = dnsRequestProcessedEvent.getRules();
        if (rules != null) {
            map = new HashMap();
            int i10 = 0;
            for (Object obj : rules) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                String str5 = (String) obj;
                Integer numValueOf = Integer.valueOf(dnsRequestProcessedEvent.getFilterListIds()[i10]);
                Object arrayList = map.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(numValueOf, arrayList);
                }
                Intrinsics3.m34264d(str5);
                ((List) arrayList).add(str5);
                i10 = i11;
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
    public static final FilteringLogEvents.o m3541e(RequestProcessedEvent requestProcessedEvent, TlsInfoEvent tlsInfoEvent) {
        String str;
        String strM3783z;
        String str2;
        String strM3539c;
        EnumSet<AppliedStealthmodeOptions> enumSet;
        EnumSet<AppliedStealthmodeOptions> enumSet2;
        TlsInfo tlsInfo;
        ProxyRequestInfo proxyRequestInfo;
        RequestStatus requestStatus;
        int i10;
        FilteringLogEvents.o blockedProxyRequest;
        Intrinsics3.m34267g(requestProcessedEvent, "<this>");
        String str3 = requestProcessedEvent.host;
        if (str3 == null || str3.length() == 0) {
            InetSocketAddress inetSocketAddress = requestProcessedEvent.remoteAddress;
            if (inetSocketAddress != null) {
                strM3783z = C0661e.f2609n.m3783z(inetSocketAddress);
            } else {
                str = null;
            }
            String appName = requestProcessedEvent.appName;
            Intrinsics3.m34266f(appName, "appName");
            Protocol protocol = requestProcessedEvent.protocol;
            Intrinsics3.m34266f(protocol, "protocol");
            long j10 = requestProcessedEvent.sessionId;
            String str4 = requestProcessedEvent.httpMethod;
            str2 = requestProcessedEvent.requestUrl;
            if (str2 != null || str2.length() == 0) {
                Protocol protocol2 = requestProcessedEvent.protocol;
                Intrinsics3.m34266f(protocol2, "protocol");
                strM3539c = m3539c(protocol2, str);
            } else {
                strM3539c = requestProcessedEvent.requestUrl;
            }
            String str5 = strM3539c;
            InetSocketAddress inetSocketAddress2 = requestProcessedEvent.remoteAddress;
            String str6 = requestProcessedEvent.referrerUrl;
            String strM3538b = m3538b(requestProcessedEvent.responseStatusCode, requestProcessedEvent.responseHeaders);
            boolean z9 = requestProcessedEvent.thirdParty;
            EnumSet<ModifiedMetaReason> enumSet3 = requestProcessedEvent.modifiedMetaReason;
            EnumSet<ModifiedContentReason> enumSet4 = requestProcessedEvent.modifiedContentReason;
            long j11 = requestProcessedEvent.startTime;
            long j12 = requestProcessedEvent.elapsed;
            long j13 = requestProcessedEvent.bytesSent;
            long j14 = requestProcessedEvent.bytesReceived;
            EnumSet<ResourceType> enumSet5 = requestProcessedEvent.resourceType;
            EnumSet<RequestStatus> enumSet6 = requestProcessedEvent.requestStatus;
            RequestProcessedEvent.AppliedRules appliedRules = requestProcessedEvent.appliedRules;
            enumSet = requestProcessedEvent.appliedStealthmodeOptions;
            if (m3537a(enumSet)) {
                enumSet2 = null;
            } else {
                enumSet2 = enumSet;
            }
            InetSocketAddress inetSocketAddress3 = requestProcessedEvent.remoteAddress;
            String str7 = requestProcessedEvent.language;
            if (tlsInfoEvent != null) {
                byte[] cert = tlsInfoEvent.cert;
                Intrinsics3.m34266f(cert, "cert");
                int i11 = tlsInfoEvent.tlsVersion;
                String cipher = tlsInfoEvent.cipher;
                Intrinsics3.m34266f(cipher, "cipher");
                tlsInfo = new TlsInfo(cert, i11, cipher, tlsInfoEvent.ech, tlsInfoEvent.quic);
            } else {
                tlsInfo = null;
            }
            proxyRequestInfo = new ProxyRequestInfo(appName, protocol, j10, str4, str5, inetSocketAddress2, str, str6, strM3538b, z9, enumSet3, enumSet4, j11, j12, j13, j14, enumSet5, enumSet6, appliedRules, enumSet2, inetSocketAddress3, str7, tlsInfo);
            requestStatus = requestProcessedEvent.mainRequestStatus;
            if (requestStatus == null) {
                i10 = -1;
            } else {
                i10 = a.f2315a[requestStatus.ordinal()];
            }
            switch (i10) {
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
        strM3783z = requestProcessedEvent.host;
        str = strM3783z;
        String appName2 = requestProcessedEvent.appName;
        Intrinsics3.m34266f(appName2, "appName");
        Protocol protocol3 = requestProcessedEvent.protocol;
        Intrinsics3.m34266f(protocol3, "protocol");
        long j15 = requestProcessedEvent.sessionId;
        String str8 = requestProcessedEvent.httpMethod;
        str2 = requestProcessedEvent.requestUrl;
        if (str2 != null) {
            Protocol protocol4 = requestProcessedEvent.protocol;
            Intrinsics3.m34266f(protocol4, "protocol");
            strM3539c = m3539c(protocol4, str);
        } else {
            Protocol protocol5 = requestProcessedEvent.protocol;
            Intrinsics3.m34266f(protocol5, "protocol");
            strM3539c = m3539c(protocol5, str);
        }
        String str9 = strM3539c;
        InetSocketAddress inetSocketAddress4 = requestProcessedEvent.remoteAddress;
        String str10 = requestProcessedEvent.referrerUrl;
        String strM3538b2 = m3538b(requestProcessedEvent.responseStatusCode, requestProcessedEvent.responseHeaders);
        boolean z10 = requestProcessedEvent.thirdParty;
        EnumSet<ModifiedMetaReason> enumSet7 = requestProcessedEvent.modifiedMetaReason;
        EnumSet<ModifiedContentReason> enumSet8 = requestProcessedEvent.modifiedContentReason;
        long j16 = requestProcessedEvent.startTime;
        long j17 = requestProcessedEvent.elapsed;
        long j18 = requestProcessedEvent.bytesSent;
        long j19 = requestProcessedEvent.bytesReceived;
        EnumSet<ResourceType> enumSet9 = requestProcessedEvent.resourceType;
        EnumSet<RequestStatus> enumSet10 = requestProcessedEvent.requestStatus;
        RequestProcessedEvent.AppliedRules appliedRules2 = requestProcessedEvent.appliedRules;
        enumSet = requestProcessedEvent.appliedStealthmodeOptions;
        if (m3537a(enumSet)) {
            enumSet2 = enumSet;
        } else {
            enumSet2 = null;
        }
        InetSocketAddress inetSocketAddress5 = requestProcessedEvent.remoteAddress;
        String str11 = requestProcessedEvent.language;
        if (tlsInfoEvent != null) {
            byte[] cert2 = tlsInfoEvent.cert;
            Intrinsics3.m34266f(cert2, "cert");
            int i12 = tlsInfoEvent.tlsVersion;
            String cipher2 = tlsInfoEvent.cipher;
            Intrinsics3.m34266f(cipher2, "cipher");
            tlsInfo = new TlsInfo(cert2, i12, cipher2, tlsInfoEvent.ech, tlsInfoEvent.quic);
        } else {
            tlsInfo = null;
        }
        proxyRequestInfo = new ProxyRequestInfo(appName2, protocol3, j15, str8, str9, inetSocketAddress4, str, str10, strM3538b2, z10, enumSet7, enumSet8, j16, j17, j18, j19, enumSet9, enumSet10, appliedRules2, enumSet2, inetSocketAddress5, str11, tlsInfo);
        requestStatus = requestProcessedEvent.mainRequestStatus;
        if (requestStatus == null) {
            i10 = -1;
        } else {
            i10 = a.f2315a[requestStatus.ordinal()];
        }
        switch (i10) {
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
    public static final Protocol m3542f(ProxyRequestType proxyRequestType) {
        Intrinsics3.m34267g(proxyRequestType, "<this>");
        int i10 = a.f2317c[proxyRequestType.ordinal()];
        if (i10 == 1) {
            return Protocol.HTTP2;
        }
        if (i10 == 2) {
            return Protocol.TCP;
        }
        if (i10 == 3) {
            return Protocol.UDP;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: g */
    public static final ProxyRequestType m3543g(Protocol protocol) {
        Intrinsics3.m34267g(protocol, "<this>");
        switch (a.f2316b[protocol.ordinal()]) {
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
