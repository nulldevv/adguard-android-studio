package io.sentry;

import io.sentry.vendor.gson.internal.bind.util.ISO8601Utils2;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: io.sentry.j, reason: use source file name */
/* JADX INFO: compiled from: DateUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DateUtils {
    /* JADX INFO: renamed from: a */
    public static long m17629a(Date date) {
        return m17636h(date.getTime());
    }

    /* JADX INFO: renamed from: b */
    public static double m17630b(Date date) {
        return m17637i(date.getTime());
    }

    /* JADX INFO: renamed from: c */
    public static Date m17631c() {
        return Calendar.getInstance(ISO8601Utils2.f16048a).getTime();
    }

    /* JADX INFO: renamed from: d */
    public static Date m17632d(long j9) {
        Calendar calendar = Calendar.getInstance(ISO8601Utils2.f16048a);
        calendar.setTimeInMillis(j9);
        return calendar.getTime();
    }

    /* JADX INFO: renamed from: e */
    public static Date m17633e(String str) {
        try {
            return ISO8601Utils2.m18624f(str, new ParsePosition(0));
        } catch (ParseException unused) {
            throw new IllegalArgumentException("timestamp is not ISO format " + str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Date m17634f(String str) {
        try {
            return m17632d(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("timestamp is not millis format " + str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m17635g(Date date) {
        return ISO8601Utils2.m18620b(date, true);
    }

    /* JADX INFO: renamed from: h */
    public static long m17636h(long j9) {
        return j9 * 1000000;
    }

    /* JADX INFO: renamed from: i */
    public static double m17637i(double d9) {
        return d9 / 1000.0d;
    }

    /* JADX INFO: renamed from: j */
    public static Date m17638j(long j9) {
        return m17632d(Double.valueOf(m17639k(j9)).longValue());
    }

    /* JADX INFO: renamed from: k */
    public static double m17639k(double d9) {
        return d9 / 1000000.0d;
    }

    /* JADX INFO: renamed from: l */
    public static double m17640l(long j9) {
        return j9 / 1.0E9d;
    }

    /* JADX INFO: renamed from: m */
    public static long m17641m(long j9) {
        return j9 * 1000000000;
    }

    /* JADX INFO: renamed from: n */
    public static Date m17642n(SentryDate sentryDate) {
        if (sentryDate == null) {
            return null;
        }
        return m17643o(sentryDate);
    }

    /* JADX INFO: renamed from: o */
    public static Date m17643o(SentryDate sentryDate) {
        return m17638j(sentryDate.mo17505j());
    }
}
