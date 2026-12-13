package io.sentry.android.core;

import androidx.core.app.NotificationCompat;
import androidx.p516lifecycle.DefaultLifecycleObserver;
import androidx.p516lifecycle.LifecycleOwner;
import io.sentry.Breadcrumb;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.Session;
import io.sentry.transport.CurrentDateProvider;
import io.sentry.transport.ICurrentDateProvider;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
final class LifecycleWatcher implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: e */
    public final AtomicLong f14488e;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f14489i;

    /* JADX INFO: renamed from: j */
    public final long f14490j;

    /* JADX INFO: renamed from: k */
    public TimerTask f14491k;

    /* JADX INFO: renamed from: l */
    public final Timer f14492l;

    /* JADX INFO: renamed from: m */
    public final Object f14493m;

    /* JADX INFO: renamed from: n */
    public final IHub f14494n;

    /* JADX INFO: renamed from: o */
    public final boolean f14495o;

    /* JADX INFO: renamed from: p */
    public final boolean f14496p;

    /* JADX INFO: renamed from: q */
    public final ICurrentDateProvider f14497q;

    /* JADX INFO: renamed from: io.sentry.android.core.LifecycleWatcher$a */
    public class C5755a extends TimerTask {
        public C5755a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (LifecycleWatcher.this.f14495o) {
                LifecycleWatcher.this.f14494n.mo16030n();
            }
            LifecycleWatcher.this.f14494n.mo16036v().getReplayController().stop();
        }
    }

    public LifecycleWatcher(IHub iHub, long j9, boolean z9, boolean z10) {
        this(iHub, j9, z9, z10, CurrentDateProvider.m18428b());
    }

    /* JADX INFO: renamed from: d */
    public final void m16588d(String str) {
        if (this.f14496p) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m17525q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m17522n("state", str);
            breadcrumb.m17521m("app.lifecycle");
            breadcrumb.m17523o(SentryLevel.INFO);
            this.f14494n.mo16028l(breadcrumb);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m16589e() {
        synchronized (this.f14493m) {
            try {
                TimerTask timerTask = this.f14491k;
                if (timerTask != null) {
                    timerTask.cancel();
                    this.f14491k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m16590f(IScope iScope) {
        Session sessionMo16211f;
        if (this.f14488e.get() != 0 || (sessionMo16211f = iScope.mo16211f()) == null || sessionMo16211f.m15989k() == null) {
            return;
        }
        this.f14488e.set(sessionMo16211f.m15989k().getTime());
        this.f14489i.set(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m16591g() {
        synchronized (this.f14493m) {
            try {
                m16589e();
                if (this.f14492l != null) {
                    C5755a c5755a = new C5755a();
                    this.f14491k = c5755a;
                    this.f14492l.schedule(c5755a, this.f14490j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16592h() {
        m16589e();
        long jMo16682a = this.f14497q.mo16682a();
        this.f14494n.mo16033s(new ScopeCallback() { // from class: io.sentry.android.core.g0
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                this.f14645a.m16590f(iScope);
            }
        });
        long j9 = this.f14488e.get();
        if (j9 == 0 || j9 + this.f14490j <= jMo16682a) {
            if (this.f14495o) {
                this.f14494n.mo16031p();
            }
            this.f14494n.mo16036v().getReplayController().start();
        } else if (!this.f14489i.get()) {
            this.f14494n.mo16036v().getReplayController().mo15886c();
        }
        this.f14489i.set(false);
        this.f14488e.set(jMo16682a);
    }

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        m16592h();
        m16588d("foreground");
        AppState.m16607a().m16609c(false);
    }

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.f14488e.set(this.f14497q.mo16682a());
        this.f14494n.mo16036v().getReplayController().mo15885a();
        m16591g();
        AppState.m16607a().m16609c(true);
        m16588d("background");
    }

    public LifecycleWatcher(IHub iHub, long j9, boolean z9, boolean z10, ICurrentDateProvider iCurrentDateProvider) {
        this.f14488e = new AtomicLong(0L);
        this.f14489i = new AtomicBoolean(false);
        this.f14492l = new Timer(true);
        this.f14493m = new Object();
        this.f14490j = j9;
        this.f14495o = z9;
        this.f14496p = z10;
        this.f14494n = iHub;
        this.f14497q = iCurrentDateProvider;
    }
}
