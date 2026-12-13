package io.sentry.vendor.gson.stream;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.ActionConst;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.vendor.gson.stream.a, reason: use source file name */
/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes3.dex */
public class JsonReader2 implements Closeable {

    /* JADX INFO: renamed from: e */
    public final Reader f35901e;

    /* JADX INFO: renamed from: p */
    public long f35909p;

    /* JADX INFO: renamed from: q */
    public int f35910q;

    /* JADX INFO: renamed from: r */
    public String f35911r;

    /* JADX INFO: renamed from: s */
    public int[] f35912s;

    /* JADX INFO: renamed from: u */
    public String[] f35914u;

    /* JADX INFO: renamed from: v */
    public int[] f35915v;

    /* JADX INFO: renamed from: i */
    public boolean f35902i = false;

    /* JADX INFO: renamed from: j */
    public final char[] f35903j = new char[1024];

    /* JADX INFO: renamed from: k */
    public int f35904k = 0;

    /* JADX INFO: renamed from: l */
    public int f35905l = 0;

    /* JADX INFO: renamed from: m */
    public int f35906m = 0;

    /* JADX INFO: renamed from: n */
    public int f35907n = 0;

    /* JADX INFO: renamed from: o */
    public int f35908o = 0;

    /* JADX INFO: renamed from: t */
    public int f35913t = 1;

    public JsonReader2(Reader reader) {
        int[] iArr = new int[32];
        this.f35912s = iArr;
        iArr[0] = 6;
        this.f35914u = new String[32];
        this.f35915v = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f35901e = reader;
    }

