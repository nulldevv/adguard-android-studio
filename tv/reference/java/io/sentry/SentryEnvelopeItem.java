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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryEnvelopeItem {

    /* JADX INFO: renamed from: d */
    public static final Charset f14324d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final SentryEnvelopeItemHeader f14325a;

    /* JADX INFO: renamed from: b */
    public final Callable<byte[]> f14326b;

    /* JADX INFO: renamed from: c */
    public byte[] f14327c;

    /* JADX INFO: renamed from: io.sentry.Y1$a */
    /* JADX INFO: compiled from: SentryEnvelopeItem.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public byte[] f14328a;

        /* JADX INFO: renamed from: b */
        public final Callable<byte[]> f14329b;

        public a(Callable<byte[]> callable) {
            this.f14329b = callable;
        }

        /* JADX INFO: renamed from: b */
        public static byte[] m16379b(byte[] bArr) {
            return bArr != null ? bArr : new byte[0];
        }

        /* JADX INFO: renamed from: a */
        public byte[] m16380a() {
            Callable<byte[]> callable;
            if (this.f14328a == null && (callable = this.f14329b) != null) {
                this.f14328a = callable.call();
            }
            return m16379b(this.f14328a);
        }
    }

    public SentryEnvelopeItem(SentryEnvelopeItemHeader sentryEnvelopeItemHeader, byte[] bArr) {
        this.f14325a = (SentryEnvelopeItemHeader) Objects.m18574c(sentryEnvelopeItemHeader, "SentryEnvelopeItemHeader is required.");
        this.f14327c = bArr;
        this.f14326b = null;
    }

    /* JADX INFO: renamed from: A */
    public static SentryEnvelopeItem m16324A(final ProfilingTraceData profilingTraceData, final long j9, final ISerializer iSerializer) {
        final File fileM16261C = profilingTraceData.m16261C();
        final a aVar = new a(new Callable() { // from class: io.sentry.G1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16339T(fileM16261C, j9, profilingTraceData, iSerializer);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Profile, new Callable() { // from class: io.sentry.H1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16340U(aVar);
            }
        }, "application-json", fileM16261C.getName()), (Callable<byte[]>) new Callable() { // from class: io.sentry.I1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public static SentryEnvelopeItem m16325B(final ISerializer iSerializer, final ILogger iLogger, final SentryReplayEvent sentryReplayEvent, final ReplayRecording replayRecording, final boolean z9) {
        final File fileM18174h0 = sentryReplayEvent.m18174h0();
        final a aVar = new a(new Callable() { // from class: io.sentry.D1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16342W(iSerializer, sentryReplayEvent, replayRecording, fileM18174h0, iLogger, z9);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.ReplayVideo, new Callable() { // from class: io.sentry.O1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16343X(aVar);
            }
        }, null, null), (Callable<byte[]>) new Callable() { // from class: io.sentry.Q1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public static SentryEnvelopeItem m16326C(final ISerializer iSerializer, final Session session) {
        Objects.m18574c(iSerializer, "ISerializer is required.");
        Objects.m18574c(session, "Session is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.R1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16345Z(iSerializer, session);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Session, new Callable() { // from class: io.sentry.S1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16347a0(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.T1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ byte[] m16327H(Attachment attachment, long j9, ISerializer iSerializer, ILogger iLogger) throws SentryEnvelopeException {
        if (attachment.m17352e() != null) {
            byte[] bArrM17352e = attachment.m17352e();
            m16370v(bArrM17352e.length, j9, attachment.m17354g());
            return bArrM17352e;
        }
        if (attachment.m17356i() != null) {
            byte[] bArrM18560b = JsonSerializationUtils.m18560b(iSerializer, iLogger, attachment.m17356i());
            if (bArrM18560b != null) {
                m16370v(bArrM18560b.length, j9, attachment.m17354g());
                return bArrM18560b;
            }
        } else if (attachment.m17355h() != null) {
            return FileUtils.m18535b(attachment.m17355h(), j9);
        }
        throw new SentryEnvelopeException(String.format("Couldn't attach the attachment %s.\nPlease check that either bytes, serializable or a path is set.", attachment.m17354g()));
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ Integer m16328I(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ byte[] m16330K(ISerializer iSerializer, ClientReport clientReport) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f14324d));
            try {
                iSerializer.mo15999a(clientReport, bufferedWriter);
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
    public static /* synthetic */ Integer m16331L(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ byte[] m16333N(ISerializer iSerializer, SentryBaseEvent sentryBaseEvent) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f14324d));
            try {
                iSerializer.mo15999a(sentryBaseEvent, bufferedWriter);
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
    public static /* synthetic */ Integer m16334O(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ Integer m16337R(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ byte[] m16339T(File file, long j9, ProfilingTraceData profilingTraceData, ISerializer iSerializer) throws SentryEnvelopeException {
        if (!file.exists()) {
            throw new SentryEnvelopeException(String.format("Dropping profiling trace data, because the file '%s' doesn't exists", file.getName()));
        }
        String strM18617c = Base64.m18617c(FileUtils.m18535b(file.getPath(), j9), 3);
        if (strM18617c.isEmpty()) {
            throw new SentryEnvelopeException("Profiling trace file is empty");
        }
        profilingTraceData.m16264G(strM18617c);
        profilingTraceData.m16263F();
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f14324d));
                    try {
                        iSerializer.mo15999a(profilingTraceData, bufferedWriter);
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
        } catch (IOException e9) {
            throw new SentryEnvelopeException(String.format("Failed to serialize profiling trace data\n%s", e9.getMessage()));
        }
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ Integer m16340U(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ byte[] m16342W(ISerializer iSerializer, SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, File file, ILogger iLogger, boolean z9) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f14324d));
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    iSerializer.mo15999a(sentryReplayEvent, bufferedWriter);
                    linkedHashMap.put(SentryItemType.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.reset();
                    if (replayRecording != null) {
                        iSerializer.mo15999a(replayRecording, bufferedWriter);
                        linkedHashMap.put(SentryItemType.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.reset();
                    }
                    if (file != null && file.exists()) {
                        byte[] bArrM18535b = FileUtils.m18535b(file.getPath(), SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE);
                        if (bArrM18535b.length > 0) {
                            linkedHashMap.put(SentryItemType.ReplayVideo.getItemType(), bArrM18535b);
                        }
                    }
                    byte[] bArrM16351c0 = m16351c0(linkedHashMap);
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    if (file != null) {
                        if (z9) {
                            FileUtils.m18534a(file.getParentFile());
                        } else {
                            file.delete();
                        }
                    }
                    return bArrM16351c0;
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
                iLogger.mo15856b(SentryLevel.ERROR, "Could not serialize replay recording", th5);
                return null;
            } finally {
                if (file != null) {
                    if (z9) {
                        FileUtils.m18534a(file.getParentFile());
                    } else {
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ Integer m16343X(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ byte[] m16345Z(ISerializer iSerializer, Session session) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f14324d));
            try {
                iSerializer.mo15999a(session, bufferedWriter);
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
    public static /* synthetic */ Integer m16347a0(a aVar) {
        return Integer.valueOf(aVar.m16380a().length);
    }

    /* JADX INFO: renamed from: c0 */
    public static byte[] m16351c0(Map<String, byte[]> map) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (map.size() | 128));
            for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                byte[] bytes = entry.getKey().getBytes(f14324d);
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
    public static void m16370v(long j9, long j10, String str) throws SentryEnvelopeException {
        if (j9 > j10) {
            throw new SentryEnvelopeException(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j9), Long.valueOf(j10)));
        }
    }

    /* JADX INFO: renamed from: w */
    public static SentryEnvelopeItem m16371w(final ISerializer iSerializer, final ILogger iLogger, final Attachment attachment, final long j9) {
        final a aVar = new a(new Callable() { // from class: io.sentry.X1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16327H(attachment, j9, iSerializer, iLogger);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Attachment, (Callable<Integer>) new Callable() { // from class: io.sentry.E1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16328I(aVar);
            }
        }, attachment.m17353f(), attachment.m17354g(), attachment.m17351d()), (Callable<byte[]>) new Callable() { // from class: io.sentry.F1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static SentryEnvelopeItem m16372x(final ISerializer iSerializer, final ClientReport clientReport) {
        Objects.m18574c(iSerializer, "ISerializer is required.");
        Objects.m18574c(clientReport, "ClientReport is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.M1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16330K(iSerializer, clientReport);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(clientReport), new Callable() { // from class: io.sentry.N1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16331L(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.P1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public static SentryEnvelopeItem m16373y(final ISerializer iSerializer, final SentryBaseEvent sentryBaseEvent) {
        Objects.m18574c(iSerializer, "ISerializer is required.");
        Objects.m18574c(sentryBaseEvent, "SentryEvent is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.J1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16333N(iSerializer, sentryBaseEvent);
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(sentryBaseEvent), new Callable() { // from class: io.sentry.K1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16334O(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.L1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public static SentryEnvelopeItem m16374z(final EncodedMetrics encodedMetrics) {
        final a aVar = new a(new Callable() { // from class: io.sentry.U1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return encodedMetrics.m17676a();
            }
        });
        return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Statsd, new Callable() { // from class: io.sentry.V1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryEnvelopeItem.m16337R(aVar);
            }
        }, "application/octet-stream", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.W1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m16380a();
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public ClientReport m16375D(ISerializer iSerializer) throws IOException {
        SentryEnvelopeItemHeader sentryEnvelopeItemHeader = this.f14325a;
        if (sentryEnvelopeItemHeader == null || sentryEnvelopeItemHeader.m16389b() != SentryItemType.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m16376E()), f14324d));
        try {
            ClientReport clientReport = (ClientReport) iSerializer.mo16001c(bufferedReader, ClientReport.class);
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
    public byte[] m16376E() {
        Callable<byte[]> callable;
        if (this.f14327c == null && (callable = this.f14326b) != null) {
            this.f14327c = callable.call();
        }
        return this.f14327c;
    }

    /* JADX INFO: renamed from: F */
    public SentryEnvelopeItemHeader m16377F() {
        return this.f14325a;
    }

    /* JADX INFO: renamed from: G */
    public SentryTransaction m16378G(ISerializer iSerializer) throws IOException {
        SentryEnvelopeItemHeader sentryEnvelopeItemHeader = this.f14325a;
        if (sentryEnvelopeItemHeader == null || sentryEnvelopeItemHeader.m16389b() != SentryItemType.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m16376E()), f14324d));
        try {
            SentryTransaction sentryTransaction = (SentryTransaction) iSerializer.mo16001c(bufferedReader, SentryTransaction.class);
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
        this.f14325a = (SentryEnvelopeItemHeader) Objects.m18574c(sentryEnvelopeItemHeader, "SentryEnvelopeItemHeader is required.");
        this.f14326b = (Callable) Objects.m18574c(callable, "DataFactory is required.");
        this.f14327c = null;
    }
}
