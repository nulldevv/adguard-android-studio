package p270a9;

import p259Z8.Buffer;
import p259Z8.C2722v;
import p259Z8.Options;
import p259Z8.Segment2;
import p259Z8.Util2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a9.a, reason: use source file name */
/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000f\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\" \u0010\u001a\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LZ8/o;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "b", "(LZ8/o;I[BII)Z", "LZ8/b;", "LZ8/j;", "options", "selectTruncated", "c", "(LZ8/b;LZ8/j;Z)I", "LZ8/b$a;", "unsafeCursor", "a", "(LZ8/b;LZ8/b$a;)LZ8/b$a;", "[B", "getHEX_DIGIT_BYTES", "()[B", "getHEX_DIGIT_BYTES$annotations", "()V", "HEX_DIGIT_BYTES", "okio"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Buffer2 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f13022a = C2722v.m14224a("0123456789abcdef");

    /* JADX INFO: renamed from: a */
    public static final Buffer.a m14549a(Buffer buffer, Buffer.a unsafeCursor) {
        Intrinsics3.m34267g(buffer, "<this>");
        Intrinsics3.m34267g(unsafeCursor, "unsafeCursor");
        Buffer.a aVarM14103d = Util2.m14103d(unsafeCursor);
        if (aVarM14103d.buffer != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        aVarM14103d.buffer = buffer;
        aVarM14103d.readWrite = true;
        return aVarM14103d;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m14550b(Segment2 segment, int i10, byte[] bytes, int i11, int i12) {
        Intrinsics3.m34267g(segment, "segment");
        Intrinsics3.m34267g(bytes, "bytes");
        int i13 = segment.limit;
        byte[] bArr = segment.data;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.next;
                Intrinsics3.m34264d(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i10 = segment.pos;
                i13 = segment.limit;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final int m14551c(Buffer buffer, Options options, boolean z9) {
        int i10;
        int i11;
        Segment2 segment2;
        int i12;
        int i13;
        Intrinsics3.m34267g(buffer, "<this>");
        Intrinsics3.m34267g(options, "options");
        Segment2 segment3 = buffer.head;
        if (segment3 == null) {
            return z9 ? -2 : -1;
        }
        byte[] bArr = segment3.data;
        int i14 = segment3.pos;
        int i15 = segment3.limit;
        int[] iArrM14198e = options.getTrie();
        Segment2 segment4 = segment3;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrM14198e[i17];
            int i20 = i17 + 2;
            int i21 = iArrM14198e[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (segment4 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrM14198e[i20]) {
                        i11 = iArrM14198e[i20 + i19];
                        if (i10 == i15) {
                            segment4 = segment4.next;
                            Intrinsics3.m34264d(segment4);
                            i10 = segment4.pos;
                            bArr = segment4.data;
                            i15 = segment4.limit;
                            if (segment4 == segment3) {
                                segment4 = null;
                            }
                        }
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) != iArrM14198e[i20]) {
                    return i16;
                }
                boolean z10 = i26 == i24;
                if (i25 == i15) {
                    Intrinsics3.m34264d(segment4);
                    Segment2 segment5 = segment4.next;
                    Intrinsics3.m34264d(segment5);
                    i13 = segment5.pos;
                    byte[] bArr2 = segment5.data;
                    i12 = segment5.limit;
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
                    i12 = i15;
                    i13 = i25;
                }
                if (z10) {
                    i11 = iArrM14198e[i26];
                    i10 = i13;
                    i15 = i12;
                    segment4 = segment2;
                    break;
                }
                i14 = i13;
                i15 = i12;
                segment4 = segment2;
                i20 = i26;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z9) {
            return -2;
        }
        return i16;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m14552d(Buffer buffer, Options options, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m14551c(buffer, options, z9);
    }
}
