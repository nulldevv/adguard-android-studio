package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.storage.FilteringQuality;
import p323h3.DecodedValue;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.r, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0006R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0006R\u001e\u0010 \u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010\u0006R\u001e\u0010&\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0006R\u001e\u0010,\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001e\u0010/\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0004\"\u0004\b.\u0010\u0006R\u001e\u00105\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00108\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0004\"\u0004\b7\u0010\u0006R\u001e\u0010;\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\u001e\u0010>\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010\u0004\"\u0004\b=\u0010\u0006R\u001e\u0010A\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\u001e\u0010D\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0004\"\u0004\bC\u0010\u0006R\u001e\u0010G\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010\u0004\"\u0004\bF\u0010\u0006R\u001e\u0010J\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0004\"\u0004\bI\u0010\u0006R\u001e\u0010M\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010\u0004\"\u0004\bL\u0010\u0006R\u001e\u0010P\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0004\"\u0004\bO\u0010\u0006R\u001e\u0010S\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u0004\"\u0004\bR\u0010\u0006R\u001e\u0010V\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u0010\u0004\"\u0004\bU\u0010\u0006R\u001e\u0010Y\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u0010\u0004\"\u0004\bX\u0010\u0006R\u001e\u0010\\\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u0010#\"\u0004\b[\u0010%R\u001e\u0010b\u001a\u0004\u0018\u00010]8&@&X¦\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020!0c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001e\u0010i\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010\u0004\"\u0004\bh\u0010\u0006R\u001e\u0010l\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bj\u0010#\"\u0004\bk\u0010%R\u001e\u0010o\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bm\u0010#\"\u0004\bn\u0010%R\u001e\u0010r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010\u0004\"\u0004\bq\u0010\u0006R\u001e\u0010u\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bs\u0010\u0004\"\u0004\bt\u0010\u0006R\u001e\u0010x\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u0010\u0004\"\u0004\bw\u0010\u0006R\u001e\u0010{\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\by\u0010\u0004\"\u0004\bz\u0010\u0006R\u001e\u0010~\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b|\u0010\u0004\"\u0004\b}\u0010\u0006¨\u0006\u007f"}, m19802d2 = {"Lt1/r;", "", "", "u", "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "adBlockingEnabled", "c", "setAnnoyancesBlockingEnabled", "annoyancesBlockingEnabled", "m0", "I", "browsingSecurityEnabled", "", "g0", "()Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Long;)V", "browsingSecurityRecommendedUpdateTime", "q", "setLanguageSpecificAdBlockingEnabled", "languageSpecificAdBlockingEnabled", "Lcom/adguard/android/storage/FilteringQuality;", "m", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "b0", "s", "stealthModeEnabled", "n", "setSelfDestructingFirstPartyCookie", "selfDestructingFirstPartyCookie", "", "r", "()Ljava/lang/Integer;", "setFirstPartyCookieValue", "(Ljava/lang/Integer;)V", "firstPartyCookieValue", "f", "setSelfDestructingThirdPartyCookie", "selfDestructingThirdPartyCookie", "g", "setThirdPartyCookieValue", "thirdPartyCookieValue", "H", "setHideUserAgent", "hideUserAgent", "", "J", "()Ljava/lang/String;", "setCustomUserAgent", "(Ljava/lang/String;)V", "customUserAgent", "a", "setHideIpAddress", "hideIpAddress", "D", "setCustomIpAddress", "customIpAddress", "K", "setHideRefererFromThirdParties", "hideRefererFromThirdParties", "k", "setCustomReferer", "customReferer", "y", "setBlockLocation", "blockLocation", "C", "setBlockPushApi", "blockPushApi", "e", "setBlockWebRtc", "blockWebRtc", "j", "setDisableThirdPartyRequestsAuthorization", "disableThirdPartyRequestsAuthorization", "L", "setDisableCacheForThirdPartyRequests", "disableCacheForThirdPartyRequests", "F", "setRemoveXClientDataHeader", "removeXClientDataHeader", "t", "setProtectFromDpi", "protectFromDpi", IntegerTokenConverter.CONVERTER_KEY, "setClientHelloSplitFragmentEnabled", "clientHelloSplitFragmentEnabled", "x", "setClientHelloSplitFragmentSize", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "v", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "setClientHelloSplitStrategy", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "clientHelloSplitStrategy", "Lh3/a;", "B", "()Lh3/a;", "storedClientHelloSplitStrategy", "p", "setHttpSplitFragmentEnabled", "httpSplitFragmentEnabled", "o", "setHttpSplitFragmentSize", "httpSplitFragmentSize", "w", "setSplitDelayMs", "splitDelayMs", "l", "setHttpSpaceJuggling", "httpSpaceJuggling", "G", "setIncreaseFirstPacketSize", "increaseFirstPacketSize", "A", "setSendDoNotTrackSignals", "sendDoNotTrackSignals", "b", "setHideSearchQuery", "hideSearchQuery", "E", "z", "writeHar", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FilteringSettingsStorage {
    /* JADX INFO: renamed from: A */
    Boolean mo24561A();

    /* JADX INFO: renamed from: B */
    DecodedValue<ClientHelloSplitStrategy, Integer> mo24562B();

    /* JADX INFO: renamed from: C */
    Boolean mo24563C();

    /* JADX INFO: renamed from: D */
    String mo24564D();

    /* JADX INFO: renamed from: E */
    Boolean mo24565E();

    /* JADX INFO: renamed from: F */
    Boolean mo24566F();

    /* JADX INFO: renamed from: G */
    Boolean mo24567G();

    /* JADX INFO: renamed from: H */
    Boolean mo24568H();

    /* JADX INFO: renamed from: I */
    void mo24569I(Boolean bool);

    /* JADX INFO: renamed from: J */
    String mo24570J();

    /* JADX INFO: renamed from: K */
    Boolean mo24571K();

    /* JADX INFO: renamed from: L */
    Boolean mo24572L();

    /* JADX INFO: renamed from: a */
    Boolean mo24573a();

    /* JADX INFO: renamed from: b */
    Boolean mo24574b();

    /* JADX INFO: renamed from: b0 */
    Boolean mo24575b0();

    /* JADX INFO: renamed from: c */
    Boolean mo24576c();

    /* JADX INFO: renamed from: d */
    void mo24577d(Long l9);

    /* JADX INFO: renamed from: e */
    Boolean mo24578e();

    /* JADX INFO: renamed from: f */
    Boolean mo24579f();

    /* JADX INFO: renamed from: g */
    Integer mo24580g();

    /* JADX INFO: renamed from: g0 */
    Long mo24581g0();

    /* JADX INFO: renamed from: h */
    void mo24582h(Boolean bool);

    /* JADX INFO: renamed from: i */
    Boolean mo24583i();

    /* JADX INFO: renamed from: j */
    Boolean mo24584j();

    /* JADX INFO: renamed from: k */
    String mo24585k();

    /* JADX INFO: renamed from: l */
    Boolean mo24586l();

    /* JADX INFO: renamed from: m */
    FilteringQuality mo24587m();

    /* JADX INFO: renamed from: m0 */
    Boolean mo24588m0();

    /* JADX INFO: renamed from: n */
    Boolean mo24589n();

    /* JADX INFO: renamed from: o */
    Integer mo24590o();

    /* JADX INFO: renamed from: p */
    Boolean mo24591p();

    /* JADX INFO: renamed from: q */
    Boolean mo24592q();

    /* JADX INFO: renamed from: r */
    Integer mo24593r();

    /* JADX INFO: renamed from: s */
    void mo24594s(Boolean bool);

    /* JADX INFO: renamed from: t */
    Boolean mo24595t();

    /* JADX INFO: renamed from: u */
    Boolean mo24596u();

    /* JADX INFO: renamed from: v */
    ClientHelloSplitStrategy mo24597v();

    /* JADX INFO: renamed from: w */
    Integer mo24598w();

    /* JADX INFO: renamed from: x */
    Integer mo24599x();

    /* JADX INFO: renamed from: y */
    Boolean mo24600y();

    /* JADX INFO: renamed from: z */
    void mo24601z(Boolean bool);
}
