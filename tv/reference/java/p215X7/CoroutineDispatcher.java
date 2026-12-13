package p215X7;

import ch.qos.logback.core.CoreConstants;
import p267c8.DispatchedContinuation;
import p267c8.LimitedDispatcher;
import p267c8.LimitedDispatcher2;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl;
import p426r6.CoroutineContextImpl2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X7.D, reason: use source file name */
/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!¨\u0006$"}, m19802d2 = {"LX7/D;", "Lr6/a;", "Lr6/e;", "<init>", "()V", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isDispatchNeeded", "(Lr6/g;)Z", "", "parallelism", "limitedParallelism", "(I)LX7/D;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lm6/E;", "dispatch", "(Lr6/g;Ljava/lang/Runnable;)V", "dispatchYield", "T", "Lr6/d;", "continuation", "interceptContinuation", "(Lr6/d;)Lr6/d;", "releaseInterceptedContinuation", "(Lr6/d;)V", "other", "plus", "(LX7/D;)LX7/D;", "", "toString", "()Ljava/lang/String;", "Key", "a", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class CoroutineDispatcher extends CoroutineContextImpl implements ContinuationInterceptor {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: X7.D$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LX7/D$a;", "Lr6/b;", "Lr6/e;", "LX7/D;", "<init>", "()V", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class Companion extends CoroutineContextImpl2<ContinuationInterceptor, CoroutineDispatcher> {

        /* JADX INFO: renamed from: X7.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineDispatcher.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr6/g$b;", "it", "LX7/D;", "a", "(Lr6/g$b;)LX7/D;"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class C7730a extends Lambda implements Function1<CoroutineContext4.b, CoroutineDispatcher> {

            /* JADX INFO: renamed from: e */
            public static final C7730a f6412e = new C7730a();

            public C7730a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineDispatcher invoke(CoroutineContext4.b bVar) {
                if (bVar instanceof CoroutineDispatcher) {
                    return (CoroutineDispatcher) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
            super(ContinuationInterceptor.INSTANCE, C7730a.f6412e);
        }
    }

    public CoroutineDispatcher() {
        super(ContinuationInterceptor.INSTANCE);
    }

    public abstract void dispatch(CoroutineContext4 context, Runnable block);

    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        dispatch(context, block);
    }

    @Override // p426r6.CoroutineContextImpl, p426r6.CoroutineContext4.b, p426r6.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) ContinuationInterceptor.a.m23779a(this, cVar);
    }

    @Override // p426r6.ContinuationInterceptor
    public final <T> Continuation<T> interceptContinuation(Continuation<? super T> continuation) {
        return new DispatchedContinuation(this, continuation);
    }

    public boolean isDispatchNeeded(CoroutineContext4 context) {
        return true;
    }

    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m10396a(parallelism);
        return new LimitedDispatcher(this, parallelism);
    }

    @Override // p426r6.CoroutineContextImpl, p426r6.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return ContinuationInterceptor.a.m23780b(this, cVar);
    }

    @Override // p426r6.ContinuationInterceptor
    public final void releaseInterceptedContinuation(Continuation<?> continuation) {
        Intrinsics.m19857d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((DispatchedContinuation) continuation).m10383s();
    }

    public String toString() {
        return DebugStrings.m7841a(this) + '@' + DebugStrings.m7842b(this);
    }

    public final CoroutineDispatcher plus(CoroutineDispatcher other) {
        return other;
    }
}
