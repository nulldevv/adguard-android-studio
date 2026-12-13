package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedInputStream {

    /* JADX INFO: renamed from: f */
    public static volatile int f26214f = 100;

    /* JADX INFO: renamed from: a */
    public int f26215a;

    /* JADX INFO: renamed from: b */
    public int f26216b;

    /* JADX INFO: renamed from: c */
    public int f26217c;

    /* JADX INFO: renamed from: d */
    public CodedInputStreamReader f26218d;

    /* JADX INFO: renamed from: e */
    public boolean f26219e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class b extends CodedInputStream {

        /* JADX INFO: renamed from: g */
        public final byte[] f26220g;

        /* JADX INFO: renamed from: h */
        public final boolean f26221h;

        /* JADX INFO: renamed from: i */
        public int f26222i;

        /* JADX INFO: renamed from: j */
        public int f26223j;

        /* JADX INFO: renamed from: k */
        public int f26224k;

        /* JADX INFO: renamed from: l */
        public int f26225l;

        /* JADX INFO: renamed from: m */
        public int f26226m;

        /* JADX INFO: renamed from: n */
        public boolean f26227n;

        /* JADX INFO: renamed from: o */
        public int f26228o;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo25332A() throws InvalidProtocolBufferException {
            int iM25360J = m25360J();
            if (iM25360J > 0) {
                int i10 = this.f26222i;
                int i11 = this.f26224k;
                if (iM25360J <= i10 - i11) {
                    String strM25797e = Utf83.m25797e(this.f26220g, i11, iM25360J);
                    this.f26224k += iM25360J;
                    return strM25797e;
                }
            }
            if (iM25360J == 0) {
                return "";
            }
            if (iM25360J <= 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            throw InvalidProtocolBufferException.m24978m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public int mo25333B() throws InvalidProtocolBufferException {
            if (mo25339e()) {
                this.f26226m = 0;
                return 0;
            }
            int iM25360J = m25360J();
            this.f26226m = iM25360J;
            if (WireFormat.m25863a(iM25360J) != 0) {
                return this.f26226m;
            }
            throw InvalidProtocolBufferException.m24970c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo25334C() {
            return m25360J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public long mo25335D() {
            return m25361K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public boolean mo25336E(int i10) throws InvalidProtocolBufferException {
            int iM25864b = WireFormat.m25864b(i10);
            if (iM25864b == 0) {
                m25366P();
                return true;
            }
            if (iM25864b == 1) {
                m25365O(8);
                return true;
            }
            if (iM25864b == 2) {
                m25365O(m25360J());
                return true;
            }
            if (iM25864b == 3) {
                m25364N();
                mo25337a(WireFormat.m25865c(WireFormat.m25863a(i10), 4));
                return true;
            }
            if (iM25864b == 4) {
                return false;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            m25365O(4);
            return true;
        }

        /* JADX INFO: renamed from: F */
        public byte m25356F() throws InvalidProtocolBufferException {
            int i10 = this.f26224k;
            if (i10 == this.f26222i) {
                throw InvalidProtocolBufferException.m24978m();
            }
            byte[] bArr = this.f26220g;
            this.f26224k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: G */
        public byte[] m25357G(int i10) throws InvalidProtocolBufferException {
            if (i10 > 0) {
                int i11 = this.f26222i;
                int i12 = this.f26224k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f26224k = i13;
                    return Arrays.copyOfRange(this.f26220g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.m24978m();
            }
            if (i10 == 0) {
                return Internal2.f26124d;
            }
            throw InvalidProtocolBufferException.m24974g();
        }

        /* JADX INFO: renamed from: H */
        public int m25358H() throws InvalidProtocolBufferException {
            int i10 = this.f26224k;
            if (this.f26222i - i10 < 4) {
                throw InvalidProtocolBufferException.m24978m();
            }
            byte[] bArr = this.f26220g;
            this.f26224k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: I */
        public long m25359I() throws InvalidProtocolBufferException {
            int i10 = this.f26224k;
            if (this.f26222i - i10 < 8) {
                throw InvalidProtocolBufferException.m24978m();
            }
            byte[] bArr = this.f26220g;
            this.f26224k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: J */
        public int m25360J() {
            int i10;
            int i11 = this.f26224k;
            int i12 = this.f26222i;
            if (i12 != i11) {
                byte[] bArr = this.f26220g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f26224k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f26224k = i14;
                    return i10;
                }
            }
            return (int) m25362L();
        }

        /* JADX INFO: renamed from: K */
        public long m25361K() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f26224k;
            int i11 = this.f26222i;
            if (i11 != i10) {
                byte[] bArr = this.f26220g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f26224k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f26224k = i13;
                    return j10;
                }
            }
            return m25362L();
        }

        /* JADX INFO: renamed from: L */
        public long m25362L() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM25356F = m25356F();
                j10 |= ((long) (bM25356F & 127)) << i10;
                if ((bM25356F & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        /* JADX INFO: renamed from: M */
        public final void m25363M() {
            int i10 = this.f26222i + this.f26223j;
            this.f26222i = i10;
            int i11 = i10 - this.f26225l;
            int i12 = this.f26228o;
            if (i11 <= i12) {
                this.f26223j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f26223j = i13;
            this.f26222i = i10 - i13;
        }

        /* JADX INFO: renamed from: N */
        public void m25364N() throws InvalidProtocolBufferException {
            int iMo25333B;
            do {
                iMo25333B = mo25333B();
                if (iMo25333B == 0) {
                    return;
                }
            } while (mo25336E(iMo25333B));
        }

        /* JADX INFO: renamed from: O */
        public void m25365O(int i10) throws InvalidProtocolBufferException {
            if (i10 >= 0) {
                int i11 = this.f26222i;
                int i12 = this.f26224k;
                if (i10 <= i11 - i12) {
                    this.f26224k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.m24978m();
            }
            throw InvalidProtocolBufferException.m24974g();
        }

        /* JADX INFO: renamed from: P */
        public final void m25366P() throws InvalidProtocolBufferException {
            if (this.f26222i - this.f26224k >= 10) {
                m25367Q();
            } else {
                m25368R();
            }
        }

        /* JADX INFO: renamed from: Q */
        public final void m25367Q() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f26220g;
                int i11 = this.f26224k;
                this.f26224k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        /* JADX INFO: renamed from: R */
        public final void m25368R() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m25356F() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo25337a(int i10) throws InvalidProtocolBufferException {
            if (this.f26226m != i10) {
                throw InvalidProtocolBufferException.m24969b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo25338d() {
            return this.f26224k - this.f26225l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo25339e() {
            return this.f26224k == this.f26222i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: k */
        public void mo25340k(int i10) {
            this.f26228o = i10;
            m25363M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public int mo25341l(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            int iMo25338d = i10 + mo25338d();
            if (iMo25338d < 0) {
                throw InvalidProtocolBufferException.m24975h();
            }
            int i11 = this.f26228o;
            if (iMo25338d > i11) {
                throw InvalidProtocolBufferException.m24978m();
            }
            this.f26228o = iMo25338d;
            m25363M();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public boolean mo25342m() {
            return m25361K() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public ByteString3 mo25343n() {
            int iM25360J = m25360J();
            if (iM25360J > 0) {
                int i10 = this.f26222i;
                int i11 = this.f26224k;
                if (iM25360J <= i10 - i11) {
                    ByteString3 byteString3M25294E = (this.f26221h && this.f26227n) ? ByteString3.m25294E(this.f26220g, i11, iM25360J) : ByteString3.m25299g(this.f26220g, i11, iM25360J);
                    this.f26224k += iM25360J;
                    return byteString3M25294E;
                }
            }
            return iM25360J == 0 ? ByteString3.f26202i : ByteString3.m25293C(m25357G(iM25360J));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public double mo25344o() {
            return Double.longBitsToDouble(m25359I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public int mo25345p() {
            return m25360J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo25346q() {
            return m25358H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public long mo25347r() {
            return m25359I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public float mo25348s() {
            return Float.intBitsToFloat(m25358H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public int mo25349t() {
            return m25360J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public long mo25350u() {
            return m25361K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public int mo25351v() {
            return m25358H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public long mo25352w() {
            return m25359I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public int mo25353x() {
            return CodedInputStream.m25325b(m25360J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public long mo25354y() {
            return CodedInputStream.m25326c(m25361K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public String mo25355z() throws InvalidProtocolBufferException {
            int iM25360J = m25360J();
            if (iM25360J > 0) {
                int i10 = this.f26222i;
                int i11 = this.f26224k;
                if (iM25360J <= i10 - i11) {
                    String str = new String(this.f26220g, i11, iM25360J, Internal2.f26122b);
                    this.f26224k += iM25360J;
                    return str;
                }
            }
            if (iM25360J == 0) {
                return "";
            }
            if (iM25360J < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            throw InvalidProtocolBufferException.m24978m();
        }

        public b(byte[] bArr, int i10, int i11, boolean z9) {
            super();
            this.f26228o = Integer.MAX_VALUE;
            this.f26220g = bArr;
            this.f26222i = i11 + i10;
            this.f26224k = i10;
            this.f26225l = i10;
            this.f26221h = z9;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class c extends CodedInputStream {

        /* JADX INFO: renamed from: g */
        public final InputStream f26229g;

        /* JADX INFO: renamed from: h */
        public final byte[] f26230h;

        /* JADX INFO: renamed from: i */
        public int f26231i;

        /* JADX INFO: renamed from: j */
        public int f26232j;

        /* JADX INFO: renamed from: k */
        public int f26233k;

        /* JADX INFO: renamed from: l */
        public int f26234l;

        /* JADX INFO: renamed from: m */
        public int f26235m;

        /* JADX INFO: renamed from: n */
        public int f26236n;

        /* JADX INFO: renamed from: F */
        public static int m25369F(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.m24980j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: G */
        public static int m25370G(InputStream inputStream, byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (InvalidProtocolBufferException e10) {
                e10.m24980j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: R */
        private void m25371R() {
            int i10 = this.f26231i + this.f26232j;
            this.f26231i = i10;
            int i11 = this.f26235m + i10;
            int i12 = this.f26236n;
            if (i11 <= i12) {
                this.f26232j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f26232j = i13;
            this.f26231i = i10 - i13;
        }

        /* JADX INFO: renamed from: T */
        public static long m25372T(InputStream inputStream, long j10) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j10);
            } catch (InvalidProtocolBufferException e10) {
                e10.m24980j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: X */
        private void m25373X() throws InvalidProtocolBufferException {
            if (this.f26231i - this.f26233k >= 10) {
                m25374Y();
            } else {
                m25375Z();
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m25374Y() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f26230h;
                int i11 = this.f26233k;
                this.f26233k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        /* JADX INFO: renamed from: Z */
        private void m25375Z() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m25377I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo25332A() throws IOException {
            byte[] bArrM25378J;
            int iM25383O = m25383O();
            int i10 = this.f26233k;
            int i11 = this.f26231i;
            if (iM25383O <= i11 - i10 && iM25383O > 0) {
                bArrM25378J = this.f26230h;
                this.f26233k = i10 + iM25383O;
            } else {
                if (iM25383O == 0) {
                    return "";
                }
                i10 = 0;
                if (iM25383O <= i11) {
                    m25386S(iM25383O);
                    bArrM25378J = this.f26230h;
                    this.f26233k = iM25383O;
                } else {
                    bArrM25378J = m25378J(iM25383O, false);
                }
            }
            return Utf83.m25797e(bArrM25378J, i10, iM25383O);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public int mo25333B() throws InvalidProtocolBufferException {
            if (mo25339e()) {
                this.f26234l = 0;
                return 0;
            }
            int iM25383O = m25383O();
            this.f26234l = iM25383O;
            if (WireFormat.m25863a(iM25383O) != 0) {
                return this.f26234l;
            }
            throw InvalidProtocolBufferException.m24970c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo25334C() {
            return m25383O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public long mo25335D() {
            return m25384P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public boolean mo25336E(int i10) throws InvalidProtocolBufferException {
            int iM25864b = WireFormat.m25864b(i10);
            if (iM25864b == 0) {
                m25373X();
                return true;
            }
            if (iM25864b == 1) {
                m25388V(8);
                return true;
            }
            if (iM25864b == 2) {
                m25388V(m25383O());
                return true;
            }
            if (iM25864b == 3) {
                m25387U();
                mo25337a(WireFormat.m25865c(WireFormat.m25863a(i10), 4));
                return true;
            }
            if (iM25864b == 4) {
                return false;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            m25388V(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public final ByteString3 m25376H(int i10) throws IOException {
            byte[] bArrM25379K = m25379K(i10);
            if (bArrM25379K != null) {
                return ByteString3.m25298e(bArrM25379K);
            }
            int i11 = this.f26233k;
            int i12 = this.f26231i;
            int length = i12 - i11;
            this.f26235m += i12;
            this.f26233k = 0;
            this.f26231i = 0;
            List<byte[]> listM25380L = m25380L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f26230h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM25380L) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString3.m25293C(bArr);
        }

        /* JADX INFO: renamed from: I */
        public byte m25377I() throws InvalidProtocolBufferException {
            if (this.f26233k == this.f26231i) {
                m25386S(1);
            }
            byte[] bArr = this.f26230h;
            int i10 = this.f26233k;
            this.f26233k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: J */
        public final byte[] m25378J(int i10, boolean z9) throws IOException {
            byte[] bArrM25379K = m25379K(i10);
            if (bArrM25379K != null) {
                return z9 ? (byte[]) bArrM25379K.clone() : bArrM25379K;
            }
            int i11 = this.f26233k;
            int i12 = this.f26231i;
            int length = i12 - i11;
            this.f26235m += i12;
            this.f26233k = 0;
            this.f26231i = 0;
            List<byte[]> listM25380L = m25380L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f26230h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM25380L) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: K */
        public final byte[] m25379K(int i10) throws InvalidProtocolBufferException {
            if (i10 == 0) {
                return Internal2.f26124d;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            int i11 = this.f26235m;
            int i12 = this.f26233k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f26217c > 0) {
                throw InvalidProtocolBufferException.m24977l();
            }
            int i14 = this.f26236n;
            if (i13 > i14) {
                m25388V((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m24978m();
            }
            int i15 = this.f26231i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > m25369F(this.f26229g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f26230h, this.f26233k, bArr, 0, i15);
            this.f26235m += this.f26231i;
            this.f26233k = 0;
            this.f26231i = 0;
            while (i15 < i10) {
                int iM25370G = m25370G(this.f26229g, bArr, i15, i10 - i15);
                if (iM25370G == -1) {
                    throw InvalidProtocolBufferException.m24978m();
                }
                this.f26235m += iM25370G;
                i15 += iM25370G;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: L */
        public final List<byte[]> m25380L(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f26229g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.m24978m();
                    }
                    this.f26235m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: M */
        public int m25381M() throws InvalidProtocolBufferException {
            int i10 = this.f26233k;
            if (this.f26231i - i10 < 4) {
                m25386S(4);
                i10 = this.f26233k;
            }
            byte[] bArr = this.f26230h;
            this.f26233k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: N */
        public long m25382N() throws InvalidProtocolBufferException {
            int i10 = this.f26233k;
            if (this.f26231i - i10 < 8) {
                m25386S(8);
                i10 = this.f26233k;
            }
            byte[] bArr = this.f26230h;
            this.f26233k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: O */
        public int m25383O() {
            int i10;
            int i11 = this.f26233k;
            int i12 = this.f26231i;
            if (i12 != i11) {
                byte[] bArr = this.f26230h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f26233k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f26233k = i14;
                    return i10;
                }
            }
            return (int) m25385Q();
        }

        /* JADX INFO: renamed from: P */
        public long m25384P() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f26233k;
            int i11 = this.f26231i;
            if (i11 != i10) {
                byte[] bArr = this.f26230h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f26233k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f26233k = i13;
                    return j10;
                }
            }
            return m25385Q();
        }

        /* JADX INFO: renamed from: Q */
        public long m25385Q() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM25377I = m25377I();
                j10 |= ((long) (bM25377I & 127)) << i10;
                if ((bM25377I & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.m24973f();
        }

        /* JADX INFO: renamed from: S */
        public final void m25386S(int i10) throws InvalidProtocolBufferException {
            if (m25390a0(i10)) {
                return;
            }
            if (i10 <= (this.f26217c - this.f26235m) - this.f26233k) {
                throw InvalidProtocolBufferException.m24978m();
            }
            throw InvalidProtocolBufferException.m24977l();
        }

        /* JADX INFO: renamed from: U */
        public void m25387U() throws InvalidProtocolBufferException {
            int iMo25333B;
            do {
                iMo25333B = mo25333B();
                if (iMo25333B == 0) {
                    return;
                }
            } while (mo25336E(iMo25333B));
        }

        /* JADX INFO: renamed from: V */
        public void m25388V(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f26231i;
            int i12 = this.f26233k;
            if (i10 > i11 - i12 || i10 < 0) {
                m25389W(i10);
            } else {
                this.f26233k = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: W */
        public final void m25389W(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            int i11 = this.f26235m;
            int i12 = this.f26233k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f26236n;
            if (i13 > i14) {
                m25388V((i14 - i11) - i12);
                throw InvalidProtocolBufferException.m24978m();
            }
            this.f26235m = i11 + i12;
            int i15 = this.f26231i - i12;
            this.f26231i = 0;
            this.f26233k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jM25372T = m25372T(this.f26229g, j10);
                    if (jM25372T < 0 || jM25372T > j10) {
                        throw new IllegalStateException(this.f26229g.getClass() + "#skip returned invalid result: " + jM25372T + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM25372T == 0) {
                        break;
                    } else {
                        i15 += (int) jM25372T;
                    }
                } catch (Throwable th) {
                    this.f26235m += i15;
                    m25371R();
                    throw th;
                }
            }
            this.f26235m += i15;
            m25371R();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f26231i;
            int i17 = i16 - this.f26233k;
            this.f26233k = i16;
            m25386S(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f26231i;
                if (i18 <= i19) {
                    this.f26233k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f26233k = i19;
                    m25386S(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo25337a(int i10) throws InvalidProtocolBufferException {
            if (this.f26234l != i10) {
                throw InvalidProtocolBufferException.m24969b();
            }
        }

        /* JADX INFO: renamed from: a0 */
        public final boolean m25390a0(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f26233k;
            int i12 = i11 + i10;
            int i13 = this.f26231i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f26217c;
            int i15 = this.f26235m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f26236n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f26230h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f26235m += i11;
                this.f26231i -= i11;
                this.f26233k = 0;
            }
            InputStream inputStream = this.f26229g;
            byte[] bArr2 = this.f26230h;
            int i16 = this.f26231i;
            int iM25370G = m25370G(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f26217c - this.f26235m) - i16));
            if (iM25370G == 0 || iM25370G < -1 || iM25370G > this.f26230h.length) {
                throw new IllegalStateException(this.f26229g.getClass() + "#read(byte[]) returned invalid result: " + iM25370G + "\nThe InputStream implementation is buggy.");
            }
            if (iM25370G <= 0) {
                return false;
            }
            this.f26231i += iM25370G;
            m25371R();
            if (this.f26231i >= i10) {
                return true;
            }
            return m25390a0(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo25338d() {
            return this.f26235m + this.f26233k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo25339e() {
            return this.f26233k == this.f26231i && !m25390a0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: k */
        public void mo25340k(int i10) {
            this.f26236n = i10;
            m25371R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public int mo25341l(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.m24974g();
            }
            int i11 = i10 + this.f26235m + this.f26233k;
            int i12 = this.f26236n;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.m24978m();
            }
            this.f26236n = i11;
            m25371R();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public boolean mo25342m() {
            return m25384P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public ByteString3 mo25343n() {
            int iM25383O = m25383O();
            int i10 = this.f26231i;
            int i11 = this.f26233k;
            if (iM25383O > i10 - i11 || iM25383O <= 0) {
                return iM25383O == 0 ? ByteString3.f26202i : m25376H(iM25383O);
            }
            ByteString3 byteString3M25299g = ByteString3.m25299g(this.f26230h, i11, iM25383O);
            this.f26233k += iM25383O;
            return byteString3M25299g;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public double mo25344o() {
            return Double.longBitsToDouble(m25382N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public int mo25345p() {
            return m25383O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo25346q() {
            return m25381M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public long mo25347r() {
            return m25382N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public float mo25348s() {
            return Float.intBitsToFloat(m25381M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public int mo25349t() {
            return m25383O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public long mo25350u() {
            return m25384P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public int mo25351v() {
            return m25381M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public long mo25352w() {
            return m25382N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public int mo25353x() {
            return CodedInputStream.m25325b(m25383O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public long mo25354y() {
            return CodedInputStream.m25326c(m25384P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public String mo25355z() throws InvalidProtocolBufferException {
            int iM25383O = m25383O();
            if (iM25383O > 0) {
                int i10 = this.f26231i;
                int i11 = this.f26233k;
                if (iM25383O <= i10 - i11) {
                    String str = new String(this.f26230h, i11, iM25383O, Internal2.f26122b);
                    this.f26233k += iM25383O;
                    return str;
                }
            }
            if (iM25383O == 0) {
                return "";
            }
            if (iM25383O > this.f26231i) {
                return new String(m25378J(iM25383O, false), Internal2.f26122b);
            }
            m25386S(iM25383O);
            String str2 = new String(this.f26230h, this.f26233k, iM25383O, Internal2.f26122b);
            this.f26233k += iM25383O;
            return str2;
        }

        public c(InputStream inputStream, int i10) {
            super();
            this.f26236n = Integer.MAX_VALUE;
            Internal2.m24955b(inputStream, "input");
            this.f26229g = inputStream;
            this.f26230h = new byte[i10];
            this.f26231i = 0;
            this.f26233k = 0;
            this.f26235m = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m25325b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m25326c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: f */
    public static CodedInputStream m25327f(InputStream inputStream) {
        return m25328g(inputStream, 4096);
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream m25328g(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? m25329h(Internal2.f26124d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStream m25329h(byte[] bArr) {
        return m25330i(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: i */
    public static CodedInputStream m25330i(byte[] bArr, int i10, int i11) {
        return m25331j(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: j */
    public static CodedInputStream m25331j(byte[] bArr, int i10, int i11, boolean z9) {
        b bVar = new b(bArr, i10, i11, z9);
        try {
            bVar.mo25341l(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo25332A();

    /* JADX INFO: renamed from: B */
    public abstract int mo25333B();

    /* JADX INFO: renamed from: C */
    public abstract int mo25334C();

    /* JADX INFO: renamed from: D */
    public abstract long mo25335D();

    /* JADX INFO: renamed from: E */
    public abstract boolean mo25336E(int i10);

    /* JADX INFO: renamed from: a */
    public abstract void mo25337a(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo25338d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo25339e();

    /* JADX INFO: renamed from: k */
    public abstract void mo25340k(int i10);

    /* JADX INFO: renamed from: l */
    public abstract int mo25341l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract boolean mo25342m();

    /* JADX INFO: renamed from: n */
    public abstract ByteString3 mo25343n();

    /* JADX INFO: renamed from: o */
    public abstract double mo25344o();

    /* JADX INFO: renamed from: p */
    public abstract int mo25345p();

    /* JADX INFO: renamed from: q */
    public abstract int mo25346q();

    /* JADX INFO: renamed from: r */
    public abstract long mo25347r();

    /* JADX INFO: renamed from: s */
    public abstract float mo25348s();

    /* JADX INFO: renamed from: t */
    public abstract int mo25349t();

    /* JADX INFO: renamed from: u */
    public abstract long mo25350u();

    /* JADX INFO: renamed from: v */
    public abstract int mo25351v();

    /* JADX INFO: renamed from: w */
    public abstract long mo25352w();

    /* JADX INFO: renamed from: x */
    public abstract int mo25353x();

    /* JADX INFO: renamed from: y */
    public abstract long mo25354y();

    /* JADX INFO: renamed from: z */
    public abstract String mo25355z();

    public CodedInputStream() {
        this.f26216b = f26214f;
        this.f26217c = Integer.MAX_VALUE;
        this.f26219e = false;
    }
}
