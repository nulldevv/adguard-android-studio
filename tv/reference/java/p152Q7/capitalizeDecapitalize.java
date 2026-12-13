package p152Q7;

import java.util.Iterator;
import java.util.Locale;
import p197V7.Strings2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q7.a, reason: use source file name */
/* JADX INFO: compiled from: capitalizeDecapitalize.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class capitalizeDecapitalize {
    /* JADX INFO: renamed from: a */
    public static final String m5626a(String str) {
        char cCharAt;
        Intrinsics.m19859f(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return upperCase + strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public static final String m5627b(String str) {
        char cCharAt;
        Intrinsics.m19859f(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return lowerCase + strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public static final String m5628c(String str, boolean z9) {
        Integer next;
        Intrinsics.m19859f(str, "<this>");
        if (str.length() == 0 || !m5629d(str, 0, z9)) {
            return str;
        }
        if (str.length() == 1 || !m5629d(str, 1, z9)) {
            if (z9) {
                return m5627b(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = Strings2.m7176V(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!m5629d(str, next.intValue(), z9)));
        Integer num = next;
        if (num == null) {
            return m5630e(str, z9);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        Intrinsics.m19858e(strSubstring2, "substring(...)");
        sb.append(m5630e(strSubstring2, z9));
        String strSubstring3 = str.substring(iIntValue);
        Intrinsics.m19858e(strSubstring3, "substring(...)");
        sb.append(strSubstring3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m5629d(String str, int i9, boolean z9) {
        char cCharAt = str.charAt(i9);
        if (z9) {
            return 'A' <= cCharAt && cCharAt < '[';
        }
        return Character.isUpperCase(cCharAt);
    }

    /* JADX INFO: renamed from: e */
    public static final String m5630e(String str, boolean z9) {
        if (z9) {
            return m5631f(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: f */
    public static final String m5631f(String str) {
        Intrinsics.m19859f(str, "<this>");
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
