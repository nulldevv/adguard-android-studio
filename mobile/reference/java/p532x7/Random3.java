package p532x7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.Serializable;
import p422n7.PlatformImplementations2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: x7.c, reason: use source file name */
/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\b'\u0018\u0000 \r2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"Lx7/c;", "", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "from", "e", "(II)I", "", "f", "()J", "g", "(JJ)J", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class Random3 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Random3 f41836i = PlatformImplementations2.f37637a.mo35436b();

    /* JADX INFO: renamed from: x7.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Random.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lx7/c$a;", "Lx7/c;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "from", "e", "(II)I", "", "f", "()J", "g", "(JJ)J", "defaultRandom", "Lx7/c;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends Random3 implements Serializable {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: b */
        public int mo39996b(int bitCount) {
            return Random3.f41836i.mo39996b(bitCount);
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: c */
        public int mo39997c() {
            return Random3.f41836i.mo39997c();
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: d */
        public int mo39998d(int until) {
            return Random3.f41836i.mo39998d(until);
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: e */
        public int mo40003e(int from, int until) {
            return Random3.f41836i.mo40003e(from, until);
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: f */
        public long mo39999f() {
            return Random3.f41836i.mo39999f();
        }

        @Override // p532x7.Random3
        /* JADX INFO: renamed from: g */
        public long mo40004g(long from, long until) {
            return Random3.f41836i.mo40004g(from, until);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo39996b(int bitCount);

    /* JADX INFO: renamed from: c */
    public int mo39997c() {
        return mo39996b(32);
    }

    /* JADX INFO: renamed from: d */
    public int mo39998d(int until) {
        return mo40003e(0, until);
    }

    /* JADX INFO: renamed from: e */
    public int mo40003e(int from, int until) {
        int iMo39997c;
        int i10;
        int iMo39996b;
        Random4.m40006b(from, until);
        int i11 = until - from;
        if (i11 > 0 || i11 == Integer.MIN_VALUE) {
            if (((-i11) & i11) == i11) {
                iMo39996b = mo39996b(Random4.m40008d(i11));
            } else {
                do {
                    iMo39997c = mo39997c() >>> 1;
                    i10 = iMo39997c % i11;
                } while ((iMo39997c - i10) + (i11 - 1) < 0);
                iMo39996b = i10;
            }
            return from + iMo39996b;
        }
        while (true) {
            int iMo39997c2 = mo39997c();
            if (from <= iMo39997c2 && iMo39997c2 < until) {
                return iMo39997c2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public long mo39999f() {
        return (((long) mo39997c()) << 32) + ((long) mo39997c());
    }

    /* JADX INFO: renamed from: g */
    public long mo40004g(long from, long until) {
        long jMo39999f;
        long j10;
        long jMo39996b;
        int iMo39997c;
        Random4.m40007c(from, until);
        long j11 = until - from;
        if (j11 > 0) {
            if (((-j11) & j11) == j11) {
                int i10 = (int) j11;
                int i11 = (int) (j11 >>> 32);
                if (i10 != 0) {
                    iMo39997c = mo39996b(Random4.m40008d(i10));
                } else if (i11 == 1) {
                    iMo39997c = mo39997c();
                } else {
                    jMo39996b = (((long) mo39996b(Random4.m40008d(i11))) << 32) + (((long) mo39997c()) & 4294967295L);
                }
                jMo39996b = ((long) iMo39997c) & 4294967295L;
            } else {
                do {
                    jMo39999f = mo39999f() >>> 1;
                    j10 = jMo39999f % j11;
                } while ((jMo39999f - j10) + (j11 - 1) < 0);
                jMo39996b = j10;
            }
            return from + jMo39996b;
        }
        while (true) {
            long jMo39999f2 = mo39999f();
            if (from <= jMo39999f2 && jMo39999f2 < until) {
                return jMo39999f2;
            }
        }
    }
}
