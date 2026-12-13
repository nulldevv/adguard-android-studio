package p316g6;

import java.util.concurrent.ThreadFactory;
import p213X5.Scheduler2;

/* JADX INFO: renamed from: g6.f, reason: use source file name */
/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NewThreadScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: d */
    public static final RxThreadFactory f13560d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f13561c;

    public NewThreadScheduler() {
        this(f13560d);
    }

    @Override // p213X5.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo7356c() {
        return new NewThreadWorker(this.f13561c);
    }

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.f13561c = threadFactory;
    }
}
