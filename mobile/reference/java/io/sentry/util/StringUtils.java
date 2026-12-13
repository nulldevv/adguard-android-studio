package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.StringCharacterIterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.util.v, reason: use source file name */
/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class StringUtils {

    /* JADX INFO: renamed from: a */
    public static final Charset f35879a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    public static final Pattern f35880b = Pattern.compile("[\\W_]+");

    /* JADX INFO: renamed from: a */
    public static String m32776a(long j10) {
        if (-1000 < j10 && j10 < 1000) {
            return j10 + " B";
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("kMGTPE");
        while (true) {
            if (j10 > -999950 && j10 < 999950) {
                return String.format(Locale.ROOT, "%.1f %cB", Double.valueOf(j10 / 1000.0d), Character.valueOf(stringCharacterIterator.current()));
            }
            j10 /= 1000;
            stringCharacterIterator.next();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m32777b(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            try {
                return new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-1").digest(str.getBytes(f35879a))).toString(16)).toString();
            } catch (NoSuchAlgorithmException e10) {
                iLogger.mo30036b(SentryLevel.INFO, "SHA-1 isn't available to calculate the hash.", e10);
            } catch (Throwable th) {
                iLogger.mo30037c(SentryLevel.INFO, "string: %s could not calculate its hash", th, str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m32778c(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] strArrSplit = f35880b.split(str, -1);
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            sb.append(m32779d(str2));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m32779d(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb.append(strSubstring.toUpperCase(locale));
        sb.append(str.substring(1).toLowerCase(locale));
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m32780e(String str) {
        int i10;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return (iLastIndexOf < 0 || str.length() <= (i10 = iLastIndexOf + 1)) ? str : str.substring(i10);
    }

    /* JADX INFO: renamed from: f */
    public static String m32781f(String str) {
        return str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
    }

    /* JADX INFO: renamed from: g */
    public static String m32782g(String str, String str2) {
        return (str == null || str2 == null || !str.startsWith(str2) || !str.endsWith(str2)) ? str : str.substring(str2.length(), str.length() - str2.length());
    }

    /* JADX INFO: renamed from: h */
    public static String m32783h(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }
}
