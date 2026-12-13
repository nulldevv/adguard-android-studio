package p209U8;

import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: U8.d, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aN\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00028\u0000\"\u000e\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\t*\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\u0013\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m34209d2 = {"LU8/C;", "S", "", "id", "Lkotlin/Function2;", "createNewSegment", "LU8/D;", "c", "(LU8/C;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "LU8/e;", "N", "b", "(LU8/e;)LU8/e;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILkotlin/jvm/functions/Function1;)Z", "LU8/F;", "a", "LU8/F;", "CLOSED", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class ConcurrentLinkedList3 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f10508a = new Symbol("CLOSED");

    /* JADX INFO: renamed from: b */
    public static final <N extends ConcurrentLinkedList4<N>> N m11939b(N n10) {
        while (true) {
            Object objM11946f = n10.m11946f();
            if (objM11946f == f10508a) {
                return n10;
            }
            ConcurrentLinkedList4 concurrentLinkedList4 = (ConcurrentLinkedList4) objM11946f;
            if (concurrentLinkedList4 != null) {
                n10 = (N) concurrentLinkedList4;
            } else if (n10.m11949j()) {
                return n10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <S extends ConcurrentLinkedList<S>> Object m11940c(S s10, long j10, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s10.id >= j10 && !s10.mo11888h()) {
                return ConcurrentLinkedList2.m11892a(s10);
            }
            Object objM11946f = s10.m11946f();
            if (objM11946f == f10508a) {
                return ConcurrentLinkedList2.m11892a(f10508a);
            }
            S sMo40893invoke = (S) ((ConcurrentLinkedList4) objM11946f);
            if (sMo40893invoke == null) {
                sMo40893invoke = function2.mo40893invoke(Long.valueOf(s10.id + 1), s10);
                if (s10.m11951l(sMo40893invoke)) {
                    if (s10.mo11888h()) {
                        s10.m11950k();
                    }
                }
            }
            s10 = (Object) sMo40893invoke;
        }
    }
}
