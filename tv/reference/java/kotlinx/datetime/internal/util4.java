package kotlinx.datetime.internal;

import ch.qos.logback.core.CoreConstants;
import p197V7.Strings2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.UtilKt, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0004*\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\bH\u0000¨\u0006\u000b"}, m19802d2 = {"removeLeadingZerosFromLongYearForm", "", "input", "minStringLengthAfterYear", "", "removeLeadingZerosFromLongYearFormLocalDate", "removeLeadingZerosFromLongYearFormLocalDateTime", "asciiDigitToInt", "", "isAsciiDigit", "", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class util4 {
    public static final int asciiDigitToInt(char c9) {
        return c9 - '0';
    }

    public static final boolean isAsciiDigit(char c9) {
        return '0' <= c9 && c9 < ':';
    }

    private static final String removeLeadingZerosFromLongYearForm(String str, int i9) {
        int iM7188b0;
        if (str.length() < i9 + 12) {
            return str;
        }
        int i10 = 0;
        if (!Strings2.m7162O("+-", str.charAt(0), false, 2, null) || (iM7188b0 = Strings2.m7188b0(str, CoreConstants.DASH_CHAR, 1, false, 4, null)) < 12) {
            return str;
        }
        while (true) {
            int i11 = i10 + 1;
            if (str.charAt(i11) != '0') {
                break;
            }
            i10 = i11;
        }
        return iM7188b0 - i10 >= 12 ? str : Strings2.m7212t0(str, 1, iM7188b0 - 10).toString();
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDate(String input) {
        Intrinsics.m19859f(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 6);
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDateTime(String input) {
        Intrinsics.m19859f(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 12);
    }
}
