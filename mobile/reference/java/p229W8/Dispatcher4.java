package p229W8;

import ch.qos.logback.core.CoreConstants;
import p159P8.CoroutineDispatcher;
import p209U8.LimitedDispatcher2;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: W8.m, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LW8/m;", "LP8/D;", "<init>", "()V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatchYield", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatch", "", "parallelism", "limitedParallelism", "(I)LP8/D;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Dispatcher4 extends CoroutineDispatcher {

    /* JADX INFO: renamed from: e */
    public static final Dispatcher4 f12016e = new Dispatcher4();

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        Dispatcher2.f11997n.m13364E0(block, Tasks8.f12015h, false);
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        Dispatcher2.f11997n.m13364E0(block, Tasks8.f12015h, true);
    }

    @Override // p159P8.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m11974a(parallelism);
        return parallelism >= Tasks8.f12011d ? this : super.limitedParallelism(parallelism);
    }
}
