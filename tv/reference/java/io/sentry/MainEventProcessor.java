package io.sentry;

import io.sentry.hints.AbnormalExit;
import io.sentry.hints.Cached;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.t0, reason: use source file name */
/* JADX INFO: compiled from: MainEventProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MainEventProcessor implements EventProcessor, Closeable {

    /* JADX INFO: renamed from: e */
    public final SentryOptions f15933e;

    /* JADX INFO: renamed from: i */
    public final SentryThreadFactory f15934i;

    /* JADX INFO: renamed from: j */
    public final SentryExceptionFactory f15935j;

    /* JADX INFO: renamed from: k */
    public volatile HostnameCache f15936k = null;

    public MainEventProcessor(SentryOptions sentryOptions) {
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m18574c(sentryOptions, "The SentryOptions is required.");
        this.f15933e = sentryOptions2;
        SentryStackTraceFactory sentryStackTraceFactory = new SentryStackTraceFactory(sentryOptions2);
        this.f15935j = new SentryExceptionFactory(sentryStackTraceFactory);
        this.f15934i = new SentryThreadFactory(sentryStackTraceFactory, sentryOptions2);
    }

    /* JADX INFO: renamed from: A0 */
    private void m18355A0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18499L() == null) {
            sentryBaseEvent.m18515b0(this.f15933e.getSdkVersion());
        }
    }

    /* JADX INFO: renamed from: B */
    private void m18356B(SentryBaseEvent sentryBaseEvent) {
        User userM18504Q = sentryBaseEvent.m18504Q();
        if (userM18504Q == null) {
            userM18504Q = new User();
            sentryBaseEvent.m18519f0(userM18504Q);
        }
        if (userM18504Q.m17743l() == null) {
            userM18504Q.m17746o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: S */
    private void m18357S(SentryBaseEvent sentryBaseEvent) {
        ArrayList arrayList = new ArrayList();
        if (this.f15933e.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(this.f15933e.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : this.f15933e.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        DebugMeta debugMetaM18491D = sentryBaseEvent.m18491D();
        if (debugMetaM18491D == null) {
            debugMetaM18491D = new DebugMeta();
        }
        if (debugMetaM18491D.m17817c() == null) {
            debugMetaM18491D.m17818d(arrayList);
        } else {
            debugMetaM18491D.m17817c().addAll(arrayList);
        }
        sentryBaseEvent.m18506S(debugMetaM18491D);
    }

    /* JADX INFO: renamed from: T */
    private void m18358T(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18492E() == null) {
            sentryBaseEvent.m18507T(this.f15933e.getDist());
        }
    }

    /* JADX INFO: renamed from: W */
    private void m18359W(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18493F() == null) {
            sentryBaseEvent.m18508U(this.f15933e.getEnvironment());
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m18360s0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18496I() == null) {
            sentryBaseEvent.m18512Y("java");
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m18361v0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18497J() == null) {
            sentryBaseEvent.m18513Z(this.f15933e.getRelease());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m18362D0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18500M() == null) {
            sentryBaseEvent.m18516c0(this.f15933e.getServerName());
        }
        if (this.f15933e.isAttachServerName() && sentryBaseEvent.m18500M() == null) {
            m18369o();
            if (this.f15936k != null) {
                sentryBaseEvent.m18516c0(this.f15936k.m15968d());
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m18363H0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18501N() == null) {
            sentryBaseEvent.m18518e0(new HashMap(this.f15933e.getTags()));
            return;
        }
        for (Map.Entry<String, String> entry : this.f15933e.getTags().entrySet()) {
            if (!sentryBaseEvent.m18501N().containsKey(entry.getKey())) {
                sentryBaseEvent.m18517d0(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m18364J(SentryBaseEvent sentryBaseEvent) {
        m18361v0(sentryBaseEvent);
        m18359W(sentryBaseEvent);
        m18362D0(sentryBaseEvent);
        m18358T(sentryBaseEvent);
        m18355A0(sentryBaseEvent);
        m18363H0(sentryBaseEvent);
        m18356B(sentryBaseEvent);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m18365L0(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.m16420t0() == null) {
            List<SentryException> listM16416p0 = sentryEvent.m16416p0();
            ArrayList arrayList = null;
            if (listM16416p0 != null && !listM16416p0.isEmpty()) {
                for (SentryException sentryException : listM16416p0) {
                    if (sentryException.m17996g() != null && sentryException.m17999j() != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(sentryException.m17999j());
                    }
                }
            }
            if (this.f15933e.isAttachThreads() || HintUtils.m18544h(hint, AbnormalExit.class)) {
                Object objM18543g = HintUtils.m18543g(hint);
                sentryEvent.m16412E0(this.f15934i.m18730b(arrayList, objM18543g instanceof AbnormalExit ? ((AbnormalExit) objM18543g).mo16495d() : false));
            } else if (this.f15933e.isAttachStacktrace()) {
                if ((listM16416p0 == null || listM16416p0.isEmpty()) && !m18371u(hint)) {
                    sentryEvent.m16412E0(this.f15934i.m18729a());
                }
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m18366M0(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m18557u(hint)) {
            return true;
        }
        this.f15933e.getLogger().mo15857c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.m18494G());
        return false;
    }

    /* JADX INFO: renamed from: N */
    public final void m18367N(SentryBaseEvent sentryBaseEvent) {
        m18360s0(sentryBaseEvent);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f15936k != null) {
            this.f15936k.m15967c();
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: f */
    public SentryReplayEvent mo16675f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        m18367N(sentryReplayEvent);
        if (m18366M0(sentryReplayEvent, hint)) {
            m18364J(sentryReplayEvent);
        }
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m18368g0(SentryEvent sentryEvent) {
        Throwable thM18503P = sentryEvent.m18503P();
        if (thM18503P != null) {
            sentryEvent.m16426z0(this.f15935j.m17362c(thM18503P));
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        m18367N(sentryEvent);
        m18368g0(sentryEvent);
        m18357S(sentryEvent);
        m18370o0(sentryEvent);
        if (m18366M0(sentryEvent, hint)) {
            m18364J(sentryEvent);
            m18365L0(sentryEvent, hint);
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        m18367N(sentryTransaction);
        m18357S(sentryTransaction);
        if (m18366M0(sentryTransaction, hint)) {
            m18364J(sentryTransaction);
        }
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: o */
    public final void m18369o() {
        if (this.f15936k == null) {
            synchronized (this) {
                try {
                    if (this.f15936k == null) {
                        this.f15936k = HostnameCache.m15965e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m18370o0(SentryEvent sentryEvent) {
        Map<String, String> mapMo17620a = this.f15933e.getModulesLoader().mo17620a();
        if (mapMo17620a == null) {
            return;
        }
        Map<String, String> mapM16419s0 = sentryEvent.m16419s0();
        if (mapM16419s0 == null) {
            sentryEvent.m16411D0(mapMo17620a);
        } else {
            mapM16419s0.putAll(mapMo17620a);
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m18371u(Hint hint) {
        return HintUtils.m18544h(hint, Cached.class);
    }
}
