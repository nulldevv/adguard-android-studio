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
/* JADX INFO: loaded from: classes2.dex */
public class JsonReader2 implements Closeable {

    /* JADX INFO: renamed from: e */
    public final Reader f16049e;

    /* JADX INFO: renamed from: p */
    public long f16057p;

    /* JADX INFO: renamed from: q */
    public int f16058q;

    /* JADX INFO: renamed from: r */
    public String f16059r;

    /* JADX INFO: renamed from: s */
    public int[] f16060s;

    /* JADX INFO: renamed from: u */
    public String[] f16062u;

    /* JADX INFO: renamed from: v */
    public int[] f16063v;

    /* JADX INFO: renamed from: i */
    public boolean f16050i = false;

    /* JADX INFO: renamed from: j */
    public final char[] f16051j = new char[1024];

    /* JADX INFO: renamed from: k */
    public int f16052k = 0;

    /* JADX INFO: renamed from: l */
    public int f16053l = 0;

    /* JADX INFO: renamed from: m */
    public int f16054m = 0;

    /* JADX INFO: renamed from: n */
    public int f16055n = 0;

    /* JADX INFO: renamed from: o */
    public int f16056o = 0;

    /* JADX INFO: renamed from: t */
    public int f16061t = 1;

    public JsonReader2(Reader reader) {
        int[] iArr = new int[32];
        this.f16060s = iArr;
        iArr[0] = 6;
        this.f16062u = new String[32];
        this.f16063v = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f16049e = reader;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00ec  */
    /* JADX INFO: renamed from: A0 */
    public final int m18626A0() {
        char c9;
        char c10;
        char[] cArr = this.f16051j;
        int i9 = this.f16052k;
        int i10 = this.f16053l;
        int i11 = 0;
        int i12 = 0;
        char c11 = 0;
        boolean z9 = false;
        boolean z10 = true;
        long j9 = 0;
        while (true) {
            if (i9 + i12 != i10) {
                c9 = cArr[i9 + i12];
                if (c9 != '+') {
                    if (c9 != 'E' || c9 == 'e') {
                        i11 = 0;
                        if (c11 == 2 && c11 != 4) {
                            return 0;
                        }
                        c11 = 5;
                    } else if (c9 != '-') {
                        c10 = 3;
                        if (c9 == '.') {
                            i11 = 0;
                            if (c11 != 2) {
                                return 0;
                            }
                        } else {
                            if (c9 < '0' || c9 > '9') {
                                if (!m18633N(c9)) {
                                    break;
                                }
                                return 0;
                            }
                            if (c11 == 1 || c11 == 0) {
                                j9 = -(c9 - '0');
                                c11 = 2;
                            } else if (c11 == 2) {
                                if (j9 == 0) {
                                    return 0;
                                }
                                long j10 = (10 * j9) - ((long) (c9 - '0'));
                                z10 &= j9 > -922337203685477580L || (j9 == -922337203685477580L && j10 < j9);
                                j9 = j10;
                            } else if (c11 == 3) {
                                i11 = 0;
                                c11 = 4;
                            } else if (c11 == 5 || c11 == 6) {
                                i11 = 0;
                                c11 = 7;
                            }
                            i11 = 0;
                        }
                    } else {
                        c10 = 6;
                        i11 = 0;
                        if (c11 == 0) {
                            c11 = 1;
                            z9 = true;
                        } else if (c11 != 5) {
                            return 0;
                        }
                    }
                    i12++;
                } else {
                    c10 = 6;
                    i11 = 0;
                    if (c11 != 5) {
                        return 0;
                    }
                }
                c11 = c10;
                i12++;
            } else {
                if (i12 == cArr.length) {
                    return i11;
                }
                if (!m18627B(i12 + 1)) {
                    break;
                }
                i9 = this.f16052k;
                i10 = this.f16053l;
                c9 = cArr[i9 + i12];
                if (c9 != '+') {
                    if (c9 != 'E') {
                        i11 = 0;
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        i11 = 0;
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i12++;
                } else {
                    c10 = 6;
                    i11 = 0;
                    if (c11 != 5) {
                        return 0;
                    }
                }
                c11 = c10;
                i12++;
            }
        }
        if (c11 == 2 && z10 && ((j9 != Long.MIN_VALUE || z9) && (j9 != 0 || !z9))) {
            if (!z9) {
                j9 = -j9;
            }
            this.f16057p = j9;
            this.f16052k += i12;
            this.f16056o = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return 0;
        }
        this.f16058q = i12;
        this.f16056o = 16;
        return 16;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m18627B(int i9) throws IOException {
        int i10;
        int i11;
        char[] cArr = this.f16051j;
        int i12 = this.f16055n;
        int i13 = this.f16052k;
        this.f16055n = i12 - i13;
        int i14 = this.f16053l;
        if (i14 != i13) {
            int i15 = i14 - i13;
            this.f16053l = i15;
            System.arraycopy(cArr, i13, cArr, 0, i15);
        } else {
            this.f16053l = 0;
        }
        this.f16052k = 0;
        do {
            Reader reader = this.f16049e;
            int i16 = this.f16053l;
            int i17 = reader.read(cArr, i16, cArr.length - i16);
            if (i17 == -1) {
                return false;
            }
            i10 = this.f16053l + i17;
            this.f16053l = i10;
            if (this.f16054m == 0 && (i11 = this.f16055n) == 0 && i10 > 0 && cArr[0] == 65279) {
                this.f16052k++;
                this.f16055n = i11 + 1;
                i9++;
            }
        } while (i10 < i9);
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m18628D0(int i9) {
        int i10 = this.f16061t;
        int[] iArr = this.f16060s;
        if (i10 == iArr.length) {
            int i11 = i10 * 2;
            this.f16060s = Arrays.copyOf(iArr, i11);
            this.f16063v = Arrays.copyOf(this.f16063v, i11);
            this.f16062u = (String[]) Arrays.copyOf(this.f16062u, i11);
        }
        int[] iArr2 = this.f16060s;
        int i12 = this.f16061t;
        this.f16061t = i12 + 1;
        iArr2[i12] = i9;
    }

    /* JADX INFO: renamed from: H0 */
    public final char m18629H0() throws IOException {
        int i9;
        if (this.f16052k == this.f16053l && !m18627B(1)) {
            throw m18637P0("Unterminated escape sequence");
        }
        char[] cArr = this.f16051j;
        int i10 = this.f16052k;
        int i11 = i10 + 1;
        this.f16052k = i11;
        char c9 = cArr[i10];
        if (c9 == '\n') {
            this.f16054m++;
            this.f16055n = i11;
        } else if (c9 != '\"' && c9 != '\'' && c9 != '/' && c9 != '\\') {
            if (c9 == 'b') {
                return '\b';
            }
            if (c9 == 'f') {
                return '\f';
            }
            if (c9 == 'n') {
                return '\n';
            }
            if (c9 == 'r') {
                return '\r';
            }
            if (c9 == 't') {
                return '\t';
            }
            if (c9 != 'u') {
                throw m18637P0("Invalid escape sequence");
            }
            if (i10 + 5 > this.f16053l && !m18627B(4)) {
                throw m18637P0("Unterminated escape sequence");
            }
            int i12 = this.f16052k;
            int i13 = i12 + 4;
            char c10 = 0;
            while (i12 < i13) {
                char c11 = this.f16051j[i12];
                char c12 = (char) (c10 << 4);
                if (c11 >= '0' && c11 <= '9') {
                    i9 = c11 - '0';
                } else if (c11 >= 'a' && c11 <= 'f') {
                    i9 = c11 - 'W';
                } else {
                    if (c11 < 'A' || c11 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.f16051j, this.f16052k, 4));
                    }
                    i9 = c11 - '7';
                }
                c10 = (char) (c12 + i9);
                i12++;
            }
            this.f16052k += 4;
            return c10;
        }
        return c9;
    }

    /* JADX INFO: renamed from: J */
    public boolean m18630J() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        return (iM18650o == 2 || iM18650o == 4) ? false : true;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m18631L0(char c9) throws IOException {
        char[] cArr = this.f16051j;
        do {
            int i9 = this.f16052k;
            int i10 = this.f16053l;
            while (i9 < i10) {
                int i11 = i9 + 1;
                char c10 = cArr[i9];
                if (c10 == c9) {
                    this.f16052k = i11;
                    return;
                }
                if (c10 == '\\') {
                    this.f16052k = i11;
                    m18629H0();
                    i9 = this.f16052k;
                    i10 = this.f16053l;
                } else {
                    if (c10 == '\n') {
                        this.f16054m++;
                        this.f16055n = i11;
                    }
                    i9 = i11;
                }
            }
            this.f16052k = i9;
        } while (m18627B(1));
        throw m18637P0("Unterminated string");
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m18632M0(String str) {
        int length = str.length();
        while (true) {
            if (this.f16052k + length > this.f16053l && !m18627B(length)) {
                return false;
            }
            char[] cArr = this.f16051j;
            int i9 = this.f16052k;
            if (cArr[i9] != '\n') {
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.f16051j[this.f16052k + i10] == str.charAt(i10)) {
                    }
                }
                return true;
            }
            this.f16054m++;
            this.f16055n = i9 + 1;
            this.f16052k++;
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m18633N(char c9) throws IOException {
        if (c9 == '\t' || c9 == '\n' || c9 == '\f' || c9 == '\r' || c9 == ' ') {
            return false;
        }
        if (c9 != '#') {
            if (c9 == ',') {
                return false;
            }
            if (c9 != '/' && c9 != '=') {
                if (c9 == '{' || c9 == '}' || c9 == ':') {
                    return false;
                }
                if (c9 != ';') {
                    switch (c9) {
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
        m18646i();
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m18634N0() {
        char c9;
        do {
            if (this.f16052k >= this.f16053l && !m18627B(1)) {
                return;
            }
            char[] cArr = this.f16051j;
            int i9 = this.f16052k;
            int i10 = i9 + 1;
            this.f16052k = i10;
            c9 = cArr[i9];
            if (c9 == '\n') {
                this.f16054m++;
                this.f16055n = i10;
                return;
            }
        } while (c9 != '\r');
    }

    /* JADX INFO: renamed from: O */
    public double m18635O() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 15) {
            this.f16056o = 0;
            int[] iArr = this.f16063v;
            int i9 = this.f16061t - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f16057p;
        }
        if (iM18650o == 16) {
            this.f16059r = new String(this.f16051j, this.f16052k, this.f16058q);
            this.f16052k += this.f16058q;
        } else if (iM18650o == 8 || iM18650o == 9) {
            this.f16059r = m18651o0(iM18650o == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
        } else if (iM18650o == 10) {
            this.f16059r = m18653s0();
        } else if (iM18650o != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + m18638S());
        }
        this.f16056o = 11;
        double d9 = Double.parseDouble(this.f16059r);
        if (!this.f16050i && (Double.isNaN(d9) || Double.isInfinite(d9))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d9 + m18638S());
        }
        this.f16059r = null;
        this.f16056o = 0;
        int[] iArr2 = this.f16063v;
        int i10 = this.f16061t - 1;
        iArr2[i10] = iArr2[i10] + 1;
        return d9;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m18636O0() throws IOException {
        do {
            int i9 = 0;
            while (true) {
                int i10 = this.f16052k;
                if (i10 + i9 < this.f16053l) {
                    char c9 = this.f16051j[i10 + i9];
                    if (c9 != '\t' && c9 != '\n' && c9 != '\f' && c9 != '\r' && c9 != ' ') {
                        if (c9 != '#') {
                            if (c9 != ',') {
                                if (c9 != '/' && c9 != '=') {
                                    if (c9 != '{' && c9 != '}' && c9 != ':') {
                                        if (c9 != ';') {
                                            switch (c9) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i9++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m18646i();
                    }
                    this.f16052k += i9;
                    return;
                }
                this.f16052k = i10 + i9;
            }
        } while (m18627B(1));
    }

    /* JADX INFO: renamed from: P0 */
    public final IOException m18637P0(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + m18638S());
    }

    /* JADX INFO: renamed from: S */
    public String m18638S() {
        return " at line " + (this.f16054m + 1) + " column " + ((this.f16052k - this.f16055n) + 1) + " path " + getPath();
    }

    /* JADX INFO: renamed from: T */
    public boolean m18639T() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 5) {
            this.f16056o = 0;
            int[] iArr = this.f16063v;
            int i9 = this.f16061t - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iM18650o == 6) {
            this.f16056o = 0;
            int[] iArr2 = this.f16063v;
            int i10 = this.f16061t - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + peek() + m18638S());
    }

    /* JADX INFO: renamed from: W */
    public final int m18640W(boolean z9) throws IOException {
        char[] cArr = this.f16051j;
        int i9 = this.f16052k;
        int i10 = this.f16053l;
        while (true) {
            if (i9 == i10) {
                this.f16052k = i9;
                if (!m18627B(1)) {
                    if (!z9) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m18638S());
                }
                i9 = this.f16052k;
                i10 = this.f16053l;
            }
            int i11 = i9 + 1;
            char c9 = cArr[i9];
            if (c9 == '\n') {
                this.f16054m++;
                this.f16055n = i11;
            } else if (c9 != ' ' && c9 != '\r' && c9 != '\t') {
                if (c9 == '/') {
                    this.f16052k = i11;
                    if (i11 == i10) {
                        this.f16052k = i9;
                        boolean zM18627B = m18627B(2);
                        this.f16052k++;
                        if (!zM18627B) {
                            return c9;
                        }
                    }
                    m18646i();
                    int i12 = this.f16052k;
                    char c10 = cArr[i12];
                    if (c10 == '*') {
                        this.f16052k = i12 + 1;
                        if (!m18632M0("*/")) {
                            throw m18637P0("Unterminated comment");
                        }
                        i9 = this.f16052k + 2;
                        i10 = this.f16053l;
                    } else {
                        if (c10 != '/') {
                            return c9;
                        }
                        this.f16052k = i12 + 1;
                        m18634N0();
                        i9 = this.f16052k;
                        i10 = this.f16053l;
                    }
                } else {
                    if (c9 != '#') {
                        this.f16052k = i11;
                        return c9;
                    }
                    this.f16052k = i11;
                    m18646i();
                    m18634N0();
                    i9 = this.f16052k;
                    i10 = this.f16053l;
                }
            }
            i9 = i11;
        }
    }

    /* JADX INFO: renamed from: Z */
    public String m18641Z() throws IOException {
        String strM18651o0;
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 14) {
            strM18651o0 = m18653s0();
        } else if (iM18650o == 12) {
            strM18651o0 = m18651o0(CoreConstants.SINGLE_QUOTE_CHAR);
        } else {
            if (iM18650o != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + m18638S());
            }
            strM18651o0 = m18651o0('\"');
        }
        this.f16056o = 0;
        this.f16062u[this.f16061t - 1] = strM18651o0;
        return strM18651o0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16056o = 0;
        this.f16060s[0] = 8;
        this.f16061t = 1;
        this.f16049e.close();
    }

    /* JADX INFO: renamed from: e0 */
    public int m18642e0() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 15) {
            long j9 = this.f16057p;
            int i9 = (int) j9;
            if (j9 == i9) {
                this.f16056o = 0;
                int[] iArr = this.f16063v;
                int i10 = this.f16061t - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new NumberFormatException("Expected an int but was " + this.f16057p + m18638S());
        }
        if (iM18650o == 16) {
            this.f16059r = new String(this.f16051j, this.f16052k, this.f16058q);
            this.f16052k += this.f16058q;
        } else {
            if (iM18650o != 8 && iM18650o != 9 && iM18650o != 10) {
                throw new IllegalStateException("Expected an int but was " + peek() + m18638S());
            }
            if (iM18650o == 10) {
                this.f16059r = m18653s0();
            } else {
                this.f16059r = m18651o0(iM18650o == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
            }
            try {
                int i11 = Integer.parseInt(this.f16059r);
                this.f16056o = 0;
                int[] iArr2 = this.f16063v;
                int i12 = this.f16061t - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        }
        this.f16056o = 11;
        double d9 = Double.parseDouble(this.f16059r);
        int i13 = (int) d9;
        if (i13 != d9) {
            throw new NumberFormatException("Expected an int but was " + this.f16059r + m18638S());
        }
        this.f16059r = null;
        this.f16056o = 0;
        int[] iArr3 = this.f16063v;
        int i14 = this.f16061t - 1;
        iArr3[i14] = iArr3[i14] + 1;
        return i13;
    }

    /* JADX INFO: renamed from: f */
    public void m18643f() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 3) {
            m18628D0(1);
            this.f16063v[this.f16061t - 1] = 0;
            this.f16056o = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + m18638S());
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m18644g0() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 7) {
            this.f16056o = 0;
            int[] iArr = this.f16063v;
            int i9 = this.f16061t - 1;
            iArr[i9] = iArr[i9] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + peek() + m18638S());
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(CoreConstants.DOLLAR);
        int i9 = this.f16061t;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.f16060s[i10];
            if (i11 == 1 || i11 == 2) {
                sb.append('[');
                sb.append(this.f16063v[i10]);
                sb.append(']');
            } else if (i11 == 3 || i11 == 4 || i11 == 5) {
                sb.append(CoreConstants.DOT);
                String str = this.f16062u[i10];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m18645h(boolean z9) {
        this.f16050i = z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m18646i() throws IOException {
        if (!this.f16050i) {
            throw m18637P0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18647j() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + m18638S());
        }
        int i9 = this.f16061t;
        int i10 = i9 - 1;
        this.f16061t = i10;
        this.f16062u[i10] = null;
        int[] iArr = this.f16063v;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f16056o = 0;
    }

    /* JADX INFO: renamed from: l */
    public void m18648l() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 1) {
            m18628D0(3);
            this.f16056o = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + m18638S());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m18649m() throws IOException {
        m18640W(true);
        int i9 = this.f16052k;
        int i10 = i9 - 1;
        this.f16052k = i10;
        if (i9 + 4 <= this.f16053l || m18627B(5)) {
            char[] cArr = this.f16051j;
            if (cArr[i10] == ')' && cArr[i9] == ']' && cArr[i9 + 1] == '}' && cArr[i9 + 2] == '\'' && cArr[i9 + 3] == '\n') {
                this.f16052k += 5;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public int m18650o() throws IOException {
        int iM18640W;
        int[] iArr = this.f16060s;
        int i9 = this.f16061t;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else if (i10 == 2) {
            int iM18640W2 = m18640W(true);
            if (iM18640W2 != 44) {
                if (iM18640W2 != 59) {
                    if (iM18640W2 != 93) {
                        throw m18637P0("Unterminated array");
                    }
                    this.f16056o = 4;
                    return 4;
                }
                m18646i();
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9 - 1] = 4;
                if (i10 == 5 && (iM18640W = m18640W(true)) != 44) {
                    if (iM18640W != 59) {
                        if (iM18640W != 125) {
                            throw m18637P0("Unterminated object");
                        }
                        this.f16056o = 2;
                        return 2;
                    }
                    m18646i();
                }
                int iM18640W3 = m18640W(true);
                if (iM18640W3 == 34) {
                    this.f16056o = 13;
                    return 13;
                }
                if (iM18640W3 == 39) {
                    m18646i();
                    this.f16056o = 12;
                    return 12;
                }
                if (iM18640W3 == 125) {
                    if (i10 == 5) {
                        throw m18637P0("Expected name");
                    }
                    this.f16056o = 2;
                    return 2;
                }
                m18646i();
                this.f16052k--;
                if (!m18633N((char) iM18640W3)) {
                    throw m18637P0("Expected name");
                }
                this.f16056o = 14;
                return 14;
            }
            if (i10 == 4) {
                iArr[i9 - 1] = 5;
                int iM18640W4 = m18640W(true);
                if (iM18640W4 != 58) {
                    if (iM18640W4 != 61) {
                        throw m18637P0("Expected ':'");
                    }
                    m18646i();
                    if (this.f16052k < this.f16053l || m18627B(1)) {
                        char[] cArr = this.f16051j;
                        int i11 = this.f16052k;
                        if (cArr[i11] == '>') {
                            this.f16052k = i11 + 1;
                        }
                    }
                }
            } else if (i10 == 6) {
                if (this.f16050i) {
                    m18649m();
                }
                this.f16060s[this.f16061t - 1] = 7;
            } else if (i10 == 7) {
                if (m18640W(false) == -1) {
                    this.f16056o = 17;
                    return 17;
                }
                m18646i();
                this.f16052k--;
            } else if (i10 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM18640W5 = m18640W(true);
        if (iM18640W5 == 34) {
            this.f16056o = 9;
            return 9;
        }
        if (iM18640W5 == 39) {
            m18646i();
            this.f16056o = 8;
            return 8;
        }
        if (iM18640W5 != 44 && iM18640W5 != 59) {
            if (iM18640W5 == 91) {
                this.f16056o = 3;
                return 3;
            }
            if (iM18640W5 != 93) {
                if (iM18640W5 == 123) {
                    this.f16056o = 1;
                    return 1;
                }
                this.f16052k--;
                int iM18655v0 = m18655v0();
                if (iM18655v0 != 0) {
                    return iM18655v0;
                }
                int iM18626A0 = m18626A0();
                if (iM18626A0 != 0) {
                    return iM18626A0;
                }
                if (!m18633N(this.f16051j[this.f16052k])) {
                    throw m18637P0("Expected value");
                }
                m18646i();
                this.f16056o = 10;
                return 10;
            }
            if (i10 == 1) {
                this.f16056o = 4;
                return 4;
            }
        }
        if (i10 != 1 && i10 != 2) {
            throw m18637P0("Unexpected value");
        }
        m18646i();
        this.f16052k--;
        this.f16056o = 7;
        return 7;
    }

    /* JADX INFO: renamed from: o0 */
    public final String m18651o0(char c9) throws IOException {
        int i9;
        char[] cArr = this.f16051j;
        StringBuilder sb = null;
        do {
            int i10 = this.f16052k;
            int i11 = this.f16053l;
            while (true) {
                int i12 = i11;
                i9 = i10;
                while (true) {
                    if (i10 < i12) {
                        int i13 = i10 + 1;
                        char c10 = cArr[i10];
                        if (c10 == c9) {
                            this.f16052k = i13;
                            int i14 = (i13 - i9) - 1;
                            if (sb == null) {
                                return new String(cArr, i9, i14);
                            }
                            sb.append(cArr, i9, i14);
                            return sb.toString();
                        }
                        if (c10 == '\\') {
                            this.f16052k = i13;
                            int i15 = i13 - i9;
                            int i16 = i15 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i15 * 2, 16));
                            }
                            sb.append(cArr, i9, i16);
                            sb.append(m18629H0());
                            i10 = this.f16052k;
                            i11 = this.f16053l;
                        } else {
                            if (c10 == '\n') {
                                this.f16054m++;
                                this.f16055n = i13;
                            }
                            i10 = i13;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i10 - i9) * 2, 16));
            }
            sb.append(cArr, i9, i10 - i9);
            this.f16052k = i10;
        } while (m18627B(1));
        throw m18637P0("Unterminated string");
    }

    public JsonToken2 peek() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        switch (iM18650o) {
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

    /* JADX INFO: renamed from: q */
    public String m18652q() throws IOException {
        String str;
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 10) {
            str = m18653s0();
        } else if (iM18650o == 8) {
            str = m18651o0(CoreConstants.SINGLE_QUOTE_CHAR);
        } else if (iM18650o == 9) {
            str = m18651o0('\"');
        } else if (iM18650o == 11) {
            str = this.f16059r;
            this.f16059r = null;
        } else if (iM18650o == 15) {
            str = Long.toString(this.f16057p);
        } else {
            if (iM18650o != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + m18638S());
            }
            str = new String(this.f16051j, this.f16052k, this.f16058q);
            this.f16052k += this.f16058q;
        }
        this.f16056o = 0;
        int[] iArr = this.f16063v;
        int i9 = this.f16061t - 1;
        iArr[i9] = iArr[i9] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: s0 */
    public final String m18653s0() throws IOException {
        String string;
        StringBuilder sb = null;
        int i9 = 0;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = this.f16052k;
                if (i11 + i10 < this.f16053l) {
                    char c9 = this.f16051j[i11 + i10];
                    if (c9 != '\t' && c9 != '\n' && c9 != '\f' && c9 != '\r' && c9 != ' ') {
                        if (c9 != '#') {
                            if (c9 != ',') {
                                if (c9 != '/' && c9 != '=') {
                                    if (c9 != '{' && c9 != '}' && c9 != ':') {
                                        if (c9 != ';') {
                                            switch (c9) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m18646i();
                    }
                    i9 = i10;
                } else if (i10 >= this.f16051j.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i10, 16));
                    }
                    sb.append(this.f16051j, this.f16052k, i10);
                    this.f16052k += i10;
                    if (!m18627B(1)) {
                    }
                } else if (!m18627B(i10 + 1)) {
                    i9 = i10;
                }
                if (sb == null) {
                    string = new String(this.f16051j, this.f16052k, i9);
                } else {
                    sb.append(this.f16051j, this.f16052k, i9);
                    string = sb.toString();
                }
                this.f16052k += i9;
                return string;
            }
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m18638S();
    }

    /* JADX INFO: renamed from: u */
    public void m18654u() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + m18638S());
        }
        int i9 = this.f16061t;
        this.f16061t = i9 - 1;
        int[] iArr = this.f16063v;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f16056o = 0;
    }

    /* JADX INFO: renamed from: v0 */
    public final int m18655v0() {
        String str;
        String str2;
        int i9;
        char c9 = this.f16051j[this.f16052k];
        if (c9 == 't' || c9 == 'T') {
            str = "true";
            str2 = "TRUE";
            i9 = 5;
        } else if (c9 == 'f' || c9 == 'F') {
            str = "false";
            str2 = "FALSE";
            i9 = 6;
        } else {
            if (c9 != 'n' && c9 != 'N') {
                return 0;
            }
            str = "null";
            str2 = ActionConst.NULL;
            i9 = 7;
        }
        int length = str.length();
        for (int i10 = 1; i10 < length; i10++) {
            if (this.f16052k + i10 >= this.f16053l && !m18627B(i10 + 1)) {
                return 0;
            }
            char c10 = this.f16051j[this.f16052k + i10];
            if (c10 != str.charAt(i10) && c10 != str2.charAt(i10)) {
                return 0;
            }
        }
        if ((this.f16052k + length < this.f16053l || m18627B(length + 1)) && m18633N(this.f16051j[this.f16052k + length])) {
            return 0;
        }
        this.f16052k += length;
        this.f16056o = i9;
        return i9;
    }

    /* JADX INFO: renamed from: w */
    public void m18656w() throws IOException {
        int i9 = 0;
        do {
            int iM18650o = this.f16056o;
            if (iM18650o == 0) {
                iM18650o = m18650o();
            }
            if (iM18650o == 3) {
                m18628D0(1);
            } else {
                if (iM18650o == 1) {
                    m18628D0(3);
                } else if (iM18650o == 4 || iM18650o == 2) {
                    this.f16061t--;
                    i9--;
                } else if (iM18650o == 14 || iM18650o == 10) {
                    m18636O0();
                } else if (iM18650o == 8 || iM18650o == 12) {
                    m18631L0(CoreConstants.SINGLE_QUOTE_CHAR);
                } else if (iM18650o == 9 || iM18650o == 13) {
                    m18631L0('\"');
                } else if (iM18650o == 16) {
                    this.f16052k += this.f16058q;
                }
                this.f16056o = 0;
            }
            i9++;
            this.f16056o = 0;
        } while (i9 != 0);
        int[] iArr = this.f16063v;
        int i10 = this.f16061t;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f16062u[i10 - 1] = "null";
    }

    /* JADX INFO: renamed from: x0 */
    public long m18657x0() throws IOException {
        int iM18650o = this.f16056o;
        if (iM18650o == 0) {
            iM18650o = m18650o();
        }
        if (iM18650o == 15) {
            this.f16056o = 0;
            int[] iArr = this.f16063v;
            int i9 = this.f16061t - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f16057p;
        }
        if (iM18650o == 16) {
            this.f16059r = new String(this.f16051j, this.f16052k, this.f16058q);
            this.f16052k += this.f16058q;
        } else {
            if (iM18650o != 8 && iM18650o != 9 && iM18650o != 10) {
                throw new IllegalStateException("Expected a long but was " + peek() + m18638S());
            }
            if (iM18650o == 10) {
                this.f16059r = m18653s0();
            } else {
                this.f16059r = m18651o0(iM18650o == 8 ? CoreConstants.SINGLE_QUOTE_CHAR : '\"');
            }
            try {
                long j9 = Long.parseLong(this.f16059r);
                this.f16056o = 0;
                int[] iArr2 = this.f16063v;
                int i10 = this.f16061t - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return j9;
            } catch (NumberFormatException unused) {
            }
        }
        this.f16056o = 11;
        double d9 = Double.parseDouble(this.f16059r);
        long j10 = (long) d9;
        if (j10 != d9) {
            throw new NumberFormatException("Expected a long but was " + this.f16059r + m18638S());
        }
        this.f16059r = null;
        this.f16056o = 0;
        int[] iArr3 = this.f16063v;
        int i11 = this.f16061t - 1;
        iArr3[i11] = iArr3[i11] + 1;
        return j10;
    }
}
