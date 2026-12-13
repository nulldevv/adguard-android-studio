package p139N8;

import ch.qos.logback.core.CoreConstants;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Collection;
import java.util.Iterator;
import p334f7.AbstractList;
import p334f7.PrimitiveIterators;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.x, reason: use source file name */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u001a\u001a\u00020\u0000*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0013*\u00020\u0000H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0005\u001a+\u0010 \u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u0005\u001a\u0011\u0010%\u001a\u00020\u0002*\u00020$¢\u0006\u0004\b%\u0010&\u001a;\u0010*\u001a\u00020\u0002*\u00020\u00002\u0006\u0010'\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010-\u001a\u00020\u0000*\u00020$2\u0006\u0010,\u001a\u00020\u0016¢\u0006\u0004\b-\u0010.¨\u0006/"}, m34209d2 = {"", "other", "", "ignoreCase", "x", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "B", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "C", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "F", "", "q", "([C)Ljava/lang/String;", "", "r", "([B)Ljava/lang/String;", "", "startIndex", "endIndex", "throwOnInvalidSequence", "s", "([BIIZ)Ljava/lang/String;", "u", "(Ljava/lang/String;)[B", "prefix", "I", "H", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "v", "", "y", "(Ljava/lang/CharSequence;)Z", "thisOffset", "otherOffset", "length", "z", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "n", "A", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/StringsKt")
public class StringsJVM extends StringNumberConversions {
    /* JADX INFO: renamed from: A */
    public static String m8978A(CharSequence charSequence, int i10) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + CoreConstants.DOT).toString());
        }
        if (i10 == 0) {
            return "";
        }
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cArr[i11] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i10);
        PrimitiveIterators primitiveIteratorsM40784e = new PrimitiveRanges2(1, i10).iterator();
        while (primitiveIteratorsM40784e.hasNext()) {
            primitiveIteratorsM40784e.nextInt();
            sb.append(charSequence);
        }
        String string = sb.toString();
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: B */
    public static final String m8979B(String str, char c10, char c11, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        if (!z9) {
            String strReplace = str.replace(c10, c11);
            Intrinsics3.m34266f(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Char.m8845d(cCharAt, c10, z9)) {
                cCharAt = c11;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: C */
    public static String m8980C(String str, String oldValue, String newValue, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(oldValue, "oldValue");
        Intrinsics3.m34267g(newValue, "newValue");
        int i10 = 0;
        int iM9036Y = Strings2.m9036Y(str, oldValue, 0, z9);
        if (iM9036Y < 0) {
            return str;
        }
        int length = oldValue.length();
        int iM40819c = _Ranges.m40819c(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i10, iM9036Y);
            sb.append(newValue);
            i10 = iM9036Y + length;
            if (iM9036Y >= str.length()) {
                break;
            }
            iM9036Y = Strings2.m9036Y(str, oldValue, iM9036Y + iM40819c, z9);
        } while (iM9036Y > 0);
        sb.append((CharSequence) str, i10, str.length());
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ String m8981D(String str, char c10, char c11, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8979B(str, c10, c11, z9);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ String m8982E(String str, String str2, String str3, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8980C(str, str2, str3, z9);
    }

    /* JADX INFO: renamed from: F */
    public static final String m8983F(String str, String oldValue, String newValue, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(oldValue, "oldValue");
        Intrinsics3.m34267g(newValue, "newValue");
        int iM9044c0 = Strings2.m9044c0(str, oldValue, 0, z9, 2, null);
        return iM9044c0 < 0 ? str : Strings2.m9070x0(str, iM9044c0, oldValue.length() + iM9044c0, newValue).toString();
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ String m8984G(String str, String str2, String str3, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8983F(str, str2, str3, z9);
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m8985H(String str, String prefix, int i10, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        return !z9 ? str.startsWith(prefix, i10) : m8998z(str, i10, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m8986I(String str, String prefix, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        return !z9 ? str.startsWith(prefix) : m8998z(str, 0, prefix, 0, prefix.length(), z9);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ boolean m8987J(String str, String str2, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m8985H(str, str2, i10, z9);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m8988K(String str, String str2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m8986I(str, str2, z9);
    }

    /* JADX INFO: renamed from: q */
    public static String m8989q(char[] cArr) {
        Intrinsics3.m34267g(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: r */
    public static String m8990r(byte[] bArr) {
        Intrinsics3.m34267g(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: s */
    public static final String m8991s(byte[] bArr, int i10, int i11, boolean z9) {
        Intrinsics3.m34267g(bArr, "<this>");
        AbstractList.INSTANCE.m28338a(i10, i11, bArr.length);
        if (!z9) {
            return new String(bArr, i10, i11 - i10, Charsets.UTF_8);
        }
        CharsetDecoder charsetDecoderNewDecoder = Charsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ String m8992t(byte[] bArr, int i10, int i11, boolean z9, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        return m8991s(bArr, i10, i11, z9);
    }

    /* JADX INFO: renamed from: u */
    public static byte[] m8993u(String str) {
        Intrinsics3.m34267g(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m8994v(String str, String suffix, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(suffix, "suffix");
        return !z9 ? str.endsWith(suffix) : m8998z(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ boolean m8995w(String str, String str2, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m8994v(str, str2, z9);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m8996x(String str, String str2, boolean z9) {
        if (str == null) {
            return str2 == null;
        }
        return !z9 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m8997y(CharSequence charSequence) {
        Intrinsics3.m34267g(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableM9030V = Strings2.m9030V(charSequence);
            if (!(iterableM9030V instanceof Collection) || !((Collection) iterableM9030V).isEmpty()) {
                Iterator it = iterableM9030V.iterator();
                while (it.hasNext()) {
                    if (!CharJVM.m8844c(charSequence.charAt(((PrimitiveIterators) it).nextInt()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m8998z(String str, int i10, String other, int i11, int i12, boolean z9) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(other, "other");
        return !z9 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z9, i10, other, i11, i12);
    }
}
