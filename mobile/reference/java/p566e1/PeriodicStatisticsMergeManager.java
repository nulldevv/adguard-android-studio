package p566e1;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import p032D1.Configurations;
import p114L3.JobId;
import p114L3.PeriodicJobManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e1.c, reason: use source file name */
/* JADX INFO: compiled from: PeriodicStatisticsMergeManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m34209d2 = {"Le1/c;", "LL3/c;", "Le1/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/a;", "configurations", "Le1/a;", "jobFactory", "<init>", "(Landroid/content/Context;LD1/a;Le1/a;)V", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicStatisticsMergeManager extends PeriodicJobManager<PeriodicStatisticsMergeJobId> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicStatisticsMergeManager(Context context, Configurations configurations, PeriodicStatisticsMergeJobFactory jobFactory) {
        super(context, configurations.getAppVersion(), jobFactory);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(jobFactory, "jobFactory");
    }

    /* JADX INFO: renamed from: h */
    public final void m27575h() throws ExecutionException, InterruptedException {
        PeriodicStatisticsMergeJobId[] periodicStatisticsMergeJobIdArr = (PeriodicStatisticsMergeJobId[]) PeriodicStatisticsMergeJobId.getEntries().toArray(new PeriodicStatisticsMergeJobId[0]);
        m7684b((JobId[]) Arrays.copyOf(periodicStatisticsMergeJobIdArr, periodicStatisticsMergeJobIdArr.length));
    }

    /* JADX INFO: renamed from: i */
    public final void m27576i() {
        m7689g(PeriodicStatisticsMergeJobId.MergeStatistics);
    }
}
