package lowered.androidx.fragment.app.strictmode;

/** WrongNestedHierarchyViolation.kt (androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) */
public final class WrongNestedHierarchyViolation {
    public int containerId;
    /** Landroidx/fragment/app/Fragment; */
    public Object expectedParentFragment;

    /** <init>(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V */
    public static void initialize(Object self, Object arg1, Object expectedParentFragment, int containerId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "expectedParentFragment";
        api.kotlin.jvm.internal.Intrinsics.g(expectedParentFragment, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to nest fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o1 = " within the view of parent fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(expectedParentFragment);
        o1 = " via container with ID ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(containerId);
        o1 = " without using parent\'s childFragmentManager";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.Violation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) self).expectedParentFragment = expectedParentFragment;
        ((api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) self).containerId = containerId;
        return;
    }

    /** getContainerId()I */
    public static int getContainerId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) self).containerId;
        return i0;
    }

    /** getExpectedParentFragment()Landroidx/fragment/app/Fragment; */
    public static Object getExpectedParentFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.WrongNestedHierarchyViolation) self).expectedParentFragment;
        return o0;
    }
}
