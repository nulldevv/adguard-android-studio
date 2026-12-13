package com.fasterxml.jackson.databind.util;

import ch.qos.logback.core.CoreConstants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ISO8601Utils {
    protected static final int DEF_8601_LEN = 29;
    private static final TimeZone TIMEZONE_Z = TimeZone.getTimeZone("UTC");

    private static boolean checkOffset(String str, int i9, char c9) {
        return i9 < str.length() && str.charAt(i9) == c9;
    }

    public static String format(Date date) {
        return format(date, false, TIMEZONE_Z);
    }

    private static int indexOfNonDigit(String str, int i9) {
        while (i9 < str.length()) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < '0' || cCharAt > '9') {
                return i9;
            }
            i9++;
        }
        return str.length();
    }

    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i9;
        int i10;
        int i11;
        int i12;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int i14 = parseInt(str, index, i13);
            if (checkOffset(str, i13, CoreConstants.DASH_CHAR)) {
                i13 = index + 5;
            }
            int i15 = i13 + 2;
            int i16 = parseInt(str, i13, i15);
            if (checkOffset(str, i15, CoreConstants.DASH_CHAR)) {
                i15 = i13 + 3;
            }
            int i17 = i15 + 2;
            int i18 = parseInt(str, i15, i17);
            boolean zCheckOffset = checkOffset(str, i17, 'T');
            if (!zCheckOffset && str.length() <= i17) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(i14, i16 - 1, i18);
                parsePosition.setIndex(i17);
                return gregorianCalendar.getTime();
            }
            if (zCheckOffset) {
                int i19 = i15 + 5;
                int i20 = parseInt(str, i15 + 3, i19);
                if (checkOffset(str, i19, CoreConstants.COLON_CHAR)) {
                    i19 = i15 + 6;
                }
                int i21 = i19 + 2;
                int i22 = parseInt(str, i19, i21);
                if (checkOffset(str, i21, CoreConstants.COLON_CHAR)) {
                    i21 = i19 + 3;
                }
                if (str.length() <= i21 || (cCharAt = str.charAt(i21)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i11 = 0;
                    i12 = 0;
                    i10 = i22;
                    i17 = i21;
                    i9 = i20;
                } else {
                    int i23 = i21 + 2;
                    i12 = parseInt(str, i21, i23);
                    if (i12 > 59 && i12 < 63) {
                        i12 = 59;
                    }
                    if (checkOffset(str, i23, CoreConstants.DOT)) {
                        int i24 = i21 + 3;
                        int iIndexOfNonDigit = indexOfNonDigit(str, i21 + 4);
                        int iMin = Math.min(iIndexOfNonDigit, i21 + 6);
                        int i25 = parseInt(str, i24, iMin);
                        int i26 = iMin - i24;
                        if (i26 == 1) {
                            i25 *= 100;
                        } else if (i26 == 2) {
                            i25 *= 10;
                        }
                        i9 = i20;
                        i17 = iIndexOfNonDigit;
                        i10 = i22;
                        i11 = i25;
                    } else {
                        i9 = i20;
                        i17 = i23;
                        i11 = 0;
                        i10 = i22;
                    }
                }
            } else {
                i9 = 0;
                i10 = 0;
                i11 = 0;
                i12 = 0;
            }
            if (str.length() <= i17) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i17);
            if (cCharAt2 == 'Z') {
                timeZone = TIMEZONE_Z;
                length = i17 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i17);
                length = i17 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = TIMEZONE_Z;
                } else {
                    String str3 = "GMT" + strSubstring;
                    TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                    String id = timeZone2.getID();
                    if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, i14);
            gregorianCalendar2.set(2, i16 - 1);
            gregorianCalendar2.set(5, i18);
            gregorianCalendar2.set(11, i9);
            gregorianCalendar2.set(12, i10);
            gregorianCalendar2.set(13, i12);
            gregorianCalendar2.set(14, i11);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (Exception e9) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            String message = e9.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e9.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date " + str2 + ": " + message, parsePosition.getIndex());
            parseException.initCause(e9);
            throw parseException;
        }
    }

    private static int parseInt(String str, int i9, int i10) {
        int i11;
        int i12;
        if (i9 < 0 || i10 > str.length() || i9 > i10) {
            throw new NumberFormatException(str);
        }
        if (i9 < i10) {
            i12 = i9 + 1;
            int iDigit = Character.digit(str.charAt(i9), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = -iDigit;
        } else {
            i11 = 0;
            i12 = i9;
        }
        while (i12 < i10) {
            int i13 = i12 + 1;
            int iDigit2 = Character.digit(str.charAt(i12), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i9, i10));
            }
            i11 = (i11 * 10) - iDigit2;
            i12 = i13;
        }
        return -i11;
    }

    public static String format(Date date, boolean z9) {
        return format(date, z9, TIMEZONE_Z);
    }

    @Deprecated
    public static String format(Date date, boolean z9, TimeZone timeZone) {
        return format(date, z9, timeZone, Locale.US);
    }

    public static String format(Date date, boolean z9, TimeZone timeZone, Locale locale) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(30);
        sb.append(String.format("%04d-%02d-%02dT%02d:%02d:%02d", Integer.valueOf(gregorianCalendar.get(1)), Integer.valueOf(gregorianCalendar.get(2) + 1), Integer.valueOf(gregorianCalendar.get(5)), Integer.valueOf(gregorianCalendar.get(11)), Integer.valueOf(gregorianCalendar.get(12)), Integer.valueOf(gregorianCalendar.get(13))));
        if (z9) {
            sb.append(String.format(".%03d", Integer.valueOf(gregorianCalendar.get(14))));
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i9 = offset / 60000;
            sb.append(String.format("%c%02d:%02d", Character.valueOf(offset < 0 ? CoreConstants.DASH_CHAR : '+'), Integer.valueOf(Math.abs(i9 / 60)), Integer.valueOf(Math.abs(i9 % 60))));
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }
}
