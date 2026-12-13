package p452u2;

import java.util.Iterator;
import p376m6.Unit;
import p386n6.ArrayDeque;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u2.a, reason: use source file name */
/* JADX INFO: compiled from: ReplaySubject.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"Lu2/a;", "T", "Lu2/b;", "", "bufferSize", "<init>", "(I)V", "", "dataType", "data", "Lm6/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function2;", "block", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "e", "()V", "I", "Ln6/h;", "c", "Ln6/h;", "buffer", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ReplaySubject2<T> extends Subject2<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int bufferSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayDeque<T> buffer;

    public ReplaySubject2(int i9) {
        this.bufferSize = i9;
        this.buffer = new ArrayDeque<>(i9);
    }

    @Override // p452u2.Subject2
    /* JADX INFO: renamed from: a */
    public void mo25097a(Object dataType, T data) {
        Intrinsics.m19859f(dataType, "dataType");
        super.mo25097a(dataType, data);
        if (this.buffer.size() >= this.bufferSize) {
            this.buffer.remove(0);
        }
        this.buffer.addLast(data);
    }

    @Override // p452u2.Subject2
    /* JADX INFO: renamed from: b */
    public void mo25098b(Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics.m19859f(dataType, "dataType");
        Intrinsics.m19859f(block, "block");
        super.mo25098b(dataType, block);
        Iterator<T> it = this.buffer.iterator();
        while (it.hasNext()) {
            block.mo26418invoke(dataType, it.next());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m25099e() {
        this.buffer.clear();
    }
}
