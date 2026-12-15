package lowered.androidx.fragment.app.strictmode;

/** FragmentTagUsageViolation.kt (androidx.fragment.app.strictmode.FragmentTagUsageViolation) */
public final class FragmentTagUsageViolation {
    /** Landroid/view/ViewGroup; */
    public Object parentContainer;

    /** <init>(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object parentContainer) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to use <fragment> tag to add fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o1 = " to container ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(parentContainer);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.Violation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.FragmentTagUsageViolation) self).parentContainer = parentContainer;
        return;
    }

    /** getParentContainer()Landroid/view/ViewGroup; */
    public static Object getParentContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.FragmentTagUsageViolation) self).parentContainer;
        return o0;
    }
}
