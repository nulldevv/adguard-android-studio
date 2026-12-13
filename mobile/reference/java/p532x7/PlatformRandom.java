package p532x7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Random;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x7.a, reason: use source file name */
/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lx7/a;", "Lx7/c;", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "", "f", "()J", "Ljava/util/Random;", "h", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class PlatformRandom extends Random3 {
    @Override // p532x7.Random3
    /* JADX INFO: renamed from: b */
    public int mo39996b(int bitCount) {
        return Random4.m40009e(mo40000h().nextInt(), bitCount);
    }

    @Override // p532x7.Random3
    /* JADX INFO: renamed from: c */
    public int mo39997c() {
        return mo40000h().nextInt();
    }

    @Override // p532x7.Random3
    /* JADX INFO: renamed from: d */
    public int mo39998d(int until) {
        return mo40000h().nextInt(until);
    }

    @Override // p532x7.Random3
    /* JADX INFO: renamed from: f */
    public long mo39999f() {
        return mo40000h().nextLong();
    }

    /* JADX INFO: renamed from: h */
    public abstract Random mo40000h();
}
