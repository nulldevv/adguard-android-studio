package p390k8;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: k8.f, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedOutputStream2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f36597a;

    /* JADX INFO: renamed from: b */
    public final int f36598b;

    /* JADX INFO: renamed from: e */
    public final OutputStream f36601e;

    /* JADX INFO: renamed from: d */
    public int f36600d = 0;

    /* JADX INFO: renamed from: c */
    public int f36599c = 0;

    /* JADX INFO: renamed from: k8.f$a */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream2(OutputStream outputStream, byte[] bArr) {
        this.f36601e = outputStream;
        this.f36597a = bArr;
        this.f36598b = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public static int m33947A(int i10, long j10) {
        return m33950D(i10) + m33948B(j10);
    }

    /* JADX INFO: renamed from: B */
    public static int m33948B(long j10) {
        return m33978w(m33954H(j10));
    }

    /* JADX INFO: renamed from: C */
    public static int m33949C(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m33977v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported.", e10);
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m33950D(int i10) {
        return m33977v(WireFormat2.m34183c(i10, 0));
    }

    /* JADX INFO: renamed from: E */
    public static int m33951E(int i10) {
        return m33977v(i10);
    }

    /* JADX INFO: renamed from: F */
    public static int m33952F(long j10) {
        return m33978w(j10);
    }

    /* JADX INFO: renamed from: G */
    public static int m33953G(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: H */
    public static long m33954H(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: J */
    public static CodedOutputStream2 m33955J(OutputStream outputStream, int i10) {
        return new CodedOutputStream2(outputStream, new byte[i10]);
    }

    /* JADX INFO: renamed from: a */
    public static int m33956a(int i10, boolean z9) {
        return m33950D(i10) + m33957b(z9);
    }

    /* JADX INFO: renamed from: b */
    public static int m33957b(boolean z9) {
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m33958c(byte[] bArr) {
        return m33977v(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public static int m33959d(int i10, ByteString4 byteString4) {
        return m33950D(i10) + m33960e(byteString4);
    }

    /* JADX INFO: renamed from: e */
    public static int m33960e(ByteString4 byteString4) {
        return m33977v(byteString4.size()) + byteString4.size();
    }

    /* JADX INFO: renamed from: f */
    public static int m33961f(int i10, double d10) {
        return m33950D(i10) + m33962g(d10);
    }

    /* JADX INFO: renamed from: g */
    public static int m33962g(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m33963h(int i10, int i11) {
        return m33950D(i10) + m33964i(i11);
    }

    /* JADX INFO: renamed from: i */
    public static int m33964i(int i10) {
        return m33971p(i10);
    }

    /* JADX INFO: renamed from: j */
    public static int m33965j(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: k */
    public static int m33966k(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m33967l(int i10, float f10) {
        return m33950D(i10) + m33968m(f10);
    }

    /* JADX INFO: renamed from: m */
    public static int m33968m(float f10) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m33969n(MessageLite2 messageLite2) {
        return messageLite2.mo26451c();
    }

    /* JADX INFO: renamed from: o */
    public static int m33970o(int i10, int i11) {
        return m33950D(i10) + m33971p(i11);
    }

    /* JADX INFO: renamed from: p */
    public static int m33971p(int i10) {
        if (i10 >= 0) {
            return m33977v(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: q */
    public static int m33972q(long j10) {
        return m33978w(j10);
    }

    /* JADX INFO: renamed from: r */
    public static int m33973r(LazyFieldLite2 lazyFieldLite2) {
        int iM34106b = lazyFieldLite2.m34106b();
        return m33977v(iM34106b) + iM34106b;
    }

    /* JADX INFO: renamed from: s */
    public static int m33974s(int i10, MessageLite2 messageLite2) {
        return m33950D(i10) + m33975t(messageLite2);
    }

    /* JADX INFO: renamed from: t */
    public static int m33975t(MessageLite2 messageLite2) {
        int iMo26451c = messageLite2.mo26451c();
        return m33977v(iMo26451c) + iMo26451c;
    }

    /* JADX INFO: renamed from: u */
    public static int m33976u(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    /* JADX INFO: renamed from: v */
    public static int m33977v(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: w */
    public static int m33978w(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: x */
    public static int m33979x(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: y */
    public static int m33980y(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: z */
    public static int m33981z(int i10) {
        return m33977v(m33953G(i10));
    }

    /* JADX INFO: renamed from: I */
    public void m33982I() throws IOException {
        if (this.f36601e != null) {
            m33983K();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m33983K() throws IOException {
        OutputStream outputStream = this.f36601e;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f36597a, 0, this.f36599c);
        this.f36599c = 0;
    }

    /* JADX INFO: renamed from: L */
    public void m33984L(int i10, boolean z9) throws IOException {
        m34021w0(i10, 0);
        m33985M(z9);
    }

    /* JADX INFO: renamed from: M */
    public void m33985M(boolean z9) throws IOException {
        m34006h0(z9 ? 1 : 0);
    }

    /* JADX INFO: renamed from: N */
    public void m33986N(byte[] bArr) throws IOException {
        m34013o0(bArr.length);
        m34009k0(bArr);
    }

    /* JADX INFO: renamed from: O */
    public void m33987O(int i10, ByteString4 byteString4) {
        m34021w0(i10, 2);
        m33988P(byteString4);
    }

    /* JADX INFO: renamed from: P */
    public void m33988P(ByteString4 byteString4) {
        m34013o0(byteString4.size());
        m34007i0(byteString4);
    }

    /* JADX INFO: renamed from: Q */
    public void m33989Q(int i10, double d10) throws IOException {
        m34021w0(i10, 1);
        m33990R(d10);
    }

    /* JADX INFO: renamed from: R */
    public void m33990R(double d10) throws IOException {
        m34012n0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: S */
    public void m33991S(int i10, int i11) throws IOException {
        m34021w0(i10, 0);
        m33992T(i11);
    }

    /* JADX INFO: renamed from: T */
    public void m33992T(int i10) throws IOException {
        m34000b0(i10);
    }

    /* JADX INFO: renamed from: U */
    public void m33993U(int i10) {
        m34011m0(i10);
    }

    /* JADX INFO: renamed from: V */
    public void m33994V(long j10) {
        m34012n0(j10);
    }

    /* JADX INFO: renamed from: W */
    public void m33995W(int i10, float f10) throws IOException {
        m34021w0(i10, 5);
        m33996X(f10);
    }

    /* JADX INFO: renamed from: X */
    public void m33996X(float f10) throws IOException {
        m34011m0(Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: Y */
    public void m33997Y(int i10, MessageLite2 messageLite2) {
        m34021w0(i10, 3);
        m33998Z(messageLite2);
        m34021w0(i10, 4);
    }

    /* JADX INFO: renamed from: Z */
    public void m33998Z(MessageLite2 messageLite2) {
        messageLite2.mo26454f(this);
    }

    /* JADX INFO: renamed from: a0 */
    public void m33999a0(int i10, int i11) throws IOException {
        m34021w0(i10, 0);
        m34000b0(i11);
    }

    /* JADX INFO: renamed from: b0 */
    public void m34000b0(int i10) throws IOException {
        if (i10 >= 0) {
            m34013o0(i10);
        } else {
            m34014p0(i10);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m34001c0(long j10) throws IOException {
        m34014p0(j10);
    }

    /* JADX INFO: renamed from: d0 */
    public void m34002d0(int i10, MessageLite2 messageLite2) {
        m34021w0(i10, 2);
        m34003e0(messageLite2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m34003e0(MessageLite2 messageLite2) {
        m34013o0(messageLite2.mo26451c());
        messageLite2.mo26454f(this);
    }

    /* JADX INFO: renamed from: f0 */
    public void m34004f0(int i10, MessageLite2 messageLite2) {
        m34021w0(1, 3);
        m34022x0(2, i10);
        m34002d0(3, messageLite2);
        m34021w0(1, 4);
    }

    /* JADX INFO: renamed from: g0 */
    public void m34005g0(byte b10) throws IOException {
        if (this.f36599c == this.f36598b) {
            m33983K();
        }
        byte[] bArr = this.f36597a;
        int i10 = this.f36599c;
        this.f36599c = i10 + 1;
        bArr[i10] = b10;
        this.f36600d++;
    }

    /* JADX INFO: renamed from: h0 */
    public void m34006h0(int i10) throws IOException {
        m34005g0((byte) i10);
    }

    /* JADX INFO: renamed from: i0 */
    public void m34007i0(ByteString4 byteString4) throws IOException {
        m34008j0(byteString4, 0, byteString4.size());
    }

    /* JADX INFO: renamed from: j0 */
    public void m34008j0(ByteString4 byteString4, int i10, int i11) throws IOException {
        int i12 = this.f36598b;
        int i13 = this.f36599c;
        if (i12 - i13 >= i11) {
            byteString4.m33884h(this.f36597a, i10, i13, i11);
            this.f36599c += i11;
            this.f36600d += i11;
            return;
        }
        int i14 = i12 - i13;
        byteString4.m33884h(this.f36597a, i10, i13, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f36599c = this.f36598b;
        this.f36600d += i14;
        m33983K();
        if (i16 <= this.f36598b) {
            byteString4.m33884h(this.f36597a, i15, 0, i16);
            this.f36599c = i16;
        } else {
            byteString4.m33895z(this.f36601e, i15, i16);
        }
        this.f36600d += i16;
    }

    /* JADX INFO: renamed from: k0 */
    public void m34009k0(byte[] bArr) throws IOException {
        m34010l0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: l0 */
    public void m34010l0(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f36598b;
        int i13 = this.f36599c;
        if (i12 - i13 >= i11) {
            System.arraycopy(bArr, i10, this.f36597a, i13, i11);
            this.f36599c += i11;
            this.f36600d += i11;
            return;
        }
        int i14 = i12 - i13;
        System.arraycopy(bArr, i10, this.f36597a, i13, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f36599c = this.f36598b;
        this.f36600d += i14;
        m33983K();
        if (i16 <= this.f36598b) {
            System.arraycopy(bArr, i15, this.f36597a, 0, i16);
            this.f36599c = i16;
        } else {
            this.f36601e.write(bArr, i15, i16);
        }
        this.f36600d += i16;
    }

    /* JADX INFO: renamed from: m0 */
    public void m34011m0(int i10) throws IOException {
        m34006h0(i10 & 255);
        m34006h0((i10 >> 8) & 255);
        m34006h0((i10 >> 16) & 255);
        m34006h0((i10 >> 24) & 255);
    }

    /* JADX INFO: renamed from: n0 */
    public void m34012n0(long j10) throws IOException {
        m34006h0(((int) j10) & 255);
        m34006h0(((int) (j10 >> 8)) & 255);
        m34006h0(((int) (j10 >> 16)) & 255);
        m34006h0(((int) (j10 >> 24)) & 255);
        m34006h0(((int) (j10 >> 32)) & 255);
        m34006h0(((int) (j10 >> 40)) & 255);
        m34006h0(((int) (j10 >> 48)) & 255);
        m34006h0(((int) (j10 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: o0 */
    public void m34013o0(int i10) {
        while ((i10 & (-128)) != 0) {
            m34006h0((i10 & 127) | 128);
            i10 >>>= 7;
        }
        m34006h0(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public void m34014p0(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            m34006h0((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        m34006h0((int) j10);
    }

    /* JADX INFO: renamed from: q0 */
    public void m34015q0(int i10) throws IOException {
        m34011m0(i10);
    }

    /* JADX INFO: renamed from: r0 */
    public void m34016r0(long j10) throws IOException {
        m34012n0(j10);
    }

    /* JADX INFO: renamed from: s0 */
    public void m34017s0(int i10) {
        m34013o0(m33953G(i10));
    }

    /* JADX INFO: renamed from: t0 */
    public void m34018t0(int i10, long j10) throws IOException {
        m34021w0(i10, 0);
        m34019u0(j10);
    }

    /* JADX INFO: renamed from: u0 */
    public void m34019u0(long j10) throws IOException {
        m34014p0(m33954H(j10));
    }

    /* JADX INFO: renamed from: v0 */
    public void m34020v0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m34013o0(bytes.length);
        m34009k0(bytes);
    }

    /* JADX INFO: renamed from: w0 */
    public void m34021w0(int i10, int i11) {
        m34013o0(WireFormat2.m34183c(i10, i11));
    }

    /* JADX INFO: renamed from: x0 */
    public void m34022x0(int i10, int i11) {
        m34021w0(i10, 0);
        m34023y0(i11);
    }

    /* JADX INFO: renamed from: y0 */
    public void m34023y0(int i10) {
        m34013o0(i10);
    }

    /* JADX INFO: renamed from: z0 */
    public void m34024z0(long j10) {
        m34014p0(j10);
    }
}
