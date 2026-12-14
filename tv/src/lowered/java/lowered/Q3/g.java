package lowered.Q3;

/** Q3.g */
public final class g {
    public int q;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.Q3.d) self).$init();
        ((api.Q3.g) self).q = arg1;
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i1 = ((api.Q3.g) self).q;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = ((api.androidx.fragment.app.Fragment) o0).getChildFragmentManager();
                    if (o2 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).getFragments();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = api.n6.q.o0(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    block = 5; continue;
                case 4:
                    o2 = o1;
                case 5:
                    i3 = (o2 instanceof api.V3.a ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.V3.a.class);
                    i2 = ((api.W3.e) o2).l();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    i2 = (o0 instanceof api.androidx.navigation.fragment.NavHostFragment ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.fragment.NavHostFragment.class);
                case 10:
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    o0 = ((api.androidx.navigation.fragment.NavHostFragment) o1).getNavController();
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.androidx.navigation.NavController) o0).popBackStack();
                    i1 = 1;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    ((api.android.app.Activity) self).finishAfterTransition();
                    return;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$p(arg1);
                    oA1 = ((api.androidx.fragment.app.FragmentActivity) self).getSupportFragmentManager();
                    i0 = ((api.Q3.g) self).q;
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).findFragmentById(i0);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.Q3.g$a.$allocate();
                    ((api.Q3.g$a) o0).$init(self);
                    api.W3.a.a(self, oA1, o0);
                case 2:
                    return;
            }
        }
    }
}
