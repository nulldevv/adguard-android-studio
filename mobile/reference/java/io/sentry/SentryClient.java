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
import io.sentry.util.Random;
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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryClient implements ISentryClient, IMetricsClient {

    /* JADX INFO: renamed from: b */
    public final SentryOptions f35948b;

    /* JADX INFO: renamed from: c */
    public final ITransport f35949c;

    /* JADX INFO: renamed from: e */
    public final IMetricsAggregator f35951e;

    /* JADX INFO: renamed from: d */
    public final b f35950d = new b();

    /* JADX INFO: renamed from: a */
    public boolean f35947a = true;

    /* JADX INFO: renamed from: io.sentry.x1$b */
    /* JADX INFO: compiled from: SentryClient.java */
    public static final class b implements Comparator<Breadcrumb> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
            return breadcrumb.m31699k().compareTo(breadcrumb2.m31699k());
        }
    }

    public SentryClient(SentryOptions sentryOptions) {
        this.f35948b = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required.");
        ITransportFactory transportFactory = sentryOptions.getTransportFactory();
        if (transportFactory instanceof NoOpTransportFactory) {
            transportFactory = new AsyncHttpTransportFactory();
            sentryOptions.setTransportFactory(transportFactory);
        }
        this.f35949c = transportFactory.mo30255a(sentryOptions, new RequestDetailsResolver(sentryOptions).m31550a());
        this.f35951e = sentryOptions.isEnableMetrics() ? new MetricsAggregator(sentryOptions, this) : NoopMetricsAggregator.m31877f();
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m32886A(SentryEvent sentryEvent, Hint hint, Session session) {
        if (session == null) {
            this.f35948b.getLogger().mo30037c(SentryLevel.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String strMo30676g = null;
        Session.b bVar = sentryEvent.m30604x0() ? Session.b.Crashed : null;
        boolean z9 = Session.b.Crashed == bVar || sentryEvent.m30605y0();
        String str = (sentryEvent.m32678K() == null || sentryEvent.m32678K().m32142l() == null || !sentryEvent.m32678K().m32142l().containsKey("user-agent")) ? null : sentryEvent.m32678K().m32142l().get("user-agent");
        Object objM32723g = HintUtils.m32723g(hint);
        if (objM32723g instanceof AbnormalExit) {
            strMo30676g = ((AbnormalExit) objM32723g).mo30676g();
            bVar = Session.b.Abnormal;
        }
        if (session.m30175q(bVar, str, z9, strMo30676g) && session.m30171m()) {
            session.m30161c();
        }
    }

    /* JADX INFO: renamed from: B */
    public final SentryEvent m32887B(SentryEvent sentryEvent, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            try {
                boolean z9 = eventProcessor instanceof BackfillingEventProcessor;
                boolean zM32724h = HintUtils.m32724h(hint, Backfillable.class);
                if (zM32724h && z9) {
                    sentryEvent = eventProcessor.mo30744i(sentryEvent, hint);
                } else if (!zM32724h && !z9) {
                    sentryEvent = eventProcessor.mo30744i(sentryEvent, hint);
                }
            } catch (Throwable th) {
                this.f35948b.getLogger().mo30035a(SentryLevel.ERROR, th, "An exception occurred while processing event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                this.f35948b.getLogger().mo30037c(SentryLevel.DEBUG, "Event was dropped by a processor: %s", eventProcessor.getClass().getName());
                this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
                break;
            }
        }
        return sentryEvent;
    }

    /* JADX INFO: renamed from: C */
    public final SentryReplayEvent m32888C(SentryReplayEvent sentryReplayEvent, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            try {
                sentryReplayEvent = eventProcessor.mo30855f(sentryReplayEvent, hint);
            } catch (Throwable th) {
                this.f35948b.getLogger().mo30035a(SentryLevel.ERROR, th, "An exception occurred while processing replay event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryReplayEvent == null) {
                this.f35948b.getLogger().mo30037c(SentryLevel.DEBUG, "Replay event was dropped by a processor: %s", eventProcessor.getClass().getName());
                this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.EVENT_PROCESSOR, DataCategory.Replay);
                break;
            }
        }
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: D */
    public final SentryTransaction m32889D(SentryTransaction sentryTransaction, Hint hint, List<EventProcessor> list) {
        for (EventProcessor eventProcessor : list) {
            int size = sentryTransaction.m32287q0().size();
            try {
                sentryTransaction = eventProcessor.mo30749n(sentryTransaction, hint);
            } catch (Throwable th) {
                this.f35948b.getLogger().mo30035a(SentryLevel.ERROR, th, "An exception occurred while processing transaction by processor: %s", eventProcessor.getClass().getName());
            }
            int size2 = sentryTransaction == null ? 0 : sentryTransaction.m32287q0().size();
            if (sentryTransaction == null) {
                this.f35948b.getLogger().mo30037c(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", eventProcessor.getClass().getName());
                IClientReportRecorder clientReportRecorder = this.f35948b.getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.EVENT_PROCESSOR;
                clientReportRecorder.mo31625a(discardReason, DataCategory.Transaction);
                this.f35948b.getClientReportRecorder().mo31627c(discardReason, DataCategory.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i10 = size - size2;
                this.f35948b.getLogger().mo30037c(SentryLevel.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i10), eventProcessor.getClass().getName());
                this.f35948b.getClientReportRecorder().mo31627c(DiscardReason.EVENT_PROCESSOR, DataCategory.Span, i10);
            }
        }
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m32890E() {
        Random randomM32774a = this.f35948b.getSampleRate() == null ? null : SentryRandom.m32774a();
        return this.f35948b.getSampleRate() == null || randomM32774a == null || this.f35948b.getSampleRate().doubleValue() >= randomM32774a.m32763c();
    }

    /* JADX INFO: renamed from: F */
    public final SentryId m32891F(SentryEnvelope sentryEnvelope, Hint hint) {
        SentryOptions.c beforeEnvelopeCallback = this.f35948b.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                beforeEnvelopeCallback.mo30369f(sentryEnvelope, hint);
            } catch (Throwable th) {
                this.f35948b.getLogger().mo30036b(SentryLevel.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        if (hint == null) {
            this.f35949c.m32618v0(sentryEnvelope);
        } else {
            this.f35949c.mo32582Q(sentryEnvelope, hint);
        }
        SentryId sentryIdM30068a = sentryEnvelope.m30045b().m30068a();
        return sentryIdM30068a != null ? sentryIdM30068a : SentryId.f35597i;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m32892G(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m32737u(hint)) {
            return true;
        }
        this.f35948b.getLogger().mo30037c(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", sentryBaseEvent.m32674G());
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m32893H(Session session, Session session2) {
        if (session2 == null) {
            return false;
        }
        if (session == null) {
            return true;
        }
        Session.b bVarM30170l = session2.m30170l();
        Session.b bVar = Session.b.Crashed;
        if (bVarM30170l != bVar || session.m30170l() == bVar) {
            return session2.m30163e() > 0 && session.m30163e() <= 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final void m32894I(SentryBaseEvent sentryBaseEvent, Collection<Breadcrumb> collection) {
        List<Breadcrumb> listM32669B = sentryBaseEvent.m32669B();
        if (listM32669B == null || collection.isEmpty()) {
            return;
        }
        listM32669B.addAll(collection);
        Collections.sort(listM32669B, this.f35950d);
    }

    /* JADX INFO: renamed from: J */
    public Session m32895J(final SentryEvent sentryEvent, final Hint hint, IScope iScope) {
        if (HintUtils.m32737u(hint)) {
            if (iScope != null) {
                return iScope.mo30400o(new Scope2.b() { // from class: io.sentry.w1
                    @Override // io.sentry.Scope2.b
                    /* JADX INFO: renamed from: a */
                    public final void mo31712a(Session session) {
                        this.f35940a.m32886A(sentryEvent, hint, session);
                    }
                });
            }
            this.f35948b.getLogger().mo30037c(SentryLevel.INFO, "Scope is null on client.captureEvent", new Object[0]);
        }
        return null;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: a */
    public void mo30481a(Session session, Hint hint) {
        Objects.m32754c(session, "Session is required.");
        if (session.m30166h() == null || session.m30166h().isEmpty()) {
            this.f35948b.getLogger().mo30037c(SentryLevel.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            mo30489m(SentryEnvelope.m30044a(this.f35948b.getSerializer(), session, this.f35948b.getSdkVersion()), hint);
        } catch (IOException e10) {
            this.f35948b.getLogger().mo30036b(SentryLevel.ERROR, "Failed to capture session.", e10);
        }
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: b */
    public void mo30482b(boolean z9) {
        long shutdownTimeoutMillis;
        this.f35948b.getLogger().mo30037c(SentryLevel.INFO, "Closing SentryClient.", new Object[0]);
        try {
            this.f35951e.close();
        } catch (IOException e10) {
            this.f35948b.getLogger().mo30036b(SentryLevel.WARNING, "Failed to close the metrics aggregator.", e10);
        }
        if (z9) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = this.f35948b.getShutdownTimeoutMillis();
            } catch (IOException e11) {
                this.f35948b.getLogger().mo30036b(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", e11);
            }
        }
        mo30486g(shutdownTimeoutMillis);
        this.f35949c.mo32583b(z9);
        for (EventProcessor eventProcessor : this.f35948b.getEventProcessors()) {
            if (eventProcessor instanceof Closeable) {
                try {
                    ((Closeable) eventProcessor).close();
                } catch (IOException e12) {
                    this.f35948b.getLogger().mo30037c(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, e12);
                }
            }
        }
        this.f35947a = false;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: c */
    public SentryId mo30483c(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        TraceContext traceContextMo30106b;
        Objects.m32754c(sentryReplayEvent, "SessionReplay is required.");
        if (hint == null) {
            hint = new Hint();
        }
        if (m32892G(sentryReplayEvent, hint)) {
            m32899q(sentryReplayEvent, iScope);
        }
        ILogger logger = this.f35948b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "Capturing session replay: %s", sentryReplayEvent.m32674G());
        SentryId sentryId = SentryId.f35597i;
        SentryId sentryIdM32674G = sentryReplayEvent.m32674G() != null ? sentryReplayEvent.m32674G() : sentryId;
        SentryReplayEvent sentryReplayEventM32888C = m32888C(sentryReplayEvent, hint, this.f35948b.getEventProcessors());
        if (sentryReplayEventM32888C != null && (sentryReplayEventM32888C = m32903u(sentryReplayEventM32888C, hint)) == null) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Event was dropped by beforeSendReplay", new Object[0]);
            this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.BEFORE_SEND, DataCategory.Replay);
        }
        if (sentryReplayEventM32888C == null) {
            return sentryId;
        }
        if (iScope != null) {
            try {
                ITransaction iTransactionMo30396k = iScope.mo30396k();
                traceContextMo30106b = iTransactionMo30396k != null ? iTransactionMo30396k.mo30106b() : TracingUtils.m32790g(iScope, this.f35948b).m30499i();
            } catch (IOException e10) {
                this.f35948b.getLogger().mo30035a(SentryLevel.WARNING, e10, "Capturing event %s failed.", sentryIdM32674G);
                return SentryId.f35597i;
            }
        } else {
            traceContextMo30106b = null;
        }
        SentryEnvelope sentryEnvelopeM32901s = m32901s(sentryReplayEventM32888C, hint.m30053f(), traceContextMo30106b, HintUtils.m32724h(hint, Backfillable.class));
        hint.m30049b();
        this.f35949c.mo32582Q(sentryEnvelopeM32901s, hint);
        return sentryIdM32674G;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: d */
    public RateLimiter mo30484d() {
        return this.f35949c.mo32584d();
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: e */
    public boolean mo30485e() {
        return this.f35949c.mo32585e();
    }

    @Override // io.sentry.metrics.IMetricsClient
    /* JADX INFO: renamed from: f */
    public SentryId mo31863f(EncodedMetrics encodedMetrics) {
        SentryId sentryIdM30490o = m30490o(new SentryEnvelope(new SentryEnvelopeHeader(new SentryId(), this.f35948b.getSdkVersion(), null), Collections.singleton(SentryEnvelopeItem.m30554z(encodedMetrics))));
        return sentryIdM30490o != null ? sentryIdM30490o : SentryId.f35597i;
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: g */
    public void mo30486g(long j10) {
        this.f35949c.mo32586g(j10);
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: h */
    public SentryId mo30487h(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData) {
        SentryTransaction sentryTransactionM32889D;
        Objects.m32754c(sentryTransaction, "Transaction is required.");
        Hint hint2 = hint == null ? new Hint() : hint;
        if (m32892G(sentryTransaction, hint2)) {
            m32896l(iScope, hint2);
        }
        ILogger logger = this.f35948b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "Capturing transaction: %s", sentryTransaction.m32674G());
        SentryId sentryId = SentryId.f35597i;
        SentryId sentryIdM32674G = sentryTransaction.m32674G() != null ? sentryTransaction.m32674G() : sentryId;
        if (m32892G(sentryTransaction, hint2)) {
            sentryTransactionM32889D = (SentryTransaction) m32897n(sentryTransaction, iScope);
            if (sentryTransactionM32889D != null && iScope != null) {
                sentryTransactionM32889D = m32889D(sentryTransactionM32889D, hint2, iScope.mo30384B());
            }
            if (sentryTransactionM32889D == null) {
                this.f35948b.getLogger().mo30037c(sentryLevel, "Transaction was dropped by applyScope", new Object[0]);
            }
        } else {
            sentryTransactionM32889D = sentryTransaction;
        }
        if (sentryTransactionM32889D != null) {
            sentryTransactionM32889D = m32889D(sentryTransactionM32889D, hint2, this.f35948b.getEventProcessors());
        }
        if (sentryTransactionM32889D == null) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Transaction was dropped by Event processors.", new Object[0]);
            return sentryId;
        }
        int size = sentryTransactionM32889D.m32287q0().size();
        SentryTransaction sentryTransactionM32904v = m32904v(sentryTransactionM32889D, hint2);
        int size2 = sentryTransactionM32904v == null ? 0 : sentryTransactionM32904v.m32287q0().size();
        if (sentryTransactionM32904v == null) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Transaction was dropped by beforeSendTransaction.", new Object[0]);
            IClientReportRecorder clientReportRecorder = this.f35948b.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BEFORE_SEND;
            clientReportRecorder.mo31625a(discardReason, DataCategory.Transaction);
            this.f35948b.getClientReportRecorder().mo31627c(discardReason, DataCategory.Span, size + 1);
            return sentryId;
        }
        if (size2 < size) {
            int i10 = size - size2;
            this.f35948b.getLogger().mo30037c(sentryLevel, "%d spans were dropped by beforeSendTransaction.", Integer.valueOf(i10));
            this.f35948b.getClientReportRecorder().mo31627c(DiscardReason.BEFORE_SEND, DataCategory.Span, i10);
        }
        try {
            SentryEnvelope sentryEnvelopeM32900r = m32900r(sentryTransactionM32904v, m32905w(m32907y(hint2)), null, traceContext, profilingTraceData);
            hint2.m30049b();
            return sentryEnvelopeM32900r != null ? m32891F(sentryEnvelopeM32900r, hint2) : sentryIdM32674G;
        } catch (SentryEnvelopeException | IOException e10) {
            this.f35948b.getLogger().mo30035a(SentryLevel.WARNING, e10, "Capturing transaction %s failed.", sentryIdM32674G);
            return SentryId.f35597i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0169  */
    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: i */
    public SentryId mo30488i(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        SentryEvent sentryEvent2;
        TraceContext traceContextMo30106b;
        TraceContext traceContext;
        Objects.m32754c(sentryEvent, "SentryEvent is required.");
        if (hint == null) {
            hint = new Hint();
        }
        if (m32892G(sentryEvent, hint)) {
            m32896l(iScope, hint);
        }
        ILogger logger = this.f35948b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.mo30037c(sentryLevel, "Capturing event: %s", sentryEvent.m32674G());
        Throwable thM32682O = sentryEvent.m32682O();
        if (thM32682O != null && this.f35948b.containsIgnoredExceptionForType(thM32682O)) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Event was dropped as the exception %s is ignored", thM32682O.getClass());
            this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return SentryId.f35597i;
        }
        if (m32892G(sentryEvent, hint) && (sentryEvent = m32898p(sentryEvent, iScope, hint)) == null) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Event was dropped by applyScope", new Object[0]);
            return SentryId.f35597i;
        }
        SentryEvent sentryEventM32887B = m32887B(sentryEvent, hint, this.f35948b.getEventProcessors());
        if (sentryEventM32887B != null && (sentryEventM32887B = m32902t(sentryEventM32887B, hint)) == null) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Event was dropped by beforeSend", new Object[0]);
            this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.BEFORE_SEND, DataCategory.Error);
        }
        if (sentryEventM32887B == null) {
            return SentryId.f35597i;
        }
        Session sessionMo30400o = iScope != null ? iScope.mo30400o(new Scope2.b() { // from class: io.sentry.v1
            @Override // io.sentry.Scope2.b
            /* JADX INFO: renamed from: a */
            public final void mo31712a(Session session) {
                SentryClient.m32885z(session);
            }
        }) : null;
        Session sessionM32895J = (sessionMo30400o == null || !sessionMo30400o.m30171m()) ? m32895J(sentryEventM32887B, hint, iScope) : null;
        if (m32890E()) {
            sentryEvent2 = sentryEventM32887B;
        } else {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Event %s was dropped due to sampling decision.", sentryEventM32887B.m32674G());
            this.f35948b.getClientReportRecorder().mo31625a(DiscardReason.SAMPLE_RATE, DataCategory.Error);
            sentryEvent2 = null;
        }
        boolean zM32893H = m32893H(sessionMo30400o, sessionM32895J);
        if (sentryEvent2 == null && !zM32893H) {
            this.f35948b.getLogger().mo30037c(sentryLevel, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
            return SentryId.f35597i;
        }
        SentryId sentryIdM32891F = SentryId.f35597i;
        if (sentryEvent2 != null && sentryEvent2.m32674G() != null) {
            sentryIdM32891F = sentryEvent2.m32674G();
        }
        boolean zM32724h = HintUtils.m32724h(hint, Backfillable.class);
        if (sentryEvent2 != null && !zM32724h && (sentryEvent2.m30605y0() || sentryEvent2.m30604x0())) {
            this.f35948b.getReplayController().mo30067i(Boolean.valueOf(sentryEvent2.m30604x0()));
        }
        try {
            if (zM32724h) {
                if (sentryEvent2 != null) {
                    traceContextMo30106b = Baggage.m31650b(sentryEvent2, this.f35948b).m31663H();
                    traceContext = traceContextMo30106b;
                } else {
                    traceContext = null;
                }
            } else if (iScope != null) {
                ITransaction iTransactionMo30396k = iScope.mo30396k();
                traceContextMo30106b = iTransactionMo30396k != null ? iTransactionMo30396k.mo30106b() : TracingUtils.m32790g(iScope, this.f35948b).m30499i();
                traceContext = traceContextMo30106b;
            } else {
                traceContext = null;
            }
            SentryEnvelope sentryEnvelopeM32900r = m32900r(sentryEvent2, sentryEvent2 != null ? m32907y(hint) : null, sessionM32895J, traceContext, null);
            hint.m30049b();
            if (sentryEnvelopeM32900r != null) {
                sentryIdM32891F = m32891F(sentryEnvelopeM32900r, hint);
            }
        } catch (SentryEnvelopeException e10) {
            e = e10;
            this.f35948b.getLogger().mo30035a(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryIdM32891F);
            sentryIdM32891F = SentryId.f35597i;
        } catch (IOException e11) {
            e = e11;
            this.f35948b.getLogger().mo30035a(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryIdM32891F);
            sentryIdM32891F = SentryId.f35597i;
        }
        if (iScope != null) {
            m32906x(iScope, hint);
        }
        return sentryIdM32891F;
    }

    /* JADX INFO: renamed from: l */
    public final void m32896l(IScope iScope, Hint hint) {
        if (iScope != null) {
            hint.m30048a(iScope.mo30404s());
        }
    }

    @Override // io.sentry.ISentryClient
    /* JADX INFO: renamed from: m */
    public SentryId mo30489m(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m32754c(sentryEnvelope, "SentryEnvelope is required.");
        if (hint == null) {
            hint = new Hint();
        }
        try {
            hint.m30049b();
            return m32891F(sentryEnvelope, hint);
        } catch (IOException e10) {
            this.f35948b.getLogger().mo30036b(SentryLevel.ERROR, "Failed to capture envelope.", e10);
            return SentryId.f35597i;
        }
    }

    /* JADX INFO: renamed from: n */
    public final <T extends SentryBaseEvent> T m32897n(T t10, IScope iScope) {
        if (iScope != null) {
            if (t10.m32678K() == null) {
                t10.m32694a0(iScope.mo30383A());
            }
            if (t10.m32684Q() == null) {
                t10.m32699f0(iScope.mo30411z());
            }
            if (t10.m32681N() == null) {
                t10.m32698e0(new HashMap(iScope.mo30403r()));
            } else {
                for (Map.Entry<String, String> entry : iScope.mo30403r().entrySet()) {
                    if (!t10.m32681N().containsKey(entry.getKey())) {
                        t10.m32681N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (t10.m32669B() == null) {
                t10.m32685R(new ArrayList(iScope.mo30392g()));
            } else {
                m32894I(t10, iScope.mo30392g());
            }
            if (t10.m32675H() == null) {
                t10.m32691X(new HashMap(iScope.getExtras()));
            } else {
                for (Map.Entry<String, Object> entry2 : iScope.getExtras().entrySet()) {
                    if (!t10.m32675H().containsKey(entry2.getKey())) {
                        t10.m32675H().put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            Contexts contextsM32670C = t10.m32670C();
            for (Map.Entry<String, Object> entry3 : new Contexts(iScope.mo30405t()).entrySet()) {
                if (!contextsM32670C.containsKey(entry3.getKey())) {
                    contextsM32670C.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: p */
    public final SentryEvent m32898p(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        if (iScope == null) {
            return sentryEvent;
        }
        m32897n(sentryEvent, iScope);
        if (sentryEvent.m30602v0() == null) {
            sentryEvent.m30594G0(iScope.mo30385C());
        }
        if (sentryEvent.m30597q0() == null) {
            sentryEvent.m30588A0(iScope.mo30410y());
        }
        if (iScope.getLevel() != null) {
            sentryEvent.m30589B0(iScope.getLevel());
        }
        ISpan iSpanMo30394i = iScope.mo30394i();
        if (sentryEvent.m32670C().m31984e() == null) {
            if (iSpanMo30394i == null) {
                sentryEvent.m32670C().m31992m(TransactionContext.m30561q(iScope.mo30398m()));
            } else {
                sentryEvent.m32670C().m31992m(iSpanMo30394i.mo30130q());
            }
        }
        return m32887B(sentryEvent, hint, iScope.mo30384B());
    }

    /* JADX INFO: renamed from: q */
    public final SentryReplayEvent m32899q(SentryReplayEvent sentryReplayEvent, IScope iScope) {
        if (iScope != null) {
            if (sentryReplayEvent.m32678K() == null) {
                sentryReplayEvent.m32694a0(iScope.mo30383A());
            }
            if (sentryReplayEvent.m32684Q() == null) {
                sentryReplayEvent.m32699f0(iScope.mo30411z());
            }
            if (sentryReplayEvent.m32681N() == null) {
                sentryReplayEvent.m32698e0(new HashMap(iScope.mo30403r()));
            } else {
                for (Map.Entry<String, String> entry : iScope.mo30403r().entrySet()) {
                    if (!sentryReplayEvent.m32681N().containsKey(entry.getKey())) {
                        sentryReplayEvent.m32681N().put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Contexts contextsM32670C = sentryReplayEvent.m32670C();
            for (Map.Entry<String, Object> entry2 : new Contexts(iScope.mo30405t()).entrySet()) {
                if (!contextsM32670C.containsKey(entry2.getKey())) {
                    contextsM32670C.put(entry2.getKey(), entry2.getValue());
                }
            }
            ISpan iSpanMo30394i = iScope.mo30394i();
            if (sentryReplayEvent.m32670C().m31984e() == null) {
                if (iSpanMo30394i == null) {
                    sentryReplayEvent.m32670C().m31992m(TransactionContext.m30561q(iScope.mo30398m()));
                } else {
                    sentryReplayEvent.m32670C().m31992m(iSpanMo30394i.mo30130q());
                }
            }
        }
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: r */
    public final SentryEnvelope m32900r(SentryBaseEvent sentryBaseEvent, List<Attachment> list, Session session, TraceContext traceContext, ProfilingTraceData profilingTraceData) {
        SentryId sentryId;
        ArrayList arrayList = new ArrayList();
        if (sentryBaseEvent != null) {
            arrayList.add(SentryEnvelopeItem.m30553y(this.f35948b.getSerializer(), sentryBaseEvent));
            sentryId = sentryBaseEvent.m32674G();
        } else {
            sentryId = null;
        }
        if (session != null) {
            arrayList.add(SentryEnvelopeItem.m30506C(this.f35948b.getSerializer(), session));
        }
        if (profilingTraceData != null) {
            arrayList.add(SentryEnvelopeItem.m30504A(profilingTraceData, this.f35948b.getMaxTraceFileSize(), this.f35948b.getSerializer()));
            if (sentryId == null) {
                sentryId = new SentryId(profilingTraceData.m30440B());
            }
        }
        if (list != null) {
            Iterator<Attachment> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SentryEnvelopeItem.m30551w(this.f35948b.getSerializer(), this.f35948b.getLogger(), it.next(), this.f35948b.getMaxAttachmentSize()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new SentryEnvelope(new SentryEnvelopeHeader(sentryId, this.f35948b.getSdkVersion(), traceContext), arrayList);
    }

    /* JADX INFO: renamed from: s */
    public final SentryEnvelope m32901s(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, TraceContext traceContext, boolean z9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(SentryEnvelopeItem.m30505B(this.f35948b.getSerializer(), this.f35948b.getLogger(), sentryReplayEvent, replayRecording, z9));
        return new SentryEnvelope(new SentryEnvelopeHeader(sentryReplayEvent.m32674G(), this.f35948b.getSdkVersion(), traceContext), arrayList);
    }

    /* JADX INFO: renamed from: t */
    public final SentryEvent m32902t(SentryEvent sentryEvent, Hint hint) {
        SentryOptions.d beforeSend = this.f35948b.getBeforeSend();
        if (beforeSend == null) {
            return sentryEvent;
        }
        try {
            return beforeSend.mo32303a(sentryEvent, hint);
        } catch (Throwable th) {
            this.f35948b.getLogger().mo30036b(SentryLevel.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final SentryReplayEvent m32903u(SentryReplayEvent sentryReplayEvent, Hint hint) {
        this.f35948b.getBeforeSendReplay();
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: v */
    public final SentryTransaction m32904v(SentryTransaction sentryTransaction, Hint hint) {
        this.f35948b.getBeforeSendTransaction();
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: w */
    public final List<Attachment> m32905w(List<Attachment> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Attachment attachment : list) {
            if (attachment.m31537j()) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public final void m32906x(IScope iScope, Hint hint) {
        ITransaction iTransactionMo30396k = iScope.mo30396k();
        if (iTransactionMo30396k == null || !HintUtils.m32724h(hint, TransactionEnd.class)) {
            return;
        }
        Object objM32723g = HintUtils.m32723g(hint);
        if (!(objM32723g instanceof DiskFlushNotification)) {
            iTransactionMo30396k.mo30112e(SpanStatus.ABORTED, false, null);
        } else {
            ((DiskFlushNotification) objM32723g).mo30382h(iTransactionMo30396k.mo30127n());
            iTransactionMo30396k.mo30112e(SpanStatus.ABORTED, false, hint);
        }
    }

    /* JADX INFO: renamed from: y */
    public final List<Attachment> m32907y(Hint hint) {
        List<Attachment> listM30052e = hint.m30052e();
        Attachment attachmentM30054g = hint.m30054g();
        if (attachmentM30054g != null) {
            listM30052e.add(attachmentM30054g);
        }
        Attachment attachmentM30056i = hint.m30056i();
        if (attachmentM30056i != null) {
            listM30052e.add(attachmentM30056i);
        }
        Attachment attachmentM30055h = hint.m30055h();
        if (attachmentM30055h != null) {
            listM30052e.add(attachmentM30055h);
        }
        return listM30052e;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m32885z(Session session) {
    }
}
