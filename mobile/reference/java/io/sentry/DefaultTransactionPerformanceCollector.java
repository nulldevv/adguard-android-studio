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
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultTransactionPerformanceCollector implements TransactionPerformanceCollector {

    /* JADX INFO: renamed from: f */
    public final boolean f35380f;

    /* JADX INFO: renamed from: g */
    public final SentryOptions f35381g;

    /* JADX INFO: renamed from: a */
    public final Object f35375a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile Timer f35376b = null;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<PerformanceCollectionData>> f35377c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f35382h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public long f35383i = 0;

    /* JADX INFO: renamed from: d */
    public final List<IPerformanceSnapshotCollector> f35378d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List<IPerformanceContinuousCollector> f35379e = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.m$a */
    /* JADX INFO: compiled from: DefaultTransactionPerformanceCollector.java */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Iterator it = DefaultTransactionPerformanceCollector.this.f35378d.iterator();
            while (it.hasNext()) {
                ((IPerformanceSnapshotCollector) it.next()).mo30378e();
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
            if (jCurrentTimeMillis - DefaultTransactionPerformanceCollector.this.f35383i < 10) {
                return;
            }
            DefaultTransactionPerformanceCollector.this.f35383i = jCurrentTimeMillis;
            PerformanceCollectionData performanceCollectionData = new PerformanceCollectionData();
            Iterator it = DefaultTransactionPerformanceCollector.this.f35378d.iterator();
            while (it.hasNext()) {
                ((IPerformanceSnapshotCollector) it.next()).mo30377c(performanceCollectionData);
            }
            Iterator it2 = DefaultTransactionPerformanceCollector.this.f35377c.values().iterator();
            while (it2.hasNext()) {
                ((List) it2.next()).add(performanceCollectionData);
            }
        }
    }

    public DefaultTransactionPerformanceCollector(SentryOptions sentryOptions) {
        boolean z9 = false;
        this.f35381g = (SentryOptions) Objects.m32754c(sentryOptions, "The options object is required.");
        for (IPerformanceCollector iPerformanceCollector : sentryOptions.getPerformanceCollectors()) {
            if (iPerformanceCollector instanceof IPerformanceSnapshotCollector) {
                this.f35378d.add((IPerformanceSnapshotCollector) iPerformanceCollector);
            }
            if (iPerformanceCollector instanceof IPerformanceContinuousCollector) {
                this.f35379e.add((IPerformanceContinuousCollector) iPerformanceCollector);
            }
        }
        if (this.f35378d.isEmpty() && this.f35379e.isEmpty()) {
            z9 = true;
        }
        this.f35380f = z9;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: a */
    public void mo30221a(ISpan iSpan) {
        Iterator<IPerformanceContinuousCollector> it = this.f35379e.iterator();
        while (it.hasNext()) {
            it.next().mo30372a(iSpan);
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: b */
    public void mo30222b(ISpan iSpan) {
        Iterator<IPerformanceContinuousCollector> it = this.f35379e.iterator();
        while (it.hasNext()) {
            it.next().mo30373b(iSpan);
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<PerformanceCollectionData> m31838j(ITransaction iTransaction) {
        this.f35381g.getLogger().mo30037c(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", iTransaction.getName(), iTransaction.mo30130q().m30266k().toString());
        List<PerformanceCollectionData> listRemove = this.f35377c.remove(iTransaction.mo30127n().toString());
        Iterator<IPerformanceContinuousCollector> it = this.f35379e.iterator();
        while (it.hasNext()) {
            it.next().mo30372a(iTransaction);
        }
        if (this.f35377c.isEmpty()) {
            close();
        }
        return listRemove;
    }

    @Override // io.sentry.TransactionPerformanceCollector
    public void close() {
        this.f35381g.getLogger().mo30037c(SentryLevel.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f35377c.clear();
        Iterator<IPerformanceContinuousCollector> it = this.f35379e.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        if (this.f35382h.getAndSet(false)) {
            synchronized (this.f35375a) {
                try {
                    if (this.f35376b != null) {
                        this.f35376b.cancel();
                        this.f35376b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // io.sentry.TransactionPerformanceCollector
    /* JADX INFO: renamed from: d */
    public void mo30224d(final ITransaction iTransaction) {
        if (this.f35380f) {
            this.f35381g.getLogger().mo30037c(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator<IPerformanceContinuousCollector> it = this.f35379e.iterator();
        while (it.hasNext()) {
            it.next().mo30373b(iTransaction);
        }
        if (!this.f35377c.containsKey(iTransaction.mo30127n().toString())) {
            this.f35377c.put(iTransaction.mo30127n().toString(), new ArrayList());
            try {
                this.f35381g.getExecutorService().mo30158b(new Runnable() { // from class: io.sentry.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f35372e.m31838j(iTransaction);
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            } catch (RejectedExecutionException e10) {
                this.f35381g.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. Performance collector will not be automatically finished. Did you call Sentry.close()?", e10);
            }
        }
        if (this.f35382h.getAndSet(true)) {
            return;
        }
        synchronized (this.f35375a) {
            try {
                if (this.f35376b == null) {
                    this.f35376b = new Timer(true);
                }
                this.f35376b.schedule(new a(), 0L);
                this.f35376b.scheduleAtFixedRate(new b(), 100L, 100L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
