package androidx.work.impl;

/** Scheduler.java */
public interface Scheduler {
    public static final int MAX_GREEDY_SCHEDULER_LIMIT = 200;
    public static final int MAX_SCHEDULER_LIMIT = 50;

    void cancel(String text);

    boolean hasLimitedSchedulingSlots();

    void schedule(androidx.work.impl.model.WorkSpec[] array);
}
