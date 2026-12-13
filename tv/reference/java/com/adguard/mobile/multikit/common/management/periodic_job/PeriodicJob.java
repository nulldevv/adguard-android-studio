package com.adguard.mobile.multikit.common.management.periodic_job;

import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.PeriodicWorkRequest;
import androidx.work.Worker;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p016B6.InterfaceC0107a;
import p129O2.JobId;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b, reason: use source file name */
/* JADX INFO: compiled from: PeriodicJob.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 /2\u00020\u0001:\u0001\u001bB\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010\u0012\u001e\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\"\u0010#R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R,\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\n\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b%\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&¨\u00060"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "", "LO2/a;", "id", "Ljava/lang/Class;", "Landroidx/work/Worker;", "workerClass", "", "periodicInterval", "flexInterval", "Lkotlin/Function1;", "Landroidx/work/Constraints$Builder;", "constraints", "Landroidx/work/PeriodicWorkRequest$Builder;", "Lm6/E;", "configureBuilder", "Lkotlin/Function0;", "runBeforeJobRunner", "", "jobRunner", "canScheduleRunner", "canRun", "<init>", "(LO2/a;Ljava/lang/Class;JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/functions/Function1;LB6/a;LB6/a;)V", "Lcom/adguard/mobile/multikit/common/management/periodic_job/a;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/mobile/multikit/common/management/periodic_job/a;", "e", "()Lm6/E;", "a", "()Z", "b", "()Landroidx/work/PeriodicWorkRequest$Builder;", "LO2/a;", "getId", "()LO2/a;", "Lkotlin/jvm/functions/Function1;", "c", "LB6/a;", "f", "()LB6/a;", "Landroidx/work/Constraints;", "g", "Landroidx/work/Constraints;", "actualConstraints", "h", "createBuilder", IntegerTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class PeriodicJob {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f10732j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PeriodicJob.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JobId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<PeriodicWorkRequest.Builder, Unit> configureBuilder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> runBeforeJobRunner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Function1<? super Boolean, Unit>, Unit> jobRunner;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> canScheduleRunner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> canRun;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Constraints actualConstraints;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC0107a<PeriodicWorkRequest.Builder> createBuilder;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$a */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroidx/work/Constraints$Builder;", "a", "(Landroidx/work/Constraints$Builder;)Landroidx/work/Constraints$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Constraints.Builder, Constraints.Builder> {

        /* JADX INFO: renamed from: e */
        public static final a f10741e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Constraints.Builder invoke(Constraints.Builder builder) {
            Intrinsics.m19859f(builder, "$this$null");
            return builder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$b */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/work/PeriodicWorkRequest$Builder;", "Lm6/E;", "a", "(Landroidx/work/PeriodicWorkRequest$Builder;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<PeriodicWorkRequest.Builder, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f10742e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11812a(PeriodicWorkRequest.Builder builder) {
            Intrinsics.m19859f(builder, "$this$null");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PeriodicWorkRequest.Builder builder) {
            m11812a(builder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$c */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f10743e = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$d */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final d f10744e = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$f */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroidx/work/PeriodicWorkRequest$Builder;", "a", "()Landroidx/work/PeriodicWorkRequest$Builder;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<PeriodicWorkRequest.Builder> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Class<? extends Worker> f10745e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f10746i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f10747j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Class<? extends Worker> cls, long j9, long j10) {
            super(0);
            this.f10745e = cls;
            this.f10746i = j9;
            this.f10747j = j10;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PeriodicWorkRequest.Builder invoke() {
            Class<? extends Worker> cls = this.f10745e;
            long j9 = this.f10746i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return new PeriodicWorkRequest.Builder(cls, j9, timeUnit, this.f10747j, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.management.periodic_job.b$g */
    /* JADX INFO: compiled from: PeriodicJob.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "jobResult", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref3<JobRunResult> f10748e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f10749i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref3<JobRunResult> ref3, CountDownLatch countDownLatch) {
            super(1);
            this.f10748e = ref3;
            this.f10749i = countDownLatch;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m11814a(boolean z9) {
            this.f10748e.f16745e = z9 ? JobRunResult.c.f10729a : JobRunResult.a.f10727a;
            this.f10749i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11814a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PeriodicJob(JobId id, Class<? extends Worker> workerClass, long j9, long j10, Function1<? super Constraints.Builder, Constraints.Builder> constraints, Function1<? super PeriodicWorkRequest.Builder, Unit> configureBuilder, InterfaceC0107a<Unit> interfaceC0107a, Function1<? super Function1<? super Boolean, Unit>, Unit> jobRunner, InterfaceC0107a<Boolean> canScheduleRunner, InterfaceC0107a<Boolean> canRun) {
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(workerClass, "workerClass");
        Intrinsics.m19859f(constraints, "constraints");
        Intrinsics.m19859f(configureBuilder, "configureBuilder");
        Intrinsics.m19859f(jobRunner, "jobRunner");
        Intrinsics.m19859f(canScheduleRunner, "canScheduleRunner");
        Intrinsics.m19859f(canRun, "canRun");
        this.id = id;
        this.configureBuilder = configureBuilder;
        this.runBeforeJobRunner = interfaceC0107a;
        this.jobRunner = jobRunner;
        this.canScheduleRunner = canScheduleRunner;
        this.canRun = canRun;
        this.actualConstraints = constraints.invoke(new Constraints.Builder()).build();
        this.createBuilder = new f(workerClass, j9, j10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11806a() {
        return this.canScheduleRunner.invoke().booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public final PeriodicWorkRequest.Builder m11807b() {
        PeriodicWorkRequest.Builder builderInvoke = this.createBuilder.invoke();
        builderInvoke.addTag(this.id.getTag());
        builderInvoke.setConstraints(this.actualConstraints);
        builderInvoke.setBackoffCriteria(BackoffPolicy.LINEAR, 600L, TimeUnit.SECONDS);
        this.configureBuilder.invoke(builderInvoke);
        return builderInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC0107a<Boolean> m11808c() {
        return this.canRun;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.adguard.mobile.multikit.common.management.periodic_job.a, com.adguard.mobile.multikit.common.management.periodic_job.a$a] */
    /* JADX INFO: renamed from: d */
    public final JobRunResult m11809d() {
        ?? r9 = JobRunResult.a.f10727a;
        Logger2 logger2 = f10732j;
        try {
            logger2.debug("The '" + this.id.getTag() + "' job has been started");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref3 ref3 = new Ref3();
            ref3.f16745e = r9;
            this.jobRunner.invoke(new g(ref3, countDownLatch));
            try {
                JobRunResult jobRunResult = countDownLatch.await(9L, TimeUnit.MINUTES) ? (JobRunResult) ref3.f16745e : JobRunResult.d.f10730a;
                logger2.debug("The '" + this.id.getTag() + "' job has been finished with result: " + jobRunResult);
                return jobRunResult;
            } catch (InterruptedException unused) {
                f10732j.info("The '" + this.id.getTag() + "' job has been interrupted");
                return JobRunResult.b.f10728a;
            }
        } catch (Throwable th) {
            logger2.error("The error occurred while running a job with ID '" + this.id.getTag() + "'", th);
            return r9;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Unit m11810e() {
        InterfaceC0107a<Unit> interfaceC0107a = this.runBeforeJobRunner;
        if (interfaceC0107a == null) {
            return null;
        }
        interfaceC0107a.invoke();
        return Unit.f18551a;
    }

    public /* synthetic */ PeriodicJob(JobId jobId, Class cls, long j9, long j10, Function1 function1, Function1 function2, InterfaceC0107a interfaceC0107a, Function1 function3, InterfaceC0107a interfaceC0107a2, InterfaceC0107a interfaceC0107a3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(jobId, cls, j9, j10, (i9 & 16) != 0 ? a.f10741e : function1, (i9 & 32) != 0 ? b.f10742e : function2, (i9 & 64) != 0 ? null : interfaceC0107a, function3, (i9 & 256) != 0 ? c.f10743e : interfaceC0107a2, (i9 & 512) != 0 ? d.f10744e : interfaceC0107a3);
    }
}
