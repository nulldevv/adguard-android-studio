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
/* JADX INFO: loaded from: classes2.dex */
public final class HostnameCache {

    /* JADX INFO: renamed from: g */
    public static final long f14120g = TimeUnit.HOURS.toMillis(5);

    /* JADX INFO: renamed from: h */
    public static final long f14121h = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: i */
    public static HostnameCache f14122i;

    /* JADX INFO: renamed from: a */
    public final long f14123a;

    /* JADX INFO: renamed from: b */
    public volatile String f14124b;

    /* JADX INFO: renamed from: c */
    public volatile long f14125c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f14126d;

    /* JADX INFO: renamed from: e */
    public final Callable<InetAddress> f14127e;

    /* JADX INFO: renamed from: f */
    public final ExecutorService f14128f;

    /* JADX INFO: renamed from: io.sentry.F$b */
    /* JADX INFO: compiled from: HostnameCache.java */
    public static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: e */
        public int f14129e;

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryHostnameCache-");
            int i9 = this.f14129e;
            this.f14129e = i9 + 1;
            sb.append(i9);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public HostnameCache() {
        this(f14120g);
    }

    /* JADX INFO: renamed from: e */
    public static HostnameCache m15965e() {
        if (f14122i == null) {
            f14122i = new HostnameCache();
        }
        return f14122i;
    }

    /* JADX INFO: renamed from: c */
    public void m15967c() {
        this.f14128f.shutdown();
    }

    /* JADX INFO: renamed from: d */
    public String m15968d() {
        if (this.f14125c < System.currentTimeMillis() && this.f14126d.compareAndSet(false, true)) {
            m15971i();
        }
        return this.f14124b;
    }

    /* JADX INFO: renamed from: f */
    public final void m15969f() {
        this.f14125c = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1L);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Void m15970h() {
        try {
            this.f14124b = this.f14127e.call().getCanonicalHostName();
            this.f14125c = System.currentTimeMillis() + this.f14123a;
            return null;
        } finally {
            this.f14126d.set(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m15971i() {
        try {
            this.f14128f.submit(new Callable() { // from class: io.sentry.E
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f14117e.m15970h();
                }
            }).get(f14121h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            m15969f();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            m15969f();
        }
    }

    public HostnameCache(long j9) {
        this(j9, new Callable() { // from class: io.sentry.D
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return InetAddress.getLocalHost();
            }
        });
    }

    public HostnameCache(long j9, Callable<InetAddress> callable) {
        this.f14126d = new AtomicBoolean(false);
        this.f14128f = Executors.newSingleThreadExecutor(new b());
        this.f14123a = j9;
        this.f14127e = (Callable) Objects.m18574c(callable, "getLocalhost is required");
        m15971i();
    }
}
