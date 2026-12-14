package androidx.work.impl.background.greedy;

/** GreedyScheduler.java */
class GreedyScheduler$AttemptData {
    final int mRunAttemptCount;
    final long mTimeStamp;

    private GreedyScheduler$AttemptData(int value, long value2) {
        this.mRunAttemptCount = value;
        this.mTimeStamp = value2;
    }

    public GreedyScheduler$AttemptData(int value, long value2, androidx.work.impl.background.greedy.GreedyScheduler$1 item) {
        this(value, value2);
    }
}
