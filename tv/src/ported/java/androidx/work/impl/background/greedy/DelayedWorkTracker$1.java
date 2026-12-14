package androidx.work.impl.background.greedy;

/** DelayedWorkTracker.java */
class DelayedWorkTracker$1 implements Runnable {
    final androidx.work.impl.background.greedy.DelayedWorkTracker this$0;
    final androidx.work.impl.model.WorkSpec val$workSpec;

    public DelayedWorkTracker$1(androidx.work.impl.background.greedy.DelayedWorkTracker delayedWorkTracker, androidx.work.impl.model.WorkSpec workSpec) {
        this.this$0 = delayedWorkTracker;
        this.val$workSpec = workSpec;
    }

    public void run() {
        androidx.work.Logger logger = androidx.work.Logger.get();
        String text = androidx.work.impl.background.greedy.DelayedWorkTracker.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scheduling work ");
        androidx.work.impl.model.WorkSpec workSpec = this.val$workSpec;
        String text2 = workSpec.id;
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        logger.debug(text, text3);
        androidx.work.impl.background.greedy.DelayedWorkTracker delayedWorkTracker = this.this$0;
        androidx.work.impl.Scheduler scheduler = delayedWorkTracker.mImmediateScheduler;
        androidx.work.impl.model.WorkSpec workSpec2 = this.val$workSpec;
        androidx.work.impl.model.WorkSpec[] array = new androidx.work.impl.model.WorkSpec[] {workSpec2};
        scheduler.schedule(array);
    }
}
