package com.adguard.mobile.multikit.common.management.periodic_job;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import p129O2.JobId;
import p129O2.PeriodicJobFactory;
import p376m6.NoWhenBranchMatchedException;
import p382n2.AndroidVersion;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicJobWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 #*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u001fB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H$¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H$¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006$"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "LO2/a;", "T", "Landroidx/work/Worker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "Lm6/E;", "onStopped", "()V", "LO2/b;", DateTokenConverter.CONVERTER_KEY, "()LO2/b;", "", "", "tags", "e", "(Ljava/util/Set;)LO2/a;", "f", "", "b", "()Z", "id", "c", "(LO2/a;)Landroidx/work/ListenableWorker$Result;", "a", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "workerThread", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class PeriodicJobWorker<T extends JobId> extends Worker {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f10725j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PeriodicJobWorker.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile Thread workerThread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicJobWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(workerParams, "workerParams");
    }

    /* JADX INFO: renamed from: a */
    public final ListenableWorker.Result m11805a() {
        mo10708f();
        Set<String> tags = getTags();
        Intrinsics.m19858e(tags, "getTags(...)");
        JobId jobIdMo10707e = mo10707e(tags);
        PeriodicJob periodicJobMo715a = mo10706d().mo715a(jobIdMo10707e);
        if (periodicJobMo715a == null) {
            return mo10705c(jobIdMo10707e);
        }
        if (!mo10704b()) {
            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
            Intrinsics.m19858e(resultRetry, "retry(...)");
            return resultRetry;
        }
        if (!periodicJobMo715a.m11808c().invoke().booleanValue()) {
            f10725j.info("Periodic job can't schedule runner. Id: " + jobIdMo10707e.getTag());
            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
            Intrinsics.m19858e(resultRetry2, "retry(...)");
            return resultRetry2;
        }
        Logger2 logger2 = f10725j;
        logger2.info("Running periodic job with tag " + jobIdMo10707e.getTag());
        JobRunResult jobRunResultM11809d = periodicJobMo715a.m11809d();
        if (Intrinsics.m19854a(jobRunResultM11809d, JobRunResult.c.f10729a)) {
            logger2.info("Periodic job with tag " + jobIdMo10707e.getTag() + " completed successfully");
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.m19856c(resultSuccess);
            return resultSuccess;
        }
        if (Intrinsics.m19854a(jobRunResultM11809d, JobRunResult.a.f10727a)) {
            logger2.info("Periodic job with tag " + jobIdMo10707e.getTag() + " failed, retrying with backoff");
            ListenableWorker.Result resultRetry3 = ListenableWorker.Result.retry();
            Intrinsics.m19856c(resultRetry3);
            return resultRetry3;
        }
        if (Intrinsics.m19854a(jobRunResultM11809d, JobRunResult.d.f10730a)) {
            logger2.warn("Periodic job with tag " + jobIdMo10707e.getTag() + " timed out, retrying with backoff");
            ListenableWorker.Result resultRetry4 = ListenableWorker.Result.retry();
            Intrinsics.m19856c(resultRetry4);
            return resultRetry4;
        }
        if (!Intrinsics.m19854a(jobRunResultM11809d, JobRunResult.b.f10728a)) {
            throw new NoWhenBranchMatchedException();
        }
        logger2.info("Periodic job with tag " + jobIdMo10707e.getTag() + " was interrupted, retrying with backoff");
        ListenableWorker.Result resultRetry5 = ListenableWorker.Result.retry();
        Intrinsics.m19856c(resultRetry5);
        return resultRetry5;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo10704b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public ListenableWorker.Result mo10705c(T id) {
        Intrinsics.m19859f(id, "id");
        f10725j.warn("Periodic job was not found. Tags: " + getTags() + ", resolved id: " + id);
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.m19858e(resultSuccess, "success(...)");
        return resultSuccess;
    }

    /* JADX INFO: renamed from: d */
    public abstract PeriodicJobFactory<T> mo10706d();

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        this.workerThread = Thread.currentThread();
        try {
            return m11805a();
        } finally {
            this.workerThread = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract T mo10707e(Set<String> tags);

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        String str;
        super.onStopped();
        Logger2 logger2 = f10725j;
        String simpleName = getClass().getSimpleName();
        if (AndroidVersion.f18740a.m21835h()) {
            str = " Stop reason: " + getStopReason();
        } else {
            str = "";
        }
        logger2.warn(simpleName + " stopped by system." + str);
        try {
            Thread thread = this.workerThread;
            if (thread != null) {
                thread.interrupt();
            }
        } catch (Throwable th) {
            f10725j.error("The error occurred while interrupt workerThread", th);
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo10708f() {
    }
}
