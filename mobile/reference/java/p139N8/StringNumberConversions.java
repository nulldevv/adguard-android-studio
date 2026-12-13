package p139N8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.w, reason: use source file name */
/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"", "", "m", "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "n", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", "o", "(Ljava/lang/String;)Ljava/lang/Long;", "p", "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "l", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/text/StringsKt")
public class StringNumberConversions extends StringNumberConversionsJVM2 {
    /* JADX INFO: renamed from: l */
    public static final Void m8973l(String input) {
        Intrinsics3.m34267g(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    /* JADX INFO: renamed from: m */
    public static Integer m8974m(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return m8975n(str, 10);
    }

    /* JADX INFO: renamed from: n */
    public static final Integer m8975n(String str, int i10) {
        boolean z9;
        int i11;
        int i12;
        Intrinsics3.m34267g(str, "<this>");
        CharJVM.m8842a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        int i14 = -2147483647;
        if (Intrinsics3.m34269i(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i14 = Integer.MIN_VALUE;
                z9 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z9 = false;
            }
        } else {
            z9 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int iM8843b = CharJVM.m8843b(str.charAt(i11), i10);
            if (iM8843b < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / i10))) || (i12 = i13 * i10) < i14 + iM8843b) {
                return null;
            }
            i13 = i12 - iM8843b;
            i11++;
        }
        return z9 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    /* JADX INFO: renamed from: o */
    public static Long m8976o(String str) {
        Intrinsics3.m34267g(str, "<this>");
        return m8977p(str, 10);
    }

    /* JADX INFO: renamed from: p */
    public static final Long m8977p(String str, int i10) {
        boolean z9;
        Intrinsics3.m34267g(str, "<this>");
        CharJVM.m8842a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        long j10 = -9223372036854775807L;
        if (Intrinsics3.m34269i(cCharAt, 48) < 0) {
            z9 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j10 = Long.MIN_VALUE;
                i11 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z9 = false;
                i11 = 1;
            }
        } else {
            z9 = false;
        }
        long j11 = -256204778801521550L;
        long j12 = 0;
        long j13 = -256204778801521550L;
        while (i11 < length) {
            int iM8843b = CharJVM.m8843b(str.charAt(i11), i10);
            if (iM8843b < 0) {
                return null;
            }
            if (j12 < j13) {
                if (j13 == j11) {
                    j13 = j10 / ((long) i10);
                    if (j12 < j13) {
                    }
                }
                return null;
            }
            long j14 = j12 * ((long) i10);
            long j15 = iM8843b;
            if (j14 < j10 + j15) {
                return null;
            }
            j12 = j14 - j15;
            i11++;
            j11 = -256204778801521550L;
        }
        return z9 ? Long.valueOf(j12) : Long.valueOf(-j12);
    }
}
