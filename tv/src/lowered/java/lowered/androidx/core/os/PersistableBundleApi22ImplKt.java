package lowered.androidx.core.os;

/** PersistableBundle.kt (androidx.core.os.PersistableBundleApi22ImplKt) */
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
    public static void putBoolean(Object persistableBundle, Object key, int value) throws Throwable {
        ((api.android.os.BaseBundle) persistableBundle).putBoolean(key, value);
        return;
    }

    /** putBooleanArray(Landroid/os/PersistableBundle;Ljava/lang/String;[Z)V */
    public static void putBooleanArray(Object persistableBundle, Object key, Object value) throws Throwable {
        ((api.android.os.BaseBundle) persistableBundle).putBooleanArray(key, value);
        return;
    }
}
