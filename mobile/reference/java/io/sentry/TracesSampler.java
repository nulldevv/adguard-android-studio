package io.sentry;

import io.sentry.util.Objects;
import io.sentry.util.Random;
import io.sentry.util.SentryRandom;

/* JADX INFO: renamed from: io.sentry.W2, reason: use source file name */
/* JADX INFO: compiled from: TracesSampler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TracesSampler {

    /* JADX INFO: renamed from: c */
    public static final Double f34160c = Double.valueOf(1.0d);

    /* JADX INFO: renamed from: a */
    public final SentryOptions f34161a;

    /* JADX INFO: renamed from: b */
    public final Random f34162b;

    public TracesSampler(SentryOptions sentryOptions) {
        this((SentryOptions) Objects.m32754c(sentryOptions, "options are required"), null);
    }

    /* JADX INFO: renamed from: a */
    public final Random m30478a() {
        Random random = this.f34162b;
        return random == null ? SentryRandom.m32774a() : random;
    }

    /* JADX INFO: renamed from: b */
    public TracesSamplingDecision m30479b(SamplingContext samplingContext) {
        TracesSamplingDecision tracesSamplingDecisionM30262g = samplingContext.m31684a().m30262g();
        if (tracesSamplingDecisionM30262g != null) {
            return tracesSamplingDecisionM30262g;
        }
        this.f34161a.getProfilesSampler();
        Double profilesSampleRate = this.f34161a.getProfilesSampleRate();
        Boolean boolValueOf = Boolean.valueOf(profilesSampleRate != null && m30480c(profilesSampleRate));
        this.f34161a.getTracesSampler();
        TracesSamplingDecision tracesSamplingDecisionM30565u = samplingContext.m31684a().m30565u();
        if (tracesSamplingDecisionM30565u != null) {
            return tracesSamplingDecisionM30565u;
        }
        Double tracesSampleRate = this.f34161a.getTracesSampleRate();
        Double d10 = Boolean.TRUE.equals(this.f34161a.getEnableTracing()) ? f34160c : null;
        if (tracesSampleRate == null) {
            tracesSampleRate = d10;
        }
        Double dValueOf = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Math.pow(2.0d, this.f34161a.getBackpressureMonitor().mo31545a()));
        if (dValueOf != null) {
            return new TracesSamplingDecision(Boolean.valueOf(m30480c(dValueOf)), dValueOf, boolValueOf, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new TracesSamplingDecision(bool, null, bool, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30480c(Double d10) {
        return d10.doubleValue() >= m30478a().m32763c();
    }

    public TracesSampler(SentryOptions sentryOptions, Random random) {
        this.f34161a = sentryOptions;
        this.f34162b = random;
    }
}
