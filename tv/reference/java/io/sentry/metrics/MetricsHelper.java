package io.sentry.metrics;

import io.sentry.MeasurementUnit;
import io.sentry.util.Random3;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.metrics.h, reason: use source file name */
/* JADX INFO: compiled from: MetricsHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MetricsHelper {

    /* JADX INFO: renamed from: a */
    public static final Pattern f15555a = Pattern.compile("\\W+");

    /* JADX INFO: renamed from: b */
    public static final Pattern f15556b = Pattern.compile("[^\\w\\-.]+");

    /* JADX INFO: renamed from: c */
    public static final Pattern f15557c = Pattern.compile("[^\\w\\-./]+");

    /* JADX INFO: renamed from: d */
    public static long f15558d = (long) (new Random3().m18584d() * 10000.0f);

    /* JADX INFO: renamed from: a */
    public static void m17689a(long j9, Collection<Metric> collection, StringBuilder sb) {
        for (Metric metric : collection) {
            sb.append(m17693e(metric.m17685a()));
            sb.append("@");
            sb.append(m17696h(m17692d(metric.m17688d())));
            for (Object obj : metric.mo17678f()) {
                sb.append(":");
                sb.append(obj);
            }
            sb.append("|");
            sb.append(metric.m17687c().statsdCode);
            Map<String, String> mapM17686b = metric.m17686b();
            if (mapM17686b != null) {
                sb.append("|#");
                boolean z9 = true;
                for (Map.Entry<String, String> entry : mapM17686b.entrySet()) {
                    String strM17694f = m17694f(entry.getKey());
                    if (z9) {
                        z9 = false;
                    } else {
                        sb.append(",");
                    }
                    sb.append(strM17694f);
                    sb.append(":");
                    sb.append(m17695g(entry.getValue()));
                }
            }
            sb.append("|T");
            sb.append(j9);
            sb.append("\n");
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m17690b(long j9) {
        return (j9 - 10000) - f15558d;
    }

    /* JADX INFO: renamed from: c */
    public static long m17691c(long j9) {
        long j10 = ((j9 / 1000) / 10) * 10;
        return j9 >= 0 ? j10 : j10 - 1;
    }

    /* JADX INFO: renamed from: d */
    public static String m17692d(MeasurementUnit measurementUnit) {
        return measurementUnit != null ? measurementUnit.apiName() : "none";
    }

    /* JADX INFO: renamed from: e */
    public static String m17693e(String str) {
        return f15556b.matcher(str).replaceAll("_");
    }

    /* JADX INFO: renamed from: f */
    public static String m17694f(String str) {
        return f15557c.matcher(str).replaceAll("");
    }

    /* JADX INFO: renamed from: g */
    public static String m17695g(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '|') {
                sb.append("\\u{7c}");
            } else if (cCharAt == ',') {
                sb.append("\\u{2c}");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m17696h(String str) {
        return f15555a.matcher(str).replaceAll("");
    }
}
