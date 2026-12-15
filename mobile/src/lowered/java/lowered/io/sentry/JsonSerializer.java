package lowered.io.sentry;

/** JsonSerializer.java (io.sentry.s0) */
public final class JsonSerializer {
    /** Ljava/nio/charset/Charset; */
    public static Object c;
    /** Lio/sentry/q2; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.JsonSerializer.c = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.JsonSerializer) self).a = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.io.sentry.JsonSerializer) self).b = arg1;
        o0 = api.io.sentry.protocol.App$a.$allocate();
        ((api.io.sentry.protocol.App$a) o0).$init();
        o1 = api.io.sentry.protocol.App.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.Breadcrumb$a.$allocate();
        ((api.io.sentry.Breadcrumb$a) o0).$init();
        o1 = api.io.sentry.Breadcrumb.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Browser$a.$allocate();
        ((api.io.sentry.protocol.Browser$a) o0).$init();
        o1 = api.io.sentry.protocol.Browser.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Contexts$a.$allocate();
        ((api.io.sentry.protocol.Contexts$a) o0).$init();
        o1 = api.io.sentry.protocol.Contexts.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.DebugImage$a.$allocate();
        ((api.io.sentry.protocol.DebugImage$a) o0).$init();
        o1 = api.io.sentry.protocol.DebugImage.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.DebugMeta$a.$allocate();
        ((api.io.sentry.protocol.DebugMeta$a) o0).$init();
        o1 = api.io.sentry.protocol.DebugMeta.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Device$a.$allocate();
        ((api.io.sentry.protocol.Device$a) o0).$init();
        o1 = api.io.sentry.protocol.Device.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Device$b$a.$allocate();
        ((api.io.sentry.protocol.Device$b$a) o0).$init();
        o1 = api.io.sentry.protocol.Device$b.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Gpu$a.$allocate();
        ((api.io.sentry.protocol.Gpu$a) o0).$init();
        o1 = api.io.sentry.protocol.Gpu.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.MeasurementValue$a.$allocate();
        ((api.io.sentry.protocol.MeasurementValue$a) o0).$init();
        o1 = api.io.sentry.protocol.MeasurementValue.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Mechanism$a.$allocate();
        ((api.io.sentry.protocol.Mechanism$a) o0).$init();
        o1 = api.io.sentry.protocol.Mechanism.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Message$a.$allocate();
        ((api.io.sentry.protocol.Message$a) o0).$init();
        o1 = api.io.sentry.protocol.Message.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.MetricSummary$a.$allocate();
        ((api.io.sentry.protocol.MetricSummary$a) o0).$init();
        o1 = api.io.sentry.protocol.MetricSummary.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.OperatingSystem$a.$allocate();
        ((api.io.sentry.protocol.OperatingSystem$a) o0).$init();
        o1 = api.io.sentry.protocol.OperatingSystem.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.ProfilingTraceData$b.$allocate();
        ((api.io.sentry.ProfilingTraceData$b) o0).$init();
        o1 = api.io.sentry.ProfilingTraceData.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.ProfilingTransactionData$a.$allocate();
        ((api.io.sentry.ProfilingTransactionData$a) o0).$init();
        o1 = api.io.sentry.ProfilingTransactionData.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.profilemeasurements.ProfileMeasurement$a.$allocate();
        ((api.io.sentry.profilemeasurements.ProfileMeasurement$a) o0).$init();
        o1 = api.io.sentry.profilemeasurements.ProfileMeasurement.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.profilemeasurements.ProfileMeasurementValue$a.$allocate();
        ((api.io.sentry.profilemeasurements.ProfileMeasurementValue$a) o0).$init();
        o1 = api.io.sentry.profilemeasurements.ProfileMeasurementValue.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Request$a.$allocate();
        ((api.io.sentry.protocol.Request$a) o0).$init();
        o1 = api.io.sentry.protocol.Request.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.ReplayRecording$b.$allocate();
        ((api.io.sentry.ReplayRecording$b) o0).$init();
        o1 = api.io.sentry.ReplayRecording.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebBreadcrumbEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebBreadcrumbEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebEventType$a.$allocate();
        ((api.io.sentry.rrweb.RRWebEventType$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebEventType.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebInteractionEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebInteractionEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebInteractionEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebInteractionMoveEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebInteractionMoveEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebInteractionMoveEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebMetaEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebMetaEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebMetaEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebSpanEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebSpanEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebSpanEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.RRWebVideoEvent$a.$allocate();
        ((api.io.sentry.rrweb.RRWebVideoEvent$a) o0).$init();
        o1 = api.io.sentry.rrweb.RRWebVideoEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SdkInfo$a.$allocate();
        ((api.io.sentry.protocol.SdkInfo$a) o0).$init();
        o1 = api.io.sentry.protocol.SdkInfo.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SdkVersion$a.$allocate();
        ((api.io.sentry.protocol.SdkVersion$a) o0).$init();
        o1 = api.io.sentry.protocol.SdkVersion.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryEnvelopeHeader$a.$allocate();
        ((api.io.sentry.SentryEnvelopeHeader$a) o0).$init();
        o1 = api.io.sentry.SentryEnvelopeHeader.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryEnvelopeItemHeader$a.$allocate();
        ((api.io.sentry.SentryEnvelopeItemHeader$a) o0).$init();
        o1 = api.io.sentry.SentryEnvelopeItemHeader.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryEvent$a.$allocate();
        ((api.io.sentry.SentryEvent$a) o0).$init();
        o1 = api.io.sentry.SentryEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryException$a.$allocate();
        ((api.io.sentry.protocol.SentryException$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryException.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryItemType$a.$allocate();
        ((api.io.sentry.SentryItemType$a) o0).$init();
        o1 = api.io.sentry.SentryItemType.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryLevel$a.$allocate();
        ((api.io.sentry.SentryLevel$a) o0).$init();
        o1 = api.io.sentry.SentryLevel.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryLockReason$a.$allocate();
        ((api.io.sentry.SentryLockReason$a) o0).$init();
        o1 = api.io.sentry.SentryLockReason.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryPackage$a.$allocate();
        ((api.io.sentry.protocol.SentryPackage$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryPackage.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryRuntime$a.$allocate();
        ((api.io.sentry.protocol.SentryRuntime$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryRuntime.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryReplayEvent$a.$allocate();
        ((api.io.sentry.SentryReplayEvent$a) o0).$init();
        o1 = api.io.sentry.SentryReplayEvent.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentrySpan$a.$allocate();
        ((api.io.sentry.protocol.SentrySpan$a) o0).$init();
        o1 = api.io.sentry.protocol.SentrySpan.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryStackFrame$a.$allocate();
        ((api.io.sentry.protocol.SentryStackFrame$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryStackFrame.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryStackTrace$a.$allocate();
        ((api.io.sentry.protocol.SentryStackTrace$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryStackTrace.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SentryAppStartProfilingOptions$a.$allocate();
        ((api.io.sentry.SentryAppStartProfilingOptions$a) o0).$init();
        o1 = api.io.sentry.SentryAppStartProfilingOptions.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryThread$a.$allocate();
        ((api.io.sentry.protocol.SentryThread$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryThread.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.SentryTransaction$a.$allocate();
        ((api.io.sentry.protocol.SentryTransaction$a) o0).$init();
        o1 = api.io.sentry.protocol.SentryTransaction.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.Session$a.$allocate();
        ((api.io.sentry.Session$a) o0).$init();
        o1 = api.io.sentry.Session.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SpanContext$a.$allocate();
        ((api.io.sentry.SpanContext$a) o0).$init();
        o1 = api.io.sentry.SpanContext.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SpanId$a.$allocate();
        ((api.io.sentry.SpanId$a) o0).$init();
        o1 = api.io.sentry.SpanId.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.SpanStatus$a.$allocate();
        ((api.io.sentry.SpanStatus$a) o0).$init();
        o1 = api.io.sentry.SpanStatus.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.User$a.$allocate();
        ((api.io.sentry.protocol.User$a) o0).$init();
        o1 = api.io.sentry.protocol.User.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.Geo$a.$allocate();
        ((api.io.sentry.protocol.Geo$a) o0).$init();
        o1 = api.io.sentry.protocol.Geo.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.UserFeedback$a.$allocate();
        ((api.io.sentry.UserFeedback$a) o0).$init();
        o1 = api.io.sentry.UserFeedback.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.clientreport.ClientReport$a.$allocate();
        ((api.io.sentry.clientreport.ClientReport$a) o0).$init();
        o1 = api.io.sentry.clientreport.ClientReport.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.ViewHierarchyNode$a.$allocate();
        ((api.io.sentry.protocol.ViewHierarchyNode$a) o0).$init();
        o1 = api.io.sentry.protocol.ViewHierarchyNode.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.ViewHierarchy$a.$allocate();
        ((api.io.sentry.protocol.ViewHierarchy$a) o0).$init();
        o1 = api.io.sentry.protocol.ViewHierarchy.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        return;
    }

    /** a(Ljava/lang/Object;Ljava/io/Writer;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The entity is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = "The Writer object is required.";
                    api.io.sentry.util.Objects.c(arg2, o0);
                    o0 = ((api.io.sentry.JsonSerializer) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    i0 = ((api.io.sentry.ILogger) o0).d(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.JsonSerializer) self).a;
                    i0 = ((api.io.sentry.SentryOptions) o0).isEnablePrettySerializationOutput();
                    o0 = ((api.io.sentry.JsonSerializer) self).h(arg1, i0);
                    o2 = ((api.io.sentry.JsonSerializer) self).a;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = "Serializing object: %s";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o2).c(o1, o3, o0);
                case 2:
                    o0 = api.io.sentry.JsonObjectWriter.$allocate();
                    o1 = ((api.io.sentry.JsonSerializer) self).a;
                    i1 = ((api.io.sentry.SentryOptions) o1).getMaxDepth();
                    ((api.io.sentry.JsonObjectWriter) o0).$init(arg2, i1);
                    o1 = ((api.io.sentry.JsonSerializer) self).a;
                    o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                    ((api.io.sentry.JsonObjectWriter) o0).y(o1, arg1);
                    ((api.java.io.Writer) arg2).flush();
                    return;
            }
        }
    }

    /** b(Lio/sentry/B1;Ljava/io/OutputStream;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\n";
                    o1 = "The SentryEnvelope object is required.";
                    api.io.sentry.util.Objects.c(arg1, o1);
                    o1 = "The Stream object is required.";
                    api.io.sentry.util.Objects.c(arg2, o1);
                    o1 = api.java.io.BufferedOutputStream.$allocate();
                    ((api.java.io.BufferedOutputStream) o1).$init(arg2);
                    o2 = api.java.io.BufferedWriter.$allocate();
                    o3 = api.java.io.OutputStreamWriter.$allocate();
                    o4 = api.io.sentry.JsonSerializer.c;
                    ((api.java.io.OutputStreamWriter) o3).$init$2(o1, o4);
                    ((api.java.io.BufferedWriter) o2).$init(o3);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryEnvelope) arg1).b();
                        o3 = api.io.sentry.JsonObjectWriter.$allocate();
                        o4 = ((api.io.sentry.JsonSerializer) self).a;
                        i4 = ((api.io.sentry.SentryOptions) o4).getMaxDepth();
                        ((api.io.sentry.JsonObjectWriter) o3).$init(o2, i4);
                        o4 = ((api.io.sentry.JsonSerializer) self).a;
                        o4 = ((api.io.sentry.SentryOptions) o4).getLogger();
                        ((api.io.sentry.SentryEnvelopeHeader) o1).serialize(o3, o4);
                        ((api.java.io.Writer) o2).write(o0);
                        arg1 = ((api.io.sentry.SentryEnvelope) arg1).c();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.SentryEnvelopeItem.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.io.sentry.SentryEnvelopeItem) o1).E();
                        o1 = ((api.io.sentry.SentryEnvelopeItem) o1).F();
                        o4 = api.io.sentry.JsonObjectWriter.$allocate();
                        o5 = ((api.io.sentry.JsonSerializer) self).a;
                        i5 = ((api.io.sentry.SentryOptions) o5).getMaxDepth();
                        ((api.io.sentry.JsonObjectWriter) o4).$init(o2, i5);
                        o5 = ((api.io.sentry.JsonSerializer) self).a;
                        o5 = ((api.io.sentry.SentryOptions) o5).getLogger();
                        ((api.io.sentry.SentryEnvelopeItemHeader) o1).serialize(o4, o5);
                        ((api.java.io.Writer) o2).write(o0);
                        ((api.java.io.Writer) o2).flush();
                        ((api.java.io.OutputStream) arg2).write(o3);
                        ((api.java.io.Writer) o2).write(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        o3 = ((api.io.sentry.JsonSerializer) self).a;
                        o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Failed to create envelope item. Dropping it.";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 2; continue;
                case 10:
                    ((api.java.io.Writer) o2).flush();
                    return;
                case 11:
                    ((api.java.io.Writer) o2).flush();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.io.sentry.JsonObjectReader.$allocate();
                        ((api.io.sentry.JsonObjectReader) o1).$init(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.io.sentry.JsonSerializer) self).b;
                        arg1 = ((api.java.util.Map) arg1).get(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.JsonDeserializer.class);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.io.sentry.JsonSerializer) self).a;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        arg1 = ((api.io.sentry.JsonDeserializer) arg1).a(o1, o2);
                        arg1 = ((api.java.lang.Class) arg2).cast(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.io.sentry.JsonObjectReader) o1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    arg1 = caughtError;
                    block = 13; continue;
                case 8:
                    try {
                        iA1 = ((api.io.sentry.JsonSerializer) self).g(arg2);
                        if (iA1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.io.sentry.JsonObjectReader) o1).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        ((api.io.sentry.JsonObjectReader) o1).close();
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        ((api.io.sentry.JsonObjectReader) o1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    return o0;
                case 13:
                    try {
                        ((api.io.sentry.JsonObjectReader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    arg2 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    arg2 = ((api.io.sentry.JsonSerializer) self).a;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error when deserializing";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** d(Ljava/io/InputStream;)Lio/sentry/B1; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The InputStream object is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.io.sentry.JsonSerializer) self).a;
                        o0 = ((api.io.sentry.SentryOptions) o0).getEnvelopeReader();
                        arg1 = ((api.io.sentry.IEnvelopeReader) o0).a(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.JsonSerializer) self).a;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error deserializing envelope.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Ljava/io/Reader;Ljava/lang/Class;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.io.sentry.JsonObjectReader.$allocate();
                        ((api.io.sentry.JsonObjectReader) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        arg1 = api.java.util.Collection.class;
                        iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                        if (iA1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        if (arg3 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.io.sentry.JsonObjectReader) o0).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.io.sentry.JsonObjectReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 19; continue;
                case 7:
                    arg1 = caughtError;
                    block = 14; continue;
                case 8:
                    try {
                        arg1 = ((api.io.sentry.JsonSerializer) self).a;
                        arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                        arg1 = ((api.io.sentry.JsonObjectReader) o0).H0(arg1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        ((api.io.sentry.JsonObjectReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    return arg1;
                case 11:
                    try {
                        arg1 = ((api.io.sentry.JsonObjectReader) o0).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.io.sentry.JsonObjectReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    return arg1;
                case 14:
                    try {
                        ((api.io.sentry.JsonObjectReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    arg2 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    arg2 = ((api.io.sentry.JsonSerializer) self).a;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Error when deserializing";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(Ljava/util/Map;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.JsonSerializer) self).h(arg1, i0);
        return arg1;
    }

    /** g(Ljava/lang/Class;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = api.java.lang.String.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.java.util.Map.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/Object;Z)Ljava/lang/String; */
    public static Object h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.StringWriter.$allocate();
                    ((api.java.io.StringWriter) o0).$init();
                    o1 = api.io.sentry.JsonObjectWriter.$allocate();
                    o2 = ((api.io.sentry.JsonSerializer) self).a;
                    i2 = ((api.io.sentry.SentryOptions) o2).getMaxDepth();
                    ((api.io.sentry.JsonObjectWriter) o1).$init(o0, i2);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = "\t";
                    ((api.io.sentry.JsonObjectWriter) o1).v(oA2);
                case 2:
                    oA2 = ((api.io.sentry.JsonSerializer) self).a;
                    oA2 = ((api.io.sentry.SentryOptions) oA2).getLogger();
                    ((api.io.sentry.JsonObjectWriter) o1).y(oA2, arg1);
                    arg1 = ((api.java.io.StringWriter) o0).$toString();
                    return arg1;
            }
        }
    }
}
