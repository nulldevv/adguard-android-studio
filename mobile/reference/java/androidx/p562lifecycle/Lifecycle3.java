package androidx.p562lifecycle;

import androidx.core.app.NotificationCompat;
import p159P8.C1752i;
import p159P8.CoroutineScope;
import p159P8.Dispatchers;
import p159P8.Job5;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl, reason: use source file name */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lj7/g;", "coroutineContext", "<init>", "(Landroidx/lifecycle/Lifecycle;Lj7/g;)V", "Le7/E;", "register", "()V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroidx/lifecycle/Lifecycle;", "getLifecycle$lifecycle_common", "()Landroidx/lifecycle/Lifecycle;", "Lj7/g;", "getCoroutineContext", "()Lj7/g;", "lifecycle-common"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Lifecycle3 extends Lifecycle2 implements LifecycleEventObserver {
    private final CoroutineContext4 coroutineContext;
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1 */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m34386f = "Lifecycle.kt", m34387l = {}, m34388m = "invokeSuspend")
    public static final class C35361 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C35361(Continuation<? super C35361> continuation) {
            super(2, continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35361 c35361 = Lifecycle3.this.new C35361(continuation);
            c35361.L$0 = obj;
            return c35361;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C35361) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Intrinsics2.m33856d();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result3.m27673b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (Lifecycle3.this.getLifecycle().getState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                Lifecycle3.this.getLifecycle().addObserver(Lifecycle3.this);
            } else {
                Job5.m10024d(coroutineScope.getCoroutineContext(), null, 1, null);
            }
            return Unit.f31232a;
        }
    }

    public Lifecycle3(Lifecycle lifecycle, CoroutineContext4 coroutineContext) {
        Intrinsics3.m34267g(lifecycle, "lifecycle");
        Intrinsics3.m34267g(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            Job5.m10024d(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.p562lifecycle.Lifecycle2, p159P8.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.p562lifecycle.Lifecycle2
    /* JADX INFO: renamed from: getLifecycle$lifecycle_common, reason: from getter */
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @Override // androidx.p562lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(event, "event");
        if (getLifecycle().getState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle().removeObserver(this);
            Job5.m10024d(getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        C1752i.m9959b(this, Dispatchers.m9888c().getImmediate(), null, new C35361(null), 2, null);
    }
}
