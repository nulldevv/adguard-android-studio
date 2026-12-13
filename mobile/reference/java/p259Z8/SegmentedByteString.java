package p259Z8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p270a9.SegmentedByteString2;
import p334f7._ArraysJvm;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.q, reason: use source file name */
/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010!\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0010¢\u0006\u0004\b'\u0010\u0014J\u001a\u0010)\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010(H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\u0001H\u0002¢\u0006\u0004\b-\u0010.R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u00102\u001a\u0004\b3\u00104¨\u00065"}, m34209d2 = {"LZ8/q;", "LZ8/e;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "", "m", "()Ljava/lang/String;", "", "pos", "", "o", "(I)B", "k", "()I", "A", "()[B", "LZ8/b;", "buffer", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Le7/E;", "x", "(LZ8/b;II)V", "other", "otherOffset", "", "p", "(ILZ8/e;II)Z", "q", "(I[BII)Z", TypedValues.Attributes.S_TARGET, "targetOffset", DateTokenConverter.CONVERTER_KEY, "(I[BII)V", "n", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "B", "()LZ8/e;", "[[B", "z", "()[[B", "[I", "y", "()[I", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SegmentedByteString extends ByteString {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final transient byte[][] segments;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString.f12757l.getData());
        Intrinsics3.m34267g(segments, "segments");
        Intrinsics3.m34267g(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    /* JADX INFO: renamed from: A */
    public byte[] m14217A() {
        byte[] bArr = new byte[m14179u()];
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            int i15 = i14 - i11;
            _ArraysJvm.m28431g(getSegments()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: B */
    public final ByteString m14218B() {
        return new ByteString(m14217A());
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: d */
    public void mo14166d(int offset, byte[] target, int targetOffset, int byteCount) {
        Intrinsics3.m34267g(target, "target");
        long j10 = byteCount;
        Util2.m14101b(m14179u(), offset, j10);
        Util2.m14101b(target.length, targetOffset, j10);
        int i10 = byteCount + offset;
        int iM14558b = SegmentedByteString2.m14558b(this, offset);
        while (offset < i10) {
            int i11 = iM14558b == 0 ? 0 : getDirectory()[iM14558b - 1];
            int i12 = getDirectory()[iM14558b] - i11;
            int i13 = getDirectory()[getSegments().length + iM14558b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            int i14 = i13 + (offset - i11);
            _ArraysJvm.m28431g(getSegments()[iM14558b], target, targetOffset, i14, i14 + iMin);
            targetOffset += iMin;
            offset += iMin;
            iM14558b++;
        }
    }

    @Override // p259Z8.ByteString
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof ByteString) {
            ByteString byteString = (ByteString) other;
            if (byteString.m14179u() == m14179u() && mo14175p(0, byteString, 0, m14179u())) {
                return true;
            }
        }
        return false;
    }

    @Override // p259Z8.ByteString
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = getDirectory()[length + i10];
            int i14 = getDirectory()[i10];
            byte[] bArr = getSegments()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        m14177r(i11);
        return i11;
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: k */
    public int mo14170k() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: m */
    public String mo14172m() {
        return m14218B().mo14172m();
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: n */
    public byte[] mo14173n() {
        return m14217A();
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: o */
    public byte mo14174o(int pos) {
        Util2.m14101b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iM14558b = SegmentedByteString2.m14558b(this, pos);
        return getSegments()[iM14558b][(pos - (iM14558b == 0 ? 0 : getDirectory()[iM14558b - 1])) + getDirectory()[getSegments().length + iM14558b]];
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: p */
    public boolean mo14175p(int offset, ByteString other, int otherOffset, int byteCount) {
        Intrinsics3.m34267g(other, "other");
        if (offset < 0 || offset > m14179u() - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iM14558b = SegmentedByteString2.m14558b(this, offset);
        while (offset < i10) {
            int i11 = iM14558b == 0 ? 0 : getDirectory()[iM14558b - 1];
            int i12 = getDirectory()[iM14558b] - i11;
            int i13 = getDirectory()[getSegments().length + iM14558b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!other.mo14176q(otherOffset, getSegments()[iM14558b], i13 + (offset - i11), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM14558b++;
        }
        return true;
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: q */
    public boolean mo14176q(int offset, byte[] other, int otherOffset, int byteCount) {
        Intrinsics3.m34267g(other, "other");
        if (offset < 0 || offset > m14179u() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i10 = byteCount + offset;
        int iM14558b = SegmentedByteString2.m14558b(this, offset);
        while (offset < i10) {
            int i11 = iM14558b == 0 ? 0 : getDirectory()[iM14558b - 1];
            int i12 = getDirectory()[iM14558b] - i11;
            int i13 = getDirectory()[getSegments().length + iM14558b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            if (!Util2.m14100a(getSegments()[iM14558b], i13 + (offset - i11), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iM14558b++;
        }
        return true;
    }

    @Override // p259Z8.ByteString
    public String toString() {
        return m14218B().toString();
    }

    @Override // p259Z8.ByteString
    /* JADX INFO: renamed from: x */
    public void mo14182x(Buffer buffer, int offset, int byteCount) {
        Intrinsics3.m34267g(buffer, "buffer");
        int i10 = offset + byteCount;
        int iM14558b = SegmentedByteString2.m14558b(this, offset);
        while (offset < i10) {
            int i11 = iM14558b == 0 ? 0 : getDirectory()[iM14558b - 1];
            int i12 = getDirectory()[iM14558b] - i11;
            int i13 = getDirectory()[getSegments().length + iM14558b];
            int iMin = Math.min(i10, i12 + i11) - offset;
            int i14 = i13 + (offset - i11);
            Segment2 segment2 = new Segment2(getSegments()[iM14558b], i14, i14 + iMin, true, false);
            Segment2 segment3 = buffer.head;
            if (segment3 == null) {
                segment2.prev = segment2;
                segment2.next = segment2;
                buffer.head = segment2;
            } else {
                Intrinsics3.m34264d(segment3);
                Segment2 segment4 = segment3.prev;
                Intrinsics3.m34264d(segment4);
                segment4.m14210c(segment2);
            }
            offset += iMin;
            iM14558b++;
        }
        buffer.m14126U0(buffer.getSize() + ((long) byteCount));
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
