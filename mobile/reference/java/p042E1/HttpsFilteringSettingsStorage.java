package p042E1;

import com.adguard.android.management.https.HttpsFilteringMode;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.B, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b'\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u0006R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u0006R$\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R$\u0010+\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R$\u0010.\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R$\u00101\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R$\u00104\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$R$\u00107\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R$\u0010:\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R$\u0010=\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001e\u0010@\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0004\"\u0004\b?\u0010\u0006R\u001e\u0010C\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0004\"\u0004\bB\u0010\u0006R\u001e\u0010F\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u0004\"\u0004\bE\u0010\u0006¨\u0006G"}, m34209d2 = {"LE1/B;", "", "", "W3", "()Ljava/lang/Boolean;", "Z3", "(Ljava/lang/Boolean;)V", "httpsFilteringEnabled", "", "M3", "()Ljava/lang/String;", "H3", "(Ljava/lang/String;)V", "certKeyPairInPem", "E3", "R3", "intermediateCertKeyPairInPem", "F", "G3", "filterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "v1", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "A1", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "mode", "T3", "K3", "allowlistEnabled", "V3", "S3", "blocklistEnabled", "", "Y3", "()Ljava/util/List;", "c4", "(Ljava/util/List;)V", "allowList", "b4", "U3", "blockList", "w2", "I3", "deletedAllowlistDefaultRules", "Q3", "e4", "disabledAllowlistDefaultRules", "E", "a4", "allowlistCustomRules", "N3", "h4", "disabledAllowlistCustomRules", "X3", "P3", "disabledBlocklistRules", "L3", "J3", "excludedSubdomainsAllowlistRules", "f4", "O3", "excludedSubdomainsBlocklistRules", "D3", "d4", "ocspCheckEnabled", "M1", "F3", "enableEch", "o2", "g4", "http3FilteringEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface HttpsFilteringSettingsStorage {
    /* JADX INFO: renamed from: A1 */
    void mo2195A1(HttpsFilteringMode httpsFilteringMode);

    /* JADX INFO: renamed from: D3 */
    Boolean mo2196D3();

    /* JADX INFO: renamed from: E */
    List<String> mo2197E();

    /* JADX INFO: renamed from: E3 */
    String mo2198E3();

    /* JADX INFO: renamed from: F */
    Boolean mo2199F();

    /* JADX INFO: renamed from: F3 */
    void mo2200F3(Boolean bool);

    /* JADX INFO: renamed from: G3 */
    void mo2201G3(Boolean bool);

    /* JADX INFO: renamed from: H3 */
    void mo2202H3(String str);

    /* JADX INFO: renamed from: I3 */
    void mo2203I3(List<String> list);

    /* JADX INFO: renamed from: J3 */
    void mo2204J3(List<String> list);

    /* JADX INFO: renamed from: K3 */
    void mo2205K3(Boolean bool);

    /* JADX INFO: renamed from: L3 */
    List<String> mo2206L3();

    /* JADX INFO: renamed from: M1 */
    Boolean mo2207M1();

    /* JADX INFO: renamed from: M3 */
    String mo2208M3();

    /* JADX INFO: renamed from: N3 */
    List<String> mo2209N3();

    /* JADX INFO: renamed from: O3 */
    void mo2210O3(List<String> list);

    /* JADX INFO: renamed from: P3 */
    void mo2211P3(List<String> list);

    /* JADX INFO: renamed from: Q3 */
    List<String> mo2212Q3();

    /* JADX INFO: renamed from: R3 */
    void mo2213R3(String str);

    /* JADX INFO: renamed from: S3 */
    void mo2214S3(Boolean bool);

    /* JADX INFO: renamed from: T3 */
    Boolean mo2215T3();

    /* JADX INFO: renamed from: U3 */
    void mo2216U3(List<String> list);

    /* JADX INFO: renamed from: V3 */
    Boolean mo2217V3();

    /* JADX INFO: renamed from: W3 */
    Boolean mo2218W3();

    /* JADX INFO: renamed from: X3 */
    List<String> mo2219X3();

    /* JADX INFO: renamed from: Y3 */
    List<String> mo2220Y3();

    /* JADX INFO: renamed from: Z3 */
    void mo2221Z3(Boolean bool);

    /* JADX INFO: renamed from: a4 */
    void mo2222a4(List<String> list);

    /* JADX INFO: renamed from: b4 */
    List<String> mo2223b4();

    /* JADX INFO: renamed from: c4 */
    void mo2224c4(List<String> list);

    /* JADX INFO: renamed from: d4 */
    void mo2225d4(Boolean bool);

    /* JADX INFO: renamed from: e4 */
    void mo2226e4(List<String> list);

    /* JADX INFO: renamed from: f4 */
    List<String> mo2227f4();

    /* JADX INFO: renamed from: g4 */
    void mo2228g4(Boolean bool);

    /* JADX INFO: renamed from: h4 */
    void mo2229h4(List<String> list);

    /* JADX INFO: renamed from: o2 */
    Boolean mo2230o2();

    /* JADX INFO: renamed from: v1 */
    HttpsFilteringMode mo2231v1();

    /* JADX INFO: renamed from: w2 */
    List<String> mo2232w2();
}
