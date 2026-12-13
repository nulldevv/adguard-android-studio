package p368l8;

import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: renamed from: l8.d, reason: use source file name */
/* JADX INFO: compiled from: Parsing.java */
/* JADX INFO: loaded from: classes3.dex */
public class Parsing {

    /* JADX INFO: renamed from: a */
    public static int f18053a = 4;

    /* JADX INFO: renamed from: a */
    public static int m21147a(int i9) {
        return 4 - (i9 % 4);
    }

    /* JADX INFO: renamed from: b */
    public static int m21148b(char c9, CharSequence charSequence, int i9) {
        int length = charSequence.length();
        while (i9 < length) {
            if (charSequence.charAt(i9) == c9) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static int m21149c(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt == '\n' || cCharAt == '\r') {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m21150d(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt != ' ') {
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        return i9;
                }
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21151e(CharSequence charSequence) {
        int length = charSequence.length();
        return m21157k(' ', charSequence, 0, length) != length;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21152f(CharSequence charSequence) {
        return m21150d(charSequence, 0) == -1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21153g(CharSequence charSequence, int i9) {
        if (i9 >= charSequence.length()) {
            return false;
        }
        char cCharAt = charSequence.charAt(i9);
        switch (cCharAt) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (cCharAt) {
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (cCharAt) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                            case '_':
                            case SyslogConstants.LOG_NTP /* 96 */:
                                return true;
                            default:
                                switch (cCharAt) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21154h(CharSequence charSequence, int i9) {
        return Character.isLetter(Character.codePointAt(charSequence, i9));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21155i(CharSequence charSequence, int i9) {
        if (i9 >= charSequence.length()) {
            return false;
        }
        char cCharAt = charSequence.charAt(i9);
        return cCharAt == '\t' || cCharAt == ' ';
    }

    /* JADX INFO: renamed from: j */
    public static CharSequence m21156j(CharSequence charSequence) {
        int length = charSequence.length();
        StringBuilder sb = null;
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt == 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    sb.append(charSequence, 0, i9);
                }
                sb.append((char) 65533);
            } else if (sb != null) {
                sb.append(cCharAt);
            }
        }
        return sb != null ? sb.toString() : charSequence;
    }

    /* JADX INFO: renamed from: k */
    public static int m21157k(char c9, CharSequence charSequence, int i9, int i10) {
        while (i9 < i10) {
            if (charSequence.charAt(i9) != c9) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: l */
    public static int m21158l(char c9, CharSequence charSequence, int i9, int i10) {
        while (i9 >= i10) {
            if (charSequence.charAt(i9) != c9) {
                return i9;
            }
            i9--;
        }
        return i10 - 1;
    }

    /* JADX INFO: renamed from: m */
    public static int m21159m(CharSequence charSequence, int i9, int i10) {
        while (i9 < i10) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: n */
    public static int m21160n(CharSequence charSequence, int i9, int i10) {
        while (i9 >= i10) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i9;
            }
            i9--;
        }
        return i10 - 1;
    }
}
