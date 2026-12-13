package p391k9;

import ch.qos.logback.classic.spi.CallerData;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import p380j9.Validate;

/* JADX INFO: renamed from: k9.c, reason: use source file name */
/* JADX INFO: compiled from: StringUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class StringUtil2 {

    /* JADX INFO: renamed from: a */
    public static final String[] f36702a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* JADX INFO: renamed from: b */
    public static final Stack<StringBuilder> f36703b = new Stack<>();

    /* JADX INFO: renamed from: a */
    public static void m34191a(StringBuilder sb, String str, boolean z9) {
        int length = str.length();
        int iCharCount = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (m34195e(iCodePointAt)) {
                if ((!z9 || z10) && !z11) {
                    sb.append(' ');
                    z11 = true;
                }
            } else if (!m34197g(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
                z11 = false;
                z10 = true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m34192b() {
        StringBuilder sb;
        Stack<StringBuilder> stack = f36703b;
        synchronized (stack) {
            try {
                sb = stack.empty() ? new StringBuilder(8192) : stack.pop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m34193c(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m34194d(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m34195e(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 160;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m34196f(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (!m34199i(str.codePointAt(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m34197g(int i10) {
        return i10 == 8203 || i10 == 173;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m34198h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isDigit(str.codePointAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m34199i(int i10) {
        return i10 == 32 || i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13;
    }

    /* JADX INFO: renamed from: j */
    public static String m34200j(Collection collection, String str) {
        return m34201k(collection.iterator(), str);
    }

    /* JADX INFO: renamed from: k */
    public static String m34201k(Iterator it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        StringBuilder sbM34192b = m34192b();
        sbM34192b.append(string);
        while (it.hasNext()) {
            sbM34192b.append(str);
            sbM34192b.append(it.next());
        }
        return m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: l */
    public static String m34202l(String str) {
        StringBuilder sbM34192b = m34192b();
        m34191a(sbM34192b, str, false);
        return m34204n(sbM34192b);
    }

    /* JADX INFO: renamed from: m */
    public static String m34203m(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("width must be > 0");
        }
        String[] strArr = f36702a;
        if (i10 < strArr.length) {
            return strArr[i10];
        }
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            cArr[i11] = ' ';
        }
        return String.valueOf(cArr);
    }

    /* JADX INFO: renamed from: n */
    public static String m34204n(StringBuilder sb) {
        Validate.m33220j(sb);
        String string = sb.toString();
        if (sb.length() > 8192) {
            sb = new StringBuilder(8192);
        } else {
            sb.delete(0, sb.length());
        }
        Stack<StringBuilder> stack = f36703b;
        synchronized (stack) {
            try {
                stack.push(sb);
                while (true) {
                    Stack<StringBuilder> stack2 = f36703b;
                    if (stack2.size() > 8) {
                        stack2.pop();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static String m34205o(String str, String str2) {
        try {
            try {
                return m34206p(new URL(str), str2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(str2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: p */
    public static URL m34206p(URL url, String str) {
        if (str.startsWith(CallerData.f14938NA)) {
            str = url.getPath() + str;
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            url = new URL(url.getProtocol(), url.getHost(), url.getPort(), "/" + url.getFile());
        }
        return new URL(url, str);
    }
}
