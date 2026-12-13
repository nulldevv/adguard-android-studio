package io.sentry.metrics;

import io.sentry.MeasurementUnit;
import io.sentry.util.Random;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.metrics.h, reason: use source file name */
/* JADX INFO: compiled from: MetricsHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MetricsHelper {

    /* JADX INFO: renamed from: a */
    public static final Pattern f35407a = Pattern.compile("\\W+");

    /* JADX INFO: renamed from: b */
    public static final Pattern f35408b = Pattern.compile("[^\\w\\-.]+");

    /* JADX INFO: renamed from: c */
    public static final Pattern f35409c = Pattern.compile("[^\\w\\-./]+");

    /* JADX INFO: renamed from: d */
    public static long f35410d = (long) (new Random().m32764d() * 10000.0f);

    /* JADX INFO: renamed from: a */
    public static void m31869a(long j10, Collection<Metric> collection, StringBuilder sb) {
        for (Metric metric : collection) {
            sb.append(m31873e(metric.m31865a()));
            sb.append("@");
            sb.append(m31876h(m31872d(metric.m31868d())));
            for (Object obj : metric.mo31858f()) {
                sb.append(":");
                sb.append(obj);
            }
            sb.append("|");
            sb.append(metric.m31867c().statsdCode);
            Map<String, String> mapM31866b = metric.m31866b();
            if (mapM31866b != null) {
                sb.append("|#");
                boolean z9 = true;
                for (Map.Entry<String, String> entry : mapM31866b.entrySet()) {
                    String strM31874f = m31874f(entry.getKey());
                    if (z9) {
                        z9 = false;
                    } else {
                        sb.append(",");
                    }
                    sb.append(strM31874f);
                    sb.append(":");
                    sb.append(m31875g(entry.getValue()));
                }
            }
            sb.append("|T");
            sb.append(j10);
            sb.append("\n");
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m31870b(long j10) {
        return (j10 - 10000) - f35410d;
    }

    /* JADX INFO: renamed from: c */
    public static long m31871c(long j10) {
        long j11 = ((j10 / 1000) / 10) * 10;
        return j10 >= 0 ? j11 : j11 - 1;
    }

    /* JADX INFO: renamed from: d */
    public static String m31872d(MeasurementUnit measurementUnit) {
        return measurementUnit != null ? measurementUnit.apiName() : "none";
    }

    /* JADX INFO: renamed from: e */
    public static String m31873e(String str) {
        return f35408b.matcher(str).replaceAll("_");
    }

    /* JADX INFO: renamed from: f */
    public static String m31874f(String str) {
        return f35409c.matcher(str).replaceAll("");
    }

    /* JADX INFO: renamed from: g */
    public static String m31875g(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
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
    public static String m31876h(String str) {
        return f35407a.matcher(str).replaceAll("");
    }
}
