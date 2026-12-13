package com.adguard.mobile.multikit.common.management.periodic_job;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p114L3.JobId;
import p114L3.PeriodicJobFactory;
import p323e7.NoWhenBranchMatchedException;
import p385k3.AndroidVersion;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PeriodicJobWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 #*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u001fB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H$¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H$¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!¨\u0006$"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;", "LL3/a;", "T", "Landroidx/work/Worker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$Result;", "doWork", "()Landroidx/work/ListenableWorker$Result;", "Le7/E;", "onStopped", "()V", "LL3/b;", DateTokenConverter.CONVERTER_KEY, "()LL3/b;", "", "", "tags", "e", "(Ljava/util/Set;)LL3/a;", "f", "", "b", "()Z", "id", "c", "(LL3/a;)Landroidx/work/ListenableWorker$Result;", "a", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "workerThread", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class PeriodicJobWorker<T extends JobId> extends Worker {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f25041j = LoggerFactory.f756a.m1215b(Reflection.m34216b(PeriodicJobWorker.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public volatile Thread workerThread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicJobWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(workerParams, "workerParams");
    }

    /* JADX INFO: renamed from: a */
    public final ListenableWorker.Result m23728a() {
        mo16818f();
        Set<String> tags = getTags();
        Intrinsics3.m34266f(tags, "getTags(...)");
        JobId jobIdMo16817e = mo16817e(tags);
        PeriodicJob periodicJobMo6691a = mo16816d().mo6691a(jobIdMo16817e);
        if (periodicJobMo6691a == null) {
            return mo16815c(jobIdMo16817e);
        }
        if (!mo16814b()) {
            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
            Intrinsics3.m34266f(resultRetry, "retry(...)");
            return resultRetry;
        }
        if (!periodicJobMo6691a.m23731c().invoke().booleanValue()) {
            f25041j.info("Periodic job can't schedule runner. Id: " + jobIdMo16817e.getTag());
            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
            Intrinsics3.m34266f(resultRetry2, "retry(...)");
            return resultRetry2;
        }
        Logger2 logger2 = f25041j;
        logger2.info("Running periodic job with tag " + jobIdMo16817e.getTag());
        JobRunResult jobRunResultM23732d = periodicJobMo6691a.m23732d();
        if (Intrinsics3.m34262b(jobRunResultM23732d, JobRunResult.c.f25045a)) {
            logger2.info("Periodic job with tag " + jobIdMo16817e.getTag() + " completed successfully");
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics3.m34264d(resultSuccess);
            return resultSuccess;
        }
        if (Intrinsics3.m34262b(jobRunResultM23732d, JobRunResult.a.f25043a)) {
            logger2.info("Periodic job with tag " + jobIdMo16817e.getTag() + " failed, retrying with backoff");
            ListenableWorker.Result resultRetry3 = ListenableWorker.Result.retry();
            Intrinsics3.m34264d(resultRetry3);
            return resultRetry3;
        }
        if (Intrinsics3.m34262b(jobRunResultM23732d, JobRunResult.d.f25046a)) {
            logger2.warn("Periodic job with tag " + jobIdMo16817e.getTag() + " timed out, retrying with backoff");
            ListenableWorker.Result resultRetry4 = ListenableWorker.Result.retry();
            Intrinsics3.m34264d(resultRetry4);
            return resultRetry4;
        }
        if (!Intrinsics3.m34262b(jobRunResultM23732d, JobRunResult.b.f25044a)) {
            throw new NoWhenBranchMatchedException();
        }
        logger2.info("Periodic job with tag " + jobIdMo16817e.getTag() + " was interrupted, retrying with backoff");
        ListenableWorker.Result resultRetry5 = ListenableWorker.Result.retry();
        Intrinsics3.m34264d(resultRetry5);
        return resultRetry5;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo16814b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public ListenableWorker.Result mo16815c(T id) {
        Intrinsics3.m34267g(id, "id");
        f25041j.warn("Periodic job was not found. Tags: " + getTags() + ", resolved id: " + id);
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics3.m34266f(resultSuccess, "success(...)");
        return resultSuccess;
    }

    /* JADX INFO: renamed from: d */
    public abstract PeriodicJobFactory<T> mo16816d();

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        this.workerThread = Thread.currentThread();
        try {
            return m23728a();
        } finally {
            this.workerThread = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract T mo16817e(Set<String> tags);

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        String str;
        super.onStopped();
        Logger2 logger2 = f25041j;
        String simpleName = getClass().getSimpleName();
        if (AndroidVersion.f36465a.m33751h()) {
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
            f25041j.error("The error occurred while interrupt workerThread", th);
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo16818f() {
    }
}
