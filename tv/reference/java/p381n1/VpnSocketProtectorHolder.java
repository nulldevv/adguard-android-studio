package p381n1;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n1.l, reason: use source file name */
/* JADX INFO: compiled from: VpnSocketProtectorHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u001c\u0010\u0014\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Ln1/l;", "", "<init>", "()V", "Ln1/k;", "protector", "Lm6/E;", "b", "(Ln1/k;)V", "c", "", "timeoutMillis", "a", "(J)Ln1/k;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/locks/Condition;", "protectorAppeared", "Ln1/k;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public final VpnSocketProtector m21825a(long timeoutMillis) {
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
    public final void m21826b(VpnSocketProtector protector) {
        Intrinsics.m19859f(protector, "protector");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.protector = protector;
            this.protectorAppeared.signalAll();
            Unit unit = Unit.f18551a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21827c(VpnSocketProtector protector) {
        Intrinsics.m19859f(protector, "protector");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.protector == protector) {
                this.protector = null;
            }
            Unit unit = Unit.f18551a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
