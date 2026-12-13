package androidx.room;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p159P8.Builders2;
import p159P8.C1748g;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuationImpl5;
import p159P8.CompletableJob;
import p159P8.CoroutineScope;
import p159P8.Job3;
import p159P8.Job5;
import p159P8.ThreadContextElement3;
import p323e7.Result2;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p389k7.IntrinsicsJvm;
import p400l7.ContinuationImpl3;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p400l7.DebugProbes2;
import p400l7.boxing;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.RoomDatabaseKt, reason: use source file name */
/* JADX INFO: compiled from: RoomDatabaseExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b*\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m34209d2 = {"R", "Landroidx/room/RoomDatabase;", "Lkotlin/Function1;", "Lj7/d;", "", "block", "withTransaction", "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lj7/d;)Ljava/lang/Object;", "Lj7/g;", "createTransactionContext", "(Landroidx/room/RoomDatabase;Lj7/d;)Ljava/lang/Object;", "Ljava/util/concurrent/Executor;", "LP8/n0;", "controlJob", "Lj7/e;", "acquireTransactionThread", "(Ljava/util/concurrent/Executor;LP8/n0;Lj7/d;)Ljava/lang/Object;", "room-ktx_release"}, m34210k = 2, m34211mv = {1, 7, 1})
public final class RoomDatabaseExt {

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$createTransactionContext$1 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
    @DebugMetadata(m34385c = "androidx.room.RoomDatabaseKt", m34386f = "RoomDatabaseExt.kt", m34387l = {100}, m34388m = "createTransactionContext")
    public static final class C38011 extends ContinuationImpl3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C38011(Continuation<? super C38011> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseExt.createTransactionContext(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$createTransactionContext$2 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 7, 1})
    public static final class C38022 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ CompletableJob $controlJob;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38022(CompletableJob completableJob) {
            super(1);
            this.$controlJob = completableJob;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            Job3.a.m10002a(this.$controlJob, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$1 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
    @DebugMetadata(m34385c = "androidx.room.RoomDatabaseKt", m34386f = "RoomDatabaseExt.kt", m34387l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m34388m = "withTransaction")
    public static final class C38031<R> extends ContinuationImpl3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C38031(Continuation<? super C38031> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseExt.withTransaction(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$2 */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m34209d2 = {"R", "LP8/G;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 7, 1})
    @DebugMetadata(m34385c = "androidx.room.RoomDatabaseKt$withTransaction$2", m34386f = "RoomDatabaseExt.kt", m34387l = {59}, m34388m = "invokeSuspend")
    public static final class C38042<R> extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_withTransaction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C38042(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C38042> continuation) {
            super(2, continuation);
            this.$this_withTransaction = roomDatabase;
            this.$block = function1;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C38042 c38042 = new C38042(this.$this_withTransaction, this.$block, continuation);
            c38042.L$0 = obj;
            return c38042;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
            return ((C38042) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            RoomDatabaseExt4 roomDatabaseExt4;
            RoomDatabaseExt4 roomDatabaseExt4M33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    Result3.m27673b(obj);
                    CoroutineContext4.b bVar = ((CoroutineScope) this.L$0).getCoroutineContext().get(RoomDatabaseExt4.INSTANCE);
                    Intrinsics3.m34264d(bVar);
                    RoomDatabaseExt4 roomDatabaseExt5 = (RoomDatabaseExt4) bVar;
                    roomDatabaseExt5.acquire();
                    try {
                        this.$this_withTransaction.beginTransaction();
                        try {
                            Function1<Continuation<? super R>, Object> function1 = this.$block;
                            this.L$0 = roomDatabaseExt5;
                            this.label = 1;
                            Object objInvoke = function1.invoke(this);
                            if (objInvoke == roomDatabaseExt4M33856d) {
                                return roomDatabaseExt4M33856d;
                            }
                            roomDatabaseExt4 = roomDatabaseExt5;
                            obj = objInvoke;
                        } catch (Throwable th2) {
                            th = th2;
                            this.$this_withTransaction.endTransaction();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        roomDatabaseExt4M33856d = roomDatabaseExt5;
                        th = th3;
                        roomDatabaseExt4M33856d.release();
                        throw th;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    roomDatabaseExt4 = (RoomDatabaseExt4) this.L$0;
                    try {
                        Result3.m27673b(obj);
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
        final CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(continuation), 1);
        cancellableContinuationImpl5.m9995z();
        cancellableContinuationImpl5.mo9961d(new RoomDatabaseExt2(job3));
        try {
            executor.execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 */
                /* JADX INFO: compiled from: RoomDatabaseExt.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 7, 1})
                @DebugMetadata(m34385c = "androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1", m34386f = "RoomDatabaseExt.kt", m34387l = {125}, m34388m = "invokeSuspend")
                public static final class C38001 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ CancellableContinuation2<ContinuationInterceptor> $continuation;
                    final /* synthetic */ Job3 $controlJob;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C38001(CancellableContinuation2<? super ContinuationInterceptor> cancellableContinuation2, Job3 job3, Continuation<? super C38001> continuation) {
                        super(2, continuation);
                        this.$continuation = cancellableContinuation2;
                        this.$controlJob = job3;
                    }

                    @Override // p400l7.ContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C38001 c38001 = new C38001(this.$continuation, this.$controlJob, continuation);
                        c38001.L$0 = obj;
                        return c38001;
                    }

                    @Override // p568kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C38001) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
                    }

                    @Override // p400l7.ContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objM33856d = Intrinsics2.m33856d();
                        int i10 = this.label;
                        if (i10 == 0) {
                            Result3.m27673b(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            CancellableContinuation2<ContinuationInterceptor> cancellableContinuation2 = this.$continuation;
                            Result2.Companion companion = Result2.INSTANCE;
                            CoroutineContext4.b bVar = coroutineScope.getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                            Intrinsics3.m34264d(bVar);
                            cancellableContinuation2.resumeWith(Result2.m27668a(bVar));
                            Job3 job3 = this.$controlJob;
                            this.label = 1;
                            if (job3.mo10000p0(this) == objM33856d) {
                                return objM33856d;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Result3.m27673b(obj);
                        }
                        return Unit.f31232a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Builders2.m9957b(null, new C38001(cancellableContinuationImpl5, job3, null), 1, null);
                }
            });
        } catch (RejectedExecutionException e10) {
            cancellableContinuationImpl5.mo9964j(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objM9992w = cancellableContinuationImpl5.m9992w();
        if (objM9992w == Intrinsics2.m33856d()) {
            DebugProbes2.m34396c(continuation);
        }
        return objM9992w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object createTransactionContext(RoomDatabase roomDatabase, Continuation<? super CoroutineContext4> continuation) throws Throwable {
        C38011 c38011;
        RoomDatabase roomDatabase2;
        CompletableJob completableJob;
        if (continuation instanceof C38011) {
            c38011 = (C38011) continuation;
            int i10 = c38011.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38011.label = i10 - Integer.MIN_VALUE;
            } else {
                c38011 = new C38011(continuation);
            }
        } else {
            c38011 = new C38011(continuation);
        }
        Object obj = c38011.result;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = c38011.label;
        if (i11 == 0) {
            Result3.m27673b(obj);
            CompletableJob completableJobM10022b = Job5.m10022b(null, 1, null);
            Job3 job3 = (Job3) c38011.getContext().get(Job3.INSTANCE);
            if (job3 != null) {
                job3.mo9997X(new C38022(completableJobM10022b));
            }
            Executor transactionExecutor = roomDatabase.getTransactionExecutor();
            c38011.L$0 = roomDatabase;
            c38011.L$1 = completableJobM10022b;
            c38011.label = 1;
            Object objAcquireTransactionThread = acquireTransactionThread(transactionExecutor, completableJobM10022b, c38011);
            if (objAcquireTransactionThread == objM33856d) {
                return objM33856d;
            }
            roomDatabase2 = roomDatabase;
            completableJob = completableJobM10022b;
            obj = objAcquireTransactionThread;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) c38011.L$1;
            roomDatabase2 = (RoomDatabase) c38011.L$0;
            Result3.m27673b(obj);
        }
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) obj;
        RoomDatabaseExt4 roomDatabaseExt4 = new RoomDatabaseExt4(completableJob, continuationInterceptor);
        return continuationInterceptor.plus(roomDatabaseExt4).plus(ThreadContextElement3.m9847a(roomDatabase2.getSuspendingTransactionId(), boxing.m34384b(System.identityHashCode(completableJob))));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[PHI: r7
  0x007b: PHI (r7v11 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:26:0x0078, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <R> Object withTransaction(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) throws Throwable {
        C38031 c38031;
        if (continuation instanceof C38031) {
            c38031 = (C38031) continuation;
            int i10 = c38031.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38031.label = i10 - Integer.MIN_VALUE;
            } else {
                c38031 = new C38031(continuation);
            }
        } else {
            c38031 = new C38031(continuation);
        }
        Object objCreateTransactionContext = c38031.result;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = c38031.label;
        if (i11 != 0) {
            if (i11 == 1) {
                function1 = (Function1) c38031.L$1;
                roomDatabase = (RoomDatabase) c38031.L$0;
                Result3.m27673b(objCreateTransactionContext);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(objCreateTransactionContext);
            }
            return objCreateTransactionContext;
        }
        Result3.m27673b(objCreateTransactionContext);
        RoomDatabaseExt4 roomDatabaseExt4 = (RoomDatabaseExt4) c38031.getContext().get(RoomDatabaseExt4.INSTANCE);
        if (roomDatabaseExt4 == null || (transactionDispatcher = roomDatabaseExt4.getTransactionDispatcher()) == null) {
            c38031.L$0 = roomDatabase;
            c38031.L$1 = function1;
            c38031.label = 1;
            objCreateTransactionContext = createTransactionContext(roomDatabase, c38031);
            if (objCreateTransactionContext == objM33856d) {
                return objM33856d;
            }
        }
        C38042 c38042 = new C38042(roomDatabase, function1, null);
        c38031.L$0 = null;
        c38031.L$1 = null;
        c38031.label = 2;
        objCreateTransactionContext = C1748g.m9955e(transactionDispatcher, c38042, c38031);
        if (objCreateTransactionContext == objM33856d) {
            return objM33856d;
        }
        return objCreateTransactionContext;
        CoroutineContext4 transactionDispatcher = (CoroutineContext4) objCreateTransactionContext;
        C38042 c38043 = new C38042(roomDatabase, function1, null);
        c38031.L$0 = null;
        c38031.L$1 = null;
        c38031.label = 2;
        objCreateTransactionContext = C1748g.m9955e(transactionDispatcher, c38043, c38031);
        if (objCreateTransactionContext == objM33856d) {
            return objM33856d;
        }
        return objCreateTransactionContext;
    }
}
