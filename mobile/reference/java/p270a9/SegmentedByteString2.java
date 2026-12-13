package p270a9;

import p259Z8.SegmentedByteString;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a9.c, reason: use source file name */
/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"", "", "value", "fromIndex", "toIndex", "a", "([IIII)I", "LZ8/q;", "pos", "b", "(LZ8/q;I)I", "okio"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SegmentedByteString2 {
    /* JADX INFO: renamed from: a */
    public static final int m14557a(int[] iArr, int i10, int i11, int i12) {
        Intrinsics3.m34267g(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m14558b(SegmentedByteString segmentedByteString, int i10) {
        Intrinsics3.m34267g(segmentedByteString, "<this>");
        int iM14557a = m14557a(segmentedByteString.getDirectory(), i10 + 1, 0, segmentedByteString.getSegments().length);
        return iM14557a >= 0 ? iM14557a : ~iM14557a;
    }
}
