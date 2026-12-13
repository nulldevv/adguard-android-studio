package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends ByteOutput {

    /* JADX INFO: renamed from: c */
    public static final Logger f11858c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f11859d = UnsafeUtil.m13752E();

    /* JADX INFO: renamed from: a */
    public CodedOutputStreamWriter f11860a;

    /* JADX INFO: renamed from: b */
    public boolean f11861b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        public final byte[] f11862e;

        /* JADX INFO: renamed from: f */
        public final int f11863f;

        /* JADX INFO: renamed from: g */
        public final int f11864g;

        /* JADX INFO: renamed from: h */
        public int f11865h;

        public b(byte[] bArr, int i9, int i10) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i11 = i9 + i10;
            if ((i9 | i10 | (bArr.length - i11)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i9), Integer.valueOf(i10)));
            }
            this.f11862e = bArr;
            this.f11863f = i9;
            this.f11865h = i9;
            this.f11864g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: A0 */
        public final void mo13531A0(int i9, MessageLite messageLite) throws c {
            mo13542L0(1, 3);
            mo13543M0(2, i9);
            m13574S0(3, messageLite);
            mo13542L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: B0 */
        public final void mo13532B0(int i9, ByteString byteString) throws c {
            mo13542L0(1, 3);
            mo13543M0(2, i9);
            mo13554i0(3, byteString);
            mo13542L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public final void mo13541K0(int i9, String str) throws c {
            mo13542L0(i9, 2);
            m13576U0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public final void mo13542L0(int i9, int i10) throws c {
            mo13544N0(WireFormat.m13886c(i9, i10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: M0 */
        public final void mo13543M0(int i9, int i10) throws c {
            mo13542L0(i9, 0);
            mo13544N0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: N0 */
        public final void mo13544N0(int i9) throws c {
            while ((i9 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f11862e;
                    int i10 = this.f11865h;
                    this.f11865h = i10 + 1;
                    bArr[i10] = (byte) ((i9 & 127) | 128);
                    i9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), 1), e9);
                }
            }
            byte[] bArr2 = this.f11862e;
            int i11 = this.f11865h;
            this.f11865h = i11 + 1;
            bArr2[i11] = (byte) i9;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: O0 */
        public final void mo13545O0(int i9, long j9) throws c {
            mo13542L0(i9, 0);
            mo13546P0(j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: P0 */
        public final void mo13546P0(long j9) throws c {
            if (CodedOutputStream.f11859d && mo13550e0() >= 10) {
                while ((j9 & (-128)) != 0) {
                    byte[] bArr = this.f11862e;
                    int i9 = this.f11865h;
                    this.f11865h = i9 + 1;
                    UnsafeUtil.m13758K(bArr, i9, (byte) ((((int) j9) & 127) | 128));
                    j9 >>>= 7;
                }
                byte[] bArr2 = this.f11862e;
                int i10 = this.f11865h;
                this.f11865h = i10 + 1;
                UnsafeUtil.m13758K(bArr2, i10, (byte) j9);
                return;
            }
            while ((j9 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f11862e;
                    int i11 = this.f11865h;
                    this.f11865h = i11 + 1;
                    bArr3[i11] = (byte) ((((int) j9) & 127) | 128);
                    j9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), 1), e9);
                }
            }
            byte[] bArr4 = this.f11862e;
            int i12 = this.f11865h;
            this.f11865h = i12 + 1;
            bArr4[i12] = (byte) j9;
        }

        /* JADX INFO: renamed from: Q0 */
        public final void m13572Q0(byte[] bArr, int i9, int i10) throws c {
            try {
                System.arraycopy(bArr, i9, this.f11862e, this.f11865h, i10);
                this.f11865h += i10;
            } catch (IndexOutOfBoundsException e9) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), Integer.valueOf(i10)), e9);
            }
        }

        /* JADX INFO: renamed from: R0 */
        public final void m13573R0(ByteString byteString) throws c {
            mo13544N0(byteString.size());
            byteString.mo13326F(this);
        }

        /* JADX INFO: renamed from: S0 */
        public final void m13574S0(int i9, MessageLite messageLite) throws c {
            mo13542L0(i9, 2);
            m13575T0(messageLite);
        }

        /* JADX INFO: renamed from: T0 */
        public final void m13575T0(MessageLite messageLite) throws c {
            mo13544N0(messageLite.mo13080c());
            messageLite.mo13083f(this);
        }

        /* JADX INFO: renamed from: U0 */
        public final void m13576U0(String str) throws c {
            int i9 = this.f11865h;
            try {
                int iM13500V = CodedOutputStream.m13500V(str.length() * 3);
                int iM13500V2 = CodedOutputStream.m13500V(str.length());
                if (iM13500V2 == iM13500V) {
                    int i10 = i9 + iM13500V2;
                    this.f11865h = i10;
                    int iM13819f = Utf82.m13819f(str, this.f11862e, i10, mo13550e0());
                    this.f11865h = i9;
                    mo13544N0((iM13819f - i9) - iM13500V2);
                    this.f11865h = iM13819f;
                } else {
                    mo13544N0(Utf82.m13820g(str));
                    this.f11865h = Utf82.m13819f(str, this.f11862e, this.f11865h, mo13550e0());
                }
            } catch (Utf82.d e9) {
                this.f11865h = i9;
                m13547a0(str, e9);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        /* JADX INFO: renamed from: a */
        public final void mo13272a(byte[] bArr, int i9, int i10) throws c {
            m13572Q0(bArr, i9, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: e0 */
        public final int mo13550e0() {
            return this.f11864g - this.f11865h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: f0 */
        public final void mo13551f0(byte b9) throws c {
            try {
                byte[] bArr = this.f11862e;
                int i9 = this.f11865h;
                this.f11865h = i9 + 1;
                bArr[i9] = b9;
            } catch (IndexOutOfBoundsException e9) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: g0 */
        public final void mo13552g0(int i9, boolean z9) throws c {
            mo13542L0(i9, 0);
            mo13551f0(z9 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: i0 */
        public final void mo13554i0(int i9, ByteString byteString) throws c {
            mo13542L0(i9, 2);
            m13573R0(byteString);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: n0 */
        public final void mo13559n0(int i9, int i10) throws c {
            mo13542L0(i9, 5);
            mo13560o0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: o0 */
        public final void mo13560o0(int i9) throws c {
            try {
                byte[] bArr = this.f11862e;
                int i10 = this.f11865h;
                bArr[i10] = (byte) (i9 & 255);
                bArr[i10 + 1] = (byte) ((i9 >> 8) & 255);
                bArr[i10 + 2] = (byte) ((i9 >> 16) & 255);
                this.f11865h = i10 + 4;
                bArr[i10 + 3] = (byte) ((i9 >> 24) & 255);
            } catch (IndexOutOfBoundsException e9) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: p0 */
        public final void mo13561p0(int i9, long j9) throws c {
            mo13542L0(i9, 1);
            mo13562q0(j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public final void mo13562q0(long j9) throws c {
            try {
                byte[] bArr = this.f11862e;
                int i9 = this.f11865h;
                bArr[i9] = (byte) (((int) j9) & 255);
                bArr[i9 + 1] = (byte) (((int) (j9 >> 8)) & 255);
                bArr[i9 + 2] = (byte) (((int) (j9 >> 16)) & 255);
                bArr[i9 + 3] = (byte) (((int) (j9 >> 24)) & 255);
                bArr[i9 + 4] = (byte) (((int) (j9 >> 32)) & 255);
                bArr[i9 + 5] = (byte) (((int) (j9 >> 40)) & 255);
                bArr[i9 + 6] = (byte) (((int) (j9 >> 48)) & 255);
                this.f11865h = i9 + 8;
                bArr[i9 + 7] = (byte) (((int) (j9 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e9) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11865h), Integer.valueOf(this.f11864g), 1), e9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public final void mo13567v0(int i9, int i10) throws c {
            mo13542L0(i9, 0);
            mo13568w0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: w0 */
        public final void mo13568w0(int i9) throws c {
            if (i9 >= 0) {
                mo13544N0(i9);
            } else {
                mo13546P0(i9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public final void mo13571z0(int i9, MessageLite messageLite, Schema schema) throws c {
            mo13542L0(i9, 2);
            mo13544N0(((AbstractMessageLite) messageLite).mo13188j(schema));
            schema.mo13141e(messageLite, this.f11860a);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$c */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class c extends IOException {
        public c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public c(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m13479A(int i9, LazyFieldLite lazyFieldLite) {
        return m13498T(i9) + m13480B(lazyFieldLite);
    }

    /* JADX INFO: renamed from: B */
    public static int m13480B(LazyFieldLite lazyFieldLite) {
        return m13481C(lazyFieldLite.m13007b());
    }

    /* JADX INFO: renamed from: C */
    public static int m13481C(int i9) {
        return m13500V(i9) + i9;
    }

    /* JADX INFO: renamed from: D */
    public static int m13482D(int i9, MessageLite messageLite) {
        return (m13498T(1) * 2) + m13499U(2, i9) + m13483E(3, messageLite);
    }

    /* JADX INFO: renamed from: E */
    public static int m13483E(int i9, MessageLite messageLite) {
        return m13498T(i9) + m13485G(messageLite);
    }

    /* JADX INFO: renamed from: F */
    public static int m13484F(int i9, MessageLite messageLite, Schema schema) {
        return m13498T(i9) + m13486H(messageLite, schema);
    }

    /* JADX INFO: renamed from: G */
    public static int m13485G(MessageLite messageLite) {
        return m13481C(messageLite.mo13080c());
    }

    /* JADX INFO: renamed from: H */
    public static int m13486H(MessageLite messageLite, Schema schema) {
        return m13481C(((AbstractMessageLite) messageLite).mo13188j(schema));
    }

    /* JADX INFO: renamed from: I */
    public static int m13487I(int i9, ByteString byteString) {
        return (m13498T(1) * 2) + m13499U(2, i9) + m13511g(3, byteString);
    }

    /* JADX INFO: renamed from: J */
    public static int m13488J(int i9, int i10) {
        return m13498T(i9) + m13489K(i10);
    }

    /* JADX INFO: renamed from: K */
    public static int m13489K(int i9) {
        return 4;
    }

    /* JADX INFO: renamed from: L */
    public static int m13490L(int i9, long j9) {
        return m13498T(i9) + m13491M(j9);
    }

    /* JADX INFO: renamed from: M */
    public static int m13491M(long j9) {
        return 8;
    }

    /* JADX INFO: renamed from: N */
    public static int m13492N(int i9, int i10) {
        return m13498T(i9) + m13493O(i10);
    }

    /* JADX INFO: renamed from: O */
    public static int m13493O(int i9) {
        return m13500V(m13503Y(i9));
    }

    /* JADX INFO: renamed from: P */
    public static int m13494P(int i9, long j9) {
        return m13498T(i9) + m13495Q(j9);
    }

    /* JADX INFO: renamed from: Q */
    public static int m13495Q(long j9) {
        return m13502X(m13504Z(j9));
    }

    /* JADX INFO: renamed from: R */
    public static int m13496R(int i9, String str) {
        return m13498T(i9) + m13497S(str);
    }

    /* JADX INFO: renamed from: S */
    public static int m13497S(String str) {
        int length;
        try {
            length = Utf82.m13820g(str);
        } catch (Utf82.d unused) {
            length = str.getBytes(Internal2.f11735b).length;
        }
        return m13481C(length);
    }

    /* JADX INFO: renamed from: T */
    public static int m13498T(int i9) {
        return m13500V(WireFormat.m13886c(i9, 0));
    }

    /* JADX INFO: renamed from: U */
    public static int m13499U(int i9, int i10) {
        return m13498T(i9) + m13500V(i10);
    }

    /* JADX INFO: renamed from: V */
    public static int m13500V(int i9) {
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

    /* JADX INFO: renamed from: W */
    public static int m13501W(int i9, long j9) {
        return m13498T(i9) + m13502X(j9);
    }

    /* JADX INFO: renamed from: X */
    public static int m13502X(long j9) {
        int i9;
        if (((-128) & j9) == 0) {
            return 1;
        }
        if (j9 < 0) {
            return 10;
        }
        if (((-34359738368L) & j9) != 0) {
            j9 >>>= 28;
            i9 = 6;
        } else {
            i9 = 2;
        }
        if (((-2097152) & j9) != 0) {
            i9 += 2;
            j9 >>>= 14;
        }
        return (j9 & (-16384)) != 0 ? i9 + 1 : i9;
    }

    /* JADX INFO: renamed from: Y */
    public static int m13503Y(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    /* JADX INFO: renamed from: Z */
    public static long m13504Z(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    /* JADX INFO: renamed from: c0 */
    public static CodedOutputStream m13506c0(byte[] bArr) {
        return m13508d0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static int m13507d(int i9, boolean z9) {
        return m13498T(i9) + m13509e(z9);
    }

    /* JADX INFO: renamed from: d0 */
    public static CodedOutputStream m13508d0(byte[] bArr, int i9, int i10) {
        return new b(bArr, i9, i10);
    }

    /* JADX INFO: renamed from: e */
    public static int m13509e(boolean z9) {
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m13510f(byte[] bArr) {
        return m13481C(bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static int m13511g(int i9, ByteString byteString) {
        return m13498T(i9) + m13512h(byteString);
    }

    /* JADX INFO: renamed from: h */
    public static int m13512h(ByteString byteString) {
        return m13481C(byteString.size());
    }

    /* JADX INFO: renamed from: i */
    public static int m13513i(int i9, double d9) {
        return m13498T(i9) + m13514j(d9);
    }

    /* JADX INFO: renamed from: j */
    public static int m13514j(double d9) {
        return 8;
    }

    /* JADX INFO: renamed from: k */
    public static int m13515k(int i9, int i10) {
        return m13498T(i9) + m13516l(i10);
    }

    /* JADX INFO: renamed from: l */
    public static int m13516l(int i9) {
        return m13527w(i9);
    }

    /* JADX INFO: renamed from: m */
    public static int m13517m(int i9, int i10) {
        return m13498T(i9) + m13518n(i10);
    }

    /* JADX INFO: renamed from: n */
    public static int m13518n(int i9) {
        return 4;
    }

    /* JADX INFO: renamed from: o */
    public static int m13519o(int i9, long j9) {
        return m13498T(i9) + m13520p(j9);
    }

    /* JADX INFO: renamed from: p */
    public static int m13520p(long j9) {
        return 8;
    }

    /* JADX INFO: renamed from: q */
    public static int m13521q(int i9, float f9) {
        return m13498T(i9) + m13522r(f9);
    }

    /* JADX INFO: renamed from: r */
    public static int m13522r(float f9) {
        return 4;
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public static int m13523s(int i9, MessageLite messageLite, Schema schema) {
        return (m13498T(i9) * 2) + m13525u(messageLite, schema);
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static int m13524t(MessageLite messageLite) {
        return messageLite.mo13080c();
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static int m13525u(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).mo13188j(schema);
    }

    /* JADX INFO: renamed from: v */
    public static int m13526v(int i9, int i10) {
        return m13498T(i9) + m13527w(i10);
    }

    /* JADX INFO: renamed from: w */
    public static int m13527w(int i9) {
        if (i9 >= 0) {
            return m13500V(i9);
        }
        return 10;
    }

    /* JADX INFO: renamed from: x */
    public static int m13528x(int i9, long j9) {
        return m13498T(i9) + m13529y(j9);
    }

    /* JADX INFO: renamed from: y */
    public static int m13529y(long j9) {
        return m13502X(j9);
    }

    /* JADX INFO: renamed from: z */
    public static int m13530z(int i9, LazyFieldLite lazyFieldLite) {
        return (m13498T(1) * 2) + m13499U(2, i9) + m13479A(3, lazyFieldLite);
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo13531A0(int i9, MessageLite messageLite);

    /* JADX INFO: renamed from: B0 */
    public abstract void mo13532B0(int i9, ByteString byteString);

    /* JADX INFO: renamed from: C0 */
    public final void m13533C0(int i9, int i10) {
        mo13559n0(i9, i10);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m13534D0(int i9) {
        mo13560o0(i9);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m13535E0(int i9, long j9) {
        mo13561p0(i9, j9);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m13536F0(long j9) {
        mo13562q0(j9);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m13537G0(int i9, int i10) {
        mo13543M0(i9, m13503Y(i10));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m13538H0(int i9) {
        mo13544N0(m13503Y(i9));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m13539I0(int i9, long j9) {
        mo13545O0(i9, m13504Z(j9));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m13540J0(long j9) {
        mo13546P0(m13504Z(j9));
    }

    /* JADX INFO: renamed from: K0 */
    public abstract void mo13541K0(int i9, String str);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo13542L0(int i9, int i10);

    /* JADX INFO: renamed from: M0 */
    public abstract void mo13543M0(int i9, int i10);

    /* JADX INFO: renamed from: N0 */
    public abstract void mo13544N0(int i9);

    /* JADX INFO: renamed from: O0 */
    public abstract void mo13545O0(int i9, long j9);

    /* JADX INFO: renamed from: P0 */
    public abstract void mo13546P0(long j9);

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    /* JADX INFO: renamed from: a */
    public abstract void mo13272a(byte[] bArr, int i9, int i10);

    /* JADX INFO: renamed from: a0 */
    public final void m13547a0(String str, Utf82.d dVar) throws c {
        f11858c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(Internal2.f11735b);
        try {
            mo13544N0(bytes.length);
            mo13272a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e9) {
            throw new c(e9);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m13548b0() {
        return this.f11861b;
    }

    /* JADX INFO: renamed from: c */
    public final void m13549c() {
        if (mo13550e0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: e0 */
    public abstract int mo13550e0();

    /* JADX INFO: renamed from: f0 */
    public abstract void mo13551f0(byte b9);

    /* JADX INFO: renamed from: g0 */
    public abstract void mo13552g0(int i9, boolean z9);

    /* JADX INFO: renamed from: h0 */
    public final void m13553h0(boolean z9) {
        mo13551f0(z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: i0 */
    public abstract void mo13554i0(int i9, ByteString byteString);

    /* JADX INFO: renamed from: j0 */
    public final void m13555j0(int i9, double d9) {
        mo13561p0(i9, Double.doubleToRawLongBits(d9));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m13556k0(double d9) {
        mo13562q0(Double.doubleToRawLongBits(d9));
    }

    /* JADX INFO: renamed from: l0 */
    public final void m13557l0(int i9, int i10) {
        mo13567v0(i9, i10);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m13558m0(int i9) {
        mo13568w0(i9);
    }

    /* JADX INFO: renamed from: n0 */
    public abstract void mo13559n0(int i9, int i10);

    /* JADX INFO: renamed from: o0 */
    public abstract void mo13560o0(int i9);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo13561p0(int i9, long j9);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo13562q0(long j9);

    /* JADX INFO: renamed from: r0 */
    public final void m13563r0(int i9, float f9) {
        mo13559n0(i9, Float.floatToRawIntBits(f9));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m13564s0(float f9) {
        mo13560o0(Float.floatToRawIntBits(f9));
    }

    @Deprecated
    /* JADX INFO: renamed from: t0 */
    public final void m13565t0(int i9, MessageLite messageLite, Schema schema) {
        mo13542L0(i9, 3);
        m13566u0(messageLite, schema);
        mo13542L0(i9, 4);
    }

    @Deprecated
    /* JADX INFO: renamed from: u0 */
    public final void m13566u0(MessageLite messageLite, Schema schema) {
        schema.mo13141e(messageLite, this.f11860a);
    }

    /* JADX INFO: renamed from: v0 */
    public abstract void mo13567v0(int i9, int i10);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo13568w0(int i9);

    /* JADX INFO: renamed from: x0 */
    public final void m13569x0(int i9, long j9) {
        mo13545O0(i9, j9);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m13570y0(long j9) {
        mo13546P0(j9);
    }

    /* JADX INFO: renamed from: z0 */
    public abstract void mo13571z0(int i9, MessageLite messageLite, Schema schema);

    public CodedOutputStream() {
    }
}
