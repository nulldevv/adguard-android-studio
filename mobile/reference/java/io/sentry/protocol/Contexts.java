package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SpanContext;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.c, reason: use source file name */
/* JADX INFO: compiled from: Contexts.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Contexts extends ConcurrentHashMap<String, Object> implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Object f35480e = new Object();

    /* JADX INFO: renamed from: io.sentry.protocol.c$a */
    /* JADX INFO: compiled from: Contexts.java */
    public static final class a implements JsonDeserializer2<Contexts> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Contexts mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            Contexts contexts = new Contexts();
            objectReader2.mo30292m();
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "device":
                        contexts.m31987h(new Device.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "response":
                        contexts.m31990k(new Response.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "os":
                        contexts.m31989j(new OperatingSystem.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "app":
                        contexts.m31985f(new App.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "gpu":
                        contexts.m31988i(new Gpu.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "trace":
                        contexts.m31992m(new SpanContext.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "browser":
                        contexts.m31986g(new Browser.a().mo30073a(objectReader2, iLogger));
                        break;
                    case "runtime":
                        contexts.m31991l(new SentryRuntime.a().mo30073a(objectReader2, iLogger));
                        break;
                    default:
                        Object objMo30297y0 = objectReader2.mo30297y0();
                        if (objMo30297y0 == null) {
                            break;
                        } else {
                            contexts.put(strMo30286a0, objMo30297y0);
                            break;
                        }
                        break;
                }
            }
            objectReader2.mo30291k();
            return contexts;
        }
    }

    public Contexts() {
    }

    /* JADX INFO: renamed from: a */
    public App m31980a() {
        return (App) m31993n("app", App.class);
    }

    /* JADX INFO: renamed from: b */
    public Device m31981b() {
        return (Device) m31993n("device", Device.class);
    }

    /* JADX INFO: renamed from: c */
    public OperatingSystem m31982c() {
        return (OperatingSystem) m31993n("os", OperatingSystem.class);
    }

    /* JADX INFO: renamed from: d */
    public SentryRuntime m31983d() {
        return (SentryRuntime) m31993n("runtime", SentryRuntime.class);
    }

    /* JADX INFO: renamed from: e */
    public SpanContext m31984e() {
        return (SpanContext) m31993n("trace", SpanContext.class);
    }

    /* JADX INFO: renamed from: f */
    public void m31985f(App app) {
        put("app", app);
    }

    /* JADX INFO: renamed from: g */
    public void m31986g(Browser browser) {
        put("browser", browser);
    }

    /* JADX INFO: renamed from: h */
    public void m31987h(Device device) {
        put("device", device);
    }

    /* JADX INFO: renamed from: i */
    public void m31988i(Gpu gpu) {
        put("gpu", gpu);
    }

    /* JADX INFO: renamed from: j */
    public void m31989j(OperatingSystem operatingSystem) {
        put("os", operatingSystem);
    }

    /* JADX INFO: renamed from: k */
    public void m31990k(Response response) {
        synchronized (this.f35480e) {
            put("response", response);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m31991l(SentryRuntime sentryRuntime) {
        put("runtime", sentryRuntime);
    }

    /* JADX INFO: renamed from: m */
    public void m31992m(SpanContext spanContext) {
        Objects.m32754c(spanContext, "traceContext is required");
        put("trace", spanContext);
    }

    /* JADX INFO: renamed from: n */
    public final <T> T m31993n(String str, Class<T> cls) {
        Object obj = get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        ArrayList<String> list = Collections.list(keys());
        Collections.sort(list);
        for (String str : list) {
            Object obj = get(str);
            if (obj != null) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Contexts(Contexts contexts) {
        for (Map.Entry<String, Object> entry : contexts.entrySet()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof App)) {
                    m31985f(new App((App) value));
                } else if ("browser".equals(entry.getKey()) && (value instanceof Browser)) {
                    m31986g(new Browser((Browser) value));
                } else if ("device".equals(entry.getKey()) && (value instanceof Device)) {
                    m31987h(new Device((Device) value));
                } else if ("os".equals(entry.getKey()) && (value instanceof OperatingSystem)) {
                    m31989j(new OperatingSystem((OperatingSystem) value));
                } else if ("runtime".equals(entry.getKey()) && (value instanceof SentryRuntime)) {
                    m31991l(new SentryRuntime((SentryRuntime) value));
                } else if ("gpu".equals(entry.getKey()) && (value instanceof Gpu)) {
                    m31988i(new Gpu((Gpu) value));
                } else if ("trace".equals(entry.getKey()) && (value instanceof SpanContext)) {
                    m31992m(new SpanContext((SpanContext) value));
                } else if ("response".equals(entry.getKey()) && (value instanceof Response)) {
                    m31990k(new Response((Response) value));
                } else {
                    put(entry.getKey(), value);
                }
            }
        }
    }
}
