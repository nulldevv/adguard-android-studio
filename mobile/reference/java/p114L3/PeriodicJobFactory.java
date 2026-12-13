package p114L3;

import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import p114L3.JobId;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L3.b, reason: use source file name */
/* JADX INFO: compiled from: PeriodicJobFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LL3/b;", "LL3/a;", "T", "", "id", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "a", "(LL3/a;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PeriodicJobFactory<T extends JobId> {
    /* JADX INFO: renamed from: a */
    PeriodicJob mo6691a(T id);
}
