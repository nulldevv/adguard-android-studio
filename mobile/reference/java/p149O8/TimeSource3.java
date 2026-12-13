package p149O8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: O8.g, reason: use source file name */
/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0006"}, m34209d2 = {"LO8/g;", "", "LO8/b;", "elapsedNow-UwyO8pc", "()J", "elapsedNow", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface TimeSource3 {

    /* JADX INFO: renamed from: O8.g$a */
    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m9377a(TimeSource3 timeSource3) {
            return Duration2.m9347s(timeSource3.mo40891elapsedNowUwyO8pc());
        }

        /* JADX INFO: renamed from: b */
        public static boolean m9378b(TimeSource3 timeSource3) {
            return !Duration2.m9347s(timeSource3.mo40891elapsedNowUwyO8pc());
        }
    }

    /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
    long mo40891elapsedNowUwyO8pc();
}
