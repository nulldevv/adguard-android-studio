package p206W7;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W7.a, reason: use source file name */
/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H¦\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b!¨\u0006\b"}, m19802d2 = {"LW7/a;", "LW7/g;", "", "other", "LW7/b;", "minus-UwyO8pc", "(LW7/a;)J", "minus", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface TimeSource2 extends TimeSource3, Comparable<TimeSource2> {

    /* JADX INFO: renamed from: W7.a$a */
    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m7396a(TimeSource2 timeSource2, TimeSource2 other) {
            Intrinsics.m19859f(other, "other");
            return Duration2.m7401f(timeSource2.mo26415minusUwyO8pc(other), Duration2.INSTANCE.m7421a());
        }

        /* JADX INFO: renamed from: b */
        public static boolean m7397b(TimeSource2 timeSource2) {
            return TimeSource3.a.m7443a(timeSource2);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m7398c(TimeSource2 timeSource2) {
            return TimeSource3.a.m7444b(timeSource2);
        }
    }

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    long mo26415minusUwyO8pc(TimeSource2 other);
}
