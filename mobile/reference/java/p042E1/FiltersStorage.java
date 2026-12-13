package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.Set;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.t, reason: use source file name */
/* JADX INFO: compiled from: FiltersStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0007R$\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0005\"\u0004\b\u0018\u0010\u0007R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001e\u0010!\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010+\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m34209d2 = {"LE1/t;", "", "", "Lp1/a;", "b", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lp1/b;", "e", "setMetaList", "metaList", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "a", "f", "allUserRules", "c", "g", "disabledUserRules", "j", "y3", "allowListEnabled", "C3", "()Ljava/lang/String;", "z3", "(Ljava/lang/String;)V", "allAllowListRules", "x3", "R1", "disabledAllowListRules", "", "", "A3", "()Ljava/util/Set;", "B3", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentApproved", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FiltersStorage {
    /* JADX INFO: renamed from: A3 */
    Set<Integer> mo2748A3();

    /* JADX INFO: renamed from: B3 */
    void mo2749B3(Set<Integer> set);

    /* JADX INFO: renamed from: C3 */
    String mo2750C3();

    /* JADX INFO: renamed from: R1 */
    void mo2751R1(String str);

    /* JADX INFO: renamed from: a */
    List<String> mo2752a();

    /* JADX INFO: renamed from: b */
    List<Filter2> mo2753b();

    /* JADX INFO: renamed from: c */
    List<String> mo2754c();

    /* JADX INFO: renamed from: d */
    Boolean mo2755d();

    /* JADX INFO: renamed from: e */
    List<FilterMeta> mo2756e();

    /* JADX INFO: renamed from: f */
    void mo2757f(List<String> list);

    /* JADX INFO: renamed from: g */
    void mo2758g(List<String> list);

    /* JADX INFO: renamed from: h */
    void mo2759h(Boolean bool);

    /* JADX INFO: renamed from: j */
    Boolean mo2760j();

    /* JADX INFO: renamed from: x3 */
    String mo2761x3();

    /* JADX INFO: renamed from: y3 */
    void mo2762y3(Boolean bool);

    /* JADX INFO: renamed from: z3 */
    void mo2763z3(String str);
}