    /* JADX INFO: renamed from: B0 */
    public long m32806B0() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 15) {
            this.f35908o = 0;
            int[] iArr = this.f35915v;
            int i10 = this.f35913t - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f35909p;
        }
        if (iM32831p == 16) {
            this.f35911r = new String(this.f35903j, this.f35904k, this.f35910q);
            this.f35904k += this.f35910q;
        } else {
            if (iM32831p != 8 && iM32831p != 9 && iM32831p != 10) {
                throw new IllegalStateException("Expected a long but was " + peek() + m32815R());
            }
            if (iM32831p == 10) {
                this.f35911r = m32834s0();
            } else {
                this.f35911r = m32832p0(iM32831p == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f35911r);
                this.f35908o = 0;
                int[] iArr2 = this.f35915v;
                int i11 = this.f35913t - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f35908o = 11;
        double d10 = Double.parseDouble(this.f35911r);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f35911r + m32815R());
        }
        this.f35911r = null;
        this.f35908o = 0;
        int[] iArr3 = this.f35915v;
        int i12 = this.f35913t - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m32807D(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f35903j;
        int i13 = this.f35907n;
        int i14 = this.f35904k;
        this.f35907n = i13 - i14;
        int i15 = this.f35905l;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f35905l = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f35905l = 0;
        }
        this.f35904k = 0;
        do {
            Reader reader = this.f35901e;
            int i17 = this.f35905l;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f35905l + i18;
            this.f35905l = i11;
            if (this.f35906m == 0 && (i12 = this.f35907n) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f35904k++;
                this.f35907n = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00ec  */
    /* JADX INFO: renamed from: E0 */
    public final int m32808E0() {
        char c10;
        char c11;
        char[] cArr = this.f35903j;
        int i10 = this.f35904k;
        int i11 = this.f35905l;
        int i12 = 0;
        int i13 = 0;
        char c12 = 0;
        boolean z9 = false;
        boolean z10 = true;
        long j10 = 0;
        while (true) {
            if (i10 + i13 != i11) {
                c10 = cArr[i10 + i13];
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        i12 = 0;
                        if (c12 == 2 && c12 != 4) {
                            return 0;
                        }
                        c12 = 5;
                    } else if (c10 != '-') {
                        c11 = 3;
                        if (c10 == '.') {
                            i12 = 0;
                            if (c12 != 2) {
                                return 0;
                            }
                        } else {
                            if (c10 < '0' || c10 > '9') {
                                if (!m32811N(c10)) {
                                    break;
                                }
                                return 0;
                            }
                            if (c12 == 1 || c12 == 0) {
                                j10 = -(c10 - '0');
                                c12 = 2;
                            } else if (c12 == 2) {
                                if (j10 == 0) {
                                    return 0;
                                }
                                long j11 = (10 * j10) - ((long) (c10 - '0'));
                                z10 &= j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10);
                                j10 = j11;
                            } else if (c12 == 3) {
                                i12 = 0;
                                c12 = 4;
                            } else if (c12 == 5 || c12 == 6) {
                                i12 = 0;
                                c12 = 7;
                            }
                            i12 = 0;
                        }
                    } else {
                        c11 = 6;
                        i12 = 0;
                        if (c12 == 0) {
                            c12 = 1;
                            z9 = true;
                        } else if (c12 != 5) {
                            return 0;
                        }
                    }
                    i13++;
                } else {
                    c11 = 6;
                    i12 = 0;
                    if (c12 != 5) {
                        return 0;
                    }
                }
                c12 = c11;
                i13++;
            } else {
                if (i13 == cArr.length) {
                    return i12;
                }
                if (!m32807D(i13 + 1)) {
                    break;
                }
                i10 = this.f35904k;
                i11 = this.f35905l;
                c10 = cArr[i10 + i13];
                if (c10 != '+') {
                    if (c10 != 'E') {
                        i12 = 0;
                        if (c12 == 2) {
                        }
                        c12 = 5;
                    } else {
                        i12 = 0;
                        if (c12 == 2) {
                        }
                        c12 = 5;
                    }
                    i13++;
                } else {
                    c11 = 6;
                    i12 = 0;
                    if (c12 != 5) {
                        return 0;
                    }
                }
                c12 = c11;
                i13++;
            }
        }
        if (c12 == 2 && z10 && ((j10 != Long.MIN_VALUE || z9) && (j10 != 0 || !z9))) {
            if (!z9) {
                j10 = -j10;
            }
            this.f35909p = j10;
            this.f35904k += i13;
            this.f35908o = 15;
            return 15;
        }
        if (c12 != 2 && c12 != 4 && c12 != 7) {
            return 0;
        }
        this.f35910q = i13;
        this.f35908o = 16;
        return 16;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m32809I0(int i10) {
        int i11 = this.f35913t;
        int[] iArr = this.f35912s;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f35912s = Arrays.copyOf(iArr, i12);
            this.f35915v = Arrays.copyOf(this.f35915v, i12);
            this.f35914u = (String[]) Arrays.copyOf(this.f35914u, i12);
        }
        int[] iArr2 = this.f35912s;
        int i13 = this.f35913t;
        this.f35913t = i13 + 1;
        iArr2[i13] = i10;
    }

    /* JADX INFO: renamed from: K */
    public boolean m32810K() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        return (iM32831p == 2 || iM32831p == 4) ? false : true;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m32811N(char c10) throws IOException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m32826i();
        return false;
    }

    /* JADX INFO: renamed from: O */
    public double m32812O() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 15) {
            this.f35908o = 0;
            int[] iArr = this.f35915v;
            int i10 = this.f35913t - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f35909p;
        }
        if (iM32831p == 16) {
            this.f35911r = new String(this.f35903j, this.f35904k, this.f35910q);
            this.f35904k += this.f35910q;
        } else if (iM32831p == 8 || iM32831p == 9) {
            this.f35911r = m32832p0(iM32831p == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
        } else if (iM32831p == 10) {
            this.f35911r = m32834s0();
        } else if (iM32831p != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + m32815R());
        }
        this.f35908o = 11;
        double d10 = Double.parseDouble(this.f35911r);
        if (!this.f35902i && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d10 + m32815R());
        }
        this.f35911r = null;
        this.f35908o = 0;
        int[] iArr2 = this.f35915v;
        int i11 = this.f35913t - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    /* JADX INFO: renamed from: P0 */
    public final char m32813P0() throws IOException {
        int i10;
        if (this.f35904k == this.f35905l && !m32807D(1)) {
            throw m32819U0("Unterminated escape sequence");
        }
        char[] cArr = this.f35903j;
        int i11 = this.f35904k;
        int i12 = i11 + 1;
        this.f35904k = i12;
        char c10 = cArr[i11];
        if (c10 == '\n') {
            this.f35906m++;
            this.f35907n = i12;
        } else if (c10 != '\"' && c10 != '\'' && c10 != '/' && c10 != '\\') {
            if (c10 == 'b') {
                return '\b';
            }
            if (c10 == 'f') {
                return '\f';
            }
            if (c10 == 'n') {
                return '\n';
            }
            if (c10 == 'r') {
                return '\r';
            }
            if (c10 == 't') {
                return '\t';
            }
            if (c10 != 'u') {
                throw m32819U0("Invalid escape sequence");
            }
            if (i11 + 5 > this.f35905l && !m32807D(4)) {
                throw m32819U0("Unterminated escape sequence");
            }
            int i13 = this.f35904k;
            int i14 = i13 + 4;
            char c11 = 0;
            while (i13 < i14) {
                char c12 = this.f35903j[i13];
                char c13 = (char) (c11 << 4);
                if (c12 >= '0' && c12 <= '9') {
                    i10 = c12 - '0';
                } else if (c12 >= 'a' && c12 <= 'f') {
                    i10 = c12 - 'W';
                } else {
                    if (c12 < 'A' || c12 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.f35903j, this.f35904k, 4));
                    }
                    i10 = c12 - '7';
                }
                c11 = (char) (c13 + i10);
                i13++;
            }
            this.f35904k += 4;
            return c11;
        }
        return c10;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m32814Q0(char c10) throws IOException {
        char[] cArr = this.f35903j;
        do {
            int i10 = this.f35904k;
            int i11 = this.f35905l;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f35904k = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f35904k = i12;
                    m32813P0();
                    i10 = this.f35904k;
                    i11 = this.f35905l;
                } else {
                    if (c11 == '\n') {
                        this.f35906m++;
                        this.f35907n = i12;
                    }
                    i10 = i12;
                }
            }
            this.f35904k = i10;
        } while (m32807D(1));
        throw m32819U0("Unterminated string");
    }

    /* JADX INFO: renamed from: R */
    public String m32815R() {
        return " at line " + (this.f35906m + 1) + " column " + ((this.f35904k - this.f35907n) + 1) + " path " + getPath();
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m32816R0(String str) {
        int length = str.length();
        while (true) {
            if (this.f35904k + length > this.f35905l && !m32807D(length)) {
                return false;
            }
            char[] cArr = this.f35903j;
            int i10 = this.f35904k;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f35903j[this.f35904k + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f35906m++;
            this.f35907n = i10 + 1;
            this.f35904k++;
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m32817S0() {
        char c10;
        do {
            if (this.f35904k >= this.f35905l && !m32807D(1)) {
                return;
            }
            char[] cArr = this.f35903j;
            int i10 = this.f35904k;
            int i11 = i10 + 1;
            this.f35904k = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f35906m++;
                this.f35907n = i11;
                return;
            }
        } while (c10 != '\r');
    }

    /* JADX INFO: renamed from: T0 */
    public final void m32818T0() throws IOException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f35904k;
                if (i11 + i10 < this.f35905l) {
                    char c10 = this.f35903j[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m32826i();
                    }
                    this.f35904k += i10;
                    return;
                }
                this.f35904k = i11 + i10;
            }
        } while (m32807D(1));
    }

    /* JADX INFO: renamed from: U0 */
    public final IOException m32819U0(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + m32815R());
    }

    /* JADX INFO: renamed from: X */
    public boolean m32820X() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 5) {
            this.f35908o = 0;
            int[] iArr = this.f35915v;
            int i10 = this.f35913t - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM32831p == 6) {
            this.f35908o = 0;
            int[] iArr2 = this.f35915v;
            int i11 = this.f35913t - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + peek() + m32815R());
    }

    /* JADX INFO: renamed from: a0 */
    public String m32821a0() throws IOException {
        String strM32832p0;
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 14) {
            strM32832p0 = m32834s0();
        } else if (iM32831p == 12) {
            strM32832p0 = m32832p0(CoreConstants.SINGLE_QUOTE_CHAR);
        } else {
            if (iM32831p != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + m32815R());
            }
            strM32832p0 = m32832p0('\"');
        }
        this.f35908o = 0;
        this.f35914u[this.f35913t - 1] = strM32832p0;
        return strM32832p0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f35908o = 0;
        this.f35912s[0] = 8;
        this.f35913t = 1;
        this.f35901e.close();
    }

    /* JADX INFO: renamed from: e0 */
    public int m32822e0() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 15) {
            long j10 = this.f35909p;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f35908o = 0;
                int[] iArr = this.f35915v;
                int i11 = this.f35913t - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f35909p + m32815R());
        }
        if (iM32831p == 16) {
            this.f35911r = new String(this.f35903j, this.f35904k, this.f35910q);
            this.f35904k += this.f35910q;
        } else {
            if (iM32831p != 8 && iM32831p != 9 && iM32831p != 10) {
                throw new IllegalStateException("Expected an int but was " + peek() + m32815R());
            }
            if (iM32831p == 10) {
                this.f35911r = m32834s0();
            } else {
                this.f35911r = m32832p0(iM32831p == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f35911r);
                this.f35908o = 0;
                int[] iArr2 = this.f35915v;
                int i13 = this.f35913t - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f35908o = 11;
        double d10 = Double.parseDouble(this.f35911r);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f35911r + m32815R());
        }
        this.f35911r = null;
        this.f35908o = 0;
        int[] iArr3 = this.f35915v;
        int i15 = this.f35913t - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    /* JADX INFO: renamed from: f */
    public void m32823f() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 3) {
            m32809I0(1);
            this.f35915v[this.f35913t - 1] = 0;
            this.f35908o = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + m32815R());
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final int m32824f0(boolean z9) throws IOException {
        char[] cArr = this.f35903j;
        int i10 = this.f35904k;
        int i11 = this.f35905l;
        while (true) {
            if (i10 == i11) {
                this.f35904k = i10;
                if (!m32807D(1)) {
                    if (!z9) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m32815R());
                }
                i10 = this.f35904k;
                i11 = this.f35905l;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f35906m++;
                this.f35907n = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f35904k = i12;
                    if (i12 == i11) {
                        this.f35904k = i10;
                        boolean zM32807D = m32807D(2);
                        this.f35904k++;
                        if (!zM32807D) {
                            return c10;
                        }
                    }
                    m32826i();
                    int i13 = this.f35904k;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f35904k = i13 + 1;
                        if (!m32816R0("*/")) {
                            throw m32819U0("Unterminated comment");
                        }
                        i10 = this.f35904k + 2;
                        i11 = this.f35905l;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f35904k = i13 + 1;
                        m32817S0();
                        i10 = this.f35904k;
                        i11 = this.f35905l;
                    }
                } else {
                    if (c10 != '#') {
                        this.f35904k = i12;
                        return c10;
                    }
                    this.f35904k = i12;
                    m32826i();
                    m32817S0();
                    i10 = this.f35904k;
                    i11 = this.f35905l;
                }
            }
            i10 = i12;
        }
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(CoreConstants.DOLLAR);
        int i10 = this.f35913t;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f35912s[i11];
            if (i12 == 1 || i12 == 2) {
                sb.append('[');
                sb.append(this.f35915v[i11]);
                sb.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb.append(CoreConstants.DOT);
                String str = this.f35914u[i11];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m32825h(boolean z9) {
        this.f35902i = z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m32826i() throws IOException {
        if (!this.f35902i) {
            throw m32819U0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: k */
    public void m32827k() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + m32815R());
        }
        int i10 = this.f35913t;
        int i11 = i10 - 1;
        this.f35913t = i11;
        this.f35914u[i11] = null;
        int[] iArr = this.f35915v;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f35908o = 0;
    }

    /* JADX INFO: renamed from: l0 */
    public void m32828l0() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 7) {
            this.f35908o = 0;
            int[] iArr = this.f35915v;
            int i10 = this.f35913t - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + peek() + m32815R());
    }

    /* JADX INFO: renamed from: m */
    public void m32829m() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 1) {
            m32809I0(3);
            this.f35908o = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + m32815R());
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m32830n() throws IOException {
        m32824f0(true);
        int i10 = this.f35904k;
        int i11 = i10 - 1;
        this.f35904k = i11;
        if (i10 + 4 <= this.f35905l || m32807D(5)) {
            char[] cArr = this.f35903j;
            if (cArr[i11] == ')' && cArr[i10] == ']' && cArr[i10 + 1] == '}' && cArr[i10 + 2] == '\'' && cArr[i10 + 3] == '\n') {
                this.f35904k += 5;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public int m32831p() throws IOException {
        int iM32824f0;
        int[] iArr = this.f35912s;
        int i10 = this.f35913t;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM32824f1 = m32824f0(true);
            if (iM32824f1 != 44) {
                if (iM32824f1 != 59) {
                    if (iM32824f1 != 93) {
                        throw m32819U0("Unterminated array");
                    }
                    this.f35908o = 4;
                    return 4;
                }
                m32826i();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iM32824f0 = m32824f0(true)) != 44) {
                    if (iM32824f0 != 59) {
                        if (iM32824f0 != 125) {
                            throw m32819U0("Unterminated object");
                        }
                        this.f35908o = 2;
                        return 2;
                    }
                    m32826i();
                }
                int iM32824f2 = m32824f0(true);
                if (iM32824f2 == 34) {
                    this.f35908o = 13;
                    return 13;
                }
                if (iM32824f2 == 39) {
                    m32826i();
                    this.f35908o = 12;
                    return 12;
                }
                if (iM32824f2 == 125) {
                    if (i11 == 5) {
                        throw m32819U0("Expected name");
                    }
                    this.f35908o = 2;
                    return 2;
                }
                m32826i();
                this.f35904k--;
                if (!m32811N((char) iM32824f2)) {
                    throw m32819U0("Expected name");
                }
                this.f35908o = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM32824f3 = m32824f0(true);
                if (iM32824f3 != 58) {
                    if (iM32824f3 != 61) {
                        throw m32819U0("Expected ':'");
                    }
                    m32826i();
                    if (this.f35904k < this.f35905l || m32807D(1)) {
                        char[] cArr = this.f35903j;
                        int i12 = this.f35904k;
                        if (cArr[i12] == '>') {
                            this.f35904k = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f35902i) {
                    m32830n();
                }
                this.f35912s[this.f35913t - 1] = 7;
            } else if (i11 == 7) {
                if (m32824f0(false) == -1) {
                    this.f35908o = 17;
                    return 17;
                }
                m32826i();
                this.f35904k--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM32824f4 = m32824f0(true);
        if (iM32824f4 == 34) {
            this.f35908o = 9;
            return 9;
        }
        if (iM32824f4 == 39) {
            m32826i();
            this.f35908o = 8;
            return 8;
        }
        if (iM32824f4 != 44 && iM32824f4 != 59) {
            if (iM32824f4 == 91) {
                this.f35908o = 3;
                return 3;
            }
            if (iM32824f4 != 93) {
                if (iM32824f4 == 123) {
                    this.f35908o = 1;
                    return 1;
                }
                this.f35904k--;
                int iM32837x0 = m32837x0();
                if (iM32837x0 != 0) {
                    return iM32837x0;
                }
                int iM32808E0 = m32808E0();
                if (iM32808E0 != 0) {
                    return iM32808E0;
                }
                if (!m32811N(this.f35903j[this.f35904k])) {
                    throw m32819U0("Expected value");
                }
                m32826i();
                this.f35908o = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f35908o = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m32819U0("Unexpected value");
        }
        m32826i();
        this.f35904k--;
        this.f35908o = 7;
        return 7;
    }

    /* JADX INFO: renamed from: p0 */
    public final String m32832p0(char c10) throws IOException {
        int i10;
        char[] cArr = this.f35903j;
        StringBuilder sb = null;
        do {
            int i11 = this.f35904k;
            int i12 = this.f35905l;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (c11 == c10) {
                            this.f35904k = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb.append(cArr, i10, i15);
                            return sb.toString();
                        }
                        if (c11 == '\\') {
                            this.f35904k = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb.append(cArr, i10, i17);
                            sb.append(m32813P0());
                            i11 = this.f35904k;
                            i12 = this.f35905l;
                        } else {
                            if (c11 == '\n') {
                                this.f35906m++;
                                this.f35907n = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb.append(cArr, i10, i11 - i10);
            this.f35904k = i11;
        } while (m32807D(1));
        throw m32819U0("Unterminated string");
    }

    public JsonToken2 peek() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        switch (iM32831p) {
            case 1:
                return JsonToken2.BEGIN_OBJECT;
            case 2:
                return JsonToken2.END_OBJECT;
            case 3:
                return JsonToken2.BEGIN_ARRAY;
            case 4:
                return JsonToken2.END_ARRAY;
            case 5:
            case 6:
                return JsonToken2.BOOLEAN;
            case 7:
                return JsonToken2.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken2.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken2.NAME;
            case 15:
            case 16:
                return JsonToken2.NUMBER;
            case 17:
                return JsonToken2.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: s */
    public String m32833s() throws IOException {
        String str;
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p == 10) {
            str = m32834s0();
        } else if (iM32831p == 8) {
            str = m32832p0(CoreConstants.SINGLE_QUOTE_CHAR);
        } else if (iM32831p == 9) {
            str = m32832p0('\"');
        } else if (iM32831p == 11) {
            str = this.f35911r;
            this.f35911r = null;
        } else if (iM32831p == 15) {
            str = Long.toString(this.f35909p);
        } else {
            if (iM32831p != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + m32815R());
            }
            str = new String(this.f35903j, this.f35904k, this.f35910q);
            this.f35904k += this.f35910q;
        }
        this.f35908o = 0;
        int[] iArr = this.f35915v;
        int i10 = this.f35913t - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: s0 */
    public final String m32834s0() throws IOException {
        String string;
        StringBuilder sb = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f35904k;
                if (i12 + i11 < this.f35905l) {
                    char c10 = this.f35903j[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m32826i();
                    }
                    i10 = i11;
                } else if (i11 >= this.f35903j.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i11, 16));
                    }
                    sb.append(this.f35903j, this.f35904k, i11);
                    this.f35904k += i11;
                    if (!m32807D(1)) {
                    }
                } else if (!m32807D(i11 + 1)) {
                    i10 = i11;
                }
                if (sb == null) {
                    string = new String(this.f35903j, this.f35904k, i10);
                } else {
                    sb.append(this.f35903j, this.f35904k, i10);
                    string = sb.toString();
                }
                this.f35904k += i10;
                return string;
            }
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m32815R();
    }

    /* JADX INFO: renamed from: v */
    public void m32835v() throws IOException {
        int iM32831p = this.f35908o;
        if (iM32831p == 0) {
            iM32831p = m32831p();
        }
        if (iM32831p != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + m32815R());
        }
        int i10 = this.f35913t;
        this.f35913t = i10 - 1;
        int[] iArr = this.f35915v;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f35908o = 0;
    }

    /* JADX INFO: renamed from: x */
    public void m32836x() throws IOException {
        int i10 = 0;
        do {
            int iM32831p = this.f35908o;
            if (iM32831p == 0) {
                iM32831p = m32831p();
            }
            if (iM32831p == 3) {
                m32809I0(1);
            } else {
                if (iM32831p == 1) {
                    m32809I0(3);
                } else if (iM32831p == 4 || iM32831p == 2) {
                    this.f35913t--;
                    i10--;
                } else if (iM32831p == 14 || iM32831p == 10) {
                    m32818T0();
                } else if (iM32831p == 8 || iM32831p == 12) {
                    m32814Q0(CoreConstants.SINGLE_QUOTE_CHAR);
                } else if (iM32831p == 9 || iM32831p == 13) {
                    m32814Q0('\"');
                } else if (iM32831p == 16) {
                    this.f35904k += this.f35910q;
                }
                this.f35908o = 0;
            }
            i10++;
            this.f35908o = 0;
        } while (i10 != 0);
        int[] iArr = this.f35915v;
        int i11 = this.f35913t;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f35914u[i11 - 1] = "null";
    }

    /* JADX INFO: renamed from: x0 */
    public final int m32837x0() {
        String str;
        String str2;
        int i10;
        char c10 = this.f35903j[this.f35904k];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = ActionConst.NULL;
            i10 = 7;
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f35904k + i11 >= this.f35905l && !m32807D(i11 + 1)) {
                return 0;
            }
            char c11 = this.f35903j[this.f35904k + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f35904k + length < this.f35905l || m32807D(length + 1)) && m32811N(this.f35903j[this.f35904k + length])) {
            return 0;
        }
        this.f35904k += length;
        this.f35908o = i10;
        return i10;
    }
}
