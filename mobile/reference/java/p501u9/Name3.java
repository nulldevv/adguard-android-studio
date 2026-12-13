package p501u9;

import ch.qos.logback.core.CoreConstants;
import java.io.PrintStream;
import java.io.Serializable;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: u9.j0, reason: use source file name */
/* JADX INFO: compiled from: Name.java */
/* JADX INFO: loaded from: classes3.dex */
public class Name3 implements Comparable, Serializable {

    /* JADX INFO: renamed from: k */
    public static final byte[] f40517k = {0};

    /* JADX INFO: renamed from: l */
    public static final byte[] f40518l = {1, 42};

    /* JADX INFO: renamed from: m */
    public static final Name3 f40519m;

    /* JADX INFO: renamed from: n */
    public static final Name3 f40520n;

    /* JADX INFO: renamed from: o */
    public static final DecimalFormat f40521o;

    /* JADX INFO: renamed from: p */
    public static final byte[] f40522p;

    /* JADX INFO: renamed from: q */
    public static final Name3 f40523q;

    /* JADX INFO: renamed from: e */
    public byte[] f40524e;

    /* JADX INFO: renamed from: i */
    public long f40525i;

    /* JADX INFO: renamed from: j */
    public int f40526j;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f40521o = decimalFormat;
        f40522p = new byte[256];
        decimalFormat.setMinimumIntegerDigits(3);
        int i10 = 0;
        while (true) {
            byte[] bArr = f40522p;
            if (i10 >= bArr.length) {
                Name3 name3 = new Name3();
                f40519m = name3;
                name3.m38655e(f40517k, 0, 1);
                Name3 name4 = new Name3();
                f40520n = name4;
                name4.f40524e = new byte[0];
                Name3 name5 = new Name3();
                f40523q = name5;
                name5.m38655e(f40518l, 0, 1);
                return;
            }
            if (i10 < 65 || i10 > 90) {
                bArr[i10] = (byte) i10;
            } else {
                bArr[i10] = (byte) (i10 + 32);
            }
            i10++;
        }
    }

    public Name3() {
    }

    /* JADX INFO: renamed from: i */
    public static Name3 m38645i(Name3 name3, Name3 name4) throws NameTooLongException {
        if (name3.m38660p()) {
            return name3;
        }
        Name3 name5 = new Name3();
        m38646j(name3, name5);
        name5.m38653c(name4.f40524e, name4.m38663t(0), name4.m38659o());
        return name5;
    }

    /* JADX INFO: renamed from: j */
    public static final void m38646j(Name3 name3, Name3 name4) {
        if (name3.m38663t(0) == 0) {
            name4.f40524e = name3.f40524e;
            name4.f40525i = name3.f40525i;
            return;
        }
        int iM38663t = name3.m38663t(0);
        int length = name3.f40524e.length - iM38663t;
        int iM38661q = name3.m38661q();
        byte[] bArr = new byte[length];
        name4.f40524e = bArr;
        System.arraycopy(name3.f40524e, iM38663t, bArr, 0, length);
        for (int i10 = 0; i10 < iM38661q && i10 < 7; i10++) {
            name4.m38665w(i10, name3.m38663t(i10) - iM38663t);
        }
        name4.m38664v(iM38661q);
    }

    /* JADX INFO: renamed from: l */
    public static Name3 m38647l(String str) {
        try {
            return m38648n(str, null);
        } catch (TextParseException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid name '");
            stringBuffer.append(str);
            stringBuffer.append("'");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: n */
    public static Name3 m38648n(String str, Name3 name3) {
        if (!str.equals("@") || name3 == null) {
            return str.equals(".") ? f40519m : new Name3(str, name3);
        }
        return name3;
    }

    /* JADX INFO: renamed from: u */
    public static TextParseException m38649u(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("'");
        stringBuffer.append(str);
        stringBuffer.append("': ");
        stringBuffer.append(str2);
        return new TextParseException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: A */
    public void m38650A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        if (z9) {
            m38651B(dNSOutput);
        } else {
            m38668z(dNSOutput, compression2);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m38651B(DNSOutput dNSOutput) {
        dNSOutput.m38743f(m38652C());
    }

    /* JADX INFO: renamed from: C */
    public byte[] m38652C() {
        int iM38661q = m38661q();
        if (iM38661q == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[this.f40524e.length - m38663t(0)];
        int iM38663t = m38663t(0);
        int i10 = 0;
        for (int i11 = 0; i11 < iM38661q; i11++) {
            byte b10 = this.f40524e[iM38663t];
            if (b10 > 63) {
                throw new IllegalStateException("invalid label");
            }
            iM38663t++;
            bArr[i10] = b10;
            i10++;
            int i12 = 0;
            while (i12 < b10) {
                bArr[i10] = f40522p[this.f40524e[iM38663t] & 255];
                i12++;
                i10++;
                iM38663t++;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m38653c(byte[] bArr, int i10, int i11) throws NameTooLongException {
        byte[] bArr2 = this.f40524e;
        int length = bArr2 == null ? 0 : bArr2.length - m38663t(0);
        int i12 = i10;
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = bArr[i12];
            if (i15 > 63) {
                throw new IllegalStateException("invalid label");
            }
            int i16 = i15 + 1;
            i12 += i16;
            i13 += i16;
        }
        int i17 = length + i13;
        if (i17 > 255) {
            throw new NameTooLongException();
        }
        int iM38659o = m38659o();
        int i18 = iM38659o + i11;
        if (i18 > 128) {
            throw new IllegalStateException("too many labels");
        }
        byte[] bArr3 = new byte[i17];
        if (length != 0) {
            System.arraycopy(this.f40524e, m38663t(0), bArr3, 0, length);
        }
        System.arraycopy(bArr, i10, bArr3, length, i13);
        this.f40524e = bArr3;
        for (int i19 = 0; i19 < i11; i19++) {
            m38665w(iM38659o + i19, length);
            length += bArr3[length] + 1;
        }
        m38664v(i18);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Name3 name3 = (Name3) obj;
        if (this == name3) {
            return 0;
        }
        int iM38661q = m38661q();
        int iM38661q2 = name3.m38661q();
        int i10 = iM38661q > iM38661q2 ? iM38661q2 : iM38661q;
        for (int i11 = 1; i11 <= i10; i11++) {
            int iM38663t = m38663t(iM38661q - i11);
            int iM38663t2 = name3.m38663t(iM38661q2 - i11);
            byte b10 = this.f40524e[iM38663t];
            byte b11 = name3.f40524e[iM38663t2];
            for (int i12 = 0; i12 < b10 && i12 < b11; i12++) {
                byte[] bArr = f40522p;
                int i13 = bArr[this.f40524e[(i12 + iM38663t) + 1] & 255] - bArr[name3.f40524e[(i12 + iM38663t2) + 1] & 255];
                if (i13 != 0) {
                    return i13;
                }
            }
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return iM38661q - iM38661q2;
    }

    /* JADX INFO: renamed from: d */
    public final void m38654d(String str, byte[] bArr, int i10, int i11) throws TextParseException {
        try {
            m38653c(bArr, i10, i11);
        } catch (NameTooLongException unused) {
            throw m38649u(str, "Name too long");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m38655e(byte[] bArr, int i10, int i11) {
        try {
            m38653c(bArr, i10, i11);
        } catch (NameTooLongException unused) {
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
        if (name3.f40526j == 0) {
            name3.hashCode();
        }
        if (this.f40526j == 0) {
            hashCode();
        }
        if (name3.f40526j == this.f40526j && name3.m38661q() == m38661q()) {
            return m38657k(name3.f40524e, name3.m38663t(0));
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m38656f(byte[] bArr, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = i10 + 1;
        int i12 = bArr[i10];
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            int i14 = bArr[i13] & 255;
            if (i14 <= 32 || i14 >= 127) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append(f40521o.format(i14));
            } else if (i14 == 34 || i14 == 40 || i14 == 41 || i14 == 46 || i14 == 59 || i14 == 92 || i14 == 64 || i14 == 36) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append((char) i14);
            } else {
                stringBuffer.append((char) i14);
            }
        }
        return stringBuffer.toString();
    }

    public int hashCode() {
        int i10 = this.f40526j;
        if (i10 != 0) {
            return i10;
        }
        int i11 = 0;
        int iM38663t = m38663t(0);
        while (true) {
            byte[] bArr = this.f40524e;
            if (iM38663t >= bArr.length) {
                this.f40526j = i11;
                return i11;
            }
            i11 += (i11 << 3) + f40522p[bArr[iM38663t] & 255];
            iM38663t++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m38657k(byte[] bArr, int i10) {
        int iM38661q = m38661q();
        int iM38663t = m38663t(0);
        for (int i11 = 0; i11 < iM38661q; i11++) {
            byte b10 = this.f40524e[iM38663t];
            if (b10 != bArr[i10]) {
                return false;
            }
            iM38663t++;
            i10++;
            if (b10 > 63) {
                throw new IllegalStateException("invalid label");
            }
            int i12 = 0;
            while (i12 < b10) {
                byte[] bArr2 = f40522p;
                int i13 = iM38663t + 1;
                int i14 = i10 + 1;
                if (bArr2[this.f40524e[iM38663t] & 255] != bArr2[bArr[i10] & 255]) {
                    return false;
                }
                i12++;
                i10 = i14;
                iM38663t = i13;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public Name3 m38658m(DNAMERecord dNAMERecord) throws NameTooLongException {
        Name3 name3M38770n = dNAMERecord.m38770n();
        Name3 name3M38711J = dNAMERecord.m38711J();
        if (!m38666x(name3M38770n)) {
            return null;
        }
        int iM38661q = m38661q() - name3M38770n.m38661q();
        int iM38662r = m38662r() - name3M38770n.m38662r();
        int iM38663t = m38663t(0);
        int iM38661q2 = name3M38711J.m38661q();
        short sM38662r = name3M38711J.m38662r();
        int i10 = iM38662r + sM38662r;
        if (i10 > 255) {
            throw new NameTooLongException();
        }
        Name3 name3 = new Name3();
        int i11 = iM38661q + iM38661q2;
        name3.m38664v(i11);
        byte[] bArr = new byte[i10];
        name3.f40524e = bArr;
        System.arraycopy(this.f40524e, iM38663t, bArr, 0, iM38662r);
        System.arraycopy(name3M38711J.f40524e, 0, name3.f40524e, iM38662r, sM38662r);
        int i12 = 0;
        for (int i13 = 0; i13 < 7 && i13 < i11; i13++) {
            name3.m38665w(i13, i12);
            i12 += name3.f40524e[i12] + 1;
        }
        return name3;
    }

    /* JADX INFO: renamed from: o */
    public final int m38659o() {
        return (int) (this.f40525i & 255);
    }

    /* JADX INFO: renamed from: p */
    public boolean m38660p() {
        int iM38661q = m38661q();
        return iM38661q != 0 && this.f40524e[m38663t(iM38661q - 1)] == 0;
    }

    /* JADX INFO: renamed from: q */
    public int m38661q() {
        return m38659o();
    }

    /* JADX INFO: renamed from: r */
    public short m38662r() {
        if (m38659o() == 0) {
            return (short) 0;
        }
        return (short) (this.f40524e.length - m38663t(0));
    }

    /* JADX INFO: renamed from: t */
    public final int m38663t(int i10) {
        if (i10 == 0 && m38659o() == 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= m38659o()) {
            throw new IllegalArgumentException("label out of range");
        }
        if (i10 < 7) {
            return ((int) (this.f40525i >>> ((7 - i10) * 8))) & 255;
        }
        int iM38663t = m38663t(6);
        for (int i11 = 6; i11 < i10; i11++) {
            iM38663t += this.f40524e[iM38663t] + 1;
        }
        return iM38663t;
    }

    public String toString() {
        return m38667y(false);
    }

    /* JADX INFO: renamed from: v */
    public final void m38664v(int i10) {
        this.f40525i = (this.f40525i & (-256)) | ((long) i10);
    }

    /* JADX INFO: renamed from: w */
    public final void m38665w(int i10, int i11) {
        if (i10 >= 7) {
            return;
        }
        int i12 = (7 - i10) * 8;
        this.f40525i = (((long) i11) << i12) | (this.f40525i & (~(255 << i12)));
    }

    /* JADX INFO: renamed from: x */
    public boolean m38666x(Name3 name3) {
        int iM38661q = m38661q();
        int iM38661q2 = name3.m38661q();
        if (iM38661q2 > iM38661q) {
            return false;
        }
        return iM38661q2 == iM38661q ? equals(name3) : name3.m38657k(this.f40524e, m38663t(iM38661q - iM38661q2));
    }

    /* JADX INFO: renamed from: y */
    public String m38667y(boolean z9) {
        int iM38661q = m38661q();
        if (iM38661q == 0) {
            return "@";
        }
        if (iM38661q == 1 && this.f40524e[m38663t(0)] == 0) {
            return ".";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int iM38663t = m38663t(0);
        for (int i10 = 0; i10 < iM38661q; i10++) {
            byte b10 = this.f40524e[iM38663t];
            if (b10 > 63) {
                throw new IllegalStateException("invalid label");
            }
            if (b10 == 0) {
                if (!z9) {
                    stringBuffer.append(CoreConstants.DOT);
                    break;
                }
                break;
            }
            if (i10 > 0) {
                stringBuffer.append(CoreConstants.DOT);
            }
            stringBuffer.append(m38656f(this.f40524e, iM38663t));
            iM38663t += b10 + 1;
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: z */
    public void m38668z(DNSOutput dNSOutput, Compression2 compression2) {
        if (!m38660p()) {
            throw new IllegalArgumentException("toWire() called on non-absolute name");
        }
        int iM38661q = m38661q();
        int i10 = 0;
        while (i10 < iM38661q - 1) {
            Name3 name3 = i10 == 0 ? this : new Name3(this, i10);
            int iM38703b = compression2 != null ? compression2.m38703b(name3) : -1;
            if (iM38703b >= 0) {
                dNSOutput.m38746i(49152 | iM38703b);
                return;
            }
            if (compression2 != null) {
                compression2.m38702a(dNSOutput.m38739b(), name3);
            }
            int iM38663t = m38663t(i10);
            byte[] bArr = this.f40524e;
            dNSOutput.m38744g(bArr, iM38663t, bArr[iM38663t] + 1);
            i10++;
        }
        dNSOutput.m38749l(0);
    }

    public Name3(String str, Name3 name3) throws TextParseException {
        int i10;
        boolean z9;
        int i11;
        if (str.equals("")) {
            throw m38649u(str, "empty name");
        }
        if (str.equals("@")) {
            if (name3 == null) {
                m38646j(f40520n, this);
                return;
            } else {
                m38646j(name3, this);
                return;
            }
        }
        if (str.equals(".")) {
            m38646j(f40519m, this);
            return;
        }
        byte[] bArr = new byte[64];
        int i12 = 0;
        boolean z10 = false;
        int i13 = -1;
        int i14 = 1;
        int i15 = 0;
        for (int i16 = 0; i16 < str.length(); i16++) {
            byte bCharAt = (byte) str.charAt(i16);
            if (z10) {
                if (bCharAt >= 48 && bCharAt <= 57 && i12 < 3) {
                    i12++;
                    i15 = (i15 * 10) + (bCharAt - 48);
                    if (i15 > 255) {
                        throw m38649u(str, "bad escape");
                    }
                    if (i12 < 3) {
                        continue;
                    } else {
                        bCharAt = (byte) i15;
                    }
                } else if (i12 > 0 && i12 < 3) {
                    throw m38649u(str, "bad escape");
                }
                if (i14 > 63) {
                    throw m38649u(str, "label too long");
                }
                i11 = i14 + 1;
                bArr[i14] = bCharAt;
                i13 = i14;
                z10 = false;
                i14 = i11;
            } else if (bCharAt == 92) {
                i12 = 0;
                z10 = true;
                i15 = 0;
            } else if (bCharAt != 46) {
                i13 = i13 == -1 ? i16 : i13;
                if (i14 > 63) {
                    throw m38649u(str, "label too long");
                }
                i11 = i14 + 1;
                bArr[i14] = bCharAt;
                i14 = i11;
            } else {
                if (i13 == -1) {
                    throw m38649u(str, "invalid empty label");
                }
                bArr[0] = (byte) (i14 - 1);
                m38654d(str, bArr, 0, 1);
                i13 = -1;
                i14 = 1;
            }
        }
        if (i12 > 0 && i12 < 3) {
            throw m38649u(str, "bad escape");
        }
        if (z10) {
            throw m38649u(str, "bad escape");
        }
        if (i13 == -1) {
            z9 = true;
            i10 = 0;
            m38654d(str, f40517k, 0, 1);
        } else {
            i10 = 0;
            bArr[0] = (byte) (i14 - 1);
            m38654d(str, bArr, 0, 1);
            z9 = false;
        }
        if (name3 == null || z9) {
            return;
        }
        m38654d(str, name3.f40524e, name3.m38663t(i10), name3.m38659o());
    }

    public Name3(String str) {
        this(str, (Name3) null);
    }

    public Name3(DNSInput dNSInput) throws WireParseException {
        byte[] bArr = new byte[64];
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            int iM38721j = dNSInput.m38721j();
            int i10 = iM38721j & 192;
            if (i10 != 0) {
                if (i10 == 192) {
                    int iM38721j2 = dNSInput.m38721j() + ((iM38721j & (-193)) << 8);
                    if (Options2.m38704a("verbosecompression")) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("currently ");
                        stringBuffer.append(dNSInput.m38713b());
                        stringBuffer.append(", pointer to ");
                        stringBuffer.append(iM38721j2);
                        printStream.println(stringBuffer.toString());
                    }
                    if (iM38721j2 < dNSInput.m38713b() - 2) {
                        if (!z10) {
                            dNSInput.m38726o();
                            z10 = true;
                        }
                        dNSInput.m38714c(iM38721j2);
                        if (Options2.m38704a("verbosecompression")) {
                            PrintStream printStream2 = System.err;
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("current name '");
                            stringBuffer2.append(this);
                            stringBuffer2.append("', seeking to ");
                            stringBuffer2.append(iM38721j2);
                            printStream2.println(stringBuffer2.toString());
                        }
                    } else {
                        throw new WireParseException("bad compression");
                    }
                } else {
                    throw new WireParseException("bad label type");
                }
            } else {
                if (m38659o() >= 128) {
                    throw new WireParseException("too many labels");
                }
                if (iM38721j == 0) {
                    m38653c(f40517k, 0, 1);
                    z9 = true;
                } else {
                    bArr[0] = (byte) iM38721j;
                    dNSInput.m38715d(bArr, 1, iM38721j);
                    m38653c(bArr, 0, 1);
                }
            }
        }
        if (z10) {
            dNSInput.m38724m();
        }
    }

    public Name3(Name3 name3, int i10) {
        int iM38661q = name3.m38661q();
        if (i10 <= iM38661q) {
            this.f40524e = name3.f40524e;
            int i11 = iM38661q - i10;
            m38664v(i11);
            for (int i12 = 0; i12 < 7 && i12 < i11; i12++) {
                m38665w(i12, name3.m38663t(i12 + i10));
            }
            return;
        }
        throw new IllegalArgumentException("attempted to remove too many labels");
    }
}
