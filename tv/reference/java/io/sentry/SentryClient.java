package io.sentry;

import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.Backfillable;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.TransactionEnd;
import io.sentry.metrics.EncodedMetrics;
import io.sentry.metrics.IMetricsClient;
import io.sentry.metrics.NoopMetricsAggregator;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.ITransport;
import io.sentry.transport.RateLimiter;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import io.sentry.util.Random3;
import io.sentry.util.SentryRandom;
import io.sentry.util.TracingUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.x1, reason: use source file name */
/* JADX INFO: compiled from: SentryClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryClient implements ISentryClient, IMetricsClient {

    /* JADX INFO: renamed from: b */
    public final SentryOptions f16096b;

    /* JADX INFO: renamed from: c */
    public final ITransport f16097c;

    /* JADX INFO: renamed from: e */
    public final IMetricsAggregator f16099e;

    /* JADX INFO: renamed from: d */
    public final b f16098d = new b();

    /* JADX INFO: renamed from: a */
    public boolean f16095a = true;

    /* JADX INFO: renamed from: io.sentry.x1$b */
    /* JADX INFO: compiled from: SentryClient.java */
    public static final class b implements Comparator<Breadcrumb> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
            return breadcrumb.m17519k().compareTo(breadcrumb2.m17519k());
        }
    }

    public SentryClient(SentryOptions sentryOptions) {
        this.f16096b = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required.");
        ITransportFactory transportFactory = sentryOptions.getTransportFactory();
        if (transportFactory instanceof NoOpTransportFactory) {
            transportFactory = new AsyncHttpTransportFactory();
            sentryOptions.setTransportFactory(transportFactory);
        }
        this.f16097c = transportFactory.mo16075a(sentryOptions, new RequestDetailsResolver(sentryOptions).m17370a());
        this.f16099e = sentryOptions.isEnableMetrics() ? new MetricsAggregator(sentryOptions, this) : NoopMetricsAggregator.m17697f();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m18706A(SentryEvent sentryEvent, Hint hint, Session session) {
        if (session == null) {
            this.f16096b.getLogger().mo15857c(SentryLevel.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String strMo16496g = null;
        Session.b bVar = sentryEvent.m16424x0() ? Session.b.Crashed : null;
        boolean z9 = Session.b.Crashed == bVar || sentryEvent.m16425y0();
        String str = (sentryEvent.m18498K() == null || sentryEvent.m18498K().m17962l() == null || !sentryEvent.m18498K().m17962l().containsKey("user-agent")) ? null : sentryEvent.m18498K().m17962l().get("user-agent");
        Object objM18543g = HintUtils.m18543g(hint);
        if (objM18543g instanceof AbnormalExit) {
            strMo16496g = ((AbnormalExit) objM18543g).mo16496g();
            bVar = Session.b.Abnormal;
        }
        if (session.m15995q(bVar, str, z9, strMo16496g) && session.m15991m()) {
            session.m15981c();
        }
    }

    /* JADX INFO: renamed from: B */
    public final SentryEvent m18707B(SentryEvent sentryEvent, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            try {
                boolean z9 = eventProcessor instanceof BackfillingEventProcessor;
                boolean zM18544h = HintUtils.m18544h(hint, Backfillable.class);
                if (zM18544h && z9) {
                    sentryEvent = eventProcessor.mo16564i(sentryEvent, hint);
                } else if (!zM18544h && !z9) {
                    sentryEvent = eventProcessor.mo16564i(sentryEvent, hint);
                }
            } catch (Throwable th) {
                this.f16096b.getLogger().mo15855a(SentryLevel.ERROR, th, "An exception occurred while processing event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                this.f16096b.getLogger().mo15857c(SentryLevel.DEBUG, "Event was dropped by a processor: %s", eventProcessor.getClass().getName());
                this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
                break;
            }
        }
        return sentryEvent;
    }

    /* JADX INFO: renamed from: C */
    public final SentryReplayEvent m18708C(SentryReplayEvent sentryReplayEvent, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            try {
                sentryReplayEvent = eventProcessor.mo16675f(sentryReplayEvent, hint);
            } catch (Throwable th) {
                this.f16096b.getLogger().mo15855a(SentryLevel.ERROR, th, "An exception occurred while processing replay event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryReplayEvent == null) {
                this.f16096b.getLogger().mo15857c(SentryLevel.DEBUG, "Replay event was dropped by a processor: %s", eventProcessor.getClass().getName());
                this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.EVENT_PROCESSOR, DataCategory.Replay);
                break;
            }
        }
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: D */
    public final SentryTransaction m18709D(SentryTransaction sentryTransaction, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            int size = sentryTransaction.m18107q0().size();
            try {
                sentryTransaction = eventProcessor.mo16568m(sentryTransaction, hint);
            } catch (Throwable th) {
                this.f16096b.getLogger().mo15855a(SentryLevel.ERROR, th, "An exception occurred while processing transaction by processor: %s", eventProcessor.getClass().getName());
            }
            int size2 = sentryTransaction == null ? 0 : sentryTransaction.m18107q0().size();
            if (sentryTransaction == null) {
                this.f16096b.getLogger().mo15857c(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", eventProcessor.getClass().getName());
                IClientReportRecorder clientReportRecorder = this.f16096b.getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.EVENT_PROCESSOR;
                clientReportRecorder.mo17445a(discardReason, DataCategory.Transaction);
                this.f16096b.getClientReportRecorder().mo17447c(discardReason, DataCategory.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i9 = size - size2;
                this.f16096b.getLogger().mo15857c(SentryLevel.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i9), eventProcessor.getClass().getName());
                this.f16096b.getClientReportRecorder().mo17447c(DiscardReason.EVENT_PROCESSOR, DataCategory.Span, i9);
            }
        }
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m18710E() {
        Random3 random3M18594a = this.f16096b.getSampleRate() == null ? null : SentryRandom.m18594a();
        return this.f16096b.getSampleRate() == null || random3M18594a == null || this.f16096b.getSampleRate().doubleValue() >= random3M18594a.m18583c();
    }

    /* JADX INFO: renamed from: F */
    public final SentryId m18711F(SentryEnvelope sentryEnvelope, Hint hint) {
        SentryOptions.c beforeEnvelopeCallback = this.f16096b.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                beforeEnvelopeCallback.mo16189f(sentryEnvelope, hint);
            } catch (Throwable th) {
                this.f16096b.getLogger().mo15856b(SentryLevel.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        if (hint == null) {
            this.f16097c.m18438t0(sentryEnvelope);
        } else {
            this.f16097c.mo18402Q(sentryEnvelope, hint);
        }
        SentryId sentryIdM15888a = sentryEnvelope.m15865b().m15888a();
        return sentryIdM15888a != null ? sentryIdM15888a : SentryId.f15745i;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m18712G(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m18557u(hint)) {
            return true;
        }
        this.f16096b.getLogger().mo15857c(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", sentryBaseEvent.m18494G());
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m18713H(Session session, Session session2) {
        if (session2 == null) {
            return false;
        }
        if (session == null) {
            return true;
        }
        Session.b bVarM15990l = session2.m15990l();
        Session.b bVar = Session.b.Crashed;
        if (bVarM15990l != bVar || session.m15990l() == bVar) {
            return session2.m15983e() > 0 && session.m15983e() <= 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final void m18714I(SentryBaseEvent sentryBaseEvent, Collection<Breadcrumb> collection) {
        List<Breadcrumb> listM18489B = sentryBaseEvent.m18489B();
        if (listM18489B == null || collection.isEmpty()) {
            return;
        }
        listM18489B.addAll(collection);
        Collections.sort(listM18489B, this.f16098d);
    }

    /* JADX INFO: renamed from: J */
    public Session m18715J(final SentryEvent sentryEvent, final Hint hint, IScope iScope) {
        if (HintUtils.m18557u(hint)) {
            if (iScope != null) {
                return iScope.mo16220o(new Scope2.b() { // from class: io.sentry.w1
                    @Override // io.sentry.Scope2.b
                    /* JADX INFO: renamed from: a */
                    public final void mo17532a(Session session) {
                        this.f16088a.m18706A(sentryEvent, hint, session);
                    }
                });
            }
            this.f16096b.getLogger().mo15857c(SentryLevel.INFO, "Scope is null on client.captureEvent", new Object[0]);
        }
        return null;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: a */
    public void mo16301a(Session session, Hint hint) {
        Objects.m18574c(session, "Session is required.");
        if (session.m15986h() == null || session.m15986h().isEmpty()) {
            this.f16096b.getLogger().mo15857c(SentryLevel.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            mo16309m(SentryEnvelope.m15864a(this.f16096b.getSerializer(), session, this.f16096b.getSdkVersion()), hint);
        } catch (IOException e9) {
            this.f16096b.getLogger().mo15856b(SentryLevel.ERROR, "Failed to capture session.", e9);
        }
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: b */
    public void mo16302b(boolean z9) {
        long shutdownTimeoutMillis;
        this.f16096b.getLogger().mo15857c(SentryLevel.INFO, "Closing SentryClient.", new Object[0]);
        try {
            this.f16099e.close();
        } catch (IOException e9) {
            this.f16096b.getLogger().mo15856b(SentryLevel.WARNING, "Failed to close the metrics aggregator.", e9);
        }
        if (z9) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = this.f16096b.getShutdownTimeoutMillis();
            } catch (IOException e10) {
                this.f16096b.getLogger().mo15856b(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", e10);
            }
        }
        mo16306g(shutdownTimeoutMillis);
        this.f16097c.mo18403b(z9);
        for (EventProcessor eventProcessor : this.f16096b.getEventProcessors()) {
            if (eventProcessor instanceof Closeable) {
                try {
                    ((Closeable) eventProcessor).close();
                } catch (IOException e11) {
                    this.f16096b.getLogger().mo15857c(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, e11);
                }
            }
        }
        this.f16095a = false;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: c */
    public SentryId mo16303c(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        TraceContext traceContextMo15926b;
        Objects.m18574c(sentryReplayEvent, "SessionReplay is required.");
        if (hint == null) {
            hint = new Hint();
        }
        if (m18712G(sentryReplayEvent, hint)) {
            m18719q(sentryReplayEvent, iScope);
        }
        ILogger logger = this.f16096b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "Capturing session replay: %s", sentryReplayEvent.m18494G());
        SentryId sentryId = SentryId.f15745i;
        SentryId sentryIdM18494G = sentryReplayEvent.m18494G() != null ? sentryReplayEvent.m18494G() : sentryId;
        SentryReplayEvent sentryReplayEventM18708C = m18708C(sentryReplayEvent, hint, this.f16096b.getEventProcessors());
        if (sentryReplayEventM18708C != null && (sentryReplayEventM18708C = m18723u(sentryReplayEventM18708C, hint)) == null) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Event was dropped by beforeSendReplay", new Object[0]);
            this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.BEFORE_SEND, DataCategory.Replay);
        }
        if (sentryReplayEventM18708C == null) {
            return sentryId;
        }
        if (iScope != null) {
            try {
                ITransaction iTransactionMo16216k = iScope.mo16216k();
                traceContextMo15926b = iTransactionMo16216k != null ? iTransactionMo16216k.mo15926b() : TracingUtils.m18610g(iScope, this.f16096b).m16319i();
            } catch (IOException e9) {
                this.f16096b.getLogger().mo15855a(SentryLevel.WARNING, e9, "Capturing event %s failed.", sentryIdM18494G);
                return SentryId.f15745i;
            }
        } else {
            traceContextMo15926b = null;
        }
        SentryEnvelope sentryEnvelopeM18721s = m18721s(sentryReplayEventM18708C, hint.m15873f(), traceContextMo15926b, HintUtils.m18544h(hint, Backfillable.class));
        hint.m15869b();
        this.f16097c.mo18402Q(sentryEnvelopeM18721s, hint);
        return sentryIdM18494G;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: d */
    public RateLimiter mo16304d() {
        return this.f16097c.mo18404d();
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: e */
    public boolean mo16305e() {
        return this.f16097c.mo18405e();
    }

    @Override // io.sentry.metrics.IMetricsClient
    /* JADX INFO: renamed from: f */
    public SentryId mo17683f(EncodedMetrics encodedMetrics) {
        SentryId sentryIdM16310o = m16310o(new SentryEnvelope(new SentryEnvelopeHeader(new SentryId(), this.f16096b.getSdkVersion(), null), Collections.singleton(SentryEnvelopeItem.m16374z(encodedMetrics))));
        return sentryIdM16310o != null ? sentryIdM16310o : SentryId.f15745i;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: g */
    public void mo16306g(long j9) {
        this.f16097c.mo18406g(j9);
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: h */
    public SentryId mo16307h(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData) {
        SentryTransaction sentryTransactionM18709D;
        Objects.m18574c(sentryTransaction, "Transaction is required.");
        Hint hint2 = hint == null ? new Hint() : hint;
        if (m18712G(sentryTransaction, hint2)) {
            m18716l(iScope, hint2);
        }
        ILogger logger = this.f16096b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "Capturing transaction: %s", sentryTransaction.m18494G());
        SentryId sentryId = SentryId.f15745i;
        SentryId sentryIdM18494G = sentryTransaction.m18494G() != null ? sentryTransaction.m18494G() : sentryId;
        if (m18712G(sentryTransaction, hint2)) {
            sentryTransactionM18709D = (SentryTransaction) m18717n(sentryTransaction, iScope);
            if (sentryTransactionM18709D != null && iScope != null) {
                sentryTransactionM18709D = m18709D(sentryTransactionM18709D, hint2, iScope.mo16204B());
            }
            if (sentryTransactionM18709D == null) {
                this.f16096b.getLogger().mo15857c(sentryLevel, "Transaction was dropped by applyScope", new Object[0]);
            }
        } else {
            sentryTransactionM18709D = sentryTransaction;
        }
        if (sentryTransactionM18709D != null) {
            sentryTransactionM18709D = m18709D(sentryTransactionM18709D, hint2, this.f16096b.getEventProcessors());
        }
        if (sentryTransactionM18709D == null) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Transaction was dropped by Event processors.", new Object[0]);
            return sentryId;
        }
        int size = sentryTransactionM18709D.m18107q0().size();
        SentryTransaction sentryTransactionM18724v = m18724v(sentryTransactionM18709D, hint2);
        int size2 = sentryTransactionM18724v == null ? 0 : sentryTransactionM18724v.m18107q0().size();
        if (sentryTransactionM18724v == null) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Transaction was dropped by beforeSendTransaction.", new Object[0]);
            IClientReportRecorder clientReportRecorder = this.f16096b.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BEFORE_SEND;
            clientReportRecorder.mo17445a(discardReason, DataCategory.Transaction);
            this.f16096b.getClientReportRecorder().mo17447c(discardReason, DataCategory.Span, size + 1);
            return sentryId;
        }
        if (size2 < size) {
            int i9 = size - size2;
            this.f16096b.getLogger().mo15857c(sentryLevel, "%d spans were dropped by beforeSendTransaction.", Integer.valueOf(i9));
            this.f16096b.getClientReportRecorder().mo17447c(DiscardReason.BEFORE_SEND, DataCategory.Span, i9);
        }
        try {
            SentryEnvelope sentryEnvelopeM18720r = m18720r(sentryTransactionM18724v, m18725w(m18727y(hint2)), null, traceContext, profilingTraceData);
            hint2.m15869b();
            return sentryEnvelopeM18720r != null ? m18711F(sentryEnvelopeM18720r, hint2) : sentryIdM18494G;
        } catch (SentryEnvelopeException | IOException e9) {
            this.f16096b.getLogger().mo15855a(SentryLevel.WARNING, e9, "Capturing transaction %s failed.", sentryIdM18494G);
            return SentryId.f15745i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0169  */
    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: i */
    public SentryId mo16308i(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        SentryEvent sentryEvent2;
        TraceContext traceContextMo15926b;
        TraceContext traceContext;
        Objects.m18574c(sentryEvent, "SentryEvent is required.");
        if (hint == null) {
            hint = new Hint();
        }
        if (m18712G(sentryEvent, hint)) {
            m18716l(iScope, hint);
        }
        ILogger logger = this.f16096b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo15857c(sentryLevel, "Capturing event: %s", sentryEvent.m18494G());
        Throwable thM18502O = sentryEvent.m18502O();
        if (thM18502O != null && this.f16096b.containsIgnoredExceptionForType(thM18502O)) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Event was dropped as the exception %s is ignored", thM18502O.getClass());
            this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return SentryId.f15745i;
        }
        if (m18712G(sentryEvent, hint) && (sentryEvent = m18718p(sentryEvent, iScope, hint)) == null) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Event was dropped by applyScope", new Object[0]);
            return SentryId.f15745i;
        }
        SentryEvent sentryEventM18707B = m18707B(sentryEvent, hint, this.f16096b.getEventProcessors());
        if (sentryEventM18707B != null && (sentryEventM18707B = m18722t(sentryEventM18707B, hint)) == null) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Event was dropped by beforeSend", new Object[0]);
            this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.BEFORE_SEND, DataCategory.Error);
        }
        if (sentryEventM18707B == null) {
            return SentryId.f15745i;
        }
        Session sessionMo16220o = iScope != null ? iScope.mo16220o(new Scope2.b() { // from class: io.sentry.v1
            @Override // io.sentry.Scope2.b
            /* JADX INFO: renamed from: a */
            public final void mo17532a(Session session) {
                SentryClient.m18705z(session);
            }
        }) : null;
        Session sessionM18715J = (sessionMo16220o == null || !sessionMo16220o.m15991m()) ? m18715J(sentryEventM18707B, hint, iScope) : null;
        if (m18710E()) {
            sentryEvent2 = sentryEventM18707B;
        } else {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Event %s was dropped due to sampling decision.", sentryEventM18707B.m18494G());
            this.f16096b.getClientReportRecorder().mo17445a(DiscardReason.SAMPLE_RATE, DataCategory.Error);
            sentryEvent2 = null;
        }
        boolean zM18713H = m18713H(sessionMo16220o, sessionM18715J);
        if (sentryEvent2 == null && !zM18713H) {
            this.f16096b.getLogger().mo15857c(sentryLevel, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
            return SentryId.f15745i;
        }
        SentryId sentryIdM18711F = SentryId.f15745i;
        if (sentryEvent2 != null && sentryEvent2.m18494G() != null) {
            sentryIdM18711F = sentryEvent2.m18494G();
        }
        boolean zM18544h = HintUtils.m18544h(hint, Backfillable.class);
        if (sentryEvent2 != null && !zM18544h && (sentryEvent2.m16425y0() || sentryEvent2.m16424x0())) {
            this.f16096b.getReplayController().mo15887i(Boolean.valueOf(sentryEvent2.m16424x0()));
        }
        try {
            if (zM18544h) {
                if (sentryEvent2 != null) {
                    traceContextMo15926b = Baggage.m17470b(sentryEvent2, this.f16096b).m17483H();
                    traceContext = traceContextMo15926b;
                } else {
                    traceContext = null;
                }
            } else if (iScope != null) {
                ITransaction iTransactionMo16216k = iScope.mo16216k();
                traceContextMo15926b = iTransactionMo16216k != null ? iTransactionMo16216k.mo15926b() : TracingUtils.m18610g(iScope, this.f16096b).m16319i();
                traceContext = traceContextMo15926b;
            } else {
                traceContext = null;
            }
            SentryEnvelope sentryEnvelopeM18720r = m18720r(sentryEvent2, sentryEvent2 != null ? m18727y(hint) : null, sessionM18715J, traceContext, null);
            hint.m15869b();
            if (sentryEnvelopeM18720r != null) {
                sentryIdM18711F = m18711F(sentryEnvelopeM18720r, hint);
            }
        } catch (SentryEnvelopeException e9) {
            e = e9;
            this.f16096b.getLogger().mo15855a(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryIdM18711F);
            sentryIdM18711F = SentryId.f15745i;
        } catch (IOException e10) {
            e = e10;
            this.f16096b.getLogger().mo15855a(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryIdM18711F);
            sentryIdM18711F = SentryId.f15745i;
        }
        if (iScope != null) {
            m18726x(iScope, hint);
        }
        return sentryIdM18711F;
    }

    /* JADX INFO: renamed from: l */
    public final void m18716l(IScope iScope, Hint hint) {
        if (iScope != null) {
            hint.m15868a(iScope.mo16224s());
        }
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: m */
    public SentryId mo16309m(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m18574c(sentryEnvelope, "SentryEnvelope is required.");
        if (hint == null) {
            hint = new Hint();
        }
        try {
            hint.m15869b();
            return m18711F(sentryEnvelope, hint);
        } catch (IOException e9) {
            this.f16096b.getLogger().mo15856b(SentryLevel.ERROR, "Failed to capture envelope.", e9);
            return SentryId.f15745i;
        }
    }

    /* JADX INFO: renamed from: n */
    public final <T extends SentryBaseEvent> T m18717n(T t9, IScope iScope) {
        if (iScope != null) {
            if (t9.m18498K() == null) {
                t9.m18514a0(iScope.mo16203A());
            }
            if (t9.m18504Q() == null) {
                t9.m18519f0(iScope.mo16231z());
            }
            if (t9.m18501N() == null) {
                t9.m18518e0(new HashMap(iScope.mo16223r()));
            } else {
                for (Map.Entry<String, String> entry : iScope.mo16223r().entrySet()) {
                    if (!t9.m18501N().containsKey(entry.getKey())) {
                        t9.m18501N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (t9.m18489B() == null) {
                t9.m18505R(new ArrayList(iScope.mo16212g()));
            } else {
                m18714I(t9, iScope.mo16212g());
            }
            if (t9.m18495H() == null) {
                t9.m18511X(new HashMap(iScope.getExtras()));
            } else {
                for (Map.Entry<String, Object> entry2 : iScope.getExtras().entrySet()) {
                    if (!t9.m18495H().containsKey(entry2.getKey())) {
                        t9.m18495H().put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            Contexts contextsM18490C = t9.m18490C();
            for (Map.Entry<String, Object> entry3 : new Contexts(iScope.mo16225t()).entrySet()) {
                if (!contextsM18490C.containsKey(entry3.getKey())) {
                    contextsM18490C.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return t9;
    }

    /* JADX INFO: renamed from: p */
    public final SentryEvent m18718p(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        if (iScope == null) {
            return sentryEvent;
        }
        m18717n(sentryEvent, iScope);
        if (sentryEvent.m16422v0() == null) {
            sentryEvent.m16414G0(iScope.mo16205C());
        }
        if (sentryEvent.m16417q0() == null) {
            sentryEvent.m16408A0(iScope.mo16230y());
        }
        if (iScope.getLevel() != null) {
            sentryEvent.m16409B0(iScope.getLevel());
        }
        ISpan iSpanMo16214i = iScope.mo16214i();
        if (sentryEvent.m18490C().m17804e() == null) {
            if (iSpanMo16214i == null) {
                sentryEvent.m18490C().m17812m(TransactionContext.m16381q(iScope.mo16218m()));
            } else {
                sentryEvent.m18490C().m17812m(iSpanMo16214i.mo15950q());
            }
        }
        return m18707B(sentryEvent, hint, iScope.mo16204B());
    }

    /* JADX INFO: renamed from: q */
    public final SentryReplayEvent m18719q(SentryReplayEvent sentryReplayEvent, IScope iScope) {
        if (iScope != null) {
            if (sentryReplayEvent.m18498K() == null) {
                sentryReplayEvent.m18514a0(iScope.mo16203A());
            }
            if (sentryReplayEvent.m18504Q() == null) {
                sentryReplayEvent.m18519f0(iScope.mo16231z());
            }
            if (sentryReplayEvent.m18501N() == null) {
                sentryReplayEvent.m18518e0(new HashMap(iScope.mo16223r()));
            } else {
                for (Map.Entry<String, String> entry : iScope.mo16223r().entrySet()) {
                    if (!sentryReplayEvent.m18501N().containsKey(entry.getKey())) {
                        sentryReplayEvent.m18501N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Contexts contextsM18490C = sentryReplayEvent.m18490C();
            for (Map.Entry<String, Object> entry2 : new Contexts(iScope.mo16225t()).entrySet()) {
                if (!contextsM18490C.containsKey(entry2.getKey())) {
                    contextsM18490C.put(entry2.getKey(), entry2.getValue());
                }
            }
            ISpan iSpanMo16214i = iScope.mo16214i();
            if (sentryReplayEvent.m18490C().m17804e() == null) {
                if (iSpanMo16214i == null) {
                    sentryReplayEvent.m18490C().m17812m(TransactionContext.m16381q(iScope.mo16218m()));
                } else {
                    sentryReplayEvent.m18490C().m17812m(iSpanMo16214i.mo15950q());
                }
            }
        }
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: r */
    public final SentryEnvelope m18720r(SentryBaseEvent sentryBaseEvent, List<Attachment> list, Session session, TraceContext traceContext, ProfilingTraceData profilingTraceData) {
        SentryId sentryId;
        ArrayList arrayList = new ArrayList();
        if (sentryBaseEvent != null) {
            arrayList.add(SentryEnvelopeItem.m16373y(this.f16096b.getSerializer(), sentryBaseEvent));
            sentryId = sentryBaseEvent.m18494G();
        } else {
            sentryId = null;
        }
        if (session != null) {
            arrayList.add(SentryEnvelopeItem.m16326C(this.f16096b.getSerializer(), session));
        }
        if (profilingTraceData != null) {
            arrayList.add(SentryEnvelopeItem.m16324A(profilingTraceData, this.f16096b.getMaxTraceFileSize(), this.f16096b.getSerializer()));
            if (sentryId == null) {
                sentryId = new SentryId(profilingTraceData.m16260B());
            }
        }
        if (list != null) {
            Iterator<Attachment> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SentryEnvelopeItem.m16371w(this.f16096b.getSerializer(), this.f16096b.getLogger(), it.next(), this.f16096b.getMaxAttachmentSize()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new SentryEnvelope(new SentryEnvelopeHeader(sentryId, this.f16096b.getSdkVersion(), traceContext), arrayList);
    }

    /* JADX INFO: renamed from: s */
    public final SentryEnvelope m18721s(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, TraceContext traceContext, boolean z9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(SentryEnvelopeItem.m16325B(this.f16096b.getSerializer(), this.f16096b.getLogger(), sentryReplayEvent, replayRecording, z9));
        return new SentryEnvelope(new SentryEnvelopeHeader(sentryReplayEvent.m18494G(), this.f16096b.getSdkVersion(), traceContext), arrayList);
    }

    /* JADX INFO: renamed from: t */
    public final SentryEvent m18722t(SentryEvent sentryEvent, Hint hint) {
        SentryOptions.d beforeSend = this.f16096b.getBeforeSend();
        if (beforeSend == null) {
            return sentryEvent;
        }
        try {
            return beforeSend.mo18123a(sentryEvent, hint);
        } catch (Throwable th) {
            this.f16096b.getLogger().mo15856b(SentryLevel.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final SentryReplayEvent m18723u(SentryReplayEvent sentryReplayEvent, Hint hint) {
        this.f16096b.getBeforeSendReplay();
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: v */
    public final SentryTransaction m18724v(SentryTransaction sentryTransaction, Hint hint) {
        this.f16096b.getBeforeSendTransaction();
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: w */
    public final List<Attachment> m18725w(List<Attachment> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Attachment attachment : list) {
            if (attachment.m17357j()) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public final void m18726x(IScope iScope, Hint hint) {
        ITransaction iTransactionMo16216k = iScope.mo16216k();
        if (iTransactionMo16216k == null || !HintUtils.m18544h(hint, TransactionEnd.class)) {
            return;
        }
        Object objM18543g = HintUtils.m18543g(hint);
        if (!(objM18543g instanceof DiskFlushNotification)) {
            iTransactionMo16216k.mo15932e(SpanStatus.ABORTED, false, null);
        } else {
            ((DiskFlushNotification) objM18543g).mo16202h(iTransactionMo16216k.mo15947n());
            iTransactionMo16216k.mo15932e(SpanStatus.ABORTED, false, hint);
        }
    }

    /* JADX INFO: renamed from: y */
    public final List<Attachment> m18727y(Hint hint) {
        List<Attachment> listM15872e = hint.m15872e();
        Attachment attachmentM15874g = hint.m15874g();
        if (attachmentM15874g != null) {
            listM15872e.add(attachmentM15874g);
        }
        Attachment attachmentM15876i = hint.m15876i();
        if (attachmentM15876i != null) {
            listM15872e.add(attachmentM15876i);
        }
        Attachment attachmentM15875h = hint.m15875h();
        if (attachmentM15875h != null) {
            listM15872e.add(attachmentM15875h);
        }
        return listM15872e;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m18705z(Session session) {
    }
}
