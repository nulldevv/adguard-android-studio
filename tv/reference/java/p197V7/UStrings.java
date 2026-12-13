package p197V7;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.ExceptionsH;
import p376m6.UInt;
import p376m6.UShort;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.B, reason: use source file name */
/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lm6/w;", "", "radix", "", "a", "(II)Ljava/lang/String;", "Lm6/B;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)S", "b", "(Ljava/lang/String;I)I", "e", "(Ljava/lang/String;)Lm6/B;", "f", "(Ljava/lang/String;I)Lm6/B;", "c", "(Ljava/lang/String;I)Lm6/w;", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class UStrings {
    /* JADX INFO: renamed from: a */
    public static final String m6983a(int i9, int i10) {
        String string = Long.toString(((long) i9) & 4294967295L, CharJVM.m6993a(i10));
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final int m6984b(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        UInt uIntM6985c = m6985c(str, i9);
        if (uIntM6985c != null) {
            return uIntM6985c.getData();
        }
        StringNumberConversions.m7119l(str);
        throw new ExceptionsH();
    }

    /* JADX INFO: renamed from: c */
    public static final UInt m6985c(String str, int i9) {
        int i10;
        Intrinsics.m19859f(str, "<this>");
        CharJVM.m6993a(i9);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.m19861h(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i10 = 0;
        }
        int iM21644e = UInt.m21644e(i9);
        int iDivideUnsigned = 119304647;
        while (i10 < length) {
            int iM6994b = CharJVM.m6994b(str.charAt(i10), i9);
            if (iM6994b < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iM21644e);
                    if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iM21644e2 = UInt.m21644e(i11 * iM21644e);
            int iM21644e3 = UInt.m21644e(UInt.m21644e(iM6994b) + iM21644e2);
            if (Integer.compareUnsigned(iM21644e3, iM21644e2) < 0) {
                return null;
            }
            i10++;
            i11 = iM21644e3;
        }
        return UInt.m21643d(i11);
    }

    /* JADX INFO: renamed from: d */
    public static final short m6986d(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        UShort uShortM6988f = m6988f(str, i9);
        if (uShortM6988f != null) {
            return uShortM6988f.getData();
        }
        StringNumberConversions.m7119l(str);
        throw new ExceptionsH();
    }

    /* JADX INFO: renamed from: e */
    public static final UShort m6987e(String str) {
        Intrinsics.m19859f(str, "<this>");
        return m6988f(str, 10);
    }

    /* JADX INFO: renamed from: f */
    public static final UShort m6988f(String str, int i9) {
        Intrinsics.m19859f(str, "<this>");
        UInt uIntM6985c = m6985c(str, i9);
        if (uIntM6985c == null) {
            return null;
        }
        int data = uIntM6985c.getData();
        if (Integer.compareUnsigned(data, UInt.m21644e(SupportMenu.USER_MASK)) > 0) {
            return null;
        }
        return UShort.m21573d(UShort.m21574e((short) data));
    }
}
