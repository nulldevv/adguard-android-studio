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
/* JADX INFO: loaded from: classes3.dex */
public final class JsonSerializer3 implements ISerializer {

    /* JADX INFO: renamed from: c */
    public static final Charset f35761c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35762a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, JsonDeserializer2<?>> f35763b;

    public JsonSerializer3(SentryOptions sentryOptions) {
        this.f35762a = sentryOptions;
        HashMap map = new HashMap();
        this.f35763b = map;
        map.put(App.class, new App.a());
        map.put(Breadcrumb.class, new Breadcrumb.a());
        map.put(Browser.class, new Browser.a());
        map.put(Contexts.class, new Contexts.a());
        map.put(DebugImage.class, new DebugImage.C9032a());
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
    public <T> void mo30179a(T t10, Writer writer) throws IOException {
        Objects.m32754c(t10, "The entity is required.");
        Objects.m32754c(writer, "The Writer object is required.");
        ILogger logger = this.f35762a.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (logger.mo30038d(sentryLevel)) {
            this.f35762a.getLogger().mo30037c(sentryLevel, "Serializing object: %s", m32504h(t10, this.f35762a.isEnablePrettySerializationOutput()));
        }
        new JsonObjectWriter(writer, this.f35762a.getMaxDepth()).mo30306g(this.f35762a.getLogger(), t10);
        writer.flush();
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: b */
    public void mo30180b(SentryEnvelope sentryEnvelope, OutputStream outputStream) throws IOException {
        Objects.m32754c(sentryEnvelope, "The SentryEnvelope object is required.");
        Objects.m32754c(outputStream, "The Stream object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f35761c));
        try {
            sentryEnvelope.m30045b().serialize(new JsonObjectWriter(bufferedWriter, this.f35762a.getMaxDepth()), this.f35762a.getLogger());
            bufferedWriter.write("\n");
            for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m30046c()) {
                try {
                    byte[] bArrM30556E = sentryEnvelopeItem.m30556E();
                    sentryEnvelopeItem.m30557F().serialize(new JsonObjectWriter(bufferedWriter, this.f35762a.getMaxDepth()), this.f35762a.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(bArrM30556E);
                    bufferedWriter.write("\n");
                } catch (Exception e10) {
                    this.f35762a.getLogger().mo30036b(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", e10);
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
    public <T> T mo30181c(Reader reader, Class<T> cls) {
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                JsonDeserializer2<?> jsonDeserializer2 = this.f35763b.get(cls);
                if (jsonDeserializer2 != null) {
                    T tCast = cls.cast(jsonDeserializer2.mo30073a(jsonObjectReader, this.f35762a.getLogger()));
                    jsonObjectReader.close();
                    return tCast;
                }
                if (!m32503g(cls)) {
                    jsonObjectReader.close();
                    return null;
                }
                T t10 = (T) jsonObjectReader.mo30297y0();
                jsonObjectReader.close();
                return t10;
            } catch (Throwable th) {
                try {
                    jsonObjectReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e10) {
            this.f35762a.getLogger().mo30036b(SentryLevel.ERROR, "Error when deserializing", e10);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: d */
    public SentryEnvelope mo30182d(InputStream inputStream) {
        Objects.m32754c(inputStream, "The InputStream object is required.");
        try {
            return this.f35762a.getEnvelopeReader().mo30273a(inputStream);
        } catch (IOException e10) {
            this.f35762a.getLogger().mo30036b(SentryLevel.ERROR, "Error deserializing envelope.", e10);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: e */
    public <T, R> T mo30183e(Reader reader, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                if (!Collection.class.isAssignableFrom(cls)) {
                    T t10 = (T) jsonObjectReader.mo30297y0();
                    jsonObjectReader.close();
                    return t10;
                }
                if (jsonDeserializer2 == null) {
                    T t11 = (T) jsonObjectReader.mo30297y0();
                    jsonObjectReader.close();
                    return t11;
                }
                T t12 = (T) jsonObjectReader.mo30278H0(this.f35762a.getLogger(), jsonDeserializer2);
                jsonObjectReader.close();
                return t12;
            } catch (Throwable th) {
                try {
                    jsonObjectReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f35762a.getLogger().mo30036b(SentryLevel.ERROR, "Error when deserializing", th3);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    /* JADX INFO: renamed from: f */
    public String mo30184f(Map<String, Object> map) {
        return m32504h(map, false);
    }

    /* JADX INFO: renamed from: g */
    public final <T> boolean m32503g(Class<T> cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || String.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: h */
    public final String m32504h(Object obj, boolean z9) {
        StringWriter stringWriter = new StringWriter();
        JsonObjectWriter jsonObjectWriter = new JsonObjectWriter(stringWriter, this.f35762a.getMaxDepth());
        if (z9) {
            jsonObjectWriter.m31899v(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        jsonObjectWriter.mo30306g(this.f35762a.getLogger(), obj);
        return stringWriter.toString();
    }
}
