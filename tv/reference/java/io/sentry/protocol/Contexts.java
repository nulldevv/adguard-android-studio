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
/* JADX INFO: loaded from: classes2.dex */
public final class Contexts extends ConcurrentHashMap<String, Object> implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Object f15628e = new Object();

    /* JADX INFO: renamed from: io.sentry.protocol.c$a */
    /* JADX INFO: compiled from: Contexts.java */
    public static final class a implements JsonDeserializer2<Contexts> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Contexts mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            Contexts contexts = new Contexts();
            objectReader2.mo16110l();
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "device":
                        contexts.m17807h(new Device.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "response":
                        contexts.m17810k(new Response.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "os":
                        contexts.m17809j(new OperatingSystem.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "app":
                        contexts.m17805f(new App.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "gpu":
                        contexts.m17808i(new Gpu.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "trace":
                        contexts.m17812m(new SpanContext.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "browser":
                        contexts.m17806g(new Browser.a().mo15893a(objectReader2, iLogger));
                        break;
                    case "runtime":
                        contexts.m17811l(new SentryRuntime.a().mo15893a(objectReader2, iLogger));
                        break;
                    default:
                        Object objMo16115w0 = objectReader2.mo16115w0();
                        if (objMo16115w0 == null) {
                            break;
                        } else {
                            contexts.put(strMo16104Z, objMo16115w0);
                            break;
                        }
                        break;
                }
            }
            objectReader2.mo16109j();
            return contexts;
        }
    }

    public Contexts() {
    }

    /* JADX INFO: renamed from: a */
    public App m17800a() {
        return (App) m17813o("app", App.class);
    }

    /* JADX INFO: renamed from: b */
    public Device m17801b() {
        return (Device) m17813o("device", Device.class);
    }

    /* JADX INFO: renamed from: c */
    public OperatingSystem m17802c() {
        return (OperatingSystem) m17813o("os", OperatingSystem.class);
    }

    /* JADX INFO: renamed from: d */
    public SentryRuntime m17803d() {
        return (SentryRuntime) m17813o("runtime", SentryRuntime.class);
    }

    /* JADX INFO: renamed from: e */
    public SpanContext m17804e() {
        return (SpanContext) m17813o("trace", SpanContext.class);
    }

    /* JADX INFO: renamed from: f */
    public void m17805f(App app) {
        put("app", app);
    }

    /* JADX INFO: renamed from: g */
    public void m17806g(Browser browser) {
        put("browser", browser);
    }

    /* JADX INFO: renamed from: h */
    public void m17807h(Device device) {
        put("device", device);
    }

    /* JADX INFO: renamed from: i */
    public void m17808i(Gpu gpu) {
        put("gpu", gpu);
    }

    /* JADX INFO: renamed from: j */
    public void m17809j(OperatingSystem operatingSystem) {
        put("os", operatingSystem);
    }

    /* JADX INFO: renamed from: k */
    public void m17810k(Response response) {
        synchronized (this.f15628e) {
            put("response", response);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m17811l(SentryRuntime sentryRuntime) {
        put("runtime", sentryRuntime);
    }

    /* JADX INFO: renamed from: m */
    public void m17812m(SpanContext spanContext) {
        Objects.m18574c(spanContext, "traceContext is required");
        put("trace", spanContext);
    }

    /* JADX INFO: renamed from: o */
    public final <T> T m17813o(String str, Class<T> cls) {
        Object obj = get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        ArrayList<String> list = Collections.list(keys());
        Collections.sort(list);
        for (String str : list) {
            Object obj = get(str);
            if (obj != null) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Contexts(Contexts contexts) {
        for (Map.Entry<String, Object> entry : contexts.entrySet()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof App)) {
                    m17805f(new App((App) value));
                } else if ("browser".equals(entry.getKey()) && (value instanceof Browser)) {
                    m17806g(new Browser((Browser) value));
                } else if ("device".equals(entry.getKey()) && (value instanceof Device)) {
                    m17807h(new Device((Device) value));
                } else if ("os".equals(entry.getKey()) && (value instanceof OperatingSystem)) {
                    m17809j(new OperatingSystem((OperatingSystem) value));
                } else if ("runtime".equals(entry.getKey()) && (value instanceof SentryRuntime)) {
                    m17811l(new SentryRuntime((SentryRuntime) value));
                } else if ("gpu".equals(entry.getKey()) && (value instanceof Gpu)) {
                    m17808i(new Gpu((Gpu) value));
                } else if ("trace".equals(entry.getKey()) && (value instanceof SpanContext)) {
                    m17812m(new SpanContext((SpanContext) value));
                } else if ("response".equals(entry.getKey()) && (value instanceof Response)) {
                    m17810k(new Response((Response) value));
                } else {
                    put(entry.getKey(), value);
                }
            }
        }
    }
}
