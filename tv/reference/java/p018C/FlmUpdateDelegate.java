package p018C;

import com.adguard.flm.protobuf.PullMetadataResult;
import com.adguard.flm.protobuf.UpdateResult;
import java.util.List;
import p352k2.FlmAdapters;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C.f, reason: use source file name */
/* JADX INFO: compiled from: FlmUpdateDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ;\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u0016\u001a\u0004\u0018\u00010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LC/f;", "", "Lk2/d;", "adapters", "<init>", "(Lk2/d;)V", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "b", "()Lcom/adguard/flm/protobuf/PullMetadataResult;", "a", "", "", "ids", "", "ignoreFiltersExpiration", "looseTimeout", "ignoreFiltersStatus", "Lcom/adguard/flm/protobuf/UpdateResult;", "g", "(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "c", "(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "e", "Lk2/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FlmUpdateDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FlmAdapters adapters;

    public FlmUpdateDelegate(FlmAdapters adapters) {
        Intrinsics.m19859f(adapters, "adapters");
        this.adapters = adapters;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ UpdateResult m473d(FlmUpdateDelegate flmUpdateDelegate, boolean z9, int i9, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m478c(z9, i9, z10);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ UpdateResult m474f(FlmUpdateDelegate flmUpdateDelegate, List list, boolean z9, int i9, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m479e(list, z9, i9, z10);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ UpdateResult m475h(FlmUpdateDelegate flmUpdateDelegate, List list, boolean z9, int i9, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m480g(list, z9, i9, z10);
    }

    /* JADX INFO: renamed from: a */
    public final PullMetadataResult m476a() {
        return this.adapters.getDns().pullMetadata();
    }

    /* JADX INFO: renamed from: b */
    public final PullMetadataResult m477b() {
        return this.adapters.getStandard().pullMetadata();
    }

    /* JADX INFO: renamed from: c */
    public final UpdateResult m478c(boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        return this.adapters.getDns().updateFilters(ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }

    /* JADX INFO: renamed from: e */
    public final UpdateResult m479e(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        Intrinsics.m19859f(ids, "ids");
        return this.adapters.getDns().updateFiltersByIds(ids, ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }

    /* JADX INFO: renamed from: g */
    public final UpdateResult m480g(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        Intrinsics.m19859f(ids, "ids");
        return this.adapters.getStandard().updateFiltersByIds(ids, ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }
}
