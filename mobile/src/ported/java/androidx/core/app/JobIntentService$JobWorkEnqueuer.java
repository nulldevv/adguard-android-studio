package androidx.core.app;

/** JobIntentService.java */
final class JobIntentService$JobWorkEnqueuer extends androidx.core.app.JobIntentService$WorkEnqueuer {
    private final android.app.job.JobInfo mJobInfo;
    private final android.app.job.JobScheduler mJobScheduler;

    public JobIntentService$JobWorkEnqueuer(android.content.Context context, android.content.ComponentName componentName, int value) {
        super(componentName);
        this.ensureJobId(value);
        android.content.ComponentName componentName2 = this.mComponentName;
        android.app.job.JobInfo.Builder builder = new android.app.job.JobInfo.Builder(value, componentName2);
        android.app.job.JobInfo.Builder builder2 = builder.setOverrideDeadline(0L);
        android.app.job.JobInfo jobInfo = builder2.build();
        this.mJobInfo = jobInfo;
        android.content.Context context2 = context.getApplicationContext();
        Object object = context2.getSystemService("jobscheduler");
        android.app.job.JobScheduler jobScheduler = (android.app.job.JobScheduler) object;
        this.mJobScheduler = jobScheduler;
    }

    public void enqueueWork(android.content.Intent intent) {
        android.app.job.JobScheduler jobScheduler = this.mJobScheduler;
        android.app.job.JobInfo jobInfo = this.mJobInfo;
        android.app.job.JobWorkItem jobWorkItem = new android.app.job.JobWorkItem(intent);
        jobScheduler.enqueue(jobInfo, jobWorkItem);
    }
}
