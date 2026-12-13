package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.hints.Resettable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.CollectionUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.LogUtils;
import io.sentry.util.Objects;
import io.sentry.util.SampleRateUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.R0, reason: use source file name */
/* JADX INFO: compiled from: OutboxSender.java */
/* JADX INFO: loaded from: classes3.dex */
public final class OutboxSender extends DirectoryProcessor implements IEnvelopeSender {

    /* JADX INFO: renamed from: i */
    public static final Charset f34074i = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final IHub f34075e;

    /* JADX INFO: renamed from: f */
    public final IEnvelopeReader f34076f;

    /* JADX INFO: renamed from: g */
    public final ISerializer f34077g;

    /* JADX INFO: renamed from: h */
    public final ILogger f34078h;

    public OutboxSender(IHub iHub, IEnvelopeReader iEnvelopeReader, ISerializer iSerializer, ILogger iLogger, long j10, int i10) {
        super(iHub, iLogger, j10, i10);
        this.f34075e = (IHub) Objects.m32754c(iHub, "Hub is required.");
        this.f34076f = (IEnvelopeReader) Objects.m32754c(iEnvelopeReader, "Envelope reader is required.");
        this.f34077g = (ISerializer) Objects.m32754c(iSerializer, "Serializer is required.");
        this.f34078h = (ILogger) Objects.m32754c(iLogger, "Logger is required.");
    }

