package p149O8;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O8.a, reason: use source file name */
/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H¦\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b!¨\u0006\b"}, m34209d2 = {"LO8/a;", "LO8/g;", "", "other", "LO8/b;", "minus-UwyO8pc", "(LO8/a;)J", "minus", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface TimeSource2 extends TimeSource3, Comparable<TimeSource2> {

    /* JADX INFO: renamed from: O8.a$a */
    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m9330a(TimeSource2 timeSource2, TimeSource2 other) {
            Intrinsics3.m34267g(other, "other");
            return Duration2.m9335e(timeSource2.mo40890minusUwyO8pc(other), Duration2.INSTANCE.m9355a());
        }

        /* JADX INFO: renamed from: b */
        public static boolean m9331b(TimeSource2 timeSource2) {
            return TimeSource3.a.m9377a(timeSource2);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m9332c(TimeSource2 timeSource2) {
            return TimeSource3.a.m9378b(timeSource2);
        }
    }

    /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
    long mo40890minusUwyO8pc(TimeSource2 other);
}
