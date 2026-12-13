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
/* JADX INFO: loaded from: classes2.dex */
public final class OutboxSender extends DirectoryProcessor implements IEnvelopeSender {

    /* JADX INFO: renamed from: i */
    public static final Charset f14222i = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final IHub f14223e;

    /* JADX INFO: renamed from: f */
    public final IEnvelopeReader f14224f;

    /* JADX INFO: renamed from: g */
    public final ISerializer f14225g;

    /* JADX INFO: renamed from: h */
    public final ILogger f14226h;

    public OutboxSender(IHub iHub, IEnvelopeReader iEnvelopeReader, ISerializer iSerializer, ILogger iLogger, long j9, int i9) {
        super(iHub, iLogger, j9, i9);
        this.f14223e = (IHub) Objects.m18574c(iHub, "Hub is required.");
        this.f14224f = (IEnvelopeReader) Objects.m18574c(iEnvelopeReader, "Envelope reader is required.");
        this.f14225g = (ISerializer) Objects.m18574c(iSerializer, "Serializer is required.");
        this.f14226h = (ILogger) Objects.m18574c(iLogger, "Logger is required.");
    }

    @Override // io.sentry.IEnvelopeSender
    /* JADX INFO: renamed from: a */
    public void mo16119a(String str, Hint hint) {
        Objects.m18574c(str, "Path is required.");
        mo16158f(new File(str), hint);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: c */
    public boolean mo16156c(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ void mo16157e(File file) {
        super.mo16157e(file);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: f */
    public void mo16158f(final File file, Hint hint) {
        ILogger iLogger;
        HintUtils.a aVar;
        Objects.m18574c(file, "File is required.");
        try {
            if (!mo16156c(file.getName())) {
                this.f14226h.mo15857c(SentryLevel.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    SentryEnvelope sentryEnvelopeMo16093a = this.f14224f.mo16093a(bufferedInputStream);
                    if (sentryEnvelopeMo16093a == null) {
                        this.f14226h.mo15857c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        m16165p(sentryEnvelopeMo16093a, hint);
                        this.f14226h.mo15857c(SentryLevel.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    iLogger = this.f14226h;
                    aVar = new HintUtils.a() { // from class: io.sentry.P0
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f14215a.m16160k(file, (Retryable) obj);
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
            } catch (IOException e9) {
                this.f14226h.mo15856b(SentryLevel.ERROR, "Error processing envelope.", e9);
                iLogger = this.f14226h;
                aVar = new HintUtils.a() { // from class: io.sentry.P0
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f14215a.m16160k(file, (Retryable) obj);
                    }
                };
            }
            HintUtils.m18553q(hint, Retryable.class, iLogger, aVar);
        } catch (Throwable th3) {
            HintUtils.m18553q(hint, Retryable.class, this.f14226h, new HintUtils.a() { // from class: io.sentry.P0
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f14215a.m16160k(file, (Retryable) obj);
                }
            });
            throw th3;
        }
    }

    /* JADX INFO: renamed from: i */
    public final TracesSamplingDecision m16159i(TraceContext traceContext) {
        String strM16267a;
        if (traceContext != null && (strM16267a = traceContext.m16267a()) != null) {
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(strM16267a));
                if (SampleRateUtils.m18589e(dValueOf, false)) {
                    return new TracesSamplingDecision(Boolean.TRUE, dValueOf);
                }
                this.f14226h.mo15857c(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", strM16267a);
            } catch (Exception unused) {
                this.f14226h.mo15857c(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", strM16267a);
            }
        }
        return new TracesSamplingDecision(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m16160k(File file, Retryable retryable) {
        if (retryable.mo16709a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            this.f14226h.mo15857c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e9) {
            this.f14226h.mo15855a(SentryLevel.ERROR, e9, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m16161l(SentryEnvelopeItem sentryEnvelopeItem, int i9) {
        this.f14226h.mo15857c(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i9), sentryEnvelopeItem.m16377F().m16389b());
    }

    /* JADX INFO: renamed from: m */
    public final void m16162m(int i9) {
        this.f14226h.mo15857c(SentryLevel.DEBUG, "Item %d is being captured.", Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: n */
    public final void m16163n(SentryId sentryId) {
        this.f14226h.mo15857c(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", sentryId);
    }

    /* JADX INFO: renamed from: o */
    public final void m16164o(SentryEnvelope sentryEnvelope, SentryId sentryId, int i9) {
        this.f14226h.mo15857c(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i9), sentryEnvelope.m15865b().m15888a(), sentryId);
    }

    /* JADX INFO: renamed from: p */
    public final void m16165p(SentryEnvelope sentryEnvelope, Hint hint) {
        Object objM18543g;
        this.f14226h.mo15857c(SentryLevel.DEBUG, "Processing Envelope with %d item(s)", Integer.valueOf(CollectionUtils.m18528f(sentryEnvelope.m15866c())));
        int i9 = 0;
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m15866c()) {
            i9++;
            if (sentryEnvelopeItem.m16377F() == null) {
                this.f14226h.mo15857c(SentryLevel.ERROR, "Item %d has no header", Integer.valueOf(i9));
            } else if (SentryItemType.Event.equals(sentryEnvelopeItem.m16377F().m16389b())) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m16376E()), f14222i));
                    try {
                        SentryEvent sentryEvent = (SentryEvent) this.f14225g.mo16001c(bufferedReader, SentryEvent.class);
                        if (sentryEvent == null) {
                            m16161l(sentryEnvelopeItem, i9);
                        } else {
                            if (sentryEvent.m18499L() != null) {
                                HintUtils.m18555s(hint, sentryEvent.m18499L().m17983e());
                            }
                            if (sentryEnvelope.m15865b().m15888a() == null || sentryEnvelope.m15865b().m15888a().equals(sentryEvent.m18494G())) {
                                this.f14223e.mo16039z(sentryEvent, hint);
                                m16162m(i9);
                                if (!m16166q(hint)) {
                                    m16163n(sentryEvent.m18494G());
                                    bufferedReader.close();
                                    return;
                                }
                            } else {
                                m16164o(sentryEnvelope, sentryEvent.m18494G(), i9);
                                bufferedReader.close();
                            }
                        }
                        bufferedReader.close();
                        objM18543g = HintUtils.m18543g(hint);
                        if (!(objM18543g instanceof SubmissionResult) && !((SubmissionResult) objM18543g).mo16713f()) {
                            this.f14226h.mo15857c(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", Integer.valueOf(i9));
                            return;
                        }
                        HintUtils.m18551o(hint, Resettable.class, new HintUtils.a() { // from class: io.sentry.Q0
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
                    this.f14226h.mo15856b(SentryLevel.ERROR, "Item failed to process.", th3);
                }
            } else {
                if (SentryItemType.Transaction.equals(sentryEnvelopeItem.m16377F().m16389b())) {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m16376E()), f14222i));
                        try {
                            SentryTransaction sentryTransaction = (SentryTransaction) this.f14225g.mo16001c(bufferedReader2, SentryTransaction.class);
                            if (sentryTransaction == null) {
                                m16161l(sentryEnvelopeItem, i9);
                            } else if (sentryEnvelope.m15865b().m15888a() == null || sentryEnvelope.m15865b().m15888a().equals(sentryTransaction.m18494G())) {
                                TraceContext traceContextM15890c = sentryEnvelope.m15865b().m15890c();
                                if (sentryTransaction.m18490C().m17804e() != null) {
                                    sentryTransaction.m18490C().m17804e().m16089n(m16159i(traceContextM15890c));
                                }
                                this.f14223e.m16137r(sentryTransaction, traceContextM15890c, hint);
                                m16162m(i9);
                                if (!m16166q(hint)) {
                                    m16163n(sentryTransaction.m18494G());
                                    bufferedReader2.close();
                                    return;
                                }
                            } else {
                                m16164o(sentryEnvelope, sentryTransaction.m18494G(), i9);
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
                        this.f14226h.mo15856b(SentryLevel.ERROR, "Item failed to process.", th6);
                    }
                } else {
                    this.f14223e.mo16029m(new SentryEnvelope(sentryEnvelope.m15865b().m15888a(), sentryEnvelope.m15865b().m15889b(), sentryEnvelopeItem), hint);
                    this.f14226h.mo15857c(SentryLevel.DEBUG, "%s item %d is being captured.", sentryEnvelopeItem.m16377F().m16389b().getItemType(), Integer.valueOf(i9));
                    if (!m16166q(hint)) {
                        this.f14226h.mo15857c(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", sentryEnvelopeItem.m16377F().m16389b().getItemType());
                        return;
                    }
                }
                objM18543g = HintUtils.m18543g(hint);
                if (!(objM18543g instanceof SubmissionResult)) {
                }
                HintUtils.m18551o(hint, Resettable.class, new HintUtils.a() { // from class: io.sentry.Q0
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        ((Resettable) obj).reset();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m16166q(Hint hint) {
        Object objM18543g = HintUtils.m18543g(hint);
        if (objM18543g instanceof Flushable) {
            return ((Flushable) objM18543g).mo16712e();
        }
        LogUtils.m18565a(Flushable.class, objM18543g, this.f14226h);
        return true;
    }
}
