package p267c8;

import p267c8.ConcurrentLinkedList;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c8.D, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0014\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m19802d2 = {"Lc8/D;", "Lc8/C;", "S", "", "value", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "c", "(Ljava/lang/Object;)Z", "isClosed", "b", "(Ljava/lang/Object;)Lc8/C;", "getSegment$annotations", "()V", "segment", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class ConcurrentLinkedList2<S extends ConcurrentLinkedList<S>> {
    /* JADX INFO: renamed from: b */
    public static final S m10315b(Object obj) {
        if (obj == ConcurrentLinkedList3.f8585a) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        Intrinsics.m19857d(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) obj;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10316c(Object obj) {
        return obj == ConcurrentLinkedList3.f8585a;
    }

    /* JADX INFO: renamed from: a */
    public static <S extends ConcurrentLinkedList<S>> Object m10314a(Object obj) {
        return obj;
    }
}
