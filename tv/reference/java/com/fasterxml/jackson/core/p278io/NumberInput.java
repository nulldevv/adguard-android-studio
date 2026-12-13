package com.fasterxml.jackson.core.p278io;

import androidx.core.location.LocationRequestCompat;
import java.math.BigDecimal;
import kotlinx.datetime.internal.dateCalculations;

/* JADX INFO: loaded from: classes2.dex */
public final class NumberInput {
    static final long L_BILLION = 1000000000;
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    static final String MAX_LONG_STR = String.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);

    private static NumberFormatException _badBD(String str) {
        return new NumberFormatException("Value \"" + str + "\" can not be represented as BigDecimal");
    }

    public static boolean inLongRange(char[] cArr, int i9, int i10, boolean z9) {
        String str = z9 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str.length();
        if (i10 < length) {
            return true;
        }
        if (i10 > length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = cArr[i9 + i11] - str.charAt(i11);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static double parseAsDouble(String str, double d9) {
        if (str == null) {
            return d9;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return d9;
        }
        try {
            return parseDouble(strTrim);
        } catch (NumberFormatException unused) {
            return d9;
        }
    }

    public static int parseAsInt(String str, int i9) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i9;
        }
        int i10 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i10 = 1;
            }
        }
        while (i10 < length) {
            char cCharAt2 = strTrim.charAt(i10);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return i9;
                }
            }
            i10++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i9;
        }
    }

    public static long parseAsLong(String str, long j9) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j9;
        }
        int i9 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i9 = 1;
            }
        }
        while (i9 < length) {
            char cCharAt2 = strTrim.charAt(i9);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return j9;
                }
            }
            i9++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j9;
        }
    }

    public static BigDecimal parseBigDecimal(String str) {
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException unused) {
            throw _badBD(str);
        }
    }

    public static double parseDouble(String str) {
        if (NASTY_SMALL_DOUBLE.equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    public static int parseInt(char[] cArr, int i9, int i10) {
        int i11 = cArr[(i9 + i10) - 1] - '0';
        switch (i10) {
            case 9:
                i11 += (cArr[i9] - '0') * 100000000;
                i9++;
            case 8:
                i11 += (cArr[i9] - '0') * 10000000;
                i9++;
            case 7:
                i11 += (cArr[i9] - '0') * dateCalculations.NANOS_PER_MILLI;
                i9++;
            case 6:
                i11 += (cArr[i9] - '0') * 100000;
                i9++;
            case 5:
                i11 += (cArr[i9] - '0') * 10000;
                i9++;
            case 4:
                i11 += (cArr[i9] - '0') * 1000;
                i9++;
            case 3:
                i11 += (cArr[i9] - '0') * 100;
                i9++;
            case 2:
                return i11 + ((cArr[i9] - '0') * 10);
            default:
                return i11;
        }
    }

    public static long parseLong(char[] cArr, int i9, int i10) {
        int i11 = i10 - 9;
        return (((long) parseInt(cArr, i9, i11)) * L_BILLION) + ((long) parseInt(cArr, i9 + i11, 9));
    }

    public static BigDecimal parseBigDecimal(char[] cArr) {
        return parseBigDecimal(cArr, 0, cArr.length);
    }

    public static long parseLong(String str) {
        if (str.length() <= 9) {
            return parseInt(str);
        }
        return Long.parseLong(str);
    }

    public static boolean inLongRange(String str, boolean z9) {
        String str2 = z9 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            int iCharAt = str.charAt(i9) - str2.charAt(i9);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static BigDecimal parseBigDecimal(char[] cArr, int i9, int i10) {
        try {
            return new BigDecimal(cArr, i9, i10);
        } catch (NumberFormatException unused) {
            throw _badBD(new String(cArr, i9, i10));
        }
    }

    public static int parseInt(String str) {
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i9 = 1;
        boolean z9 = cCharAt == '-';
        if (z9) {
            if (length != 1 && length <= 10) {
                cCharAt = str.charAt(1);
                i9 = 2;
            } else {
                return Integer.parseInt(str);
            }
        } else if (length > 9) {
            return Integer.parseInt(str);
        }
        if (cCharAt > '9' || cCharAt < '0') {
            return Integer.parseInt(str);
        }
        int i10 = cCharAt - '0';
        if (i9 < length) {
            int i11 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return Integer.parseInt(str);
            }
            i10 = (i10 * 10) + (cCharAt2 - '0');
            if (i11 < length) {
                int i12 = i9 + 2;
                char cCharAt3 = str.charAt(i11);
                if (cCharAt3 > '9' || cCharAt3 < '0') {
                    return Integer.parseInt(str);
                }
                i10 = (i10 * 10) + (cCharAt3 - '0');
                if (i12 < length) {
                    while (true) {
                        int i13 = i12 + 1;
                        char cCharAt4 = str.charAt(i12);
                        if (cCharAt4 > '9' || cCharAt4 < '0') {
                            break;
                        }
                        i10 = (i10 * 10) + (cCharAt4 - '0');
                        if (i13 < length) {
                            i12 = i13;
                        }
                    }
                    return Integer.parseInt(str);
                }
            }
        }
        return z9 ? -i10 : i10;
    }
}
