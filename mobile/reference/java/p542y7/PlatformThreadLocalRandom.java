package p542y7;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p532x7.PlatformRandom;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y7.a, reason: use source file name */
/* JADX INFO: compiled from: PlatformThreadLocalRandom.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Ly7/a;", "Lx7/a;", "<init>", "()V", "", "from", "until", "e", "(II)I", "", "g", "(JJ)J", "Ljava/util/Random;", "h", "()Ljava/util/Random;", "impl", "kotlin-stdlib-jdk8"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlatformThreadLocalRandom extends PlatformRandom {
    @Override // p532x7.Random3
    /* JADX INFO: renamed from: e */
    public int mo40003e(int from, int until) {
        return ThreadLocalRandom.current().nextInt(from, until);
    }

    @Override // p532x7.Random3
    /* JADX INFO: renamed from: g */
    public long mo40004g(long from, long until) {
        return ThreadLocalRandom.current().nextLong(from, until);
    }

    @Override // p532x7.PlatformRandom
    /* JADX INFO: renamed from: h */
    public Random mo40000h() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        Intrinsics3.m34266f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
