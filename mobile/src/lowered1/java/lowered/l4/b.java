package lowered.l4;

/** l4.b */
public final class b {
    /** Landroid/os/ParcelFileDescriptor; */
    public Object e;
    public int i;

    /** <init>(Landroid/os/ParcelFileDescriptor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "pfd";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l4.b) self).e = arg1;
        iA1 = ((api.android.os.ParcelFileDescriptor) arg1).getFd();
        ((api.l4.b) self).i = iA1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l4.b) self).e;
        ((api.android.os.ParcelFileDescriptor) o0).close();
        return;
    }

    /** getValue()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l4.b) self).i;
        return i0;
    }
}
