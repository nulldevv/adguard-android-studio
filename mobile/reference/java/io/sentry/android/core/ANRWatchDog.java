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
/* JADX INFO: loaded from: classes3.dex */
public final class ANRWatchDog extends Thread {

    /* JADX INFO: renamed from: e */
    public final boolean f34460e;

    /* JADX INFO: renamed from: i */
    public final a f34461i;

    /* JADX INFO: renamed from: j */
    public final MainLooperHandler f34462j;

    /* JADX INFO: renamed from: k */
    public final ICurrentDateProvider f34463k;

    /* JADX INFO: renamed from: l */
    public long f34464l;

    /* JADX INFO: renamed from: m */
    public final long f34465m;

    /* JADX INFO: renamed from: n */
    public final ILogger f34466n;

    /* JADX INFO: renamed from: o */
    public volatile long f34467o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f34468p;

    /* JADX INFO: renamed from: q */
    public final Context f34469q;

    /* JADX INFO: renamed from: r */
    public final Runnable f34470r;

    /* JADX INFO: renamed from: io.sentry.android.core.c$a */
    /* JADX INFO: compiled from: ANRWatchDog.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo30724a(ApplicationNotResponding applicationNotResponding);
    }

    public ANRWatchDog(long j10, boolean z9, a aVar, ILogger iLogger, Context context) {
        this(new ICurrentDateProvider() { // from class: io.sentry.android.core.a
            @Override // io.sentry.transport.ICurrentDateProvider
            /* JADX INFO: renamed from: a */
            public final long mo30862a() {
                return SystemClock.uptimeMillis();
            }
        }, j10, 500L, z9, aVar, iLogger, new MainLooperHandler(), context);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30887c() {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) this.f34469q.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        try {
            processesInErrorState = activityManager.getProcessesInErrorState();
        } catch (Throwable th) {
            this.f34466n.mo30036b(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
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
    public final /* synthetic */ void m30888e(ICurrentDateProvider iCurrentDateProvider) {
        this.f34467o = iCurrentDateProvider.mo30862a();
        this.f34468p.set(false);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f34470r.run();
        while (!isInterrupted()) {
            this.f34462j.m30928b(this.f34470r);
            try {
                Thread.sleep(this.f34464l);
                if (this.f34463k.mo30862a() - this.f34467o > this.f34465m) {
                    if (!this.f34460e && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        this.f34466n.mo30037c(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f34468p.set(true);
                    } else if (m30887c() && this.f34468p.compareAndSet(false, true)) {
                        this.f34461i.mo30724a(new ApplicationNotResponding("Application Not Responding for at least " + this.f34465m + " ms.", this.f34462j.m30927a()));
                    }
                }
            } catch (InterruptedException e10) {
                try {
                    Thread.currentThread().interrupt();
                    this.f34466n.mo30037c(SentryLevel.WARNING, "Interrupted: %s", e10.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f34466n.mo30037c(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", e10.getMessage());
                    return;
                }
            }
        }
    }

    public ANRWatchDog(final ICurrentDateProvider iCurrentDateProvider, long j10, long j11, boolean z9, a aVar, ILogger iLogger, MainLooperHandler mainLooperHandler, Context context) {
        super("|ANR-WatchDog|");
        this.f34467o = 0L;
        this.f34468p = new AtomicBoolean(false);
        this.f34463k = iCurrentDateProvider;
        this.f34465m = j10;
        this.f34464l = j11;
        this.f34460e = z9;
        this.f34461i = aVar;
        this.f34466n = iLogger;
        this.f34462j = mainLooperHandler;
        this.f34469q = context;
        this.f34470r = new Runnable() { // from class: io.sentry.android.core.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f34457e.m30888e(iCurrentDateProvider);
            }
        };
        if (j10 < this.f34464l * 2) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", Long.valueOf(this.f34464l * 2)));
        }
    }
}
