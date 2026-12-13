package com.adguard.mobile.multikit.common.management.periodic_job;

import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.PeriodicWorkRequest;
import androidx.work.Worker;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p114L3.JobId;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b, reason: use source file name */
/* JADX INFO: compiled from: PeriodicJob.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 /2\u00020\u0001:\u0001\u001bB\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010\u0012\u001e\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R,\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b%\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&¨\u00060"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "", "LL3/a;", "id", "Ljava/lang/Class;", "Landroidx/work/Worker;", "workerClass", "", "periodicInterval", "flexInterval", "Lkotlin/Function1;", "Landroidx/work/Constraints$Builder;", "constraints", "Landroidx/work/PeriodicWorkRequest$Builder;", "Le7/E;", "configureBuilder", "Lkotlin/Function0;", "runBeforeJobRunner", "", "jobRunner", "canScheduleRunner", "canRun", "<init>", "(LL3/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;)V", "Lcom/adguard/mobile/multikit/common/management/periodic_job/a;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/mobile/multikit/common/management/periodic_job/a;", "e", "()Le7/E;", "a", "()Z", "b", "()Landroidx/work/PeriodicWorkRequest$Builder;", "LL3/a;", "getId", "()LL3/a;", "Lkotlin/jvm/functions/Function1;", "c", "Lt7/a;", "f", "()Lt7/a;", "Landroidx/work/Constraints;", "g", "Landroidx/work/Constraints;", "actualConstraints", "h", "createBuilder", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class PeriodicJob {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f25048j = LoggerFactory.f756a.m1215b(Reflection.m34216b(PeriodicJob.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JobId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<PeriodicWorkRequest.Builder, Unit> configureBuilder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<Unit> runBeforeJobRunner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Function1<? super Boolean, Unit>, Unit> jobRunner;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> canScheduleRunner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> canRun;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Constraints actualConstraints;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC10177a<PeriodicWorkRequest.Builder> createBuilder;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$a */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/work/Constraints$Builder;", "a", "(Landroidx/work/Constraints$Builder;)Landroidx/work/Constraints$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Constraints.Builder, Constraints.Builder> {

        /* JADX INFO: renamed from: e */
        public static final a f25057e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Constraints.Builder invoke(Constraints.Builder builder) {
            Intrinsics3.m34267g(builder, "$this$null");
            return builder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$b */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/work/PeriodicWorkRequest$Builder;", "Le7/E;", "a", "(Landroidx/work/PeriodicWorkRequest$Builder;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<PeriodicWorkRequest.Builder, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f25058e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23735a(PeriodicWorkRequest.Builder builder) {
            Intrinsics3.m34267g(builder, "$this$null");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PeriodicWorkRequest.Builder builder) {
            m23735a(builder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$c */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f25059e = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$d */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final d f25060e = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$f */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroidx/work/PeriodicWorkRequest$Builder;", "a", "()Landroidx/work/PeriodicWorkRequest$Builder;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<PeriodicWorkRequest.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Class<? extends Worker> f25061e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f25062i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f25063j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Class<? extends Worker> cls, long j10, long j11) {
            super(0);
            this.f25061e = cls;
            this.f25062i = j10;
            this.f25063j = j11;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PeriodicWorkRequest.Builder invoke() {
            Class<? extends Worker> cls = this.f25061e;
            long j10 = this.f25062i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return new PeriodicWorkRequest.Builder(cls, j10, timeUnit, this.f25063j, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$g */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "jobResult", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref4<JobRunResult> f25064e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f25065i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref4<JobRunResult> ref4, CountDownLatch countDownLatch) {
            super(1);
            this.f25064e = ref4;
            this.f25065i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m23737a(boolean z9) {
            this.f25064e.f36707e = z9 ? JobRunResult.c.f25045a : JobRunResult.a.f25043a;
            this.f25065i.countDown();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m23737a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PeriodicJob(JobId id, Class<? extends Worker> workerClass, long j10, long j11, Function1<? super Constraints.Builder, Constraints.Builder> constraints, Function1<? super PeriodicWorkRequest.Builder, Unit> configureBuilder, InterfaceC10177a<Unit> interfaceC10177a, Function1<? super Function1<? super Boolean, Unit>, Unit> jobRunner, InterfaceC10177a<Boolean> canScheduleRunner, InterfaceC10177a<Boolean> canRun) {
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(workerClass, "workerClass");
        Intrinsics3.m34267g(constraints, "constraints");
        Intrinsics3.m34267g(configureBuilder, "configureBuilder");
        Intrinsics3.m34267g(jobRunner, "jobRunner");
        Intrinsics3.m34267g(canScheduleRunner, "canScheduleRunner");
        Intrinsics3.m34267g(canRun, "canRun");
        this.id = id;
        this.configureBuilder = configureBuilder;
        this.runBeforeJobRunner = interfaceC10177a;
        this.jobRunner = jobRunner;
        this.canScheduleRunner = canScheduleRunner;
        this.canRun = canRun;
        this.actualConstraints = constraints.invoke(new Constraints.Builder()).build();
        this.createBuilder = new f(workerClass, j10, j11);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23729a() {
        return this.canScheduleRunner.invoke().booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public final PeriodicWorkRequest.Builder m23730b() {
        PeriodicWorkRequest.Builder builderInvoke = this.createBuilder.invoke();
        builderInvoke.addTag(this.id.getTag());
        builderInvoke.setConstraints(this.actualConstraints);
        builderInvoke.setBackoffCriteria(BackoffPolicy.LINEAR, 600L, TimeUnit.SECONDS);
        this.configureBuilder.invoke(builderInvoke);
        return builderInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Boolean> m23731c() {
        return this.canRun;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.adguard.mobile.multikit.common.management.periodic_job.a, com.adguard.mobile.multikit.common.management.periodic_job.a$a] */
    /* JADX INFO: renamed from: d */
    public final JobRunResult m23732d() {
        ?? r10 = JobRunResult.a.f25043a;
        Logger2 logger2 = f25048j;
        try {
            logger2.debug("The '" + this.id.getTag() + "' job has been started");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref4 ref4 = new Ref4();
            ref4.f36707e = r10;
            this.jobRunner.invoke(new g(ref4, countDownLatch));
            try {
                JobRunResult jobRunResult = countDownLatch.await(9L, TimeUnit.MINUTES) ? (JobRunResult) ref4.f36707e : JobRunResult.d.f25046a;
                logger2.debug("The '" + this.id.getTag() + "' job has been finished with result: " + jobRunResult);
                return jobRunResult;
            } catch (InterruptedException unused) {
                f25048j.info("The '" + this.id.getTag() + "' job has been interrupted");
                return JobRunResult.b.f25044a;
            }
        } catch (Throwable th) {
            logger2.error("The error occurred while running a job with ID '" + this.id.getTag() + "'", th);
            return r10;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Unit m23733e() {
        InterfaceC10177a<Unit> interfaceC10177a = this.runBeforeJobRunner;
        if (interfaceC10177a == null) {
            return null;
        }
        interfaceC10177a.invoke();
        return Unit.f31232a;
    }

    public /* synthetic */ PeriodicJob(JobId jobId, Class cls, long j10, long j11, Function1 function1, Function1 function2, InterfaceC10177a interfaceC10177a, Function1 function3, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jobId, cls, j10, j11, (i10 & 16) != 0 ? a.f25057e : function1, (i10 & 32) != 0 ? b.f25058e : function2, (i10 & 64) != 0 ? null : interfaceC10177a, function3, (i10 & 256) != 0 ? c.f25059e : interfaceC10177a2, (i10 & 512) != 0 ? d.f25060e : interfaceC10177a3);
    }
}
