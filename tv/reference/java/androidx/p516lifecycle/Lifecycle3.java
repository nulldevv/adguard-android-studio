package androidx.p516lifecycle;

import androidx.core.app.NotificationCompat;
import p215X7.C1827i;
import p215X7.CoroutineScope;
import p215X7.Dispatchers;
import p215X7.Job5;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl, reason: use source file name */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lr6/g;", "coroutineContext", "<init>", "(Landroidx/lifecycle/Lifecycle;Lr6/g;)V", "Lm6/E;", "register", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroidx/lifecycle/Lifecycle;", "getLifecycle$lifecycle_common", "()Landroidx/lifecycle/Lifecycle;", "Lr6/g;", "getCoroutineContext", "()Lr6/g;", "lifecycle-common"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Lifecycle3 extends Lifecycle2 implements LifecycleEventObserver {
    private final CoroutineContext4 coroutineContext;
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1 */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m24785f = "Lifecycle.kt", m24786l = {}, m24787m = "invokeSuspend")
    public static final class C28151 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C28151(Continuation<? super C28151> continuation) {
            super(2, continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C28151 c28151 = Lifecycle3.this.new C28151(continuation);
            c28151.L$0 = obj;
            return c28151;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C28151) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Intrinsics3.m23916d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m21617b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (Lifecycle3.this.getLifecycle().getState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                Lifecycle3.this.getLifecycle().addObserver(Lifecycle3.this);
            } else {
                Job5.m8013d(coroutineScope.getCoroutineContext(), null, 1, null);
            }
            return Unit.f18551a;
        }
    }

    public Lifecycle3(Lifecycle lifecycle, CoroutineContext4 coroutineContext) {
        Intrinsics.m19859f(lifecycle, "lifecycle");
        Intrinsics.m19859f(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            Job5.m8013d(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.p516lifecycle.Lifecycle2, p215X7.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.p516lifecycle.Lifecycle2
    /* JADX INFO: renamed from: getLifecycle$lifecycle_common, reason: from getter */
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @Override // androidx.p516lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(event, "event");
        if (getLifecycle().getState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle().removeObserver(this);
            Job5.m8013d(getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        C1827i.m7948b(this, Dispatchers.m7877c().getImmediate(), null, new C28151(null), 2, null);
    }
}
