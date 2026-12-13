package p042E1;

import java.util.Map;
import p449q1.LocalizationInfo;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.F, reason: use source file name */
/* JADX INFO: compiled from: LocalizationSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\tJ3\u0010\u000e\u001a\u00020\r2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u00020\r2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0004H&¢\u0006\u0004\b\u0010\u0010\u000fJ3\u0010\u0011\u001a\u00020\r2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0004H&¢\u0006\u0004\b\u0011\u0010\u000fJ/\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00070\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00070\u0004H&¢\u0006\u0004\b\u0014\u0010\u0013J3\u0010\u0015\u001a\u00020\r2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0004H&¢\u0006\u0004\b\u0015\u0010\u000fJ3\u0010\u0016\u001a\u00020\r2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0004H&¢\u0006\u0004\b\u0016\u0010\u000fJ-\u0010\u0017\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0018\u00010\u0004H&¢\u0006\u0004\b\u0017\u0010\u0013J-\u0010\u0018\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007\u0018\u00010\u0004H&¢\u0006\u0004\b\u0018\u0010\u0013R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, m34209d2 = {"LE1/F;", "", "", "id", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "P0", "(I)Ljava/util/Map;", "j0", "W2", "newLocalizations", "Le7/E;", "i3", "(Ljava/util/Map;)V", "Z2", "d3", "Y2", "()Ljava/util/Map;", "a3", "f3", "g3", "X2", "b3", "h3", "()Ljava/lang/Integer;", "j3", "(Ljava/lang/Integer;)V", "localizationUpdateCounter", "e3", "c3", "dnsLocalizationUpdateCounter", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface LocalizationSettingsStorage {
    /* JADX INFO: renamed from: P0 */
    Map<String, LocalizationInfo> mo2283P0(int id);

    /* JADX INFO: renamed from: W2 */
    Map<String, LocalizationInfo> mo2284W2(int id);

    /* JADX INFO: renamed from: X2 */
    Map<Integer, Map<String, LocalizationInfo>> mo2285X2();

    /* JADX INFO: renamed from: Y2 */
    Map<Integer, Map<String, LocalizationInfo>> mo2286Y2();

    /* JADX INFO: renamed from: Z2 */
    void mo2287Z2(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: a3 */
    Map<Integer, Map<String, LocalizationInfo>> mo2288a3();

    /* JADX INFO: renamed from: b3 */
    Map<Integer, Map<String, LocalizationInfo>> mo2289b3();

    /* JADX INFO: renamed from: c3 */
    void mo2290c3(Integer num);

    /* JADX INFO: renamed from: d3 */
    void mo2291d3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: e3 */
    Integer mo2292e3();

    /* JADX INFO: renamed from: f3 */
    void mo2293f3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: g3 */
    void mo2294g3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: h3 */
    Integer mo2295h3();

    /* JADX INFO: renamed from: i3 */
    void mo2296i3(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations);

    /* JADX INFO: renamed from: j0 */
    Map<String, LocalizationInfo> mo2297j0(int id);

    /* JADX INFO: renamed from: j3 */
    void mo2298j3(Integer num);
}
