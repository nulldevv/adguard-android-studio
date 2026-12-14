package lowered.androidx.fragment.app;

/** androidx.fragment.app.FragmentTransitionImpl$1 */
public final class FragmentTransitionImpl$1 {
    /** Landroidx/fragment/app/FragmentTransitionImpl; */
    public Object this$0;
    /** Ljava/util/ArrayList; */
    public Object val$inNames;
    public int val$numSharedElements;
    /** Ljava/util/ArrayList; */
    public Object val$outNames;
    /** Ljava/util/ArrayList; */
    public Object val$sharedElementsIn;
    /** Ljava/util/ArrayList; */
    public Object val$sharedElementsOut;

    /** <init>(Landroidx/fragment/app/FragmentTransitionImpl;ILjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$numSharedElements = arg2;
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$sharedElementsIn = arg3;
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$inNames = arg4;
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$sharedElementsOut = arg5;
        ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$outNames = arg6;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$numSharedElements;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$sharedElementsIn;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$inNames;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    api.androidx.core.view.ViewCompat.setTransitionName(o1, o2);
                    o1 = ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$sharedElementsOut;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = ((api.androidx.fragment.app.FragmentTransitionImpl$1) self).val$outNames;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    api.androidx.core.view.ViewCompat.setTransitionName(o1, o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
