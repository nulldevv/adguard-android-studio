package p003A2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p197V7.Strings2;
import p197V7._Strings;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.e, reason: use source file name */
/* JADX INFO: compiled from: CharSequenceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\r*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"", "", "separatorChars", "", "ignoreEmpty", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/CharSequence;Ljava/lang/String;Z)Ljava/util/List;", "c", "(Ljava/lang/CharSequence;)Ljava/util/List;", "", "beginIndex", "endIndex", "", "a", "(Ljava/lang/CharSequence;II)J", "open", "close", "f", "(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class CharSequenceExtensions {
    /* JADX INFO: renamed from: a */
    public static final long m78a(CharSequence charSequence, int i9, int i10) {
        int i11;
        Intrinsics.m19859f(charSequence, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i9).toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i10 + " < " + i9).toString());
        }
        if (i10 > charSequence.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i10 + " > " + charSequence.length()).toString());
        }
        long j9 = 0;
        while (i9 < i10) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt < 128) {
                j9++;
            } else {
                if (cCharAt < 2048) {
                    i11 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i11 = 3;
                } else {
                    int i12 = i9 + 1;
                    char cCharAt2 = i12 < i10 ? charSequence.charAt(i12) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j9++;
                        i9 = i12;
                    } else {
                        j9 += (long) 4;
                        i9 += 2;
                    }
                }
                j9 += (long) i11;
            }
            i9++;
        }
        return j9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m79b(CharSequence charSequence, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = charSequence.length();
        }
        return m78a(charSequence, i9, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final List<String> m80c(CharSequence charSequence) {
        List listM82e;
        List<String> listM112a;
        return (charSequence == null || (listM82e = m82e(charSequence, "\n\r", false, 2, null)) == null || (listM112a = StringListExtensions.m112a(listM82e)) == null) ? new ArrayList() : listM112a;
    }

    /* JADX INFO: renamed from: d */
    public static final List<String> m81d(CharSequence charSequence, String separatorChars, boolean z9) {
        Intrinsics.m19859f(charSequence, "<this>");
        Intrinsics.m19859f(separatorChars, "separatorChars");
        ArrayList arrayList = new ArrayList();
        if (charSequence.length() == 0) {
            return arrayList;
        }
        char[] charArray = separatorChars.toCharArray();
        Intrinsics.m19858e(charArray, "toCharArray(...)");
        List<String> listM7147C0 = Strings2.m7147C0(charSequence, Arrays.copyOf(charArray, charArray.length), false, 0, 6, null);
        if (listM7147C0.isEmpty()) {
            return arrayList;
        }
        if (Strings2.m7162O(separatorChars, _Strings.m6980j1(charSequence), false, 2, null)) {
            listM7147C0 = listM7147C0.subList(0, Collections5.m22327o(listM7147C0));
        }
        for (String str : listM7147C0) {
            int length = str.length() - 1;
            int i9 = 0;
            boolean z10 = false;
            while (i9 <= length) {
                boolean z11 = Intrinsics.m19861h(str.charAt(!z10 ? i9 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i9++;
                } else {
                    z10 = true;
                }
            }
            String string = str.subSequence(i9, length + 1).toString();
            if (!z9 || string.length() > 0) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ List m82e(CharSequence charSequence, String str, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = true;
        }
        return m81d(charSequence, str, z9);
    }

    /* JADX INFO: renamed from: f */
    public static final String m83f(CharSequence charSequence, String str, String str2) {
        int iM7190c0;
        int iM7190c1;
        Intrinsics.m19859f(charSequence, "<this>");
        if (str == null || str2 == null || (iM7190c0 = Strings2.m7190c0(charSequence, str, 0, false, 6, null)) == -1 || (iM7190c1 = Strings2.m7190c0(charSequence, str2, iM7190c0 + str.length(), false, 4, null)) == -1) {
            return null;
        }
        return charSequence.subSequence(iM7190c0 + str.length(), iM7190c1).toString();
    }
}
