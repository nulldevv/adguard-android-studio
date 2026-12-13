package p553z8;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z8.d, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public class locks2 implements locks4 {

    /* JADX INFO: renamed from: b */
    public final Lock f42521b;

    /* JADX WARN: Multi-variable type inference failed */
    public locks2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p553z8.locks4
    /* JADX INFO: renamed from: a */
    public void mo40837a() {
        this.f42521b.unlock();
    }

    @Override // p553z8.locks4
    /* JADX INFO: renamed from: b */
    public void mo40836b() {
        this.f42521b.lock();
    }

    /* JADX INFO: renamed from: c */
    public final Lock m40838c() {
        return this.f42521b;
    }

    public locks2(Lock lock) {
        Intrinsics3.m34267g(lock, "lock");
        this.f42521b = lock;
    }

    public /* synthetic */ locks2(Lock lock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
