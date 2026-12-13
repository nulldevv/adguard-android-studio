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
/* JADX INFO: loaded from: classes2.dex */
public final class Baggage {

    /* JADX INFO: renamed from: e */
    public static final Integer f15376e = 8192;

    /* JADX INFO: renamed from: f */
    public static final Integer f15377f = 64;

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f15378a;

    /* JADX INFO: renamed from: b */
    public final String f15379b;

    /* JADX INFO: renamed from: c */
    public boolean f15380c;

    /* JADX INFO: renamed from: d */
    public final ILogger f15381d;

    /* JADX INFO: renamed from: io.sentry.d$a */
    /* JADX INFO: compiled from: Baggage.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final List<String> f15382a = Arrays.asList("sentry-trace_id", "sentry-public_key", "sentry-release", "sentry-user_id", "sentry-environment", "sentry-user_segment", "sentry-transaction", "sentry-sample_rate", "sentry-sampled", "sentry-replay_id");
    }

    public Baggage(ILogger iLogger) {
        this(new HashMap(), null, true, iLogger);
    }

    /* JADX INFO: renamed from: b */
    public static Baggage m17470b(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        Baggage baggage = new Baggage(sentryOptions.getLogger());
        SpanContext spanContextM17804e = sentryEvent.m18490C().m17804e();
        baggage.m17478C(spanContextM17804e != null ? spanContextM17804e.m16086k().toString() : null);
        baggage.m17501x(sentryOptions.retrieveParsedDsn().m18139a());
        baggage.m17502y(sentryEvent.m18497J());
        baggage.m17500w(sentryEvent.m18493F());
        User userM18504Q = sentryEvent.m18504Q();
        baggage.m17480E(userM18504Q != null ? m17471k(userM18504Q) : null);
        baggage.m17479D(sentryEvent.m16422v0());
        baggage.m17476A(null);
        baggage.m17477B(null);
        Object obj = sentryEvent.m18490C().get("replay_id");
        if (obj != null && !obj.toString().equals(SentryId.f15745i.toString())) {
            baggage.m17503z(obj.toString());
            sentryEvent.m18490C().remove("replay_id");
        }
        baggage.m17484a();
        return baggage;
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public static String m17471k(User user) {
        if (user.m17744m() != null) {
            return user.m17744m();
        }
        Map<String, String> mapM17741j = user.m17741j();
        if (mapM17741j != null) {
            return mapM17741j.get("segment");
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m17472q(TransactionNameSource transactionNameSource) {
        return (transactionNameSource == null || TransactionNameSource.URL.equals(transactionNameSource)) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public static Double m17473s(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m16322c();
    }

    /* JADX INFO: renamed from: t */
    public static String m17474t(Double d9) {
        if (SampleRateUtils.m18589e(d9, false)) {
            return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT)).format(d9);
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static Boolean m17475u(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.m16323d();
    }

    /* JADX INFO: renamed from: A */
    public void m17476A(String str) {
        m17499v("sentry-sample_rate", str);
    }

    /* JADX INFO: renamed from: B */
    public void m17477B(String str) {
        m17499v("sentry-sampled", str);
    }

    /* JADX INFO: renamed from: C */
    public void m17478C(String str) {
        m17499v("sentry-trace_id", str);
    }

    /* JADX INFO: renamed from: D */
    public void m17479D(String str) {
        m17499v("sentry-transaction", str);
    }

    @Deprecated
    /* JADX INFO: renamed from: E */
    public void m17480E(String str) {
        m17499v("sentry-user_segment", str);
    }

    /* JADX INFO: renamed from: F */
    public void m17481F(IScope iScope, SentryOptions sentryOptions) {
        PropagationContext propagationContextMo16218m = iScope.mo16218m();
        User userMo16231z = iScope.mo16231z();
        SentryId sentryIdMo16217l = iScope.mo16217l();
        m17478C(propagationContextMo16218m.m16315e().toString());
        m17501x(sentryOptions.retrieveParsedDsn().m18139a());
        m17502y(sentryOptions.getRelease());
        m17500w(sentryOptions.getEnvironment());
        if (!SentryId.f15745i.equals(sentryIdMo16217l)) {
            m17503z(sentryIdMo16217l.toString());
        }
        m17480E(userMo16231z != null ? m17471k(userMo16231z) : null);
        m17479D(null);
        m17476A(null);
        m17477B(null);
    }

    /* JADX INFO: renamed from: G */
    public void m17482G(ITransaction iTransaction, User user, SentryId sentryId, SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision) {
        m17478C(iTransaction.mo15950q().m16086k().toString());
        m17501x(sentryOptions.retrieveParsedDsn().m18139a());
        m17502y(sentryOptions.getRelease());
        m17500w(sentryOptions.getEnvironment());
        m17480E(user != null ? m17471k(user) : null);
        m17479D(m17472q(iTransaction.mo15956w()) ? iTransaction.getName() : null);
        if (sentryId != null && !SentryId.f15745i.equals(sentryId)) {
            m17503z(sentryId.toString());
        }
        m17476A(m17474t(m17473s(tracesSamplingDecision)));
        m17477B(StringUtils.m18603h(m17475u(tracesSamplingDecision)));
    }

    /* JADX INFO: renamed from: H */
    public TraceContext m17483H() {
        String strM17493l = m17493l();
        String strM17489g = m17489g();
        String strM17487e = m17487e();
        if (strM17493l == null || strM17487e == null) {
            return null;
        }
        TraceContext traceContext = new TraceContext(new SentryId(strM17493l), strM17487e, m17488f(), m17486d(), m17496o(), m17497p(), m17494m(), m17490h(), m17492j(), strM17489g == null ? null : new SentryId(strM17489g));
        traceContext.m16268b(m17495n());
        return traceContext;
    }

    /* JADX INFO: renamed from: a */
    public void m17484a() {
        this.f15380c = false;
    }

    /* JADX INFO: renamed from: c */
    public String m17485c(String str) {
        if (str == null) {
            return null;
        }
        return this.f15378a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public String m17486d() {
        return m17485c("sentry-environment");
    }

    /* JADX INFO: renamed from: e */
    public String m17487e() {
        return m17485c("sentry-public_key");
    }

    /* JADX INFO: renamed from: f */
    public String m17488f() {
        return m17485c("sentry-release");
    }

    /* JADX INFO: renamed from: g */
    public String m17489g() {
        return m17485c("sentry-replay_id");
    }

    /* JADX INFO: renamed from: h */
    public String m17490h() {
        return m17485c("sentry-sample_rate");
    }

    /* JADX INFO: renamed from: i */
    public Double m17491i() {
        String strM17490h = m17490h();
        if (strM17490h != null) {
            try {
                double d9 = Double.parseDouble(strM17490h);
                if (SampleRateUtils.m18589e(Double.valueOf(d9), false)) {
                    return Double.valueOf(d9);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public String m17492j() {
        return m17485c("sentry-sampled");
    }

    /* JADX INFO: renamed from: l */
    public String m17493l() {
        return m17485c("sentry-trace_id");
    }

    /* JADX INFO: renamed from: m */
    public String m17494m() {
        return m17485c("sentry-transaction");
    }

    /* JADX INFO: renamed from: n */
    public Map<String, Object> m17495n() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : this.f15378a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!a.f15382a.contains(key) && value != null) {
                concurrentHashMap.put(key.replaceFirst("sentry-", ""), value);
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: o */
    public String m17496o() {
        return m17485c("sentry-user_id");
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public String m17497p() {
        return m17485c("sentry-user_segment");
    }

    /* JADX INFO: renamed from: r */
    public boolean m17498r() {
        return this.f15380c;
    }

    /* JADX INFO: renamed from: v */
    public void m17499v(String str, String str2) {
        if (this.f15380c) {
            this.f15378a.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m17500w(String str) {
        m17499v("sentry-environment", str);
    }

    /* JADX INFO: renamed from: x */
    public void m17501x(String str) {
        m17499v("sentry-public_key", str);
    }

    /* JADX INFO: renamed from: y */
    public void m17502y(String str) {
        m17499v("sentry-release", str);
    }

    /* JADX INFO: renamed from: z */
    public void m17503z(String str) {
        m17499v("sentry-replay_id", str);
    }

    public Baggage(Baggage baggage) {
        this(baggage.f15378a, baggage.f15379b, baggage.f15380c, baggage.f15381d);
    }

    public Baggage(Map<String, String> map, String str, boolean z9, ILogger iLogger) {
        this.f15378a = map;
        this.f15381d = iLogger;
        this.f15380c = z9;
        this.f15379b = str;
    }
}
