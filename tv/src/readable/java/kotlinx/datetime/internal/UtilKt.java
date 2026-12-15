package kotlinx.datetime.internal;

import V7.o;
import kotlin.jvm.internal.p;

/** util.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0004*\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\bH\u0000\u00a8\u0006\u000b"},
    d2 = {"removeLeadingZerosFromLongYearForm", "", "input", "minStringLengthAfterYear", "", "removeLeadingZerosFromLongYearFormLocalDate", "removeLeadingZerosFromLongYearFormLocalDateTime", "asciiDigitToInt", "", "isAsciiDigit", "", "kotlinx-datetime"},
    k = 2,
    mv = {1, 9, 0},
    xi = 48
)
public final class UtilKt {
    private UtilKt() {}

    public static final int asciiDigitToInt(char c4) {
        return c4 - 48;
    }

    public static final boolean isAsciiDigit(char c4) {
        boolean bl;
        boolean bl2 = bl = false;
        if ('0' <= c4) {
            bl2 = bl;
            if (c4 < ':') {
                bl2 = true;
            }
        }
        return bl2;
    }

    private static final String removeLeadingZerosFromLongYearForm(String string2, int n3) {
        String string3 = string2;
        if (string2.length() >= n3 + 12) {
            n3 = 0;
            if (!o.O((CharSequence)"+-", (char)string2.charAt(0), (boolean)false, (int)2, null)) {
                string3 = string2;
            } else {
                int n4;
                int n5 = o.b0((CharSequence)string2, (char)'-', (int)1, (boolean)false, (int)4, null);
                if (n5 < 12) {
                    return string2;
                }
                while (string2.charAt(n4 = n3 + 1) == '0') {
                    n3 = n4;
                }
                if (n5 - n3 >= 12) {
                    return string2;
                }
                string3 = ((Object)o.t0((CharSequence)string2, (int)1, (int)(n5 - 10))).toString();
            }
        }
        return string3;
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDate(String string2) {
        p.f(string2, "input");
        return UtilKt.removeLeadingZerosFromLongYearForm(string2.toString(), 6);
    }

    public static final String removeLeadingZerosFromLongYearFormLocalDateTime(String string2) {
        p.f(string2, "input");
        return UtilKt.removeLeadingZerosFromLongYearForm(string2.toString(), 12);
    }
}
