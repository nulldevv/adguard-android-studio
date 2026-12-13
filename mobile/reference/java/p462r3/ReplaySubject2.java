package p462r3;

import java.util.Iterator;
import p323e7.Unit;
import p334f7.ArrayDeque;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r3.a, reason: use source file name */
/* JADX INFO: compiled from: ReplaySubject.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lr3/a;", "T", "Lr3/b;", "", "bufferSize", "<init>", "(I)V", "", "dataType", "data", "Le7/E;", "a", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function2;", "block", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "e", "()V", "I", "Lf7/h;", "c", "Lf7/h;", "buffer", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ReplaySubject2<T> extends Subject2<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int bufferSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayDeque<T> buffer;

    public ReplaySubject2(int i10) {
        this.bufferSize = i10;
        this.buffer = new ArrayDeque<>(i10);
    }

    @Override // p462r3.Subject2
    /* JADX INFO: renamed from: a */
    public void mo37728a(Object dataType, T data) {
        Intrinsics3.m34267g(dataType, "dataType");
        super.mo37728a(dataType, data);
        if (this.buffer.size() >= this.bufferSize) {
            this.buffer.remove(0);
        }
        this.buffer.addLast(data);
    }

    @Override // p462r3.Subject2
    /* JADX INFO: renamed from: b */
    public void mo37729b(Object dataType, Function2<Object, ? super T, Unit> block) {
        Intrinsics3.m34267g(dataType, "dataType");
        Intrinsics3.m34267g(block, "block");
        super.mo37729b(dataType, block);
        Iterator<T> it = this.buffer.iterator();
        while (it.hasNext()) {
            block.mo40893invoke(dataType, it.next());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m37730e() {
        this.buffer.clear();
    }
}
