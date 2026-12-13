package androidx.room;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p215X7.Builders2;
import p215X7.C1823g;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuationImpl5;
import p215X7.CompletableJob;
import p215X7.CoroutineScope;
import p215X7.Job3;
import p215X7.Job5;
import p215X7.ThreadContextElement3;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p446t6.boxing;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.RoomDatabaseKt, reason: use source file name */
/* JADX INFO: compiled from: RoomDatabaseExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b*\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m19802d2 = {"R", "Landroidx/room/RoomDatabase;", "Lkotlin/Function1;", "Lr6/d;", "", "block", "withTransaction", "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lr6/d;)Ljava/lang/Object;", "Lr6/g;", "createTransactionContext", "(Landroidx/room/RoomDatabase;Lr6/d;)Ljava/lang/Object;", "Ljava/util/concurrent/Executor;", "LX7/n0;", "controlJob", "Lr6/e;", "acquireTransactionThread", "(Ljava/util/concurrent/Executor;LX7/n0;Lr6/d;)Ljava/lang/Object;", "room-ktx_release"}, m19803k = 2, m19804mv = {1, 7, 1})
public final class RoomDatabaseExt {

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$createTransactionContext$1 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
    @DebugMetadata(m24784c = "androidx.room.RoomDatabaseKt", m24785f = "RoomDatabaseExt.kt", m24786l = {100}, m24787m = "createTransactionContext")
    public static final class C30801 extends ContinuationImpl3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C30801(Continuation<? super C30801> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseExt.createTransactionContext(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$createTransactionContext$2 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 7, 1})
    public static final class C30812 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ CompletableJob $controlJob;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30812(CompletableJob completableJob) {
            super(1);
            this.$controlJob = completableJob;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            Job3.a.m7991a(this.$controlJob, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$1 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
    @DebugMetadata(m24784c = "androidx.room.RoomDatabaseKt", m24785f = "RoomDatabaseExt.kt", m24786l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m24787m = "withTransaction")
    public static final class C30821<R> extends ContinuationImpl3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C30821(Continuation<? super C30821> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseExt.withTransaction(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$2 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m19802d2 = {"R", "LX7/G;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 7, 1})
    @DebugMetadata(m24784c = "androidx.room.RoomDatabaseKt$withTransaction$2", m24785f = "RoomDatabaseExt.kt", m24786l = {59}, m24787m = "invokeSuspend")
    public static final class C30832<R> extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_withTransaction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C30832(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C30832> continuation) {
            super(2, continuation);
            this.$this_withTransaction = roomDatabase;
            this.$block = function1;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C30832 c30832 = new C30832(this.$this_withTransaction, this.$block, continuation);
            c30832.L$0 = obj;
            return c30832;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
            return ((C30832) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            RoomDatabaseExt4 roomDatabaseExt4;
            RoomDatabaseExt4 roomDatabaseExt4M23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            try {
                if (i9 == 0) {
                    Result3.m21617b(obj);
                    CoroutineContext4.b bVar = ((CoroutineScope) this.L$0).getCoroutineContext().get(RoomDatabaseExt4.INSTANCE);
                    Intrinsics.m19856c(bVar);
                    RoomDatabaseExt4 roomDatabaseExt5 = (RoomDatabaseExt4) bVar;
                    roomDatabaseExt5.acquire();
                    try {
                        this.$this_withTransaction.beginTransaction();
                        try {
                            Function1<Continuation<? super R>, Object> function1 = this.$block;
                            this.L$0 = roomDatabaseExt5;
                            this.label = 1;
                            Object objInvoke = function1.invoke(this);
                            if (objInvoke == roomDatabaseExt4M23916d) {
                                return roomDatabaseExt4M23916d;
                            }
                            roomDatabaseExt4 = roomDatabaseExt5;
                            obj = objInvoke;
                        } catch (Throwable th2) {
                            th = th2;
                            this.$this_withTransaction.endTransaction();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        roomDatabaseExt4M23916d = roomDatabaseExt5;
                        th = th3;
                        roomDatabaseExt4M23916d.release();
                        throw th;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    roomDatabaseExt4 = (RoomDatabaseExt4) this.L$0;
                    try {
                        Result3.m21617b(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        this.$this_withTransaction.endTransaction();
                        throw th;
                    }
                }
                this.$this_withTransaction.setTransactionSuccessful();
                this.$this_withTransaction.endTransaction();
                roomDatabaseExt4.release();
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object acquireTransactionThread(Executor executor, final Job3 job3, Continuation<? super ContinuationInterceptor> continuation) {
        final CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
        cancellableContinuationImpl5.m7984z();
        cancellableContinuationImpl5.mo7950b(new RoomDatabaseExt2(job3));
        try {
            executor.execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 */
                /* JADX INFO: compiled from: RoomDatabaseExt.kt */
                @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 7, 1})
                @DebugMetadata(m24784c = "androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1", m24785f = "RoomDatabaseExt.kt", m24786l = {125}, m24787m = "invokeSuspend")
                public static final class C30791 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ CancellableContinuation2<ContinuationInterceptor> $continuation;
                    final /* synthetic */ Job3 $controlJob;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C30791(CancellableContinuation2<? super ContinuationInterceptor> cancellableContinuation2, Job3 job3, Continuation<? super C30791> continuation) {
                        super(2, continuation);
                        this.$continuation = cancellableContinuation2;
                        this.$controlJob = job3;
                    }

                    @Override // p446t6.ContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C30791 c30791 = new C30791(this.$continuation, this.$controlJob, continuation);
                        c30791.L$0 = obj;
                        return c30791;
                    }

                    @Override // p522kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C30791) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
                    }

                    @Override // p446t6.ContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objM23916d = Intrinsics3.m23916d();
                        int i9 = this.label;
                        if (i9 == 0) {
                            Result3.m21617b(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            CancellableContinuation2<ContinuationInterceptor> cancellableContinuation2 = this.$continuation;
                            Result2.Companion companion = Result2.INSTANCE;
                            CoroutineContext4.b bVar = coroutineScope.getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                            Intrinsics.m19856c(bVar);
                            cancellableContinuation2.resumeWith(Result2.m21612a(bVar));
                            Job3 job3 = this.$controlJob;
                            this.label = 1;
                            if (job3.mo7989s0(this) == objM23916d) {
                                return objM23916d;
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Result3.m21617b(obj);
                        }
                        return Unit.f18551a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Builders2.m7946b(null, new C30791(cancellableContinuationImpl5, job3, null), 1, null);
                }
            });
        } catch (RejectedExecutionException e9) {
            cancellableContinuationImpl5.mo7953j(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e9));
        }
        Object objM7981w = cancellableContinuationImpl5.m7981w();
        if (objM7981w == Intrinsics3.m23916d()) {
            DebugProbes2.m24795c(continuation);
        }
        return objM7981w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object createTransactionContext(RoomDatabase roomDatabase, Continuation<? super CoroutineContext4> continuation) throws Throwable {
        C30801 c30801;
        RoomDatabase roomDatabase2;
        CompletableJob completableJob;
        if (continuation instanceof C30801) {
            c30801 = (C30801) continuation;
            int i9 = c30801.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c30801.label = i9 - Integer.MIN_VALUE;
            } else {
                c30801 = new C30801(continuation);
            }
        } else {
            c30801 = new C30801(continuation);
        }
        Object obj = c30801.result;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = c30801.label;
        if (i10 == 0) {
            Result3.m21617b(obj);
            CompletableJob completableJobM8011b = Job5.m8011b(null, 1, null);
            Job3 job3 = (Job3) c30801.getContext().get(Job3.INSTANCE);
            if (job3 != null) {
                job3.mo7986T(new C30812(completableJobM8011b));
            }
            Executor transactionExecutor = roomDatabase.getTransactionExecutor();
            c30801.L$0 = roomDatabase;
            c30801.L$1 = completableJobM8011b;
            c30801.label = 1;
            Object objAcquireTransactionThread = acquireTransactionThread(transactionExecutor, completableJobM8011b, c30801);
            if (objAcquireTransactionThread == objM23916d) {
                return objM23916d;
            }
            roomDatabase2 = roomDatabase;
            completableJob = completableJobM8011b;
            obj = objAcquireTransactionThread;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) c30801.L$1;
            roomDatabase2 = (RoomDatabase) c30801.L$0;
            Result3.m21617b(obj);
        }
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) obj;
        RoomDatabaseExt4 roomDatabaseExt4 = new RoomDatabaseExt4(completableJob, continuationInterceptor);
        return continuationInterceptor.plus(roomDatabaseExt4).plus(ThreadContextElement3.m7836a(roomDatabase2.getSuspendingTransactionId(), boxing.m24783b(System.identityHashCode(completableJob))));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[PHI: r7
  0x007b: PHI (r7v11 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:26:0x0078, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <R> Object withTransaction(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) throws Throwable {
        C30821 c30821;
        if (continuation instanceof C30821) {
            c30821 = (C30821) continuation;
            int i9 = c30821.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c30821.label = i9 - Integer.MIN_VALUE;
            } else {
                c30821 = new C30821(continuation);
            }
        } else {
            c30821 = new C30821(continuation);
        }
        Object objCreateTransactionContext = c30821.result;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = c30821.label;
        if (i10 != 0) {
            if (i10 == 1) {
                function1 = (Function1) c30821.L$1;
                roomDatabase = (RoomDatabase) c30821.L$0;
                Result3.m21617b(objCreateTransactionContext);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(objCreateTransactionContext);
            }
            return objCreateTransactionContext;
        }
        Result3.m21617b(objCreateTransactionContext);
        RoomDatabaseExt4 roomDatabaseExt4 = (RoomDatabaseExt4) c30821.getContext().get(RoomDatabaseExt4.INSTANCE);
        if (roomDatabaseExt4 == null || (transactionDispatcher = roomDatabaseExt4.getTransactionDispatcher()) == null) {
            c30821.L$0 = roomDatabase;
            c30821.L$1 = function1;
            c30821.label = 1;
            objCreateTransactionContext = createTransactionContext(roomDatabase, c30821);
            if (objCreateTransactionContext == objM23916d) {
                return objM23916d;
            }
        }
        C30832 c30832 = new C30832(roomDatabase, function1, null);
        c30821.L$0 = null;
        c30821.L$1 = null;
        c30821.label = 2;
        objCreateTransactionContext = C1823g.m7944e(transactionDispatcher, c30832, c30821);
        if (objCreateTransactionContext == objM23916d) {
            return objM23916d;
        }
        return objCreateTransactionContext;
        CoroutineContext4 transactionDispatcher = (CoroutineContext4) objCreateTransactionContext;
        C30832 c30833 = new C30832(roomDatabase, function1, null);
        c30821.L$0 = null;
        c30821.L$1 = null;
        c30821.label = 2;
        objCreateTransactionContext = C1823g.m7944e(transactionDispatcher, c30833, c30821);
        if (objCreateTransactionContext == objM23916d) {
            return objM23916d;
        }
        return objCreateTransactionContext;
    }
}
