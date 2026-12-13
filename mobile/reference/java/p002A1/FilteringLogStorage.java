package p002A1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import java.util.Set;
import p012B1.PersistentFilteringLogData;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p308d3.ResourceType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A1.c, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R$\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R$\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R$\u0010+\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\u001e\u00101\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, m34209d2 = {"LA1/c;", "", "", "limit", TypedValues.Cycle.S_WAVE_OFFSET, "", "LB1/g;", "X2", "(II)Ljava/util/List;", "", "ids", "Le7/E;", "V2", "(Ljava/util/List;)V", "list", "Y2", "L1", "()V", "", "LG/g;", "W2", "()Ljava/util/Set;", "a3", "(Ljava/util/Set;)V", "filterRequestsTypes", "LG/f;", "T2", "Z2", "filterRequestsOrigins", "LG/e;", "S2", "O2", "filterEventTypes", "Ld3/a;", "R0", "e2", "filterResourceTypes", "", "U0", "D", "filterApps", "K1", "c2", "filterCompanies", "", "z", "()Ljava/lang/Boolean;", "U2", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FilteringLogStorage {
    /* JADX INFO: renamed from: D */
    void mo32D(Set<String> set);

    /* JADX INFO: renamed from: K1 */
    Set<String> mo33K1();

    /* JADX INFO: renamed from: L1 */
    void mo34L1();

    /* JADX INFO: renamed from: O2 */
    void mo35O2(Set<? extends FilterEventType> set);

    /* JADX INFO: renamed from: R0 */
    Set<ResourceType> mo36R0();

    /* JADX INFO: renamed from: S2 */
    Set<FilterEventType> mo37S2();

    /* JADX INFO: renamed from: T2 */
    Set<FilterRequestOrigin> mo38T2();

    /* JADX INFO: renamed from: U0 */
    Set<String> mo39U0();

    /* JADX INFO: renamed from: U2 */
    void mo40U2(Boolean bool);

    /* JADX INFO: renamed from: V2 */
    void mo41V2(List<Long> ids);

    /* JADX INFO: renamed from: W2 */
    Set<FilterRequestType> mo42W2();

    /* JADX INFO: renamed from: X2 */
    List<PersistentFilteringLogData> mo43X2(int limit, int offset);

    /* JADX INFO: renamed from: Y2 */
    void mo44Y2(List<PersistentFilteringLogData> list);

    /* JADX INFO: renamed from: Z2 */
    void mo45Z2(Set<? extends FilterRequestOrigin> set);

    /* JADX INFO: renamed from: a3 */
    void mo46a3(Set<? extends FilterRequestType> set);

    /* JADX INFO: renamed from: c2 */
    void mo47c2(Set<String> set);

    /* JADX INFO: renamed from: e2 */
    void mo48e2(Set<? extends ResourceType> set);

    /* JADX INFO: renamed from: z */
    Boolean mo49z();
}
