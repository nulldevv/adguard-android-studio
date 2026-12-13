package p338i8;

import p328h8.Buffer;
import p328h8.C5571v;
import p328h8.Options;
import p328h8.Segment2;
import p328h8.Util4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i8.a, reason: use source file name */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000f\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\" \u0010\u001a\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m19802d2 = {"Lh8/o;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "b", "(Lh8/o;I[BII)Z", "Lh8/b;", "Lh8/j;", "options", "selectTruncated", "c", "(Lh8/b;Lh8/j;Z)I", "Lh8/b$a;", "unsafeCursor", "a", "(Lh8/b;Lh8/b$a;)Lh8/b$a;", "[B", "getHEX_DIGIT_BYTES", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Buffer2 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f14029a = C5571v.m15504a("0123456789abcdef");

    /* JADX INFO: renamed from: a */
    public static final Buffer.a m15784a(Buffer buffer, Buffer.a unsafeCursor) {
        Intrinsics.m19859f(buffer, "<this>");
        Intrinsics.m19859f(unsafeCursor, "unsafeCursor");
        Buffer.a aVarM15383d = Util4.m15383d(unsafeCursor);
        if (aVarM15383d.buffer != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        aVarM15383d.buffer = buffer;
        aVarM15383d.readWrite = true;
        return aVarM15383d;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m15785b(Segment2 segment, int i9, byte[] bytes, int i10, int i11) {
        Intrinsics.m19859f(segment, "segment");
        Intrinsics.m19859f(bytes, "bytes");
        int i12 = segment.limit;
        byte[] bArr = segment.data;
        while (i10 < i11) {
            if (i9 == i12) {
                segment = segment.next;
                Intrinsics.m19856c(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i9 = segment.pos;
                i12 = segment.limit;
            }
            if (bArr[i9] != bytes[i10]) {
                return false;
            }
            i9++;
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final int m15786c(Buffer buffer, Options options, boolean z9) {
        int i9;
        int i10;
        Segment2 segment2;
        int i11;
        int i12;
        Intrinsics.m19859f(buffer, "<this>");
        Intrinsics.m19859f(options, "options");
        Segment2 segment3 = buffer.head;
        if (segment3 == null) {
            return z9 ? -2 : -1;
        }
        byte[] bArr = segment3.data;
        int i13 = segment3.pos;
        int i14 = segment3.limit;
        int[] iArrM15478e = options.getTrie();
        Segment2 segment4 = segment3;
        int i15 = -1;
        int i16 = 0;
        loop0: while (true) {
            int i17 = i16 + 1;
            int i18 = iArrM15478e[i16];
            int i19 = i16 + 2;
            int i20 = iArrM15478e[i17];
            if (i20 != -1) {
                i15 = i20;
            }
            if (segment4 == null) {
                break;
            }
            if (i18 >= 0) {
                i9 = i13 + 1;
                int i21 = bArr[i13] & 255;
                int i22 = i19 + i18;
                while (i19 != i22) {
                    if (i21 == iArrM15478e[i19]) {
                        i10 = iArrM15478e[i19 + i18];
                        if (i9 == i14) {
                            segment4 = segment4.next;
                            Intrinsics.m19856c(segment4);
                            i9 = segment4.pos;
                            bArr = segment4.data;
                            i14 = segment4.limit;
                            if (segment4 == segment3) {
                                segment4 = null;
                            }
                        }
                    } else {
                        i19++;
                    }
                }
                return i15;
            }
            int i23 = i19 + (i18 * (-1));
            while (true) {
                int i24 = i13 + 1;
                int i25 = i19 + 1;
                if ((bArr[i13] & 255) != iArrM15478e[i19]) {
                    return i15;
                }
                boolean z10 = i25 == i23;
                if (i24 == i14) {
                    Intrinsics.m19856c(segment4);
                    Segment2 segment5 = segment4.next;
                    Intrinsics.m19856c(segment5);
                    i12 = segment5.pos;
                    byte[] bArr2 = segment5.data;
                    i11 = segment5.limit;
                    if (segment5 != segment3) {
                        segment2 = segment5;
                        bArr = bArr2;
                    } else {
                        if (!z10) {
                            break loop0;
                        }
                        bArr = bArr2;
                        segment2 = null;
                    }
                } else {
                    segment2 = segment4;
                    i11 = i14;
                    i12 = i24;
                }
                if (z10) {
                    i10 = iArrM15478e[i25];
                    i9 = i12;
                    i14 = i11;
                    segment4 = segment2;
                    break;
                }
                i13 = i12;
                i14 = i11;
                segment4 = segment2;
                i19 = i25;
            }
            if (i10 >= 0) {
                return i10;
            }
            i16 = -i10;
            i13 = i9;
        }
        if (z9) {
            return -2;
        }
        return i15;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m15787d(Buffer buffer, Options options, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m15786c(buffer, options, z9);
    }
}
