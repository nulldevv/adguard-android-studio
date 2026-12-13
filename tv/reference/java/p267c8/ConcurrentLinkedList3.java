package p267c8;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: c8.d, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aN\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00028\u0000\"\u000e\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m19802d2 = {"Lc8/C;", "S", "", "id", "Lkotlin/Function2;", "createNewSegment", "Lc8/D;", "c", "(Lc8/C;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lc8/e;", "N", "b", "(Lc8/e;)Lc8/e;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILkotlin/jvm/functions/Function1;)Z", "Lc8/F;", "a", "Lc8/F;", "CLOSED", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class ConcurrentLinkedList3 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f8585a = new Symbol("CLOSED");

    /* JADX INFO: renamed from: b */
    public static final <N extends ConcurrentLinkedList4<N>> N m10361b(N n9) {
        while (true) {
            Object objM10368f = n9.m10368f();
            if (objM10368f == f8585a) {
                return n9;
            }
            ConcurrentLinkedList4 concurrentLinkedList4 = (ConcurrentLinkedList4) objM10368f;
            if (concurrentLinkedList4 != null) {
                n9 = (N) concurrentLinkedList4;
            } else if (n9.m10371j()) {
                return n9;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <S extends ConcurrentLinkedList<S>> Object m10362c(S s9, long j9, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s9.id >= j9 && !s9.mo10310h()) {
                return ConcurrentLinkedList2.m10314a(s9);
            }
            Object objM10368f = s9.m10368f();
            if (objM10368f == f8585a) {
                return ConcurrentLinkedList2.m10314a(f8585a);
            }
            S sMo26418invoke = (S) ((ConcurrentLinkedList4) objM10368f);
            if (sMo26418invoke == null) {
                sMo26418invoke = function2.mo26418invoke(Long.valueOf(s9.id + 1), s9);
                if (s9.m10373l(sMo26418invoke)) {
                    if (s9.mo10310h()) {
                        s9.m10372k();
                    }
                }
            }
            s9 = (Object) sMo26418invoke;
        }
    }
}
