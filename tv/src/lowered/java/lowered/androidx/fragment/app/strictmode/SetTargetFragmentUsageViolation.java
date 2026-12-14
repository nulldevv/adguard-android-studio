package lowered.androidx.fragment.app.strictmode;

/** androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation */
public final class SetTargetFragmentUsageViolation {
    public int requestCode;
    /** Landroidx/fragment/app/Fragment; */
    public Object targetFragment;

    /** <init>(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "targetFragment";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to set target fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        o1 = " with request code ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        o1 = " for fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.TargetFragmentUsageViolation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation) self).targetFragment = arg2;
        ((api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation) self).requestCode = arg3;
        return;
    }

    /** getRequestCode()I */
    public static int getRequestCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation) self).requestCode;
        return i0;
    }

    /** getTargetFragment()Landroidx/fragment/app/Fragment; */
    public static Object getTargetFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation) self).targetFragment;
        return o0;
    }
}
