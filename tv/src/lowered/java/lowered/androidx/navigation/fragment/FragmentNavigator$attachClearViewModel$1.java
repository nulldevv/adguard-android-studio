package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) */
public final class FragmentNavigator$attachClearViewModel$1 {
    /** Landroidx/navigation/NavBackStackEntry; */
    public Object $entry;
    /** Landroidx/fragment/app/Fragment; */
    public Object $fragment;
    /** Landroidx/navigation/NavigatorState; */
    public Object $state;

    /** <init>(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavigatorState;Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).$entry = arg1;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).$state = arg2;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).$fragment = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).$state;
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$attachClearViewModel$1) self).$fragment;
                    o2 = ((api.androidx.navigation.NavigatorState) o0).getTransitionsInProgress();
                    o2 = ((api.a8.StateFlow$w) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    i4 = 2;
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Marking transition complete for entry ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o5 = " due to fragment ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    o5 = " viewmodel being cleared";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = "FragmentNavigator";
                    api.android.util.Log.v(o5, o4);
                case 4:
                    ((api.androidx.navigation.NavigatorState) o0).markTransitionComplete(o3);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }
}
