package p060G;

import java.util.Set;
import p308d3.ResourceType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: G.m, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogFilterSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\rR\u001c\u0010%\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0004\"\u0004\b#\u0010$¨\u0006&"}, m34209d2 = {"LG/m;", "", "", "C7", "()Z", "Le7/E;", "N6", "()V", "", "LG/g;", "T9", "()Ljava/util/Set;", "o7", "(Ljava/util/Set;)V", "filterRequestTypes", "LG/f;", "A5", "s6", "filterRequestOrigins", "LG/e;", "S2", "O2", "filterEventTypes", "Ld3/a;", "R0", "e2", "filterResourceTypes", "", "U0", "D", "filterApps", "K1", "c2", "filterCompanies", "z", "fa", "(Z)V", "showUniqueUrlsOnly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FilteringLogFilterSettings {
    /* JADX INFO: renamed from: A5 */
    Set<FilterRequestOrigin> mo3544A5();

    /* JADX INFO: renamed from: C7 */
    boolean mo3545C7();

    /* JADX INFO: renamed from: D */
    void mo3546D(Set<String> set);

    /* JADX INFO: renamed from: K1 */
    Set<String> mo3547K1();

    /* JADX INFO: renamed from: N6 */
    void mo3548N6();

    /* JADX INFO: renamed from: O2 */
    void mo3549O2(Set<? extends FilterEventType> set);

    /* JADX INFO: renamed from: R0 */
    Set<ResourceType> mo3550R0();

    /* JADX INFO: renamed from: S2 */
    Set<FilterEventType> mo3551S2();

    /* JADX INFO: renamed from: T9 */
    Set<FilterRequestType> mo3552T9();

    /* JADX INFO: renamed from: U0 */
    Set<String> mo3553U0();

    /* JADX INFO: renamed from: c2 */
    void mo3554c2(Set<String> set);

    /* JADX INFO: renamed from: e2 */
    void mo3555e2(Set<? extends ResourceType> set);

    /* JADX INFO: renamed from: fa */
    void mo3556fa(boolean z9);

    /* JADX INFO: renamed from: o7 */
    void mo3557o7(Set<? extends FilterRequestType> set);

    /* JADX INFO: renamed from: s6 */
    void mo3558s6(Set<? extends FilterRequestOrigin> set);

    /* JADX INFO: renamed from: z */
    boolean mo3559z();
}
