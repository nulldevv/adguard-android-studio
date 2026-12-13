package p042E1;

import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.storage.FilteringQuality;
import p320e4.DecodedValue;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.r, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0006R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0006R\u001e\u0010 \u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0004\"\u0004\b\u001f\u0010\u0006R\u001e\u0010&\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0004\"\u0004\b(\u0010\u0006R\u001e\u0010,\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001e\u0010/\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0004\"\u0004\b.\u0010\u0006R\u001e\u00105\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00108\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0004\"\u0004\b7\u0010\u0006R\u001e\u0010;\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\u001e\u0010>\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010\u0004\"\u0004\b=\u0010\u0006R\u001e\u0010A\u001a\u0004\u0018\u0001008&@&X¦\u000e¢\u0006\f\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\u001e\u0010D\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0004\"\u0004\bC\u0010\u0006R\u001e\u0010G\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010\u0004\"\u0004\bF\u0010\u0006R\u001e\u0010J\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0004\"\u0004\bI\u0010\u0006R\u001e\u0010M\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u0010\u0004\"\u0004\bL\u0010\u0006R\u001e\u0010P\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0004\"\u0004\bO\u0010\u0006R\u001e\u0010S\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u0004\"\u0004\bR\u0010\u0006R\u001e\u0010V\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u0010\u0004\"\u0004\bU\u0010\u0006R\u001e\u0010Y\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u0010\u0004\"\u0004\bX\u0010\u0006R\u001e\u0010\\\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u0010#\"\u0004\b[\u0010%R\u001e\u0010b\u001a\u0004\u0018\u00010]8&@&X¦\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020!0c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001e\u0010i\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010\u0004\"\u0004\bh\u0010\u0006R\u001e\u0010l\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bj\u0010#\"\u0004\bk\u0010%R\u001e\u0010o\u001a\u0004\u0018\u00010!8&@&X¦\u000e¢\u0006\f\u001a\u0004\bm\u0010#\"\u0004\bn\u0010%R\u001e\u0010r\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010\u0004\"\u0004\bq\u0010\u0006R\u001e\u0010u\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bs\u0010\u0004\"\u0004\bt\u0010\u0006R\u001e\u0010x\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u0010\u0004\"\u0004\bw\u0010\u0006R\u001e\u0010{\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\by\u0010\u0004\"\u0004\bz\u0010\u0006R\u001e\u0010~\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b|\u0010\u0004\"\u0004\b}\u0010\u0006¨\u0006\u007f"}, m34209d2 = {"LE1/r;", "", "", "p0", "()Ljava/lang/Boolean;", "L3", "(Ljava/lang/Boolean;)V", "adBlockingEnabled", "u", "c4", "annoyancesBlockingEnabled", "j3", "i4", "browsingSecurityEnabled", "", "Z2", "()Ljava/lang/Long;", "I3", "(Ljava/lang/Long;)V", "browsingSecurityRecommendedUpdateTime", "T0", "T3", "languageSpecificAdBlockingEnabled", "Lcom/adguard/android/storage/FilteringQuality;", "G0", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "I2", "V3", "stealthModeEnabled", "O0", "o4", "selfDestructingFirstPartyCookie", "", "X0", "()Ljava/lang/Integer;", "X3", "(Ljava/lang/Integer;)V", "firstPartyCookieValue", "C", "P3", "selfDestructingThirdPartyCookie", "H", "h4", "thirdPartyCookieValue", "V2", "W3", "hideUserAgent", "", "t3", "()Ljava/lang/String;", "K3", "(Ljava/lang/String;)V", "customUserAgent", "h", "d4", "hideIpAddress", "t2", "e4", "customIpAddress", "A3", "k4", "hideRefererFromThirdParties", "k0", "a3", "customReferer", "y1", "n4", "blockLocation", "m2", "H3", "blockPushApi", "A", "M3", "blockWebRtc", "i0", "j4", "disableThirdPartyRequestsAuthorization", "G3", "l4", "disableCacheForThirdPartyRequests", "B2", "a4", "removeXClientDataHeader", "g1", "S3", "protectFromDpi", "b0", "R3", "clientHelloSplitFragmentEnabled", "p1", "J3", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "m1", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "b4", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "clientHelloSplitStrategy", "Le4/a;", "Z3", "()Le4/a;", "storedClientHelloSplitStrategy", "S0", "N3", "httpSplitFragmentEnabled", "Q0", "Q3", "httpSplitFragmentSize", "n1", "O3", "splitDelayMs", "x0", "m4", "httpSpaceJuggling", "H2", "f4", "increaseFirstPacketSize", "H1", "g4", "sendDoNotTrackSignals", "o", "U3", "hideSearchQuery", "k1", "Y3", "writeHar", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FilteringSettingsStorage {
    /* JADX INFO: renamed from: A */
    Boolean mo2678A();

    /* JADX INFO: renamed from: A3 */
    Boolean mo2679A3();

    /* JADX INFO: renamed from: B2 */
    Boolean mo2680B2();

    /* JADX INFO: renamed from: C */
    Boolean mo2681C();

    /* JADX INFO: renamed from: G0 */
    FilteringQuality mo2682G0();

    /* JADX INFO: renamed from: G3 */
    Boolean mo2683G3();

    /* JADX INFO: renamed from: H */
    Integer mo2684H();

    /* JADX INFO: renamed from: H1 */
    Boolean mo2685H1();

    /* JADX INFO: renamed from: H2 */
    Boolean mo2686H2();

    /* JADX INFO: renamed from: H3 */
    void mo2687H3(Boolean bool);

    /* JADX INFO: renamed from: I2 */
    Boolean mo2688I2();

    /* JADX INFO: renamed from: I3 */
    void mo2689I3(Long l10);

    /* JADX INFO: renamed from: J3 */
    void mo2690J3(Integer num);

    /* JADX INFO: renamed from: K3 */
    void mo2691K3(String str);

    /* JADX INFO: renamed from: L3 */
    void mo2692L3(Boolean bool);

    /* JADX INFO: renamed from: M3 */
    void mo2693M3(Boolean bool);

    /* JADX INFO: renamed from: N3 */
    void mo2694N3(Boolean bool);

    /* JADX INFO: renamed from: O0 */
    Boolean mo2695O0();

    /* JADX INFO: renamed from: O3 */
    void mo2696O3(Integer num);

    /* JADX INFO: renamed from: P3 */
    void mo2697P3(Boolean bool);

    /* JADX INFO: renamed from: Q0 */
    Integer mo2698Q0();

    /* JADX INFO: renamed from: Q3 */
    void mo2699Q3(Integer num);

    /* JADX INFO: renamed from: R3 */
    void mo2700R3(Boolean bool);

    /* JADX INFO: renamed from: S0 */
    Boolean mo2701S0();

    /* JADX INFO: renamed from: S3 */
    void mo2702S3(Boolean bool);

    /* JADX INFO: renamed from: T0 */
    Boolean mo2703T0();

    /* JADX INFO: renamed from: T3 */
    void mo2704T3(Boolean bool);

    /* JADX INFO: renamed from: U3 */
    void mo2705U3(Boolean bool);

    /* JADX INFO: renamed from: V2 */
    Boolean mo2706V2();

    /* JADX INFO: renamed from: V3 */
    void mo2707V3(Boolean bool);

    /* JADX INFO: renamed from: W3 */
    void mo2708W3(Boolean bool);

    /* JADX INFO: renamed from: X0 */
    Integer mo2709X0();

    /* JADX INFO: renamed from: X3 */
    void mo2710X3(Integer num);

    /* JADX INFO: renamed from: Y3 */
    void mo2711Y3(Boolean bool);

    /* JADX INFO: renamed from: Z2 */
    Long mo2712Z2();

    /* JADX INFO: renamed from: Z3 */
    DecodedValue<ClientHelloSplitStrategy, Integer> mo2713Z3();

    /* JADX INFO: renamed from: a3 */
    void mo2714a3(String str);

    /* JADX INFO: renamed from: a4 */
    void mo2715a4(Boolean bool);

    /* JADX INFO: renamed from: b0 */
    Boolean mo2716b0();

    /* JADX INFO: renamed from: b4 */
    void mo2717b4(ClientHelloSplitStrategy clientHelloSplitStrategy);

    /* JADX INFO: renamed from: c4 */
    void mo2718c4(Boolean bool);

    /* JADX INFO: renamed from: d4 */
    void mo2719d4(Boolean bool);

    /* JADX INFO: renamed from: e4 */
    void mo2720e4(String str);

    /* JADX INFO: renamed from: f4 */
    void mo2721f4(Boolean bool);

    /* JADX INFO: renamed from: g1 */
    Boolean mo2722g1();

    /* JADX INFO: renamed from: g4 */
    void mo2723g4(Boolean bool);

    /* JADX INFO: renamed from: h */
    Boolean mo2724h();

    /* JADX INFO: renamed from: h4 */
    void mo2725h4(Integer num);

    /* JADX INFO: renamed from: i0 */
    Boolean mo2726i0();

    /* JADX INFO: renamed from: i4 */
    void mo2727i4(Boolean bool);

    /* JADX INFO: renamed from: j3 */
    Boolean mo2728j3();

    /* JADX INFO: renamed from: j4 */
    void mo2729j4(Boolean bool);

    /* JADX INFO: renamed from: k0 */
    String mo2730k0();

    /* JADX INFO: renamed from: k1 */
    Boolean mo2731k1();

    /* JADX INFO: renamed from: k4 */
    void mo2732k4(Boolean bool);

    /* JADX INFO: renamed from: l4 */
    void mo2733l4(Boolean bool);

    /* JADX INFO: renamed from: m1 */
    ClientHelloSplitStrategy mo2734m1();

    /* JADX INFO: renamed from: m2 */
    Boolean mo2735m2();

    /* JADX INFO: renamed from: m4 */
    void mo2736m4(Boolean bool);

    /* JADX INFO: renamed from: n1 */
    Integer mo2737n1();

    /* JADX INFO: renamed from: n4 */
    void mo2738n4(Boolean bool);

    /* JADX INFO: renamed from: o */
    Boolean mo2739o();

    /* JADX INFO: renamed from: o4 */
    void mo2740o4(Boolean bool);

    /* JADX INFO: renamed from: p0 */
    Boolean mo2741p0();

    /* JADX INFO: renamed from: p1 */
    Integer mo2742p1();

    /* JADX INFO: renamed from: t2 */
    String mo2743t2();

    /* JADX INFO: renamed from: t3 */
    String mo2744t3();

    /* JADX INFO: renamed from: u */
    Boolean mo2745u();

    /* JADX INFO: renamed from: x0 */
    Boolean mo2746x0();

    /* JADX INFO: renamed from: y1 */
    Boolean mo2747y1();
}
