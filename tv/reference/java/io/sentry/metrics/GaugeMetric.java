package io.sentry.metrics;

import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.metrics.b, reason: use source file name */
/* JADX INFO: compiled from: GaugeMetric.java */
/* JADX INFO: loaded from: classes2.dex */
public final class GaugeMetric extends Metric {

    /* JADX INFO: renamed from: e */
    public double f15544e;

    /* JADX INFO: renamed from: f */
    public double f15545f;

    /* JADX INFO: renamed from: g */
    public double f15546g;

    /* JADX INFO: renamed from: h */
    public double f15547h;

    /* JADX INFO: renamed from: i */
    public int f15548i;

    @Override // io.sentry.metrics.Metric
    /* JADX INFO: renamed from: e */
    public int mo17677e() {
        return 5;
    }

    @Override // io.sentry.metrics.Metric
    /* JADX INFO: renamed from: f */
    public Iterable<?> mo17678f() {
        return Arrays.asList(Double.valueOf(this.f15544e), Double.valueOf(this.f15545f), Double.valueOf(this.f15546g), Double.valueOf(this.f15547h), Integer.valueOf(this.f15548i));
    }

    /* JADX INFO: renamed from: g */
    public int m17679g() {
        return this.f15548i;
    }

    /* JADX INFO: renamed from: h */
    public double m17680h() {
        return this.f15546g;
    }

    /* JADX INFO: renamed from: i */
    public double m17681i() {
        return this.f15545f;
    }

    /* JADX INFO: renamed from: j */
    public double m17682j() {
        return this.f15547h;
    }
}
