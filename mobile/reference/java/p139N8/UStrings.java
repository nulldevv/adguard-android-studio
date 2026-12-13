package p139N8;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.ExceptionsH;
import p323e7.UInt;
import p323e7.UShort;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.B, reason: use source file name */
/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Le7/w;", "", "radix", "", "a", "(II)Ljava/lang/String;", "Le7/B;", "e", "(Ljava/lang/String;I)S", "b", "(Ljava/lang/String;I)I", "f", "(Ljava/lang/String;)Le7/B;", "g", "(Ljava/lang/String;I)Le7/B;", "c", "(Ljava/lang/String;)Le7/w;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)Le7/w;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class UStrings {
    /* JADX INFO: renamed from: a */
    public static final String m8831a(int i10, int i11) {
        String string = Long.toString(((long) i10) & 4294967295L, CharJVM.m8842a(i11));
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final int m8832b(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        UInt uIntM8834d = m8834d(str, i10);
        if (uIntM8834d != null) {
            return uIntM8834d.getData();
        }
        StringNumberConversions.m8973l(str);
        throw new ExceptionsH();
    }

    /* JADX INFO: renamed from: c */
    public static final UInt m8833c(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return m8834d(str, 10);
    }

    /* JADX INFO: renamed from: d */
    public static final UInt m8834d(String str, int i10) {
        int i11;
        Intrinsics3.m34267g(str, "<this>");
        CharJVM.m8842a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics3.m34269i(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iM27700d = UInt.m27700d(i10);
        int iDivideUnsigned = 119304647;
        while (i11 < length) {
            int iM8843b = CharJVM.m8843b(str.charAt(i11), i10);
            if (iM8843b < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iM27700d);
                    if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iM27700d2 = UInt.m27700d(i12 * iM27700d);
            int iM27700d3 = UInt.m27700d(UInt.m27700d(iM8843b) + iM27700d2);
            if (Integer.compareUnsigned(iM27700d3, iM27700d2) < 0) {
                return null;
            }
            i11++;
            i12 = iM27700d3;
        }
        return UInt.m27699c(i12);
    }

    /* JADX INFO: renamed from: e */
    public static final short m8835e(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        UShort uShortM8837g = m8837g(str, i10);
        if (uShortM8837g != null) {
            return uShortM8837g.getData();
        }
        StringNumberConversions.m8973l(str);
        throw new ExceptionsH();
    }

    /* JADX INFO: renamed from: f */
    public static final UShort m8836f(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return m8837g(str, 10);
    }

    /* JADX INFO: renamed from: g */
    public static final UShort m8837g(String str, int i10) {
        Intrinsics3.m34267g(str, "<this>");
        UInt uIntM8834d = m8834d(str, i10);
        if (uIntM8834d == null) {
            return null;
        }
        int data = uIntM8834d.getData();
        if (Integer.compareUnsigned(data, UInt.m27700d(SupportMenu.USER_MASK)) > 0) {
            return null;
        }
        return UShort.m27629c(UShort.m27630d((short) data));
    }
}
