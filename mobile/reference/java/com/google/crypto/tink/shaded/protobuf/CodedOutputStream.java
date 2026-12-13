package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: use source file name */
/* JADX INFO: compiled from: CodedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends ByteOutput {

    /* JADX INFO: renamed from: c */
    public static final Logger f26245c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f26246d = UnsafeUtil.m25731E();

    /* JADX INFO: renamed from: a */
    public CodedOutputStreamWriter f26247a;

    /* JADX INFO: renamed from: b */
    public boolean f26248b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.k$b */
    /* JADX INFO: compiled from: CodedOutputStream.java */
    public static class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        public final byte[] f26249e;

        /* JADX INFO: renamed from: f */
        public final int f26250f;

        /* JADX INFO: renamed from: g */
        public final int f26251g;

        /* JADX INFO: renamed from: h */
        public int f26252h;

        public b(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f26249e = bArr;
            this.f26250f = i10;
            this.f26252h = i10;
            this.f26251g = i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: A0 */
        public final void mo25510A0(int i10, MessageLite messageLite) throws c {
            mo25521L0(1, 3);
            mo25522M0(2, i10);
            m25553S0(3, messageLite);
            mo25521L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: B0 */
        public final void mo25511B0(int i10, ByteString3 byteString3) throws c {
            mo25521L0(1, 3);
            mo25522M0(2, i10);
            mo25533i0(3, byteString3);
            mo25521L0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public final void mo25520K0(int i10, String str) throws c {
            mo25521L0(i10, 2);
            m25555U0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public final void mo25521L0(int i10, int i11) throws c {
            mo25523N0(WireFormat.m25865c(i10, i11));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: M0 */
        public final void mo25522M0(int i10, int i11) throws c {
            mo25521L0(i10, 0);
            mo25523N0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: N0 */
        public final void mo25523N0(int i10) throws c {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f26249e;
                    int i11 = this.f26252h;
                    this.f26252h = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), 1), e10);
                }
            }
            byte[] bArr2 = this.f26249e;
            int i12 = this.f26252h;
            this.f26252h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: O0 */
        public final void mo25524O0(int i10, long j10) throws c {
            mo25521L0(i10, 0);
            mo25525P0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: P0 */
        public final void mo25525P0(long j10) throws c {
            if (CodedOutputStream.f26246d && mo25529e0() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f26249e;
                    int i10 = this.f26252h;
                    this.f26252h = i10 + 1;
                    UnsafeUtil.m25737K(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f26249e;
                int i11 = this.f26252h;
                this.f26252h = i11 + 1;
                UnsafeUtil.m25737K(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f26249e;
                    int i12 = this.f26252h;
                    this.f26252h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), 1), e10);
                }
            }
            byte[] bArr4 = this.f26249e;
            int i13 = this.f26252h;
            this.f26252h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        /* JADX INFO: renamed from: Q0 */
        public final void m25551Q0(byte[] bArr, int i10, int i11) throws c {
            try {
                System.arraycopy(bArr, i10, this.f26249e, this.f26252h, i11);
                this.f26252h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), Integer.valueOf(i11)), e10);
            }
        }

        /* JADX INFO: renamed from: R0 */
        public final void m25552R0(ByteString3 byteString3) throws c {
            mo25523N0(byteString3.size());
            byteString3.mo25305F(this);
        }

        /* JADX INFO: renamed from: S0 */
        public final void m25553S0(int i10, MessageLite messageLite) throws c {
            mo25521L0(i10, 2);
            m25554T0(messageLite);
        }

        /* JADX INFO: renamed from: T0 */
        public final void m25554T0(MessageLite messageLite) throws c {
            mo25523N0(messageLite.mo25059c());
            messageLite.mo25062f(this);
        }

        /* JADX INFO: renamed from: U0 */
        public final void m25555U0(String str) throws c {
            int i10 = this.f26252h;
            try {
                int iM25479V = CodedOutputStream.m25479V(str.length() * 3);
                int iM25479V2 = CodedOutputStream.m25479V(str.length());
                if (iM25479V2 == iM25479V) {
                    int i11 = i10 + iM25479V2;
                    this.f26252h = i11;
                    int iM25798f = Utf83.m25798f(str, this.f26249e, i11, mo25529e0());
                    this.f26252h = i10;
                    mo25523N0((iM25798f - i10) - iM25479V2);
                    this.f26252h = iM25798f;
                } else {
                    mo25523N0(Utf83.m25799g(str));
                    this.f26252h = Utf83.m25798f(str, this.f26249e, this.f26252h, mo25529e0());
                }
            } catch (Utf83.d e10) {
                this.f26252h = i10;
                m25526a0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        /* JADX INFO: renamed from: a */
        public final void mo25251a(byte[] bArr, int i10, int i11) throws c {
            m25551Q0(bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: e0 */
        public final int mo25529e0() {
            return this.f26251g - this.f26252h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: f0 */
        public final void mo25530f0(byte b10) throws c {
            try {
                byte[] bArr = this.f26249e;
                int i10 = this.f26252h;
                this.f26252h = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: g0 */
        public final void mo25531g0(int i10, boolean z9) throws c {
            mo25521L0(i10, 0);
            mo25530f0(z9 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: i0 */
        public final void mo25533i0(int i10, ByteString3 byteString3) throws c {
            mo25521L0(i10, 2);
            m25552R0(byteString3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: n0 */
        public final void mo25538n0(int i10, int i11) throws c {
            mo25521L0(i10, 5);
            mo25539o0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: o0 */
        public final void mo25539o0(int i10) throws c {
            try {
                byte[] bArr = this.f26249e;
                int i11 = this.f26252h;
                bArr[i11] = (byte) (i10 & 255);
                bArr[i11 + 1] = (byte) ((i10 >> 8) & 255);
                bArr[i11 + 2] = (byte) ((i10 >> 16) & 255);
                this.f26252h = i11 + 4;
                bArr[i11 + 3] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: p0 */
        public final void mo25540p0(int i10, long j10) throws c {
            mo25521L0(i10, 1);
            mo25541q0(j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public final void mo25541q0(long j10) throws c {
            try {
                byte[] bArr = this.f26249e;
                int i10 = this.f26252h;
                bArr[i10] = (byte) (((int) j10) & 255);
                bArr[i10 + 1] = (byte) (((int) (j10 >> 8)) & 255);
                bArr[i10 + 2] = (byte) (((int) (j10 >> 16)) & 255);
                bArr[i10 + 3] = (byte) (((int) (j10 >> 24)) & 255);
                bArr[i10 + 4] = (byte) (((int) (j10 >> 32)) & 255);
                bArr[i10 + 5] = (byte) (((int) (j10 >> 40)) & 255);
                bArr[i10 + 6] = (byte) (((int) (j10 >> 48)) & 255);
                this.f26252h = i10 + 8;
                bArr[i10 + 7] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f26252h), Integer.valueOf(this.f26251g), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public final void mo25546v0(int i10, int i11) throws c {
            mo25521L0(i10, 0);
            mo25547w0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: w0 */
        public final void mo25547w0(int i10) throws c {
            if (i10 >= 0) {
                mo25523N0(i10);
            } else {
                mo25525P0(i10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public final void mo25550z0(int i10, MessageLite messageLite, Schema schema) throws c {
            mo25521L0(i10, 2);
            mo25523N0(((AbstractMessageLite) messageLite).mo25167j(schema));
            schema.mo25120e(messageLite, this.f26247a);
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
    public static int m25458A(int i10, LazyFieldLite lazyFieldLite) {
        return m25477T(i10) + m25459B(lazyFieldLite);
    }

    /* JADX INFO: renamed from: B */
    public static int m25459B(LazyFieldLite lazyFieldLite) {
        return m25460C(lazyFieldLite.m24986b());
    }

    /* JADX INFO: renamed from: C */
    public static int m25460C(int i10) {
        return m25479V(i10) + i10;
    }

    /* JADX INFO: renamed from: D */
    public static int m25461D(int i10, MessageLite messageLite) {
        return (m25477T(1) * 2) + m25478U(2, i10) + m25462E(3, messageLite);
    }

    /* JADX INFO: renamed from: E */
    public static int m25462E(int i10, MessageLite messageLite) {
        return m25477T(i10) + m25464G(messageLite);
    }

    /* JADX INFO: renamed from: F */
    public static int m25463F(int i10, MessageLite messageLite, Schema schema) {
        return m25477T(i10) + m25465H(messageLite, schema);
    }

    /* JADX INFO: renamed from: G */
    public static int m25464G(MessageLite messageLite) {
        return m25460C(messageLite.mo25059c());
    }

    /* JADX INFO: renamed from: H */
    public static int m25465H(MessageLite messageLite, Schema schema) {
        return m25460C(((AbstractMessageLite) messageLite).mo25167j(schema));
    }

    /* JADX INFO: renamed from: I */
    public static int m25466I(int i10, ByteString3 byteString3) {
        return (m25477T(1) * 2) + m25478U(2, i10) + m25490g(3, byteString3);
    }

    /* JADX INFO: renamed from: J */
    public static int m25467J(int i10, int i11) {
        return m25477T(i10) + m25468K(i11);
    }

    /* JADX INFO: renamed from: K */
    public static int m25468K(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: L */
    public static int m25469L(int i10, long j10) {
        return m25477T(i10) + m25470M(j10);
    }

    /* JADX INFO: renamed from: M */
    public static int m25470M(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: N */
    public static int m25471N(int i10, int i11) {
        return m25477T(i10) + m25472O(i11);
    }

    /* JADX INFO: renamed from: O */
    public static int m25472O(int i10) {
        return m25479V(m25482Y(i10));
    }

    /* JADX INFO: renamed from: P */
    public static int m25473P(int i10, long j10) {
        return m25477T(i10) + m25474Q(j10);
    }

    /* JADX INFO: renamed from: Q */
    public static int m25474Q(long j10) {
        return m25481X(m25483Z(j10));
    }

    /* JADX INFO: renamed from: R */
    public static int m25475R(int i10, String str) {
        return m25477T(i10) + m25476S(str);
    }

    /* JADX INFO: renamed from: S */
    public static int m25476S(String str) {
        int length;
        try {
            length = Utf83.m25799g(str);
        } catch (Utf83.d unused) {
            length = str.getBytes(Internal2.f26122b).length;
        }
        return m25460C(length);
    }

    /* JADX INFO: renamed from: T */
    public static int m25477T(int i10) {
        return m25479V(WireFormat.m25865c(i10, 0));
    }

    /* JADX INFO: renamed from: U */
    public static int m25478U(int i10, int i11) {
        return m25477T(i10) + m25479V(i11);
    }

    /* JADX INFO: renamed from: V */
    public static int m25479V(int i10) {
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

    /* JADX INFO: renamed from: W */
    public static int m25480W(int i10, long j10) {
        return m25477T(i10) + m25481X(j10);
    }

    /* JADX INFO: renamed from: X */
    public static int m25481X(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    /* JADX INFO: renamed from: Y */
    public static int m25482Y(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: Z */
    public static long m25483Z(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: c0 */
    public static CodedOutputStream m25485c0(byte[] bArr) {
        return m25487d0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static int m25486d(int i10, boolean z9) {
        return m25477T(i10) + m25488e(z9);
    }

    /* JADX INFO: renamed from: d0 */
    public static CodedOutputStream m25487d0(byte[] bArr, int i10, int i11) {
        return new b(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public static int m25488e(boolean z9) {
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m25489f(byte[] bArr) {
        return m25460C(bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static int m25490g(int i10, ByteString3 byteString3) {
        return m25477T(i10) + m25491h(byteString3);
    }

    /* JADX INFO: renamed from: h */
    public static int m25491h(ByteString3 byteString3) {
        return m25460C(byteString3.size());
    }

    /* JADX INFO: renamed from: i */
    public static int m25492i(int i10, double d10) {
        return m25477T(i10) + m25493j(d10);
    }

    /* JADX INFO: renamed from: j */
    public static int m25493j(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: k */
    public static int m25494k(int i10, int i11) {
        return m25477T(i10) + m25495l(i11);
    }

    /* JADX INFO: renamed from: l */
    public static int m25495l(int i10) {
        return m25506w(i10);
    }

    /* JADX INFO: renamed from: m */
    public static int m25496m(int i10, int i11) {
        return m25477T(i10) + m25497n(i11);
    }

    /* JADX INFO: renamed from: n */
    public static int m25497n(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: o */
    public static int m25498o(int i10, long j10) {
        return m25477T(i10) + m25499p(j10);
    }

    /* JADX INFO: renamed from: p */
    public static int m25499p(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: q */
    public static int m25500q(int i10, float f10) {
        return m25477T(i10) + m25501r(f10);
    }

    /* JADX INFO: renamed from: r */
    public static int m25501r(float f10) {
        return 4;
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public static int m25502s(int i10, MessageLite messageLite, Schema schema) {
        return (m25477T(i10) * 2) + m25504u(messageLite, schema);
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static int m25503t(MessageLite messageLite) {
        return messageLite.mo25059c();
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static int m25504u(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).mo25167j(schema);
    }

    /* JADX INFO: renamed from: v */
    public static int m25505v(int i10, int i11) {
        return m25477T(i10) + m25506w(i11);
    }

    /* JADX INFO: renamed from: w */
    public static int m25506w(int i10) {
        if (i10 >= 0) {
            return m25479V(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: x */
    public static int m25507x(int i10, long j10) {
        return m25477T(i10) + m25508y(j10);
    }

    /* JADX INFO: renamed from: y */
    public static int m25508y(long j10) {
        return m25481X(j10);
    }

    /* JADX INFO: renamed from: z */
    public static int m25509z(int i10, LazyFieldLite lazyFieldLite) {
        return (m25477T(1) * 2) + m25478U(2, i10) + m25458A(3, lazyFieldLite);
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo25510A0(int i10, MessageLite messageLite);

    /* JADX INFO: renamed from: B0 */
    public abstract void mo25511B0(int i10, ByteString3 byteString3);

    /* JADX INFO: renamed from: C0 */
    public final void m25512C0(int i10, int i11) {
        mo25538n0(i10, i11);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m25513D0(int i10) {
        mo25539o0(i10);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m25514E0(int i10, long j10) {
        mo25540p0(i10, j10);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m25515F0(long j10) {
        mo25541q0(j10);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m25516G0(int i10, int i11) {
        mo25522M0(i10, m25482Y(i11));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m25517H0(int i10) {
        mo25523N0(m25482Y(i10));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m25518I0(int i10, long j10) {
        mo25524O0(i10, m25483Z(j10));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m25519J0(long j10) {
        mo25525P0(m25483Z(j10));
    }

    /* JADX INFO: renamed from: K0 */
    public abstract void mo25520K0(int i10, String str);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo25521L0(int i10, int i11);

    /* JADX INFO: renamed from: M0 */
    public abstract void mo25522M0(int i10, int i11);

    /* JADX INFO: renamed from: N0 */
    public abstract void mo25523N0(int i10);

    /* JADX INFO: renamed from: O0 */
    public abstract void mo25524O0(int i10, long j10);

    /* JADX INFO: renamed from: P0 */
    public abstract void mo25525P0(long j10);

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    /* JADX INFO: renamed from: a */
    public abstract void mo25251a(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: a0 */
    public final void m25526a0(String str, Utf83.d dVar) throws c {
        f26245c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(Internal2.f26122b);
        try {
            mo25523N0(bytes.length);
            mo25251a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m25527b0() {
        return this.f26248b;
    }

    /* JADX INFO: renamed from: c */
    public final void m25528c() {
        if (mo25529e0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: e0 */
    public abstract int mo25529e0();

    /* JADX INFO: renamed from: f0 */
    public abstract void mo25530f0(byte b10);

    /* JADX INFO: renamed from: g0 */
    public abstract void mo25531g0(int i10, boolean z9);

    /* JADX INFO: renamed from: h0 */
    public final void m25532h0(boolean z9) {
        mo25530f0(z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: i0 */
    public abstract void mo25533i0(int i10, ByteString3 byteString3);

    /* JADX INFO: renamed from: j0 */
    public final void m25534j0(int i10, double d10) {
        mo25540p0(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m25535k0(double d10) {
        mo25541q0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: l0 */
    public final void m25536l0(int i10, int i11) {
        mo25546v0(i10, i11);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m25537m0(int i10) {
        mo25547w0(i10);
    }

    /* JADX INFO: renamed from: n0 */
    public abstract void mo25538n0(int i10, int i11);

    /* JADX INFO: renamed from: o0 */
    public abstract void mo25539o0(int i10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo25540p0(int i10, long j10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo25541q0(long j10);

    /* JADX INFO: renamed from: r0 */
    public final void m25542r0(int i10, float f10) {
        mo25538n0(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m25543s0(float f10) {
        mo25539o0(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    /* JADX INFO: renamed from: t0 */
    public final void m25544t0(int i10, MessageLite messageLite, Schema schema) {
        mo25521L0(i10, 3);
        m25545u0(messageLite, schema);
        mo25521L0(i10, 4);
    }

    @Deprecated
    /* JADX INFO: renamed from: u0 */
    public final void m25545u0(MessageLite messageLite, Schema schema) {
        schema.mo25120e(messageLite, this.f26247a);
    }

    /* JADX INFO: renamed from: v0 */
    public abstract void mo25546v0(int i10, int i11);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo25547w0(int i10);

    /* JADX INFO: renamed from: x0 */
    public final void m25548x0(int i10, long j10) {
        mo25524O0(i10, j10);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m25549y0(long j10) {
        mo25525P0(j10);
    }

    /* JADX INFO: renamed from: z0 */
    public abstract void mo25550z0(int i10, MessageLite messageLite, Schema schema);

    public CodedOutputStream() {
    }
}
