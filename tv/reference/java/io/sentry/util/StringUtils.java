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
/* JADX INFO: loaded from: classes2.dex */
public final class StringUtils {

    /* JADX INFO: renamed from: a */
    public static final Charset f16027a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    public static final Pattern f16028b = Pattern.compile("[\\W_]+");

    /* JADX INFO: renamed from: a */
    public static String m18596a(long j9) {
        if (-1000 < j9 && j9 < 1000) {
            return j9 + " B";
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("kMGTPE");
        while (true) {
            if (j9 > -999950 && j9 < 999950) {
                return String.format(Locale.ROOT, "%.1f %cB", Double.valueOf(j9 / 1000.0d), Character.valueOf(stringCharacterIterator.current()));
            }
            j9 /= 1000;
            stringCharacterIterator.next();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18597b(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            try {
                return new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-1").digest(str.getBytes(f16027a))).toString(16)).toString();
            } catch (NoSuchAlgorithmException e9) {
                iLogger.mo15856b(SentryLevel.INFO, "SHA-1 isn't available to calculate the hash.", e9);
            } catch (Throwable th) {
                iLogger.mo15857c(SentryLevel.INFO, "string: %s could not calculate its hash", th, str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m18598c(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] strArrSplit = f16028b.split(str, -1);
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            sb.append(m18599d(str2));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m18599d(String str) {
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
    public static String m18600e(String str) {
        int i9;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return (iLastIndexOf < 0 || str.length() <= (i9 = iLastIndexOf + 1)) ? str : str.substring(i9);
    }

    /* JADX INFO: renamed from: f */
    public static String m18601f(String str) {
        return str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
    }

    /* JADX INFO: renamed from: g */
    public static String m18602g(String str, String str2) {
        return (str == null || str2 == null || !str.startsWith(str2) || !str.endsWith(str2)) ? str : str.substring(str2.length(), str.length() - str2.length());
    }

    /* JADX INFO: renamed from: h */
    public static String m18603h(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }
}
