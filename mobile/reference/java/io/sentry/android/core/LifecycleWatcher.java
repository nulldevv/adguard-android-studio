package io.sentry.android.core;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.DefaultLifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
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

/* JADX INFO: loaded from: classes3.dex */
final class LifecycleWatcher implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: e */
    public final AtomicLong f34340e;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f34341i;

    /* JADX INFO: renamed from: j */
    public final long f34342j;

    /* JADX INFO: renamed from: k */
    public TimerTask f34343k;

    /* JADX INFO: renamed from: l */
    public final Timer f34344l;

    /* JADX INFO: renamed from: m */
    public final Object f34345m;

    /* JADX INFO: renamed from: n */
    public final IHub f34346n;

    /* JADX INFO: renamed from: o */
    public final boolean f34347o;

    /* JADX INFO: renamed from: p */
    public final boolean f34348p;

    /* JADX INFO: renamed from: q */
    public final ICurrentDateProvider f34349q;

    /* JADX INFO: renamed from: io.sentry.android.core.LifecycleWatcher$a */
    public class C8670a extends TimerTask {
        public C8670a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (LifecycleWatcher.this.f34347o) {
                LifecycleWatcher.this.f34346n.mo30210n();
            }
            LifecycleWatcher.this.f34346n.mo30216v().getReplayController().stop();
        }
    }

    public LifecycleWatcher(IHub iHub, long j10, boolean z9, boolean z10) {
        this(iHub, j10, z9, z10, CurrentDateProvider.m32608b());
    }

    /* JADX INFO: renamed from: d */
    public final void m30768d(String str) {
        if (this.f34348p) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m31705q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m31702n("state", str);
            breadcrumb.m31701m("app.lifecycle");
            breadcrumb.m31703o(SentryLevel.INFO);
            this.f34346n.mo30208l(breadcrumb);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m30769e() {
        synchronized (this.f34345m) {
            try {
                TimerTask timerTask = this.f34343k;
                if (timerTask != null) {
                    timerTask.cancel();
                    this.f34343k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m30770f(IScope iScope) {
        Session sessionMo30391f;
        if (this.f34340e.get() != 0 || (sessionMo30391f = iScope.mo30391f()) == null || sessionMo30391f.m30169k() == null) {
            return;
        }
        this.f34340e.set(sessionMo30391f.m30169k().getTime());
        this.f34341i.set(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m30771g() {
        synchronized (this.f34345m) {
            try {
                m30769e();
                if (this.f34344l != null) {
                    C8670a c8670a = new C8670a();
                    this.f34343k = c8670a;
                    this.f34344l.schedule(c8670a, this.f34342j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m30772h() {
        m30769e();
        long jMo30862a = this.f34349q.mo30862a();
        this.f34346n.mo30213s(new ScopeCallback() { // from class: io.sentry.android.core.g0
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                this.f34497a.m30770f(iScope);
            }
        });
        long j10 = this.f34340e.get();
        if (j10 == 0 || j10 + this.f34342j <= jMo30862a) {
            if (this.f34347o) {
                this.f34346n.mo30211p();
            }
            this.f34346n.mo30216v().getReplayController().start();
        } else if (!this.f34341i.get()) {
            this.f34346n.mo30216v().getReplayController().mo30066c();
        }
        this.f34341i.set(false);
        this.f34340e.set(jMo30862a);
    }

    @Override // androidx.p562lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        m30772h();
        m30768d("foreground");
        AppState.m30787a().m30789c(false);
    }

    @Override // androidx.p562lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.f34340e.set(this.f34349q.mo30862a());
        this.f34346n.mo30216v().getReplayController().mo30065a();
        m30771g();
        AppState.m30787a().m30789c(true);
        m30768d("background");
    }

    public LifecycleWatcher(IHub iHub, long j10, boolean z9, boolean z10, ICurrentDateProvider iCurrentDateProvider) {
        this.f34340e = new AtomicLong(0L);
        this.f34341i = new AtomicBoolean(false);
        this.f34344l = new Timer(true);
        this.f34345m = new Object();
        this.f34342j = j10;
        this.f34347o = z9;
        this.f34348p = z10;
        this.f34346n = iHub;
        this.f34349q = iCurrentDateProvider;
    }
}
