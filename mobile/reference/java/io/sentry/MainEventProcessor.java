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
/* JADX INFO: loaded from: classes3.dex */
public final class MainEventProcessor implements EventProcessor, Closeable {

    /* JADX INFO: renamed from: e */
    public final SentryOptions f35785e;

    /* JADX INFO: renamed from: i */
    public final SentryThreadFactory f35786i;

    /* JADX INFO: renamed from: j */
    public final SentryExceptionFactory f35787j;

    /* JADX INFO: renamed from: k */
    public volatile HostnameCache f35788k = null;

    public MainEventProcessor(SentryOptions sentryOptions) {
        SentryOptions sentryOptions2 = (SentryOptions) Objects.m32754c(sentryOptions, "The SentryOptions is required.");
        this.f35785e = sentryOptions2;
        SentryStackTraceFactory sentryStackTraceFactory = new SentryStackTraceFactory(sentryOptions2);
        this.f35787j = new SentryExceptionFactory(sentryStackTraceFactory);
        this.f35786i = new SentryThreadFactory(sentryStackTraceFactory, sentryOptions2);
    }

    /* JADX INFO: renamed from: D */
    private void m32535D(SentryBaseEvent sentryBaseEvent) {
        User userM32684Q = sentryBaseEvent.m32684Q();
        if (userM32684Q == null) {
            userM32684Q = new User();
            sentryBaseEvent.m32699f0(userM32684Q);
        }
        if (userM32684Q.m31923l() == null) {
            userM32684Q.m31926o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m32536E0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32679L() == null) {
            sentryBaseEvent.m32695b0(this.f35785e.getSdkVersion());
        }
    }

    /* JADX INFO: renamed from: R */
    private void m32537R(SentryBaseEvent sentryBaseEvent) {
        ArrayList arrayList = new ArrayList();
        if (this.f35785e.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(this.f35785e.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : this.f35785e.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        DebugMeta debugMetaM32671D = sentryBaseEvent.m32671D();
        if (debugMetaM32671D == null) {
            debugMetaM32671D = new DebugMeta();
        }
        if (debugMetaM32671D.m31997c() == null) {
            debugMetaM32671D.m31998d(arrayList);
        } else {
            debugMetaM32671D.m31997c().addAll(arrayList);
        }
        sentryBaseEvent.m32686S(debugMetaM32671D);
    }

    /* JADX INFO: renamed from: X */
    private void m32538X(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32672E() == null) {
            sentryBaseEvent.m32687T(this.f35785e.getDist());
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m32539f0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32673F() == null) {
            sentryBaseEvent.m32688U(this.f35785e.getEnvironment());
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m32540s0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32676I() == null) {
            sentryBaseEvent.m32692Y("java");
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m32541x0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32677J() == null) {
            sentryBaseEvent.m32693Z(this.f35785e.getRelease());
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m32542I0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32680M() == null) {
            sentryBaseEvent.m32696c0(this.f35785e.getServerName());
        }
        if (this.f35785e.isAttachServerName() && sentryBaseEvent.m32680M() == null) {
            m32549p();
            if (this.f35788k != null) {
                sentryBaseEvent.m32696c0(this.f35788k.m30148d());
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m32543K(SentryBaseEvent sentryBaseEvent) {
        m32541x0(sentryBaseEvent);
        m32539f0(sentryBaseEvent);
        m32542I0(sentryBaseEvent);
        m32538X(sentryBaseEvent);
        m32536E0(sentryBaseEvent);
        m32545P0(sentryBaseEvent);
        m32535D(sentryBaseEvent);
    }

    /* JADX INFO: renamed from: N */
    public final void m32544N(SentryBaseEvent sentryBaseEvent) {
        m32540s0(sentryBaseEvent);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m32545P0(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32681N() == null) {
            sentryBaseEvent.m32698e0(new HashMap(this.f35785e.getTags()));
            return;
        }
        for (Map.Entry<String, String> entry : this.f35785e.getTags().entrySet()) {
            if (!sentryBaseEvent.m32681N().containsKey(entry.getKey())) {
                sentryBaseEvent.m32697d0(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m32546Q0(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.m30600t0() == null) {
            List<SentryException> listM30596p0 = sentryEvent.m30596p0();
            ArrayList arrayList = null;
            if (listM30596p0 != null && !listM30596p0.isEmpty()) {
                for (SentryException sentryException : listM30596p0) {
                    if (sentryException.m32176g() != null && sentryException.m32179j() != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(sentryException.m32179j());
                    }
                }
            }
            if (this.f35785e.isAttachThreads() || HintUtils.m32724h(hint, AbnormalExit.class)) {
                Object objM32723g = HintUtils.m32723g(hint);
                sentryEvent.m30592E0(this.f35786i.m32910b(arrayList, objM32723g instanceof AbnormalExit ? ((AbnormalExit) objM32723g).mo30675d() : false));
            } else if (this.f35785e.isAttachStacktrace()) {
                if ((listM30596p0 == null || listM30596p0.isEmpty()) && !m32551v(hint)) {
                    sentryEvent.m30592E0(this.f35786i.m32909a());
                }
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m32547R0(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (HintUtils.m32737u(hint)) {
            return true;
        }
        this.f35785e.getLogger().mo30037c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.m32674G());
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f35788k != null) {
            this.f35788k.m30147c();
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: f */
    public SentryReplayEvent mo30855f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        m32544N(sentryReplayEvent);
        if (m32547R0(sentryReplayEvent, hint)) {
            m32543K(sentryReplayEvent);
        }
        return sentryReplayEvent;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        m32544N(sentryEvent);
        m32548l0(sentryEvent);
        m32537R(sentryEvent);
        m32550p0(sentryEvent);
        if (m32547R0(sentryEvent, hint)) {
            m32543K(sentryEvent);
            m32546Q0(sentryEvent, hint);
        }
        return sentryEvent;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m32548l0(SentryEvent sentryEvent) {
        Throwable thM32683P = sentryEvent.m32683P();
        if (thM32683P != null) {
            sentryEvent.m30606z0(this.f35787j.m31542c(thM32683P));
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        m32544N(sentryTransaction);
        m32537R(sentryTransaction);
        if (m32547R0(sentryTransaction, hint)) {
            m32543K(sentryTransaction);
        }
        return sentryTransaction;
    }

    /* JADX INFO: renamed from: p */
    public final void m32549p() {
        if (this.f35788k == null) {
            synchronized (this) {
                try {
                    if (this.f35788k == null) {
                        this.f35788k = HostnameCache.m30145e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m32550p0(SentryEvent sentryEvent) {
        Map<String, String> mapMo31800a = this.f35785e.getModulesLoader().mo31800a();
        if (mapMo31800a == null) {
            return;
        }
        Map<String, String> mapM30599s0 = sentryEvent.m30599s0();
        if (mapM30599s0 == null) {
            sentryEvent.m30591D0(mapMo31800a);
        } else {
            mapM30599s0.putAll(mapMo31800a);
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m32551v(Hint hint) {
        return HintUtils.m32724h(hint, Cached.class);
    }
}
