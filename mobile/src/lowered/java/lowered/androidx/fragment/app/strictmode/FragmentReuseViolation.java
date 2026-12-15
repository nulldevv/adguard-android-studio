package lowered.androidx.fragment.app.strictmode;

/** FragmentReuseViolation.kt (androidx.fragment.app.strictmode.FragmentReuseViolation) */
public final class FragmentReuseViolation {
    public String previousFragmentId;

    /** <init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object previousFragmentId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "previousFragmentId";
        api.kotlin.jvm.internal.Intrinsics.g(previousFragmentId, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Attempting to reuse fragment ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o1 = " with previous ID ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(previousFragmentId);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.androidx.fragment.app.strictmode.Violation) self).$init(arg1, o0);
        ((api.androidx.fragment.app.strictmode.FragmentReuseViolation) self).previousFragmentId = previousFragmentId;
        return;
    }

    /** getPreviousFragmentId()Ljava/lang/String; */
    public static Object getPreviousFragmentId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.strictmode.FragmentReuseViolation) self).previousFragmentId;
        return o0;
    }
}
