package org.jsoup.parser;

import androidx.core.app.FrameMetricsAggregator;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;
import p369i9.UncheckedIOException;
import p380j9.Validate;

/* JADX INFO: renamed from: org.jsoup.parser.a, reason: use source file name */
/* JADX INFO: compiled from: CharacterReader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CharacterReader {

    /* JADX INFO: renamed from: a */
    public char[] f38877a;

    /* JADX INFO: renamed from: b */
    public Reader f38878b;

    /* JADX INFO: renamed from: c */
    public int f38879c;

    /* JADX INFO: renamed from: d */
    public int f38880d;

    /* JADX INFO: renamed from: e */
    public int f38881e;

    /* JADX INFO: renamed from: f */
    public int f38882f;

    /* JADX INFO: renamed from: g */
    public int f38883g;

    /* JADX INFO: renamed from: h */
    public String[] f38884h;

    /* JADX INFO: renamed from: i */
    public boolean f38885i;

    public CharacterReader(Reader reader, int i10) {
        this.f38883g = -1;
        this.f38884h = new String[512];
        Validate.m33220j(reader);
        Validate.m33214d(reader.markSupported());
        this.f38878b = reader;
        this.f38877a = new char[i10 > 32768 ? 32768 : i10];
        m36882b();
    }

    /* JADX INFO: renamed from: I */
    public static boolean m36868I(char[] cArr, int i10, int i11, String str) {
        if (i11 != str.length()) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            if (i11 == 0) {
                return true;
            }
            int i14 = i10 + 1;
            int i15 = i12 + 1;
            if (cArr[i10] != str.charAt(i12)) {
                return false;
            }
            i10 = i14;
            i11 = i13;
            i12 = i15;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m36869c(char[] cArr, String[] strArr, int i10, int i11) {
        if (i11 > 12) {
            return new String(cArr, i10, i11);
        }
        if (i11 < 1) {
            return "";
        }
        int i12 = i11 * 31;
        int i13 = 0;
        int i14 = i10;
        while (i13 < i11) {
            i12 = (i12 * 31) + cArr[i14];
            i13++;
            i14++;
        }
        int i15 = i12 & FrameMetricsAggregator.EVERY_DURATION;
        String str = strArr[i15];
        if (str == null) {
            String str2 = new String(cArr, i10, i11);
            strArr[i15] = str2;
            return str2;
        }
        if (m36868I(cArr, i10, i11, str)) {
            return str;
        }
        String str3 = new String(cArr, i10, i11);
        strArr[i15] = str3;
        return str3;
    }

    /* JADX INFO: renamed from: A */
    public boolean m36870A(char... cArr) {
        if (m36899t()) {
            return false;
        }
        m36882b();
        char c10 = this.f38877a[this.f38881e];
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public boolean m36871B(char[] cArr) {
        m36882b();
        return !m36899t() && Arrays.binarySearch(cArr, this.f38877a[this.f38881e]) >= 0;
    }

    /* JADX INFO: renamed from: C */
    public boolean m36872C() {
        char c10;
        return !m36899t() && (c10 = this.f38877a[this.f38881e]) >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: D */
    public boolean m36873D(String str) {
        m36882b();
        int length = str.length();
        if (length > this.f38879c - this.f38881e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.toUpperCase(str.charAt(i10)) != Character.toUpperCase(this.f38877a[this.f38881e + i10])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m36874E() {
        if (m36899t()) {
            return false;
        }
        char c10 = this.f38877a[this.f38881e];
        return (c10 >= 'A' && c10 <= 'Z') || (c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10);
    }

    /* JADX INFO: renamed from: F */
    public int m36875F(char c10) {
        m36882b();
        for (int i10 = this.f38881e; i10 < this.f38879c; i10++) {
            if (c10 == this.f38877a[i10]) {
                return i10 - this.f38881e;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    public int m36876G(CharSequence charSequence) {
        m36882b();
        char cCharAt = charSequence.charAt(0);
        int i10 = this.f38881e;
        while (i10 < this.f38879c) {
            if (cCharAt != this.f38877a[i10]) {
                do {
                    i10++;
                    if (i10 >= this.f38879c) {
                        break;
                    }
                } while (cCharAt != this.f38877a[i10]);
            }
            int i11 = i10 + 1;
            int length = (charSequence.length() + i11) - 1;
            int i12 = this.f38879c;
            if (i10 < i12 && length <= i12) {
                int i13 = i11;
                for (int i14 = 1; i13 < length && charSequence.charAt(i14) == this.f38877a[i13]; i14++) {
                    i13++;
                }
                if (i13 == length) {
                    return i10 - this.f38881e;
                }
            }
            i10 = i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: H */
    public int m36877H() {
        return this.f38882f + this.f38881e;
    }

    /* JADX INFO: renamed from: J */
    public void m36878J() {
        int i10 = this.f38883g;
        if (i10 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f38881e = i10;
        m36880L();
    }

    /* JADX INFO: renamed from: K */
    public void m36879K() {
        int i10 = this.f38881e;
        if (i10 < 1) {
            throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
        }
        this.f38881e = i10 - 1;
    }

    /* JADX INFO: renamed from: L */
    public void m36880L() {
        this.f38883g = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m36881a() {
        this.f38881e++;
    }

    /* JADX INFO: renamed from: b */
    public final void m36882b() {
        int i10;
        int i11;
        boolean z9;
        if (this.f38885i || (i10 = this.f38881e) < this.f38880d) {
            return;
        }
        int i12 = this.f38883g;
        if (i12 != -1) {
            i11 = i10 - i12;
            i10 = i12;
        } else {
            i11 = 0;
        }
        try {
            long j10 = i10;
            long jSkip = this.f38878b.skip(j10);
            this.f38878b.mark(32768);
            int i13 = 0;
            while (true) {
                z9 = true;
                if (i13 > 1024) {
                    break;
                }
                Reader reader = this.f38878b;
                char[] cArr = this.f38877a;
                int i14 = reader.read(cArr, i13, cArr.length - i13);
                if (i14 == -1) {
                    this.f38885i = true;
                }
                if (i14 <= 0) {
                    break;
                } else {
                    i13 += i14;
                }
            }
            this.f38878b.reset();
            if (i13 > 0) {
                if (jSkip != j10) {
                    z9 = false;
                }
                Validate.m33214d(z9);
                this.f38879c = i13;
                this.f38882f += i10;
                this.f38881e = i11;
                if (this.f38883g != -1) {
                    this.f38883g = 0;
                }
                if (i13 > 24576) {
                    i13 = 24576;
                }
                this.f38880d = i13;
            }
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public void m36883d() {
        Reader reader = this.f38878b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } finally {
            this.f38878b = null;
            this.f38877a = null;
            this.f38884h = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public char m36884e() {
        m36882b();
        char c10 = m36900u() ? (char) 65535 : this.f38877a[this.f38881e];
        this.f38881e++;
        return c10;
    }

    /* JADX INFO: renamed from: f */
    public String m36885f() {
        int i10 = this.f38881e;
        int i11 = this.f38879c;
        char[] cArr = this.f38877a;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            if (c10 == 0 || c10 == '&' || c10 == '<') {
                break;
            }
            i12++;
        }
        this.f38881e = i12;
        return i12 > i10 ? m36869c(this.f38877a, this.f38884h, i10, i12 - i10) : "";
    }

    /* JADX INFO: renamed from: g */
    public String m36886g() {
        int i10;
        char c10;
        m36882b();
        int i11 = this.f38881e;
        while (true) {
            i10 = this.f38881e;
            if (i10 >= this.f38879c || (c10 = this.f38877a[i10]) < '0' || c10 > '9') {
                break;
            }
            this.f38881e = i10 + 1;
        }
        return m36869c(this.f38877a, this.f38884h, i11, i10 - i11);
    }

    /* JADX INFO: renamed from: h */
    public String m36887h() {
        int i10;
        char c10;
        m36882b();
        int i11 = this.f38881e;
        while (true) {
            i10 = this.f38881e;
            if (i10 >= this.f38879c || (((c10 = this.f38877a[i10]) < '0' || c10 > '9') && ((c10 < 'A' || c10 > 'F') && (c10 < 'a' || c10 > 'f')))) {
                break;
            }
            this.f38881e = i10 + 1;
        }
        return m36869c(this.f38877a, this.f38884h, i11, i10 - i11);
    }

    /* JADX INFO: renamed from: i */
    public String m36888i() {
        char c10;
        m36882b();
        int i10 = this.f38881e;
        while (true) {
            int i11 = this.f38881e;
            if (i11 >= this.f38879c || (((c10 = this.f38877a[i11]) < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !Character.isLetter(c10)))) {
                break;
            }
            this.f38881e++;
        }
        return m36869c(this.f38877a, this.f38884h, i10, this.f38881e - i10);
    }

    /* JADX INFO: renamed from: j */
    public String m36889j() {
        char c10;
        m36882b();
        int i10 = this.f38881e;
        while (true) {
            int i11 = this.f38881e;
            if (i11 >= this.f38879c || (((c10 = this.f38877a[i11]) < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !Character.isLetter(c10)))) {
                break;
            }
            this.f38881e++;
        }
        while (!m36900u()) {
            char[] cArr = this.f38877a;
            int i12 = this.f38881e;
            char c11 = cArr[i12];
            if (c11 < '0' || c11 > '9') {
                break;
            }
            this.f38881e = i12 + 1;
        }
        return m36869c(this.f38877a, this.f38884h, i10, this.f38881e - i10);
    }

    /* JADX INFO: renamed from: k */
    public String m36890k() {
        int i10 = this.f38881e;
        int i11 = this.f38879c;
        char[] cArr = this.f38877a;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            if (c10 == 0 || c10 == '<') {
                break;
            }
            i12++;
        }
        this.f38881e = i12;
        return i12 > i10 ? m36869c(this.f38877a, this.f38884h, i10, i12 - i10) : "";
    }

    /* JADX INFO: renamed from: l */
    public String m36891l() {
        m36882b();
        int i10 = this.f38881e;
        int i11 = this.f38879c;
        char[] cArr = this.f38877a;
        int i12 = i10;
        while (i12 < i11) {
            char c10 = cArr[i12];
            if (c10 == 0 || c10 == ' ' || c10 == '/' || c10 == '<' || c10 == '>' || c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r') {
                break;
            }
            i12++;
        }
        this.f38881e = i12;
        return i12 > i10 ? m36869c(this.f38877a, this.f38884h, i10, i12 - i10) : "";
    }

    /* JADX INFO: renamed from: m */
    public String m36892m(char c10) {
        int iM36875F = m36875F(c10);
        if (iM36875F == -1) {
            return m36896q();
        }
        String strM36869c = m36869c(this.f38877a, this.f38884h, this.f38881e, iM36875F);
        this.f38881e += iM36875F;
        return strM36869c;
    }

    /* JADX INFO: renamed from: n */
    public String m36893n(String str) {
        int iM36876G = m36876G(str);
        if (iM36876G != -1) {
            String strM36869c = m36869c(this.f38877a, this.f38884h, this.f38881e, iM36876G);
            this.f38881e += iM36876G;
            return strM36869c;
        }
        if (this.f38879c - this.f38881e < str.length()) {
            return m36896q();
        }
        int length = (this.f38879c - str.length()) + 1;
        char[] cArr = this.f38877a;
        String[] strArr = this.f38884h;
        int i10 = this.f38881e;
        String strM36869c2 = m36869c(cArr, strArr, i10, length - i10);
        this.f38881e = length;
        return strM36869c2;
    }

    /* JADX INFO: renamed from: o */
    public String m36894o(char... cArr) {
        m36882b();
        int i10 = this.f38881e;
        int i11 = this.f38879c;
        char[] cArr2 = this.f38877a;
        int i12 = i10;
        loop0: while (i12 < i11) {
            for (char c10 : cArr) {
                if (cArr2[i12] == c10) {
                    break loop0;
                }
            }
            i12++;
        }
        this.f38881e = i12;
        return i12 > i10 ? m36869c(this.f38877a, this.f38884h, i10, i12 - i10) : "";
    }

    /* JADX INFO: renamed from: p */
    public String m36895p(char... cArr) {
        m36882b();
        int i10 = this.f38881e;
        int i11 = this.f38879c;
        char[] cArr2 = this.f38877a;
        int i12 = i10;
        while (i12 < i11 && Arrays.binarySearch(cArr, cArr2[i12]) < 0) {
            i12++;
        }
        this.f38881e = i12;
        return i12 > i10 ? m36869c(this.f38877a, this.f38884h, i10, i12 - i10) : "";
    }

    /* JADX INFO: renamed from: q */
    public String m36896q() {
        m36882b();
        char[] cArr = this.f38877a;
        String[] strArr = this.f38884h;
        int i10 = this.f38881e;
        String strM36869c = m36869c(cArr, strArr, i10, this.f38879c - i10);
        this.f38881e = this.f38879c;
        return strM36869c;
    }

    /* JADX INFO: renamed from: r */
    public boolean m36897r(String str) {
        Locale locale = Locale.ENGLISH;
        return m36876G(str.toLowerCase(locale)) > -1 || m36876G(str.toUpperCase(locale)) > -1;
    }

    /* JADX INFO: renamed from: s */
    public char m36898s() {
        m36882b();
        if (m36900u()) {
            return (char) 65535;
        }
        return this.f38877a[this.f38881e];
    }

    /* JADX INFO: renamed from: t */
    public boolean m36899t() {
        m36882b();
        return this.f38881e >= this.f38879c;
    }

    public String toString() {
        int i10 = this.f38879c;
        int i11 = this.f38881e;
        return i10 - i11 < 0 ? "" : new String(this.f38877a, i11, i10 - i11);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m36900u() {
        return this.f38881e >= this.f38879c;
    }

    /* JADX INFO: renamed from: v */
    public void m36901v() {
        if (this.f38879c - this.f38881e < 1024) {
            this.f38880d = 0;
        }
        m36882b();
        this.f38883g = this.f38881e;
    }

    /* JADX INFO: renamed from: w */
    public boolean m36902w(String str) {
        m36882b();
        if (!m36905z(str)) {
            return false;
        }
        this.f38881e += str.length();
        return true;
    }

    /* JADX INFO: renamed from: x */
    public boolean m36903x(String str) {
        if (!m36873D(str)) {
            return false;
        }
        this.f38881e += str.length();
        return true;
    }

    /* JADX INFO: renamed from: y */
    public boolean m36904y(char c10) {
        return !m36899t() && this.f38877a[this.f38881e] == c10;
    }

    /* JADX INFO: renamed from: z */
    public boolean m36905z(String str) {
        m36882b();
        int length = str.length();
        if (length > this.f38879c - this.f38881e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != this.f38877a[this.f38881e + i10]) {
                return false;
            }
        }
        return true;
    }

    public CharacterReader(Reader reader) {
        this(reader, 32768);
    }

    public CharacterReader(String str) {
        this(new StringReader(str), str.length());
    }
}
