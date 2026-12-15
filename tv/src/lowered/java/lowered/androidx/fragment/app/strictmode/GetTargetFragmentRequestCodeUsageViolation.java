package lowered.androidx.fragment.app.strictmode;

/** GetTargetFragmentRequestCodeUsageViolation.kt (androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation) */
public final class GetTargetFragmentRequestCodeUsageViolation {

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to get target request code from fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.TargetFragmentUsageViolation) self).$init(arg1, o0);
        return;
    }
}
