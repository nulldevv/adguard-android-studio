package lowered.Z4;

/** DefaultNavigationFragmentActivity.kt (Z4.e) */
public final class DefaultNavigationFragmentActivity {

    /** <init>(I)V */
    public static void initialize(Object self, int navGraphId) throws Throwable {
        Object o0 = null;
        o0 = api.Z4.DefaultNavigationFragmentActivity$a.$allocate();
        ((api.Z4.DefaultNavigationFragmentActivity$a) o0).$init(navGraphId);
        ((api.Z4.DefaultNavigationFragmentActivity) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object navGraphIdLambda) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "navGraphIdLambda";
        api.kotlin.jvm.internal.Intrinsics.g(navGraphIdLambda, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.Z4.NavigationFragmentActivity) self).$init(navGraphIdLambda, i2, i0, o1);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        int iA1 = 0;
        ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
        iA1 = api.i3.g.x;
        ((api.T4.SymbioticActivity) self).setContentView(iA1);
        return;
    }
}
