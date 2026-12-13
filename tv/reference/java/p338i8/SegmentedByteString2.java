package p338i8;

import p328h8.SegmentedByteString;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i8.c, reason: use source file name */
/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"", "", "value", "fromIndex", "toIndex", "a", "([IIII)I", "Lh8/q;", "pos", "b", "(Lh8/q;I)I", "okio"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class SegmentedByteString2 {
    /* JADX INFO: renamed from: a */
    public static final int m15792a(int[] iArr, int i9, int i10, int i11) {
        Intrinsics.m19859f(iArr, "<this>");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int i14 = iArr[i13];
            if (i14 < i9) {
                i10 = i13 + 1;
            } else {
                if (i14 <= i9) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return (-i10) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m15793b(SegmentedByteString segmentedByteString, int i9) {
        Intrinsics.m19859f(segmentedByteString, "<this>");
        int iM15792a = m15792a(segmentedByteString.getDirectory(), i9 + 1, 0, segmentedByteString.getSegments().length);
        return iM15792a >= 0 ? iM15792a : ~iM15792a;
    }
}
