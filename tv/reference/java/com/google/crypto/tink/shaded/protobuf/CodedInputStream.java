package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedInputStream {

    /* JADX INFO: renamed from: f */
    public static volatile int f11827f = 100;

    /* JADX INFO: renamed from: a */
    public int f11828a;

    /* JADX INFO: renamed from: b */
    public int f11829b;

    /* JADX INFO: renamed from: c */
    public int f11830c;

    /* JADX INFO: renamed from: d */
    public CodedInputStreamReader f11831d;

    /* JADX INFO: renamed from: e */
    public boolean f11832e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class b extends CodedInputStream {

        /* JADX INFO: renamed from: g */
        public final byte[] f11833g;

        /* JADX INFO: renamed from: h */
        public final boolean f11834h;

        /* JADX INFO: renamed from: i */
        public int f11835i;

        /* JADX INFO: renamed from: j */
        public int f11836j;

        /* JADX INFO: renamed from: k */
        public int f11837k;

        /* JADX INFO: renamed from: l */
        public int f11838l;

        /* JADX INFO: renamed from: m */
        public int f11839m;

        /* JADX INFO: renamed from: n */
        public boolean f11840n;

        /* JADX INFO: renamed from: o */
        public int f11841o;

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo13353A() throws InvalidProtocolBufferException {
            int iM13381J = m13381J();
            if (iM13381J > 0) {
                int i9 = this.f11835i;
                int i10 = this.f11837k;
                if (iM13381J <= i9 - i10) {
                    String strM13818e = Utf82.m13818e(this.f11833g, i10, iM13381J);
                    this.f11837k += iM13381J;
                    return strM13818e;
                }
            }
            if (iM13381J == 0) {
                return "";
            }
            if (iM13381J <= 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            throw InvalidProtocolBufferException.m12999m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public int mo13354B() throws InvalidProtocolBufferException {
            if (mo13360e()) {
                this.f11839m = 0;
                return 0;
            }
            int iM13381J = m13381J();
            this.f11839m = iM13381J;
            if (WireFormat.m13884a(iM13381J) != 0) {
                return this.f11839m;
            }
            throw InvalidProtocolBufferException.m12991c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo13355C() {
            return m13381J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public long mo13356D() {
            return m13382K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public boolean mo13357E(int i9) throws InvalidProtocolBufferException {
            int iM13885b = WireFormat.m13885b(i9);
            if (iM13885b == 0) {
                m13387P();
                return true;
            }
            if (iM13885b == 1) {
                m13386O(8);
                return true;
            }
            if (iM13885b == 2) {
                m13386O(m13381J());
                return true;
            }
            if (iM13885b == 3) {
                m13385N();
                mo13358a(WireFormat.m13886c(WireFormat.m13884a(i9), 4));
                return true;
            }
            if (iM13885b == 4) {
                return false;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            m13386O(4);
            return true;
        }

        /* JADX INFO: renamed from: F */
        public byte m13377F() throws InvalidProtocolBufferException {
            int i9 = this.f11837k;
            if (i9 == this.f11835i) {
                throw InvalidProtocolBufferException.m12999m();
            }
            byte[] bArr = this.f11833g;
            this.f11837k = i9 + 1;
            return bArr[i9];
        }

        /* JADX INFO: renamed from: G */
        public byte[] m13378G(int i9) throws InvalidProtocolBufferException {
            if (i9 > 0) {
                int i10 = this.f11835i;
                int i11 = this.f11837k;
                if (i9 <= i10 - i11) {
                    int i12 = i9 + i11;
                    this.f11837k = i12;
                    return Arrays.copyOfRange(this.f11833g, i11, i12);
                }
            }
            if (i9 > 0) {
                throw InvalidProtocolBufferException.m12999m();
            }
            if (i9 == 0) {
                return Internal2.f11737d;
            }
            throw InvalidProtocolBufferException.m12995g();
        }

        /* JADX INFO: renamed from: H */
        public int m13379H() throws InvalidProtocolBufferException {
            int i9 = this.f11837k;
            if (this.f11835i - i9 < 4) {
                throw InvalidProtocolBufferException.m12999m();
            }
            byte[] bArr = this.f11833g;
            this.f11837k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: I */
        public long m13380I() throws InvalidProtocolBufferException {
            int i9 = this.f11837k;
            if (this.f11835i - i9 < 8) {
                throw InvalidProtocolBufferException.m12999m();
            }
            byte[] bArr = this.f11833g;
            this.f11837k = i9 + 8;
            return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: J */
        public int m13381J() {
            int i9;
            int i10 = this.f11837k;
            int i11 = this.f11835i;
            if (i11 != i10) {
                byte[] bArr = this.f11833g;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f11837k = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.f11837k = i13;
                    return i9;
                }
            }
            return (int) m13383L();
        }

        /* JADX INFO: renamed from: K */
        public long m13382K() {
            long j9;
            long j10;
            long j11;
            int i9 = this.f11837k;
            int i10 = this.f11835i;
            if (i10 != i9) {
                byte[] bArr = this.f11833g;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f11837k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                long j12 = (-2080896) ^ i17;
                                i12 = i16;
                                j9 = j12;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (((long) bArr[i16]) << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    int i18 = i9 + 6;
                                    long j15 = j14 ^ (((long) bArr[i12]) << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (((long) bArr[i18]) << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i18 = i9 + 8;
                                            j15 = j14 ^ (((long) bArr[i12]) << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (((long) bArr[i18]) << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i19 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i19;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j9 = j15 ^ j10;
                                    i12 = i18;
                                }
                                j9 = j14 ^ j11;
                            }
                        }
                    }
                    this.f11837k = i12;
                    return j9;
                }
            }
            return m13383L();
        }

        /* JADX INFO: renamed from: L */
        public long m13383L() throws InvalidProtocolBufferException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                byte bM13377F = m13377F();
                j9 |= ((long) (bM13377F & 127)) << i9;
                if ((bM13377F & 128) == 0) {
                    return j9;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        /* JADX INFO: renamed from: M */
        public final void m13384M() {
            int i9 = this.f11835i + this.f11836j;
            this.f11835i = i9;
            int i10 = i9 - this.f11838l;
            int i11 = this.f11841o;
            if (i10 <= i11) {
                this.f11836j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f11836j = i12;
            this.f11835i = i9 - i12;
        }

        /* JADX INFO: renamed from: N */
        public void m13385N() throws InvalidProtocolBufferException {
            int iMo13354B;
            do {
                iMo13354B = mo13354B();
                if (iMo13354B == 0) {
                    return;
                }
            } while (mo13357E(iMo13354B));
        }

        /* JADX INFO: renamed from: O */
        public void m13386O(int i9) throws InvalidProtocolBufferException {
            if (i9 >= 0) {
                int i10 = this.f11835i;
                int i11 = this.f11837k;
                if (i9 <= i10 - i11) {
                    this.f11837k = i11 + i9;
                    return;
                }
            }
            if (i9 >= 0) {
                throw InvalidProtocolBufferException.m12999m();
            }
            throw InvalidProtocolBufferException.m12995g();
        }

        /* JADX INFO: renamed from: P */
        public final void m13387P() throws InvalidProtocolBufferException {
            if (this.f11835i - this.f11837k >= 10) {
                m13388Q();
            } else {
                m13389R();
            }
        }

        /* JADX INFO: renamed from: Q */
        public final void m13388Q() throws InvalidProtocolBufferException {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f11833g;
                int i10 = this.f11837k;
                this.f11837k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        /* JADX INFO: renamed from: R */
        public final void m13389R() throws InvalidProtocolBufferException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (m13377F() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo13358a(int i9) throws InvalidProtocolBufferException {
            if (this.f11839m != i9) {
                throw InvalidProtocolBufferException.m12990b();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo13359d() {
            return this.f11837k - this.f11838l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo13360e() {
            return this.f11837k == this.f11835i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: k */
        public void mo13361k(int i9) {
            this.f11841o = i9;
            m13384M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public int mo13362l(int i9) throws InvalidProtocolBufferException {
            if (i9 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            int iMo13359d = i9 + mo13359d();
            if (iMo13359d < 0) {
                throw InvalidProtocolBufferException.m12996h();
            }
            int i10 = this.f11841o;
            if (iMo13359d > i10) {
                throw InvalidProtocolBufferException.m12999m();
            }
            this.f11841o = iMo13359d;
            m13384M();
            return i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public boolean mo13363m() {
            return m13382K() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public ByteString mo13364n() {
            int iM13381J = m13381J();
            if (iM13381J > 0) {
                int i9 = this.f11835i;
                int i10 = this.f11837k;
                if (iM13381J <= i9 - i10) {
                    ByteString byteStringM13315E = (this.f11834h && this.f11840n) ? ByteString.m13315E(this.f11833g, i10, iM13381J) : ByteString.m13320g(this.f11833g, i10, iM13381J);
                    this.f11837k += iM13381J;
                    return byteStringM13315E;
                }
            }
            return iM13381J == 0 ? ByteString.f11815i : ByteString.m13314D(m13378G(iM13381J));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public double mo13365o() {
            return Double.longBitsToDouble(m13380I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public int mo13366p() {
            return m13381J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo13367q() {
            return m13379H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public long mo13368r() {
            return m13380I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public float mo13369s() {
            return Float.intBitsToFloat(m13379H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public int mo13370t() {
            return m13381J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public long mo13371u() {
            return m13382K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public int mo13372v() {
            return m13379H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public long mo13373w() {
            return m13380I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public int mo13374x() {
            return CodedInputStream.m13346b(m13381J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public long mo13375y() {
            return CodedInputStream.m13347c(m13382K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public String mo13376z() throws InvalidProtocolBufferException {
            int iM13381J = m13381J();
            if (iM13381J > 0) {
                int i9 = this.f11835i;
                int i10 = this.f11837k;
                if (iM13381J <= i9 - i10) {
                    String str = new String(this.f11833g, i10, iM13381J, Internal2.f11735b);
                    this.f11837k += iM13381J;
                    return str;
                }
            }
            if (iM13381J == 0) {
                return "";
            }
            if (iM13381J < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            throw InvalidProtocolBufferException.m12999m();
        }

        public b(byte[] bArr, int i9, int i10, boolean z9) {
            super();
            this.f11841o = Integer.MAX_VALUE;
            this.f11833g = bArr;
            this.f11835i = i10 + i9;
            this.f11837k = i9;
            this.f11838l = i9;
            this.f11834h = z9;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class c extends CodedInputStream {

        /* JADX INFO: renamed from: g */
        public final InputStream f11842g;

        /* JADX INFO: renamed from: h */
        public final byte[] f11843h;

        /* JADX INFO: renamed from: i */
        public int f11844i;

        /* JADX INFO: renamed from: j */
        public int f11845j;

        /* JADX INFO: renamed from: k */
        public int f11846k;

        /* JADX INFO: renamed from: l */
        public int f11847l;

        /* JADX INFO: renamed from: m */
        public int f11848m;

        /* JADX INFO: renamed from: n */
        public int f11849n;

        /* JADX INFO: renamed from: F */
        public static int m13390F(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e9) {
                e9.m13001j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: G */
        public static int m13391G(InputStream inputStream, byte[] bArr, int i9, int i10) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i9, i10);
            } catch (InvalidProtocolBufferException e9) {
                e9.m13001j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: R */
        private void m13392R() {
            int i9 = this.f11844i + this.f11845j;
            this.f11844i = i9;
            int i10 = this.f11848m + i9;
            int i11 = this.f11849n;
            if (i10 <= i11) {
                this.f11845j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f11845j = i12;
            this.f11844i = i9 - i12;
        }

        /* JADX INFO: renamed from: T */
        public static long m13393T(InputStream inputStream, long j9) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j9);
            } catch (InvalidProtocolBufferException e9) {
                e9.m13001j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: X */
        private void m13394X() throws InvalidProtocolBufferException {
            if (this.f11844i - this.f11846k >= 10) {
                m13395Y();
            } else {
                m13396Z();
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m13395Y() throws InvalidProtocolBufferException {
            for (int i9 = 0; i9 < 10; i9++) {
                byte[] bArr = this.f11843h;
                int i10 = this.f11846k;
                this.f11846k = i10 + 1;
                if (bArr[i10] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        /* JADX INFO: renamed from: Z */
        private void m13396Z() throws InvalidProtocolBufferException {
            for (int i9 = 0; i9 < 10; i9++) {
                if (m13398I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo13353A() throws IOException {
            byte[] bArrM13399J;
            int iM13404O = m13404O();
            int i9 = this.f11846k;
            int i10 = this.f11844i;
            if (iM13404O <= i10 - i9 && iM13404O > 0) {
                bArrM13399J = this.f11843h;
                this.f11846k = i9 + iM13404O;
            } else {
                if (iM13404O == 0) {
                    return "";
                }
                i9 = 0;
                if (iM13404O <= i10) {
                    m13407S(iM13404O);
                    bArrM13399J = this.f11843h;
                    this.f11846k = iM13404O;
                } else {
                    bArrM13399J = m13399J(iM13404O, false);
                }
            }
            return Utf82.m13818e(bArrM13399J, i9, iM13404O);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public int mo13354B() throws InvalidProtocolBufferException {
            if (mo13360e()) {
                this.f11847l = 0;
                return 0;
            }
            int iM13404O = m13404O();
            this.f11847l = iM13404O;
            if (WireFormat.m13884a(iM13404O) != 0) {
                return this.f11847l;
            }
            throw InvalidProtocolBufferException.m12991c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo13355C() {
            return m13404O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public long mo13356D() {
            return m13405P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public boolean mo13357E(int i9) throws InvalidProtocolBufferException {
            int iM13885b = WireFormat.m13885b(i9);
            if (iM13885b == 0) {
                m13394X();
                return true;
            }
            if (iM13885b == 1) {
                m13409V(8);
                return true;
            }
            if (iM13885b == 2) {
                m13409V(m13404O());
                return true;
            }
            if (iM13885b == 3) {
                m13408U();
                mo13358a(WireFormat.m13886c(WireFormat.m13884a(i9), 4));
                return true;
            }
            if (iM13885b == 4) {
                return false;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            m13409V(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public final ByteString m13397H(int i9) throws IOException {
            byte[] bArrM13400K = m13400K(i9);
            if (bArrM13400K != null) {
                return ByteString.m13319e(bArrM13400K);
            }
            int i10 = this.f11846k;
            int i11 = this.f11844i;
            int length = i11 - i10;
            this.f11848m += i11;
            this.f11846k = 0;
            this.f11844i = 0;
            List<byte[]> listM13401L = m13401L(i9 - length);
            byte[] bArr = new byte[i9];
            System.arraycopy(this.f11843h, i10, bArr, 0, length);
            for (byte[] bArr2 : listM13401L) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.m13314D(bArr);
        }

        /* JADX INFO: renamed from: I */
        public byte m13398I() throws InvalidProtocolBufferException {
            if (this.f11846k == this.f11844i) {
                m13407S(1);
            }
            byte[] bArr = this.f11843h;
            int i9 = this.f11846k;
            this.f11846k = i9 + 1;
            return bArr[i9];
        }

        /* JADX INFO: renamed from: J */
        public final byte[] m13399J(int i9, boolean z9) throws IOException {
            byte[] bArrM13400K = m13400K(i9);
            if (bArrM13400K != null) {
                return z9 ? (byte[]) bArrM13400K.clone() : bArrM13400K;
            }
            int i10 = this.f11846k;
            int i11 = this.f11844i;
            int length = i11 - i10;
            this.f11848m += i11;
            this.f11846k = 0;
            this.f11844i = 0;
            List<byte[]> listM13401L = m13401L(i9 - length);
            byte[] bArr = new byte[i9];
            System.arraycopy(this.f11843h, i10, bArr, 0, length);
            for (byte[] bArr2 : listM13401L) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: K */
        public final byte[] m13400K(int i9) throws InvalidProtocolBufferException {
            if (i9 == 0) {
                return Internal2.f11737d;
            }
            if (i9 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            int i10 = this.f11848m;
            int i11 = this.f11846k;
            int i12 = i10 + i11 + i9;
            if (i12 - this.f11830c > 0) {
                throw InvalidProtocolBufferException.m12998l();
            }
            int i13 = this.f11849n;
            if (i12 > i13) {
                m13409V((i13 - i10) - i11);
                throw InvalidProtocolBufferException.m12999m();
            }
            int i14 = this.f11844i - i11;
            int i15 = i9 - i14;
            if (i15 >= 4096 && i15 > m13390F(this.f11842g)) {
                return null;
            }
            byte[] bArr = new byte[i9];
            System.arraycopy(this.f11843h, this.f11846k, bArr, 0, i14);
            this.f11848m += this.f11844i;
            this.f11846k = 0;
            this.f11844i = 0;
            while (i14 < i9) {
                int iM13391G = m13391G(this.f11842g, bArr, i14, i9 - i14);
                if (iM13391G == -1) {
                    throw InvalidProtocolBufferException.m12999m();
                }
                this.f11848m += iM13391G;
                i14 += iM13391G;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: L */
        public final List<byte[]> m13401L(int i9) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i9 > 0) {
                int iMin = Math.min(i9, 4096);
                byte[] bArr = new byte[iMin];
                int i10 = 0;
                while (i10 < iMin) {
                    int i11 = this.f11842g.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw InvalidProtocolBufferException.m12999m();
                    }
                    this.f11848m += i11;
                    i10 += i11;
                }
                i9 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: M */
        public int m13402M() throws InvalidProtocolBufferException {
            int i9 = this.f11846k;
            if (this.f11844i - i9 < 4) {
                m13407S(4);
                i9 = this.f11846k;
            }
            byte[] bArr = this.f11843h;
            this.f11846k = i9 + 4;
            return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: N */
        public long m13403N() throws InvalidProtocolBufferException {
            int i9 = this.f11846k;
            if (this.f11844i - i9 < 8) {
                m13407S(8);
                i9 = this.f11846k;
            }
            byte[] bArr = this.f11843h;
            this.f11846k = i9 + 8;
            return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: O */
        public int m13404O() {
            int i9;
            int i10 = this.f11846k;
            int i11 = this.f11844i;
            if (i11 != i10) {
                byte[] bArr = this.f11843h;
                int i12 = i10 + 1;
                byte b9 = bArr[i10];
                if (b9 >= 0) {
                    this.f11846k = i12;
                    return b9;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b9;
                    if (i14 < 0) {
                        i9 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            i9 = i16 ^ 16256;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                i9 = (-2080896) ^ i18;
                            } else {
                                i15 = i10 + 5;
                                byte b10 = bArr[i17];
                                int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i17 = i10 + 6;
                                    if (bArr[i15] < 0) {
                                        i15 = i10 + 7;
                                        if (bArr[i17] < 0) {
                                            i17 = i10 + 8;
                                            if (bArr[i15] < 0) {
                                                i15 = i10 + 9;
                                                if (bArr[i17] < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i15] >= 0) {
                                                        i13 = i20;
                                                        i9 = i19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i9 = i19;
                                }
                                i9 = i19;
                            }
                            i13 = i17;
                        }
                        i13 = i15;
                    }
                    this.f11846k = i13;
                    return i9;
                }
            }
            return (int) m13406Q();
        }

        /* JADX INFO: renamed from: P */
        public long m13405P() {
            long j9;
            long j10;
            long j11;
            int i9 = this.f11846k;
            int i10 = this.f11844i;
            if (i10 != i9) {
                byte[] bArr = this.f11843h;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f11846k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        j9 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            j9 = i15 ^ 16256;
                            i12 = i14;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                long j12 = (-2080896) ^ i17;
                                i12 = i16;
                                j9 = j12;
                            } else {
                                long j13 = i17;
                                i12 = i9 + 5;
                                long j14 = j13 ^ (((long) bArr[i16]) << 28);
                                if (j14 >= 0) {
                                    j11 = 266354560;
                                } else {
                                    int i18 = i9 + 6;
                                    long j15 = j14 ^ (((long) bArr[i12]) << 35);
                                    if (j15 < 0) {
                                        j10 = -34093383808L;
                                    } else {
                                        i12 = i9 + 7;
                                        j14 = j15 ^ (((long) bArr[i18]) << 42);
                                        if (j14 >= 0) {
                                            j11 = 4363953127296L;
                                        } else {
                                            i18 = i9 + 8;
                                            j15 = j14 ^ (((long) bArr[i12]) << 49);
                                            if (j15 < 0) {
                                                j10 = -558586000294016L;
                                            } else {
                                                i12 = i9 + 9;
                                                long j16 = (j15 ^ (((long) bArr[i18]) << 56)) ^ 71499008037633920L;
                                                if (j16 < 0) {
                                                    int i19 = i9 + 10;
                                                    if (bArr[i12] >= 0) {
                                                        i12 = i19;
                                                    }
                                                }
                                                j9 = j16;
                                            }
                                        }
                                    }
                                    j9 = j15 ^ j10;
                                    i12 = i18;
                                }
                                j9 = j14 ^ j11;
                            }
                        }
                    }
                    this.f11846k = i12;
                    return j9;
                }
            }
            return m13406Q();
        }

        /* JADX INFO: renamed from: Q */
        public long m13406Q() throws InvalidProtocolBufferException {
            long j9 = 0;
            for (int i9 = 0; i9 < 64; i9 += 7) {
                byte bM13398I = m13398I();
                j9 |= ((long) (bM13398I & 127)) << i9;
                if ((bM13398I & 128) == 0) {
                    return j9;
                }
            }
            throw InvalidProtocolBufferException.m12994f();
        }

        /* JADX INFO: renamed from: S */
        public final void m13407S(int i9) throws InvalidProtocolBufferException {
            if (m13411a0(i9)) {
                return;
            }
            if (i9 <= (this.f11830c - this.f11848m) - this.f11846k) {
                throw InvalidProtocolBufferException.m12999m();
            }
            throw InvalidProtocolBufferException.m12998l();
        }

        /* JADX INFO: renamed from: U */
        public void m13408U() throws InvalidProtocolBufferException {
            int iMo13354B;
            do {
                iMo13354B = mo13354B();
                if (iMo13354B == 0) {
                    return;
                }
            } while (mo13357E(iMo13354B));
        }

        /* JADX INFO: renamed from: V */
        public void m13409V(int i9) throws InvalidProtocolBufferException {
            int i10 = this.f11844i;
            int i11 = this.f11846k;
            if (i9 > i10 - i11 || i9 < 0) {
                m13410W(i9);
            } else {
                this.f11846k = i11 + i9;
            }
        }

        /* JADX INFO: renamed from: W */
        public final void m13410W(int i9) throws InvalidProtocolBufferException {
            if (i9 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            int i10 = this.f11848m;
            int i11 = this.f11846k;
            int i12 = i10 + i11 + i9;
            int i13 = this.f11849n;
            if (i12 > i13) {
                m13409V((i13 - i10) - i11);
                throw InvalidProtocolBufferException.m12999m();
            }
            this.f11848m = i10 + i11;
            int i14 = this.f11844i - i11;
            this.f11844i = 0;
            this.f11846k = 0;
            while (i14 < i9) {
                try {
                    long j9 = i9 - i14;
                    long jM13393T = m13393T(this.f11842g, j9);
                    if (jM13393T < 0 || jM13393T > j9) {
                        throw new IllegalStateException(this.f11842g.getClass() + "#skip returned invalid result: " + jM13393T + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM13393T == 0) {
                        break;
                    } else {
                        i14 += (int) jM13393T;
                    }
                } catch (Throwable th) {
                    this.f11848m += i14;
                    m13392R();
                    throw th;
                }
            }
            this.f11848m += i14;
            m13392R();
            if (i14 >= i9) {
                return;
            }
            int i15 = this.f11844i;
            int i16 = i15 - this.f11846k;
            this.f11846k = i15;
            m13407S(1);
            while (true) {
                int i17 = i9 - i16;
                int i18 = this.f11844i;
                if (i17 <= i18) {
                    this.f11846k = i17;
                    return;
                } else {
                    i16 += i18;
                    this.f11846k = i18;
                    m13407S(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo13358a(int i9) throws InvalidProtocolBufferException {
            if (this.f11847l != i9) {
                throw InvalidProtocolBufferException.m12990b();
            }
        }

        /* JADX INFO: renamed from: a0 */
        public final boolean m13411a0(int i9) throws InvalidProtocolBufferException {
            int i10 = this.f11846k;
            int i11 = i10 + i9;
            int i12 = this.f11844i;
            if (i11 <= i12) {
                throw new IllegalStateException("refillBuffer() called when " + i9 + " bytes were already available in buffer");
            }
            int i13 = this.f11830c;
            int i14 = this.f11848m;
            if (i9 > (i13 - i14) - i10 || i14 + i10 + i9 > this.f11849n) {
                return false;
            }
            if (i10 > 0) {
                if (i12 > i10) {
                    byte[] bArr = this.f11843h;
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f11848m += i10;
                this.f11844i -= i10;
                this.f11846k = 0;
            }
            InputStream inputStream = this.f11842g;
            byte[] bArr2 = this.f11843h;
            int i15 = this.f11844i;
            int iM13391G = m13391G(inputStream, bArr2, i15, Math.min(bArr2.length - i15, (this.f11830c - this.f11848m) - i15));
            if (iM13391G == 0 || iM13391G < -1 || iM13391G > this.f11843h.length) {
                throw new IllegalStateException(this.f11842g.getClass() + "#read(byte[]) returned invalid result: " + iM13391G + "\nThe InputStream implementation is buggy.");
            }
            if (iM13391G <= 0) {
                return false;
            }
            this.f11844i += iM13391G;
            m13392R();
            if (this.f11844i >= i9) {
                return true;
            }
            return m13411a0(i9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo13359d() {
            return this.f11848m + this.f11846k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo13360e() {
            return this.f11846k == this.f11844i && !m13411a0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: k */
        public void mo13361k(int i9) {
            this.f11849n = i9;
            m13392R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public int mo13362l(int i9) throws InvalidProtocolBufferException {
            if (i9 < 0) {
                throw InvalidProtocolBufferException.m12995g();
            }
            int i10 = i9 + this.f11848m + this.f11846k;
            int i11 = this.f11849n;
            if (i10 > i11) {
                throw InvalidProtocolBufferException.m12999m();
            }
            this.f11849n = i10;
            m13392R();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public boolean mo13363m() {
            return m13405P() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public ByteString mo13364n() {
            int iM13404O = m13404O();
            int i9 = this.f11844i;
            int i10 = this.f11846k;
            if (iM13404O > i9 - i10 || iM13404O <= 0) {
                return iM13404O == 0 ? ByteString.f11815i : m13397H(iM13404O);
            }
            ByteString byteStringM13320g = ByteString.m13320g(this.f11843h, i10, iM13404O);
            this.f11846k += iM13404O;
            return byteStringM13320g;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public double mo13365o() {
            return Double.longBitsToDouble(m13403N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public int mo13366p() {
            return m13404O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo13367q() {
            return m13402M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public long mo13368r() {
            return m13403N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public float mo13369s() {
            return Float.intBitsToFloat(m13402M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public int mo13370t() {
            return m13404O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public long mo13371u() {
            return m13405P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public int mo13372v() {
            return m13402M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public long mo13373w() {
            return m13403N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public int mo13374x() {
            return CodedInputStream.m13346b(m13404O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public long mo13375y() {
            return CodedInputStream.m13347c(m13405P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public String mo13376z() throws InvalidProtocolBufferException {
            int iM13404O = m13404O();
            if (iM13404O > 0) {
                int i9 = this.f11844i;
                int i10 = this.f11846k;
                if (iM13404O <= i9 - i10) {
                    String str = new String(this.f11843h, i10, iM13404O, Internal2.f11735b);
                    this.f11846k += iM13404O;
                    return str;
                }
            }
            if (iM13404O == 0) {
                return "";
            }
            if (iM13404O > this.f11844i) {
                return new String(m13399J(iM13404O, false), Internal2.f11735b);
            }
            m13407S(iM13404O);
            String str2 = new String(this.f11843h, this.f11846k, iM13404O, Internal2.f11735b);
            this.f11846k += iM13404O;
            return str2;
        }

        public c(InputStream inputStream, int i9) {
            super();
            this.f11849n = Integer.MAX_VALUE;
            Internal2.m12976b(inputStream, "input");
            this.f11842g = inputStream;
            this.f11843h = new byte[i9];
            this.f11844i = 0;
            this.f11846k = 0;
            this.f11848m = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m13346b(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m13347c(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    /* JADX INFO: renamed from: f */
    public static CodedInputStream m13348f(InputStream inputStream) {
        return m13349g(inputStream, 4096);
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream m13349g(InputStream inputStream, int i9) {
        if (i9 > 0) {
            return inputStream == null ? m13350h(Internal2.f11737d) : new c(inputStream, i9);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStream m13350h(byte[] bArr) {
        return m13351i(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: i */
    public static CodedInputStream m13351i(byte[] bArr, int i9, int i10) {
        return m13352j(bArr, i9, i10, false);
    }

    /* JADX INFO: renamed from: j */
    public static CodedInputStream m13352j(byte[] bArr, int i9, int i10, boolean z9) {
        b bVar = new b(bArr, i9, i10, z9);
        try {
            bVar.mo13362l(i10);
            return bVar;
        } catch (InvalidProtocolBufferException e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo13353A();

    /* JADX INFO: renamed from: B */
    public abstract int mo13354B();

    /* JADX INFO: renamed from: C */
    public abstract int mo13355C();

    /* JADX INFO: renamed from: D */
    public abstract long mo13356D();

    /* JADX INFO: renamed from: E */
    public abstract boolean mo13357E(int i9);

    /* JADX INFO: renamed from: a */
    public abstract void mo13358a(int i9);

    /* JADX INFO: renamed from: d */
    public abstract int mo13359d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo13360e();

    /* JADX INFO: renamed from: k */
    public abstract void mo13361k(int i9);

    /* JADX INFO: renamed from: l */
    public abstract int mo13362l(int i9);

    /* JADX INFO: renamed from: m */
    public abstract boolean mo13363m();

    /* JADX INFO: renamed from: n */
    public abstract ByteString mo13364n();

    /* JADX INFO: renamed from: o */
    public abstract double mo13365o();

    /* JADX INFO: renamed from: p */
    public abstract int mo13366p();

    /* JADX INFO: renamed from: q */
    public abstract int mo13367q();

    /* JADX INFO: renamed from: r */
    public abstract long mo13368r();

    /* JADX INFO: renamed from: s */
    public abstract float mo13369s();

    /* JADX INFO: renamed from: t */
    public abstract int mo13370t();

    /* JADX INFO: renamed from: u */
    public abstract long mo13371u();

    /* JADX INFO: renamed from: v */
    public abstract int mo13372v();

    /* JADX INFO: renamed from: w */
    public abstract long mo13373w();

    /* JADX INFO: renamed from: x */
    public abstract int mo13374x();

    /* JADX INFO: renamed from: y */
    public abstract long mo13375y();

    /* JADX INFO: renamed from: z */
    public abstract String mo13376z();

    public CodedInputStream() {
        this.f11829b = f11827f;
        this.f11830c = Integer.MAX_VALUE;
        this.f11832e = false;
    }
}
