package p052F6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Random;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: F6.a, reason: use source file name */
/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"LF6/a;", "LF6/c;", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "", "f", "()J", "Ljava/util/Random;", "h", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class PlatformRandom extends Random {
    @Override // p052F6.Random
    /* JADX INFO: renamed from: b */
    public int mo1646b(int bitCount) {
        return Random2.m1659e(mo1650h().nextInt(), bitCount);
    }

    @Override // p052F6.Random
    /* JADX INFO: renamed from: c */
    public int mo1647c() {
        return mo1650h().nextInt();
    }

    @Override // p052F6.Random
    /* JADX INFO: renamed from: d */
    public int mo1648d(int until) {
        return mo1650h().nextInt(until);
    }

    @Override // p052F6.Random
    /* JADX INFO: renamed from: f */
    public long mo1649f() {
        return mo1650h().nextLong();
    }

    /* JADX INFO: renamed from: h */
    public abstract Random mo1650h();
}
