package p036E;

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
import p332i2.ResourceType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: ProxyRequestInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u00101\u001a\u0004\b>\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b;\u0010AR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b=\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\bC\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\bE\u0010)R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b2\u0010J\u001a\u0004\bF\u0010KR\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u0010J\u001a\u0004\bD\u0010KR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bL\u00108\u001a\u0004\b7\u0010:R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bE\u00108\u001a\u0004\b?\u0010:R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u00108\u001a\u0004\bM\u0010:R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bN\u00108\u001a\u0004\bL\u0010:R\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b>\u0010J\u001a\u0004\bO\u0010KR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010KR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bM\u0010Q\u001a\u0004\b0\u0010RR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b9\u0010J\u001a\u0004\b3\u0010KR\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010@\u001a\u0004\bN\u0010AR\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u00101\u001a\u0004\bB\u0010)R\u0016\u0010%\u001a\u0004\u0018\u00010$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0011\u0010X\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0013\u0010Z\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\bS\u0010Y¨\u0006["}, m19802d2 = {"LE/n;", "", "", "packageName", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "", "sessionId", "httpMethod", "requestUrl", "Ljava/net/InetSocketAddress;", "destinationAddress", "domain", "referrerUrl", "redirectUrl", "", "thirdPartyRequest", "Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/ModifiedMetaReason;", "modifiedMetaReasons", "Lcom/adguard/corelibs/proxy/ModifiedContentReason;", "modifiedContentReasons", "creationTime", "elapsedTime", "sent", "received", "Li2/a;", "resourceTypes", "Lcom/adguard/corelibs/proxy/RequestStatus;", "statuses", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "appliedRules", "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;", "appliedStealthModeOptions", "remoteAddress", "language", "LE/p;", "_tlsInfo", "<init>", "(Ljava/lang/String;Lcom/adguard/corelibs/network/Protocol;JLjava/lang/String;Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/EnumSet;Ljava/util/EnumSet;JJJJLjava/util/EnumSet;Ljava/util/EnumSet;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/util/EnumSet;Ljava/net/InetSocketAddress;Ljava/lang/String;LE/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "k", "b", "Lcom/adguard/corelibs/network/Protocol;", "l", "()Lcom/adguard/corelibs/network/Protocol;", "c", "J", "t", "()J", DateTokenConverter.CONVERTER_KEY, "g", "e", "q", "f", "Ljava/net/InetSocketAddress;", "()Ljava/net/InetSocketAddress;", "h", "o", IntegerTokenConverter.CONVERTER_KEY, "n", "j", "Z", "v", "()Z", "Ljava/util/EnumSet;", "()Ljava/util/EnumSet;", "m", "s", "p", "r", "u", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "()Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "w", "LE/p;", "LE/o;", "x", "()LE/o;", "type", "()LE/p;", "tlsInfo", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RequestProcessedEvent.AppliedRules getAppliedRules() {
        return this.appliedRules;
    }

    /* JADX INFO: renamed from: b */
    public final EnumSet<AppliedStealthmodeOptions> m1075b() {
        return this.appliedStealthModeOptions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InetSocketAddress getDestinationAddress() {
        return this.destinationAddress;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProxyRequestInfo)) {
            return false;
        }
        ProxyRequestInfo proxyRequestInfo = (ProxyRequestInfo) other;
        return Intrinsics.m19854a(this.packageName, proxyRequestInfo.packageName) && this.protocol == proxyRequestInfo.protocol && this.sessionId == proxyRequestInfo.sessionId && Intrinsics.m19854a(this.httpMethod, proxyRequestInfo.httpMethod) && Intrinsics.m19854a(this.requestUrl, proxyRequestInfo.requestUrl) && Intrinsics.m19854a(this.destinationAddress, proxyRequestInfo.destinationAddress) && Intrinsics.m19854a(this.domain, proxyRequestInfo.domain) && Intrinsics.m19854a(this.referrerUrl, proxyRequestInfo.referrerUrl) && Intrinsics.m19854a(this.redirectUrl, proxyRequestInfo.redirectUrl) && this.thirdPartyRequest == proxyRequestInfo.thirdPartyRequest && Intrinsics.m19854a(this.modifiedMetaReasons, proxyRequestInfo.modifiedMetaReasons) && Intrinsics.m19854a(this.modifiedContentReasons, proxyRequestInfo.modifiedContentReasons) && this.creationTime == proxyRequestInfo.creationTime && this.elapsedTime == proxyRequestInfo.elapsedTime && this.sent == proxyRequestInfo.sent && this.received == proxyRequestInfo.received && Intrinsics.m19854a(this.resourceTypes, proxyRequestInfo.resourceTypes) && Intrinsics.m19854a(this.statuses, proxyRequestInfo.statuses) && Intrinsics.m19854a(this.appliedRules, proxyRequestInfo.appliedRules) && Intrinsics.m19854a(this.appliedStealthModeOptions, proxyRequestInfo.appliedStealthModeOptions) && Intrinsics.m19854a(this.remoteAddress, proxyRequestInfo.remoteAddress) && Intrinsics.m19854a(this.language, proxyRequestInfo.language) && Intrinsics.m19854a(this._tlsInfo, proxyRequestInfo._tlsInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getElapsedTime() {
        return this.elapsedTime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLanguage() {
        return this.language;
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

    /* JADX INFO: renamed from: i */
    public final EnumSet<ModifiedContentReason> m1082i() {
        return this.modifiedContentReasons;
    }

    /* JADX INFO: renamed from: j */
    public final EnumSet<ModifiedMetaReason> m1083j() {
        return this.modifiedMetaReasons;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Protocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getReceived() {
        return this.received;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getReferrerUrl() {
        return this.referrerUrl;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final InetSocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getRequestUrl() {
        return this.requestUrl;
    }

    /* JADX INFO: renamed from: r */
    public final EnumSet<ResourceType> m1091r() {
        return this.resourceTypes;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getSent() {
        return this.sent;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    public String toString() {
        return "ProxyRequestInfo(packageName=" + this.packageName + ", protocol=" + this.protocol + ", sessionId=" + this.sessionId + ", httpMethod=" + this.httpMethod + ", requestUrl=" + this.requestUrl + ", destinationAddress=" + this.destinationAddress + ", domain=" + this.domain + ", referrerUrl=" + this.referrerUrl + ", redirectUrl=" + this.redirectUrl + ", thirdPartyRequest=" + this.thirdPartyRequest + ", modifiedMetaReasons=" + this.modifiedMetaReasons + ", modifiedContentReasons=" + this.modifiedContentReasons + ", creationTime=" + this.creationTime + ", elapsedTime=" + this.elapsedTime + ", sent=" + this.sent + ", received=" + this.received + ", resourceTypes=" + this.resourceTypes + ", statuses=" + this.statuses + ", appliedRules=" + this.appliedRules + ", appliedStealthModeOptions=" + this.appliedStealthModeOptions + ", remoteAddress=" + this.remoteAddress + ", language=" + this.language + ", _tlsInfo=" + this._tlsInfo + ")";
    }

    /* JADX INFO: renamed from: u */
    public final EnumSet<RequestStatus> m1094u() {
        return this.statuses;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getThirdPartyRequest() {
        return this.thirdPartyRequest;
    }

    /* JADX INFO: renamed from: w */
    public final TlsInfo m1096w() {
        return TlsInfo2.m1106a(this._tlsInfo);
    }

    /* JADX INFO: renamed from: x */
    public final ProxyRequestType m1097x() {
        return FilteringLogEventMapping.m1033g(this.protocol);
    }

    public ProxyRequestInfo(String packageName, Protocol protocol, long j9, String str, String str2, InetSocketAddress inetSocketAddress, String str3, String str4, String str5, boolean z9, EnumSet<ModifiedMetaReason> enumSet, EnumSet<ModifiedContentReason> enumSet2, long j10, long j11, long j12, long j13, EnumSet<ResourceType> enumSet3, EnumSet<RequestStatus> enumSet4, RequestProcessedEvent.AppliedRules appliedRules, EnumSet<AppliedStealthmodeOptions> enumSet5, InetSocketAddress inetSocketAddress2, String str6, TlsInfo tlsInfo) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(protocol, "protocol");
        this.packageName = packageName;
        this.protocol = protocol;
        this.sessionId = j9;
        this.httpMethod = str;
        this.requestUrl = str2;
        this.destinationAddress = inetSocketAddress;
        this.domain = str3;
        this.referrerUrl = str4;
        this.redirectUrl = str5;
        this.thirdPartyRequest = z9;
        this.modifiedMetaReasons = enumSet;
        this.modifiedContentReasons = enumSet2;
        this.creationTime = j10;
        this.elapsedTime = j11;
        this.sent = j12;
        this.received = j13;
        this.resourceTypes = enumSet3;
        this.statuses = enumSet4;
        this.appliedRules = appliedRules;
        this.appliedStealthModeOptions = enumSet5;
        this.remoteAddress = inetSocketAddress2;
        this.language = str6;
        this._tlsInfo = tlsInfo;
    }

    public /* synthetic */ ProxyRequestInfo(String str, Protocol protocol, long j9, String str2, String str3, InetSocketAddress inetSocketAddress, String str4, String str5, String str6, boolean z9, EnumSet enumSet, EnumSet enumSet2, long j10, long j11, long j12, long j13, EnumSet enumSet3, EnumSet enumSet4, RequestProcessedEvent.AppliedRules appliedRules, EnumSet enumSet5, InetSocketAddress inetSocketAddress2, String str7, TlsInfo tlsInfo, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? Protocol.UDP : protocol, (i9 & 4) != 0 ? 0L : j9, (i9 & 8) != 0 ? null : str2, (i9 & 16) != 0 ? null : str3, (i9 & 32) != 0 ? null : inetSocketAddress, (i9 & 64) != 0 ? null : str4, (i9 & 128) != 0 ? null : str5, (i9 & 256) != 0 ? null : str6, (i9 & 512) != 0 ? false : z9, (i9 & 1024) != 0 ? null : enumSet, (i9 & 2048) != 0 ? null : enumSet2, (i9 & 4096) != 0 ? 0L : j10, (i9 & 8192) != 0 ? 0L : j11, (i9 & 16384) != 0 ? 0L : j12, (32768 & i9) != 0 ? 0L : j13, (65536 & i9) != 0 ? null : enumSet3, (i9 & 131072) != 0 ? null : enumSet4, (i9 & 262144) != 0 ? null : appliedRules, (i9 & 524288) != 0 ? null : enumSet5, (i9 & 1048576) != 0 ? null : inetSocketAddress2, (i9 & 2097152) != 0 ? null : str7, (i9 & 4194304) == 0 ? tlsInfo : null);
    }
}
