package p030D;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.FilteringQuality;
import java.util.List;
import p438p1.FilterWithMeta;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D.h, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsFromLink.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b0\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010$\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b#\u0010 R$\u0010'\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00103\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u00107\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001c\u001a\u0004\b5\u0010\u001e\"\u0004\b6\u0010 R$\u0010>\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b4\u0010;\"\u0004\b<\u0010=R$\u0010B\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001c\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010 R$\u0010D\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010:\u001a\u0004\b)\u0010;\"\u0004\bC\u0010=R$\u0010G\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001c\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010 R$\u0010I\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\b0\u0010;\"\u0004\bH\u0010=R$\u0010K\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\u001c\u001a\u0004\b\u0006\u0010\u001e\"\u0004\bJ\u0010 R$\u0010N\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001c\u001a\u0004\b\u000e\u0010\u001e\"\u0004\bM\u0010 R$\u0010P\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e\"\u0004\bO\u0010 R$\u0010S\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u001c\u001a\u0004\b?\u0010\u001e\"\u0004\bR\u0010 R$\u0010V\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001c\u001a\u0004\b9\u0010\u001e\"\u0004\bU\u0010 R$\u0010Y\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010\u001c\u001a\u0004\bT\u0010\u001e\"\u0004\bX\u0010 R$\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u001c\u001a\u0004\bQ\u0010\u001e\"\u0004\b[\u0010 R$\u0010_\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010\u001c\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010 R$\u0010a\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\bL\u0010\u001e\"\u0004\b`\u0010 R$\u0010c\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\bb\u0010 R$\u0010e\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001c\u001a\u0004\bZ\u0010\u001e\"\u0004\bd\u0010 R$\u0010g\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u001c\u001a\u0004\bW\u0010\u001e\"\u0004\bf\u0010 ¨\u0006h"}, m34209d2 = {"LD/h;", "", "<init>", "()V", "", "LD/a;", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "E", "(Ljava/util/List;)V", "customFilters", "Lp1/d;", "b", "l", "L", "filters", "Lcom/adguard/android/storage/FilteringQuality;", "c", "Lcom/adguard/android/storage/FilteringQuality;", "getFilteringQuality", "()Lcom/adguard/android/storage/FilteringQuality;", "K", "(Lcom/adguard/android/storage/FilteringQuality;)V", "filteringQuality", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "x", "()Ljava/lang/Boolean;", "X", "(Ljava/lang/Boolean;)V", "stripUrl", "e", "B", "blockTrackers", "w", "W", "stealthModeEnabled", "", "g", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "M", "(Ljava/lang/Integer;)V", "firstPartyCookieValue", "h", "y", "Y", "thirdPartyCookieValue", IntegerTokenConverter.CONVERTER_KEY, "q", "Q", "hideUserAgent", "", "j", "Ljava/lang/String;", "()Ljava/lang/String;", "H", "(Ljava/lang/String;)V", "customUserAgent", "k", "n", "N", "hideIpAddress", "F", "customIpAddress", "o", "O", "hideRefererFromThirdParties", "G", "customReferer", "z", "blockLocation", "p", "A", "blockPushApi", "C", "blockWebRtc", "r", "J", "disableThirdPartyRequestsAuthorization", "s", "I", "disableCacheForThirdPartyRequests", "t", "S", "removeXClientDataHeader", "u", "R", "protectFromDpi", "v", "V", "sendDoNotTrackSignals", "P", "hideSearchQuery", "D", "browsingSecurityEnabled", "U", "selfDestructingThirdPartyCookie", "T", "selfDestructingFirstPartyCookie", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringSettingsFromLink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public List<FilterInfo> customFilters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<? extends FilterWithMeta> filters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FilteringQuality filteringQuality;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean stripUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean blockTrackers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean stealthModeEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer firstPartyCookieValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Integer thirdPartyCookieValue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean hideUserAgent;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String customUserAgent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Boolean hideIpAddress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String customIpAddress;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean hideRefererFromThirdParties;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String customReferer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Boolean blockLocation;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Boolean blockPushApi;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean blockWebRtc;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Boolean disableThirdPartyRequestsAuthorization;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean disableCacheForThirdPartyRequests;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean removeXClientDataHeader;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean protectFromDpi;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Boolean sendDoNotTrackSignals;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean hideSearchQuery;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Boolean browsingSecurityEnabled;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Boolean selfDestructingThirdPartyCookie;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Boolean selfDestructingFirstPartyCookie;

    /* JADX INFO: renamed from: A */
    public final void m1527A(Boolean bool) {
        this.blockPushApi = bool;
    }

    /* JADX INFO: renamed from: B */
    public final void m1528B(Boolean bool) {
        this.blockTrackers = bool;
    }

    /* JADX INFO: renamed from: C */
    public final void m1529C(Boolean bool) {
        this.blockWebRtc = bool;
    }

    /* JADX INFO: renamed from: D */
    public final void m1530D(Boolean bool) {
        this.browsingSecurityEnabled = bool;
    }

    /* JADX INFO: renamed from: E */
    public final void m1531E(List<FilterInfo> list) {
        this.customFilters = list;
    }

    /* JADX INFO: renamed from: F */
    public final void m1532F(String str) {
        this.customIpAddress = str;
    }

    /* JADX INFO: renamed from: G */
    public final void m1533G(String str) {
        this.customReferer = str;
    }

    /* JADX INFO: renamed from: H */
    public final void m1534H(String str) {
        this.customUserAgent = str;
    }

    /* JADX INFO: renamed from: I */
    public final void m1535I(Boolean bool) {
        this.disableCacheForThirdPartyRequests = bool;
    }

    /* JADX INFO: renamed from: J */
    public final void m1536J(Boolean bool) {
        this.disableThirdPartyRequestsAuthorization = bool;
    }

    /* JADX INFO: renamed from: K */
    public final void m1537K(FilteringQuality filteringQuality) {
        this.filteringQuality = filteringQuality;
    }

    /* JADX INFO: renamed from: L */
    public final void m1538L(List<? extends FilterWithMeta> list) {
        this.filters = list;
    }

    /* JADX INFO: renamed from: M */
    public final void m1539M(Integer num) {
        this.firstPartyCookieValue = num;
    }

    /* JADX INFO: renamed from: N */
    public final void m1540N(Boolean bool) {
        this.hideIpAddress = bool;
    }

    /* JADX INFO: renamed from: O */
    public final void m1541O(Boolean bool) {
        this.hideRefererFromThirdParties = bool;
    }

    /* JADX INFO: renamed from: P */
    public final void m1542P(Boolean bool) {
        this.hideSearchQuery = bool;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1543Q(Boolean bool) {
        this.hideUserAgent = bool;
    }

    /* JADX INFO: renamed from: R */
    public final void m1544R(Boolean bool) {
        this.protectFromDpi = bool;
    }

    /* JADX INFO: renamed from: S */
    public final void m1545S(Boolean bool) {
        this.removeXClientDataHeader = bool;
    }

    /* JADX INFO: renamed from: T */
    public final void m1546T(Boolean bool) {
        this.selfDestructingFirstPartyCookie = bool;
    }

    /* JADX INFO: renamed from: U */
    public final void m1547U(Boolean bool) {
        this.selfDestructingThirdPartyCookie = bool;
    }

    /* JADX INFO: renamed from: V */
    public final void m1548V(Boolean bool) {
        this.sendDoNotTrackSignals = bool;
    }

    /* JADX INFO: renamed from: W */
    public final void m1549W(Boolean bool) {
        this.stealthModeEnabled = bool;
    }

    /* JADX INFO: renamed from: X */
    public final void m1550X(Boolean bool) {
        this.stripUrl = bool;
    }

    /* JADX INFO: renamed from: Y */
    public final void m1551Y(Integer num) {
        this.thirdPartyCookieValue = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBlockLocation() {
        return this.blockLocation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getBlockPushApi() {
        return this.blockPushApi;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getBlockTrackers() {
        return this.blockTrackers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getBlockWebRtc() {
        return this.blockWebRtc;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getBrowsingSecurityEnabled() {
        return this.browsingSecurityEnabled;
    }

    /* JADX INFO: renamed from: f */
    public final List<FilterInfo> m1557f() {
        return this.customFilters;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCustomIpAddress() {
        return this.customIpAddress;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getCustomReferer() {
        return this.customReferer;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getDisableCacheForThirdPartyRequests() {
        return this.disableCacheForThirdPartyRequests;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getDisableThirdPartyRequestsAuthorization() {
        return this.disableThirdPartyRequestsAuthorization;
    }

    /* JADX INFO: renamed from: l */
    public final List<FilterWithMeta> m1563l() {
        return this.filters;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getFirstPartyCookieValue() {
        return this.firstPartyCookieValue;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getHideIpAddress() {
        return this.hideIpAddress;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getHideRefererFromThirdParties() {
        return this.hideRefererFromThirdParties;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getHideSearchQuery() {
        return this.hideSearchQuery;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getHideUserAgent() {
        return this.hideUserAgent;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Boolean getProtectFromDpi() {
        return this.protectFromDpi;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getRemoveXClientDataHeader() {
        return this.removeXClientDataHeader;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getSelfDestructingFirstPartyCookie() {
        return this.selfDestructingFirstPartyCookie;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Boolean getSelfDestructingThirdPartyCookie() {
        return this.selfDestructingThirdPartyCookie;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Boolean getSendDoNotTrackSignals() {
        return this.sendDoNotTrackSignals;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Boolean getStealthModeEnabled() {
        return this.stealthModeEnabled;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Boolean getStripUrl() {
        return this.stripUrl;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Integer getThirdPartyCookieValue() {
        return this.thirdPartyCookieValue;
    }

    /* JADX INFO: renamed from: z */
    public final void m1577z(Boolean bool) {
        this.blockLocation = bool;
    }
}
