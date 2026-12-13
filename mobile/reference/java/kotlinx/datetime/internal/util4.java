package kotlinx.datetime.internal;

import ch.qos.logback.core.CoreConstants;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.UtilKt, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0004*\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\bH\u0000¨\u0006\u000b"}, m34209d2 = {"removeLeadingZerosFromLongYearForm", "", "input", "minStringLengthAfterYear", "", "removeLeadingZerosFromLongYearFormLocalDate", "removeLeadingZerosFromLongYearFormLocalDateTime", "asciiDigitToInt", "", "isAsciiDigit", "", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class util4 {
    public static final int asciiDigitToInt(char c10) {
        return c10 - '0';
    }

    public static final boolean isAsciiDigit(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    private static final String removeLeadingZerosFromLongYearForm(String str, int i10) {
        int iM9042b0;
        if (str.length() < i10 + 12) {
            return str;
        }
        int i11 = 0;
        if (!Strings2.m9016O("+-", str.charAt(0), false, 2, null) || (iM9042b0 = Strings2.m9042b0(str, CoreConstants.DASH_CHAR, 1, false, 4, null)) < 12) {
            return str;
        }
        while (true) {
            int i12 = i11 + 1;
            if (str.charAt(i12) != '0') {
                break;
            }
            i11 = i12;
        }
        return iM9042b0 - i11 >= 12 ? str : Strings2.m9066t0(str, 1, iM9042b0 - 10).toString();
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDate(String input) {
        Intrinsics3.m34267g(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 6);
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDateTime(String input) {
        Intrinsics3.m34267g(input, "input");
        return removeLeadingZerosFromLongYearForm(input.toString(), 12);
    }
}
