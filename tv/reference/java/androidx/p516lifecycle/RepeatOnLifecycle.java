package androidx.p516lifecycle;

import p215X7.C1823g;
import p215X7.C1827i;
import p215X7.CancellableContinuation2;
import p215X7.CancellableContinuationImpl5;
import p215X7.CoroutineScope;
import p215X7.CoroutineScope2;
import p215X7.Dispatchers;
import p215X7.Job3;
import p215X7.MainCoroutineDispatcher;
import p318g8.Mutex3;
import p318g8.Mutex5;
import p376m6.Result2;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt, reason: use source file name */
/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\t\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m19802d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "Lm6/E;", "", "block", "repeatOnLifecycle", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;", "lifecycle-runtime-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class RepeatOnLifecycle {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3 */
    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m24785f = "RepeatOnLifecycle.kt", m24786l = {84}, m24787m = "invokeSuspend")
    public static final class C28183 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
        @DebugMetadata(m24784c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m24785f = "RepeatOnLifecycle.kt", m24786l = {166}, m24787m = "invokeSuspend")
        public static final class AnonymousClass1 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
            final /* synthetic */ Lifecycle.State $state;
            final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, CoroutineScope coroutineScope, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = coroutineScope;
                this.$block = function2;
            }

            @Override // p446t6.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
            /* JADX WARN: Type inference failed for: r10v0, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1, java.lang.Object] */
            @Override // p446t6.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref3 ref3;
                Ref3 ref4;
                Job3 job3;
                LifecycleEventObserver lifecycleEventObserver;
                Job3 job4;
                LifecycleEventObserver lifecycleEventObserver2;
                Object objM23916d = Intrinsics3.m23916d();
                int i9 = this.label;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref4 = (Ref3) this.L$1;
                    ref3 = (Ref3) this.L$0;
                    try {
                        Result3.m21617b(obj);
                        job4 = (Job3) ref3.f16745e;
                        if (job4 != null) {
                            Job3.a.m7991a(job4, null, 1, null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) ref4.f16745e;
                        if (lifecycleEventObserver2 != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                        }
                        return Unit.f18551a;
                    } catch (Throwable th) {
                        th = th;
                        job3 = (Job3) ref3.f16745e;
                        if (job3 != null) {
                            Job3.a.m7991a(job3, null, 1, null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) ref4.f16745e;
                        if (lifecycleEventObserver != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                        }
                        throw th;
                    }
                }
                Result3.m21617b(obj);
                if (this.$this_repeatOnLifecycle.getState() == Lifecycle.State.DESTROYED) {
                    return Unit.f18551a;
                }
                final Ref3 ref5 = new Ref3();
                Ref3 ref6 = new Ref3();
                try {
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    final CoroutineScope coroutineScope = this.$$this$coroutineScope;
                    final Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.L$0 = ref5;
                    this.L$1 = ref6;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = coroutineScope;
                    this.L$5 = function2;
                    this.label = 1;
                    final CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(this), 1);
                    cancellableContinuationImpl5.m7984z();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                    final Lifecycle.Event eventUpTo = companion.upTo(state);
                    final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                    final Mutex3 mutex3M15226b = Mutex5.m15226b(false, 1, null);
                    ?? r10 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 */
                        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
                        @DebugMetadata(m24784c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m24785f = "RepeatOnLifecycle.kt", m24786l = {171, 110}, m24787m = "invokeSuspend")
                        public static final class C28191 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
                            final /* synthetic */ Mutex3 $mutex;
                            Object L$0;
                            Object L$1;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public C28191(Mutex3 mutex3, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C28191> continuation) {
                                super(2, continuation);
                                this.$mutex = mutex3;
                                this.$block = function2;
                            }

                            @Override // p446t6.ContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C28191(this.$mutex, this.$block, continuation);
                            }

                            @Override // p522kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((C28191) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
                            }

                            @Override // p446t6.ContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                Mutex3 mutex3;
                                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2;
                                Mutex3 mutex4;
                                Throwable th;
                                Object objM23916d = Intrinsics3.m23916d();
                                int i9 = this.label;
                                try {
                                    if (i9 == 0) {
                                        Result3.m21617b(obj);
                                        mutex3 = this.$mutex;
                                        function2 = this.$block;
                                        this.L$0 = mutex3;
                                        this.L$1 = function2;
                                        this.label = 1;
                                        if (mutex3.mo15214b(null, this) == objM23916d) {
                                            return objM23916d;
                                        }
                                    } else {
                                        if (i9 != 1) {
                                            if (i9 != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            mutex4 = (Mutex3) this.L$0;
                                            try {
                                                Result3.m21617b(obj);
                                                Unit unit = Unit.f18551a;
                                                mutex4.mo15213a(null);
                                                return Unit.f18551a;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                mutex4.mo15213a(null);
                                                throw th;
                                            }
                                        }
                                        function2 = (Function2) this.L$1;
                                        Mutex3 mutex5 = (Mutex3) this.L$0;
                                        Result3.m21617b(obj);
                                        mutex3 = mutex5;
                                    }
                                    RepeatOnLifecycle3 repeatOnLifecycle3 = new RepeatOnLifecycle3(function2, null);
                                    this.L$0 = mutex3;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (CoroutineScope2.m7835b(repeatOnLifecycle3, this) == objM23916d) {
                                        return objM23916d;
                                    }
                                    mutex4 = mutex3;
                                    Unit unit2 = Unit.f18551a;
                                    mutex4.mo15213a(null);
                                    return Unit.f18551a;
                                } catch (Throwable th3) {
                                    mutex4 = mutex3;
                                    th = th3;
                                    mutex4.mo15213a(null);
                                    throw th;
                                }
                            }
                        }

                        /* JADX WARN: Type inference failed for: r9v5, types: [T, X7.n0] */
                        @Override // androidx.p516lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            Intrinsics.m19859f(lifecycleOwner, "<anonymous parameter 0>");
                            Intrinsics.m19859f(event, "event");
                            if (event == eventUpTo) {
                                ref5.f16745e = C1827i.m7948b(coroutineScope, null, null, new C28191(mutex3M15226b, function2, null), 3, null);
                                return;
                            }
                            if (event == eventDownFrom) {
                                Job3 job5 = ref5.f16745e;
                                if (job5 != null) {
                                    Job3.a.m7991a(job5, null, 1, null);
                                }
                                ref5.f16745e = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                CancellableContinuation2<Unit> cancellableContinuation2 = cancellableContinuationImpl5;
                                Result2.Companion companion2 = Result2.INSTANCE;
                                cancellableContinuation2.resumeWith(Result2.m21612a(Unit.f18551a));
                            }
                        }
                    };
                    ref6.f16745e = r10;
                    Intrinsics.m19857d(r10, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    lifecycle.addObserver((LifecycleEventObserver) r10);
                    Object objM7981w = cancellableContinuationImpl5.m7981w();
                    if (objM7981w == Intrinsics3.m23916d()) {
                        DebugProbes2.m24795c(this);
                    }
                    if (objM7981w == objM23916d) {
                        return objM23916d;
                    }
                    ref3 = ref5;
                    ref4 = ref6;
                    job4 = (Job3) ref3.f16745e;
                    if (job4 != null) {
                        Job3.a.m7991a(job4, null, 1, null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) ref4.f16745e;
                    if (lifecycleEventObserver2 != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                    }
                    return Unit.f18551a;
                } catch (Throwable th2) {
                    th = th2;
                    ref3 = ref5;
                    ref4 = ref6;
                    job3 = (Job3) ref3.f16745e;
                    if (job3 != null) {
                        Job3.a.m7991a(job3, null, 1, null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref4.f16745e;
                    if (lifecycleEventObserver != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28183(Lifecycle lifecycle, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C28183> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = function2;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C28183 c28183 = new C28183(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
            c28183.L$0 = obj;
            return c28183;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C28183) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                MainCoroutineDispatcher immediate = Dispatchers.m7877c().getImmediate();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, coroutineScope, this.$block, null);
                this.label = 1;
                if (C1823g.m7944e(immediate, anonymousClass1, this) == objM23916d) {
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

    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return Unit.f18551a;
        }
        Object objM7835b = CoroutineScope2.m7835b(new C28183(lifecycle, state, function2, null), continuation);
        return objM7835b == Intrinsics3.m23916d() ? objM7835b : Unit.f18551a;
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, function2, continuation);
        return objRepeatOnLifecycle == Intrinsics3.m23916d() ? objRepeatOnLifecycle : Unit.f18551a;
    }
}
