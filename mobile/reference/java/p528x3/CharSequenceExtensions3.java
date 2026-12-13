package p528x3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p139N8.Strings2;
import p139N8._Strings;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.e, reason: use source file name */
/* JADX INFO: compiled from: CharSequenceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\r*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"", "", "separatorChars", "", "ignoreEmpty", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;Ljava/lang/String;Z)Ljava/util/List;", "c", "(Ljava/lang/CharSequence;)Ljava/util/List;", "", "beginIndex", "endIndex", "", "a", "(Ljava/lang/CharSequence;II)J", "open", "close", "f", "(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CharSequenceExtensions3 {
    /* JADX INFO: renamed from: a */
    public static final long m39807a(CharSequence charSequence, int i10, int i11) {
        int i12;
        Intrinsics3.m34267g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > charSequence.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + charSequence.length()).toString());
        }
        long j10 = 0;
        while (i10 < i11) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt < 128) {
                j10++;
            } else {
                if (cCharAt < 2048) {
                    i12 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i12 = 3;
                } else {
                    int i13 = i10 + 1;
                    char cCharAt2 = i13 < i11 ? charSequence.charAt(i13) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j10++;
                        i10 = i13;
                    } else {
                        j10 += (long) 4;
                        i10 += 2;
                    }
                }
                j10 += (long) i12;
            }
            i10++;
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m39808b(CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = charSequence.length();
        }
        return m39807a(charSequence, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final List<String> m39809c(CharSequence charSequence) {
        List listM39811e;
        List<String> listM39843a;
        return (charSequence == null || (listM39811e = m39811e(charSequence, "\n\r", false, 2, null)) == null || (listM39843a = StringListExtensions.m39843a(listM39811e)) == null) ? new ArrayList() : listM39843a;
    }

    /* JADX INFO: renamed from: d */
    public static final List<String> m39810d(CharSequence charSequence, String separatorChars, boolean z9) {
        Intrinsics3.m34267g(charSequence, "<this>");
        Intrinsics3.m34267g(separatorChars, "separatorChars");
        ArrayList arrayList = new ArrayList();
        if (charSequence.length() == 0) {
            return arrayList;
        }
        char[] charArray = separatorChars.toCharArray();
        Intrinsics3.m34266f(charArray, "toCharArray(...)");
        List<String> listM9001C0 = Strings2.m9001C0(charSequence, Arrays.copyOf(charArray, charArray.length), false, 0, 6, null);
        if (listM9001C0.isEmpty()) {
            return arrayList;
        }
        if (Strings2.m9016O(separatorChars, _Strings.m8828k1(charSequence), false, 2, null)) {
            listM9001C0 = listM9001C0.subList(0, Collections4.m28626o(listM9001C0));
        }
        for (String str : listM9001C0) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics3.m34269i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String string = str.subSequence(i10, length + 1).toString();
            if (!z9 || string.length() > 0) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ List m39811e(CharSequence charSequence, String str, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = true;
        }
        return m39810d(charSequence, str, z9);
    }

    /* JADX INFO: renamed from: f */
    public static final String m39812f(CharSequence charSequence, String str, String str2) {
        int iM9044c0;
        int iM9044c1;
        Intrinsics3.m34267g(charSequence, "<this>");
        if (str == null || str2 == null || (iM9044c0 = Strings2.m9044c0(charSequence, str, 0, false, 6, null)) == -1 || (iM9044c1 = Strings2.m9044c0(charSequence, str2, iM9044c0 + str.length(), false, 4, null)) == -1) {
            return null;
        }
        return charSequence.subSequence(iM9044c0 + str.length(), iM9044c1).toString();
    }
}
