package p229W8;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.Executor;
import p159P8.CoroutineDispatcher;
import p159P8.Executors2;
import p209U8.C2199G;
import p209U8.C2201I;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p552z7._Ranges;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: W8.b, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0012\u001a\u00060\u0005j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0012\u001a\u00060\u0005j\u0002`\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LW8/b;", "LP8/d0;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "Le7/E;", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "LP8/D;", "limitedParallelism", "(I)LP8/D;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlinx/coroutines/Runnable;", "block", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatchYield", "close", "", "toString", "()Ljava/lang/String;", "j", "LP8/D;", "default", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Dispatcher extends Executors2 implements Executor {

    /* JADX INFO: renamed from: i */
    public static final Dispatcher f11995i = new Dispatcher();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final CoroutineDispatcher default = Dispatcher4.f12016e.limitedParallelism(C2201I.m11910e("kotlinx.coroutines.io.parallelism", _Ranges.m40819c(64, C2199G.m11896a()), 0, 0, 12, null));

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        default.dispatch(context, block);
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        default.dispatchYield(context, block);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        dispatch(CoroutineContextImpl4.f36107e, command);
    }

    @Override // p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        return Dispatcher4.f12016e.limitedParallelism(parallelism);
    }

    @Override // p159P8.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.IO";
    }
}
