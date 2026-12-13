package io.sentry;

import io.sentry.util.Objects;
import io.sentry.util.Random3;
import io.sentry.util.SentryRandom;

/* JADX INFO: renamed from: io.sentry.W2, reason: use source file name */
/* JADX INFO: compiled from: TracesSampler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TracesSampler {

    /* JADX INFO: renamed from: c */
    public static final Double f14308c = Double.valueOf(1.0d);

    /* JADX INFO: renamed from: a */
    public final SentryOptions f14309a;

    /* JADX INFO: renamed from: b */
    public final Random3 f14310b;

    public TracesSampler(SentryOptions sentryOptions) {
        this((SentryOptions) Objects.m18574c(sentryOptions, "options are required"), null);
    }

    /* JADX INFO: renamed from: a */
    public final Random3 m16298a() {
        Random3 random3 = this.f14310b;
        return random3 == null ? SentryRandom.m18594a() : random3;
    }

    /* JADX INFO: renamed from: b */
    public TracesSamplingDecision m16299b(SamplingContext samplingContext) {
        TracesSamplingDecision tracesSamplingDecisionM16082g = samplingContext.m17504a().m16082g();
        if (tracesSamplingDecisionM16082g != null) {
            return tracesSamplingDecisionM16082g;
        }
        this.f14309a.getProfilesSampler();
        Double profilesSampleRate = this.f14309a.getProfilesSampleRate();
        Boolean boolValueOf = Boolean.valueOf(profilesSampleRate != null && m16300c(profilesSampleRate));
        this.f14309a.getTracesSampler();
        TracesSamplingDecision tracesSamplingDecisionM16385u = samplingContext.m17504a().m16385u();
        if (tracesSamplingDecisionM16385u != null) {
            return tracesSamplingDecisionM16385u;
        }
        Double tracesSampleRate = this.f14309a.getTracesSampleRate();
        Double d9 = Boolean.TRUE.equals(this.f14309a.getEnableTracing()) ? f14308c : null;
        if (tracesSampleRate == null) {
            tracesSampleRate = d9;
        }
        Double dValueOf = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Math.pow(2.0d, this.f14309a.getBackpressureMonitor().mo17365a()));
        if (dValueOf != null) {
            return new TracesSamplingDecision(Boolean.valueOf(m16300c(dValueOf)), dValueOf, boolValueOf, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new TracesSamplingDecision(bool, null, bool, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m16300c(Double d9) {
        return d9.doubleValue() >= m16298a().m18583c();
    }

    public TracesSampler(SentryOptions sentryOptions, Random3 random3) {
        this.f14309a = sentryOptions;
        this.f14310b = random3;
    }
}
