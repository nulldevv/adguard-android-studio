package androidx.p562lifecycle;

import p159P8.CoroutineScope;
import p179R8.Channel8;
import p179R8.Produce3;
import p189S8.C2018g;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt, reason: use source file name */
/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"T", "LS8/e;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "flowWithLifecycle", "(LS8/e;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;)LS8/e;", "lifecycle-runtime-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class FlowExt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LR8/r;", "Le7/E;", "<anonymous>", "(LR8/r;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m34386f = "FlowExt.kt", m34387l = {91}, m34388m = "invokeSuspend")
    public static final class C35311<T> extends ContinuationImpl6 implements Function2<Produce3<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ Flow3<T> $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
        @DebugMetadata(m34385c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", m34386f = "FlowExt.kt", m34387l = {92}, m34388m = "invokeSuspend")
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

            @Override // p400l7.ContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_flowWithLifecycle, this.$$this$callbackFlow, continuation);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
            }

            @Override // p400l7.ContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM33856d = Intrinsics2.m33856d();
                int i10 = this.label;
                if (i10 == 0) {
                    Result3.m27673b(obj);
                    Flow3<T> flow3 = this.$this_flowWithLifecycle;
                    final Produce3<T> produce3 = this.$$this$callbackFlow;
                    FlowCollector<? super T> flowCollector = new FlowCollector() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // p189S8.FlowCollector
                        public final Object emit(T t10, Continuation<? super Unit> continuation) {
                            Object objMo10424a = produce3.mo10424a(t10, continuation);
                            return objMo10424a == Intrinsics2.m33856d() ? objMo10424a : Unit.f31232a;
                        }
                    };
                    this.label = 1;
                    if (flow3.collect(flowCollector, this) == objM33856d) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C35311(Lifecycle lifecycle, Lifecycle.State state, Flow3<? extends T> flow3, Continuation<? super C35311> continuation) {
            super(2, continuation);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = flow3;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35311 c35311 = new C35311(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, continuation);
            c35311.L$0 = obj;
            return c35311;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo40893invoke(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
            return ((C35311) create(produce3, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Produce3 produce3;
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            if (i10 == 0) {
                Result3.m27673b(obj);
                Produce3 produce4 = (Produce3) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flowWithLifecycle, produce4, null);
                this.L$0 = produce4;
                this.label = 1;
                if (RepeatOnLifecycle.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == objM33856d) {
                    return objM33856d;
                }
                produce3 = produce4;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produce3 = (Produce3) this.L$0;
                Result3.m27673b(obj);
            }
            Channel8.a.m10544a(produce3, null, 1, null);
            return Unit.f31232a;
        }
    }

    public static final <T> Flow3<T> flowWithLifecycle(Flow3<? extends T> flow3, Lifecycle lifecycle, Lifecycle.State minActiveState) {
        Intrinsics3.m34267g(flow3, "<this>");
        Intrinsics3.m34267g(lifecycle, "lifecycle");
        Intrinsics3.m34267g(minActiveState, "minActiveState");
        return C2018g.m11038c(new C35311(lifecycle, minActiveState, flow3, null));
    }

    public static /* synthetic */ Flow3 flowWithLifecycle$default(Flow3 flow3, Lifecycle lifecycle, Lifecycle.State state, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(flow3, lifecycle, state);
    }
}
