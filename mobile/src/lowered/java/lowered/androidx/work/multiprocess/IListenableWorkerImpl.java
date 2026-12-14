package lowered.androidx.work.multiprocess;

/** androidx.work.multiprocess.IListenableWorkerImpl */
public abstract class IListenableWorkerImpl {
    public static String DESCRIPTOR;

    /** interrupt([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void interrupt(byte[] arg1, Object arg2);

    /** startWork([BLandroidx/work/multiprocess/IWorkManagerImplCallback;)V */
    public abstract void startWork(byte[] arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "androidx$work$multiprocess$IListenableWorkerImpl";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.androidx.work.multiprocess.IListenableWorkerImpl.DESCRIPTOR = o0;
        return;
    }
}
