package p197V7;

import java.util.NoSuchElementException;
import p070H6._Ranges;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.A, reason: use source file name */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, m19802d2 = {"", "", "j1", "(Ljava/lang/CharSequence;)C", "k1", "(Ljava/lang/CharSequence;)Ljava/lang/Character;", "", "", "n", "h1", "(Ljava/lang/String;I)Ljava/lang/String;", "i1", "l1", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class _Strings extends _StringsJvm {
    /* JADX INFO: renamed from: h1 */
    public static final String m6978h1(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        if (i9 >= 0) {
            String strSubstring = str.substring(_Ranges.m2281e(i9, str.length()));
            Intrinsics.m19858e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i9 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: i1 */
    public static String m6979i1(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        if (i9 >= 0) {
            return m6982l1(str, _Ranges.m2279c(str.length() - i9, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i9 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: j1 */
    public static char m6980j1(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(Strings2.m7178W(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: k1 */
    public static Character m6981k1(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    /* JADX INFO: renamed from: l1 */
    public static String m6982l1(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        if (i9 >= 0) {
            String strSubstring = str.substring(0, _Ranges.m2281e(i9, str.length()));
            Intrinsics.m19858e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i9 + " is less than zero.").toString());
    }
}
