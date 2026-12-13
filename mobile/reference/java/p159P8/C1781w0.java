package p159P8;

import p219V8.Cancellable2;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.IntrinsicsJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.w0 */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B6\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m34209d2 = {"LP8/w0;", "LP8/D0;", "Lj7/g;", "parentContext", "Lkotlin/Function2;", "LP8/G;", "Lj7/d;", "Le7/E;", "", "block", "<init>", "(Lj7/g;Lkotlin/jvm/functions/Function2;)V", "n0", "()V", "k", "Lj7/d;", "continuation", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1781w0 extends C1703D0 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Continuation<Unit> continuation;

    public C1781w0(CoroutineContext4 coroutineContext4, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super(coroutineContext4, false);
        this.continuation = IntrinsicsJvm.m33854b(function2, this, this);
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: n0 */
    public void mo10061n0() throws Throwable {
        Cancellable2.m12769b(this.continuation, this);
    }
}