    @Override // io.sentry.IEnvelopeSender
    /* JADX INFO: renamed from: a */
    public void mo30299a(String str, Hint hint) {
        Objects.m32754c(str, "Path is required.");
        mo30338f(new File(str), hint);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: c */
    public boolean mo30336c(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ void mo30337e(File file) {
        super.mo30337e(file);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: f */
    public void mo30338f(final File file, Hint hint) {
        ILogger iLogger;
        HintUtils.a aVar;
        Objects.m32754c(file, "File is required.");
        try {
            if (!mo30336c(file.getName())) {
                this.f34078h.mo30037c(SentryLevel.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    SentryEnvelope sentryEnvelopeMo30273a = this.f34076f.mo30273a(bufferedInputStream);
                    if (sentryEnvelopeMo30273a == null) {
                        this.f34078h.mo30037c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        m30345p(sentryEnvelopeMo30273a, hint);
                        this.f34078h.mo30037c(SentryLevel.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    iLogger = this.f34078h;
                    aVar = new HintUtils.a() { // from class: io.sentry.P0
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f34067a.m30340k(file, (Retryable) obj);
                        }
                    };
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f34078h.mo30036b(SentryLevel.ERROR, "Error processing envelope.", e10);
                iLogger = this.f34078h;
                aVar = new HintUtils.a() { // from class: io.sentry.P0
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f34067a.m30340k(file, (Retryable) obj);
                    }
                };
            }
            HintUtils.m32733q(hint, Retryable.class, iLogger, aVar);
        } catch (Throwable th3) {
            HintUtils.m32733q(hint, Retryable.class, this.f34078h, new HintUtils.a() { // from class: io.sentry.P0
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f34067a.m30340k(file, (Retryable) obj);
                }
            });
            throw th3;
        }
    }

    /* JADX INFO: renamed from: i */
    public final TracesSamplingDecision m30339i(TraceContext traceContext) {
        String strM30447a;
        if (traceContext != null && (strM30447a = traceContext.m30447a()) != null) {
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(strM30447a));
                if (SampleRateUtils.m32769e(dValueOf, false)) {
                    return new TracesSamplingDecision(Boolean.TRUE, dValueOf);
                }
                this.f34078h.mo30037c(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", strM30447a);
            } catch (Exception unused) {
                this.f34078h.mo30037c(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", strM30447a);
            }
        }
        return new TracesSamplingDecision(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m30340k(File file, Retryable retryable) {
        if (retryable.mo30889a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.f34078h.mo30037c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e10) {
            this.f34078h.mo30035a(SentryLevel.ERROR, e10, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m30341l(SentryEnvelopeItem sentryEnvelopeItem, int i10) {
        this.f34078h.mo30037c(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i10), sentryEnvelopeItem.m30557F().m30569b());
    }

    /* JADX INFO: renamed from: m */
    public final void m30342m(int i10) {
        this.f34078h.mo30037c(SentryLevel.DEBUG, "Item %d is being captured.", Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: n */
    public final void m30343n(SentryId sentryId) {
        this.f34078h.mo30037c(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", sentryId);
    }

    /* JADX INFO: renamed from: o */
    public final void m30344o(SentryEnvelope sentryEnvelope, SentryId sentryId, int i10) {
        this.f34078h.mo30037c(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i10), sentryEnvelope.m30045b().m30068a(), sentryId);
    }

    /* JADX INFO: renamed from: p */
    public final void m30345p(SentryEnvelope sentryEnvelope, Hint hint) {
        Object objM32723g;
        this.f34078h.mo30037c(SentryLevel.DEBUG, "Processing Envelope with %d item(s)", Integer.valueOf(CollectionUtils.m32708f(sentryEnvelope.m30046c())));
        int i10 = 0;
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m30046c()) {
            i10++;
            if (sentryEnvelopeItem.m30557F() == null) {
                this.f34078h.mo30037c(SentryLevel.ERROR, "Item %d has no header", Integer.valueOf(i10));
            } else if (SentryItemType.Event.equals(sentryEnvelopeItem.m30557F().m30569b())) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m30556E()), f34074i));
                    try {
                        SentryEvent sentryEvent = (SentryEvent) this.f34077g.mo30181c(bufferedReader, SentryEvent.class);
                        if (sentryEvent == null) {
                            m30341l(sentryEnvelopeItem, i10);
                        } else {
                            if (sentryEvent.m32679L() != null) {
                                HintUtils.m32735s(hint, sentryEvent.m32679L().m32163e());
                            }
                            if (sentryEnvelope.m30045b().m30068a() == null || sentryEnvelope.m30045b().m30068a().equals(sentryEvent.m32674G())) {
                                this.f34075e.mo30219z(sentryEvent, hint);
                                m30342m(i10);
                                if (!m30346q(hint)) {
                                    m30343n(sentryEvent.m32674G());
                                    bufferedReader.close();
                                    return;
                                }
                            } else {
                                m30344o(sentryEnvelope, sentryEvent.m32674G(), i10);
                                bufferedReader.close();
                            }
                        }
                        bufferedReader.close();
                        objM32723g = HintUtils.m32723g(hint);
                        if (!(objM32723g instanceof SubmissionResult) && !((SubmissionResult) objM32723g).mo30893f()) {
                            this.f34078h.mo30037c(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", Integer.valueOf(i10));
                            return;
                        }
                        HintUtils.m32731o(hint, Resettable.class, new HintUtils.a() { // from class: io.sentry.Q0
                            @Override // io.sentry.util.HintUtils.a
                            public final void accept(Object obj) {
                                ((Resettable) obj).reset();
                            }
                        });
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    this.f34078h.mo30036b(SentryLevel.ERROR, "Item failed to process.", th3);
                }
            } else {
                if (SentryItemType.Transaction.equals(sentryEnvelopeItem.m30557F().m30569b())) {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m30556E()), f34074i));
                        try {
                            SentryTransaction sentryTransaction = (SentryTransaction) this.f34077g.mo30181c(bufferedReader2, SentryTransaction.class);
                            if (sentryTransaction == null) {
                                m30341l(sentryEnvelopeItem, i10);
                            } else if (sentryEnvelope.m30045b().m30068a() == null || sentryEnvelope.m30045b().m30068a().equals(sentryTransaction.m32674G())) {
                                TraceContext traceContextM30070c = sentryEnvelope.m30045b().m30070c();
                                if (sentryTransaction.m32670C().m31984e() != null) {
                                    sentryTransaction.m32670C().m31984e().m30269n(m30339i(traceContextM30070c));
                                }
                                this.f34075e.m30317r(sentryTransaction, traceContextM30070c, hint);
                                m30342m(i10);
                                if (!m30346q(hint)) {
                                    m30343n(sentryTransaction.m32674G());
                                    bufferedReader2.close();
                                    return;
                                }
                            } else {
                                m30344o(sentryEnvelope, sentryTransaction.m32674G(), i10);
                                bufferedReader2.close();
                            }
                            bufferedReader2.close();
                        } catch (Throwable th4) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        this.f34078h.mo30036b(SentryLevel.ERROR, "Item failed to process.", th6);
                    }
                } else {
                    this.f34075e.mo30209m(new SentryEnvelope(sentryEnvelope.m30045b().m30068a(), sentryEnvelope.m30045b().m30069b(), sentryEnvelopeItem), hint);
                    this.f34078h.mo30037c(SentryLevel.DEBUG, "%s item %d is being captured.", sentryEnvelopeItem.m30557F().m30569b().getItemType(), Integer.valueOf(i10));
                    if (!m30346q(hint)) {
                        this.f34078h.mo30037c(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", sentryEnvelopeItem.m30557F().m30569b().getItemType());
                        return;
                    }
                }
                objM32723g = HintUtils.m32723g(hint);
                if (!(objM32723g instanceof SubmissionResult)) {
                }
                HintUtils.m32731o(hint, Resettable.class, new HintUtils.a() { // from class: io.sentry.Q0
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Resettable) obj).reset();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m30346q(Hint hint) {
        Object objM32723g = HintUtils.m32723g(hint);
        if (objM32723g instanceof Flushable) {
            return ((Flushable) objM32723g).mo30892e();
        }
        LogUtils.m32745a(Flushable.class, objM32723g, this.f34078h);
        return true;
    }
}
