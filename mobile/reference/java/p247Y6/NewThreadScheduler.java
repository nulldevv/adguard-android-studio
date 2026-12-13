package p247Y6;

import java.util.concurrent.ThreadFactory;
import p157P6.Scheduler2;

/* JADX INFO: renamed from: Y6.f, reason: use source file name */
/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NewThreadScheduler extends Scheduler2 {

    /* JADX INFO: renamed from: d */
    public static final RxThreadFactory f12470d = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: c */
    public final ThreadFactory f12471c;

    public NewThreadScheduler() {
        this(f12470d);
    }

    @Override // p157P6.Scheduler2
    /* JADX INFO: renamed from: c */
    public Scheduler2.b mo9287c() {
        return new NewThreadWorker(this.f12471c);
    }

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.f12471c = threadFactory;
    }
}
