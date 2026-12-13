package p229W8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p159P8.Executors2;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: W8.f, reason: use source file name */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J+\u0010\u0017\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"LW8/f;", "LP8/d0;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Le7/E;", "dispatch", "(Lj7/g;Ljava/lang/Runnable;)V", "dispatchYield", "LW8/i;", "", "tailDispatch", "E0", "(Ljava/lang/Runnable;LW8/i;Z)V", "close", "()V", "LW8/a;", "N", "()LW8/a;", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "k", "J", "l", "Ljava/lang/String;", "m", "LW8/a;", "coroutineScheduler", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class Dispatcher3 extends Executors2 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int corePoolSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int maxPoolSize;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final long idleWorkerKeepAliveNs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String schedulerName;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public CoroutineScheduler coroutineScheduler;

    public Dispatcher3() {
        this(0, 0, 0L, null, 15, null);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m13364E0(Runnable block, Tasks5 context, boolean tailDispatch) {
        this.coroutineScheduler.m13324D(block, context, tailDispatch);
    }

    /* JADX INFO: renamed from: N */
    public final CoroutineScheduler m13365N() {
        return new CoroutineScheduler(this.corePoolSize, this.maxPoolSize, this.idleWorkerKeepAliveNs, this.schedulerName);
    }

    public void close() throws InterruptedException {
        this.coroutineScheduler.close();
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatch(CoroutineContext4 context, Runnable block) {
        CoroutineScheduler.m13321K(this.coroutineScheduler, block, null, false, 6, null);
    }

    @Override // p159P8.CoroutineDispatcher
    public void dispatchYield(CoroutineContext4 context, Runnable block) {
        CoroutineScheduler.m13321K(this.coroutineScheduler, block, null, true, 2, null);
    }

    public /* synthetic */ Dispatcher3(int i10, int i11, long j10, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? Tasks8.f12010c : i10, (i12 & 2) != 0 ? Tasks8.f12011d : i11, (i12 & 4) != 0 ? Tasks8.f12012e : j10, (i12 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public Dispatcher3(int i10, int i11, long j10, String str) {
        this.corePoolSize = i10;
        this.maxPoolSize = i11;
        this.idleWorkerKeepAliveNs = j10;
        this.schedulerName = str;
        this.coroutineScheduler = m13365N();
    }
}
