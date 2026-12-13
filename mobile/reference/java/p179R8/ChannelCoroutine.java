package p179R8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p159P8.AbstractCoroutine;
import p159P8.C1765o0;
import p159P8.C1777u0;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: R8.e, reason: use source file name */
/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0013\u001a\u00020\u00032\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0096\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096Aø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00028\u0000H\u0096Aø\u0001\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u001b\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010*\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00060"}, m34209d2 = {"LR8/e;", "E", "LP8/a;", "Le7/E;", "LR8/d;", "Lj7/g;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(Lj7/g;LR8/d;ZZ)V", "", "cause", "g", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "k", "(Lkotlin/jvm/functions/Function1;)V", "LR8/f;", "iterator", "()LR8/f;", "LR8/h;", "c", "(Lj7/d;)Ljava/lang/Object;", "element", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "y", "(Ljava/lang/Throwable;)V", "LR8/d;", "K0", "()LR8/d;", "m", "()Z", "isClosedForSend", "J0", "channel", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class ChannelCoroutine<E> extends AbstractCoroutine<Unit> implements Channel<E> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Channel<E> _channel;

    public ChannelCoroutine(CoroutineContext4 coroutineContext4, Channel<E> channel, boolean z9, boolean z10) {
        super(coroutineContext4, z9, z10);
        this._channel = channel;
    }

    /* JADX INFO: renamed from: K0 */
    public final Channel<E> m10502K0() {
        return this._channel;
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: a */
    public Object mo10424a(E e10, Continuation<? super Unit> continuation) {
        return this._channel.mo10424a(e10, continuation);
    }

    @Override // p179R8.Channel7
    /* JADX INFO: renamed from: b */
    public Object mo10426b() {
        return this._channel.mo10426b();
    }

    @Override // p179R8.Channel7
    /* JADX INFO: renamed from: c */
    public Object mo10428c(Continuation<? super Channel4<? extends E>> continuation) {
        Object objMo10428c = this._channel.mo10428c(continuation);
        Intrinsics2.m33856d();
        return objMo10428c;
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: g */
    public boolean mo10433g(Throwable cause) {
        return this._channel.mo10433g(cause);
    }

    @Override // p159P8.C1777u0, p159P8.Job3
    /* JADX INFO: renamed from: i */
    public final void mo9998i(CancellationException cause) {
        if (m10050W()) {
            return;
        }
        if (cause == null) {
            cause = new C1765o0(mo9924B(), null, this);
        }
        mo10073y(cause);
    }

    @Override // p179R8.Channel7
    public Channel2<E> iterator() {
        return this._channel.iterator();
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: k */
    public void mo10439k(Function1<? super Throwable, Unit> handler) {
        this._channel.mo10439k(handler);
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo10441l(E element) {
        return this._channel.mo10441l(element);
    }

    @Override // p179R8.Channel8
    /* JADX INFO: renamed from: m */
    public boolean mo10443m() {
        return this._channel.mo10443m();
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: y */
    public void mo10073y(Throwable cause) {
        CancellationException cancellationExceptionM10032y0 = C1777u0.m10032y0(this, cause, null, 1, null);
        this._channel.mo10436i(cancellationExceptionM10032y0);
        m10070w(cancellationExceptionM10032y0);
    }

    /* JADX INFO: renamed from: J0 */
    public final Channel<E> m10501J0() {
        return this;
    }
}
