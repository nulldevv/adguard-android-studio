package p018C;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.flm.protobuf.ActiveRulesInfoRaw;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import java.util.List;
import p352k2.FlmAdapters;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C.d, reason: use source file name */
/* JADX INFO: compiled from: FlmFilterCrudDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0014\u0010\tJ#\u0010\u0015\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"LC/d;", "", "Lk2/d;", "adapters", "<init>", "(Lk2/d;)V", "", "Lcom/adguard/flm/protobuf/StoredFilterMetadata;", "e", "()Ljava/util/List;", "", "ids", "", "isEnabled", "", "b", "(Ljava/util/List;Z)J", "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;", "c", "(Ljava/util/List;)Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "a", "filterId", "", "filePath", "g", "(ILjava/lang/String;)Z", "f", "Lk2/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmFilterCrudDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FlmAdapters adapters;

    public FlmFilterCrudDelegate(FlmAdapters adapters) {
        Intrinsics.m19859f(adapters, "adapters");
        this.adapters = adapters;
    }

    /* JADX INFO: renamed from: a */
    public final long m457a(List<Integer> ids, boolean isEnabled) {
        Intrinsics.m19859f(ids, "ids");
        Long lEnableFilterLists = this.adapters.getDns().enableFilterLists(ids, isEnabled);
        if (lEnableFilterLists != null) {
            return lEnableFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final long m458b(List<Integer> ids, boolean isEnabled) {
        Intrinsics.m19859f(ids, "ids");
        Long lEnableFilterLists = this.adapters.getStandard().enableFilterLists(ids, isEnabled);
        if (lEnableFilterLists != null) {
            return lEnableFilterLists.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final List<ActiveRulesInfoRaw> m459c(List<Integer> ids) {
        Intrinsics.m19859f(ids, "ids");
        return this.adapters.getStandard().getActiveRulesRaw(ids);
    }

    /* JADX INFO: renamed from: d */
    public final List<StoredFilterMetadata> m460d() {
        List<StoredFilterMetadata> storedFiltersMetadata = this.adapters.getDns().getStoredFiltersMetadata();
        return storedFiltersMetadata == null ? Collections5.m22325m() : storedFiltersMetadata;
    }

    /* JADX INFO: renamed from: e */
    public final List<StoredFilterMetadata> m461e() {
        List<StoredFilterMetadata> storedFiltersMetadata = this.adapters.getStandard().getStoredFiltersMetadata();
        return storedFiltersMetadata == null ? Collections5.m22325m() : storedFiltersMetadata;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m462f(int filterId, String filePath) {
        Intrinsics.m19859f(filePath, "filePath");
        return this.adapters.getDns().saveRulesToFileBlob(filterId, filePath);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m463g(int filterId, String filePath) {
        Intrinsics.m19859f(filePath, "filePath");
        return this.adapters.getStandard().saveRulesToFileBlob(filterId, filePath);
    }
}
