package p536y1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y1.l, reason: use source file name */
/* JADX INFO: compiled from: VpnSocketProtectorHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001c\u0010\u0016\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Ly1/l;", "", "<init>", "()V", "Ly1/k;", "protector", "Le7/E;", "c", "(Ly1/k;)V", DateTokenConverter.CONVERTER_KEY, "b", "()Ly1/k;", "", "timeoutMillis", "a", "(J)Ly1/k;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/locks/Condition;", "protectorAppeared", "Ly1/k;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VpnSocketProtectorHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ReentrantLock lock;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Condition protectorAppeared;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public VpnSocketProtector protector;

    public VpnSocketProtectorHolder() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.protectorAppeared = reentrantLock.newCondition();
    }

    /* JADX INFO: renamed from: a */
    public final VpnSocketProtector m40340a(long timeoutMillis) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            long nanos = TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
            while (this.protector == null && nanos > 0) {
                try {
                    nanos = this.protectorAppeared.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            VpnSocketProtector vpnSocketProtector = this.protector;
            reentrantLock.unlock();
            return vpnSocketProtector;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final VpnSocketProtector m40341b() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.protector;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m40342c(VpnSocketProtector protector) {
        Intrinsics3.m34267g(protector, "protector");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.protector = protector;
            this.protectorAppeared.signalAll();
            Unit unit = Unit.f31232a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m40343d(VpnSocketProtector protector) {
        Intrinsics3.m34267g(protector, "protector");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.protector == protector) {
                this.protector = null;
            }
            Unit unit = Unit.f31232a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
