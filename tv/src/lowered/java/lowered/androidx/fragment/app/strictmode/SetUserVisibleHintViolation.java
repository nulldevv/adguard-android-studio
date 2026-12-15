package lowered.androidx.fragment.app.strictmode;

/** SetUserVisibleHintViolation.kt (androidx.fragment.app.strictmode.SetUserVisibleHintViolation) */
public final class SetUserVisibleHintViolation {
    public boolean isVisibleToUser;

    /** <init>(Landroidx/fragment/app/Fragment;Z)V */
    public static void initialize(Object self, Object arg1, int isVisibleToUser) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to set user visible hint to ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(isVisibleToUser);
        o1 = " for fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.Violation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.SetUserVisibleHintViolation) self).isVisibleToUser = isVisibleToUser;
        return;
    }

    /** isVisibleToUser()Z */
    public static int isVisibleToUser(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.strictmode.SetUserVisibleHintViolation) self).isVisibleToUser;
        return i0;
    }
}
