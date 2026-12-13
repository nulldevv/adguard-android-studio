package p314d9;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: d9.c, reason: use source file name */
/* JADX INFO: compiled from: LinkScanner.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkScanner {
    /* JADX INFO: renamed from: a */
    public static int m27529a(CharSequence charSequence, int i10) {
        char cCharAt;
        if (i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence.charAt(i10) != '<') {
            return m27530b(charSequence, i10);
        }
        while (true) {
            i10++;
            if (i10 >= charSequence.length() || (cCharAt = charSequence.charAt(i10)) == '\n' || cCharAt == '<') {
                break;
            }
            if (cCharAt == '>') {
                return i10 + 1;
            }
            if (cCharAt == '\\') {
                int i11 = i10 + 1;
                if (Parsing.m27540g(charSequence, i11)) {
                    i10 = i11;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m27530b(CharSequence charSequence, int i10) {
        int i11 = 0;
        int i12 = i10;
        while (i12 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt == 0 || cCharAt == ' ') {
                if (i12 != i10) {
                    return i12;
                }
                return -1;
            }
            if (cCharAt == '\\') {
                int i13 = i12 + 1;
                if (Parsing.m27540g(charSequence, i13)) {
                    i12 = i13;
                }
            } else if (cCharAt == '(') {
                i11++;
                if (i11 > 32) {
                    return -1;
                }
            } else if (cCharAt != ')') {
                if (Character.isISOControl(cCharAt)) {
                    if (i12 != i10) {
                        return i12;
                    }
                    return -1;
                }
            } else {
                if (i11 == 0) {
                    return i12;
                }
                i11--;
            }
            i12++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: c */
    public static int m27531c(CharSequence charSequence, int i10) {
        while (i10 < charSequence.length()) {
            switch (charSequence.charAt(i10)) {
                case '[':
                    return -1;
                case '\\':
                    int i11 = i10 + 1;
                    if (Parsing.m27540g(charSequence, i11)) {
                        i10 = i11;
                    }
                    break;
                case ']':
                    return i10;
            }
            i10++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: d */
    public static int m27532d(CharSequence charSequence, int i10) {
        if (i10 >= charSequence.length()) {
            return -1;
        }
        char cCharAt = charSequence.charAt(i10);
        char c10 = '\"';
        if (cCharAt != '\"') {
            c10 = CoreConstants.SINGLE_QUOTE_CHAR;
            if (cCharAt != '\'') {
                if (cCharAt != '(') {
                    return -1;
                }
                c10 = CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }
        int iM27533e = m27533e(charSequence, i10 + 1, c10);
        if (iM27533e != -1 && iM27533e < charSequence.length() && charSequence.charAt(iM27533e) == c10) {
            return iM27533e + 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:21:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018 A[DONT_INVERT] */
    /* JADX INFO: renamed from: e */
    public static int m27533e(CharSequence charSequence, int i10, char c10) {
        while (i10 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt == '\\') {
                int i11 = i10 + 1;
                if (Parsing.m27540g(charSequence, i11)) {
                    i10 = i11;
                } else {
                    if (cCharAt == c10) {
                        return i10;
                    }
                    if (c10 == ')' && cCharAt == '(') {
                        return -1;
                    }
                }
            } else {
                if (cCharAt == c10) {
                    return i10;
                }
                if (c10 == ')') {
                    continue;
                }
            }
            i10++;
        }
        return charSequence.length();
    }
}
