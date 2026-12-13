package io.sentry;

import ch.qos.logback.core.rolling.SizeBasedTriggeringPolicy;
import io.sentry.clientreport.ClientReport;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.metrics.EncodedMetrics;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.FileUtils;
import io.sentry.util.JsonSerializationUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.Base64;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.Y1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelopeItem.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryEnvelopeItem {

    /* JADX INFO: renamed from: d */
    public static final Charset f34176d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final SentryEnvelopeItemHeader f34177a;

    /* JADX INFO: renamed from: b */
    public final Callable<byte[]> f34178b;

    /* JADX INFO: renamed from: c */
    public byte[] f34179c;

    /* JADX INFO: renamed from: io.sentry.Y1$a */
    /* JADX INFO: compiled from: SentryEnvelopeItem.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public byte[] f34180a;

        /* JADX INFO: renamed from: b */
        public final Callable<byte[]> f34181b;

        public a(Callable<byte[]> callable) {
            this.f34181b = callable;
        }

        /* JADX INFO: renamed from: b */
        public static byte[] m30559b(byte[] bArr) {
            return bArr != null ? bArr : new byte[0];
        }

        /* JADX INFO: renamed from: a */
        public byte[] m30560a() {
            Callable<byte[]> callable;
            if (this.f34180a == null && (callable = this.f34181b) != null) {
                this.f34180a = callable.call();
            }
            return m30559b(this.f34180a);
        }
    }

    public SentryEnvelopeItem(SentryEnvelopeItemHeader sentryEnvelopeItemHeader, byte[] bArr) {
        this.f34177a = (SentryEnvelopeItemHeader) Objects.m32754c(sentryEnvelopeItemHeader, "SentryEnvelopeItemHeader is required.");
        this.f34179c = bArr;
        this.f34178b = null;
    }

    /* JADX INFO: renamed from: A */
    public static SentryEnvelopeItem m30504A(final ProfilingTraceData profilingTraceData, final long j10, final ISerializer iSerializer) {
        final File fileM30441C = profilingTraceData.m30441C();
        final a aVar = new a(new Callable() { // from class: io.sentry.G1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30519T(fileM30441C, j10, profilingTraceData, iSerializer);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Profile, new Callable() { // from class: io.sentry.H1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30520U(aVar);
            }
        }, "application-json", fileM30441C.getName()), (Callable<byte[]>) new Callable() { // from class: io.sentry.I1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public static SentryEnvelopeItem m30505B(final ISerializer iSerializer, final ILogger iLogger, final SentryReplayEvent sentryReplayEvent, final ReplayRecording replayRecording, final boolean z9) {
        final File fileM32354h0 = sentryReplayEvent.m32354h0();
        final a aVar = new a(new Callable() { // from class: io.sentry.D1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30522W(iSerializer, sentryReplayEvent, replayRecording, fileM32354h0, iLogger, z9);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.ReplayVideo, new Callable() { // from class: io.sentry.O1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30523X(aVar);
            }
        }, null, null), (Callable<byte[]>) new Callable() { // from class: io.sentry.Q1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public static SentryEnvelopeItem m30506C(final ISerializer iSerializer, final Session session) {
        Objects.m32754c(iSerializer, "ISerializer is required.");
        Objects.m32754c(session, "Session is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.R1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30525Z(iSerializer, session);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Session, new Callable() { // from class: io.sentry.S1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30527a0(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.T1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ byte[] m30507H(Attachment attachment, long j10, ISerializer iSerializer, ILogger iLogger) throws SentryEnvelopeException {
        if (attachment.m31532e() != null) {
            byte[] bArrM31532e = attachment.m31532e();
            m30550v(bArrM31532e.length, j10, attachment.m31534g());
            return bArrM31532e;
        }
        if (attachment.m31536i() != null) {
            byte[] bArrM32740b = JsonSerializationUtils.m32740b(iSerializer, iLogger, attachment.m31536i());
            if (bArrM32740b != null) {
                m30550v(bArrM32740b.length, j10, attachment.m31534g());
                return bArrM32740b;
            }
        } else if (attachment.m31535h() != null) {
            return FileUtils.m32715b(attachment.m31535h(), j10);
        }
        throw new SentryEnvelopeException(String.format("Couldn't attach the attachment %s.\nPlease check that either bytes, serializable or a path is set.", attachment.m31534g()));
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ Integer m30508I(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ byte[] m30510K(ISerializer iSerializer, ClientReport clientReport) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f34176d));
            try {
                iSerializer.mo30179a(clientReport, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ Integer m30511L(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ byte[] m30513N(ISerializer iSerializer, SentryBaseEvent sentryBaseEvent) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f34176d));
            try {
                iSerializer.mo30179a(sentryBaseEvent, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ Integer m30514O(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ Integer m30517R(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ byte[] m30519T(File file, long j10, ProfilingTraceData profilingTraceData, ISerializer iSerializer) throws SentryEnvelopeException {
        if (!file.exists()) {
            throw new SentryEnvelopeException(String.format("Dropping profiling trace data, because the file '%s' doesn't exists", file.getName()));
        }
        String strM32797c = Base64.m32797c(FileUtils.m32715b(file.getPath(), j10), 3);
        if (strM32797c.isEmpty()) {
            throw new SentryEnvelopeException("Profiling trace file is empty");
        }
        profilingTraceData.m30444G(strM32797c);
        profilingTraceData.m30443F();
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f34176d));
                    try {
                        iSerializer.mo30179a(profilingTraceData, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        file.delete();
                        return byteArray;
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                file.delete();
                throw th5;
            }
        } catch (IOException e10) {
            throw new SentryEnvelopeException(String.format("Failed to serialize profiling trace data\n%s", e10.getMessage()));
        }
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ Integer m30520U(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ byte[] m30522W(ISerializer iSerializer, SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, File file, ILogger iLogger, boolean z9) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f34176d));
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    iSerializer.mo30179a(sentryReplayEvent, bufferedWriter);
                    linkedHashMap.put(SentryItemType.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.reset();
                    if (replayRecording != null) {
                        iSerializer.mo30179a(replayRecording, bufferedWriter);
                        linkedHashMap.put(SentryItemType.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.reset();
                    }
                    if (file != null && file.exists()) {
                        byte[] bArrM32715b = FileUtils.m32715b(file.getPath(), SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE);
                        if (bArrM32715b.length > 0) {
                            linkedHashMap.put(SentryItemType.ReplayVideo.getItemType(), bArrM32715b);
                        }
                    }
                    byte[] bArrM30531c0 = m30531c0(linkedHashMap);
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    if (file != null) {
                        if (z9) {
                            FileUtils.m32714a(file.getParentFile());
                        } else {
                            file.delete();
                        }
                    }
                    return bArrM30531c0;
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                iLogger.mo30036b(SentryLevel.ERROR, "Could not serialize replay recording", th5);
                return null;
            } finally {
                if (file != null) {
                    if (z9) {
                        FileUtils.m32714a(file.getParentFile());
                    } else {
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ Integer m30523X(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ byte[] m30525Z(ISerializer iSerializer, Session session) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f34176d));
            try {
                iSerializer.mo30179a(session, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ Integer m30527a0(a aVar) {
        return Integer.valueOf(aVar.m30560a().length);
    }

    /* JADX INFO: renamed from: c0 */
    public static byte[] m30531c0(Map<String, byte[]> map) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (map.size() | 128));
            for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                byte[] bytes = entry.getKey().getBytes(f34176d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] value = entry.getValue();
                int length2 = value.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(value);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m30550v(long j10, long j11, String str) throws SentryEnvelopeException {
        if (j10 > j11) {
            throw new SentryEnvelopeException(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    /* JADX INFO: renamed from: w */
    public static SentryEnvelopeItem m30551w(final ISerializer iSerializer, final ILogger iLogger, final Attachment attachment, final long j10) {
        final a aVar = new a(new Callable() { // from class: io.sentry.X1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30507H(attachment, j10, iSerializer, iLogger);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Attachment, (Callable<Integer>) new Callable() { // from class: io.sentry.E1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30508I(aVar);
            }
        }, attachment.m31533f(), attachment.m31534g(), attachment.m31531d()), (Callable<byte[]>) new Callable() { // from class: io.sentry.F1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static SentryEnvelopeItem m30552x(final ISerializer iSerializer, final ClientReport clientReport) {
        Objects.m32754c(iSerializer, "ISerializer is required.");
        Objects.m32754c(clientReport, "ClientReport is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.M1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30510K(iSerializer, clientReport);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(clientReport), new Callable() { // from class: io.sentry.N1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30511L(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.P1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public static SentryEnvelopeItem m30553y(final ISerializer iSerializer, final SentryBaseEvent sentryBaseEvent) {
        Objects.m32754c(iSerializer, "ISerializer is required.");
        Objects.m32754c(sentryBaseEvent, "SentryEvent is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.J1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30513N(iSerializer, sentryBaseEvent);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(sentryBaseEvent), new Callable() { // from class: io.sentry.K1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30514O(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.L1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public static SentryEnvelopeItem m30554z(final EncodedMetrics encodedMetrics) {
        final a aVar = new a(new Callable() { // from class: io.sentry.U1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return encodedMetrics.m31856a();
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Statsd, new Callable() { // from class: io.sentry.V1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m30517R(aVar);
            }
        }, "application/octet-stream", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.W1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30560a();
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public ClientReport m30555D(ISerializer iSerializer) throws IOException {
        SentryEnvelopeItemHeader sentryEnvelopeItemHeader = this.f34177a;
        if (sentryEnvelopeItemHeader == null || sentryEnvelopeItemHeader.m30569b() != SentryItemType.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30556E()), f34176d));
        try {
            ClientReport clientReport = (ClientReport) iSerializer.mo30181c(bufferedReader, ClientReport.class);
            bufferedReader.close();
            return clientReport;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    public byte[] m30556E() {
        Callable<byte[]> callable;
        if (this.f34179c == null && (callable = this.f34178b) != null) {
            this.f34179c = callable.call();
        }
        return this.f34179c;
    }

    /* JADX INFO: renamed from: F */
    public SentryEnvelopeItemHeader m30557F() {
        return this.f34177a;
    }

    /* JADX INFO: renamed from: G */
    public SentryTransaction m30558G(ISerializer iSerializer) throws IOException {
        SentryEnvelopeItemHeader sentryEnvelopeItemHeader = this.f34177a;
        if (sentryEnvelopeItemHeader == null || sentryEnvelopeItemHeader.m30569b() != SentryItemType.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30556E()), f34176d));
        try {
            SentryTransaction sentryTransaction = (SentryTransaction) iSerializer.mo30181c(bufferedReader, SentryTransaction.class);
            bufferedReader.close();
            return sentryTransaction;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public SentryEnvelopeItem(SentryEnvelopeItemHeader sentryEnvelopeItemHeader, Callable<byte[]> callable) {
        this.f34177a = (SentryEnvelopeItemHeader) Objects.m32754c(sentryEnvelopeItemHeader, "SentryEnvelopeItemHeader is required.");
        this.f34178b = (Callable) Objects.m32754c(callable, "DataFactory is required.");
        this.f34179c = null;
    }
}
