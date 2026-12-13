package io.sentry.metrics;

import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.metrics.b, reason: use source file name */
/* JADX INFO: compiled from: GaugeMetric.java */
/* JADX INFO: loaded from: classes3.dex */
public final class GaugeMetric extends Metric {

    /* JADX INFO: renamed from: e */
    public double f35396e;

    /* JADX INFO: renamed from: f */
    public double f35397f;

    /* JADX INFO: renamed from: g */
    public double f35398g;

    /* JADX INFO: renamed from: h */
    public double f35399h;

    /* JADX INFO: renamed from: i */
    public int f35400i;

    @Override // io.sentry.metrics.Metric
    /* JADX INFO: renamed from: e */
    public int mo31857e() {
        return 5;
    }

    @Override // io.sentry.metrics.Metric
    /* JADX INFO: renamed from: f */
    public Iterable<?> mo31858f() {
        return Arrays.asList(Double.valueOf(this.f35396e), Double.valueOf(this.f35397f), Double.valueOf(this.f35398g), Double.valueOf(this.f35399h), Integer.valueOf(this.f35400i));
    }

    /* JADX INFO: renamed from: g */
    public int m31859g() {
        return this.f35400i;
    }

    /* JADX INFO: renamed from: h */
    public double m31860h() {
        return this.f35398g;
    }

    /* JADX INFO: renamed from: i */
    public double m31861i() {
        return this.f35397f;
    }

    /* JADX INFO: renamed from: j */
    public double m31862j() {
        return this.f35399h;
    }
}
