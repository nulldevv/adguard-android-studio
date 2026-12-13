package androidx.p562lifecycle;

import p159P8.C1748g;
import p159P8.C1752i;
import p159P8.CancellableContinuation2;
import p159P8.CancellableContinuationImpl5;
import p159P8.CoroutineScope;
import p159P8.CoroutineScope2;
import p159P8.Dispatchers;
import p159P8.Job3;
import p159P8.MainCoroutineDispatcher;
import p249Y8.Mutex2;
import p249Y8.Mutex4;
import p323e7.Result2;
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
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt, reason: use source file name */
/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\t\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m34209d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "LP8/G;", "Lj7/d;", "Le7/E;", "", "block", "repeatOnLifecycle", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;", "lifecycle-runtime-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class RepeatOnLifecycle {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3 */
    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m34386f = "RepeatOnLifecycle.kt", m34387l = {84}, m34388m = "invokeSuspend")
    public static final class C35393 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
        @DebugMetadata(m34385c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m34386f = "RepeatOnLifecycle.kt", m34387l = {166}, m34388m = "invokeSuspend")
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

            @Override // p400l7.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
            /* JADX WARN: Type inference failed for: r10v0, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1, java.lang.Object] */
            @Override // p400l7.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref4 ref4;
                Ref4 ref5;
                Job3 job3;
                LifecycleEventObserver lifecycleEventObserver;
                Job3 job4;
                LifecycleEventObserver lifecycleEventObserver2;
                Object objM33856d = Intrinsics2.m33856d();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref5 = (Ref4) this.L$1;
                    ref4 = (Ref4) this.L$0;
                    try {
                        Result3.m27673b(obj);
                        job4 = (Job3) ref4.f36707e;
                        if (job4 != null) {
                            Job3.a.m10002a(job4, null, 1, null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) ref5.f36707e;
                        if (lifecycleEventObserver2 != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                        }
                        return Unit.f31232a;
                    } catch (Throwable th) {
                        th = th;
                        job3 = (Job3) ref4.f36707e;
                        if (job3 != null) {
                            Job3.a.m10002a(job3, null, 1, null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) ref5.f36707e;
                        if (lifecycleEventObserver != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                        }
                        throw th;
                    }
                }
                Result3.m27673b(obj);
                if (this.$this_repeatOnLifecycle.getState() == Lifecycle.State.DESTROYED) {
                    return Unit.f31232a;
                }
                final Ref4 ref6 = new Ref4();
                Ref4 ref7 = new Ref4();
                try {
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    final CoroutineScope coroutineScope = this.$$this$coroutineScope;
                    final Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.L$0 = ref6;
                    this.L$1 = ref7;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = coroutineScope;
                    this.L$5 = function2;
                    this.label = 1;
                    final CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m33855c(this), 1);
                    cancellableContinuationImpl5.m9995z();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                    final Lifecycle.Event eventUpTo = companion.upTo(state);
                    final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                    final Mutex2 mutex2M13922b = Mutex4.m13922b(false, 1, null);
                    ?? r10 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 */
                        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
                        @DebugMetadata(m34385c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m34386f = "RepeatOnLifecycle.kt", m34387l = {171, 110}, m34388m = "invokeSuspend")
                        public static final class C35401 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
                            final /* synthetic */ Mutex2 $mutex;
                            Object L$0;
                            Object L$1;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public C35401(Mutex2 mutex2, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C35401> continuation) {
                                super(2, continuation);
                                this.$mutex = mutex2;
                                this.$block = function2;
                            }

                            @Override // p400l7.ContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C35401(this.$mutex, this.$block, continuation);
                            }

                            @Override // p568kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((C35401) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
                            }

                            @Override // p400l7.ContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                Mutex2 mutex2;
                                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2;
                                Mutex2 mutex3;
                                Throwable th;
                                Object objM33856d = Intrinsics2.m33856d();
                                int i10 = this.label;
                                try {
                                    if (i10 == 0) {
                                        Result3.m27673b(obj);
                                        mutex2 = this.$mutex;
                                        function2 = this.$block;
                                        this.L$0 = mutex2;
                                        this.L$1 = function2;
                                        this.label = 1;
                                        if (mutex2.mo13909a(null, this) == objM33856d) {
                                            return objM33856d;
                                        }
                                    } else {
                                        if (i10 != 1) {
                                            if (i10 != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            mutex3 = (Mutex2) this.L$0;
                                            try {
                                                Result3.m27673b(obj);
                                                Unit unit = Unit.f31232a;
                                                mutex3.mo13910b(null);
                                                return Unit.f31232a;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                mutex3.mo13910b(null);
                                                throw th;
                                            }
                                        }
                                        function2 = (Function2) this.L$1;
                                        Mutex2 mutex4 = (Mutex2) this.L$0;
                                        Result3.m27673b(obj);
                                        mutex2 = mutex4;
                                    }
                                    RepeatOnLifecycle3 repeatOnLifecycle3 = new RepeatOnLifecycle3(function2, null);
                                    this.L$0 = mutex2;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (CoroutineScope2.m9846b(repeatOnLifecycle3, this) == objM33856d) {
                                        return objM33856d;
                                    }
                                    mutex3 = mutex2;
                                    Unit unit2 = Unit.f31232a;
                                    mutex3.mo13910b(null);
                                    return Unit.f31232a;
                                } catch (Throwable th3) {
                                    mutex3 = mutex2;
                                    th = th3;
                                    mutex3.mo13910b(null);
                                    throw th;
                                }
                            }
                        }

                        /* JADX WARN: Type inference failed for: r9v5, types: [P8.n0, T] */
                        @Override // androidx.p562lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            Intrinsics3.m34267g(lifecycleOwner, "<anonymous parameter 0>");
                            Intrinsics3.m34267g(event, "event");
                            if (event == eventUpTo) {
                                ref6.f36707e = C1752i.m9959b(coroutineScope, null, null, new C35401(mutex2M13922b, function2, null), 3, null);
                                return;
                            }
                            if (event == eventDownFrom) {
                                Job3 job5 = ref6.f36707e;
                                if (job5 != null) {
                                    Job3.a.m10002a(job5, null, 1, null);
                                }
                                ref6.f36707e = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                CancellableContinuation2<Unit> cancellableContinuation2 = cancellableContinuationImpl5;
                                Result2.Companion companion2 = Result2.INSTANCE;
                                cancellableContinuation2.resumeWith(Result2.m27668a(Unit.f31232a));
                            }
                        }
                    };
                    ref7.f36707e = r10;
                    Intrinsics3.m34265e(r10, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    lifecycle.addObserver((LifecycleEventObserver) r10);
                    Object objM9992w = cancellableContinuationImpl5.m9992w();
                    if (objM9992w == Intrinsics2.m33856d()) {
                        DebugProbes2.m34396c(this);
                    }
                    if (objM9992w == objM33856d) {
                        return objM33856d;
                    }
                    ref4 = ref6;
                    ref5 = ref7;
                    job4 = (Job3) ref4.f36707e;
                    if (job4 != null) {
                        Job3.a.m10002a(job4, null, 1, null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) ref5.f36707e;
                    if (lifecycleEventObserver2 != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                    }
                    return Unit.f31232a;
                } catch (Throwable th2) {
                    th = th2;
                    ref4 = ref6;
                    ref5 = ref7;
                    job3 = (Job3) ref4.f36707e;
                    if (job3 != null) {
                        Job3.a.m10002a(job3, null, 1, null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref5.f36707e;
                    if (lifecycleEventObserver != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C35393(Lifecycle lifecycle, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C35393> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = function2;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35393 c35393 = new C35393(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
            c35393.L$0 = obj;
            return c35393;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C35393) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            if (i10 == 0) {
                Result3.m27673b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                MainCoroutineDispatcher immediate = Dispatchers.m9888c().getImmediate();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, coroutineScope, this.$block, null);
                this.label = 1;
                if (C1748g.m9955e(immediate, anonymousClass1, this) == objM33856d) {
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

    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return Unit.f31232a;
        }
        Object objM9846b = CoroutineScope2.m9846b(new C35393(lifecycle, state, function2, null), continuation);
        return objM9846b == Intrinsics2.m33856d() ? objM9846b : Unit.f31232a;
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, function2, continuation);
        return objRepeatOnLifecycle == Intrinsics2.m33856d() ? objRepeatOnLifecycle : Unit.f31232a;
    }
}
