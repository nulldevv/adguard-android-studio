package p368l8;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: l8.c, reason: use source file name */
/* JADX INFO: compiled from: LinkScanner.java */
/* JADX INFO: loaded from: classes3.dex */
public class LinkScanner {
    /* JADX INFO: renamed from: a */
    public static int m21142a(CharSequence charSequence, int i9) {
        char cCharAt;
        if (i9 >= charSequence.length()) {
            return -1;
        }
        if (charSequence.charAt(i9) != '<') {
            return m21143b(charSequence, i9);
        }
        while (true) {
            i9++;
            if (i9 >= charSequence.length() || (cCharAt = charSequence.charAt(i9)) == '\n' || cCharAt == '<') {
                break;
            }
            if (cCharAt == '>') {
                return i9 + 1;
            }
            if (cCharAt == '\\') {
                int i10 = i9 + 1;
                if (Parsing.m21153g(charSequence, i10)) {
                    i9 = i10;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m21143b(CharSequence charSequence, int i9) {
        int i10 = 0;
        int i11 = i9;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == 0 || cCharAt == ' ') {
                if (i11 != i9) {
                    return i11;
                }
                return -1;
            }
            if (cCharAt == '\\') {
                int i12 = i11 + 1;
                if (Parsing.m21153g(charSequence, i12)) {
                    i11 = i12;
                }
            } else if (cCharAt == '(') {
                i10++;
                if (i10 > 32) {
                    return -1;
                }
            } else if (cCharAt != ')') {
                if (Character.isISOControl(cCharAt)) {
                    if (i11 != i9) {
                        return i11;
                    }
                    return -1;
                }
            } else {
                if (i10 == 0) {
                    return i11;
                }
                i10--;
            }
            i11++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: c */
    public static int m21144c(CharSequence charSequence, int i9) {
        while (i9 < charSequence.length()) {
            switch (charSequence.charAt(i9)) {
                case '[':
                    return -1;
                case '\\':
                    int i10 = i9 + 1;
                    if (Parsing.m21153g(charSequence, i10)) {
                        i9 = i10;
                    }
                    break;
                case ']':
                    return i9;
            }
            i9++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: d */
    public static int m21145d(CharSequence charSequence, int i9) {
        if (i9 >= charSequence.length()) {
            return -1;
        }
        char cCharAt = charSequence.charAt(i9);
        char c9 = '\"';
        if (cCharAt != '\"') {
            c9 = CoreConstants.SINGLE_QUOTE_CHAR;
            if (cCharAt != '\'') {
                if (cCharAt != '(') {
                    return -1;
                }
                c9 = CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }
        int iM21146e = m21146e(charSequence, i9 + 1, c9);
        if (iM21146e != -1 && iM21146e < charSequence.length() && charSequence.charAt(iM21146e) == c9) {
            return iM21146e + 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:21:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018 A[DONT_INVERT] */
    /* JADX INFO: renamed from: e */
    public static int m21146e(CharSequence charSequence, int i9, char c9) {
        while (i9 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt == '\\') {
                int i10 = i9 + 1;
                if (Parsing.m21153g(charSequence, i10)) {
                    i9 = i10;
                } else {
                    if (cCharAt == c9) {
                        return i9;
                    }
                    if (c9 == ')' && cCharAt == '(') {
                        return -1;
                    }
                }
            } else {
                if (cCharAt == c9) {
                    return i9;
                }
                if (c9 == ')') {
                    continue;
                }
            }
            i9++;
        }
        return charSequence.length();
    }
}
