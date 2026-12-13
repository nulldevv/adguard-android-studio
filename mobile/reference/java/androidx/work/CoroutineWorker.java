package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.SettableFuture;
import java.util.concurrent.ExecutionException;
import p159P8.C1752i;
import p159P8.CancellableContinuationImpl5;
import p159P8.CompletableJob;
import p159P8.CoroutineDispatcher;
import p159P8.CoroutineScope;
import p159P8.CoroutineScope2;
import p159P8.Dispatchers;
import p159P8.Job3;
import p159P8.Job5;
import p267a6.ListenableFuture;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010&\u001a\u00020%8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u001a\u001a\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m34209d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "La6/a;", "Landroidx/work/ListenableWorker$Result;", "startWork", "()La6/a;", "doWork", "(Lj7/d;)Ljava/lang/Object;", "Landroidx/work/ForegroundInfo;", "getForegroundInfo", "Landroidx/work/Data;", "data", "Le7/E;", "setProgress", "(Landroidx/work/Data;Lj7/d;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Landroidx/work/ForegroundInfo;Lj7/d;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "LP8/u;", "job", "LP8/u;", "getJob$work_runtime_release", "()LP8/u;", "Landroidx/work/impl/utils/futures/SettableFuture;", "future", "Landroidx/work/impl/utils/futures/SettableFuture;", "getFuture$work_runtime_release", "()Landroidx/work/impl/utils/futures/SettableFuture;", "LP8/D;", "coroutineContext", "LP8/D;", "getCoroutineContext", "()LP8/D;", "getCoroutineContext$annotations", "work-runtime_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class CoroutineWorker extends ListenableWorker {
    private final CoroutineDispatcher coroutineContext;
    private final SettableFuture<ListenableWorker.Result> future;
    private final CompletableJob job;

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$getForegroundInfoAsync$1 */
    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", m34386f = "CoroutineWorker.kt", m34387l = {134}, m34388m = "invokeSuspend")
    public static final class C39671 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ListenableFuture2<ForegroundInfo> $jobFuture;
        Object L$0;
        int label;
        final /* synthetic */ CoroutineWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C39671(ListenableFuture2<ForegroundInfo> listenableFuture2, CoroutineWorker coroutineWorker, Continuation<? super C39671> continuation) {
            super(2, continuation);
            this.$jobFuture = listenableFuture2;
            this.this$0 = coroutineWorker;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C39671(this.$jobFuture, this.this$0, continuation);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C39671) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ListenableFuture2 listenableFuture2;
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            if (i10 == 0) {
                Result3.m27673b(obj);
                ListenableFuture2<ForegroundInfo> listenableFuture3 = this.$jobFuture;
                CoroutineWorker coroutineWorker = this.this$0;
                this.L$0 = listenableFuture3;
                this.label = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == objM33856d) {
                    return objM33856d;
                }
                listenableFuture2 = listenableFuture3;
                obj = foregroundInfo;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                listenableFuture2 = (ListenableFuture2) this.L$0;
                Result3.m27673b(obj);
            }
            listenableFuture2.complete(obj);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$startWork$1 */
    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.work.CoroutineWorker$startWork$1", m34386f = "CoroutineWorker.kt", m34387l = {68}, m34388m = "invokeSuspend")
    public static final class C39681 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C39681(Continuation<? super C39681> continuation) {
            super(2, continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new C39681(continuation);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C39681) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    Result3.m27673b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.label = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == objM33856d) {
                        return objM33856d;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Result3.m27673b(obj);
                }
                CoroutineWorker.this.getFuture$work_runtime_release().set((ListenableWorker.Result) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.getFuture$work_runtime_release().setException(th);
            }
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics3.m34267g(appContext, "appContext");
        Intrinsics3.m34267g(params, "params");
        this.job = Job5.m10022b(null, 1, null);
        SettableFuture<ListenableWorker.Result> settableFutureCreate = SettableFuture.create();
        Intrinsics3.m34266f(settableFutureCreate, "create()");
        this.future = settableFutureCreate;
        settableFutureCreate.addListener(new Runnable() { // from class: androidx.work.a
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineWorker._init_$lambda$0(this.f13597e);
            }
        }, getTaskExecutor().getSerialTaskExecutor());
        this.coroutineContext = Dispatchers.m9886a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CoroutineWorker this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (this$0.future.isCancelled()) {
            Job3.a.m10002a(this$0.job, null, 1, null);
        }
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, Continuation<? super ForegroundInfo> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(Continuation<? super ListenableWorker.Result> continuation);

    public CoroutineDispatcher getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(Continuation<? super ForegroundInfo> continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture<ForegroundInfo> getForegroundInfoAsync() {
        CompletableJob completableJobM10022b = Job5.m10022b(null, 1, null);
        CoroutineScope coroutineScopeM9845a = CoroutineScope2.m9845a(getCoroutineContext().plus(completableJobM10022b));
        ListenableFuture2 listenableFuture2 = new ListenableFuture2(completableJobM10022b, null, 2, null);
        C1752i.m9959b(coroutineScopeM9845a, null, null, new C39671(listenableFuture2, this, null), 3, null);
        return listenableFuture2;
    }

    public final SettableFuture<ListenableWorker.Result> getFuture$work_runtime_release() {
        return this.future;
    }

    /* JADX INFO: renamed from: getJob$work_runtime_release, reason: from getter */
    public final CompletableJob getJob() {
        return this.job;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(ForegroundInfo foregroundInfo, Continuation<? super Unit> continuation) throws Throwable {
        ListenableFuture<Void> foregroundAsync = setForegroundAsync(foregroundInfo);
        Intrinsics3.m34266f(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                foregroundAsync.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                throw cause;
            }
        } else {
            CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
            cancellableContinuationImpl5.m9995z();
            foregroundAsync.addListener(new ListenableFuture4(cancellableContinuationImpl5, foregroundAsync), DirectExecutor.INSTANCE);
            cancellableContinuationImpl5.mo9961d(new ListenableFuture5(foregroundAsync));
            Object objM9992w = cancellableContinuationImpl5.m9992w();
            if (objM9992w == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            if (objM9992w == Intrinsics2.m33856d()) {
                return objM9992w;
            }
        }
        return Unit.f31232a;
    }

    public final Object setProgress(Data data, Continuation<? super Unit> continuation) throws Throwable {
        ListenableFuture<Void> progressAsync = setProgressAsync(data);
        Intrinsics3.m34266f(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                progressAsync.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                throw cause;
            }
        } else {
            CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
            cancellableContinuationImpl5.m9995z();
            progressAsync.addListener(new ListenableFuture4(cancellableContinuationImpl5, progressAsync), DirectExecutor.INSTANCE);
            cancellableContinuationImpl5.mo9961d(new ListenableFuture5(progressAsync));
            Object objM9992w = cancellableContinuationImpl5.m9992w();
            if (objM9992w == Intrinsics2.m33856d()) {
                DebugProbes2.m34396c(continuation);
            }
            if (objM9992w == Intrinsics2.m33856d()) {
                return objM9992w;
            }
        }
        return Unit.f31232a;
    }

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture<ListenableWorker.Result> startWork() {
        C1752i.m9959b(CoroutineScope2.m9845a(getCoroutineContext().plus(this.job)), null, null, new C39681(null), 3, null);
        return this.future;
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
