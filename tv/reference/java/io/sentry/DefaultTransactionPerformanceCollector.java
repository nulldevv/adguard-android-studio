package io.sentry;

import androidx.work.WorkRequest;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.m, reason: use source file name */
/* JADX INFO: compiled from: DefaultTransactionPerformanceCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultTransactionPerformanceCollector implements TransactionPerformanceCollector {

    /* JADX INFO: renamed from: f */
    public final boolean f15528f;

    /* JADX INFO: renamed from: g */
    public final SentryOptions f15529g;

    /* JADX INFO: renamed from: a */
    public final Object f15523a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile Timer f15524b = null;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<PerformanceCollectionData>> f15525c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f15530h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public long f15531i = 0;

    /* JADX INFO: renamed from: d */
    public final List<IPerformanceSnapshotCollector> f15526d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List<IPerformanceContinuousCollector> f15527e = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.m$a */
    /* JADX INFO: compiled from: DefaultTransactionPerformanceCollector.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Iterator it = DefaultTransactionPerformanceCollector.this.f15526d.iterator();
            while (it.hasNext()) {
                ((IPerformanceSnapshotCollector) it.next()).mo16198e();
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.m$b */
    /* JADX INFO: compiled from: DefaultTransactionPerformanceCollector.java */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - DefaultTransactionPerformanceCollector.this.f15531i < 10) {
                return;
            }
            DefaultTransactionPerformanceCollector.this.f15531i = jCurrentTimeMillis;
            PerformanceCollectionData performanceCollectionData = new PerformanceCollectionData();
            Iterator it = DefaultTransactionPerformanceCollector.this.f15526d.iterator();
            while (it.hasNext()) {
                ((IPerformanceSnapshotCollector) it.next()).mo16197c(performanceCollectionData);
            }
            Iterator it2 = DefaultTransactionPerformanceCollector.this.f15525c.values().iterator();
            while (it2.hasNext()) {
                ((List) it2.next()).add(performanceCollectionData);
            }
        }
    }

    public DefaultTransactionPerformanceCollector(SentryOptions sentryOptions) {
        boolean z9 = false;
        this.f15529g = (SentryOptions) Objects.m18574c(sentryOptions, "The options object is required.");
        for (IPerformanceCollector iPerformanceCollector : sentryOptions.getPerformanceCollectors()) {
            if (iPerformanceCollector instanceof IPerformanceSnapshotCollector) {
                this.f15526d.add((IPerformanceSnapshotCollector) iPerformanceCollector);
            }
            if (iPerformanceCollector instanceof IPerformanceContinuousCollector) {
                this.f15527e.add((IPerformanceContinuousCollector) iPerformanceCollector);
            }
        }
        if (this.f15526d.isEmpty() && this.f15527e.isEmpty()) {
            z9 = true;
        }
        this.f15528f = z9;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: a */
    public void mo16041a(ISpan iSpan) {
        Iterator<IPerformanceContinuousCollector> it = this.f15527e.iterator();
        while (it.hasNext()) {
            it.next().mo16192a(iSpan);
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: b */
    public void mo16042b(ISpan iSpan) {
        Iterator<IPerformanceContinuousCollector> it = this.f15527e.iterator();
        while (it.hasNext()) {
            it.next().mo16193b(iSpan);
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<PerformanceCollectionData> m17658j(ITransaction iTransaction) {
        this.f15529g.getLogger().mo15857c(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", iTransaction.getName(), iTransaction.mo15950q().m16086k().toString());
        List<PerformanceCollectionData> listRemove = this.f15525c.remove(iTransaction.mo15947n().toString());
        Iterator<IPerformanceContinuousCollector> it = this.f15527e.iterator();
        while (it.hasNext()) {
            it.next().mo16192a(iTransaction);
        }
        if (this.f15525c.isEmpty()) {
            close();
        }
        return listRemove;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    public void close() {
        this.f15529g.getLogger().mo15857c(SentryLevel.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f15525c.clear();
        Iterator<IPerformanceContinuousCollector> it = this.f15527e.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        if (this.f15530h.getAndSet(false)) {
            synchronized (this.f15523a) {
                try {
                    if (this.f15524b != null) {
                        this.f15524b.cancel();
                        this.f15524b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: d */
    public void mo16044d(final ITransaction iTransaction) {
        if (this.f15528f) {
            this.f15529g.getLogger().mo15857c(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator<IPerformanceContinuousCollector> it = this.f15527e.iterator();
        while (it.hasNext()) {
            it.next().mo16193b(iTransaction);
        }
        if (!this.f15525c.containsKey(iTransaction.mo15947n().toString())) {
            this.f15525c.put(iTransaction.mo15947n().toString(), new ArrayList());
            try {
                this.f15529g.getExecutorService().mo15978b(new Runnable() { // from class: io.sentry.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f15520e.m17658j(iTransaction);
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            } catch (RejectedExecutionException e9) {
                this.f15529g.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. Performance collector will not be automatically finished. Did you call Sentry.close()?", e9);
            }
        }
        if (this.f15530h.getAndSet(true)) {
            return;
        }
        synchronized (this.f15523a) {
            try {
                if (this.f15524b == null) {
                    this.f15524b = new Timer(true);
                }
                this.f15524b.schedule(new a(), 0L);
                this.f15524b.scheduleAtFixedRate(new b(), 100L, 100L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
