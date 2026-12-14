package androidx.work.multiprocess;

/** RemoteWorkManager.java */
public abstract class RemoteWorkManager {
    public RemoteWorkManager() {}

    public static androidx.work.multiprocess.RemoteWorkManager getInstance(android.content.Context context) {
        androidx.work.impl.WorkManagerImpl workManagerImpl = androidx.work.impl.WorkManagerImpl.getInstance(context);
        androidx.work.multiprocess.RemoteWorkManager remoteWorkManager = workManagerImpl.getRemoteWorkManager();
        if (remoteWorkManager == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Unable to initialize RemoteWorkManager");
            throw illegalStateException;
        }
        return remoteWorkManager;
    }

    public final androidx.work.multiprocess.RemoteWorkContinuation beginUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.beginUniqueWork(text, existingWorkPolicy, list);
    }

    public abstract androidx.work.multiprocess.RemoteWorkContinuation beginUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, java.util.List list);

    public final androidx.work.multiprocess.RemoteWorkContinuation beginWith(androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.beginWith(list);
    }

    public abstract androidx.work.multiprocess.RemoteWorkContinuation beginWith(java.util.List list);

    public abstract W4.a cancelAllWork();

    public abstract W4.a cancelAllWorkByTag(String text);

    public abstract W4.a cancelUniqueWork(String text);

    public abstract W4.a cancelWorkById(java.util.UUID uUID);

    public abstract W4.a enqueue(androidx.work.WorkContinuation workContinuation);

    public abstract W4.a enqueue(androidx.work.WorkRequest workRequest);

    public abstract W4.a enqueue(java.util.List list);

    public abstract W4.a enqueueUniquePeriodicWork(String text, androidx.work.ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.PeriodicWorkRequest periodicWorkRequest);

    public final W4.a enqueueUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.enqueueUniqueWork(text, existingWorkPolicy, list);
    }

    public abstract W4.a enqueueUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, java.util.List list);

    public abstract W4.a getWorkInfos(androidx.work.WorkQuery workQuery);

    public abstract W4.a setForegroundAsync(String text, androidx.work.ForegroundInfo foregroundInfo);

    public abstract W4.a setProgress(java.util.UUID uUID, androidx.work.Data data);
}
