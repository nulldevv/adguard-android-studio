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
/* JADX INFO: loaded from: classes3.dex */
public final class DateUtils2 {
    /* JADX INFO: renamed from: a */
    public static long m31809a(Date date) {
        return m31816h(date.getTime());
    }

    /* JADX INFO: renamed from: b */
    public static double m31810b(Date date) {
        return m31817i(date.getTime());
    }

    /* JADX INFO: renamed from: c */
    public static Date m31811c() {
        return Calendar.getInstance(ISO8601Utils2.f35900a).getTime();
    }

    /* JADX INFO: renamed from: d */
    public static Date m31812d(long j10) {
        Calendar calendar = Calendar.getInstance(ISO8601Utils2.f35900a);
        calendar.setTimeInMillis(j10);
        return calendar.getTime();
    }

    /* JADX INFO: renamed from: e */
    public static Date m31813e(String str) {
        try {
            return ISO8601Utils2.m32804f(str, new ParsePosition(0));
        } catch (ParseException unused) {
            throw new IllegalArgumentException("timestamp is not ISO format " + str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Date m31814f(String str) {
        try {
            return m31812d(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException("timestamp is not millis format " + str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m31815g(Date date) {
        return ISO8601Utils2.m32800b(date, true);
    }

    /* JADX INFO: renamed from: h */
    public static long m31816h(long j10) {
        return j10 * 1000000;
    }

    /* JADX INFO: renamed from: i */
    public static double m31817i(double d10) {
        return d10 / 1000.0d;
    }

    /* JADX INFO: renamed from: j */
    public static Date m31818j(long j10) {
        return m31812d(Double.valueOf(m31819k(j10)).longValue());
    }

    /* JADX INFO: renamed from: k */
    public static double m31819k(double d10) {
        return d10 / 1000000.0d;
    }

    /* JADX INFO: renamed from: l */
    public static double m31820l(long j10) {
        return j10 / 1.0E9d;
    }

    /* JADX INFO: renamed from: m */
    public static long m31821m(long j10) {
        return j10 * 1000000000;
    }

    /* JADX INFO: renamed from: n */
    public static Date m31822n(SentryDate sentryDate) {
        if (sentryDate == null) {
            return null;
        }
        return m31823o(sentryDate);
    }

    /* JADX INFO: renamed from: o */
    public static Date m31823o(SentryDate sentryDate) {
        return m31818j(sentryDate.mo31685j());
    }
}
