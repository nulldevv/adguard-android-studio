package androidx.work.impl.background.systemjob;

/** SystemJobService.java */
class SystemJobService$Api24Impl {
    private SystemJobService$Api24Impl() {}

    public static String[] getTriggeredContentAuthorities(android.app.job.JobParameters jobParameters) {
        return jobParameters.getTriggeredContentAuthorities();
    }

    public static android.net.Uri[] getTriggeredContentUris(android.app.job.JobParameters jobParameters) {
        return jobParameters.getTriggeredContentUris();
    }
}
