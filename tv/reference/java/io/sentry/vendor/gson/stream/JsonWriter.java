package io.sentry.vendor.gson.stream;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.vendor.gson.stream.c, reason: use source file name */
/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public class JsonWriter implements Closeable, Flushable {

    /* JADX INFO: renamed from: q */
    public static final String[] f16064q = new String[128];

    /* JADX INFO: renamed from: r */
    public static final String[] f16065r;

    /* JADX INFO: renamed from: e */
    public final Writer f16066e;

    /* JADX INFO: renamed from: i */
    public int[] f16067i = new int[32];

    /* JADX INFO: renamed from: j */
    public int f16068j = 0;

    /* JADX INFO: renamed from: k */
    public String f16069k;

    /* JADX INFO: renamed from: l */
    public String f16070l;

    /* JADX INFO: renamed from: m */
    public boolean f16071m;

    /* JADX INFO: renamed from: n */
    public boolean f16072n;

    /* JADX INFO: renamed from: o */
    public String f16073o;

    /* JADX INFO: renamed from: p */
    public boolean f16074p;

    static {
        for (int i9 = 0; i9 <= 31; i9++) {
            f16064q[i9] = String.format("\\u%04x", Integer.valueOf(i9));
        }
        String[] strArr = f16064q;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f16065r = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m18680s0(6);
        this.f16070l = ":";
        this.f16074p = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f16066e = writer;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m18658A0(String str) {
        if (str.length() == 0) {
            this.f16069k = null;
            this.f16070l = ":";
        } else {
            this.f16069k = str;
            this.f16070l = ": ";
        }
    }

    /* JADX INFO: renamed from: B */
    public JsonWriter m18659B() {
        return m18681u(1, 2, ']');
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: D0 */
    public final void m18660D0(String str) throws IOException {
        String str2;
        String[] strArr = this.f16072n ? f16065r : f16064q;
        this.f16066e.write(34);
        int length = str.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i9 < i10) {
                        this.f16066e.write(str, i9, i10 - i9);
                    }
                    this.f16066e.write(str2);
                    i9 = i10 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i9 < i10) {
                    this.f16066e.write(str, i9, i10 - i9);
                }
                this.f16066e.write(str2);
                i9 = i10 + 1;
            }
        }
        if (i9 < length) {
            this.f16066e.write(str, i9, length - i9);
        }
        this.f16066e.write(34);
    }

    /* JADX INFO: renamed from: H0 */
    public JsonWriter m18661H0(double d9) throws IOException {
        m18669Q0();
        if (this.f16071m || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
            m18676i();
            this.f16066e.append((CharSequence) Double.toString(d9));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d9);
    }

    /* JADX INFO: renamed from: J */
    public JsonWriter m18662J() {
        return m18681u(3, 5, CoreConstants.CURLY_RIGHT);
    }

    /* JADX INFO: renamed from: L0 */
    public JsonWriter m18663L0(long j9) throws IOException {
        m18669Q0();
        m18676i();
        this.f16066e.write(Long.toString(j9));
        return this;
    }

    /* JADX INFO: renamed from: M0 */
    public JsonWriter m18664M0(Boolean bool) throws IOException {
        if (bool == null) {
            return m18672W();
        }
        m18669Q0();
        m18676i();
        this.f16066e.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: N */
    public JsonWriter m18665N(String str) throws IOException {
        if (str == null) {
            return m18672W();
        }
        m18669Q0();
        m18676i();
        this.f16066e.append((CharSequence) str);
        return this;
    }

    /* JADX INFO: renamed from: N0 */
    public JsonWriter m18666N0(Number number) throws IOException {
        if (number == null) {
            return m18672W();
        }
        m18669Q0();
        String string = number.toString();
        if (this.f16071m || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            m18676i();
            this.f16066e.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* JADX INFO: renamed from: O0 */
    public JsonWriter m18667O0(String str) throws IOException {
        if (str == null) {
            return m18672W();
        }
        m18669Q0();
        m18676i();
        m18660D0(str);
        return this;
    }

    /* JADX INFO: renamed from: P0 */
    public JsonWriter m18668P0(boolean z9) throws IOException {
        m18669Q0();
        m18676i();
        this.f16066e.write(z9 ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m18669Q0() throws IOException {
        if (this.f16073o != null) {
            m18673f();
            m18660D0(this.f16073o);
            this.f16073o = null;
        }
    }

    /* JADX INFO: renamed from: S */
    public JsonWriter m18670S(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f16073o != null) {
            throw new IllegalStateException();
        }
        if (this.f16068j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f16073o = str;
        return this;
    }

    /* JADX INFO: renamed from: T */
    public final void m18671T() throws IOException {
        if (this.f16069k == null) {
            return;
        }
        this.f16066e.write(10);
        int i9 = this.f16068j;
        for (int i10 = 1; i10 < i9; i10++) {
            this.f16066e.write(this.f16069k);
        }
    }

    /* JADX INFO: renamed from: W */
    public JsonWriter m18672W() throws IOException {
        if (this.f16073o != null) {
            if (!this.f16074p) {
                this.f16073o = null;
                return this;
            }
            m18669Q0();
        }
        m18676i();
        this.f16066e.write("null");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16066e.close();
        int i9 = this.f16068j;
        if (i9 > 1 || (i9 == 1 && this.f16067i[i9 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f16068j = 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m18673f() throws IOException {
        int iM18679o0 = m18679o0();
        if (iM18679o0 == 5) {
            this.f16066e.write(44);
        } else if (iM18679o0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m18671T();
        m18682v0(4);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f16068j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f16066e.flush();
    }

    /* JADX INFO: renamed from: g0 */
    public final JsonWriter m18674g0(int i9, char c9) throws IOException {
        m18676i();
        m18680s0(i9);
        this.f16066e.write(c9);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m18675h(boolean z9) {
        this.f16071m = z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m18676i() throws IOException {
        int iM18679o0 = m18679o0();
        if (iM18679o0 == 1) {
            m18682v0(2);
            m18671T();
            return;
        }
        if (iM18679o0 == 2) {
            this.f16066e.append(CoreConstants.COMMA_CHAR);
            m18671T();
        } else {
            if (iM18679o0 == 4) {
                this.f16066e.append((CharSequence) this.f16070l);
                m18682v0(5);
                return;
            }
            if (iM18679o0 != 6) {
                if (iM18679o0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f16071m) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m18682v0(7);
        }
    }

    /* JADX INFO: renamed from: m */
    public JsonWriter m18677m() throws IOException {
        m18669Q0();
        return m18674g0(1, '[');
    }

    /* JADX INFO: renamed from: o */
    public JsonWriter m18678o() throws IOException {
        m18669Q0();
        return m18674g0(3, CoreConstants.CURLY_LEFT);
    }

    /* JADX INFO: renamed from: o0 */
    public final int m18679o0() {
        int i9 = this.f16068j;
        if (i9 != 0) {
            return this.f16067i[i9 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: s0 */
    public final void m18680s0(int i9) {
        int i10 = this.f16068j;
        int[] iArr = this.f16067i;
        if (i10 == iArr.length) {
            this.f16067i = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.f16067i;
        int i11 = this.f16068j;
        this.f16068j = i11 + 1;
        iArr2[i11] = i9;
    }

    /* JADX INFO: renamed from: u */
    public final JsonWriter m18681u(int i9, int i10, char c9) throws IOException {
        int iM18679o0 = m18679o0();
        if (iM18679o0 != i10 && iM18679o0 != i9) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f16073o != null) {
            throw new IllegalStateException("Dangling name: " + this.f16073o);
        }
        this.f16068j--;
        if (iM18679o0 == i10) {
            m18671T();
        }
        this.f16066e.write(c9);
        return this;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m18682v0(int i9) {
        this.f16067i[this.f16068j - 1] = i9;
    }
}
