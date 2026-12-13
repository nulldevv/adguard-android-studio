package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.protocol.User;
import io.sentry.util.SampleRateUtils;
import io.sentry.util.StringUtils;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.d, reason: use source file name */
/* JADX INFO: compiled from: Baggage.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Baggage {

    /* JADX INFO: renamed from: e */
    public static final Integer f35228e = 8192;

    /* JADX INFO: renamed from: f */
    public static final Integer f35229f = 64;

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f35230a;

    /* JADX INFO: renamed from: b */
    public final String f35231b;

    /* JADX INFO: renamed from: c */
    public boolean f35232c;

    /* JADX INFO: renamed from: d */
    public final ILogger f35233d;

    /* JADX INFO: renamed from: io.sentry.d$a */
    /* JADX INFO: compiled from: Baggage.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final List<String> f35234a = Arrays.asList("sentry-trace_id", "sentry-public_key", "sentry-release", "sentry-user_id", "sentry-environment", "sentry-user_segment", "sentry-transaction", "sentry-sample_rate", "sentry-sampled", "sentry-replay_id");
    }

    public Baggage(ILogger iLogger) {
        this(new HashMap(), null, true, iLogger);
    }

    /* JADX INFO: renamed from: b */
    public static Baggage m31650b(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        Baggage baggage = new Baggage(sentryOptions.getLogger());
        SpanContext spanContextM31984e = sentryEvent.m32670C().m31984e();
        baggage.m31658C(spanContextM31984e != null ? spanContextM31984e.m30266k().toString() : null);
        baggage.m31681x(sentryOptions.retrieveParsedDsn().m32319a());
        baggage.m31682y(sentryEvent.m32677J());
        baggage.m31680w(sentryEvent.m32673F());
        User userM32684Q = sentryEvent.m32684Q();
        baggage.m31660E(userM32684Q != null ? m31651k(userM32684Q) : null);
        baggage.m31659D(sentryEvent.m30602v0());
        baggage.m31656A(null);
        baggage.m31657B(null);
        Object obj = sentryEvent.m32670C().get("replay_id");
        if (obj != null && !obj.toString().equals(SentryId.f35597i.toString())) {
            baggage.m31683z(obj.toString());
            sentryEvent.m32670C().remove("replay_id");
        }
        baggage.m31664a();
        return baggage;
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public static String m31651k(User user) {
        if (user.m31924m() != null) {
            return user.m31924m();
        }
        Map<String, String> mapM31921j = user.m31921j();
        if (mapM31921j != null) {
            return mapM31921j.get("segment");
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m31652q(TransactionNameSource transactionNameSource) {
        return (transactionNameSource == null || TransactionNameSource.URL.equals(transactionNameSource)) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public static Double m31653s(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m30502c();
    }

    /* JADX INFO: renamed from: t */
    public static String m31654t(Double d10) {
        if (SampleRateUtils.m32769e(d10, false)) {
            return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT)).format(d10);
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static Boolean m31655u(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m30503d();
    }

    /* JADX INFO: renamed from: A */
    public void m31656A(String str) {
        m31679v("sentry-sample_rate", str);
    }

    /* JADX INFO: renamed from: B */
    public void m31657B(String str) {
        m31679v("sentry-sampled", str);
    }

    /* JADX INFO: renamed from: C */
    public void m31658C(String str) {
        m31679v("sentry-trace_id", str);
    }

    /* JADX INFO: renamed from: D */
    public void m31659D(String str) {
        m31679v("sentry-transaction", str);
    }

    @Deprecated
    /* JADX INFO: renamed from: E */
    public void m31660E(String str) {
        m31679v("sentry-user_segment", str);
    }

    /* JADX INFO: renamed from: F */
    public void m31661F(IScope iScope, SentryOptions sentryOptions) {
        PropagationContext propagationContextMo30398m = iScope.mo30398m();
        User userMo30411z = iScope.mo30411z();
        SentryId sentryIdMo30397l = iScope.mo30397l();
        m31658C(propagationContextMo30398m.m30495e().toString());
        m31681x(sentryOptions.retrieveParsedDsn().m32319a());
        m31682y(sentryOptions.getRelease());
        m31680w(sentryOptions.getEnvironment());
        if (!SentryId.f35597i.equals(sentryIdMo30397l)) {
            m31683z(sentryIdMo30397l.toString());
        }
        m31660E(userMo30411z != null ? m31651k(userMo30411z) : null);
        m31659D(null);
        m31656A(null);
        m31657B(null);
    }

    /* JADX INFO: renamed from: G */
    public void m31662G(ITransaction iTransaction, User user, SentryId sentryId, SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        m31658C(iTransaction.mo30130q().m30266k().toString());
        m31681x(sentryOptions.retrieveParsedDsn().m32319a());
        m31682y(sentryOptions.getRelease());
        m31680w(sentryOptions.getEnvironment());
        m31660E(user != null ? m31651k(user) : null);
        m31659D(m31652q(iTransaction.mo30136w()) ? iTransaction.getName() : null);
        if (sentryId != null && !SentryId.f35597i.equals(sentryId)) {
            m31683z(sentryId.toString());
        }
        m31656A(m31654t(m31653s(tracesSamplingDecision)));
        m31657B(StringUtils.m32783h(m31655u(tracesSamplingDecision)));
    }

    /* JADX INFO: renamed from: H */
    public TraceContext m31663H() {
        String strM31673l = m31673l();
        String strM31669g = m31669g();
        String strM31667e = m31667e();
        if (strM31673l == null || strM31667e == null) {
            return null;
        }
        TraceContext traceContext = new TraceContext(new SentryId(strM31673l), strM31667e, m31668f(), m31666d(), m31676o(), m31677p(), m31674m(), m31670h(), m31672j(), strM31669g == null ? null : new SentryId(strM31669g));
        traceContext.m30448b(m31675n());
        return traceContext;
    }

    /* JADX INFO: renamed from: a */
    public void m31664a() {
        this.f35232c = false;
    }

    /* JADX INFO: renamed from: c */
    public String m31665c(String str) {
        if (str == null) {
            return null;
        }
        return this.f35230a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public String m31666d() {
        return m31665c("sentry-environment");
    }

    /* JADX INFO: renamed from: e */
    public String m31667e() {
        return m31665c("sentry-public_key");
    }

    /* JADX INFO: renamed from: f */
    public String m31668f() {
        return m31665c("sentry-release");
    }

    /* JADX INFO: renamed from: g */
    public String m31669g() {
        return m31665c("sentry-replay_id");
    }

    /* JADX INFO: renamed from: h */
    public String m31670h() {
        return m31665c("sentry-sample_rate");
    }

    /* JADX INFO: renamed from: i */
    public Double m31671i() {
        String strM31670h = m31670h();
        if (strM31670h != null) {
            try {
                double d10 = Double.parseDouble(strM31670h);
                if (SampleRateUtils.m32769e(Double.valueOf(d10), false)) {
                    return Double.valueOf(d10);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public String m31672j() {
        return m31665c("sentry-sampled");
    }

    /* JADX INFO: renamed from: l */
    public String m31673l() {
        return m31665c("sentry-trace_id");
    }

    /* JADX INFO: renamed from: m */
    public String m31674m() {
        return m31665c("sentry-transaction");
    }

    /* JADX INFO: renamed from: n */
    public Map<String, Object> m31675n() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : this.f35230a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!a.f35234a.contains(key) && value != null) {
                concurrentHashMap.put(key.replaceFirst("sentry-", ""), value);
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: o */
    public String m31676o() {
        return m31665c("sentry-user_id");
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public String m31677p() {
        return m31665c("sentry-user_segment");
    }

    /* JADX INFO: renamed from: r */
    public boolean m31678r() {
        return this.f35232c;
    }

    /* JADX INFO: renamed from: v */
    public void m31679v(String str, String str2) {
        if (this.f35232c) {
            this.f35230a.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m31680w(String str) {
        m31679v("sentry-environment", str);
    }

    /* JADX INFO: renamed from: x */
    public void m31681x(String str) {
        m31679v("sentry-public_key", str);
    }

    /* JADX INFO: renamed from: y */
    public void m31682y(String str) {
        m31679v("sentry-release", str);
    }

    /* JADX INFO: renamed from: z */
    public void m31683z(String str) {
        m31679v("sentry-replay_id", str);
    }

    public Baggage(Baggage baggage) {
        this(baggage.f35230a, baggage.f35231b, baggage.f35232c, baggage.f35233d);
    }

    public Baggage(Map<String, String> map, String str, boolean z9, ILogger iLogger) {
        this.f35230a = map;
        this.f35233d = iLogger;
        this.f35232c = z9;
        this.f35231b = str;
    }
}
