package p071H7;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H7.d, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public class locks2 implements locks4 {

    /* JADX INFO: renamed from: b */
    public final Lock f1946b;

    /* JADX WARN: Multi-variable type inference failed */
    public locks2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p071H7.locks4
    /* JADX INFO: renamed from: a */
    public void mo2295a() {
        this.f1946b.unlock();
    }

    @Override // p071H7.locks4
    /* JADX INFO: renamed from: b */
    public void mo2294b() {
        this.f1946b.lock();
    }

    /* JADX INFO: renamed from: c */
    public final Lock m2296c() {
        return this.f1946b;
    }

    public locks2(Lock lock) {
        Intrinsics.m19859f(lock, "lock");
        this.f1946b = lock;
    }

    public /* synthetic */ locks2(Lock lock, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
