package lowered.androidx.core.os;

/** MessageCompat.java (androidx.core.os.MessageCompat) */
public final class MessageCompat {
    public static boolean sTryIsAsynchronous;
    public static boolean sTrySetAsynchronous;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isAsynchronous(Landroid/os/Message;)Z */
    public static int isAsynchronous(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.os.MessageCompat$Api22Impl.isAsynchronous(arg1);
        return iA0;
    }

    /** setAsynchronous(Landroid/os/Message;Z)V */
    public static void setAsynchronous(Object arg1, int arg2) throws Throwable {
        api.androidx.core.os.MessageCompat$Api22Impl.setAsynchronous(arg1, arg2);
        return;
    }
}
