package p267c8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.b, reason: use source file name */
/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bR\u0013\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00108\u0002X\u0082\u0004¨\u0006\u0012"}, m19802d2 = {"Lc8/b;", "T", "Lc8/y;", "<init>", "()V", "affected", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "failure", "Lm6/E;", "b", "(Ljava/lang/Object;Ljava/lang/Object;)V", "a", "decision", "c", "Lkotlinx/atomicfu/AtomicRef;", "_consensus", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class Atomic2<T> extends Atomic3 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f8583a = AtomicReferenceFieldUpdater.newUpdater(Atomic2.class, Object.class, "_consensus");
    private volatile Object _consensus = Atomic.f8582a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p267c8.Atomic3
    /* JADX INFO: renamed from: a */
    public final Object mo10356a(Object affected) {
        Object objM10358c = f8583a.get(this);
        if (objM10358c == Atomic.f8582a) {
            objM10358c = m10358c(mo8076d(affected));
        }
        mo10357b(affected, objM10358c);
        return objM10358c;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo10357b(T affected, Object failure);

    /* JADX INFO: renamed from: c */
    public final Object m10358c(Object decision) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8583a;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Object obj2 = Atomic.f8582a;
        if (obj != obj2) {
            return obj;
        }
        return C2335a.m9216a(atomicReferenceFieldUpdater, this, obj2, decision) ? decision : atomicReferenceFieldUpdater.get(this);
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo8076d(T affected);
}
