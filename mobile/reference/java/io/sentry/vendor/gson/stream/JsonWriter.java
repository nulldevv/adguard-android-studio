package io.sentry.vendor.gson.stream;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.vendor.gson.stream.c, reason: use source file name */
/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public class JsonWriter implements Closeable, Flushable {

    /* JADX INFO: renamed from: q */
    public static final String[] f35916q = new String[128];

    /* JADX INFO: renamed from: r */
    public static final String[] f35917r;

    /* JADX INFO: renamed from: e */
    public final Writer f35918e;

    /* JADX INFO: renamed from: i */
    public int[] f35919i = new int[32];

    /* JADX INFO: renamed from: j */
    public int f35920j = 0;

    /* JADX INFO: renamed from: k */
    public String f35921k;

    /* JADX INFO: renamed from: l */
    public String f35922l;

    /* JADX INFO: renamed from: m */
    public boolean f35923m;

    /* JADX INFO: renamed from: n */
    public boolean f35924n;

    /* JADX INFO: renamed from: o */
    public String f35925o;

    /* JADX INFO: renamed from: p */
    public boolean f35926p;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f35916q[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f35916q;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f35917r = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m32860s0(6);
        this.f35922l = ":";
        this.f35926p = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f35918e = writer;
    }

    /* JADX INFO: renamed from: D */
    public JsonWriter m32838D() {
        return m32861v(1, 2, ']');
    }

    /* JADX INFO: renamed from: E0 */
    public final void m32839E0(String str) {
        if (str.length() == 0) {
            this.f35921k = null;
            this.f35922l = ":";
        } else {
            this.f35921k = str;
            this.f35922l = ": ";
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: I0 */
    public final void m32840I0(String str) throws IOException {
        String str2;
        String[] strArr = this.f35924n ? f35917r : f35916q;
        this.f35918e.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f35918e.write(str, i10, i11 - i10);
                    }
                    this.f35918e.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f35918e.write(str, i10, i11 - i10);
                }
                this.f35918e.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f35918e.write(str, i10, length - i10);
        }
        this.f35918e.write(34);
    }

    /* JADX INFO: renamed from: K */
    public JsonWriter m32841K() {
        return m32861v(3, 5, CoreConstants.CURLY_RIGHT);
    }

    /* JADX INFO: renamed from: N */
    public JsonWriter m32842N(String str) throws IOException {
        if (str == null) {
            return m32853f0();
        }
        m32850V0();
        m32855i();
        this.f35918e.append((CharSequence) str);
        return this;
    }

    /* JADX INFO: renamed from: P0 */
    public JsonWriter m32843P0(double d10) throws IOException {
        m32850V0();
        if (this.f35923m || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            m32855i();
            this.f35918e.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    /* JADX INFO: renamed from: Q0 */
    public JsonWriter m32844Q0(long j10) throws IOException {
        m32850V0();
        m32855i();
        this.f35918e.write(Long.toString(j10));
        return this;
    }

    /* JADX INFO: renamed from: R */
    public JsonWriter m32845R(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f35925o != null) {
            throw new IllegalStateException();
        }
        if (this.f35920j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f35925o = str;
        return this;
    }

    /* JADX INFO: renamed from: R0 */
    public JsonWriter m32846R0(Boolean bool) throws IOException {
        if (bool == null) {
            return m32853f0();
        }
        m32850V0();
        m32855i();
        this.f35918e.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public JsonWriter m32847S0(Number number) throws IOException {
        if (number == null) {
            return m32853f0();
        }
        m32850V0();
        String string = number.toString();
        if (this.f35923m || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            m32855i();
            this.f35918e.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* JADX INFO: renamed from: T0 */
    public JsonWriter m32848T0(String str) throws IOException {
        if (str == null) {
            return m32853f0();
        }
        m32850V0();
        m32855i();
        m32840I0(str);
        return this;
    }

    /* JADX INFO: renamed from: U0 */
    public JsonWriter m32849U0(boolean z9) throws IOException {
        m32850V0();
        m32855i();
        this.f35918e.write(z9 ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m32850V0() throws IOException {
        if (this.f35925o != null) {
            m32852f();
            m32840I0(this.f35925o);
            this.f35925o = null;
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m32851X() throws IOException {
        if (this.f35921k == null) {
            return;
        }
        this.f35918e.write(10);
        int i10 = this.f35920j;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f35918e.write(this.f35921k);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f35918e.close();
        int i10 = this.f35920j;
        if (i10 > 1 || (i10 == 1 && this.f35919i[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f35920j = 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m32852f() throws IOException {
        int iM32859p0 = m32859p0();
        if (iM32859p0 == 5) {
            this.f35918e.write(44);
        } else if (iM32859p0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m32851X();
        m32862x0(4);
    }

    /* JADX INFO: renamed from: f0 */
    public JsonWriter m32853f0() throws IOException {
        if (this.f35925o != null) {
            if (!this.f35926p) {
                this.f35925o = null;
                return this;
            }
            m32850V0();
        }
        m32855i();
        this.f35918e.write("null");
        return this;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f35920j == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f35918e.flush();
    }

    /* JADX INFO: renamed from: h */
    public final void m32854h(boolean z9) {
        this.f35923m = z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m32855i() throws IOException {
        int iM32859p0 = m32859p0();
        if (iM32859p0 == 1) {
            m32862x0(2);
            m32851X();
            return;
        }
        if (iM32859p0 == 2) {
            this.f35918e.append(CoreConstants.COMMA_CHAR);
            m32851X();
        } else {
            if (iM32859p0 == 4) {
                this.f35918e.append((CharSequence) this.f35922l);
                m32862x0(5);
                return;
            }
            if (iM32859p0 != 6) {
                if (iM32859p0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f35923m) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m32862x0(7);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final JsonWriter m32856l0(int i10, char c10) throws IOException {
        m32855i();
        m32860s0(i10);
        this.f35918e.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public JsonWriter m32857n() throws IOException {
        m32850V0();
        return m32856l0(1, '[');
    }

    /* JADX INFO: renamed from: p */
    public JsonWriter m32858p() throws IOException {
        m32850V0();
        return m32856l0(3, CoreConstants.CURLY_LEFT);
    }

    /* JADX INFO: renamed from: p0 */
    public final int m32859p0() {
        int i10 = this.f35920j;
        if (i10 != 0) {
            return this.f35919i[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: s0 */
    public final void m32860s0(int i10) {
        int i11 = this.f35920j;
        int[] iArr = this.f35919i;
        if (i11 == iArr.length) {
            this.f35919i = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f35919i;
        int i12 = this.f35920j;
        this.f35920j = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: v */
    public final JsonWriter m32861v(int i10, int i11, char c10) throws IOException {
        int iM32859p0 = m32859p0();
        if (iM32859p0 != i11 && iM32859p0 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f35925o != null) {
            throw new IllegalStateException("Dangling name: " + this.f35925o);
        }
        this.f35920j--;
        if (iM32859p0 == i11) {
            m32851X();
        }
        this.f35918e.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m32862x0(int i10) {
        this.f35919i[this.f35920j - 1] = i10;
    }
}
