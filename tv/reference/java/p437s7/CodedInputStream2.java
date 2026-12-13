package p437s7;

import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: s7.e, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedInputStream2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f20263a;

    /* JADX INFO: renamed from: b */
    public final boolean f20264b;

    /* JADX INFO: renamed from: c */
    public int f20265c;

    /* JADX INFO: renamed from: d */
    public int f20266d;

    /* JADX INFO: renamed from: e */
    public int f20267e;

    /* JADX INFO: renamed from: f */
    public final InputStream f20268f;

    /* JADX INFO: renamed from: g */
    public int f20269g;

    /* JADX INFO: renamed from: h */
    public boolean f20270h;

    /* JADX INFO: renamed from: i */
    public int f20271i;

    /* JADX INFO: renamed from: j */
    public int f20272j;

    /* JADX INFO: renamed from: k */
    public int f20273k;

    /* JADX INFO: renamed from: l */
    public int f20274l;

    /* JADX INFO: renamed from: m */
    public int f20275m;

    public CodedInputStream2(InputStream inputStream) {
        this.f20270h = false;
        this.f20272j = Integer.MAX_VALUE;
        this.f20274l = 64;
        this.f20275m = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f20263a = new byte[4096];
        this.f20265c = 0;
        this.f20267e = 0;
        this.f20271i = 0;
        this.f20268f = inputStream;
        this.f20264b = false;
    }

    /* JADX INFO: renamed from: B */
    public static int m23961B(int i9, InputStream inputStream) throws IOException {
        if ((i9 & 128) == 0) {
            return i9;
        }
        int i10 = i9 & 127;
        int i11 = 7;
        while (i11 < 32) {
            int i12 = inputStream.read();
            if (i12 == -1) {
                throw InvalidProtocolBufferException2.m24160k();
            }
            i10 |= (i12 & 127) << i11;
            if ((i12 & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        while (i11 < 64) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException2.m24160k();
            }
            if ((i13 & 128) == 0) {
                return i10;
            }
            i11 += 7;
        }
        throw InvalidProtocolBufferException2.m24156f();
    }

    /* JADX INFO: renamed from: b */
    public static int m23962b(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m23963c(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream2 m23964g(InputStream inputStream) {
        return new CodedInputStream2(inputStream);
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStream2 m23965h(LiteralByteString literalByteString) {
        CodedInputStream2 codedInputStream2 = new CodedInputStream2(literalByteString);
        try {
            codedInputStream2.m23990j(literalByteString.size());
            return codedInputStream2;
        } catch (InvalidProtocolBufferException2 e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    /* JADX INFO: renamed from: A */
    public int m23966A() {
        int i9;
        int i10 = this.f20267e;
        int i11 = this.f20265c;
        if (i11 != i10) {
            byte[] bArr = this.f20263a;
            int i12 = i10 + 1;
            byte b9 = bArr[i10];
            if (b9 >= 0) {
                this.f20267e = i12;
                return b9;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b9;
                long j9 = i14;
                if (j9 < 0) {
                    i9 = (int) ((-128) ^ j9);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    long j10 = i16;
                    if (j10 >= 0) {
                        i9 = (int) (16256 ^ j10);
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        long j11 = i18;
                        if (j11 < 0) {
                            i9 = (int) ((-2080896) ^ j11);
                        } else {
                            i15 = i10 + 5;
                            byte b10 = bArr[i17];
                            int i19 = (int) (((long) (i18 ^ (b10 << 28))) ^ 266354560);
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
                this.f20267e = i13;
                return i9;
            }
        }
        return (int) m23968D();
    }

    /* JADX INFO: renamed from: C */
    public long m23967C() {
        long j9;
        long j10;
        long j11;
        int i9 = this.f20267e;
        int i10 = this.f20265c;
        if (i10 != i9) {
            byte[] bArr = this.f20263a;
            int i11 = i9 + 1;
            byte b9 = bArr[i9];
            if (b9 >= 0) {
                this.f20267e = i11;
                return b9;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                long j12 = (bArr[i11] << 7) ^ b9;
                if (j12 >= 0) {
                    int i13 = i9 + 3;
                    long j13 = j12 ^ ((long) (bArr[i12] << 14));
                    if (j13 >= 0) {
                        j11 = 16256;
                    } else {
                        i12 = i9 + 4;
                        j12 = j13 ^ ((long) (bArr[i13] << 21));
                        if (j12 < 0) {
                            j10 = -2080896;
                        } else {
                            i13 = i9 + 5;
                            j13 = j12 ^ (((long) bArr[i12]) << 28);
                            if (j13 >= 0) {
                                j11 = 266354560;
                            } else {
                                i12 = i9 + 6;
                                j12 = j13 ^ (((long) bArr[i13]) << 35);
                                if (j12 >= 0) {
                                    i13 = i9 + 7;
                                    j13 = j12 ^ (((long) bArr[i12]) << 42);
                                    if (j13 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i12 = i9 + 8;
                                        j12 = j13 ^ (((long) bArr[i13]) << 49);
                                        if (j12 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            i13 = i9 + 9;
                                            long j14 = (j12 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                            if (j14 < 0) {
                                                i12 = i9 + 10;
                                                if (bArr[i13] >= 0) {
                                                    j9 = j14;
                                                }
                                            } else {
                                                j9 = j14;
                                                i12 = i13;
                                            }
                                        }
                                    }
                                    this.f20267e = i12;
                                    return j9;
                                }
                                j10 = -34093383808L;
                            }
                        }
                    }
                    j9 = j13 ^ j11;
                    i12 = i13;
                    this.f20267e = i12;
                    return j9;
                }
                j10 = -128;
                j9 = j12 ^ j10;
                this.f20267e = i12;
                return j9;
            }
        }
        return m23968D();
    }

    /* JADX INFO: renamed from: D */
    public long m23968D() throws InvalidProtocolBufferException2 {
        long j9 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            byte bM24003w = m24003w();
            j9 |= ((long) (bM24003w & 127)) << i9;
            if ((bM24003w & 128) == 0) {
                return j9;
            }
        }
        throw InvalidProtocolBufferException2.m24156f();
    }

    /* JADX INFO: renamed from: E */
    public int m23969E() {
        return m24005y();
    }

    /* JADX INFO: renamed from: F */
    public long m23970F() {
        return m24006z();
    }

    /* JADX INFO: renamed from: G */
    public int m23971G() {
        return m23962b(m23966A());
    }

    /* JADX INFO: renamed from: H */
    public long m23972H() {
        return m23963c(m23967C());
    }

    /* JADX INFO: renamed from: I */
    public String m23973I() {
        int iM23966A = m23966A();
        int i9 = this.f20265c;
        int i10 = this.f20267e;
        if (iM23966A > i9 - i10 || iM23966A <= 0) {
            return iM23966A == 0 ? "" : new String(m24004x(iM23966A), "UTF-8");
        }
        String str = new String(this.f20263a, i10, iM23966A, "UTF-8");
        this.f20267e += iM23966A;
        return str;
    }

    /* JADX INFO: renamed from: J */
    public String m23974J() throws InvalidProtocolBufferException2 {
        byte[] bArrM24004x;
        int iM23966A = m23966A();
        int i9 = this.f20267e;
        if (iM23966A <= this.f20265c - i9 && iM23966A > 0) {
            bArrM24004x = this.f20263a;
            this.f20267e = i9 + iM23966A;
        } else {
            if (iM23966A == 0) {
                return "";
            }
            bArrM24004x = m24004x(iM23966A);
            i9 = 0;
        }
        if (Utf84.m24237f(bArrM24004x, i9, i9 + iM23966A)) {
            return new String(bArrM24004x, i9, iM23966A, "UTF-8");
        }
        throw InvalidProtocolBufferException2.m24154d();
    }

    /* JADX INFO: renamed from: K */
    public int m23975K() throws InvalidProtocolBufferException2 {
        if (m23988f()) {
            this.f20269g = 0;
            return 0;
        }
        int iM23966A = m23966A();
        this.f20269g = iM23966A;
        if (WireFormat2.m24241a(iM23966A) != 0) {
            return this.f20269g;
        }
        throw InvalidProtocolBufferException2.m24153c();
    }

    /* JADX INFO: renamed from: L */
    public int m23976L() {
        return m23966A();
    }

    /* JADX INFO: renamed from: M */
    public long m23977M() {
        return m23967C();
    }

    /* JADX INFO: renamed from: N */
    public final void m23978N() {
        int i9 = this.f20265c + this.f20266d;
        this.f20265c = i9;
        int i10 = this.f20271i + i9;
        int i11 = this.f20272j;
        if (i10 <= i11) {
            this.f20266d = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f20266d = i12;
        this.f20265c = i9 - i12;
    }

    /* JADX INFO: renamed from: O */
    public final void m23979O(int i9) throws InvalidProtocolBufferException2 {
        if (!m23984T(i9)) {
            throw InvalidProtocolBufferException2.m24160k();
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m23980P(int i9, CodedOutputStream2 codedOutputStream2) throws InvalidProtocolBufferException2 {
        int iM24242b = WireFormat2.m24242b(i9);
        if (iM24242b == 0) {
            long jM24000t = m24000t();
            codedOutputStream2.m24073o0(i9);
            codedOutputStream2.m24084z0(jM24000t);
            return true;
        }
        if (iM24242b == 1) {
            long jM24006z = m24006z();
            codedOutputStream2.m24073o0(i9);
            codedOutputStream2.m24054V(jM24006z);
            return true;
        }
        if (iM24242b == 2) {
            ByteString4 byteString4M23992l = m23992l();
            codedOutputStream2.m24073o0(i9);
            codedOutputStream2.m24048P(byteString4M23992l);
            return true;
        }
        if (iM24242b == 3) {
            codedOutputStream2.m24073o0(i9);
            m23981Q(codedOutputStream2);
            int iM24243c = WireFormat2.m24243c(WireFormat2.m24241a(i9), 4);
            m23985a(iM24243c);
            codedOutputStream2.m24073o0(iM24243c);
            return true;
        }
        if (iM24242b == 4) {
            return false;
        }
        if (iM24242b != 5) {
            throw InvalidProtocolBufferException2.m24155e();
        }
        int iM24005y = m24005y();
        codedOutputStream2.m24073o0(i9);
        codedOutputStream2.m24053U(iM24005y);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m23981Q(CodedOutputStream2 codedOutputStream2) throws InvalidProtocolBufferException2 {
        int iM23975K;
        do {
            iM23975K = m23975K();
            if (iM23975K == 0) {
                return;
            }
        } while (m23980P(iM23975K, codedOutputStream2));
    }

    /* JADX INFO: renamed from: R */
    public void m23982R(int i9) throws InvalidProtocolBufferException2 {
        int i10 = this.f20265c;
        int i11 = this.f20267e;
        if (i9 > i10 - i11 || i9 < 0) {
            m23983S(i9);
        } else {
            this.f20267e = i11 + i9;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m23983S(int i9) throws InvalidProtocolBufferException2 {
        if (i9 < 0) {
            throw InvalidProtocolBufferException2.m24157g();
        }
        int i10 = this.f20271i;
        int i11 = this.f20267e;
        int i12 = i10 + i11 + i9;
        int i13 = this.f20272j;
        if (i12 > i13) {
            m23982R((i13 - i10) - i11);
            throw InvalidProtocolBufferException2.m24160k();
        }
        int i14 = this.f20265c;
        int i15 = i14 - i11;
        this.f20267e = i14;
        m23979O(1);
        while (true) {
            int i16 = i9 - i15;
            int i17 = this.f20265c;
            if (i16 <= i17) {
                this.f20267e = i16;
                return;
            } else {
                i15 += i17;
                this.f20267e = i17;
                m23979O(1);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m23984T(int i9) throws IOException {
        int i10 = this.f20267e;
        int i11 = i10 + i9;
        int i12 = this.f20265c;
        if (i11 <= i12) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i9);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        if (this.f20271i + i10 + i9 <= this.f20272j && this.f20268f != null) {
            if (i10 > 0) {
                if (i12 > i10) {
                    byte[] bArr = this.f20263a;
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f20271i += i10;
                this.f20265c -= i10;
                this.f20267e = 0;
            }
            InputStream inputStream = this.f20268f;
            byte[] bArr2 = this.f20263a;
            int i13 = this.f20265c;
            int i14 = inputStream.read(bArr2, i13, bArr2.length - i13);
            if (i14 == 0 || i14 < -1 || i14 > this.f20263a.length) {
                StringBuilder sb2 = new StringBuilder(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
                sb2.append("InputStream#read(byte[]) returned invalid result: ");
                sb2.append(i14);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (i14 > 0) {
                this.f20265c += i14;
                if ((this.f20271i + i9) - this.f20275m > 0) {
                    throw InvalidProtocolBufferException2.m24159j();
                }
                m23978N();
                if (this.f20265c >= i9) {
                    return true;
                }
                return m23984T(i9);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m23985a(int i9) throws InvalidProtocolBufferException2 {
        if (this.f20269g != i9) {
            throw InvalidProtocolBufferException2.m24152b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m23986d(int i9) throws InvalidProtocolBufferException2 {
        if (this.f20265c - this.f20267e < i9) {
            m23979O(i9);
        }
    }

    /* JADX INFO: renamed from: e */
    public int m23987e() {
        int i9 = this.f20272j;
        if (i9 == Integer.MAX_VALUE) {
            return -1;
        }
        return i9 - (this.f20271i + this.f20267e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m23988f() {
        return this.f20267e == this.f20265c && !m23984T(1);
    }

    /* JADX INFO: renamed from: i */
    public void m23989i(int i9) {
        this.f20272j = i9;
        m23978N();
    }

    /* JADX INFO: renamed from: j */
    public int m23990j(int i9) throws InvalidProtocolBufferException2 {
        if (i9 < 0) {
            throw InvalidProtocolBufferException2.m24157g();
        }
        int i10 = i9 + this.f20271i + this.f20267e;
        int i11 = this.f20272j;
        if (i10 > i11) {
            throw InvalidProtocolBufferException2.m24160k();
        }
        this.f20272j = i10;
        m23978N();
        return i11;
    }

    /* JADX INFO: renamed from: k */
    public boolean m23991k() {
        return m23967C() != 0;
    }

    /* JADX INFO: renamed from: l */
    public ByteString4 m23992l() {
        int iM23966A = m23966A();
        int i9 = this.f20265c;
        int i10 = this.f20267e;
        if (iM23966A > i9 - i10 || iM23966A <= 0) {
            return iM23966A == 0 ? ByteString4.f20256e : new LiteralByteString(m24004x(iM23966A));
        }
        ByteString4 boundedByteString = (this.f20264b && this.f20270h) ? new BoundedByteString(this.f20263a, this.f20267e, iM23966A) : ByteString4.m23939e(this.f20263a, i10, iM23966A);
        this.f20267e += iM23966A;
        return boundedByteString;
    }

    /* JADX INFO: renamed from: m */
    public double m23993m() {
        return Double.longBitsToDouble(m24006z());
    }

    /* JADX INFO: renamed from: n */
    public int m23994n() {
        return m23966A();
    }

    /* JADX INFO: renamed from: o */
    public int m23995o() {
        return m24005y();
    }

    /* JADX INFO: renamed from: p */
    public long m23996p() {
        return m24006z();
    }

    /* JADX INFO: renamed from: q */
    public float m23997q() {
        return Float.intBitsToFloat(m24005y());
    }

    /* JADX INFO: renamed from: r */
    public void m23998r(int i9, MessageLite2.a aVar, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int i10 = this.f20273k;
        if (i10 >= this.f20274l) {
            throw InvalidProtocolBufferException2.m24158h();
        }
        this.f20273k = i10 + 1;
        aVar.mo20092h(this, extensionRegistryLite2);
        m23985a(WireFormat2.m24243c(i9, 4));
        this.f20273k--;
    }

    /* JADX INFO: renamed from: s */
    public int m23999s() {
        return m23966A();
    }

    /* JADX INFO: renamed from: t */
    public long m24000t() {
        return m23967C();
    }

    /* JADX INFO: renamed from: u */
    public <T extends MessageLite2> T m24001u(Parser9<T> parser9, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int iM23966A = m23966A();
        if (this.f20273k >= this.f20274l) {
            throw InvalidProtocolBufferException2.m24158h();
        }
        int iM23990j = m23990j(iM23966A);
        this.f20273k++;
        T tMo20071b = parser9.mo20071b(this, extensionRegistryLite2);
        m23985a(0);
        this.f20273k--;
        m23989i(iM23990j);
        return tMo20071b;
    }

    /* JADX INFO: renamed from: v */
    public void m24002v(MessageLite2.a aVar, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int iM23966A = m23966A();
        if (this.f20273k >= this.f20274l) {
            throw InvalidProtocolBufferException2.m24158h();
        }
        int iM23990j = m23990j(iM23966A);
        this.f20273k++;
        aVar.mo20092h(this, extensionRegistryLite2);
        m23985a(0);
        this.f20273k--;
        m23989i(iM23990j);
    }

    /* JADX INFO: renamed from: w */
    public byte m24003w() throws InvalidProtocolBufferException2 {
        if (this.f20267e == this.f20265c) {
            m23979O(1);
        }
        byte[] bArr = this.f20263a;
        int i9 = this.f20267e;
        this.f20267e = i9 + 1;
        return bArr[i9];
    }

    /* JADX INFO: renamed from: x */
    public final byte[] m24004x(int i9) throws InvalidProtocolBufferException2 {
        if (i9 <= 0) {
            if (i9 == 0) {
                return Internal3.f20311a;
            }
            throw InvalidProtocolBufferException2.m24157g();
        }
        int i10 = this.f20271i;
        int i11 = this.f20267e;
        int i12 = i10 + i11 + i9;
        int i13 = this.f20272j;
        if (i12 > i13) {
            m23982R((i13 - i10) - i11);
            throw InvalidProtocolBufferException2.m24160k();
        }
        if (i9 < 4096) {
            byte[] bArr = new byte[i9];
            int i14 = this.f20265c - i11;
            System.arraycopy(this.f20263a, i11, bArr, 0, i14);
            this.f20267e = this.f20265c;
            int i15 = i9 - i14;
            m23986d(i15);
            System.arraycopy(this.f20263a, 0, bArr, i14, i15);
            this.f20267e = i15;
            return bArr;
        }
        int i16 = this.f20265c;
        this.f20271i = i10 + i16;
        this.f20267e = 0;
        this.f20265c = 0;
        int length = i16 - i11;
        int i17 = i9 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i17 > 0) {
            int iMin = Math.min(i17, 4096);
            byte[] bArr2 = new byte[iMin];
            int i18 = 0;
            while (i18 < iMin) {
                InputStream inputStream = this.f20268f;
                int i19 = inputStream == null ? -1 : inputStream.read(bArr2, i18, iMin - i18);
                if (i19 == -1) {
                    throw InvalidProtocolBufferException2.m24160k();
                }
                this.f20271i += i19;
                i18 += i19;
            }
            i17 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i9];
        System.arraycopy(this.f20263a, i11, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: y */
    public int m24005y() throws InvalidProtocolBufferException2 {
        int i9 = this.f20267e;
        if (this.f20265c - i9 < 4) {
            m23979O(4);
            i9 = this.f20267e;
        }
        byte[] bArr = this.f20263a;
        this.f20267e = i9 + 4;
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: z */
    public long m24006z() throws InvalidProtocolBufferException2 {
        int i9 = this.f20267e;
        if (this.f20265c - i9 < 8) {
            m23979O(8);
            i9 = this.f20267e;
        }
        byte[] bArr = this.f20263a;
        this.f20267e = i9 + 8;
        return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
    }

    public CodedInputStream2(LiteralByteString literalByteString) {
        this.f20270h = false;
        this.f20272j = Integer.MAX_VALUE;
        this.f20274l = 64;
        this.f20275m = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f20263a = literalByteString.f20323i;
        int iMo23932E = literalByteString.mo23932E();
        this.f20267e = iMo23932E;
        this.f20265c = iMo23932E + literalByteString.size();
        this.f20271i = -this.f20267e;
        this.f20268f = null;
        this.f20264b = true;
    }
}
