package p003A2;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p197V7.Char;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.u, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0012\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0002¨\u0006\u0013"}, m19802d2 = {"", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "sub", "", "a", "(Ljava/lang/String;Ljava/lang/String;)I", "", "T", "e", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "delimiter", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "f", "(Ljava/lang/String;)Z", "b", "capitalizedWord", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class StringExtensions {
    /* JADX INFO: renamed from: a */
    public static final int m106a(String str, String str2) {
        int i9 = 0;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            int length = 0;
            while (true) {
                int iM7190c0 = Strings2.m7190c0(str, str2, length, false, 4, null);
                if (iM7190c0 == -1) {
                    break;
                }
                i9++;
                length = iM7190c0 + str2.length();
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: b */
    public static final String m107b(String str) {
        Intrinsics.m19859f(str, "<this>");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? Char.m6997e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m108c(String str, String delimiter) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(delimiter, "delimiter");
        List listM7148D0 = Strings2.m7148D0(str, new String[]{delimiter}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM7148D0, 10));
        int i9 = 0;
        for (Object obj : listM7148D0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            String lowerCase = (String) obj;
            if (i9 == 0 && Strings2.m7164P(str, delimiter, false, 2, null)) {
                lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
            }
            arrayList.add(lowerCase);
            i9 = i10;
        }
        return _Collections.m21932v0(arrayList, delimiter, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public static final String m109d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static final <T extends CharSequence> T m110e(T t9) {
        Intrinsics.m19859f(t9, "<this>");
        if (StringsJVM.m7143y(t9)) {
            return null;
        }
        return t9;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m111f(String str) {
        int iM7188b0;
        Intrinsics.m19859f(str, "<this>");
        if (new Regex4("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").m7021e(str) && (iM7188b0 = Strings2.m7188b0(str, '@', 0, false, 6, null)) >= 1 && iM7188b0 != Strings2.m7178W(str)) {
            String strSubstring = str.substring(0, iM7188b0);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            if (!Strings2.m7164P(strSubstring, CallerDataConverter.DEFAULT_RANGE_DELIMITER, false, 2, null) && !StringsJVM.m7134K(strSubstring, ".", false, 2, null) && !StringsJVM.m7141w(strSubstring, ".", false, 2, null)) {
                String strSubstring2 = str.substring(iM7188b0 + 1);
                Intrinsics.m19858e(strSubstring2, "substring(...)");
                return new Regex4("^[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[A-Za-z]{2,}").m7021e(strSubstring2) && !Strings2.m7164P(str, "/", false, 2, null);
            }
        }
        return false;
    }
}
