package p407m3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.w */
/* JADX INFO: compiled from: Lock.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001c\u0010\u000f\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lm3/w;", "", "<init>", "()V", "Le7/E;", "b", DateTokenConverter.CONVERTER_KEY, "a", "c", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/locks/Condition;", "condition", "", "J", "signals", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9603w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ReentrantLock lock;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Condition condition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long signals;

    public C9603w() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    /* JADX INFO: renamed from: a */
    public final void m35065a() throws InterruptedException {
        this.condition.await();
    }

    /* JADX INFO: renamed from: b */
    public final void m35066b() {
        this.lock.lock();
    }

    /* JADX INFO: renamed from: c */
    public final void m35067c() {
        this.condition.signalAll();
        this.signals++;
    }

    /* JADX INFO: renamed from: d */
    public final void m35068d() {
        this.lock.unlock();
    }
}
