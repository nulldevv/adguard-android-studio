package p052F6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.Serializable;
import p466v6.PlatformImplementations2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: F6.c, reason: use source file name */
/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\b'\u0018\u0000 \r2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LF6/c;", "", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "from", "e", "(II)I", "", "f", "()J", "g", "(JJ)J", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class Random {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Random f1353i = PlatformImplementations2.f21157a.mo25461b();

    /* JADX INFO: renamed from: F6.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Random.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LF6/c$a;", "LF6/c;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "bitCount", "b", "(I)I", "c", "()I", "until", DateTokenConverter.CONVERTER_KEY, "from", "e", "(II)I", "", "f", "()J", "g", "(JJ)J", "defaultRandom", "LF6/c;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends Random implements Serializable {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: b */
        public int mo1646b(int bitCount) {
            return Random.f1353i.mo1646b(bitCount);
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: c */
        public int mo1647c() {
            return Random.f1353i.mo1647c();
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: d */
        public int mo1648d(int until) {
            return Random.f1353i.mo1648d(until);
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: e */
        public int mo1653e(int from, int until) {
            return Random.f1353i.mo1653e(from, until);
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: f */
        public long mo1649f() {
            return Random.f1353i.mo1649f();
        }

        @Override // p052F6.Random
        /* JADX INFO: renamed from: g */
        public long mo1654g(long from, long until) {
            return Random.f1353i.mo1654g(from, until);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo1646b(int bitCount);

    /* JADX INFO: renamed from: c */
    public int mo1647c() {
        return mo1646b(32);
    }

    /* JADX INFO: renamed from: d */
    public int mo1648d(int until) {
        return mo1653e(0, until);
    }

    /* JADX INFO: renamed from: e */
    public int mo1653e(int from, int until) {
        int iMo1647c;
        int i9;
        int iMo1646b;
        Random2.m1656b(from, until);
        int i10 = until - from;
        if (i10 > 0 || i10 == Integer.MIN_VALUE) {
            if (((-i10) & i10) == i10) {
                iMo1646b = mo1646b(Random2.m1658d(i10));
            } else {
                do {
                    iMo1647c = mo1647c() >>> 1;
                    i9 = iMo1647c % i10;
                } while ((iMo1647c - i9) + (i10 - 1) < 0);
                iMo1646b = i9;
            }
            return from + iMo1646b;
        }
        while (true) {
            int iMo1647c2 = mo1647c();
            if (from <= iMo1647c2 && iMo1647c2 < until) {
                return iMo1647c2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public long mo1649f() {
        return (((long) mo1647c()) << 32) + ((long) mo1647c());
    }

    /* JADX INFO: renamed from: g */
    public long mo1654g(long from, long until) {
        long jMo1649f;
        long j9;
        long jMo1646b;
        int iMo1647c;
        Random2.m1657c(from, until);
        long j10 = until - from;
        if (j10 > 0) {
            if (((-j10) & j10) == j10) {
                int i9 = (int) j10;
                int i10 = (int) (j10 >>> 32);
                if (i9 != 0) {
                    iMo1647c = mo1646b(Random2.m1658d(i9));
                } else if (i10 == 1) {
                    iMo1647c = mo1647c();
                } else {
                    jMo1646b = (((long) mo1646b(Random2.m1658d(i10))) << 32) + (((long) mo1647c()) & 4294967295L);
                }
                jMo1646b = ((long) iMo1647c) & 4294967295L;
            } else {
                do {
                    jMo1649f = mo1649f() >>> 1;
                    j9 = jMo1649f % j10;
                } while ((jMo1649f - j9) + (j10 - 1) < 0);
                jMo1646b = j9;
            }
            return from + jMo1646b;
        }
        while (true) {
            long jMo1649f2 = mo1649f();
            if (from <= jMo1649f2 && jMo1649f2 < until) {
                return jMo1649f2;
            }
        }
    }
}
