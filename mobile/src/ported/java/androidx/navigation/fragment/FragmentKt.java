package androidx.navigation.fragment;

/** Fragment.kt */
public final class FragmentKt {
    private FragmentKt() {}

    public static final androidx.navigation.NavController findNavController(androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        androidx.navigation.fragment.NavHostFragment$Companion companion = androidx.navigation.fragment.NavHostFragment.Companion;
        return companion.findNavController(fragment);
    }
}
