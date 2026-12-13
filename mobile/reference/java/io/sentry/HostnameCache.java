package io.sentry;

import io.sentry.util.Objects;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.F, reason: use source file name */
/* JADX INFO: compiled from: HostnameCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HostnameCache {

    /* JADX INFO: renamed from: g */
    public static final long f33972g = TimeUnit.HOURS.toMillis(5);

    /* JADX INFO: renamed from: h */
    public static final long f33973h = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: i */
    public static HostnameCache f33974i;

    /* JADX INFO: renamed from: a */
    public final long f33975a;

    /* JADX INFO: renamed from: b */
    public volatile String f33976b;

    /* JADX INFO: renamed from: c */
    public volatile long f33977c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f33978d;

    /* JADX INFO: renamed from: e */
    public final Callable<InetAddress> f33979e;

    /* JADX INFO: renamed from: f */
    public final ExecutorService f33980f;

    /* JADX INFO: renamed from: io.sentry.F$b */
    /* JADX INFO: compiled from: HostnameCache.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f33981e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryHostnameCache-");
            int i10 = this.f33981e;
            this.f33981e = i10 + 1;
            sb.append(i10);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public HostnameCache() {
        this(f33972g);
    }

    /* JADX INFO: renamed from: e */
    public static HostnameCache m30145e() {
        if (f33974i == null) {
            f33974i = new HostnameCache();
        }
        return f33974i;
    }

    /* JADX INFO: renamed from: c */
    public void m30147c() {
        this.f33980f.shutdown();
    }

    /* JADX INFO: renamed from: d */
    public String m30148d() {
        if (this.f33977c < System.currentTimeMillis() && this.f33978d.compareAndSet(false, true)) {
            m30151i();
        }
        return this.f33976b;
    }

    /* JADX INFO: renamed from: f */
    public final void m30149f() {
        this.f33977c = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1L);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Void m30150h() {
        try {
            this.f33976b = this.f33979e.call().getCanonicalHostName();
            this.f33977c = System.currentTimeMillis() + this.f33975a;
            return null;
        } finally {
            this.f33978d.set(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m30151i() {
        try {
            this.f33980f.submit(new Callable() { // from class: io.sentry.E
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f33969e.m30150h();
                }
            }).get(f33973h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            m30149f();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            m30149f();
        }
    }

    public HostnameCache(long j10) {
        this(j10, new Callable() { // from class: io.sentry.D
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return InetAddress.getLocalHost();
            }
        });
    }

    public HostnameCache(long j10, Callable<InetAddress> callable) {
        this.f33978d = new AtomicBoolean(false);
        this.f33980f = Executors.newSingleThreadExecutor(new b());
        this.f33975a = j10;
        this.f33979e = (Callable) Objects.m32754c(callable, "getLocalhost is required");
        m30151i();
    }
}
