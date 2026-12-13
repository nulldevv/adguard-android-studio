package p215X7;

import p288d8.Cancellable2;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.IntrinsicsJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.w0 */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B6\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m19802d2 = {"LX7/w0;", "LX7/D0;", "Lr6/g;", "parentContext", "Lkotlin/Function2;", "LX7/G;", "Lr6/d;", "Lm6/E;", "", "block", "<init>", "(Lr6/g;Lkotlin/jvm/functions/Function2;)V", "n0", "()V", "k", "Lr6/d;", "continuation", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1856w0 extends C1778D0 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Continuation<Unit> continuation;

    public C1856w0(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super(coroutineContext4, false);
        this.continuation = IntrinsicsJvm.m23914b(function2, this, this);
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: n0 */
    public void mo8050n0() throws Throwable {
        Cancellable2.m14431d(this.continuation, this);
    }
}
