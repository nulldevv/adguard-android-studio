package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p427o1.DnsFilterMeta;
import p438p1.Filter2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.i, reason: use source file name */
/* JADX INFO: compiled from: DnsFiltersStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0007R$\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0005\"\u0004\b\u0018\u0010\u0007¨\u0006\u001a"}, m34209d2 = {"LE1/i;", "", "", "Lp1/a;", "b", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "Lo1/a;", "e", "setMetaList", "metaList", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "h", "(Ljava/lang/Boolean;)V", "userFiltersEnabled", "", "a", "f", "allUserRules", "c", "g", "disabledUserRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DnsFiltersStorage {
    /* JADX INFO: renamed from: a */
    List<String> mo2549a();

    /* JADX INFO: renamed from: b */
    List<Filter2> mo2550b();

    /* JADX INFO: renamed from: c */
    List<String> mo2551c();

    /* JADX INFO: renamed from: d */
    Boolean mo2552d();

    /* JADX INFO: renamed from: e */
    List<DnsFilterMeta> mo2553e();

    /* JADX INFO: renamed from: f */
    void mo2554f(List<String> list);

    /* JADX INFO: renamed from: g */
    void mo2555g(List<String> list);

    /* JADX INFO: renamed from: h */
    void mo2556h(Boolean bool);
}
