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
/* JADX INFO: loaded from: classes2.dex */
public class ISO8601Utils2 {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f16048a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a */
    public static boolean m18619a(String str, int i9, char c9) {
        return i9 < str.length() && str.charAt(i9) == c9;
    }

    /* JADX INFO: renamed from: b */
    public static String m18620b(Date date, boolean z9) {
        return m18621c(date, z9, f16048a);
    }

    /* JADX INFO: renamed from: c */
    public static String m18621c(Date date, boolean z9, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(19 + (z9 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        m18623e(sb, gregorianCalendar.get(1), 4);
        char c9 = CoreConstants.DASH_CHAR;
        sb.append(CoreConstants.DASH_CHAR);
        m18623e(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append(CoreConstants.DASH_CHAR);
        m18623e(sb, gregorianCalendar.get(5), 2);
        sb.append('T');
        m18623e(sb, gregorianCalendar.get(11), 2);
        sb.append(CoreConstants.COLON_CHAR);
        m18623e(sb, gregorianCalendar.get(12), 2);
        sb.append(CoreConstants.COLON_CHAR);
        m18623e(sb, gregorianCalendar.get(13), 2);
        if (z9) {
            sb.append(CoreConstants.DOT);
            m18623e(sb, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i9 = offset / 60000;
            int iAbs = Math.abs(i9 / 60);
            int iAbs2 = Math.abs(i9 % 60);
            if (offset >= 0) {
                c9 = '+';
            }
            sb.append(c9);
            m18623e(sb, iAbs, 2);
            sb.append(CoreConstants.COLON_CHAR);
            m18623e(sb, iAbs2, 2);
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static int m18622d(String str, int i9) {
        while (i9 < str.length()) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < '0' || cCharAt > '9') {
                return i9;
            }
            i9++;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: e */
    public static void m18623e(StringBuilder sb, int i9, int i10) {
        String string = Integer.toString(i9);
        for (int length = i10 - string.length(); length > 0; length--) {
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
    public static Date m18624f(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        String message;
        int i9;
        int i10;
        int i11;
        int iM18625g;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i12 = index + 4;
            int iM18625g2 = m18625g(str, index, i12);
            if (m18619a(str, i12, CoreConstants.DASH_CHAR)) {
                i12 = index + 5;
            }
            int i13 = i12 + 2;
            int iM18625g3 = m18625g(str, i12, i13);
            if (m18619a(str, i13, CoreConstants.DASH_CHAR)) {
                i13 = i12 + 3;
            }
            int i14 = i13 + 2;
            int iM18625g4 = m18625g(str, i13, i14);
            boolean zM18619a = m18619a(str, i14, 'T');
            if (!zM18619a && str.length() <= i14) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM18625g2, iM18625g3 - 1, iM18625g4);
                parsePosition.setIndex(i14);
                return gregorianCalendar.getTime();
            }
            if (zM18619a) {
                int i15 = i13 + 5;
                int iM18625g5 = m18625g(str, i13 + 3, i15);
                if (m18619a(str, i15, CoreConstants.COLON_CHAR)) {
                    i15 = i13 + 6;
                }
                int i16 = i15 + 2;
                int iM18625g6 = m18625g(str, i15, i16);
                if (m18619a(str, i16, CoreConstants.COLON_CHAR)) {
                    i16 = i15 + 3;
                }
                if (str.length() <= i16 || (cCharAt = str.charAt(i16)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i10 = iM18625g6;
                    i11 = 0;
                    iM18625g = 0;
                    i14 = i16;
                    i9 = iM18625g5;
                } else {
                    int i17 = i16 + 2;
                    iM18625g = m18625g(str, i16, i17);
                    if (iM18625g > 59 && iM18625g < 63) {
                        iM18625g = 59;
                    }
                    if (m18619a(str, i17, CoreConstants.DOT)) {
                        int i18 = i16 + 3;
                        int iM18622d = m18622d(str, i16 + 4);
                        int iMin = Math.min(iM18622d, i16 + 6);
                        int iM18625g7 = m18625g(str, i18, iMin);
                        int i19 = iMin - i18;
                        if (i19 == 1) {
                            iM18625g7 *= 100;
                        } else if (i19 == 2) {
                            iM18625g7 *= 10;
                        }
                        i9 = iM18625g5;
                        i14 = iM18622d;
                        i10 = iM18625g6;
                        i11 = iM18625g7;
                    } else {
                        i9 = iM18625g5;
                        i14 = i17;
                        i10 = iM18625g6;
                        i11 = 0;
                    }
                }
            } else {
                i9 = 0;
                i10 = 0;
                i11 = 0;
                iM18625g = 0;
            }
            if (str.length() <= i14) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 == 'Z') {
                timeZone = f16048a;
                length = i14 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i14);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i14 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = f16048a;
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
            gregorianCalendar2.set(1, iM18625g2);
            gregorianCalendar2.set(2, iM18625g3 - 1);
            gregorianCalendar2.set(5, iM18625g4);
            gregorianCalendar2.set(11, i9);
            gregorianCalendar2.set(12, i10);
            gregorianCalendar2.set(13, iM18625g);
            gregorianCalendar2.set(14, i11);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IllegalArgumentException e9) {
            e = e9;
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
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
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
        } catch (NumberFormatException e11) {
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
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m18625g(String str, int i9, int i10) {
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
}
