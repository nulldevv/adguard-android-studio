package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.s1, reason: use source file name */
/* JADX INFO: compiled from: SentryAppStartProfilingOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryAppStartProfilingOptions implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public boolean f35764e;

    /* JADX INFO: renamed from: i */
    public Double f35765i;

    /* JADX INFO: renamed from: j */
    public boolean f35766j;

    /* JADX INFO: renamed from: k */
    public Double f35767k;

    /* JADX INFO: renamed from: l */
    public String f35768l;

    /* JADX INFO: renamed from: m */
    public boolean f35769m;

    /* JADX INFO: renamed from: n */
    public int f35770n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f35771o;

    /* JADX INFO: renamed from: io.sentry.s1$a */
    /* JADX INFO: compiled from: SentryAppStartProfilingOptions.java */
    public static final class a implements JsonDeserializer2<SentryAppStartProfilingOptions> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryAppStartProfilingOptions mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryAppStartProfilingOptions sentryAppStartProfilingOptions = new SentryAppStartProfilingOptions();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "trace_sampled":
                        Boolean boolMo30290h0 = objectReader2.mo30290h0();
                        if (boolMo30290h0 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35766j = boolMo30290h0.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_dir_path":
                        String strMo30282P = objectReader2.mo30282P();
                        if (strMo30282P == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35768l = strMo30282P;
                            break;
                        }
                        break;
                    case "is_profiling_enabled":
                        Boolean boolMo30290h1 = objectReader2.mo30290h0();
                        if (boolMo30290h1 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35769m = boolMo30290h1.booleanValue();
                            break;
                        }
                        break;
                    case "profile_sampled":
                        Boolean boolMo30290h2 = objectReader2.mo30290h0();
                        if (boolMo30290h2 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35764e = boolMo30290h2.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_hz":
                        Integer numMo30298z = objectReader2.mo30298z();
                        if (numMo30298z == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35770n = numMo30298z.intValue();
                            break;
                        }
                        break;
                    case "trace_sample_rate":
                        Double dMo30285Y = objectReader2.mo30285Y();
                        if (dMo30285Y == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35767k = dMo30285Y;
                            break;
                        }
                        break;
                    case "profile_sample_rate":
                        Double dMo30285Y2 = objectReader2.mo30285Y();
                        if (dMo30285Y2 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f35765i = dMo30285Y2;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryAppStartProfilingOptions.m32512h(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryAppStartProfilingOptions;
        }
    }

    public SentryAppStartProfilingOptions() {
        this.f35766j = false;
        this.f35767k = null;
        this.f35764e = false;
        this.f35765i = null;
        this.f35768l = null;
        this.f35769m = false;
        this.f35770n = 0;
    }

    /* JADX INFO: renamed from: a */
    public Double m32505a() {
        return this.f35765i;
    }

    /* JADX INFO: renamed from: b */
    public String m32506b() {
        return this.f35768l;
    }

    /* JADX INFO: renamed from: c */
    public int m32507c() {
        return this.f35770n;
    }

    /* JADX INFO: renamed from: d */
    public Double m32508d() {
        return this.f35767k;
    }

    /* JADX INFO: renamed from: e */
    public boolean m32509e() {
        return this.f35764e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m32510f() {
        return this.f35769m;
    }

    /* JADX INFO: renamed from: g */
    public boolean m32511g() {
        return this.f35766j;
    }

    /* JADX INFO: renamed from: h */
    public void m32512h(Map<String, Object> map) {
        this.f35771o = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("profile_sampled").mo30306g(iLogger, Boolean.valueOf(this.f35764e));
        objectWriter2.mo30313n("profile_sample_rate").mo30306g(iLogger, this.f35765i);
        objectWriter2.mo30313n("trace_sampled").mo30306g(iLogger, Boolean.valueOf(this.f35766j));
        objectWriter2.mo30313n("trace_sample_rate").mo30306g(iLogger, this.f35767k);
        objectWriter2.mo30313n("profiling_traces_dir_path").mo30306g(iLogger, this.f35768l);
        objectWriter2.mo30313n("is_profiling_enabled").mo30306g(iLogger, Boolean.valueOf(this.f35769m));
        objectWriter2.mo30313n("profiling_traces_hz").mo30306g(iLogger, Integer.valueOf(this.f35770n));
        Map<String, Object> map = this.f35771o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35771o.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryAppStartProfilingOptions(SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        this.f35766j = tracesSamplingDecision.m30503d().booleanValue();
        this.f35767k = tracesSamplingDecision.m30502c();
        this.f35764e = tracesSamplingDecision.m30501b().booleanValue();
        this.f35765i = tracesSamplingDecision.m30500a();
        this.f35768l = sentryOptions.getProfilingTracesDirPath();
        this.f35769m = sentryOptions.isProfilingEnabled();
        this.f35770n = sentryOptions.getProfilingTracesHz();
    }
}
