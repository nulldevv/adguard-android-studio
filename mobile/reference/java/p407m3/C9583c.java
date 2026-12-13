package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicInteger;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.c */
/* JADX INFO: compiled from: AtomicInt.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Lm3/c;", "", "", "value", "<init>", "(I)V", "a", "()I", "b", "newValue", "c", "(I)I", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "atomic", "platform_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9583c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicInteger atomic;

    public C9583c(int i10) {
        this.atomic = new AtomicInteger(i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m34996a() {
        return this.atomic.get();
    }

    /* JADX INFO: renamed from: b */
    public final int m34997b() {
        return this.atomic.getAndIncrement();
    }

    /* JADX INFO: renamed from: c */
    public final int m34998c(int newValue) {
        return this.atomic.getAndSet(newValue);
    }

    /* JADX INFO: renamed from: d */
    public final void m34999d(int newValue) {
        this.atomic.set(newValue);
    }
}
