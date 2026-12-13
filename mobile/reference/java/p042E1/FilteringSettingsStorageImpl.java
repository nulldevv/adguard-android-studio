package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.storage.FilteringQuality;
import p320e4.DecodedValue;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.s, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\bU\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR.\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR.\u0010$\u001a\u0004\u0018\u00010\u001d2\b\u0010\t\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R.\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u000b\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR.\u00102\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010\u000b\u001a\u0004\b0\u0010\r\"\u0004\b1\u0010\u000fR.\u0010:\u001a\u0004\u0018\u0001032\b\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010>\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010\u000b\u001a\u0004\b<\u0010\r\"\u0004\b=\u0010\u000fR.\u0010B\u001a\u0004\u0018\u0001032\b\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u00107\"\u0004\bA\u00109R.\u0010F\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010\u000b\u001a\u0004\bD\u0010\r\"\u0004\bE\u0010\u000fR.\u0010N\u001a\u0004\u0018\u00010G2\b\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010Q\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010\u000b\u001a\u0004\b+\u0010\r\"\u0004\bP\u0010\u000fR.\u0010U\u001a\u0004\u0018\u00010G2\b\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010I\u001a\u0004\bS\u0010K\"\u0004\bT\u0010MR.\u0010Y\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010\u000b\u001a\u0004\bW\u0010\r\"\u0004\bX\u0010\u000fR.\u0010]\u001a\u0004\u0018\u00010G2\b\u0010\t\u001a\u0004\u0018\u00010G8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010I\u001a\u0004\b[\u0010K\"\u0004\b\\\u0010MR.\u0010a\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010\u000b\u001a\u0004\b_\u0010\r\"\u0004\b`\u0010\u000fR.\u0010e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010\u000b\u001a\u0004\bc\u0010\r\"\u0004\bd\u0010\u000fR.\u0010h\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\bf\u0010\r\"\u0004\bg\u0010\u000fR.\u0010l\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010\u000b\u001a\u0004\bj\u0010\r\"\u0004\bk\u0010\u000fR.\u0010p\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010\u000b\u001a\u0004\bn\u0010\r\"\u0004\bo\u0010\u000fR.\u0010t\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010\u000b\u001a\u0004\br\u0010\r\"\u0004\bs\u0010\u000fR.\u0010x\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010\u000b\u001a\u0004\bv\u0010\r\"\u0004\bw\u0010\u000fR.\u0010|\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010\u000b\u001a\u0004\bz\u0010\r\"\u0004\b{\u0010\u000fR.\u0010\u007f\u001a\u0004\u0018\u0001032\b\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bf\u00105\u001a\u0004\b}\u00107\"\u0004\b~\u00109R2\u0010\u0083\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010\u000b\u001a\u0005\b\u0081\u0001\u0010\r\"\u0005\b\u0082\u0001\u0010\u000fR1\u0010\u0086\u0001\u001a\u0004\u0018\u0001032\b\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\u0014\n\u0004\b<\u00105\u001a\u0005\b\u0084\u0001\u00107\"\u0005\b\u0085\u0001\u00109R2\u0010\u008a\u0001\u001a\u0004\u0018\u0001032\b\u0010\t\u001a\u0004\u0018\u0001038V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u00105\u001a\u0005\b\u0088\u0001\u00107\"\u0005\b\u0089\u0001\u00109R2\u0010\u008e\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u000b\u001a\u0005\b\u008c\u0001\u0010\r\"\u0005\b\u008d\u0001\u0010\u000fR2\u0010\u0092\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010\u000b\u001a\u0005\b\u0090\u0001\u0010\r\"\u0005\b\u0091\u0001\u0010\u000fR2\u0010\u0096\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010\u000b\u001a\u0005\b\u0094\u0001\u0010\r\"\u0005\b\u0095\u0001\u0010\u000fR0\u0010\u0098\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0013\n\u0004\b@\u0010\u000b\u001a\u0004\bO\u0010\r\"\u0005\b\u0097\u0001\u0010\u000fR2\u0010\u009c\u0001\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010\u000b\u001a\u0005\b\u009a\u0001\u0010\r\"\u0005\b\u009b\u0001\u0010\u000fR/\u0010¢\u0001\u001a\u0005\u0018\u00010\u009d\u00012\t\u0010\t\u001a\u0005\u0018\u00010\u009d\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R%\u0010¦\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u009d\u0001\u0012\u0004\u0012\u0002030£\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, m34209d2 = {"LE1/s;", "LE1/r;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "p0", "()Ljava/lang/Boolean;", "L3", "(Ljava/lang/Boolean;)V", "adBlockingEnabled", "c", "u", "c4", "annoyancesBlockingEnabled", DateTokenConverter.CONVERTER_KEY, "j3", "i4", "browsingSecurityEnabled", "e", "T0", "T3", "languageSpecificAdBlockingEnabled", "", "f", "Ljava/lang/Long;", "Z2", "()Ljava/lang/Long;", "I3", "(Ljava/lang/Long;)V", "browsingSecurityRecommendedUpdateTime", "Lcom/adguard/android/storage/FilteringQuality;", "g", "Lcom/adguard/android/storage/FilteringQuality;", "G0", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "h", "I2", "V3", "stealthModeEnabled", IntegerTokenConverter.CONVERTER_KEY, "O0", "o4", "selfDestructingFirstPartyCookie", "", "j", "Ljava/lang/Integer;", "X0", "()Ljava/lang/Integer;", "X3", "(Ljava/lang/Integer;)V", "firstPartyCookieValue", "k", "C", "P3", "selfDestructingThirdPartyCookie", "l", "H", "h4", "thirdPartyCookieValue", "m", "V2", "W3", "hideUserAgent", "", "n", "Ljava/lang/String;", "t3", "()Ljava/lang/String;", "K3", "(Ljava/lang/String;)V", "customUserAgent", "o", "d4", "hideIpAddress", "p", "t2", "e4", "customIpAddress", "q", "A3", "k4", "hideRefererFromThirdParties", "r", "k0", "a3", "customReferer", "s", "y1", "n4", "blockLocation", "t", "m2", "H3", "blockPushApi", "A", "M3", "blockWebRtc", "v", "i0", "j4", "disableThirdPartyRequestsAuthorization", "w", "G3", "l4", "disableCacheForThirdPartyRequests", "x", "B2", "a4", "removeXClientDataHeader", "y", "g1", "S3", "protectFromDpi", "z", "S0", "N3", "httpSplitFragmentEnabled", "Q0", "Q3", "httpSplitFragmentSize", "B", "b0", "R3", "clientHelloSplitFragmentEnabled", "p1", "J3", "clientHelloSplitFragmentSize", "D", "n1", "O3", "splitDelayMs", "E", "x0", "m4", "httpSpaceJuggling", "F", "H2", "f4", "increaseFirstPacketSize", "G", "H1", "g4", "sendDoNotTrackSignals", "U3", "hideSearchQuery", "I", "k1", "Y3", "writeHar", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "m1", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "b4", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "clientHelloSplitStrategy", "Le4/a;", "Z3", "()Le4/a;", "storedClientHelloSplitStrategy", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.filteringQuality = FilteringQuality.Full;
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: A */
    public Boolean mo2678A() {
        return this.prefsAdapter.mo9397s(StorageKey2.BlockWebRtc, this.blockWebRtc);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: A3 */
    public Boolean mo2679A3() {
        return this.prefsAdapter.mo9397s(StorageKey2.HideRefererFromThirdParties, this.hideRefererFromThirdParties);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: B2 */
    public Boolean mo2680B2() {
        return this.prefsAdapter.mo9397s(StorageKey2.RemoveXClientDataHeader, this.removeXClientDataHeader);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: C */
    public Boolean mo2681C() {
        return this.prefsAdapter.mo9397s(StorageKey2.SelfDestructingThirdPartyCookie, this.selfDestructingThirdPartyCookie);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: G0, reason: from getter */
    public FilteringQuality getFilteringQuality() {
        return this.filteringQuality;
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: G3 */
    public Boolean mo2683G3() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisableCacheForThirdPartyRequests, this.disableCacheForThirdPartyRequests);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: H */
    public Integer mo2684H() {
        return this.prefsAdapter.mo9386h(StorageKey2.ThirdPartyCookieValue, this.thirdPartyCookieValue);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: H1 */
    public Boolean mo2685H1() {
        return this.prefsAdapter.mo9397s(StorageKey2.SendDoNotTrackSignals, this.sendDoNotTrackSignals);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: H2 */
    public Boolean mo2686H2() {
        return this.prefsAdapter.mo9397s(StorageKey2.IncreaseFirstPacketSize, this.increaseFirstPacketSize);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: H3 */
    public void mo2687H3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BlockPushApi, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: I2 */
    public Boolean mo2688I2() {
        return this.prefsAdapter.mo9397s(StorageKey2.StealthModeEnabled, this.stealthModeEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: I3 */
    public void mo2689I3(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.BrowsingSecurityRecommendedUpdateTime, l10);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: J3 */
    public void mo2690J3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.ClientHelloSplitFragmentSize, num);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2691K3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.CustomUserAgent, str);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: L3 */
    public void mo2692L3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AdBlockingEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: M3 */
    public void mo2693M3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BlockWebRtc, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: N3 */
    public void mo2694N3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HttpSplitFragmentEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: O0 */
    public Boolean mo2695O0() {
        return this.prefsAdapter.mo9397s(StorageKey2.SelfDestructingFirstPartyCookie, this.selfDestructingFirstPartyCookie);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: O3 */
    public void mo2696O3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.SplitDelayMs, num);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: P3 */
    public void mo2697P3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.SelfDestructingThirdPartyCookie, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: Q0 */
    public Integer mo2698Q0() {
        return this.prefsAdapter.mo9386h(StorageKey2.HttpSplitFragmentSize, this.httpSplitFragmentSize);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: Q3 */
    public void mo2699Q3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.HttpSplitFragmentSize, num);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: R3 */
    public void mo2700R3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ClientHelloSplitFragmentEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: S0 */
    public Boolean mo2701S0() {
        return this.prefsAdapter.mo9397s(StorageKey2.HttpSplitFragmentEnabled, this.httpSplitFragmentEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: S3 */
    public void mo2702S3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ProtectFromDpi, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: T0 */
    public Boolean mo2703T0() {
        return this.prefsAdapter.mo9397s(StorageKey2.LanguageSpecificAdBlockingEnabled, this.languageSpecificAdBlockingEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: T3 */
    public void mo2704T3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.LanguageSpecificAdBlockingEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: U3 */
    public void mo2705U3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HideSearchQuery, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: V2 */
    public Boolean mo2706V2() {
        return this.prefsAdapter.mo9397s(StorageKey2.HideUserAgent, this.hideUserAgent);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: V3 */
    public void mo2707V3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.StealthModeEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: W3 */
    public void mo2708W3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HideUserAgent, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: X0 */
    public Integer mo2709X0() {
        return this.prefsAdapter.mo9386h(StorageKey2.FirstPartyCookieValue, this.firstPartyCookieValue);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: X3 */
    public void mo2710X3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.FirstPartyCookieValue, num);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: Y3 */
    public void mo2711Y3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.WriteHAR, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: Z2 */
    public Long mo2712Z2() {
        return this.prefsAdapter.mo9385g(StorageKey2.BrowsingSecurityRecommendedUpdateTime, this.browsingSecurityRecommendedUpdateTime);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: Z3 */
    public DecodedValue<ClientHelloSplitStrategy, Integer> mo2713Z3() {
        return this.prefsAdapter.mo9395q(StorageKey2.ClientHelloSplitStrategy, ClientHelloSplitStrategy.INSTANCE);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: a3 */
    public void mo2714a3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.CustomReferer, str);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: a4 */
    public void mo2715a4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.RemoveXClientDataHeader, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: b0 */
    public Boolean mo2716b0() {
        return this.prefsAdapter.mo9397s(StorageKey2.ClientHelloSplitFragmentEnabled, this.clientHelloSplitFragmentEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: b4 */
    public void mo2717b4(ClientHelloSplitStrategy clientHelloSplitStrategy) {
        this.prefsAdapter.mo9382d(StorageKey2.ClientHelloSplitStrategy, clientHelloSplitStrategy);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: c4 */
    public void mo2718c4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AnnoyancesEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: d4 */
    public void mo2719d4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HideIpAddress, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: e4 */
    public void mo2720e4(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.CustomIpAddress, str);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: f4 */
    public void mo2721f4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.IncreaseFirstPacketSize, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: g1 */
    public Boolean mo2722g1() {
        return this.prefsAdapter.mo9397s(StorageKey2.ProtectFromDpi, this.protectFromDpi);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: g4 */
    public void mo2723g4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.SendDoNotTrackSignals, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: h */
    public Boolean mo2724h() {
        return this.prefsAdapter.mo9397s(StorageKey2.HideIpAddress, this.hideIpAddress);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: h4 */
    public void mo2725h4(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.ThirdPartyCookieValue, num);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: i0 */
    public Boolean mo2726i0() {
        return this.prefsAdapter.mo9397s(StorageKey2.DisableThirdPartyRequestsAuthorization, this.disableThirdPartyRequestsAuthorization);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: i4 */
    public void mo2727i4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BrowsingSecurityEnabled, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: j3 */
    public Boolean mo2728j3() {
        return this.prefsAdapter.mo9397s(StorageKey2.BrowsingSecurityEnabled, this.browsingSecurityEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: j4 */
    public void mo2729j4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisableThirdPartyRequestsAuthorization, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: k0 */
    public String mo2730k0() {
        return this.prefsAdapter.mo9392n(StorageKey2.CustomReferer, this.customReferer);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: k1 */
    public Boolean mo2731k1() {
        return this.prefsAdapter.mo9397s(StorageKey2.WriteHAR, this.writeHar);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: k4 */
    public void mo2732k4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HideRefererFromThirdParties, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: l4 */
    public void mo2733l4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.DisableCacheForThirdPartyRequests, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: m1 */
    public ClientHelloSplitStrategy mo2734m1() {
        return mo2713Z3().m27608a();
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: m2 */
    public Boolean mo2735m2() {
        return this.prefsAdapter.mo9397s(StorageKey2.BlockPushApi, this.blockPushApi);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: m4 */
    public void mo2736m4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HttpSpaceJuggling, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: n1 */
    public Integer mo2737n1() {
        return this.prefsAdapter.mo9386h(StorageKey2.SplitDelayMs, this.splitDelayMs);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: n4 */
    public void mo2738n4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.BlockLocation, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: o */
    public Boolean mo2739o() {
        return this.prefsAdapter.mo9397s(StorageKey2.HideSearchQuery, this.hideSearchQuery);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: o4 */
    public void mo2740o4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.SelfDestructingFirstPartyCookie, bool);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: p0 */
    public Boolean mo2741p0() {
        return this.prefsAdapter.mo9397s(StorageKey2.AdBlockingEnabled, this.adBlockingEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: p1 */
    public Integer mo2742p1() {
        return this.prefsAdapter.mo9386h(StorageKey2.ClientHelloSplitFragmentSize, this.clientHelloSplitFragmentSize);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: t2 */
    public String mo2743t2() {
        return this.prefsAdapter.mo9392n(StorageKey2.CustomIpAddress, this.customIpAddress);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: t3 */
    public String mo2744t3() {
        return this.prefsAdapter.mo9392n(StorageKey2.CustomUserAgent, this.customUserAgent);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: u */
    public Boolean mo2745u() {
        return this.prefsAdapter.mo9397s(StorageKey2.AnnoyancesEnabled, this.annoyancesBlockingEnabled);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: x0 */
    public Boolean mo2746x0() {
        return this.prefsAdapter.mo9397s(StorageKey2.HttpSpaceJuggling, this.httpSpaceJuggling);
    }

    @Override // p042E1.FilteringSettingsStorage
    /* JADX INFO: renamed from: y1 */
    public Boolean mo2747y1() {
        return this.prefsAdapter.mo9397s(StorageKey2.BlockLocation, this.blockLocation);
    }
}
