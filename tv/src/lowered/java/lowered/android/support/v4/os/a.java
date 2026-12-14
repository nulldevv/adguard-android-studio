package lowered.android.support.v4.os;

/** android.support.v4.os.a */
public abstract class a {
    public static String b;

    /** l0(ILandroid/os/Bundle;)V */
    public abstract void l0(int arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "android$support$v4$os$IResultReceiver";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.android.support.v4.os.a.b = o0;
        return;
    }
}
