package io.sentry.metrics;

/** MetricType.java */
public enum f {
    Counter("c"),
    Gauge("g"),
    Distribution("d"),
    Set("s");

    final String statsdCode;

    f(String statsdCode) {
        this.statsdCode = statsdCode;
    }
}
