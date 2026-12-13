package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicInteger;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p2.c */
/* JADX INFO: compiled from: AtomicInt.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"Lp2/c;", "", "", "value", "<init>", "(I)V", "a", "()I", "b", "newValue", "c", "(I)I", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "atomic", "platform_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6862c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicInteger atomic;

    public C6862c(int i9) {
        this.atomic = new AtomicInteger(i9);
    }

    /* JADX INFO: renamed from: a */
    public final int m23014a() {
        return this.atomic.get();
    }

    /* JADX INFO: renamed from: b */
    public final int m23015b() {
        return this.atomic.getAndIncrement();
    }

    /* JADX INFO: renamed from: c */
    public final int m23016c(int newValue) {
        return this.atomic.getAndSet(newValue);
    }

    /* JADX INFO: renamed from: d */
    public final void m23017d(int newValue) {
        this.atomic.set(newValue);
    }
}
