package lowered.androidx.work.multiprocess;

/** androidx.work.multiprocess.IWorkManagerImplCallback */
public abstract class IWorkManagerImplCallback {
    public static String DESCRIPTOR;

    /** onFailure(Ljava/lang/String;)V */
    public abstract void onFailure(String arg1);

    /** onSuccess([B)V */
    public abstract void onSuccess(byte[] arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "androidx$work$multiprocess$IWorkManagerImplCallback";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.androidx.work.multiprocess.IWorkManagerImplCallback.DESCRIPTOR = o0;
        return;
    }
}
