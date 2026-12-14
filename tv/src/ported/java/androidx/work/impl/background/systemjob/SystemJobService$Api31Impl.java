package androidx.work.impl.background.systemjob;

/** SystemJobService.java */
class SystemJobService$Api31Impl {
    private SystemJobService$Api31Impl() {}

    public static int getStopReason(android.app.job.JobParameters jobParameters) {
        int value = jobParameters.getStopReason();
        return androidx.work.impl.background.systemjob.SystemJobService.stopReason(value);
    }
}
