package P8;

import U8.j;
import U8.m;
import U8.n;
import j7.a;
import j7.d;
import j7.g;
import j7.g$b;
import j7.g$c;
import kotlin.jvm.internal.p;

/** CoroutineDispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017\u00a2\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH&\u00a2\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0017\u00a2\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0087\u0002\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\b \u0010!\u00a8\u0006$"},
    d2 = {"LP8/D;", "Lj7/a;", "Lj7/e;", "<init>", "()V", "Lj7/g;", "context", "", "isDispatchNeeded", "(Lj7/g;)Z", "", "parallelism", "limitedParallelism", "(I)LP8/D;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatchYield", "T", "Lj7/d;", "continuation", "interceptContinuation", "(Lj7/d;)Lj7/d;", "releaseInterceptedContinuation", "(Lj7/d;)V", "other", "plus", "(LP8/D;)LP8/D;", "", "toString", "()Ljava/lang/String;", "Key", "a", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class D extends a implements j7.e {
    public static final P8.D$a Key = new P8.D$a(null);

    public D() {
        super(j7.e.h);
    }

    public abstract void dispatch(g context, Runnable block);

    public void dispatchYield(g context, Runnable block) {
        this.dispatch(context, block);
    }

    public g$b get(g$c value) {
        return j7.e$a.a(this, value);
    }

    public final d interceptContinuation(d continuation) {
        return new j(this, continuation);
    }

    public boolean isDispatchNeeded(g context) {
        return true;
    }

    public D limitedParallelism(int parallelism) {
        n.a(parallelism);
        return new m(this, parallelism);
    }

    public g minusKey(g$c value) {
        return j7.e$a.b(this, value);
    }

    public final D plus(D other) {
        return other;
    }

    public final void releaseInterceptedContinuation(d continuation) {
        p.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((j)continuation).s();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(K.a(this));
        builder.append('@');
        builder.append(K.b(this));
        return builder.toString();
    }
}
