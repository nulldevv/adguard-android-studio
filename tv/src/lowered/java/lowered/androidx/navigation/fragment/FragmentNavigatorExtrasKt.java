package lowered.androidx.navigation.fragment;

/** androidx.navigation.fragment.FragmentNavigatorExtrasKt */
public final class FragmentNavigatorExtrasKt {

    /** FragmentNavigatorExtras([Lm6/n;)Landroidx/navigation/fragment/FragmentNavigator$Extras; */
    public static Object FragmentNavigatorExtras(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sharedElements";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder.$allocate();
                    ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.m6.n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    o3 = ((api.m6.n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) o0).addSharedElement(o4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) o0).build();
                    return arg1;
            }
        }
    }
}
