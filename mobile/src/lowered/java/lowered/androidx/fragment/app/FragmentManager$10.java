package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentManager$10 */
public final class FragmentManager$10 {
    /** Landroidx/fragment/app/FragmentManager; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentManager$10) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onActivityResult(Ljava/lang/Object;)V */
    public static void onActivityResult(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        ((api.androidx.fragment.app.FragmentManager$10) self).onActivityResult(arg1);
        return;
    }

    /** onActivityResult(Ljava/util/Map;)V */
    public static void onActivityResult$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).keySet();
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.String[i1];
                    o0 = ((api.java.util.Set) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    o2 = api.java.util.ArrayList.$allocate();
                    arg1 = ((api.java.util.Map) arg1).values();
                    ((api.java.util.ArrayList) o2).$init(arg1);
                    iA1 = ((api.java.util.ArrayList) o2).size();
                    arg1 = new int[iA1];
                    i3 = i1;
                case 1:
                    i4 = ((api.java.util.ArrayList) o2).size();
                    if (i3 >= i4) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.ArrayList) o2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i4 = i1;
                    block = 5; continue;
                case 4:
                    i4 = -1;
                case 5:
                    ((int[]) arg1)[i3] = i4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentManager$10) self).this$0;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).mLaunchedFragments;
                    o1 = ((api.java.util.ArrayDeque) o1).pollFirst();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo.class);
                    o2 = "FragmentManager";
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "No permissions were requested for ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.w0.f(o2, arg1);
                    return;
                case 8:
                    o3 = ((api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) o1).mWho;
                    i1 = ((api.androidx.fragment.app.FragmentManager$LaunchedFragmentInfo) o1).mRequestCode;
                    o4 = ((api.androidx.fragment.app.FragmentManager$10) self).this$0;
                    o4 = api.androidx.fragment.app.FragmentManager.access$200(o4);
                    o4 = ((api.androidx.fragment.app.FragmentStore) o4).findFragmentByWho(o3);
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Permission request result delivered for unknown Fragment ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.w0.f(o2, arg1);
                    return;
                case 10:
                    ((api.androidx.fragment.app.Fragment) o4).onRequestPermissionsResult(i1, o0, arg1);
                    return;
            }
        }
    }
}
