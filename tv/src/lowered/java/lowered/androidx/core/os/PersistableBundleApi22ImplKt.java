package lowered.androidx.core.os;

/** androidx.core.os.PersistableBundleApi22ImplKt */
public final class PersistableBundleApi22ImplKt {
    /** Landroidx/core/os/PersistableBundleApi22ImplKt; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.PersistableBundleApi22ImplKt.$allocate();
        ((api.androidx.core.os.PersistableBundleApi22ImplKt) o0).$init();
        api.androidx.core.os.PersistableBundleApi22ImplKt.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** putBoolean(Landroid/os/PersistableBundle;Ljava/lang/String;Z)V */
    public static void putBoolean(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.os.BaseBundle) arg1).putBoolean(arg2, arg3);
        return;
    }

    /** putBooleanArray(Landroid/os/PersistableBundle;Ljava/lang/String;[Z)V */
    public static void putBooleanArray(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.os.BaseBundle) arg1).putBooleanArray(arg2, arg3);
        return;
    }
}
