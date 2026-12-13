package p401p1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import java.util.Set;
import p036E.FilterEventType;
import p036E.FilterRequestOrigin;
import p036E.FilterRequestType;
import p332i2.ResourceType;
import p411q1.PersistentFilteringLogData;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p1.c, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R$\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R$\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R$\u0010+\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\u001e\u00101\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, m19802d2 = {"Lp1/c;", "", "", "limit", TypedValues.Cycle.S_WAVE_OFFSET, "", "Lq1/g;", "j", "(II)Ljava/util/List;", "", "ids", "Lm6/E;", "h", "(Ljava/util/List;)V", "list", "k", "a", "()V", "", "LE/g;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/Set;", "setFilterRequestsTypes", "(Ljava/util/Set;)V", "filterRequestsTypes", "LE/f;", DateTokenConverter.CONVERTER_KEY, "setFilterRequestsOrigins", "filterRequestsOrigins", "LE/e;", "l", "setFilterEventTypes", "filterEventTypes", "Li2/a;", "e", "setFilterResourceTypes", "filterResourceTypes", "", "f", "c", "filterApps", "g", "setFilterCompanies", "filterCompanies", "", "b", "()Ljava/lang/Boolean;", "setShowUniqueUrlsOnly", "(Ljava/lang/Boolean;)V", "showUniqueUrlsOnly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface FilteringLogStorage {
    /* JADX INFO: renamed from: a */
    void mo22908a();

    /* JADX INFO: renamed from: b */
    Boolean mo22909b();

    /* JADX INFO: renamed from: c */
    void mo22910c(Set<String> set);

    /* JADX INFO: renamed from: d */
    Set<FilterRequestOrigin> mo22911d();

    /* JADX INFO: renamed from: e */
    Set<ResourceType> mo22912e();

    /* JADX INFO: renamed from: f */
    Set<String> mo22913f();

    /* JADX INFO: renamed from: g */
    Set<String> mo22914g();

    /* JADX INFO: renamed from: h */
    void mo22915h(List<Long> ids);

    /* JADX INFO: renamed from: i */
    Set<FilterRequestType> mo22916i();

    /* JADX INFO: renamed from: j */
    List<PersistentFilteringLogData> mo22917j(int limit, int offset);

    /* JADX INFO: renamed from: k */
    void mo22918k(List<PersistentFilteringLogData> list);

    /* JADX INFO: renamed from: l */
    Set<FilterEventType> mo22919l();
}
