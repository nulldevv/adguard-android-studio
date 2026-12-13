package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p070H6._Ranges;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p2.j */
/* JADX INFO: compiled from: CountDownLatch.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lp2/j;", "", "", "countValue", "<init>", "(I)V", "Lm6/E;", "c", "()V", "a", "", "timeInMs", "", "b", "(J)Z", DateTokenConverter.CONVERTER_KEY, "()I", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "latch", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6869j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CountDownLatch latch;

    public C6869j(int i9) {
        this.latch = new CountDownLatch(i9);
    }

    /* JADX INFO: renamed from: a */
    public final void m23043a() {
        boolean z9 = false;
        while (true) {
            try {
                this.latch.await();
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m23044b(long timeInMs) {
        boolean zAwait;
        long nanos = TimeUnit.MILLISECONDS.toNanos(_Ranges.m2280d(timeInMs, 0L));
        boolean z9 = false;
        while (true) {
            try {
                zAwait = this.latch.await(nanos - (System.nanoTime() - System.nanoTime()), TimeUnit.NANOSECONDS);
                break;
            } catch (InterruptedException unused) {
                z9 = true;
            } catch (Throwable th) {
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
        return zAwait;
    }

    /* JADX INFO: renamed from: c */
    public final void m23045c() {
        this.latch.countDown();
    }

    /* JADX INFO: renamed from: d */
    public final int m23046d() {
        return (int) this.latch.getCount();
    }
}
