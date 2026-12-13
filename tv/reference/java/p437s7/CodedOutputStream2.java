package p437s7;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: s7.f, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedOutputStream2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f20276a;

    /* JADX INFO: renamed from: b */
    public final int f20277b;

    /* JADX INFO: renamed from: e */
    public final OutputStream f20280e;

    /* JADX INFO: renamed from: d */
    public int f20279d = 0;

    /* JADX INFO: renamed from: c */
    public int f20278c = 0;

    /* JADX INFO: renamed from: s7.f$a */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream2(OutputStream outputStream, byte[] bArr) {
        this.f20280e = outputStream;
        this.f20276a = bArr;
        this.f20277b = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public static int m24007A(int i9, long j9) {
        return m24010D(i9) + m24008B(j9);
    }

    /* JADX INFO: renamed from: B */
    public static int m24008B(long j9) {
        return m24038w(m24014H(j9));
    }

    /* JADX INFO: renamed from: C */
    public static int m24009C(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m24037v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e9) {
            throw new RuntimeException("UTF-8 not supported.", e9);
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m24010D(int i9) {
        return m24037v(WireFormat2.m24243c(i9, 0));
    }

    /* JADX INFO: renamed from: E */
    public static int m24011E(int i9) {
        return m24037v(i9);
    }

    /* JADX INFO: renamed from: F */
    public static int m24012F(long j9) {
        return m24038w(j9);
    }

    /* JADX INFO: renamed from: G */
    public static int m24013G(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    /* JADX INFO: renamed from: H */
    public static long m24014H(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    /* JADX INFO: renamed from: J */
    public static CodedOutputStream2 m24015J(OutputStream outputStream, int i9) {
        return new CodedOutputStream2(outputStream, new byte[i9]);
    }

    /* JADX INFO: renamed from: a */
    public static int m24016a(int i9, boolean z9) {
        return m24010D(i9) + m24017b(z9);
    }

    /* JADX INFO: renamed from: b */
    public static int m24017b(boolean z9) {
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m24018c(byte[] bArr) {
        return m24037v(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public static int m24019d(int i9, ByteString4 byteString4) {
        return m24010D(i9) + m24020e(byteString4);
    }

    /* JADX INFO: renamed from: e */
    public static int m24020e(ByteString4 byteString4) {
        return m24037v(byteString4.size()) + byteString4.size();
    }

    /* JADX INFO: renamed from: f */
    public static int m24021f(int i9, double d9) {
        return m24010D(i9) + m24022g(d9);
    }

    /* JADX INFO: renamed from: g */
    public static int m24022g(double d9) {
        return 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m24023h(int i9, int i10) {
        return m24010D(i9) + m24024i(i10);
    }

    /* JADX INFO: renamed from: i */
    public static int m24024i(int i9) {
        return m24031p(i9);
    }

    /* JADX INFO: renamed from: j */
    public static int m24025j(int i9) {
        return 4;
    }

    /* JADX INFO: renamed from: k */
    public static int m24026k(long j9) {
        return 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m24027l(int i9, float f9) {
        return m24010D(i9) + m24028m(f9);
    }

    /* JADX INFO: renamed from: m */
    public static int m24028m(float f9) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m24029n(MessageLite2 messageLite2) {
        return messageLite2.mo20064c();
    }

    /* JADX INFO: renamed from: o */
    public static int m24030o(int i9, int i10) {
        return m24010D(i9) + m24031p(i10);
    }

    /* JADX INFO: renamed from: p */
    public static int m24031p(int i9) {
        if (i9 >= 0) {
            return m24037v(i9);
        }
        return 10;
    }

    /* JADX INFO: renamed from: q */
    public static int m24032q(long j9) {
        return m24038w(j9);
    }

    /* JADX INFO: renamed from: r */
    public static int m24033r(LazyFieldLite2 lazyFieldLite2) {
        int iM24166b = lazyFieldLite2.m24166b();
        return m24037v(iM24166b) + iM24166b;
    }

    /* JADX INFO: renamed from: s */
    public static int m24034s(int i9, MessageLite2 messageLite2) {
        return m24010D(i9) + m24035t(messageLite2);
    }

    /* JADX INFO: renamed from: t */
    public static int m24035t(MessageLite2 messageLite2) {
        int iMo20064c = messageLite2.mo20064c();
        return m24037v(iMo20064c) + iMo20064c;
    }

    /* JADX INFO: renamed from: u */
    public static int m24036u(int i9) {
        if (i9 > 4096) {
            return 4096;
        }
        return i9;
    }

    /* JADX INFO: renamed from: v */
    public static int m24037v(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: w */
    public static int m24038w(long j9) {
        if (((-128) & j9) == 0) {
            return 1;
        }
        if (((-16384) & j9) == 0) {
            return 2;
        }
        if (((-2097152) & j9) == 0) {
            return 3;
        }
        if (((-268435456) & j9) == 0) {
            return 4;
        }
        if (((-34359738368L) & j9) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j9) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j9) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j9) == 0) {
            return 8;
        }
        return (j9 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: x */
    public static int m24039x(int i9) {
        return 4;
    }

    /* JADX INFO: renamed from: y */
    public static int m24040y(long j9) {
        return 8;
    }

    /* JADX INFO: renamed from: z */
    public static int m24041z(int i9) {
        return m24037v(m24013G(i9));
    }

    /* JADX INFO: renamed from: I */
    public void m24042I() throws IOException {
        if (this.f20280e != null) {
            m24043K();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m24043K() throws IOException {
        OutputStream outputStream = this.f20280e;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f20276a, 0, this.f20278c);
        this.f20278c = 0;
    }

    /* JADX INFO: renamed from: L */
    public void m24044L(int i9, boolean z9) throws IOException {
        m24081w0(i9, 0);
        m24045M(z9);
    }

    /* JADX INFO: renamed from: M */
    public void m24045M(boolean z9) throws IOException {
        m24066h0(z9 ? 1 : 0);
    }

    /* JADX INFO: renamed from: N */
    public void m24046N(byte[] bArr) throws IOException {
        m24073o0(bArr.length);
        m24069k0(bArr);
    }

    /* JADX INFO: renamed from: O */
    public void m24047O(int i9, ByteString4 byteString4) {
        m24081w0(i9, 2);
        m24048P(byteString4);
    }

    /* JADX INFO: renamed from: P */
    public void m24048P(ByteString4 byteString4) {
        m24073o0(byteString4.size());
        m24067i0(byteString4);
    }

    /* JADX INFO: renamed from: Q */
    public void m24049Q(int i9, double d9) throws IOException {
        m24081w0(i9, 1);
        m24050R(d9);
    }

    /* JADX INFO: renamed from: R */
    public void m24050R(double d9) throws IOException {
        m24072n0(Double.doubleToRawLongBits(d9));
    }

    /* JADX INFO: renamed from: S */
    public void m24051S(int i9, int i10) throws IOException {
        m24081w0(i9, 0);
        m24052T(i10);
    }

    /* JADX INFO: renamed from: T */
    public void m24052T(int i9) throws IOException {
        m24060b0(i9);
    }

    /* JADX INFO: renamed from: U */
    public void m24053U(int i9) {
        m24071m0(i9);
    }

    /* JADX INFO: renamed from: V */
    public void m24054V(long j9) {
        m24072n0(j9);
    }

    /* JADX INFO: renamed from: W */
    public void m24055W(int i9, float f9) throws IOException {
        m24081w0(i9, 5);
        m24056X(f9);
    }

    /* JADX INFO: renamed from: X */
    public void m24056X(float f9) throws IOException {
        m24071m0(Float.floatToRawIntBits(f9));
    }

    /* JADX INFO: renamed from: Y */
    public void m24057Y(int i9, MessageLite2 messageLite2) {
        m24081w0(i9, 3);
        m24058Z(messageLite2);
        m24081w0(i9, 4);
    }

    /* JADX INFO: renamed from: Z */
    public void m24058Z(MessageLite2 messageLite2) {
        messageLite2.mo20067f(this);
    }

    /* JADX INFO: renamed from: a0 */
    public void m24059a0(int i9, int i10) throws IOException {
        m24081w0(i9, 0);
        m24060b0(i10);
    }

    /* JADX INFO: renamed from: b0 */
    public void m24060b0(int i9) throws IOException {
        if (i9 >= 0) {
            m24073o0(i9);
        } else {
            m24074p0(i9);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m24061c0(long j9) throws IOException {
        m24074p0(j9);
    }

    /* JADX INFO: renamed from: d0 */
    public void m24062d0(int i9, MessageLite2 messageLite2) {
        m24081w0(i9, 2);
        m24063e0(messageLite2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m24063e0(MessageLite2 messageLite2) {
        m24073o0(messageLite2.mo20064c());
        messageLite2.mo20067f(this);
    }

    /* JADX INFO: renamed from: f0 */
    public void m24064f0(int i9, MessageLite2 messageLite2) {
        m24081w0(1, 3);
        m24082x0(2, i9);
        m24062d0(3, messageLite2);
        m24081w0(1, 4);
    }

    /* JADX INFO: renamed from: g0 */
    public void m24065g0(byte b9) throws IOException {
        if (this.f20278c == this.f20277b) {
            m24043K();
        }
        byte[] bArr = this.f20276a;
        int i9 = this.f20278c;
        this.f20278c = i9 + 1;
        bArr[i9] = b9;
        this.f20279d++;
    }

    /* JADX INFO: renamed from: h0 */
    public void m24066h0(int i9) throws IOException {
        m24065g0((byte) i9);
    }

    /* JADX INFO: renamed from: i0 */
    public void m24067i0(ByteString4 byteString4) throws IOException {
        m24068j0(byteString4, 0, byteString4.size());
    }

    /* JADX INFO: renamed from: j0 */
    public void m24068j0(ByteString4 byteString4, int i9, int i10) throws IOException {
        int i11 = this.f20277b;
        int i12 = this.f20278c;
        if (i11 - i12 >= i10) {
            byteString4.m23944h(this.f20276a, i9, i12, i10);
            this.f20278c += i10;
            this.f20279d += i10;
            return;
        }
        int i13 = i11 - i12;
        byteString4.m23944h(this.f20276a, i9, i12, i13);
        int i14 = i9 + i13;
        int i15 = i10 - i13;
        this.f20278c = this.f20277b;
        this.f20279d += i13;
        m24043K();
        if (i15 <= this.f20277b) {
            byteString4.m23944h(this.f20276a, i14, 0, i15);
            this.f20278c = i15;
        } else {
            byteString4.m23955z(this.f20280e, i14, i15);
        }
        this.f20279d += i15;
    }

    /* JADX INFO: renamed from: k0 */
    public void m24069k0(byte[] bArr) throws IOException {
        m24070l0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: l0 */
    public void m24070l0(byte[] bArr, int i9, int i10) throws IOException {
        int i11 = this.f20277b;
        int i12 = this.f20278c;
        if (i11 - i12 >= i10) {
            System.arraycopy(bArr, i9, this.f20276a, i12, i10);
            this.f20278c += i10;
            this.f20279d += i10;
            return;
        }
        int i13 = i11 - i12;
        System.arraycopy(bArr, i9, this.f20276a, i12, i13);
        int i14 = i9 + i13;
        int i15 = i10 - i13;
        this.f20278c = this.f20277b;
        this.f20279d += i13;
        m24043K();
        if (i15 <= this.f20277b) {
            System.arraycopy(bArr, i14, this.f20276a, 0, i15);
            this.f20278c = i15;
        } else {
            this.f20280e.write(bArr, i14, i15);
        }
        this.f20279d += i15;
    }

    /* JADX INFO: renamed from: m0 */
    public void m24071m0(int i9) throws IOException {
        m24066h0(i9 & 255);
        m24066h0((i9 >> 8) & 255);
        m24066h0((i9 >> 16) & 255);
        m24066h0((i9 >> 24) & 255);
    }

    /* JADX INFO: renamed from: n0 */
    public void m24072n0(long j9) throws IOException {
        m24066h0(((int) j9) & 255);
        m24066h0(((int) (j9 >> 8)) & 255);
        m24066h0(((int) (j9 >> 16)) & 255);
        m24066h0(((int) (j9 >> 24)) & 255);
        m24066h0(((int) (j9 >> 32)) & 255);
        m24066h0(((int) (j9 >> 40)) & 255);
        m24066h0(((int) (j9 >> 48)) & 255);
        m24066h0(((int) (j9 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: o0 */
    public void m24073o0(int i9) {
        while ((i9 & (-128)) != 0) {
            m24066h0((i9 & 127) | 128);
            i9 >>>= 7;
        }
        m24066h0(i9);
    }

    /* JADX INFO: renamed from: p0 */
    public void m24074p0(long j9) throws IOException {
        while (((-128) & j9) != 0) {
            m24066h0((((int) j9) & 127) | 128);
            j9 >>>= 7;
        }
        m24066h0((int) j9);
    }

    /* JADX INFO: renamed from: q0 */
    public void m24075q0(int i9) throws IOException {
        m24071m0(i9);
    }

    /* JADX INFO: renamed from: r0 */
    public void m24076r0(long j9) throws IOException {
        m24072n0(j9);
    }

    /* JADX INFO: renamed from: s0 */
    public void m24077s0(int i9) {
        m24073o0(m24013G(i9));
    }

    /* JADX INFO: renamed from: t0 */
    public void m24078t0(int i9, long j9) throws IOException {
        m24081w0(i9, 0);
        m24079u0(j9);
    }

    /* JADX INFO: renamed from: u0 */
    public void m24079u0(long j9) throws IOException {
        m24074p0(m24014H(j9));
    }

    /* JADX INFO: renamed from: v0 */
    public void m24080v0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m24073o0(bytes.length);
        m24069k0(bytes);
    }

    /* JADX INFO: renamed from: w0 */
    public void m24081w0(int i9, int i10) {
        m24073o0(WireFormat2.m24243c(i9, i10));
    }

    /* JADX INFO: renamed from: x0 */
    public void m24082x0(int i9, int i10) {
        m24081w0(i9, 0);
        m24083y0(i10);
    }

    /* JADX INFO: renamed from: y0 */
    public void m24083y0(int i9) {
        m24073o0(i9);
    }

    /* JADX INFO: renamed from: z0 */
    public void m24084z0(long j9) {
        m24074p0(j9);
    }
}
