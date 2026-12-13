package p514Y0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import p129O2.JobId;
import p129O2.PeriodicJobManager;
import p431s1.Configurations;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y0.c, reason: use source file name */
/* JADX INFO: compiled from: PeriodicStatisticsMergeManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m19802d2 = {"LY0/c;", "LO2/c;", "LY0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/a;", "configurations", "LY0/a;", "jobFactory", "<init>", "(Landroid/content/Context;Ls1/a;LY0/a;)V", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicStatisticsMergeManager extends PeriodicJobManager<PeriodicStatisticsMergeJobId> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicStatisticsMergeManager(Context context, Configurations configurations, PeriodicStatisticsMergeJobFactory jobFactory) {
        super(context, configurations.getAppVersion(), jobFactory);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(jobFactory, "jobFactory");
    }

    /* JADX INFO: renamed from: h */
    public final void m8101h() throws ExecutionException, InterruptedException {
        PeriodicStatisticsMergeJobId[] periodicStatisticsMergeJobIdArr = (PeriodicStatisticsMergeJobId[]) PeriodicStatisticsMergeJobId.getEntries().toArray(new PeriodicStatisticsMergeJobId[0]);
        m4715b((JobId[]) Arrays.copyOf(periodicStatisticsMergeJobIdArr, periodicStatisticsMergeJobIdArr.length));
    }

    /* JADX INFO: renamed from: i */
    public final void m8102i() {
        m4720g(PeriodicStatisticsMergeJobId.MergeStatistics);
    }
}
