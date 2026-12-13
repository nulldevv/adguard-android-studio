package io.sentry.metrics;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;

/* JADX INFO: renamed from: io.sentry.metrics.f, reason: use source file name */
/* JADX INFO: compiled from: MetricType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum MetricType2 {
    Counter("c"),
    Gauge("g"),
    Distribution(DateTokenConverter.CONVERTER_KEY),
    Set("s");

    final String statsdCode;

    MetricType2(String str) {
        this.statsdCode = str;
    }
}
