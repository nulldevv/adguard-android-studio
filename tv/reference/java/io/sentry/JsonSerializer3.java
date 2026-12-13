package io.sentry;

import ch.qos.logback.classic.net.SyslogAppender;
import io.sentry.clientreport.ClientReport;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.profilemeasurements.ProfileMeasurementValue;
import io.sentry.protocol.App;
import io.sentry.protocol.Browser;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Device;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Gpu;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message3;
import io.sentry.protocol.MetricSummary;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkInfo;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryPackage;
import io.sentry.protocol.SentryRuntime;
import io.sentry.protocol.SentrySpan;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.protocol.ViewHierarchy;
import io.sentry.protocol.ViewHierarchyNode2;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.RRWebInteractionMoveEvent;
import io.sentry.rrweb.RRWebMetaEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.Objects;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.s0, reason: use source file name */
/* JADX INFO: compiled from: JsonSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonSerializer3 implements ISerializer {

    /* JADX INFO: renamed from: c */
    public static final Charset f15909c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final SentryOptions f15910a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, JsonDeserializer2<?>> f15911b;

    public JsonSerializer3(SentryOptions sentryOptions) {
        this.f15910a = sentryOptions;
        HashMap map = new HashMap();
        this.f15911b = map;
        map.put(App.class, new App.a());
        map.put(Breadcrumb.class, new Breadcrumb.a());
        map.put(Browser.class, new Browser.a());
        map.put(Contexts.class, new Contexts.a());
        map.put(DebugImage.class, new DebugImage.C6118a());
        map.put(DebugMeta.class, new DebugMeta.a());
        map.put(Device.class, new Device.a());
        map.put(Device.b.class, new Device.b.a());
        map.put(Gpu.class, new Gpu.a());
        map.put(MeasurementValue.class, new MeasurementValue.a());
        map.put(Mechanism.class, new Mechanism.a());
        map.put(Message3.class, new Message3.a());
        map.put(MetricSummary.class, new MetricSummary.a());
        map.put(OperatingSystem.class, new OperatingSystem.a());
        map.put(ProfilingTraceData.class, new ProfilingTraceData.b());
        map.put(ProfilingTransactionData.class, new ProfilingTransactionData.a());
        map.put(ProfileMeasurement.class, new ProfileMeasurement.a());
        map.put(ProfileMeasurementValue.class, new ProfileMeasurementValue.a());
        map.put(Request.class, new Request.a());
        map.put(ReplayRecording.class, new ReplayRecording.b());
        map.put(RRWebBreadcrumbEvent.class, new RRWebBreadcrumbEvent.a());
        map.put(RRWebEventType.class, new RRWebEventType.a());
        map.put(RRWebInteractionEvent.class, new RRWebInteractionEvent.a());
        map.put(RRWebInteractionMoveEvent.class, new RRWebInteractionMoveEvent.a());
        map.put(RRWebMetaEvent.class, new RRWebMetaEvent.a());
        map.put(RRWebSpanEvent.class, new RRWebSpanEvent.a());
        map.put(RRWebVideoEvent.class, new RRWebVideoEvent.a());
        map.put(SdkInfo.class, new SdkInfo.a());
        map.put(SdkVersion.class, new SdkVersion.a());
        map.put(SentryEnvelopeHeader.class, new SentryEnvelopeHeader.a());
        map.put(SentryEnvelopeItemHeader.class, new SentryEnvelopeItemHeader.a());
        map.put(SentryEvent.class, new SentryEvent.a());
        map.put(SentryException.class, new SentryException.a());
        map.put(SentryItemType.class, new SentryItemType.a());
        map.put(SentryLevel.class, new SentryLevel.a());
        map.put(SentryLockReason.class, new SentryLockReason.a());
        map.put(SentryPackage.class, new SentryPackage.a());
        map.put(SentryRuntime.class, new SentryRuntime.a());
        map.put(SentryReplayEvent.class, new SentryReplayEvent.a());
        map.put(SentrySpan.class, new SentrySpan.a());
        map.put(SentryStackFrame.class, new SentryStackFrame.a());
        map.put(SentryStackTrace.class, new SentryStackTrace.a());
        map.put(SentryAppStartProfilingOptions.class, new SentryAppStartProfilingOptions.a());
        map.put(SentryThread.class, new SentryThread.a());
        map.put(SentryTransaction.class, new SentryTransaction.a());
        map.put(Session.class, new Session.a());
        map.put(SpanContext.class, new SpanContext.a());
        map.put(SpanId.class, new SpanId.a());
        map.put(SpanStatus.class, new SpanStatus.a());
        map.put(User.class, new User.a());
        map.put(Geo.class, new Geo.a());
        map.put(UserFeedback.class, new UserFeedback.a());
        map.put(ClientReport.class, new ClientReport.a());
        map.put(ViewHierarchyNode2.class, new ViewHierarchyNode2.a());
        map.put(ViewHierarchy.class, new ViewHierarchy.a());
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: a */
    public <T> void mo15999a(T t9, Writer writer) throws IOException {
        Objects.m18574c(t9, "The entity is required.");
        Objects.m18574c(writer, "The Writer object is required.");
        ILogger logger = this.f15910a.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (logger.mo15858d(sentryLevel)) {
            this.f15910a.getLogger().mo15857c(sentryLevel, "Serializing object: %s", m18324h(t9, this.f15910a.isEnablePrettySerializationOutput()));
        }
        new JsonObjectWriter(writer, this.f15910a.getMaxDepth()).mo16126g(this.f15910a.getLogger(), t9);
        writer.flush();
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: b */
    public void mo16000b(SentryEnvelope sentryEnvelope, OutputStream outputStream) throws IOException {
        Objects.m18574c(sentryEnvelope, "The SentryEnvelope object is required.");
        Objects.m18574c(outputStream, "The Stream object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f15909c));
        try {
            sentryEnvelope.m15865b().serialize(new JsonObjectWriter(bufferedWriter, this.f15910a.getMaxDepth()), this.f15910a.getLogger());
            bufferedWriter.write("\n");
            for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m15866c()) {
                try {
                    byte[] bArrM16376E = sentryEnvelopeItem.m16376E();
                    sentryEnvelopeItem.m16377F().serialize(new JsonObjectWriter(bufferedWriter, this.f15910a.getMaxDepth()), this.f15910a.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(bArrM16376E);
                    bufferedWriter.write("\n");
                } catch (Exception e9) {
                    this.f15910a.getLogger().mo15856b(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", e9);
                }
            }
            bufferedWriter.flush();
        } catch (Throwable th) {
            bufferedWriter.flush();
            throw th;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: c */
    public <T> T mo16001c(Reader reader, Class<T> cls) {
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                JsonDeserializer2<?> jsonDeserializer2 = this.f15911b.get(cls);
                if (jsonDeserializer2 != null) {
                    T tCast = cls.cast(jsonDeserializer2.mo15893a(jsonObjectReader, this.f15910a.getLogger()));
                    jsonObjectReader.close();
                    return tCast;
                }
                if (!m18323g(cls)) {
                    jsonObjectReader.close();
                    return null;
                }
                T t9 = (T) jsonObjectReader.mo16115w0();
                jsonObjectReader.close();
                return t9;
            } catch (Throwable th) {
                try {
                    jsonObjectReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e9) {
            this.f15910a.getLogger().mo15856b(SentryLevel.ERROR, "Error when deserializing", e9);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo16002d(InputStream inputStream) {
        Objects.m18574c(inputStream, "The InputStream object is required.");
        try {
            return this.f15910a.getEnvelopeReader().mo16093a(inputStream);
        } catch (IOException e9) {
            this.f15910a.getLogger().mo15856b(SentryLevel.ERROR, "Error deserializing envelope.", e9);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: e */
    public <T, R> T mo16003e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                if (!Collection.class.isAssignableFrom(cls)) {
                    T t9 = (T) jsonObjectReader.mo16115w0();
                    jsonObjectReader.close();
                    return t9;
                }
                if (jsonDeserializer2 == null) {
                    T t10 = (T) jsonObjectReader.mo16115w0();
                    jsonObjectReader.close();
                    return t10;
                }
                T t11 = (T) jsonObjectReader.mo16095C0(this.f15910a.getLogger(), jsonDeserializer2);
                jsonObjectReader.close();
                return t11;
            } catch (Throwable th) {
                try {
                    jsonObjectReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f15910a.getLogger().mo15856b(SentryLevel.ERROR, "Error when deserializing", th3);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: f */
    public String mo16004f(Map<String, Object> map) {
        return m18324h(map, false);
    }

    /* JADX INFO: renamed from: g */
    public final <T> boolean m18323g(Class<T> cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || String.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: h */
    public final String m18324h(Object obj, boolean z9) {
        StringWriter stringWriter = new StringWriter();
        JsonObjectWriter jsonObjectWriter = new JsonObjectWriter(stringWriter, this.f15910a.getMaxDepth());
        if (z9) {
            jsonObjectWriter.m17719v(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        jsonObjectWriter.mo16126g(this.f15910a.getLogger(), obj);
        return stringWriter.toString();
    }
}
