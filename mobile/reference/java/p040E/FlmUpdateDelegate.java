package p040E;

import com.adguard.flm.protobuf.PullMetadataResult;
import com.adguard.flm.protobuf.UpdateResult;
import java.util.List;
import p330f3.FlmAdapters;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E.f, reason: use source file name */
/* JADX INFO: compiled from: FlmUpdateDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ;\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u0016\u001a\u0004\u0018\u00010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LE/f;", "", "Lf3/d;", "adapters", "<init>", "(Lf3/d;)V", "Lcom/adguard/flm/protobuf/PullMetadataResult;", "b", "()Lcom/adguard/flm/protobuf/PullMetadataResult;", "a", "", "", "ids", "", "ignoreFiltersExpiration", "looseTimeout", "ignoreFiltersStatus", "Lcom/adguard/flm/protobuf/UpdateResult;", "g", "(Ljava/util/List;ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "c", "(ZIZ)Lcom/adguard/flm/protobuf/UpdateResult;", "e", "Lf3/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FlmUpdateDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FlmAdapters adapters;

    public FlmUpdateDelegate(FlmAdapters adapters) {
        Intrinsics3.m34267g(adapters, "adapters");
        this.adapters = adapters;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ UpdateResult m2178d(FlmUpdateDelegate flmUpdateDelegate, boolean z9, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m2183c(z9, i10, z10);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ UpdateResult m2179f(FlmUpdateDelegate flmUpdateDelegate, List list, boolean z9, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m2184e(list, z9, i10, z10);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ UpdateResult m2180h(FlmUpdateDelegate flmUpdateDelegate, List list, boolean z9, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return flmUpdateDelegate.m2185g(list, z9, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public final PullMetadataResult m2181a() {
        return this.adapters.getDns().pullMetadata();
    }

    /* JADX INFO: renamed from: b */
    public final PullMetadataResult m2182b() {
        return this.adapters.getStandard().pullMetadata();
    }

    /* JADX INFO: renamed from: c */
    public final UpdateResult m2183c(boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        return this.adapters.getDns().updateFilters(ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }

    /* JADX INFO: renamed from: e */
    public final UpdateResult m2184e(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        Intrinsics3.m34267g(ids, "ids");
        return this.adapters.getDns().updateFiltersByIds(ids, ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }

    /* JADX INFO: renamed from: g */
    public final UpdateResult m2185g(List<Integer> ids, boolean ignoreFiltersExpiration, int looseTimeout, boolean ignoreFiltersStatus) {
        Intrinsics3.m34267g(ids, "ids");
        return this.adapters.getStandard().updateFiltersByIds(ids, ignoreFiltersExpiration, looseTimeout, ignoreFiltersStatus);
    }
}
