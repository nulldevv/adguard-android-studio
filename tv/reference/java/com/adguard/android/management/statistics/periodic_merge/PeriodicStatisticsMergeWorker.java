package com.adguard.android.management.statistics.periodic_merge;

import android.content.Context;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p129O2.PeriodicJobFactory;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p456u6.EnumEntries;
import p492y2.DI;
import p514Y0.PeriodicStatisticsMergeJobFactory;
import p514Y0.PeriodicStatisticsMergeJobId;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicStatisticsMergeWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/android/management/statistics/periodic_merge/PeriodicStatisticsMergeWorker;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "LY0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LO2/b;", DateTokenConverter.CONVERTER_KEY, "()LO2/b;", "", "", "tags", "h", "(Ljava/util/Set;)LY0/b;", "Lm6/E;", "f", "()V", "LY0/a;", "k", "Lm6/g;", "g", "()LY0/a;", "factory", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicStatisticsMergeWorker extends PeriodicJobWorker<PeriodicStatisticsMergeJobId> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 factory;

    /* JADX INFO: renamed from: com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3574a extends Lambda implements InterfaceC0107a<PeriodicStatisticsMergeJobFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9356e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3574a(String str) {
            super(0);
            this.f9356e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final PeriodicStatisticsMergeJobFactory invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(PeriodicStatisticsMergeJobFactory.class), this.f9356e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicStatisticsMergeWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(workerParams, "workerParams");
        DI di = DI.f21784a;
        this.factory = LazyJVM.m21605a(new C3574a(null));
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: d */
    public PeriodicJobFactory<PeriodicStatisticsMergeJobId> mo10706d() {
        return m10717g();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: f */
    public void mo10708f() {
        Respawner respawner = Respawner.f6781a;
        Context applicationContext = getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        respawner.m8434g(ContextExtensions.m6944a(applicationContext));
    }

    /* JADX INFO: renamed from: g */
    public final PeriodicStatisticsMergeJobFactory m10717g() {
        return (PeriodicStatisticsMergeJobFactory) this.factory.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PeriodicStatisticsMergeJobId mo10707e(Set<String> tags) {
        Intrinsics.m19859f(tags, "tags");
        EnumEntries<PeriodicStatisticsMergeJobId> entries = PeriodicStatisticsMergeJobId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(entries, 10)), 16));
        for (PeriodicStatisticsMergeJobId periodicStatisticsMergeJobId : entries) {
            linkedHashMap.put(periodicStatisticsMergeJobId.getTag(), periodicStatisticsMergeJobId);
        }
        PeriodicStatisticsMergeJobId periodicStatisticsMergeJobId2 = null;
        if (!(!tags.isEmpty())) {
            tags = null;
        }
        if (tags != null) {
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                PeriodicStatisticsMergeJobId periodicStatisticsMergeJobId3 = (PeriodicStatisticsMergeJobId) linkedHashMap.get((String) it.next());
                if (periodicStatisticsMergeJobId3 != null) {
                    periodicStatisticsMergeJobId2 = periodicStatisticsMergeJobId3;
                    break;
                }
            }
            if (periodicStatisticsMergeJobId2 != null) {
                return periodicStatisticsMergeJobId2;
            }
        }
        return PeriodicStatisticsMergeJobId.Unknown;
    }
}
