package p407m3;

import java.util.concurrent.atomic.AtomicLong;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.d */
/* JADX INFO: compiled from: AtomicLong.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, m34209d2 = {"Lm3/d;", "", "", "value", "<init>", "(J)V", "a", "()J", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "atomic", "platform_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9584d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicLong atomic;

    public C9584d(long j10) {
        this.atomic = new AtomicLong(j10);
    }

    /* JADX INFO: renamed from: a */
    public final long m35000a() {
        return this.atomic.incrementAndGet();
    }
}
