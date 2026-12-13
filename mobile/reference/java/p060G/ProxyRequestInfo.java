package p060G;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.RequestStatus;
import java.net.InetSocketAddress;
import java.util.EnumSet;
import p308d3.ResourceType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.p, reason: use source file name and from toString */
/* JADX INFO: compiled from: ProxyRequestInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J²\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b3\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b?\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u00102\u001a\u0004\bC\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u00102\u001a\u0004\bE\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\bF\u0010+R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bM\u0010L\u001a\u0004\bK\u0010NR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b>\u0010;R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00109\u001a\u0004\bD\u0010;R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bO\u00109\u001a\u0004\bP\u0010;R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\bO\u0010;R\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bE\u0010L\u001a\u0004\bQ\u0010NR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bS\u0010NR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b?\u0010T\u001a\u0004\b8\u0010UR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\b<\u0010NR\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010A\u001a\u0004\bR\u0010BR\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\bG\u0010+R\u0016\u0010%\u001a\u0004\u0018\u00010$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010VR\u0011\u0010Z\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0013\u0010]\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, m34209d2 = {"LG/p;", "", "", "packageName", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "", "sessionId", "httpMethod", "requestUrl", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "referrerUrl", "redirectUrl", "", "thirdPartyRequest", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/ModifiedMetaReason;", "modifiedMetaReasons", "Lcom/adguard/corelibs/proxy/ModifiedContentReason;", "modifiedContentReasons", "creationTime", "elapsedTime", "sent", "received", "Ld3/a;", "resourceTypes", "Lcom/adguard/corelibs/proxy/RequestStatus;", "statuses", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "appliedRules", "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;", "appliedStealthModeOptions", "remoteAddress", "language", "LG/s;", "_tlsInfo", "<init>", "(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;)V", "a", "(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LG/s;)LG/p;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "m", "b", "Lcom/adguard/corelibs/network/Protocol;", "n", "()Lcom/adguard/corelibs/network/Protocol;", "c", "J", "v", "()J", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "e", "s", "f", "Ljava/net/InetSocketAddress;", "()Ljava/net/InetSocketAddress;", "g", "h", "q", "p", "j", "Z", "x", "()Z", "k", "Ljava/util/EnumSet;", "l", "()Ljava/util/EnumSet;", "o", "u", "t", "r", "w", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "()Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "LG/s;", "LG/q;", "z", "()LG/q;", "type", "y", "()LG/s;", "tlsInfo", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ProxyRequestInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Protocol protocol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long sessionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String httpMethod;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String requestUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final InetSocketAddress destinationAddress;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String domain;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String referrerUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String redirectUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean thirdPartyRequest;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final EnumSet<ModifiedMetaReason> modifiedMetaReasons;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final EnumSet<ModifiedContentReason> modifiedContentReasons;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final long creationTime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final long elapsedTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final long sent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final long received;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final EnumSet<ResourceType> resourceTypes;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final EnumSet<RequestStatus> statuses;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final RequestProcessedEvent.AppliedRules appliedRules;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final EnumSet<AppliedStealthmodeOptions> appliedStealthModeOptions;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final InetSocketAddress remoteAddress;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final String language;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final TlsInfo _tlsInfo;

    public ProxyRequestInfo() {
        this(null, null, 0L, null, null, null, null, null, null, false, null, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, 8388607, null);
    }

    /* JADX INFO: renamed from: a */
    public final ProxyRequestInfo m3623a(String packageName, Protocol protocol, long sessionId, String httpMethod, String requestUrl, InetSocketAddress destinationAddress, String domain, String referrerUrl, String redirectUrl, boolean thirdPartyRequest, EnumSet<ModifiedMetaReason> modifiedMetaReasons, EnumSet<ModifiedContentReason> modifiedContentReasons, long creationTime, long elapsedTime, long sent, long received, EnumSet<ResourceType> resourceTypes, EnumSet<RequestStatus> statuses, RequestProcessedEvent.AppliedRules appliedRules, EnumSet<AppliedStealthmodeOptions> appliedStealthModeOptions, InetSocketAddress remoteAddress, String language, TlsInfo _tlsInfo) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(protocol, "protocol");
        return new ProxyRequestInfo(packageName, protocol, sessionId, httpMethod, requestUrl, destinationAddress, domain, referrerUrl, redirectUrl, thirdPartyRequest, modifiedMetaReasons, modifiedContentReasons, creationTime, elapsedTime, sent, received, resourceTypes, statuses, appliedRules, appliedStealthModeOptions, remoteAddress, language, _tlsInfo);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RequestProcessedEvent.AppliedRules getAppliedRules() {
        return this.appliedRules;
    }

    /* JADX INFO: renamed from: d */
    public final EnumSet<AppliedStealthmodeOptions> m3625d() {
        return this.appliedStealthModeOptions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProxyRequestInfo)) {
            return false;
        }
        ProxyRequestInfo proxyRequestInfo = (ProxyRequestInfo) other;
        return Intrinsics3.m34262b(this.packageName, proxyRequestInfo.packageName) && this.protocol == proxyRequestInfo.protocol && this.sessionId == proxyRequestInfo.sessionId && Intrinsics3.m34262b(this.httpMethod, proxyRequestInfo.httpMethod) && Intrinsics3.m34262b(this.requestUrl, proxyRequestInfo.requestUrl) && Intrinsics3.m34262b(this.destinationAddress, proxyRequestInfo.destinationAddress) && Intrinsics3.m34262b(this.domain, proxyRequestInfo.domain) && Intrinsics3.m34262b(this.referrerUrl, proxyRequestInfo.referrerUrl) && Intrinsics3.m34262b(this.redirectUrl, proxyRequestInfo.redirectUrl) && this.thirdPartyRequest == proxyRequestInfo.thirdPartyRequest && Intrinsics3.m34262b(this.modifiedMetaReasons, proxyRequestInfo.modifiedMetaReasons) && Intrinsics3.m34262b(this.modifiedContentReasons, proxyRequestInfo.modifiedContentReasons) && this.creationTime == proxyRequestInfo.creationTime && this.elapsedTime == proxyRequestInfo.elapsedTime && this.sent == proxyRequestInfo.sent && this.received == proxyRequestInfo.received && Intrinsics3.m34262b(this.resourceTypes, proxyRequestInfo.resourceTypes) && Intrinsics3.m34262b(this.statuses, proxyRequestInfo.statuses) && Intrinsics3.m34262b(this.appliedRules, proxyRequestInfo.appliedRules) && Intrinsics3.m34262b(this.appliedStealthModeOptions, proxyRequestInfo.appliedStealthModeOptions) && Intrinsics3.m34262b(this.remoteAddress, proxyRequestInfo.remoteAddress) && Intrinsics3.m34262b(this.language, proxyRequestInfo.language) && Intrinsics3.m34262b(this._tlsInfo, proxyRequestInfo._tlsInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InetSocketAddress getDestinationAddress() {
        return this.destinationAddress;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getElapsedTime() {
        return this.elapsedTime;
    }

    public int hashCode() {
        int iHashCode = ((((this.packageName.hashCode() * 31) + this.protocol.hashCode()) * 31) + Long.hashCode(this.sessionId)) * 31;
        String str = this.httpMethod;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InetSocketAddress inetSocketAddress = this.destinationAddress;
        int iHashCode4 = (iHashCode3 + (inetSocketAddress == null ? 0 : inetSocketAddress.hashCode())) * 31;
        String str3 = this.domain;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.referrerUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.redirectUrl;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.thirdPartyRequest)) * 31;
        EnumSet<ModifiedMetaReason> enumSet = this.modifiedMetaReasons;
        int iHashCode8 = (iHashCode7 + (enumSet == null ? 0 : enumSet.hashCode())) * 31;
        EnumSet<ModifiedContentReason> enumSet2 = this.modifiedContentReasons;
        int iHashCode9 = (((((((((iHashCode8 + (enumSet2 == null ? 0 : enumSet2.hashCode())) * 31) + Long.hashCode(this.creationTime)) * 31) + Long.hashCode(this.elapsedTime)) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received)) * 31;
        EnumSet<ResourceType> enumSet3 = this.resourceTypes;
        int iHashCode10 = (iHashCode9 + (enumSet3 == null ? 0 : enumSet3.hashCode())) * 31;
        EnumSet<RequestStatus> enumSet4 = this.statuses;
        int iHashCode11 = (iHashCode10 + (enumSet4 == null ? 0 : enumSet4.hashCode())) * 31;
        RequestProcessedEvent.AppliedRules appliedRules = this.appliedRules;
        int iHashCode12 = (iHashCode11 + (appliedRules == null ? 0 : appliedRules.hashCode())) * 31;
        EnumSet<AppliedStealthmodeOptions> enumSet5 = this.appliedStealthModeOptions;
        int iHashCode13 = (iHashCode12 + (enumSet5 == null ? 0 : enumSet5.hashCode())) * 31;
        InetSocketAddress inetSocketAddress2 = this.remoteAddress;
        int iHashCode14 = (iHashCode13 + (inetSocketAddress2 == null ? 0 : inetSocketAddress2.hashCode())) * 31;
        String str6 = this.language;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        TlsInfo tlsInfo = this._tlsInfo;
        return iHashCode15 + (tlsInfo != null ? tlsInfo.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: k */
    public final EnumSet<ModifiedContentReason> m3632k() {
        return this.modifiedContentReasons;
    }

    /* JADX INFO: renamed from: l */
    public final EnumSet<ModifiedMetaReason> m3633l() {
        return this.modifiedMetaReasons;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Protocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getReceived() {
        return this.received;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getReferrerUrl() {
        return this.referrerUrl;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final InetSocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getRequestUrl() {
        return this.requestUrl;
    }

    /* JADX INFO: renamed from: t */
    public final EnumSet<ResourceType> m3641t() {
        return this.resourceTypes;
    }

    public String toString() {
        return "ProxyRequestInfo(packageName=" + this.packageName + ", protocol=" + this.protocol + ", sessionId=" + this.sessionId + ", httpMethod=" + this.httpMethod + ", requestUrl=" + this.requestUrl + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", referrerUrl=" + this.referrerUrl + ", redirectUrl=" + this.redirectUrl + ", thirdPartyRequest=" + this.thirdPartyRequest + ", modifiedMetaReasons=" + this.modifiedMetaReasons + ", modifiedContentReasons=" + this.modifiedContentReasons + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", sent=" + this.sent + ", received=" + this.received + ", resourceTypes=" + this.resourceTypes + ", statuses=" + this.statuses + ", appliedRules=" + this.appliedRules + ", appliedStealthModeOptions=" + this.appliedStealthModeOptions + ", remoteAddress=" + this.remoteAddress + ", language=" + this.language + ", _tlsInfo=" + this._tlsInfo + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getSent() {
        return this.sent;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: w */
    public final EnumSet<RequestStatus> m3644w() {
        return this.statuses;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getThirdPartyRequest() {
        return this.thirdPartyRequest;
    }

    /* JADX INFO: renamed from: y */
    public final TlsInfo m3646y() {
        return TlsInfo2.m3659a(this._tlsInfo);
    }

    /* JADX INFO: renamed from: z */
    public final ProxyRequestType m3647z() {
        return FilteringLogEventMapping.m3543g(this.protocol);
    }

    public ProxyRequestInfo(String packageName, Protocol protocol, long j10, String str, String str2, InetSocketAddress inetSocketAddress, String str3, String str4, String str5, boolean z9, EnumSet<ModifiedMetaReason> enumSet, EnumSet<ModifiedContentReason> enumSet2, long j11, long j12, long j13, long j14, EnumSet<ResourceType> enumSet3, EnumSet<RequestStatus> enumSet4, RequestProcessedEvent.AppliedRules appliedRules, EnumSet<AppliedStealthmodeOptions> enumSet5, InetSocketAddress inetSocketAddress2, String str6, TlsInfo tlsInfo) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(protocol, "protocol");
        this.packageName = packageName;
        this.protocol = protocol;
        this.sessionId = j10;
        this.httpMethod = str;
        this.requestUrl = str2;
        this.destinationAddress = inetSocketAddress;
        this.domain = str3;
        this.referrerUrl = str4;
        this.redirectUrl = str5;
        this.thirdPartyRequest = z9;
        this.modifiedMetaReasons = enumSet;
        this.modifiedContentReasons = enumSet2;
        this.creationTime = j11;
        this.elapsedTime = j12;
        this.sent = j13;
        this.received = j14;
        this.resourceTypes = enumSet3;
        this.statuses = enumSet4;
        this.appliedRules = appliedRules;
        this.appliedStealthModeOptions = enumSet5;
        this.remoteAddress = inetSocketAddress2;
        this.language = str6;
        this._tlsInfo = tlsInfo;
    }

    public /* synthetic */ ProxyRequestInfo(String str, Protocol protocol, long j10, String str2, String str3, InetSocketAddress inetSocketAddress, String str4, String str5, String str6, boolean z9, EnumSet enumSet, EnumSet enumSet2, long j11, long j12, long j13, long j14, EnumSet enumSet3, EnumSet enumSet4, RequestProcessedEvent.AppliedRules appliedRules, EnumSet enumSet5, InetSocketAddress inetSocketAddress2, String str7, TlsInfo tlsInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? Protocol.UDP : protocol, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : inetSocketAddress, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? false : z9, (i10 & 1024) != 0 ? null : enumSet, (i10 & 2048) != 0 ? null : enumSet2, (i10 & 4096) != 0 ? 0L : j11, (i10 & 8192) != 0 ? 0L : j12, (i10 & 16384) != 0 ? 0L : j13, (32768 & i10) != 0 ? 0L : j14, (65536 & i10) != 0 ? null : enumSet3, (i10 & 131072) != 0 ? null : enumSet4, (i10 & 262144) != 0 ? null : appliedRules, (i10 & 524288) != 0 ? null : enumSet5, (i10 & 1048576) != 0 ? null : inetSocketAddress2, (i10 & 2097152) != 0 ? null : str7, (i10 & 4194304) == 0 ? tlsInfo : null);
    }
}
