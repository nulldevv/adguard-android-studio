package androidx.p516lifecycle;

import p215X7.CoroutineScope;
import p233Z7.Channel8;
import p233Z7.Produce3;
import p243a8.C2057g;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt, reason: use source file name */
/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"T", "La8/e;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "flowWithLifecycle", "(La8/e;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;)La8/e;", "lifecycle-runtime-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class FlowExt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "LZ7/r;", "Lm6/E;", "<anonymous>", "(LZ7/r;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m24785f = "FlowExt.kt", m24786l = {91}, m24787m = "invokeSuspend")
    public static final class C28101<T> extends ContinuationImpl6 implements Function2<Produce3<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ Flow3<T> $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
        @DebugMetadata(m24784c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", m24785f = "FlowExt.kt", m24786l = {92}, m24787m = "invokeSuspend")
        public static final class AnonymousClass1 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Produce3<T> $$this$callbackFlow;
            final /* synthetic */ Flow3<T> $this_flowWithLifecycle;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Flow3<? extends T> flow3, Produce3<? super T> produce3, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_flowWithLifecycle = flow3;
                this.$$this$callbackFlow = produce3;
            }

            @Override // p446t6.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_flowWithLifecycle, this.$$this$callbackFlow, continuation);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
            }

            @Override // p446t6.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM23916d = Intrinsics3.m23916d();
                int i9 = this.label;
                if (i9 == 0) {
                    Result3.m21617b(obj);
                    Flow3<T> flow3 = this.$this_flowWithLifecycle;
                    final Produce3<T> produce3 = this.$$this$callbackFlow;
                    FlowCollector<? super T> flowCollector = new FlowCollector() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // p243a8.FlowCollector
                        public final Object emit(T t9, Continuation<? super Unit> continuation) {
                            Object objMo8541d = produce3.mo8541d(t9, continuation);
                            return objMo8541d == Intrinsics3.m23916d() ? objMo8541d : Unit.f18551a;
                        }
                    };
                    this.label = 1;
                    if (flow3.collect(flowCollector, this) == objM23916d) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C28101(Lifecycle lifecycle, Lifecycle.State state, Flow3<? extends T> flow3, Continuation<? super C28101> continuation) {
            super(2, continuation);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = flow3;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C28101 c28101 = new C28101(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, continuation);
            c28101.L$0 = obj;
            return c28101;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo26418invoke(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
            return ((C28101) create(produce3, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Produce3 produce3;
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Produce3 produce4 = (Produce3) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flowWithLifecycle, produce4, null);
                this.L$0 = produce4;
                this.label = 1;
                if (RepeatOnLifecycle.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == objM23916d) {
                    return objM23916d;
                }
                produce3 = produce4;
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produce3 = (Produce3) this.L$0;
                Result3.m21617b(obj);
            }
            Channel8.a.m8657a(produce3, null, 1, null);
            return Unit.f18551a;
        }
    }

    public static final <T> Flow3<T> flowWithLifecycle(Flow3<? extends T> flow3, Lifecycle lifecycle, Lifecycle.State minActiveState) {
        Intrinsics.m19859f(flow3, "<this>");
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(minActiveState, "minActiveState");
        return C2057g.m8909c(new C28101(lifecycle, minActiveState, flow3, null));
    }

    public static /* synthetic */ Flow3 flowWithLifecycle$default(Flow3 flow3, Lifecycle lifecycle, Lifecycle.State state, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(flow3, lifecycle, state);
    }
}
