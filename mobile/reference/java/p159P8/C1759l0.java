package p159P8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P8.l0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u000b\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¨\u0006\u0010"}, m34209d2 = {"LP8/l0;", "LP8/p0;", "Lkotlin/Function1;", "", "Le7/E;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "cause", "t", "(Ljava/lang/Throwable;)V", "l", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/atomicfu/AtomicInt;", "_invoked", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1759l0 extends AbstractC1767p0 {

    /* JADX INFO: renamed from: m */
    public static final AtomicIntegerFieldUpdater f8513m = AtomicIntegerFieldUpdater.newUpdater(C1759l0.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function1<Throwable, Unit> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public C1759l0(Function1<? super Throwable, Unit> function1) {
        this.handler = function1;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo9832t(th);
        return Unit.f31232a;
    }

    @Override // p159P8.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo9832t(Throwable cause) {
        if (f8513m.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }
}
