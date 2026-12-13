package p197V7;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.w, reason: use source file name */
/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"", "", "m", "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "n", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", "o", "(Ljava/lang/String;)Ljava/lang/Long;", "p", "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "l", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/text/StringsKt")
public class StringNumberConversions extends StringNumberConversionsJVM2 {
    /* JADX INFO: renamed from: l */
    public static final Void m7119l(String input) {
        Intrinsics.m19859f(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    /* JADX INFO: renamed from: m */
    public static Integer m7120m(String str) {
        Intrinsics.m19859f(str, "<this>");
        return m7121n(str, 10);
    }

    /* JADX INFO: renamed from: n */
    public static final Integer m7121n(String str, int i9) {
        boolean z9;
        int i10;
        int i11;
        Intrinsics.m19859f(str, "<this>");
        CharJVM.m6993a(i9);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        int i13 = -2147483647;
        if (Intrinsics.m19861h(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i13 = Integer.MIN_VALUE;
                z9 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z9 = false;
            }
        } else {
            z9 = false;
            i10 = 0;
        }
        int i14 = -59652323;
        while (i10 < length) {
            int iM6994b = CharJVM.m6994b(str.charAt(i10), i9);
            if (iM6994b < 0) {
                return null;
            }
            if ((i12 < i14 && (i14 != -59652323 || i12 < (i14 = i13 / i9))) || (i11 = i12 * i9) < i13 + iM6994b) {
                return null;
            }
            i12 = i11 - iM6994b;
            i10++;
        }
        return z9 ? Integer.valueOf(i12) : Integer.valueOf(-i12);
    }

    /* JADX INFO: renamed from: o */
    public static Long m7122o(String str) {
        Intrinsics.m19859f(str, "<this>");
        return m7123p(str, 10);
    }

    /* JADX INFO: renamed from: p */
    public static final Long m7123p(String str, int i9) {
        boolean z9;
        Intrinsics.m19859f(str, "<this>");
        CharJVM.m6993a(i9);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        long j9 = -9223372036854775807L;
        if (Intrinsics.m19861h(cCharAt, 48) < 0) {
            z9 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j9 = Long.MIN_VALUE;
                i10 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z9 = false;
                i10 = 1;
            }
        } else {
            z9 = false;
        }
        long j10 = -256204778801521550L;
        long j11 = 0;
        long j12 = -256204778801521550L;
        while (i10 < length) {
            int iM6994b = CharJVM.m6994b(str.charAt(i10), i9);
            if (iM6994b < 0) {
                return null;
            }
            if (j11 < j12) {
                if (j12 == j10) {
                    j12 = j9 / ((long) i9);
                    if (j11 < j12) {
                    }
                }
                return null;
            }
            long j13 = j11 * ((long) i9);
            long j14 = iM6994b;
            if (j13 < j9 + j14) {
                return null;
            }
            j11 = j13 - j14;
            i10++;
            j10 = -256204778801521550L;
        }
        return z9 ? Long.valueOf(j11) : Long.valueOf(-j11);
    }
}
