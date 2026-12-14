package lowered.androidx.core.os;

/** androidx.core.os.BundleApi21ImplKt */
public final class BundleApi21ImplKt {
    /** Landroidx/core/os/BundleApi21ImplKt; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.BundleApi21ImplKt.$allocate();
        ((api.androidx.core.os.BundleApi21ImplKt) o0).$init();
        api.androidx.core.os.BundleApi21ImplKt.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** putSize(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/Size;)V */
    public static void putSize(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.os.Bundle) arg1).putSize(arg2, arg3);
        return;
    }

    /** putSizeF(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SizeF;)V */
    public static void putSizeF(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.os.Bundle) arg1).putSizeF(arg2, arg3);
        return;
    }
}
