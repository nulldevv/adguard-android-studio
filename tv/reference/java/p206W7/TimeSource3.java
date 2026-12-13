package p206W7;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: W7.g, reason: use source file name */
/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0006"}, m19802d2 = {"LW7/g;", "", "LW7/b;", "elapsedNow-UwyO8pc", "()J", "elapsedNow", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface TimeSource3 {

    /* JADX INFO: renamed from: W7.g$a */
    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m7443a(TimeSource3 timeSource3) {
            return Duration2.m7413s(timeSource3.mo26416elapsedNowUwyO8pc());
        }

        /* JADX INFO: renamed from: b */
        public static boolean m7444b(TimeSource3 timeSource3) {
            return !Duration2.m7413s(timeSource3.mo26416elapsedNowUwyO8pc());
        }
    }

    /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
    long mo26416elapsedNowUwyO8pc();
}
