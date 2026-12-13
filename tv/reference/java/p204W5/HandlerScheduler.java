package p204W5;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import p213X5.Scheduler2;
import p222Y5.Disposable;
import p346j6.RxJavaPlugins;

/* JADX INFO: renamed from: W5.c, reason: use source file name */
/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public final Handler f6121c;

    /* JADX INFO: renamed from: d */
    public final boolean f6122d;

    /* JADX INFO: renamed from: W5.c$a */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final Handler f6123e;

        /* JADX INFO: renamed from: i */
        public final boolean f6124i;

        /* JADX INFO: renamed from: j */
        public volatile boolean f6125j;

        public a(Handler handler, boolean z9) {
            this.f6123e = handler;
            this.f6124i = z9;
        }

        @Override // p213X5.Scheduler2.b
        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: c */
        public Disposable mo7358c(Runnable runnable, long j9, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f6125j) {
                return Disposable.m8294e();
            }
            b bVar = new b(this.f6123e, RxJavaPlugins.m18858l(runnable));
            Message messageObtain = Message.obtain(this.f6123e, bVar);
            messageObtain.obj = this;
            if (this.f6124i) {
                messageObtain.setAsynchronous(true);
            }
            this.f6123e.sendMessageDelayed(messageObtain, timeUnit.toMillis(j9));
            if (!this.f6125j) {
                return bVar;
            }
            this.f6123e.removeCallbacks(bVar);
            return Disposable.m8294e();
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            this.f6125j = true;
            this.f6123e.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: renamed from: W5.c$b */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class b implements Runnable, Disposable {

        /* JADX INFO: renamed from: e */
        public final Handler f6126e;

        /* JADX INFO: renamed from: i */
        public final Runnable f6127i;

        /* JADX INFO: renamed from: j */
        public volatile boolean f6128j;

        public b(Handler handler, Runnable runnable) {
            this.f6126e = handler;
            this.f6127i = runnable;
        }

        @Override // p222Y5.Disposable
        public void dispose() {
            this.f6126e.removeCallbacks(this);
            this.f6128j = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6127i.run();
            } catch (Throwable th) {
                RxJavaPlugins.m18857k(th);
            }
        }
    }

    public HandlerScheduler(Handler handler, boolean z9) {
        this.f6121c = handler;
        this.f6122d = z9;
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new a(this.f6121c, this.f6122d);
    }

    @Override // p213X5.Scheduler2
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public Disposable mo7357d(Runnable runnable, long j9, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.f6121c, RxJavaPlugins.m18858l(runnable));
        Message messageObtain = Message.obtain(this.f6121c, bVar);
        if (this.f6122d) {
            messageObtain.setAsynchronous(true);
        }
        this.f6121c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j9));
        return bVar;
    }
}
