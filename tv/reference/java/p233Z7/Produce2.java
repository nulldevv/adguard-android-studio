package p233Z7;

import p215X7.CoroutineExceptionHandler2;
import p376m6.Unit;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Z7.q, reason: use source file name */
/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LZ7/q;", "E", "LZ7/e;", "LZ7/r;", "Lr6/g;", "parentContext", "LZ7/d;", "channel", "<init>", "(Lr6/g;LZ7/d;)V", "Lm6/E;", "value", "L0", "(Lm6/E;)V", "", "cause", "", "handled", "G0", "(Ljava/lang/Throwable;Z)V", "f", "()Z", "isActive", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Produce2<E> extends ChannelCoroutine<E> implements Produce3<E> {
    public Produce2(CoroutineContext4 coroutineContext4, Channel<E> channel) {
        super(coroutineContext4, channel, true, true);
    }

    @Override // p215X7.AbstractCoroutine
    /* JADX INFO: renamed from: G0 */
    public void mo7914G0(Throwable cause, boolean handled) {
        if (m8615K0().mo8543e(cause) || handled) {
            return;
        }
        CoroutineExceptionHandler2.m7826a(getContext(), cause);
    }

    @Override // p215X7.AbstractCoroutine
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void mo7915H0(Unit value) {
        Channel8.a.m8657a(m8615K0(), null, 1, null);
    }

    @Override // p233Z7.Produce3
    /* JADX INFO: renamed from: N */
    public /* bridge */ /* synthetic */ Channel8 mo8656N() {
        return m8614J0();
    }

    @Override // p215X7.AbstractCoroutine, p215X7.C1852u0, p215X7.Job3
    /* JADX INFO: renamed from: f */
    public boolean mo7918f() {
        return super.mo7918f();
    }
}
