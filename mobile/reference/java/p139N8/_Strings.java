package p139N8;

import java.util.NoSuchElementException;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.A, reason: use source file name */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"", "", "j1", "(Ljava/lang/CharSequence;)C", "k1", "l1", "(Ljava/lang/CharSequence;)Ljava/lang/Character;", "", "", "n", "h1", "(Ljava/lang/String;I)Ljava/lang/String;", "i1", "m1", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/StringsKt")
public class _Strings extends _StringsJvm {
    /* JADX INFO: renamed from: h1 */
    public static String m8825h1(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(_Ranges.m40822f(i10, str.length()));
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: i1 */
    public static String m8826i1(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        if (i10 >= 0) {
            return m8830m1(str, _Ranges.m40819c(str.length() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: j1 */
    public static char m8827j1(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: k1 */
    public static char m8828k1(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(Strings2.m9032W(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: l1 */
    public static Character m8829l1(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    /* JADX INFO: renamed from: m1 */
    public static String m8830m1(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, _Ranges.m40822f(i10, str.length()));
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
