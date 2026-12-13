package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.storage.FilteringQuality;
import p323h3.DecodedValue;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.s, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR.\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR.\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR.\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0014\u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R.\u0010+\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR.\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010\u000b\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010\u000fR.\u00107\u001a\u0004\u0018\u0001002\b\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010:\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b9\u0010\u000fR.\u0010=\u001a\u0004\u0018\u0001002\b\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u00102\u001a\u0004\b$\u00104\"\u0004\b<\u00106R.\u0010@\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000b\u001a\u0004\b>\u0010\r\"\u0004\b?\u0010\u000fR.\u0010G\u001a\u0004\u0018\u00010A2\b\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010J\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010\u000b\u001a\u0004\b\u0006\u0010\r\"\u0004\bI\u0010\u000fR.\u0010N\u001a\u0004\u0018\u00010A2\b\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010B\u001a\u0004\bL\u0010D\"\u0004\bM\u0010FR.\u0010Q\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\bO\u0010\r\"\u0004\bP\u0010\u000fR.\u0010S\u001a\u0004\u0018\u00010A2\b\u0010\t\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010B\u001a\u0004\b8\u0010D\"\u0004\bR\u0010FR.\u0010V\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u000b\u001a\u0004\bT\u0010\r\"\u0004\bU\u0010\u000fR.\u0010Z\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010\u000b\u001a\u0004\bX\u0010\r\"\u0004\bY\u0010\u000fR.\u0010\\\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b[\u0010\u000fR.\u0010_\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010\u000b\u001a\u0004\b1\u0010\r\"\u0004\b^\u0010\u000fR.\u0010c\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b`\u0010\u000b\u001a\u0004\ba\u0010\r\"\u0004\bb\u0010\u000fR.\u0010g\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010\u000b\u001a\u0004\be\u0010\r\"\u0004\bf\u0010\u000fR.\u0010i\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010\u000b\u001a\u0004\bW\u0010\r\"\u0004\bh\u0010\u000fR.\u0010l\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010\u000b\u001a\u0004\bK\u0010\r\"\u0004\bk\u0010\u000fR.\u0010o\u001a\u0004\u0018\u0001002\b\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u00102\u001a\u0004\bH\u00104\"\u0004\bn\u00106R.\u0010r\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010\u000b\u001a\u0004\b,\u0010\r\"\u0004\bq\u0010\u000fR.\u0010t\u001a\u0004\u0018\u0001002\b\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bX\u00102\u001a\u0004\bd\u00104\"\u0004\bs\u00106R.\u0010v\u001a\u0004\u0018\u0001002\b\u0010\t\u001a\u0004\u0018\u0001008V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bL\u00102\u001a\u0004\b`\u00104\"\u0004\bu\u00106R.\u0010y\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010\u000b\u001a\u0004\b;\u0010\r\"\u0004\bx\u0010\u000fR.\u0010|\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010\u000b\u001a\u0004\bz\u0010\r\"\u0004\b{\u0010\u000fR.\u0010~\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010\u000b\u001a\u0004\bm\u0010\r\"\u0004\b}\u0010\u000fR/\u0010\u0080\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u007f\u0010\u000fR/\u0010\u0081\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\bw\u0010\r\"\u0004\bj\u0010\u000fR.\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\t\u001a\u0005\u0018\u00010\u0082\u00018V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b]\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R$\u0010\u0089\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u0002000\u0087\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bp\u0010\u0088\u0001¨\u0006\u008a\u0001"}, m19802d2 = {"Lt1/s;", "Lt1/r;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Boolean;", "u", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "adBlockingEnabled", "c", "setAnnoyancesBlockingEnabled", "annoyancesBlockingEnabled", DateTokenConverter.CONVERTER_KEY, "m0", "I", "browsingSecurityEnabled", "e", "q", "setLanguageSpecificAdBlockingEnabled", "languageSpecificAdBlockingEnabled", "", "f", "Ljava/lang/Long;", "g0", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "browsingSecurityRecommendedUpdateTime", "Lcom/adguard/android/storage/FilteringQuality;", "g", "Lcom/adguard/android/storage/FilteringQuality;", "m", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "b0", "s", "stealthModeEnabled", IntegerTokenConverter.CONVERTER_KEY, "n", "setSelfDestructingFirstPartyCookie", "selfDestructingFirstPartyCookie", "", "j", "Ljava/lang/Integer;", "r", "()Ljava/lang/Integer;", "setFirstPartyCookieValue", "(Ljava/lang/Integer;)V", "firstPartyCookieValue", "k", "setSelfDestructingThirdPartyCookie", "selfDestructingThirdPartyCookie", "l", "setThirdPartyCookieValue", "thirdPartyCookieValue", "H", "setHideUserAgent", "hideUserAgent", "", "Ljava/lang/String;", "J", "()Ljava/lang/String;", "setCustomUserAgent", "(Ljava/lang/String;)V", "customUserAgent", "o", "setHideIpAddress", "hideIpAddress", "p", "D", "setCustomIpAddress", "customIpAddress", "K", "setHideRefererFromThirdParties", "hideRefererFromThirdParties", "setCustomReferer", "customReferer", "y", "setBlockLocation", "blockLocation", "t", "C", "setBlockPushApi", "blockPushApi", "setBlockWebRtc", "blockWebRtc", "v", "setDisableThirdPartyRequestsAuthorization", "disableThirdPartyRequestsAuthorization", "w", "L", "setDisableCacheForThirdPartyRequests", "disableCacheForThirdPartyRequests", "x", "F", "setRemoveXClientDataHeader", "removeXClientDataHeader", "setProtectFromDpi", "protectFromDpi", "z", "setHttpSplitFragmentEnabled", "httpSplitFragmentEnabled", "A", "setHttpSplitFragmentSize", "httpSplitFragmentSize", "B", "setClientHelloSplitFragmentEnabled", "clientHelloSplitFragmentEnabled", "setClientHelloSplitFragmentSize", "clientHelloSplitFragmentSize", "setSplitDelayMs", "splitDelayMs", "E", "setHttpSpaceJuggling", "httpSpaceJuggling", "G", "setIncreaseFirstPacketSize", "increaseFirstPacketSize", "setSendDoNotTrackSignals", "sendDoNotTrackSignals", "setHideSearchQuery", "hideSearchQuery", "writeHar", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "setClientHelloSplitStrategy", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "clientHelloSplitStrategy", "Lh3/a;", "()Lh3/a;", "storedClientHelloSplitStrategy", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringSettingsStorageImpl implements FilteringSettingsStorage {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Integer httpSplitFragmentSize;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Boolean clientHelloSplitFragmentEnabled;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Integer clientHelloSplitFragmentSize;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Integer splitDelayMs;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Boolean httpSpaceJuggling;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Boolean increaseFirstPacketSize;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Boolean sendDoNotTrackSignals;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public Boolean hideSearchQuery;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Boolean writeHar;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean adBlockingEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Boolean annoyancesBlockingEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean browsingSecurityEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean languageSpecificAdBlockingEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Long browsingSecurityRecommendedUpdateTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FilteringQuality filteringQuality;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean stealthModeEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean selfDestructingFirstPartyCookie;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Integer firstPartyCookieValue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Boolean selfDestructingThirdPartyCookie;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Integer thirdPartyCookieValue;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean hideUserAgent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String customUserAgent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Boolean hideIpAddress;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String customIpAddress;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean hideRefererFromThirdParties;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public String customReferer;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean blockLocation;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean blockPushApi;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean blockWebRtc;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Boolean disableThirdPartyRequestsAuthorization;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean disableCacheForThirdPartyRequests;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Boolean removeXClientDataHeader;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Boolean protectFromDpi;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Boolean httpSplitFragmentEnabled;

    public FilteringSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.filteringQuality = FilteringQuality.Full;
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: A */
    public Boolean mo24561A() {
        return this.prefsAdapter.mo18780a(StorageKey2.SendDoNotTrackSignals, this.sendDoNotTrackSignals);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: B */
    public DecodedValue<ClientHelloSplitStrategy, Integer> mo24562B() {
        return this.prefsAdapter.mo18790k(StorageKey2.ClientHelloSplitStrategy, ClientHelloSplitStrategy.INSTANCE);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: C */
    public Boolean mo24563C() {
        return this.prefsAdapter.mo18780a(StorageKey2.BlockPushApi, this.blockPushApi);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: D */
    public String mo24564D() {
        return this.prefsAdapter.mo18782c(StorageKey2.CustomIpAddress, this.customIpAddress);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: E */
    public Boolean mo24565E() {
        return this.prefsAdapter.mo18780a(StorageKey2.WriteHAR, this.writeHar);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: F */
    public Boolean mo24566F() {
        return this.prefsAdapter.mo18780a(StorageKey2.RemoveXClientDataHeader, this.removeXClientDataHeader);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: G */
    public Boolean mo24567G() {
        return this.prefsAdapter.mo18780a(StorageKey2.IncreaseFirstPacketSize, this.increaseFirstPacketSize);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: H */
    public Boolean mo24568H() {
        return this.prefsAdapter.mo18780a(StorageKey2.HideUserAgent, this.hideUserAgent);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: I */
    public void mo24569I(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.BrowsingSecurityEnabled, bool);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: J */
    public String mo24570J() {
        return this.prefsAdapter.mo18782c(StorageKey2.CustomUserAgent, this.customUserAgent);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: K */
    public Boolean mo24571K() {
        return this.prefsAdapter.mo18780a(StorageKey2.HideRefererFromThirdParties, this.hideRefererFromThirdParties);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: L */
    public Boolean mo24572L() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisableCacheForThirdPartyRequests, this.disableCacheForThirdPartyRequests);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24573a() {
        return this.prefsAdapter.mo18780a(StorageKey2.HideIpAddress, this.hideIpAddress);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo24574b() {
        return this.prefsAdapter.mo18780a(StorageKey2.HideSearchQuery, this.hideSearchQuery);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: b0 */
    public Boolean mo24575b0() {
        return this.prefsAdapter.mo18780a(StorageKey2.StealthModeEnabled, this.stealthModeEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo24576c() {
        return this.prefsAdapter.mo18780a(StorageKey2.AnnoyancesEnabled, this.annoyancesBlockingEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo24577d(Long l9) {
        this.prefsAdapter.mo18786g(StorageKey2.BrowsingSecurityRecommendedUpdateTime, l9);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: e */
    public Boolean mo24578e() {
        return this.prefsAdapter.mo18780a(StorageKey2.BlockWebRtc, this.blockWebRtc);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: f */
    public Boolean mo24579f() {
        return this.prefsAdapter.mo18780a(StorageKey2.SelfDestructingThirdPartyCookie, this.selfDestructingThirdPartyCookie);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: g */
    public Integer mo24580g() {
        return this.prefsAdapter.mo18795p(StorageKey2.ThirdPartyCookieValue, this.thirdPartyCookieValue);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: g0 */
    public Long mo24581g0() {
        return this.prefsAdapter.mo18784e(StorageKey2.BrowsingSecurityRecommendedUpdateTime, this.browsingSecurityRecommendedUpdateTime);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo24582h(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.AdBlockingEnabled, bool);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: i */
    public Boolean mo24583i() {
        return this.prefsAdapter.mo18780a(StorageKey2.ClientHelloSplitFragmentEnabled, this.clientHelloSplitFragmentEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: j */
    public Boolean mo24584j() {
        return this.prefsAdapter.mo18780a(StorageKey2.DisableThirdPartyRequestsAuthorization, this.disableThirdPartyRequestsAuthorization);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: k */
    public String mo24585k() {
        return this.prefsAdapter.mo18782c(StorageKey2.CustomReferer, this.customReferer);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: l */
    public Boolean mo24586l() {
        return this.prefsAdapter.mo18780a(StorageKey2.HttpSpaceJuggling, this.httpSpaceJuggling);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: m, reason: from getter */
    public FilteringQuality getFilteringQuality() {
        return this.filteringQuality;
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: m0 */
    public Boolean mo24588m0() {
        return this.prefsAdapter.mo18780a(StorageKey2.BrowsingSecurityEnabled, this.browsingSecurityEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: n */
    public Boolean mo24589n() {
        return this.prefsAdapter.mo18780a(StorageKey2.SelfDestructingFirstPartyCookie, this.selfDestructingFirstPartyCookie);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: o */
    public Integer mo24590o() {
        return this.prefsAdapter.mo18795p(StorageKey2.HttpSplitFragmentSize, this.httpSplitFragmentSize);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: p */
    public Boolean mo24591p() {
        return this.prefsAdapter.mo18780a(StorageKey2.HttpSplitFragmentEnabled, this.httpSplitFragmentEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: q */
    public Boolean mo24592q() {
        return this.prefsAdapter.mo18780a(StorageKey2.LanguageSpecificAdBlockingEnabled, this.languageSpecificAdBlockingEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: r */
    public Integer mo24593r() {
        return this.prefsAdapter.mo18795p(StorageKey2.FirstPartyCookieValue, this.firstPartyCookieValue);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: s */
    public void mo24594s(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.StealthModeEnabled, bool);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: t */
    public Boolean mo24595t() {
        return this.prefsAdapter.mo18780a(StorageKey2.ProtectFromDpi, this.protectFromDpi);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: u */
    public Boolean mo24596u() {
        return this.prefsAdapter.mo18780a(StorageKey2.AdBlockingEnabled, this.adBlockingEnabled);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: v */
    public ClientHelloSplitStrategy mo24597v() {
        return mo24562B().m15355a();
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: w */
    public Integer mo24598w() {
        return this.prefsAdapter.mo18795p(StorageKey2.SplitDelayMs, this.splitDelayMs);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: x */
    public Integer mo24599x() {
        return this.prefsAdapter.mo18795p(StorageKey2.ClientHelloSplitFragmentSize, this.clientHelloSplitFragmentSize);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: y */
    public Boolean mo24600y() {
        return this.prefsAdapter.mo18780a(StorageKey2.BlockLocation, this.blockLocation);
    }

    @Override // p441t1.FilteringSettingsStorage
    /* JADX INFO: renamed from: z */
    public void mo24601z(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.WriteHAR, bool);
    }
}
