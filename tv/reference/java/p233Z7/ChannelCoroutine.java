package p233Z7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.CancellationException;
import p215X7.AbstractCoroutine;
import p215X7.C1840o0;
import p215X7.C1852u0;
import p376m6.Unit;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Z7.e, reason: use source file name */
/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0013\u001a\u00020\u00032\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0096\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096Aø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00028\u0000H\u0096Aø\u0001\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u001b\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\b8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010*\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00060"}, m19802d2 = {"LZ7/e;", "E", "LX7/a;", "Lm6/E;", "LZ7/d;", "Lr6/g;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(Lr6/g;LZ7/d;ZZ)V", "", "cause", "e", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "k", "(Lkotlin/jvm/functions/Function1;)V", "LZ7/f;", "iterator", "()LZ7/f;", "LZ7/h;", "g", "(Lr6/d;)Ljava/lang/Object;", "element", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/concurrent/CancellationException;)V", "y", "(Ljava/lang/Throwable;)V", "LZ7/d;", "K0", "()LZ7/d;", "n", "()Z", "isClosedForSend", "J0", "channel", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class ChannelCoroutine<E> extends AbstractCoroutine<Unit> implements Channel<E> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Channel<E> _channel;

    public ChannelCoroutine(CoroutineContext4 coroutineContext4, Channel<E> channel, boolean z9, boolean z10) {
        super(coroutineContext4, z9, z10);
        this._channel = channel;
    }

    /* JADX INFO: renamed from: K0 */
    public final Channel<E> m8615K0() {
        return this._channel;
    }

    @Override // p233Z7.Channel7
    /* JADX INFO: renamed from: a */
    public Object mo8537a() {
        return this._channel.mo8537a();
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: d */
    public Object mo8541d(E e9, Continuation<? super Unit> continuation) {
        return this._channel.mo8541d(e9, continuation);
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: e */
    public boolean mo8543e(Throwable cause) {
        return this._channel.mo8543e(cause);
    }

    @Override // p233Z7.Channel7
    /* JADX INFO: renamed from: g */
    public Object mo8546g(Continuation<? super Channel4<? extends E>> continuation) {
        Object objMo8546g = this._channel.mo8546g(continuation);
        Intrinsics3.m23916d();
        return objMo8546g;
    }

    @Override // p215X7.C1852u0, p215X7.Job3
    /* JADX INFO: renamed from: i */
    public final void mo7987i(CancellationException cause) {
        if (m8039Y()) {
            return;
        }
        if (cause == null) {
            cause = new C1840o0(mo7913C(), null, this);
        }
        mo8062y(cause);
    }

    @Override // p233Z7.Channel7
    public Channel2<E> iterator() {
        return this._channel.iterator();
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: k */
    public void mo8552k(Function1<? super Throwable, Unit> handler) {
        this._channel.mo8552k(handler);
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: l */
    public Object mo8554l(E element) {
        return this._channel.mo8554l(element);
    }

    @Override // p233Z7.Channel8
    /* JADX INFO: renamed from: n */
    public boolean mo8557n() {
        return this._channel.mo8557n();
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: y */
    public void mo8062y(Throwable cause) {
        CancellationException cancellationExceptionM8021y0 = C1852u0.m8021y0(this, cause, null, 1, null);
        this._channel.mo8549i(cancellationExceptionM8021y0);
        m8058w(cancellationExceptionM8021y0);
    }

    /* JADX INFO: renamed from: J0 */
    public final Channel<E> m8614J0() {
        return this;
    }
}
