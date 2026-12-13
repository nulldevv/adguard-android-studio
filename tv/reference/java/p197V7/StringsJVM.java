package p197V7;

import ch.qos.logback.core.CoreConstants;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Collection;
import java.util.Iterator;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p386n6.AbstractList;
import p386n6.PrimitiveIterators;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.x, reason: use source file name */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u001a\u001a\u00020\u0000*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0013*\u00020\u0000H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0005\u001a+\u0010 \u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u0005\u001a\u0011\u0010%\u001a\u00020\u0002*\u00020$¢\u0006\u0004\b%\u0010&\u001a;\u0010*\u001a\u00020\u0002*\u00020\u00002\u0006\u0010'\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\u00020\u0000*\u00020$2\u0006\u0010,\u001a\u00020\u0016¢\u0006\u0004\b-\u0010.¨\u0006/"}, m19802d2 = {"", "other", "", "ignoreCase", "x", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "B", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "C", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "F", "", "q", "([C)Ljava/lang/String;", "", "r", "([B)Ljava/lang/String;", "", "startIndex", "endIndex", "throwOnInvalidSequence", "s", "([BIIZ)Ljava/lang/String;", "u", "(Ljava/lang/String;)[B", "prefix", "I", "H", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "v", "", "y", "(Ljava/lang/CharSequence;)Z", "thisOffset", "otherOffset", "length", "z", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "n", "A", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class StringsJVM extends StringNumberConversions {
    /* JADX INFO: renamed from: A */
    public static String m7124A(CharSequence charSequence, int i9) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i9 + CoreConstants.DOT).toString());
        }
        if (i9 == 0) {
            return "";
        }
        if (i9 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                cArr[i10] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i9);
        PrimitiveIterators primitiveIteratorsM2246e = new PrimitiveRanges2(1, i9).iterator();
        while (primitiveIteratorsM2246e.hasNext()) {
            primitiveIteratorsM2246e.nextInt();
            sb.append(charSequence);
        }
        String string = sb.toString();
        Intrinsics.m19856c(string);
        return string;
    }

    /* JADX INFO: renamed from: B */
    public static final String m7125B(String str, char c9, char c10, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        if (!z9) {
            String strReplace = str.replace(c9, c10);
            Intrinsics.m19858e(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (Char.m6996d(cCharAt, c9, z9)) {
                cCharAt = c10;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: C */
    public static String m7126C(String str, String oldValue, String newValue, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(oldValue, "oldValue");
        Intrinsics.m19859f(newValue, "newValue");
        int i9 = 0;
        int iM7182Y = Strings2.m7182Y(str, oldValue, 0, z9);
        if (iM7182Y < 0) {
            return str;
        }
        int length = oldValue.length();
        int iM2279c = _Ranges.m2279c(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i9, iM7182Y);
            sb.append(newValue);
            i9 = iM7182Y + length;
            if (iM7182Y >= str.length()) {
                break;
            }
            iM7182Y = Strings2.m7182Y(str, oldValue, iM7182Y + iM2279c, z9);
        } while (iM7182Y > 0);
        sb.append((CharSequence) str, i9, str.length());
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ String m7127D(String str, char c9, char c10, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return m7125B(str, c9, c10, z9);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ String m7128E(String str, String str2, String str3, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return m7126C(str, str2, str3, z9);
    }

    /* JADX INFO: renamed from: F */
    public static final String m7129F(String str, String oldValue, String newValue, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(oldValue, "oldValue");
        Intrinsics.m19859f(newValue, "newValue");
        int iM7190c0 = Strings2.m7190c0(str, oldValue, 0, z9, 2, null);
        return iM7190c0 < 0 ? str : Strings2.m7216x0(str, iM7190c0, oldValue.length() + iM7190c0, newValue).toString();
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ String m7130G(String str, String str2, String str3, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        return m7129F(str, str2, str3, z9);
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m7131H(String str, String prefix, int i9, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        return !z9 ? str.startsWith(prefix, i9) : m7144z(str, i9, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m7132I(String str, String prefix, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        return !z9 ? str.startsWith(prefix) : m7144z(str, 0, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ boolean m7133J(String str, String str2, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m7131H(str, str2, i9, z9);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m7134K(String str, String str2, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7132I(str, str2, z9);
    }

    /* JADX INFO: renamed from: q */
    public static String m7135q(char[] cArr) {
        Intrinsics.m19859f(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: r */
    public static String m7136r(byte[] bArr) {
        Intrinsics.m19859f(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: s */
    public static final String m7137s(byte[] bArr, int i9, int i10, boolean z9) {
        Intrinsics.m19859f(bArr, "<this>");
        AbstractList.INSTANCE.m22046a(i9, i10, bArr.length);
        if (!z9) {
            return new String(bArr, i9, i10 - i9, Charsets.UTF_8);
        }
        CharsetDecoder charsetDecoderNewDecoder = Charsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i9, i10 - i9)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ String m7138t(byte[] bArr, int i9, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = bArr.length;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m7137s(bArr, i9, i10, z9);
    }

    /* JADX INFO: renamed from: u */
    public static byte[] m7139u(String str) {
        Intrinsics.m19859f(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.m19858e(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m7140v(String str, String suffix, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(suffix, "suffix");
        return !z9 ? str.endsWith(suffix) : m7144z(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ boolean m7141w(String str, String str2, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return m7140v(str, str2, z9);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m7142x(String str, String str2, boolean z9) {
        if (str == null) {
            return str2 == null;
        }
        return !z9 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m7143y(CharSequence charSequence) {
        Intrinsics.m19859f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableM7176V = Strings2.m7176V(charSequence);
            if (!(iterableM7176V instanceof Collection) || !((Collection) iterableM7176V).isEmpty()) {
                Iterator it = iterableM7176V.iterator();
                while (it.hasNext()) {
                    if (!CharJVM.m6995c(charSequence.charAt(((PrimitiveIterators) it).nextInt()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m7144z(String str, int i9, String other, int i10, int i11, boolean z9) {
        Intrinsics.m19859f(str, "<this>");
        Intrinsics.m19859f(other, "other");
        return !z9 ? str.regionMatches(i9, other, i10, i11) : str.regionMatches(z9, i9, other, i10, i11);
    }
}
