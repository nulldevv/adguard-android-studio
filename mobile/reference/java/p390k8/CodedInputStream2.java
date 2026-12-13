package p390k8;

import androidx.core.location.LocationRequestCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: k8.e, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedInputStream2 {

    /* JADX INFO: renamed from: a */
    public final byte[] f36584a;

    /* JADX INFO: renamed from: b */
    public final boolean f36585b;

    /* JADX INFO: renamed from: c */
    public int f36586c;

    /* JADX INFO: renamed from: d */
    public int f36587d;

    /* JADX INFO: renamed from: e */
    public int f36588e;

    /* JADX INFO: renamed from: f */
    public final InputStream f36589f;

    /* JADX INFO: renamed from: g */
    public int f36590g;

    /* JADX INFO: renamed from: h */
    public boolean f36591h;

    /* JADX INFO: renamed from: i */
    public int f36592i;

    /* JADX INFO: renamed from: j */
    public int f36593j;

    /* JADX INFO: renamed from: k */
    public int f36594k;

    /* JADX INFO: renamed from: l */
    public int f36595l;

    /* JADX INFO: renamed from: m */
    public int f36596m;

    public CodedInputStream2(InputStream inputStream) {
        this.f36591h = false;
        this.f36593j = Integer.MAX_VALUE;
        this.f36595l = 64;
        this.f36596m = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f36584a = new byte[4096];
        this.f36586c = 0;
        this.f36588e = 0;
        this.f36592i = 0;
        this.f36589f = inputStream;
        this.f36585b = false;
    }

    /* JADX INFO: renamed from: B */
    public static int m33901B(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException2.m34100k();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException2.m34100k();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw InvalidProtocolBufferException2.m34096f();
    }

    /* JADX INFO: renamed from: b */
    public static int m33902b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m33903c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream2 m33904g(InputStream inputStream) {
        return new CodedInputStream2(inputStream);
    }

    /* JADX INFO: renamed from: h */
    public static CodedInputStream2 m33905h(LiteralByteString literalByteString) {
        CodedInputStream2 codedInputStream2 = new CodedInputStream2(literalByteString);
        try {
            codedInputStream2.m33930j(literalByteString.size());
            return codedInputStream2;
        } catch (InvalidProtocolBufferException2 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public int m33906A() {
        int i10;
        int i11 = this.f36588e;
        int i12 = this.f36586c;
        if (i12 != i11) {
            byte[] bArr = this.f36584a;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f36588e = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << 28))) ^ 266354560);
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
                this.f36588e = i14;
                return i10;
            }
        }
        return (int) m33908D();
    }

    /* JADX INFO: renamed from: C */
    public long m33907C() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f36588e;
        int i11 = this.f36586c;
        if (i11 != i10) {
            byte[] bArr = this.f36584a;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f36588e = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                long j13 = (bArr[i12] << 7) ^ b10;
                if (j13 >= 0) {
                    int i14 = i10 + 3;
                    long j14 = j13 ^ ((long) (bArr[i13] << 14));
                    if (j14 >= 0) {
                        j12 = 16256;
                    } else {
                        i13 = i10 + 4;
                        j13 = j14 ^ ((long) (bArr[i14] << 21));
                        if (j13 < 0) {
                            j11 = -2080896;
                        } else {
                            i14 = i10 + 5;
                            j14 = j13 ^ (((long) bArr[i13]) << 28);
                            if (j14 >= 0) {
                                j12 = 266354560;
                            } else {
                                i13 = i10 + 6;
                                j13 = j14 ^ (((long) bArr[i14]) << 35);
                                if (j13 >= 0) {
                                    i14 = i10 + 7;
                                    j14 = j13 ^ (((long) bArr[i13]) << 42);
                                    if (j14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j13 = j14 ^ (((long) bArr[i14]) << 49);
                                        if (j13 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            i14 = i10 + 9;
                                            long j15 = (j13 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                i13 = i10 + 10;
                                                if (bArr[i14] >= 0) {
                                                    j10 = j15;
                                                }
                                            } else {
                                                j10 = j15;
                                                i13 = i14;
                                            }
                                        }
                                    }
                                    this.f36588e = i13;
                                    return j10;
                                }
                                j11 = -34093383808L;
                            }
                        }
                    }
                    j10 = j14 ^ j12;
                    i13 = i14;
                    this.f36588e = i13;
                    return j10;
                }
                j11 = -128;
                j10 = j13 ^ j11;
                this.f36588e = i13;
                return j10;
            }
        }
        return m33908D();
    }

    /* JADX INFO: renamed from: D */
    public long m33908D() throws InvalidProtocolBufferException2 {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bM33943w = m33943w();
            j10 |= ((long) (bM33943w & 127)) << i10;
            if ((bM33943w & 128) == 0) {
                return j10;
            }
        }
        throw InvalidProtocolBufferException2.m34096f();
    }

    /* JADX INFO: renamed from: E */
    public int m33909E() {
        return m33945y();
    }

    /* JADX INFO: renamed from: F */
    public long m33910F() {
        return m33946z();
    }

    /* JADX INFO: renamed from: G */
    public int m33911G() {
        return m33902b(m33906A());
    }

    /* JADX INFO: renamed from: H */
    public long m33912H() {
        return m33903c(m33907C());
    }

    /* JADX INFO: renamed from: I */
    public String m33913I() {
        int iM33906A = m33906A();
        int i10 = this.f36586c;
        int i11 = this.f36588e;
        if (iM33906A > i10 - i11 || iM33906A <= 0) {
            return iM33906A == 0 ? "" : new String(m33944x(iM33906A), "UTF-8");
        }
        String str = new String(this.f36584a, i11, iM33906A, "UTF-8");
        this.f36588e += iM33906A;
        return str;
    }

    /* JADX INFO: renamed from: J */
    public String m33914J() throws InvalidProtocolBufferException2 {
        byte[] bArrM33944x;
        int iM33906A = m33906A();
        int i10 = this.f36588e;
        if (iM33906A <= this.f36586c - i10 && iM33906A > 0) {
            bArrM33944x = this.f36584a;
            this.f36588e = i10 + iM33906A;
        } else {
            if (iM33906A == 0) {
                return "";
            }
            bArrM33944x = m33944x(iM33906A);
            i10 = 0;
        }
        if (Utf84.m34177f(bArrM33944x, i10, i10 + iM33906A)) {
            return new String(bArrM33944x, i10, iM33906A, "UTF-8");
        }
        throw InvalidProtocolBufferException2.m34094d();
    }

    /* JADX INFO: renamed from: K */
    public int m33915K() throws InvalidProtocolBufferException2 {
        if (m33928f()) {
            this.f36590g = 0;
            return 0;
        }
        int iM33906A = m33906A();
        this.f36590g = iM33906A;
        if (WireFormat2.m34181a(iM33906A) != 0) {
            return this.f36590g;
        }
        throw InvalidProtocolBufferException2.m34093c();
    }

    /* JADX INFO: renamed from: L */
    public int m33916L() {
        return m33906A();
    }

    /* JADX INFO: renamed from: M */
    public long m33917M() {
        return m33907C();
    }

    /* JADX INFO: renamed from: N */
    public final void m33918N() {
        int i10 = this.f36586c + this.f36587d;
        this.f36586c = i10;
        int i11 = this.f36592i + i10;
        int i12 = this.f36593j;
        if (i11 <= i12) {
            this.f36587d = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f36587d = i13;
        this.f36586c = i10 - i13;
    }

    /* JADX INFO: renamed from: O */
    public final void m33919O(int i10) throws InvalidProtocolBufferException2 {
        if (!m33924T(i10)) {
            throw InvalidProtocolBufferException2.m34100k();
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m33920P(int i10, CodedOutputStream2 codedOutputStream2) throws InvalidProtocolBufferException2 {
        int iM34182b = WireFormat2.m34182b(i10);
        if (iM34182b == 0) {
            long jM33940t = m33940t();
            codedOutputStream2.m34013o0(i10);
            codedOutputStream2.m34024z0(jM33940t);
            return true;
        }
        if (iM34182b == 1) {
            long jM33946z = m33946z();
            codedOutputStream2.m34013o0(i10);
            codedOutputStream2.m33994V(jM33946z);
            return true;
        }
        if (iM34182b == 2) {
            ByteString4 byteString4M33932l = m33932l();
            codedOutputStream2.m34013o0(i10);
            codedOutputStream2.m33988P(byteString4M33932l);
            return true;
        }
        if (iM34182b == 3) {
            codedOutputStream2.m34013o0(i10);
            m33921Q(codedOutputStream2);
            int iM34183c = WireFormat2.m34183c(WireFormat2.m34181a(i10), 4);
            m33925a(iM34183c);
            codedOutputStream2.m34013o0(iM34183c);
            return true;
        }
        if (iM34182b == 4) {
            return false;
        }
        if (iM34182b != 5) {
            throw InvalidProtocolBufferException2.m34095e();
        }
        int iM33945y = m33945y();
        codedOutputStream2.m34013o0(i10);
        codedOutputStream2.m33993U(iM33945y);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m33921Q(CodedOutputStream2 codedOutputStream2) throws InvalidProtocolBufferException2 {
        int iM33915K;
        do {
            iM33915K = m33915K();
            if (iM33915K == 0) {
                return;
            }
        } while (m33920P(iM33915K, codedOutputStream2));
    }

    /* JADX INFO: renamed from: R */
    public void m33922R(int i10) throws InvalidProtocolBufferException2 {
        int i11 = this.f36586c;
        int i12 = this.f36588e;
        if (i10 > i11 - i12 || i10 < 0) {
            m33923S(i10);
        } else {
            this.f36588e = i12 + i10;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m33923S(int i10) throws InvalidProtocolBufferException2 {
        if (i10 < 0) {
            throw InvalidProtocolBufferException2.m34097g();
        }
        int i11 = this.f36592i;
        int i12 = this.f36588e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f36593j;
        if (i13 > i14) {
            m33922R((i14 - i11) - i12);
            throw InvalidProtocolBufferException2.m34100k();
        }
        int i15 = this.f36586c;
        int i16 = i15 - i12;
        this.f36588e = i15;
        m33919O(1);
        while (true) {
            int i17 = i10 - i16;
            int i18 = this.f36586c;
            if (i17 <= i18) {
                this.f36588e = i17;
                return;
            } else {
                i16 += i18;
                this.f36588e = i18;
                m33919O(1);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m33924T(int i10) throws IOException {
        int i11 = this.f36588e;
        int i12 = i11 + i10;
        int i13 = this.f36586c;
        if (i12 <= i13) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i10);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        if (this.f36592i + i11 + i10 <= this.f36593j && this.f36589f != null) {
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f36584a;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f36592i += i11;
                this.f36586c -= i11;
                this.f36588e = 0;
            }
            InputStream inputStream = this.f36589f;
            byte[] bArr2 = this.f36584a;
            int i14 = this.f36586c;
            int i15 = inputStream.read(bArr2, i14, bArr2.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > this.f36584a.length) {
                StringBuilder sb2 = new StringBuilder(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
                sb2.append("InputStream#read(byte[]) returned invalid result: ");
                sb2.append(i15);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (i15 > 0) {
                this.f36586c += i15;
                if ((this.f36592i + i10) - this.f36596m > 0) {
                    throw InvalidProtocolBufferException2.m34099j();
                }
                m33918N();
                if (this.f36586c >= i10) {
                    return true;
                }
                return m33924T(i10);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m33925a(int i10) throws InvalidProtocolBufferException2 {
        if (this.f36590g != i10) {
            throw InvalidProtocolBufferException2.m34092b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m33926d(int i10) throws InvalidProtocolBufferException2 {
        if (this.f36586c - this.f36588e < i10) {
            m33919O(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public int m33927e() {
        int i10 = this.f36593j;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f36592i + this.f36588e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m33928f() {
        return this.f36588e == this.f36586c && !m33924T(1);
    }

    /* JADX INFO: renamed from: i */
    public void m33929i(int i10) {
        this.f36593j = i10;
        m33918N();
    }

    /* JADX INFO: renamed from: j */
    public int m33930j(int i10) throws InvalidProtocolBufferException2 {
        if (i10 < 0) {
            throw InvalidProtocolBufferException2.m34097g();
        }
        int i11 = i10 + this.f36592i + this.f36588e;
        int i12 = this.f36593j;
        if (i11 > i12) {
            throw InvalidProtocolBufferException2.m34100k();
        }
        this.f36593j = i11;
        m33918N();
        return i12;
    }

    /* JADX INFO: renamed from: k */
    public boolean m33931k() {
        return m33907C() != 0;
    }

    /* JADX INFO: renamed from: l */
    public ByteString4 m33932l() {
        int iM33906A = m33906A();
        int i10 = this.f36586c;
        int i11 = this.f36588e;
        if (iM33906A > i10 - i11 || iM33906A <= 0) {
            return iM33906A == 0 ? ByteString4.f36577e : new LiteralByteString(m33944x(iM33906A));
        }
        ByteString4 boundedByteString = (this.f36585b && this.f36591h) ? new BoundedByteString(this.f36584a, this.f36588e, iM33906A) : ByteString4.m33879e(this.f36584a, i11, iM33906A);
        this.f36588e += iM33906A;
        return boundedByteString;
    }

    /* JADX INFO: renamed from: m */
    public double m33933m() {
        return Double.longBitsToDouble(m33946z());
    }

    /* JADX INFO: renamed from: n */
    public int m33934n() {
        return m33906A();
    }

    /* JADX INFO: renamed from: o */
    public int m33935o() {
        return m33945y();
    }

    /* JADX INFO: renamed from: p */
    public long m33936p() {
        return m33946z();
    }

    /* JADX INFO: renamed from: q */
    public float m33937q() {
        return Float.intBitsToFloat(m33945y());
    }

    /* JADX INFO: renamed from: r */
    public void m33938r(int i10, MessageLite2.a aVar, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int i11 = this.f36594k;
        if (i11 >= this.f36595l) {
            throw InvalidProtocolBufferException2.m34098h();
        }
        this.f36594k = i11 + 1;
        aVar.mo26479h(this, extensionRegistryLite2);
        m33925a(WireFormat2.m34183c(i10, 4));
        this.f36594k--;
    }

    /* JADX INFO: renamed from: s */
    public int m33939s() {
        return m33906A();
    }

    /* JADX INFO: renamed from: t */
    public long m33940t() {
        return m33907C();
    }

    /* JADX INFO: renamed from: u */
    public <T extends MessageLite2> T m33941u(InterfaceC9292s<T> interfaceC9292s, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int iM33906A = m33906A();
        if (this.f36594k >= this.f36595l) {
            throw InvalidProtocolBufferException2.m34098h();
        }
        int iM33930j = m33930j(iM33906A);
        this.f36594k++;
        T tMo26458d = interfaceC9292s.mo26458d(this, extensionRegistryLite2);
        m33925a(0);
        this.f36594k--;
        m33929i(iM33930j);
        return tMo26458d;
    }

    /* JADX INFO: renamed from: v */
    public void m33942v(MessageLite2.a aVar, ExtensionRegistryLite2 extensionRegistryLite2) throws InvalidProtocolBufferException2 {
        int iM33906A = m33906A();
        if (this.f36594k >= this.f36595l) {
            throw InvalidProtocolBufferException2.m34098h();
        }
        int iM33930j = m33930j(iM33906A);
        this.f36594k++;
        aVar.mo26479h(this, extensionRegistryLite2);
        m33925a(0);
        this.f36594k--;
        m33929i(iM33930j);
    }

    /* JADX INFO: renamed from: w */
    public byte m33943w() throws InvalidProtocolBufferException2 {
        if (this.f36588e == this.f36586c) {
            m33919O(1);
        }
        byte[] bArr = this.f36584a;
        int i10 = this.f36588e;
        this.f36588e = i10 + 1;
        return bArr[i10];
    }

    /* JADX INFO: renamed from: x */
    public final byte[] m33944x(int i10) throws InvalidProtocolBufferException2 {
        if (i10 <= 0) {
            if (i10 == 0) {
                return Internal3.f36632a;
            }
            throw InvalidProtocolBufferException2.m34097g();
        }
        int i11 = this.f36592i;
        int i12 = this.f36588e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f36593j;
        if (i13 > i14) {
            m33922R((i14 - i11) - i12);
            throw InvalidProtocolBufferException2.m34100k();
        }
        if (i10 < 4096) {
            byte[] bArr = new byte[i10];
            int i15 = this.f36586c - i12;
            System.arraycopy(this.f36584a, i12, bArr, 0, i15);
            this.f36588e = this.f36586c;
            int i16 = i10 - i15;
            m33926d(i16);
            System.arraycopy(this.f36584a, 0, bArr, i15, i16);
            this.f36588e = i16;
            return bArr;
        }
        int i17 = this.f36586c;
        this.f36592i = i11 + i17;
        this.f36588e = 0;
        this.f36586c = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr2 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f36589f;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr2, i19, iMin - i19);
                if (i20 == -1) {
                    throw InvalidProtocolBufferException2.m34100k();
                }
                this.f36592i += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(this.f36584a, i12, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: y */
    public int m33945y() throws InvalidProtocolBufferException2 {
        int i10 = this.f36588e;
        if (this.f36586c - i10 < 4) {
            m33919O(4);
            i10 = this.f36588e;
        }
        byte[] bArr = this.f36584a;
        this.f36588e = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: z */
    public long m33946z() throws InvalidProtocolBufferException2 {
        int i10 = this.f36588e;
        if (this.f36586c - i10 < 8) {
            m33919O(8);
            i10 = this.f36588e;
        }
        byte[] bArr = this.f36584a;
        this.f36588e = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public CodedInputStream2(LiteralByteString literalByteString) {
        this.f36591h = false;
        this.f36593j = Integer.MAX_VALUE;
        this.f36595l = 64;
        this.f36596m = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f36584a = literalByteString.f36644i;
        int iMo33872E = literalByteString.mo33872E();
        this.f36588e = iMo33872E;
        this.f36586c = iMo33872E + literalByteString.size();
        this.f36592i = -this.f36588e;
        this.f36589f = null;
        this.f36585b = true;
    }
}
