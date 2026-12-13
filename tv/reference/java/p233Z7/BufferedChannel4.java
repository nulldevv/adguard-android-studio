package p233Z7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p215X7.CancellableContinuationImpl5;
import p215X7.Waiter2;
import p267c8.ConcurrentLinkedList;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: Z7.s, reason: use source file name */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001e\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m19802d2 = {"LZ7/s;", "E", "LX7/M0;", "LX7/m;", "LZ7/h;", "cont", "<init>", "(LX7/m;)V", "Lc8/C;", "segment", "", "index", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Lc8/C;I)V", "e", "LX7/m;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class BufferedChannel4<E> implements Waiter2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CancellableContinuationImpl5<Channel4<? extends E>> cont;

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedChannel4(CancellableContinuationImpl5<? super Channel4<? extends E>> cancellableContinuationImpl5) {
        this.cont = cancellableContinuationImpl5;
    }

    @Override // p215X7.Waiter2
    /* JADX INFO: renamed from: d */
    public void mo7858d(ConcurrentLinkedList<?> segment, int index) {
        this.cont.mo7858d(segment, index);
    }
}
