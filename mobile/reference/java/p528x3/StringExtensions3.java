package p528x3;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p139N8.Char;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.v, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\b*\u00020\u0007*\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0012\u001a\u00020\u0000*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0002¨\u0006\u0013"}, m34209d2 = {"", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "sub", "", "a", "(Ljava/lang/String;Ljava/lang/String;)I", "", "T", "e", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "delimiter", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "f", "(Ljava/lang/String;)Z", "b", "capitalizedWord", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StringExtensions3 {
    /* JADX INFO: renamed from: a */
    public static final int m39837a(String str, String str2) {
        int i10 = 0;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            int length = 0;
            while (true) {
                int iM9044c0 = Strings2.m9044c0(str, str2, length, false, 4, null);
                if (iM9044c0 == -1) {
                    break;
                }
                i10++;
                length = iM9044c0 + str2.length();
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static final String m39838b(String str) {
        Intrinsics3.m34267g(str, "<this>");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? Char.m8846e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m39839c(String str, String delimiter) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(delimiter, "delimiter");
        List listM9002D0 = Strings2.m9002D0(str, new String[]{delimiter}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9002D0, 10));
        int i10 = 0;
        for (Object obj : listM9002D0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            String lowerCase = (String) obj;
            if (i10 == 0 && Strings2.m9018P(str, delimiter, false, 2, null)) {
                lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            }
            arrayList.add(lowerCase);
            i10 = i11;
        }
        return _Collections.m28223u0(arrayList, delimiter, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public static final String m39840d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static final <T extends CharSequence> T m39841e(T t10) {
        Intrinsics3.m34267g(t10, "<this>");
        if (StringsJVM.m8997y(t10)) {
            return null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m39842f(String str) {
        int iM9042b0;
        Intrinsics3.m34267g(str, "<this>");
        if (new Regex4("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$").m8871e(str) && (iM9042b0 = Strings2.m9042b0(str, '@', 0, false, 6, null)) >= 1 && iM9042b0 != Strings2.m9032W(str)) {
            String strSubstring = str.substring(0, iM9042b0);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            if (!Strings2.m9018P(strSubstring, CallerDataConverter.DEFAULT_RANGE_DELIMITER, false, 2, null) && !StringsJVM.m8988K(strSubstring, ".", false, 2, null) && !StringsJVM.m8995w(strSubstring, ".", false, 2, null)) {
                String strSubstring2 = str.substring(iM9042b0 + 1);
                Intrinsics3.m34266f(strSubstring2, "substring(...)");
                return new Regex4("^[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[A-Za-z]{2,}").m8871e(strSubstring2) && !Strings2.m9018P(str, "/", false, 2, null);
            }
        }
        return false;
    }
}
