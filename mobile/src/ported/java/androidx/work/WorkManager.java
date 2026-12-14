package androidx.work;

/** WorkManager.java */
public abstract class WorkManager {
    public WorkManager() {}

    public static androidx.work.WorkManager getInstance() {
        androidx.work.impl.WorkManagerImpl workManagerImpl = androidx.work.impl.WorkManagerImpl.getInstance();
        if (workManagerImpl == null) {
            IllegalStateException illegalStateException = new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
            throw illegalStateException;
        }
        return workManagerImpl;
    }

    public static androidx.work.WorkManager getInstance(android.content.Context context) {
        androidx.work.impl.WorkManagerImpl workManagerImpl = androidx.work.impl.WorkManagerImpl.getInstance(context);
        return workManagerImpl;
    }

    public static void initialize(android.content.Context context, androidx.work.Configuration configuration) {
        androidx.work.impl.WorkManagerImpl.initialize(context, configuration);
    }

    public static boolean isInitialized() {
        return androidx.work.impl.WorkManagerImpl.isInitialized();
    }

    public final androidx.work.WorkContinuation beginUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.beginUniqueWork(text, existingWorkPolicy, list);
    }

    public abstract androidx.work.WorkContinuation beginUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, java.util.List list);

    public final androidx.work.WorkContinuation beginWith(androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.beginWith(list);
    }

    public abstract androidx.work.WorkContinuation beginWith(java.util.List list);

    public abstract androidx.work.Operation cancelAllWork();

    public abstract androidx.work.Operation cancelAllWorkByTag(String text);

    public abstract androidx.work.Operation cancelUniqueWork(String text);

    public abstract androidx.work.Operation cancelWorkById(java.util.UUID uUID);

    public abstract android.app.PendingIntent createCancelPendingIntent(java.util.UUID uUID);

    public final androidx.work.Operation enqueue(androidx.work.WorkRequest workRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) workRequest);
        return this.enqueue(list);
    }

    public abstract androidx.work.Operation enqueue(java.util.List list);

    public abstract androidx.work.Operation enqueueUniquePeriodicWork(String text, androidx.work.ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.PeriodicWorkRequest periodicWorkRequest);

    public androidx.work.Operation enqueueUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, androidx.work.OneTimeWorkRequest oneTimeWorkRequest) {
        java.util.List list = java.util.Collections.singletonList((Object) oneTimeWorkRequest);
        return this.enqueueUniqueWork(text, existingWorkPolicy, list);
    }

    public abstract androidx.work.Operation enqueueUniqueWork(String text, androidx.work.ExistingWorkPolicy existingWorkPolicy, java.util.List list);

    public abstract androidx.work.Configuration getConfiguration();

    public abstract a6.a getLastCancelAllTimeMillis();

    public abstract androidx.lifecycle.LiveData getLastCancelAllTimeMillisLiveData();

    public abstract a6.a getWorkInfoById(java.util.UUID uUID);

    public abstract S8.e getWorkInfoByIdFlow(java.util.UUID uUID);

    public abstract androidx.lifecycle.LiveData getWorkInfoByIdLiveData(java.util.UUID uUID);

    public abstract a6.a getWorkInfos(androidx.work.WorkQuery workQuery);

    public abstract a6.a getWorkInfosByTag(String text);

    public abstract S8.e getWorkInfosByTagFlow(String text);

    public abstract androidx.lifecycle.LiveData getWorkInfosByTagLiveData(String text);

    public abstract S8.e getWorkInfosFlow(androidx.work.WorkQuery workQuery);

    public abstract a6.a getWorkInfosForUniqueWork(String text);

    public abstract S8.e getWorkInfosForUniqueWorkFlow(String text);

    public abstract androidx.lifecycle.LiveData getWorkInfosForUniqueWorkLiveData(String text);

    public abstract androidx.lifecycle.LiveData getWorkInfosLiveData(androidx.work.WorkQuery workQuery);

    public abstract androidx.work.Operation pruneWork();

    public abstract a6.a updateWork(androidx.work.WorkRequest workRequest);
}
