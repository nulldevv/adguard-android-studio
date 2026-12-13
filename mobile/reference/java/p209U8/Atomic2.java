package p209U8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.b, reason: use source file name */
/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bR\u0013\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00108\u0002X\u0082\u0004¨\u0006\u0012"}, m34209d2 = {"LU8/b;", "T", "LU8/y;", "<init>", "()V", "affected", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "failure", "Le7/E;", "b", "(Ljava/lang/Object;Ljava/lang/Object;)V", "a", "decision", "c", "Lkotlinx/atomicfu/AtomicRef;", "_consensus", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class Atomic2<T> extends Atomic3 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f10506a = AtomicReferenceFieldUpdater.newUpdater(Atomic2.class, Object.class, "_consensus");
    private volatile Object _consensus = Atomic.f10505a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p209U8.Atomic3
    /* JADX INFO: renamed from: a */
    public final Object mo11934a(Object affected) {
        Object objM11936c = f10506a.get(this);
        if (objM11936c == Atomic.f10505a) {
            objM11936c = m11936c(mo10087d(affected));
        }
        mo11935b(affected, objM11936c);
        return objM11936c;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo11935b(T affected, Object failure);

    /* JADX INFO: renamed from: c */
    public final Object m11936c(Object decision) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10506a;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Object obj2 = Atomic.f10505a;
        if (obj != obj2) {
            return obj;
        }
        return C3056a.m14866a(atomicReferenceFieldUpdater, this, obj2, decision) ? decision : atomicReferenceFieldUpdater.get(this);
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo10087d(T affected);
}
