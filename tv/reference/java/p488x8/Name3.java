package p488x8;

import ch.qos.logback.core.CoreConstants;
import java.io.PrintStream;
import java.io.Serializable;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: x8.j0, reason: use source file name */
/* JADX INFO: compiled from: Name.java */
/* JADX INFO: loaded from: classes3.dex */
public class Name3 implements Comparable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final byte[] f21609k = {0};

    /* JADX INFO: renamed from: l */
    public static final byte[] f21610l = {1, 42};

    /* JADX INFO: renamed from: m */
    public static final Name3 f21611m;

    /* JADX INFO: renamed from: n */
    public static final Name3 f21612n;

    /* JADX INFO: renamed from: o */
    public static final DecimalFormat f21613o;

    /* JADX INFO: renamed from: p */
    public static final byte[] f21614p;

    /* JADX INFO: renamed from: q */
    public static final Name3 f21615q;

    /* JADX INFO: renamed from: e */
    public byte[] f21616e;

    /* JADX INFO: renamed from: i */
    public long f21617i;

    /* JADX INFO: renamed from: j */
    public int f21618j;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f21613o = decimalFormat;
        f21614p = new byte[256];
        decimalFormat.setMinimumIntegerDigits(3);
        int i9 = 0;
        while (true) {
            byte[] bArr = f21614p;
            if (i9 >= bArr.length) {
                Name3 name3 = new Name3();
                f21611m = name3;
                name3.m25967f(f21609k, 0, 1);
                Name3 name4 = new Name3();
                f21612n = name4;
                name4.f21616e = new byte[0];
                Name3 name5 = new Name3();
                f21615q = name5;
                name5.m25967f(f21610l, 0, 1);
                return;
            }
            if (i9 < 65 || i9 > 90) {
                bArr[i9] = (byte) i9;
            } else {
                bArr[i9] = (byte) (i9 + 32);
            }
            i9++;
        }
    }

    public Name3() {
    }

    /* JADX INFO: renamed from: i */
    public static Name3 m25957i(Name3 name3, Name3 name4) {
        if (name3.m25972q()) {
            return name3;
        }
        Name3 name5 = new Name3();
        m25958j(name3, name5);
        name5.m25965d(name4.f21616e, name4.m25975t(0), name4.m25971p());
        return name5;
    }

    /* JADX INFO: renamed from: j */
    public static final void m25958j(Name3 name3, Name3 name4) {
        if (name3.m25975t(0) == 0) {
            name4.f21616e = name3.f21616e;
            name4.f21617i = name3.f21617i;
            return;
        }
        int iM25975t = name3.m25975t(0);
        int length = name3.f21616e.length - iM25975t;
        int iM25973r = name3.m25973r();
        byte[] bArr = new byte[length];
        name4.f21616e = bArr;
        System.arraycopy(name3.f21616e, iM25975t, bArr, 0, length);
        for (int i9 = 0; i9 < iM25973r && i9 < 7; i9++) {
            name4.m25977w(i9, name3.m25975t(i9) - iM25975t);
        }
        name4.m25976v(iM25973r);
    }

    /* JADX INFO: renamed from: l */
    public static Name3 m25959l(String str) {
        try {
            return m25960o(str, null);
        } catch (TextParseException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid name '");
            stringBuffer.append(str);
            stringBuffer.append("'");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: o */
    public static Name3 m25960o(String str, Name3 name3) {
        if (!str.equals("@") || name3 == null) {
            return str.equals(".") ? f21611m : new Name3(str, name3);
        }
        return name3;
    }

    /* JADX INFO: renamed from: u */
    public static TextParseException m25961u(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("'");
        stringBuffer.append(str);
        stringBuffer.append("': ");
        stringBuffer.append(str2);
        return new TextParseException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: A */
    public void m25962A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        if (z9) {
            m25963B(dNSOutput);
        } else {
            m25980z(dNSOutput, compression2);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m25963B(DNSOutput dNSOutput) {
        dNSOutput.m26055f(m25964C());
    }

    /* JADX INFO: renamed from: C */
    public byte[] m25964C() {
        int iM25973r = m25973r();
        if (iM25973r == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[this.f21616e.length - m25975t(0)];
        int iM25975t = m25975t(0);
        int i9 = 0;
        for (int i10 = 0; i10 < iM25973r; i10++) {
            byte b9 = this.f21616e[iM25975t];
            if (b9 > 63) {
                throw new IllegalStateException("invalid label");
            }
            iM25975t++;
            bArr[i9] = b9;
            i9++;
            int i11 = 0;
            while (i11 < b9) {
                bArr[i9] = f21614p[this.f21616e[iM25975t] & 255];
                i11++;
                i9++;
                iM25975t++;
            }
        }
        return bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Name3 name3 = (Name3) obj;
        if (this == name3) {
            return 0;
        }
        int iM25973r = m25973r();
        int iM25973r2 = name3.m25973r();
        int i9 = iM25973r > iM25973r2 ? iM25973r2 : iM25973r;
        for (int i10 = 1; i10 <= i9; i10++) {
            int iM25975t = m25975t(iM25973r - i10);
            int iM25975t2 = name3.m25975t(iM25973r2 - i10);
            byte b9 = this.f21616e[iM25975t];
            byte b10 = name3.f21616e[iM25975t2];
            for (int i11 = 0; i11 < b9 && i11 < b10; i11++) {
                byte[] bArr = f21614p;
                int i12 = bArr[this.f21616e[(i11 + iM25975t) + 1] & 255] - bArr[name3.f21616e[(i11 + iM25975t2) + 1] & 255];
                if (i12 != 0) {
                    return i12;
                }
            }
            if (b9 != b10) {
                return b9 - b10;
            }
        }
        return iM25973r - iM25973r2;
    }

    /* JADX INFO: renamed from: d */
    public final void m25965d(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = this.f21616e;
        int length = bArr2 == null ? 0 : bArr2.length - m25975t(0);
        int i11 = i9;
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = bArr[i11];
            if (i14 > 63) {
                throw new IllegalStateException("invalid label");
            }
            int i15 = i14 + 1;
            i11 += i15;
            i12 += i15;
        }
        int i16 = length + i12;
        if (i16 > 255) {
            throw new NameTooLongException();
        }
        int iM25971p = m25971p();
        int i17 = iM25971p + i10;
        if (i17 > 128) {
            throw new IllegalStateException("too many labels");
        }
        byte[] bArr3 = new byte[i16];
        if (length != 0) {
            System.arraycopy(this.f21616e, m25975t(0), bArr3, 0, length);
        }
        System.arraycopy(bArr, i9, bArr3, length, i12);
        this.f21616e = bArr3;
        for (int i18 = 0; i18 < i10; i18++) {
            m25977w(iM25971p + i18, length);
            length += bArr3[length] + 1;
        }
        m25976v(i17);
    }

    /* JADX INFO: renamed from: e */
    public final void m25966e(String str, byte[] bArr, int i9, int i10) throws TextParseException {
        try {
            m25965d(bArr, i9, i10);
        } catch (NameTooLongException unused) {
            throw m25961u(str, "Name too long");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof Name3)) {
            return false;
        }
        Name3 name3 = (Name3) obj;
        if (name3.f21618j == 0) {
            name3.hashCode();
        }
        if (this.f21618j == 0) {
            hashCode();
        }
        if (name3.f21618j == this.f21618j && name3.m25973r() == m25973r()) {
            return m25969k(name3.f21616e, name3.m25975t(0));
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m25967f(byte[] bArr, int i9, int i10) {
        try {
            m25965d(bArr, i9, i10);
        } catch (NameTooLongException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m25968g(byte[] bArr, int i9) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = i9 + 1;
        int i11 = bArr[i9];
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            int i13 = bArr[i12] & 255;
            if (i13 <= 32 || i13 >= 127) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append(f21613o.format(i13));
            } else if (i13 == 34 || i13 == 40 || i13 == 41 || i13 == 46 || i13 == 59 || i13 == 92 || i13 == 64 || i13 == 36) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append((char) i13);
            } else {
                stringBuffer.append((char) i13);
            }
        }
        return stringBuffer.toString();
    }

    public int hashCode() {
        int i9 = this.f21618j;
        if (i9 != 0) {
            return i9;
        }
        int i10 = 0;
        int iM25975t = m25975t(0);
        while (true) {
            byte[] bArr = this.f21616e;
            if (iM25975t >= bArr.length) {
                this.f21618j = i10;
                return i10;
            }
            i10 += (i10 << 3) + f21614p[bArr[iM25975t] & 255];
            iM25975t++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m25969k(byte[] bArr, int i9) {
        int iM25973r = m25973r();
        int iM25975t = m25975t(0);
        for (int i10 = 0; i10 < iM25973r; i10++) {
            byte b9 = this.f21616e[iM25975t];
            if (b9 != bArr[i9]) {
                return false;
            }
            iM25975t++;
            i9++;
            if (b9 > 63) {
                throw new IllegalStateException("invalid label");
            }
            int i11 = 0;
            while (i11 < b9) {
                byte[] bArr2 = f21614p;
                int i12 = iM25975t + 1;
                int i13 = i9 + 1;
                if (bArr2[this.f21616e[iM25975t] & 255] != bArr2[bArr[i9] & 255]) {
                    return false;
                }
                i11++;
                i9 = i13;
                iM25975t = i12;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public Name3 m25970m(DNAMERecord dNAMERecord) throws NameTooLongException {
        Name3 name3M26082o = dNAMERecord.m26082o();
        Name3 name3M26023J = dNAMERecord.m26023J();
        if (!m25978x(name3M26082o)) {
            return null;
        }
        int iM25973r = m25973r() - name3M26082o.m25973r();
        int iM25974s = m25974s() - name3M26082o.m25974s();
        int iM25975t = m25975t(0);
        int iM25973r2 = name3M26023J.m25973r();
        short sM25974s = name3M26023J.m25974s();
        int i9 = iM25974s + sM25974s;
        if (i9 > 255) {
            throw new NameTooLongException();
        }
        Name3 name3 = new Name3();
        int i10 = iM25973r + iM25973r2;
        name3.m25976v(i10);
        byte[] bArr = new byte[i9];
        name3.f21616e = bArr;
        System.arraycopy(this.f21616e, iM25975t, bArr, 0, iM25974s);
        System.arraycopy(name3M26023J.f21616e, 0, name3.f21616e, iM25974s, sM25974s);
        int i11 = 0;
        for (int i12 = 0; i12 < 7 && i12 < i10; i12++) {
            name3.m25977w(i12, i11);
            i11 += name3.f21616e[i11] + 1;
        }
        return name3;
    }

    /* JADX INFO: renamed from: p */
    public final int m25971p() {
        return (int) (this.f21617i & 255);
    }

    /* JADX INFO: renamed from: q */
    public boolean m25972q() {
        int iM25973r = m25973r();
        return iM25973r != 0 && this.f21616e[m25975t(iM25973r - 1)] == 0;
    }

    /* JADX INFO: renamed from: r */
    public int m25973r() {
        return m25971p();
    }

    /* JADX INFO: renamed from: s */
    public short m25974s() {
        if (m25971p() == 0) {
            return (short) 0;
        }
        return (short) (this.f21616e.length - m25975t(0));
    }

    /* JADX INFO: renamed from: t */
    public final int m25975t(int i9) {
        if (i9 == 0 && m25971p() == 0) {
            return 0;
        }
        if (i9 < 0 || i9 >= m25971p()) {
            throw new IllegalArgumentException("label out of range");
        }
        if (i9 < 7) {
            return ((int) (this.f21617i >>> ((7 - i9) * 8))) & 255;
        }
        int iM25975t = m25975t(6);
        for (int i10 = 6; i10 < i9; i10++) {
            iM25975t += this.f21616e[iM25975t] + 1;
        }
        return iM25975t;
    }

    public String toString() {
        return m25979y(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m25976v(int i9) {
        this.f21617i = (this.f21617i & (-256)) | ((long) i9);
    }

    /* JADX INFO: renamed from: w */
    public final void m25977w(int i9, int i10) {
        if (i9 >= 7) {
            return;
        }
        int i11 = (7 - i9) * 8;
        this.f21617i = (((long) i10) << i11) | (this.f21617i & (~(255 << i11)));
    }

    /* JADX INFO: renamed from: x */
    public boolean m25978x(Name3 name3) {
        int iM25973r = m25973r();
        int iM25973r2 = name3.m25973r();
        if (iM25973r2 > iM25973r) {
            return false;
        }
        return iM25973r2 == iM25973r ? equals(name3) : name3.m25969k(this.f21616e, m25975t(iM25973r - iM25973r2));
    }

    /* JADX INFO: renamed from: y */
    public String m25979y(boolean z9) {
        int iM25973r = m25973r();
        if (iM25973r == 0) {
            return "@";
        }
        if (iM25973r == 1 && this.f21616e[m25975t(0)] == 0) {
            return ".";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int iM25975t = m25975t(0);
        for (int i9 = 0; i9 < iM25973r; i9++) {
            byte b9 = this.f21616e[iM25975t];
            if (b9 > 63) {
                throw new IllegalStateException("invalid label");
            }
            if (b9 == 0) {
                if (!z9) {
                    stringBuffer.append(CoreConstants.DOT);
                    break;
                }
                break;
            }
            if (i9 > 0) {
                stringBuffer.append(CoreConstants.DOT);
            }
            stringBuffer.append(m25968g(this.f21616e, iM25975t));
            iM25975t += b9 + 1;
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: z */
    public void m25980z(DNSOutput dNSOutput, Compression2 compression2) {
        if (!m25972q()) {
            throw new IllegalArgumentException("toWire() called on non-absolute name");
        }
        int iM25973r = m25973r();
        int i9 = 0;
        while (i9 < iM25973r - 1) {
            Name3 name3 = i9 == 0 ? this : new Name3(this, i9);
            int iM26015b = compression2 != null ? compression2.m26015b(name3) : -1;
            if (iM26015b >= 0) {
                dNSOutput.m26058i(49152 | iM26015b);
                return;
            }
            if (compression2 != null) {
                compression2.m26014a(dNSOutput.m26051b(), name3);
            }
            int iM25975t = m25975t(i9);
            byte[] bArr = this.f21616e;
            dNSOutput.m26056g(bArr, iM25975t, bArr[iM25975t] + 1);
            i9++;
        }
        dNSOutput.m26061l(0);
    }

    public Name3(String str, Name3 name3) throws TextParseException {
        int i9;
        boolean z9;
        int i10;
        if (str.equals("")) {
            throw m25961u(str, "empty name");
        }
        if (str.equals("@")) {
            if (name3 == null) {
                m25958j(f21612n, this);
                return;
            } else {
                m25958j(name3, this);
                return;
            }
        }
        if (str.equals(".")) {
            m25958j(f21611m, this);
            return;
        }
        byte[] bArr = new byte[64];
        int i11 = 0;
        boolean z10 = false;
        int i12 = -1;
        int i13 = 1;
        int i14 = 0;
        for (int i15 = 0; i15 < str.length(); i15++) {
            byte bCharAt = (byte) str.charAt(i15);
            if (z10) {
                if (bCharAt >= 48 && bCharAt <= 57 && i11 < 3) {
                    i11++;
                    i14 = (i14 * 10) + (bCharAt - 48);
                    if (i14 > 255) {
                        throw m25961u(str, "bad escape");
                    }
                    if (i11 < 3) {
                        continue;
                    } else {
                        bCharAt = (byte) i14;
                    }
                } else if (i11 > 0 && i11 < 3) {
                    throw m25961u(str, "bad escape");
                }
                if (i13 > 63) {
                    throw m25961u(str, "label too long");
                }
                i10 = i13 + 1;
                bArr[i13] = bCharAt;
                i12 = i13;
                z10 = false;
                i13 = i10;
            } else if (bCharAt == 92) {
                i11 = 0;
                z10 = true;
                i14 = 0;
            } else if (bCharAt != 46) {
                i12 = i12 == -1 ? i15 : i12;
                if (i13 > 63) {
                    throw m25961u(str, "label too long");
                }
                i10 = i13 + 1;
                bArr[i13] = bCharAt;
                i13 = i10;
            } else {
                if (i12 == -1) {
                    throw m25961u(str, "invalid empty label");
                }
                bArr[0] = (byte) (i13 - 1);
                m25966e(str, bArr, 0, 1);
                i12 = -1;
                i13 = 1;
            }
        }
        if (i11 > 0 && i11 < 3) {
            throw m25961u(str, "bad escape");
        }
        if (z10) {
            throw m25961u(str, "bad escape");
        }
        if (i12 == -1) {
            z9 = true;
            i9 = 0;
            m25966e(str, f21609k, 0, 1);
        } else {
            i9 = 0;
            bArr[0] = (byte) (i13 - 1);
            m25966e(str, bArr, 0, 1);
            z9 = false;
        }
        if (name3 == null || z9) {
            return;
        }
        m25966e(str, name3.f21616e, name3.m25975t(i9), name3.m25971p());
    }

    public Name3(String str) {
        this(str, (Name3) null);
    }

    public Name3(DNSInput dNSInput) throws WireParseException {
        byte[] bArr = new byte[64];
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            int iM26033j = dNSInput.m26033j();
            int i9 = iM26033j & 192;
            if (i9 != 0) {
                if (i9 == 192) {
                    int iM26033j2 = dNSInput.m26033j() + ((iM26033j & (-193)) << 8);
                    if (Options2.m26016a("verbosecompression")) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("currently ");
                        stringBuffer.append(dNSInput.m26025b());
                        stringBuffer.append(", pointer to ");
                        stringBuffer.append(iM26033j2);
                        printStream.println(stringBuffer.toString());
                    }
                    if (iM26033j2 < dNSInput.m26025b() - 2) {
                        if (!z10) {
                            dNSInput.m26038o();
                            z10 = true;
                        }
                        dNSInput.m26026c(iM26033j2);
                        if (Options2.m26016a("verbosecompression")) {
                            PrintStream printStream2 = System.err;
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("current name '");
                            stringBuffer2.append(this);
                            stringBuffer2.append("', seeking to ");
                            stringBuffer2.append(iM26033j2);
                            printStream2.println(stringBuffer2.toString());
                        }
                    } else {
                        throw new WireParseException("bad compression");
                    }
                } else {
                    throw new WireParseException("bad label type");
                }
            } else {
                if (m25971p() >= 128) {
                    throw new WireParseException("too many labels");
                }
                if (iM26033j == 0) {
                    m25965d(f21609k, 0, 1);
                    z9 = true;
                } else {
                    bArr[0] = (byte) iM26033j;
                    dNSInput.m26027d(bArr, 1, iM26033j);
                    m25965d(bArr, 0, 1);
                }
            }
        }
        if (z10) {
            dNSInput.m26036m();
        }
    }

    public Name3(Name3 name3, int i9) {
        int iM25973r = name3.m25973r();
        if (i9 <= iM25973r) {
            this.f21616e = name3.f21616e;
            int i10 = iM25973r - i9;
            m25976v(i10);
            for (int i11 = 0; i11 < 7 && i11 < i10; i11++) {
                m25977w(i11, name3.m25975t(i11 + i9));
            }
            return;
        }
        throw new IllegalArgumentException("attempted to remove too many labels");
    }
}
