package p147O6;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import p157P6.Scheduler2;
import p167Q6.Disposable;
import p283b7.RxJavaPlugins;

/* JADX INFO: renamed from: O6.c, reason: use source file name */
/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: c */
    public final Handler f7951c;

    /* JADX INFO: renamed from: d */
    public final boolean f7952d;

    /* JADX INFO: renamed from: O6.c$a */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class a extends Scheduler2.b {

        /* JADX INFO: renamed from: e */
        public final Handler f7953e;

        /* JADX INFO: renamed from: i */
        public final boolean f7954i;

        /* JADX INFO: renamed from: j */
        public volatile boolean f7955j;

        public a(Handler handler, boolean z9) {
            this.f7953e = handler;
            this.f7954i = z9;
        }

        @Override // p157P6.Scheduler2.b
        @SuppressLint({"NewApi"})
        /* JADX INFO: renamed from: c */
        public Disposable mo9289c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f7955j) {
                return Disposable.m10244e();
            }
            b bVar = new b(this.f7953e, RxJavaPlugins.m15687l(runnable));
            Message messageObtain = Message.obtain(this.f7953e, bVar);
            messageObtain.obj = this;
            if (this.f7954i) {
                messageObtain.setAsynchronous(true);
            }
            this.f7953e.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
            if (!this.f7955j) {
                return bVar;
            }
            this.f7953e.removeCallbacks(bVar);
            return Disposable.m10244e();
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            this.f7955j = true;
            this.f7953e.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: renamed from: O6.c$b */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class b implements Runnable, Disposable {

        /* JADX INFO: renamed from: e */
        public final Handler f7956e;

        /* JADX INFO: renamed from: i */
        public final Runnable f7957i;

        /* JADX INFO: renamed from: j */
        public volatile boolean f7958j;

        public b(Handler handler, Runnable runnable) {
            this.f7956e = handler;
            this.f7957i = runnable;
        }

        @Override // p167Q6.Disposable
        public void dispose() {
            this.f7956e.removeCallbacks(this);
            this.f7958j = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7957i.run();
            } catch (Throwable th) {
                RxJavaPlugins.m15686k(th);
            }
        }
    }

    public HandlerScheduler(Handler handler, boolean z9) {
        this.f7951c = handler;
        this.f7952d = z9;
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new a(this.f7951c, this.f7952d);
    }

    @Override // p157P6.Scheduler2
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public Disposable mo9288d(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.f7951c, RxJavaPlugins.m15687l(runnable));
        Message messageObtain = Message.obtain(this.f7951c, bVar);
        if (this.f7952d) {
            messageObtain.setAsynchronous(true);
        }
        this.f7951c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
        return bVar;
    }
}
