package lowered.androidx.work.multiprocess;

/** androidx.work.multiprocess.IWorkManagerImpl */
public abstract class IWorkManagerImpl {
    public static String DESCRIPTOR;

    /** cancelAllWork(Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void cancelAllWork(Object arg1);

    /** cancelAllWorkByTag(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void cancelAllWorkByTag(String arg1, Object arg2);

    /** cancelUniqueWork(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void cancelUniqueWork(String arg1, Object arg2);

    /** cancelWorkById(Ljava/lang/String;Landroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void cancelWorkById(String arg1, Object arg2);

    /** enqueueContinuation([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void enqueueContinuation(byte[] arg1, Object arg2);

    /** enqueueWorkRequests([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void enqueueWorkRequests(byte[] arg1, Object arg2);

    /** queryWorkInfo([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void queryWorkInfo(byte[] arg1, Object arg2);

    /** setForegroundAsync([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void setForegroundAsync(byte[] arg1, Object arg2);

    /** setProgress([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void setProgress(byte[] arg1, Object arg2);

    /** updateUniquePeriodicWorkRequest(Ljava/lang/String;[BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void updateUniquePeriodicWorkRequest(String arg1, byte[] arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "androidx$work$multiprocess$IWorkManagerImpl";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.androidx.work.multiprocess.IWorkManagerImpl.DESCRIPTOR = o0;
        return;
    }
}
