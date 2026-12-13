package org.jsoup.parser;

import ch.qos.logback.core.CoreConstants;
import p380j9.Validate;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: org.jsoup.parser.j, reason: use source file name */
/* JADX INFO: compiled from: TokenQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public class TokenQueue {

    /* JADX INFO: renamed from: a */
    public String f38991a;

    /* JADX INFO: renamed from: b */
    public int f38992b = 0;

    public TokenQueue(String str) {
        Validate.m33220j(str);
        this.f38991a = str;
    }

    /* JADX INFO: renamed from: s */
    public static String m37053s(String str) {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i10 = 0;
        char c10 = 0;
        while (i10 < length) {
            char c11 = charArray[i10];
            if (c11 != '\\') {
                sbM34192b.append(c11);
            } else if (c10 != 0 && c10 == '\\') {
                sbM34192b.append(c11);
            }
            i10++;
            c10 = c11;
        }
        return StringUtil2.m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: a */
    public String m37054a(char c10, char c11) {
        char c12 = 0;
        int i10 = -1;
        int i11 = -1;
        boolean z9 = false;
        boolean z10 = false;
        int i12 = 0;
        while (!m37063j()) {
            char cM37056c = m37056c();
            if (c12 == 0 || c12 != '\\') {
                if (cM37056c == '\'' && cM37056c != c10 && !z9) {
                    z10 = !z10;
                } else if (cM37056c == '\"' && cM37056c != c10 && !z10) {
                    z9 = !z9;
                }
                if (!z10 && !z9) {
                    if (cM37056c == c10) {
                        i12++;
                        if (i10 == -1) {
                            i10 = this.f38992b;
                        }
                    } else if (cM37056c == c11) {
                        i12--;
                    }
                    if (i12 > 0 && c12 != 0) {
                        i11 = this.f38992b;
                    }
                    c12 = cM37056c;
                }
            } else {
                if (i12 > 0) {
                    i11 = this.f38992b;
                }
                c12 = cM37056c;
            }
            if (i12 <= 0) {
                break;
            }
        }
        String strSubstring = i11 >= 0 ? this.f38991a.substring(i10, i11) : "";
        if (i12 > 0) {
            Validate.m33211a("Did not find balanced marker at '" + strSubstring + "'");
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public String m37055b(String str) {
        String strM37060g = m37060g(str);
        m37064k(str);
        return strM37060g;
    }

    /* JADX INFO: renamed from: c */
    public char m37056c() {
        String str = this.f38991a;
        int i10 = this.f38992b;
        this.f38992b = i10 + 1;
        return str.charAt(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m37057d(String str) {
        if (!m37065l(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > m37071r()) {
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        this.f38992b += length;
    }

    /* JADX INFO: renamed from: e */
    public String m37058e() {
        int i10 = this.f38992b;
        while (!m37063j() && (m37069p() || m37066m(CoreConstants.DASH_CHAR, '_'))) {
            this.f38992b++;
        }
        return this.f38991a.substring(i10, this.f38992b);
    }

    /* JADX INFO: renamed from: f */
    public String m37059f() {
        int i10 = this.f38992b;
        while (!m37063j() && (m37069p() || m37067n("*|", "|", "_", "-"))) {
            this.f38992b++;
        }
        return this.f38991a.substring(i10, this.f38992b);
    }

    /* JADX INFO: renamed from: g */
    public String m37060g(String str) {
        int iIndexOf = this.f38991a.indexOf(str, this.f38992b);
        if (iIndexOf == -1) {
            return m37070q();
        }
        String strSubstring = this.f38991a.substring(this.f38992b, iIndexOf);
        this.f38992b += strSubstring.length();
        return strSubstring;
    }

    /* JADX INFO: renamed from: h */
    public String m37061h(String... strArr) {
        int i10 = this.f38992b;
        while (!m37063j() && !m37067n(strArr)) {
            this.f38992b++;
        }
        return this.f38991a.substring(i10, this.f38992b);
    }

    /* JADX INFO: renamed from: i */
    public boolean m37062i() {
        boolean z9 = false;
        while (m37068o()) {
            this.f38992b++;
            z9 = true;
        }
        return z9;
    }

    /* JADX INFO: renamed from: j */
    public boolean m37063j() {
        return m37071r() == 0;
    }

    /* JADX INFO: renamed from: k */
    public boolean m37064k(String str) {
        if (!m37065l(str)) {
            return false;
        }
        this.f38992b += str.length();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public boolean m37065l(String str) {
        return this.f38991a.regionMatches(true, this.f38992b, str, 0, str.length());
    }

    /* JADX INFO: renamed from: m */
    public boolean m37066m(char... cArr) {
        if (m37063j()) {
            return false;
        }
        for (char c10 : cArr) {
            if (this.f38991a.charAt(this.f38992b) == c10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m37067n(String... strArr) {
        for (String str : strArr) {
            if (m37065l(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean m37068o() {
        return !m37063j() && StringUtil2.m34199i(this.f38991a.charAt(this.f38992b));
    }

    /* JADX INFO: renamed from: p */
    public boolean m37069p() {
        return !m37063j() && Character.isLetterOrDigit(this.f38991a.charAt(this.f38992b));
    }

    /* JADX INFO: renamed from: q */
    public String m37070q() {
        String str = this.f38991a;
        String strSubstring = str.substring(this.f38992b, str.length());
        this.f38992b = this.f38991a.length();
        return strSubstring;
    }

    /* JADX INFO: renamed from: r */
    public final int m37071r() {
        return this.f38991a.length() - this.f38992b;
    }

    public String toString() {
        return this.f38991a.substring(this.f38992b);
    }
}
