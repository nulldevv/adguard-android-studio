package androidx.work.impl.background.greedy;

/** DelayedWorkTracker.java */
public class DelayedWorkTracker {
    static final String TAG;
    private final androidx.work.Clock mClock;
    final androidx.work.impl.Scheduler mImmediateScheduler;
    private final androidx.work.RunnableScheduler mRunnableScheduler;
    private final java.util.Map mRunnables;

    static {
        String text = androidx.work.Logger.tagWithPrefix("DelayedWorkTracker");
        TAG = text;
    }

    public DelayedWorkTracker(androidx.work.impl.Scheduler scheduler, androidx.work.RunnableScheduler runnableScheduler, androidx.work.Clock clock) {
        this.mImmediateScheduler = scheduler;
        this.mRunnableScheduler = runnableScheduler;
        this.mClock = clock;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.mRunnables = hashMap;
    }

    public void schedule(androidx.work.impl.model.WorkSpec workSpec, long value) {
        java.util.Map map = this.mRunnables;
        String text = workSpec.id;
        Object object = map.remove((Object) text);
        Runnable runnable = (Runnable) object;
        if (runnable == null) {
            androidx.work.impl.background.greedy.DelayedWorkTracker$1 item = new androidx.work.impl.background.greedy.DelayedWorkTracker$1(this, workSpec);
            java.util.Map map2 = this.mRunnables;
            String text2 = workSpec.id;
            map2.put((Object) text2, (Object) item);
            androidx.work.Clock clock = this.mClock;
            long value2 = clock.currentTimeMillis();
            long value3 = (value - value2);
            androidx.work.RunnableScheduler runnableScheduler = this.mRunnableScheduler;
            runnableScheduler.scheduleWithDelay(value3, (Runnable) item);
            return;
        }
        androidx.work.RunnableScheduler runnableScheduler2 = this.mRunnableScheduler;
        runnableScheduler2.cancel(runnable);
        androidx.work.impl.background.greedy.DelayedWorkTracker$1 item2 = new androidx.work.impl.background.greedy.DelayedWorkTracker$1(this, workSpec);
        java.util.Map map3 = this.mRunnables;
        String text3 = workSpec.id;
        map3.put((Object) text3, (Object) item2);
        androidx.work.Clock clock2 = this.mClock;
        long value4 = clock2.currentTimeMillis();
        long value5 = (value - value4);
        androidx.work.RunnableScheduler runnableScheduler3 = this.mRunnableScheduler;
        runnableScheduler3.scheduleWithDelay(value5, (Runnable) item2);
    }

    public void unschedule(String text) {
        java.util.Map map = this.mRunnables;
        Object object = map.remove((Object) text);
        Runnable runnable = (Runnable) object;
        if (runnable == null) {
            return;
        }
        androidx.work.RunnableScheduler runnableScheduler = this.mRunnableScheduler;
        runnableScheduler.cancel(runnable);
    }
}
