package p316g6;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: g6.h, reason: use source file name */
/* JADX INFO: compiled from: RxThreadFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public final String f13564e;

    /* JADX INFO: renamed from: i */
    public final int f13565i;

    /* JADX INFO: renamed from: j */
    public final boolean f13566j;

    /* JADX INFO: renamed from: g6.h$a */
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
        String str = this.f13564e + CoreConstants.DASH_CHAR + incrementAndGet();
        Thread aVar = this.f13566j ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f13565i);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f13564e + "]";
    }

    public RxThreadFactory(String str, int i9) {
        this(str, i9, false);
    }

    public RxThreadFactory(String str, int i9, boolean z9) {
        this.f13564e = str;
        this.f13565i = i9;
        this.f13566j = z9;
    }
}
