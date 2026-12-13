package p298e8;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.Executor;
import p070H6._Ranges;
import p215X7.CoroutineDispatcher;
import p215X7.Executors2;
import p267c8.C3485G;
import p267c8.C3487I;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: e8.b, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0012\u001a\u00060\u0005j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0012\u001a\u00060\u0005j\u0002`\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Le8/b;", "LX7/d0;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "Lm6/E;", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "LX7/D;", "limitedParallelism", "(I)LX7/D;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlinx/coroutines/Runnable;", "block", "dispatch", "(Lr6/g;Ljava/lang/Runnable;)V", "dispatchYield", "close", "", "toString", "()Ljava/lang/String;", "j", "LX7/D;", "default", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Dispatcher extends Executors2 implements Executor {

    /* JADX INFO: renamed from: i */
    public static final Dispatcher f13097i = new Dispatcher();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final CoroutineDispatcher default = Dispatcher4.f13118e.limitedParallelism(C3487I.m10332e("kotlinx.coroutines.io.parallelism", _Ranges.m2279c(64, C3485G.m10318a()), 0, 0, 12, null));

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // p215X7.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        default.dispatch(context, block);
    }

    @Override // p215X7.CoroutineDispatcher
    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        default.dispatchYield(context, block);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        dispatch(CoroutineContextImpl4.f20125e, command);
    }

    @Override // p215X7.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        return Dispatcher4.f13118e.limitedParallelism(parallelism);
    }

    @Override // p215X7.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.IO";
    }
}
