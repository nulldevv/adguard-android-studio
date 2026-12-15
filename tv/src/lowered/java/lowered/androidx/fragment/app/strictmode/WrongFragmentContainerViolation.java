package lowered.androidx.fragment.app.strictmode;

/** WrongFragmentContainerViolation.kt (androidx.fragment.app.strictmode.WrongFragmentContainerViolation) */
public final class WrongFragmentContainerViolation {
    /** Landroid/view/ViewGroup; */
    public Object container;

    /** <init>(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to add fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o1 = " to container ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        o1 = " which is not a FragmentContainerView";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.Violation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.WrongFragmentContainerViolation) self).container = arg2;
        return;
    }

    /** getContainer()Landroid/view/ViewGroup; */
    public static Object getContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.WrongFragmentContainerViolation) self).container;
        return o0;
    }
}
