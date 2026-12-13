package p328h8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import p338i8.SegmentedByteString2;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.q, reason: use source file name */
/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010!\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0010¢\u0006\u0004\b'\u0010\u0014J\u001a\u0010)\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010(H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\u0001H\u0002¢\u0006\u0004\b-\u0010.R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m19802d2 = {"Lh8/q;", "Lh8/e;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "", "m", "()Ljava/lang/String;", "", "pos", "", "p", "(I)B", "k", "()I", "A", "()[B", "Lh8/b;", "buffer", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Lm6/E;", "x", "(Lh8/b;II)V", "other", "otherOffset", "", "q", "(ILh8/e;II)Z", "r", "(I[BII)Z", TypedValues.Attributes.S_TARGET, "targetOffset", "e", "(I[BII)V", "o", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "B", "()Lh8/e;", "[[B", "z", "()[[B", "n", "[I", "y", "()[I", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SegmentedByteString extends ByteString2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final transient byte[][] segments;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString2.f13770l.getData());
        Intrinsics.m19859f(segments, "segments");
        Intrinsics.m19859f(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    /* JADX INFO: renamed from: A */
    public byte[] m15497A() {
        byte[] bArr = new byte[m15459u()];
        int length = getSegments().length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            int i12 = getDirectory()[length + i9];
            int i13 = getDirectory()[i9];
            int i14 = i13 - i10;
            _ArraysJvm.m22137g(getSegments()[i9], bArr, i11, i12, i12 + i14);
            i11 += i14;
            i9++;
            i10 = i13;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: B */
    public final ByteString2 m15498B() {
        return new ByteString2(m15497A());
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: e */
    public void mo15446e(int offset, byte[] target, int targetOffset, int byteCount) {
        Intrinsics.m19859f(target, "target");
        long j9 = byteCount;
        Util4.m15381b(m15459u(), offset, j9);
        Util4.m15381b(target.length, targetOffset, j9);
        int i9 = byteCount + offset;
        int iM15793b = SegmentedByteString2.m15793b(this, offset);
        while (offset < i9) {
            int i10 = iM15793b == 0 ? 0 : getDirectory()[iM15793b - 1];
            int i11 = getDirectory()[iM15793b] - i10;
            int i12 = getDirectory()[getSegments().length + iM15793b];
            int iMin = Math.min(i9, i11 + i10) - offset;
            int i13 = i12 + (offset - i10);
            _ArraysJvm.m22137g(getSegments()[iM15793b], target, targetOffset, i13, i13 + iMin);
            targetOffset += iMin;
            offset += iMin;
            iM15793b++;
        }
    }

    @Override // p328h8.ByteString2
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString2) {
            ByteString2 byteString2 = (ByteString2) other;
            if (byteString2.m15459u() == m15459u() && mo15455q(0, byteString2, 0, m15459u())) {
                return true;
            }
        }
        return false;
    }

    @Override // p328h8.ByteString2
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            int i12 = getDirectory()[length + i9];
            int i13 = getDirectory()[i9];
            byte[] bArr = getSegments()[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        m15457s(i10);
        return i10;
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: k */
    public int mo15450k() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: m */
    public String mo15452m() {
        return m15498B().mo15452m();
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: o */
    public byte[] mo15453o() {
        return m15497A();
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: p */
    public byte mo15454p(int pos) {
        Util4.m15381b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iM15793b = SegmentedByteString2.m15793b(this, pos);
        return getSegments()[iM15793b][(pos - (iM15793b == 0 ? 0 : getDirectory()[iM15793b - 1])) + getDirectory()[getSegments().length + iM15793b]];
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: q */
    public boolean mo15455q(int offset, ByteString2 other, int otherOffset, int byteCount) {
        Intrinsics.m19859f(other, "other");
        if (offset < 0 || offset > m15459u() - byteCount) {
            return false;
        }
        int i9 = byteCount + offset;
        int iM15793b = SegmentedByteString2.m15793b(this, offset);
        while (offset < i9) {
            int i10 = iM15793b == 0 ? 0 : getDirectory()[iM15793b - 1];
            int i11 = getDirectory()[iM15793b] - i10;
            int i12 = getDirectory()[getSegments().length + iM15793b];
            int iMin = Math.min(i9, i11 + i10) - offset;
            if (!other.mo15456r(otherOffset, getSegments()[iM15793b], i12 + (offset - i10), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM15793b++;
        }
        return true;
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: r */
    public boolean mo15456r(int offset, byte[] other, int otherOffset, int byteCount) {
        Intrinsics.m19859f(other, "other");
        if (offset < 0 || offset > m15459u() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i9 = byteCount + offset;
        int iM15793b = SegmentedByteString2.m15793b(this, offset);
        while (offset < i9) {
            int i10 = iM15793b == 0 ? 0 : getDirectory()[iM15793b - 1];
            int i11 = getDirectory()[iM15793b] - i10;
            int i12 = getDirectory()[getSegments().length + iM15793b];
            int iMin = Math.min(i9, i11 + i10) - offset;
            if (!Util4.m15380a(getSegments()[iM15793b], i12 + (offset - i10), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM15793b++;
        }
        return true;
    }

    @Override // p328h8.ByteString2
    public String toString() {
        return m15498B().toString();
    }

    @Override // p328h8.ByteString2
    /* JADX INFO: renamed from: x */
    public void mo15462x(Buffer buffer, int offset, int byteCount) {
        Intrinsics.m19859f(buffer, "buffer");
        int i9 = offset + byteCount;
        int iM15793b = SegmentedByteString2.m15793b(this, offset);
        while (offset < i9) {
            int i10 = iM15793b == 0 ? 0 : getDirectory()[iM15793b - 1];
            int i11 = getDirectory()[iM15793b] - i10;
            int i12 = getDirectory()[getSegments().length + iM15793b];
            int iMin = Math.min(i9, i11 + i10) - offset;
            int i13 = i12 + (offset - i10);
            Segment2 segment2 = new Segment2(getSegments()[iM15793b], i13, i13 + iMin, true, false);
            Segment2 segment3 = buffer.head;
            if (segment3 == null) {
                segment2.prev = segment2;
                segment2.next = segment2;
                buffer.head = segment2;
            } else {
                Intrinsics.m19856c(segment3);
                Segment2 segment4 = segment3.prev;
                Intrinsics.m19856c(segment4);
                segment4.m15490c(segment2);
            }
            offset += iMin;
            iM15793b++;
        }
        buffer.m15406P0(buffer.getSize() + ((long) byteCount));
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }
}
