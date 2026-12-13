package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p321h1.Filter2;
import p321h1.FilterMeta;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.t, reason: use source file name */
/* JADX INFO: compiled from: FiltersStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0007R$\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0005\"\u0004\b\u0018\u0010\u0007R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001e\u0010!\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010+\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, m19802d2 = {"Lt1/t;", "", "", "Lh1/a;", "b", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lh1/b;", "e", "setMetaList", "metaList", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "a", "f", "allUserRules", "c", "h", "disabledUserRules", "g", "j", "allowListEnabled", "m", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "allAllowListRules", "r0", "N", "disabledAllowListRules", "", "", "l", "()Ljava/util/Set;", "setAnnoyanceFilterIdsWithConsentApproved", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentApproved", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FiltersStorage {
    /* JADX INFO: renamed from: N */
    void mo24602N(String str);

    /* JADX INFO: renamed from: a */
    List<String> mo24603a();

    /* JADX INFO: renamed from: b */
    List<Filter2> mo24604b();

    /* JADX INFO: renamed from: c */
    List<String> mo24605c();

    /* JADX INFO: renamed from: d */
    Boolean mo24606d();

    /* JADX INFO: renamed from: e */
    List<FilterMeta> mo24607e();

    /* JADX INFO: renamed from: f */
    void mo24608f(List<String> list);

    /* JADX INFO: renamed from: g */
    Boolean mo24609g();

    /* JADX INFO: renamed from: h */
    void mo24610h(List<String> list);

    /* JADX INFO: renamed from: i */
    void mo24611i(Boolean bool);

    /* JADX INFO: renamed from: j */
    void mo24612j(Boolean bool);

    /* JADX INFO: renamed from: k */
    void mo24613k(String str);

    /* JADX INFO: renamed from: l */
    Set<Integer> mo24614l();

    /* JADX INFO: renamed from: m */
    String mo24615m();

    /* JADX INFO: renamed from: r0 */
    String mo24616r0();
}
