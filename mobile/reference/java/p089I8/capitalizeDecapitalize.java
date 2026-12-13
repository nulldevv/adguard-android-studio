package p089I8;

import java.util.Iterator;
import java.util.Locale;
import p139N8.Strings2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I8.a, reason: use source file name */
/* JADX INFO: compiled from: capitalizeDecapitalize.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class capitalizeDecapitalize {
    /* JADX INFO: renamed from: a */
    public static final String m6477a(String str) {
        char cCharAt;
        Intrinsics3.m34267g(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return upperCase + strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public static final String m6478b(String str) {
        char cCharAt;
        Intrinsics3.m34267g(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return lowerCase + strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public static final String m6479c(String str, boolean z9) {
        Integer next;
        Intrinsics3.m34267g(str, "<this>");
        if (str.length() == 0 || !m6480d(str, 0, z9)) {
            return str;
        }
        if (str.length() == 1 || !m6480d(str, 1, z9)) {
            if (z9) {
                return m6478b(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = Strings2.m9030V(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!m6480d(str, next.intValue(), z9)));
        Integer num = next;
        if (num == null) {
            return m6481e(str, z9);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        Intrinsics3.m34266f(strSubstring2, "substring(...)");
        sb.append(m6481e(strSubstring2, z9));
        String strSubstring3 = str.substring(iIntValue);
        Intrinsics3.m34266f(strSubstring3, "substring(...)");
        sb.append(strSubstring3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6480d(String str, int i10, boolean z9) {
        char cCharAt = str.charAt(i10);
        if (z9) {
            return 'A' <= cCharAt && cCharAt < '[';
        }
        return Character.isUpperCase(cCharAt);
    }

    /* JADX INFO: renamed from: e */
    public static final String m6481e(String str, boolean z9) {
        if (z9) {
            return m6482f(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: f */
    public static final String m6482f(String str) {
        Intrinsics3.m34267g(str, "<this>");
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
