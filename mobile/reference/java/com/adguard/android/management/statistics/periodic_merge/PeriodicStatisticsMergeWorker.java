package com.adguard.android.management.statistics.periodic_merge;

import android.content.Context;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p063G2.ContextExtensions;
import p114L3.PeriodicJobFactory;
import p224W3.Respawner;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p411m7.EnumEntries;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p552z7._Ranges;
import p566e1.PeriodicStatisticsMergeJobFactory;
import p566e1.PeriodicStatisticsMergeJobId;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicStatisticsMergeWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/management/statistics/periodic_merge/PeriodicStatisticsMergeWorker;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "Le1/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LL3/b;", DateTokenConverter.CONVERTER_KEY, "()LL3/b;", "", "", "tags", "h", "(Ljava/util/Set;)Le1/b;", "Le7/E;", "f", "()V", "Le1/a;", "k", "Le7/g;", "g", "()Le1/a;", "factory", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicStatisticsMergeWorker extends PeriodicJobWorker<PeriodicStatisticsMergeJobId> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 factory;

    /* JADX INFO: renamed from: com.adguard.android.management.statistics.periodic_merge.PeriodicStatisticsMergeWorker$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4388a extends Lambda implements InterfaceC10177a<PeriodicStatisticsMergeJobFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15714e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4388a(String str) {
            super(0);
            this.f15714e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [e1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PeriodicStatisticsMergeJobFactory invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PeriodicStatisticsMergeJobFactory.class), this.f15714e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicStatisticsMergeWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(workerParams, "workerParams");
        DI di = DI.f41138a;
        this.factory = LazyJVM.m27662b(new C4388a(null));
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: d */
    public PeriodicJobFactory<PeriodicStatisticsMergeJobId> mo16816d() {
        return m16827g();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: f */
    public void mo16818f() {
        Respawner respawner = Respawner.f11701a;
        Context applicationContext = getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        respawner.m12970g(ContextExtensions.m3748a(applicationContext));
    }

    /* JADX INFO: renamed from: g */
    public final PeriodicStatisticsMergeJobFactory m16827g() {
        return (PeriodicStatisticsMergeJobFactory) this.factory.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJobWorker
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PeriodicStatisticsMergeJobId mo16817e(Set<String> tags) {
        Intrinsics3.m34267g(tags, "tags");
        EnumEntries<PeriodicStatisticsMergeJobId> entries = PeriodicStatisticsMergeJobId.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(entries, 10)), 16));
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
