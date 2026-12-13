package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.s1, reason: use source file name */
/* JADX INFO: compiled from: SentryAppStartProfilingOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryAppStartProfilingOptions implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public boolean f15912e;

    /* JADX INFO: renamed from: i */
    public Double f15913i;

    /* JADX INFO: renamed from: j */
    public boolean f15914j;

    /* JADX INFO: renamed from: k */
    public Double f15915k;

    /* JADX INFO: renamed from: l */
    public String f15916l;

    /* JADX INFO: renamed from: m */
    public boolean f15917m;

    /* JADX INFO: renamed from: n */
    public int f15918n;

    /* JADX INFO: renamed from: o */
    public Map<String, Object> f15919o;

    /* JADX INFO: renamed from: io.sentry.s1$a */
    /* JADX INFO: compiled from: SentryAppStartProfilingOptions.java */
    public static final class a implements JsonDeserializer2<SentryAppStartProfilingOptions> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryAppStartProfilingOptions mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryAppStartProfilingOptions sentryAppStartProfilingOptions = new SentryAppStartProfilingOptions();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "trace_sampled":
                        Boolean boolMo16108i0 = objectReader2.mo16108i0();
                        if (boolMo16108i0 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15914j = boolMo16108i0.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_dir_path":
                        String strMo16100P = objectReader2.mo16100P();
                        if (strMo16100P == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15916l = strMo16100P;
                            break;
                        }
                        break;
                    case "is_profiling_enabled":
                        Boolean boolMo16108i1 = objectReader2.mo16108i0();
                        if (boolMo16108i1 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15917m = boolMo16108i1.booleanValue();
                            break;
                        }
                        break;
                    case "profile_sampled":
                        Boolean boolMo16108i2 = objectReader2.mo16108i0();
                        if (boolMo16108i2 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15912e = boolMo16108i2.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_hz":
                        Integer numMo16117y = objectReader2.mo16117y();
                        if (numMo16117y == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15918n = numMo16117y.intValue();
                            break;
                        }
                        break;
                    case "trace_sample_rate":
                        Double dMo16103Y = objectReader2.mo16103Y();
                        if (dMo16103Y == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15915k = dMo16103Y;
                            break;
                        }
                        break;
                    case "profile_sample_rate":
                        Double dMo16103Y2 = objectReader2.mo16103Y();
                        if (dMo16103Y2 == null) {
                            break;
                        } else {
                            sentryAppStartProfilingOptions.f15913i = dMo16103Y2;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryAppStartProfilingOptions.m18332h(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryAppStartProfilingOptions;
        }
    }

    public SentryAppStartProfilingOptions() {
        this.f15914j = false;
        this.f15915k = null;
        this.f15912e = false;
        this.f15913i = null;
        this.f15916l = null;
        this.f15917m = false;
        this.f15918n = 0;
    }

    /* JADX INFO: renamed from: a */
    public Double m18325a() {
        return this.f15913i;
    }

    /* JADX INFO: renamed from: b */
    public String m18326b() {
        return this.f15916l;
    }

    /* JADX INFO: renamed from: c */
    public int m18327c() {
        return this.f15918n;
    }

    /* JADX INFO: renamed from: d */
    public Double m18328d() {
        return this.f15915k;
    }

    /* JADX INFO: renamed from: e */
    public boolean m18329e() {
        return this.f15912e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18330f() {
        return this.f15917m;
    }

    /* JADX INFO: renamed from: g */
    public boolean m18331g() {
        return this.f15914j;
    }

    /* JADX INFO: renamed from: h */
    public void m18332h(Map<String, Object> map) {
        this.f15919o = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("profile_sampled").mo16126g(iLogger, Boolean.valueOf(this.f15912e));
        objectWriter2.mo16133n("profile_sample_rate").mo16126g(iLogger, this.f15913i);
        objectWriter2.mo16133n("trace_sampled").mo16126g(iLogger, Boolean.valueOf(this.f15914j));
        objectWriter2.mo16133n("trace_sample_rate").mo16126g(iLogger, this.f15915k);
        objectWriter2.mo16133n("profiling_traces_dir_path").mo16126g(iLogger, this.f15916l);
        objectWriter2.mo16133n("is_profiling_enabled").mo16126g(iLogger, Boolean.valueOf(this.f15917m));
        objectWriter2.mo16133n("profiling_traces_hz").mo16126g(iLogger, Integer.valueOf(this.f15918n));
        Map<String, Object> map = this.f15919o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15919o.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryAppStartProfilingOptions(SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        this.f15914j = tracesSamplingDecision.m16323d().booleanValue();
        this.f15915k = tracesSamplingDecision.m16322c();
        this.f15912e = tracesSamplingDecision.m16321b().booleanValue();
        this.f15913i = tracesSamplingDecision.m16320a();
        this.f15916l = sentryOptions.getProfilingTracesDirPath();
        this.f15917m = sentryOptions.isProfilingEnabled();
        this.f15918n = sentryOptions.getProfilingTracesHz();
    }
}
