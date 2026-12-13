package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.transport.ICurrentDateProvider;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.c, reason: use source file name */
/* JADX INFO: compiled from: ANRWatchDog.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ANRWatchDog extends Thread {

    /* JADX INFO: renamed from: e */
    public final boolean f14608e;

    /* JADX INFO: renamed from: i */
    public final a f14609i;

    /* JADX INFO: renamed from: j */
    public final MainLooperHandler f14610j;

    /* JADX INFO: renamed from: k */
    public final ICurrentDateProvider f14611k;

    /* JADX INFO: renamed from: l */
    public long f14612l;

    /* JADX INFO: renamed from: m */
    public final long f14613m;

    /* JADX INFO: renamed from: n */
    public final ILogger f14614n;

    /* JADX INFO: renamed from: o */
    public volatile long f14615o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f14616p;

    /* JADX INFO: renamed from: q */
    public final Context f14617q;

    /* JADX INFO: renamed from: r */
    public final Runnable f14618r;

    /* JADX INFO: renamed from: io.sentry.android.core.c$a */
    /* JADX INFO: compiled from: ANRWatchDog.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo16544a(ApplicationNotResponding applicationNotResponding);
    }

    public ANRWatchDog(long j9, boolean z9, a aVar, ILogger iLogger, Context context) {
        this(new ICurrentDateProvider() { // from class: io.sentry.android.core.a
            @Override // io.sentry.transport.ICurrentDateProvider
            /* JADX INFO: renamed from: a */
            public final long mo16682a() {
                return SystemClock.uptimeMillis();
            }
        }, j9, 500L, z9, aVar, iLogger, new MainLooperHandler(), context);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m16707c() {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) this.f14617q.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        try {
            processesInErrorState = activityManager.getProcessesInErrorState();
        } catch (Throwable th) {
            this.f14614n.mo15856b(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
            processesInErrorState = null;
        }
        if (processesInErrorState == null) {
            return false;
        }
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (it.hasNext()) {
            if (it.next().condition == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m16708e(ICurrentDateProvider iCurrentDateProvider) {
        this.f14615o = iCurrentDateProvider.mo16682a();
        this.f14616p.set(false);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f14618r.run();
        while (!isInterrupted()) {
            this.f14610j.m16748b(this.f14618r);
            try {
                Thread.sleep(this.f14612l);
                if (this.f14611k.mo16682a() - this.f14615o > this.f14613m) {
                    if (!this.f14608e && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        this.f14614n.mo15857c(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f14616p.set(true);
                    } else if (m16707c() && this.f14616p.compareAndSet(false, true)) {
                        this.f14609i.mo16544a(new ApplicationNotResponding("Application Not Responding for at least " + this.f14613m + " ms.", this.f14610j.m16747a()));
                    }
                }
            } catch (InterruptedException e9) {
                try {
                    Thread.currentThread().interrupt();
                    this.f14614n.mo15857c(SentryLevel.WARNING, "Interrupted: %s", e9.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f14614n.mo15857c(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", e9.getMessage());
                    return;
                }
            }
        }
    }

    public ANRWatchDog(final ICurrentDateProvider iCurrentDateProvider, long j9, long j10, boolean z9, a aVar, ILogger iLogger, MainLooperHandler mainLooperHandler, Context context) {
        super("|ANR-WatchDog|");
        this.f14615o = 0L;
        this.f14616p = new AtomicBoolean(false);
        this.f14611k = iCurrentDateProvider;
        this.f14613m = j9;
        this.f14612l = j10;
        this.f14608e = z9;
        this.f14609i = aVar;
        this.f14614n = iLogger;
        this.f14610j = mainLooperHandler;
        this.f14617q = context;
        this.f14618r = new Runnable() { // from class: io.sentry.android.core.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f14605e.m16708e(iCurrentDateProvider);
            }
        };
        if (j9 < this.f14612l * 2) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", Long.valueOf(this.f14612l * 2)));
        }
    }
}
