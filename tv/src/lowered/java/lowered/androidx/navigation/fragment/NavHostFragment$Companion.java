package lowered.androidx.navigation.fragment;

/** NavHostFragment.kt (androidx.navigation.fragment.NavHostFragment$Companion) */
public final class NavHostFragment$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.fragment.NavHostFragment$Companion) self).$init();
        return;
    }

    /** create$default(Landroidx/navigation/fragment/NavHostFragment$Companion;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/fragment/NavHostFragment; */
    public static Object create$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.androidx.navigation.fragment.NavHostFragment$Companion) arg1).create(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** create(I)Landroidx/navigation/fragment/NavHostFragment; */
    public static Object create(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        oA1 = api.androidx.navigation.fragment.NavHostFragment$Companion.create$default(self, arg1, o0, i1, o0);
        return oA1;
    }

    /** create(ILandroid/os/Bundle;)Landroidx/navigation/fragment/NavHostFragment; */
    public static Object create2(Object self, int graphResId, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (graphResId == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "android-support-nav:fragment:graphId";
                    ((api.android.os.BaseBundle) o0).putInt(o1, graphResId);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                case 6:
                    oA1 = "android-support-nav:fragment:startDestinationArgs";
                    ((api.android.os.Bundle) o0).putBundle(oA1, arg2);
                case 7:
                    oA1 = api.androidx.navigation.fragment.NavHostFragment.$allocate();
                    ((api.androidx.navigation.fragment.NavHostFragment) oA1).$init();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.fragment.app.Fragment) oA1).setArguments(o0);
                case 9:
                    return oA1;
            }
        }
    }

    /** findNavController(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController; */
    public static Object findNavController(Object self, Object fragment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.f(fragment, o0);
                    o0 = fragment;
                case 1:
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i1 = (o0 instanceof api.androidx.navigation.fragment.NavHostFragment ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.fragment.NavHostFragment.class);
                    fragment = ((api.androidx.navigation.fragment.NavHostFragment) o0).getNavHostController();
                    return fragment;
                case 4:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getPrimaryNavigationFragment();
                    i2 = (o1 instanceof api.androidx.navigation.fragment.NavHostFragment ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.fragment.NavHostFragment.class);
                    fragment = ((api.androidx.navigation.fragment.NavHostFragment) o1).getNavHostController();
                    return fragment;
                case 6:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragment();
                    block = 1; continue;
                case 7:
                    o0 = ((api.androidx.fragment.app.Fragment) fragment).getView();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    fragment = api.androidx.navigation.Navigation.findNavController(o0);
                    return fragment;
                case 9:
                    i0 = (fragment instanceof api.androidx.fragment.app.DialogFragment ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = fragment;
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.DialogFragment.class);
                    block = 12; continue;
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o0 = ((api.androidx.fragment.app.DialogFragment) o0).getDialog();
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = ((api.android.app.Dialog) o0).getWindow();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = ((api.android.view.Window) o0).getDecorView();
                case 16:
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    fragment = api.androidx.navigation.Navigation.findNavController(o1);
                    return fragment;
                case 18:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(fragment);
                    fragment = " does not have a NavController set";
                    ((api.java.lang.StringBuilder) o1).append(fragment);
                    fragment = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(fragment);
                    throw (Throwable) o0;
            }
        }
    }
}
