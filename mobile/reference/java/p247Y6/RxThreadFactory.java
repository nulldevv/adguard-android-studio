package p247Y6;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: Y6.h, reason: use source file name */
/* JADX INFO: compiled from: RxThreadFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public final String f12474e;

    /* JADX INFO: renamed from: i */
    public final int f12475i;

    /* JADX INFO: renamed from: j */
    public final boolean f12476j;

    /* JADX INFO: renamed from: Y6.h$a */
    /* JADX INFO: compiled from: RxThreadFactory.java */
    public static final class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f12474e + CoreConstants.DASH_CHAR + incrementAndGet();
        Thread aVar = this.f12476j ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f12475i);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f12474e + "]";
    }

    public RxThreadFactory(String str, int i10) {
        this(str, i10, false);
    }

    public RxThreadFactory(String str, int i10, boolean z9) {
        this.f12474e = str;
        this.f12475i = i10;
        this.f12476j = z9;
    }
}
