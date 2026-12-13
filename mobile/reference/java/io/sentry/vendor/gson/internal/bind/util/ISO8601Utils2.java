package io.sentry.vendor.gson.internal.bind.util;

import ch.qos.logback.core.CoreConstants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.vendor.gson.internal.bind.util.a, reason: use source file name */
/* JADX INFO: compiled from: ISO8601Utils.java */
/* JADX INFO: loaded from: classes3.dex */
public class ISO8601Utils2 {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f35900a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a */
    public static boolean m32799a(String str, int i10, char c10) {
        return i10 < str.length() && str.charAt(i10) == c10;
    }

    /* JADX INFO: renamed from: b */
    public static String m32800b(Date date, boolean z9) {
        return m32801c(date, z9, f35900a);
    }

    /* JADX INFO: renamed from: c */
    public static String m32801c(Date date, boolean z9, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(19 + (z9 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        m32803e(sb, gregorianCalendar.get(1), 4);
        char c10 = CoreConstants.DASH_CHAR;
        sb.append(CoreConstants.DASH_CHAR);
        m32803e(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append(CoreConstants.DASH_CHAR);
        m32803e(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        m32803e(sb, gregorianCalendar.get(11), 2);
        sb.append(CoreConstants.COLON_CHAR);
        m32803e(sb, gregorianCalendar.get(12), 2);
        sb.append(CoreConstants.COLON_CHAR);
        m32803e(sb, gregorianCalendar.get(13), 2);
        if (z9) {
            sb.append(CoreConstants.DOT);
            m32803e(sb, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i10 = offset / 60000;
            int iAbs = Math.abs(i10 / 60);
            int iAbs2 = Math.abs(i10 % 60);
            if (offset >= 0) {
                c10 = '+';
            }
            sb.append(c10);
            m32803e(sb, iAbs, 2);
            sb.append(CoreConstants.COLON_CHAR);
            m32803e(sb, iAbs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static int m32802d(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '0' || cCharAt > '9') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: e */
    public static void m32803e(StringBuilder sb, int i10, int i11) {
        String string = Integer.toString(i10);
        for (int length = i11 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01f1, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public static Date m32804f(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        String message;
        int i10;
        int i11;
        int i12;
        int iM32805g;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int iM32805g2 = m32805g(str, index, i13);
            if (m32799a(str, i13, CoreConstants.DASH_CHAR)) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int iM32805g3 = m32805g(str, i13, i14);
            if (m32799a(str, i14, CoreConstants.DASH_CHAR)) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int iM32805g4 = m32805g(str, i14, i15);
            boolean zM32799a = m32799a(str, i15, 'T');
            if (!zM32799a && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM32805g2, iM32805g3 - 1, iM32805g4);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (zM32799a) {
                int i16 = i14 + 5;
                int iM32805g5 = m32805g(str, i14 + 3, i16);
                if (m32799a(str, i16, CoreConstants.COLON_CHAR)) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int iM32805g6 = m32805g(str, i16, i17);
                if (m32799a(str, i17, CoreConstants.COLON_CHAR)) {
                    i17 = i16 + 3;
                }
                if (str.length() <= i17 || (cCharAt = str.charAt(i17)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i11 = iM32805g6;
                    i12 = 0;
                    iM32805g = 0;
                    i15 = i17;
                    i10 = iM32805g5;
                } else {
                    int i18 = i17 + 2;
                    iM32805g = m32805g(str, i17, i18);
                    if (iM32805g > 59 && iM32805g < 63) {
                        iM32805g = 59;
                    }
                    if (m32799a(str, i18, CoreConstants.DOT)) {
                        int i19 = i17 + 3;
                        int iM32802d = m32802d(str, i17 + 4);
                        int iMin = Math.min(iM32802d, i17 + 6);
                        int iM32805g7 = m32805g(str, i19, iMin);
                        int i20 = iMin - i19;
                        if (i20 == 1) {
                            iM32805g7 *= 100;
                        } else if (i20 == 2) {
                            iM32805g7 *= 10;
                        }
                        i10 = iM32805g5;
                        i15 = iM32802d;
                        i11 = iM32805g6;
                        i12 = iM32805g7;
                    } else {
                        i10 = iM32805g5;
                        i15 = i18;
                        i11 = iM32805g6;
                        i12 = 0;
                    }
                }
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                iM32805g = 0;
            }
            if (str.length() <= i15) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i15);
            if (cCharAt2 == 'Z') {
                timeZone = f35900a;
                length = i15 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i15);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i15 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = f35900a;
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
            gregorianCalendar2.set(1, iM32805g2);
            gregorianCalendar2.set(2, iM32805g3 - 1);
            gregorianCalendar2.set(5, iM32805g4);
            gregorianCalendar2.set(11, i10);
            gregorianCalendar2.set(12, i11);
            gregorianCalendar2.set(13, iM32805g);
            gregorianCalendar2.set(14, i12);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IllegalArgumentException e10) {
            e = e10;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e12) {
            e = e12;
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m32805g(String str, int i10, int i11) {
        int i12;
        int i13;
        if (i10 < 0 || i11 > str.length() || i10 > i11) {
            throw new NumberFormatException(str);
        }
        if (i10 < i11) {
            i13 = i10 + 1;
            int iDigit = Character.digit(str.charAt(i10), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = -iDigit;
        } else {
            i12 = 0;
            i13 = i10;
        }
        while (i13 < i11) {
            int i14 = i13 + 1;
            int iDigit2 = Character.digit(str.charAt(i13), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = (i12 * 10) - iDigit2;
            i13 = i14;
        }
        return -i12;
    }
}
