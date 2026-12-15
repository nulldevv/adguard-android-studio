package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator$onAttach$2) */
public final class FragmentNavigator$onAttach$2 {
    /** Landroidx/navigation/NavigatorState; */
    public Object $state;
    /** Landroidx/navigation/fragment/FragmentNavigator; */
    public Object this$0;

    /** <init>(Landroidx/navigation/NavigatorState;Landroidx/navigation/fragment/FragmentNavigator;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state = arg1;
        ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).this$0 = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onBackStackChangeCommitted(Landroidx/fragment/app/Fragment;Z)V */
    public static void onBackStackChangeCommitted(Object self, Object arg1, int pop) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    o0 = ((api.androidx.navigation.NavigatorState) o0).getBackStack();
                    o0 = ((api.S8.StateFlow$w) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    o1 = ((api.androidx.navigation.NavigatorState) o1).getTransitionsInProgress();
                    o1 = ((api.S8.StateFlow$w) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Iterable.class);
                    o0 = api.f7.q.H0(o0, o1);
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavBackStackEntry.class);
                    o3 = ((api.androidx.navigation.NavBackStackEntry) o3).getId();
                    o4 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    i0 = 1;
                    i3 = 0;
                    o3 = null;
                    if (pop == 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).this$0;
                    o4 = ((api.androidx.navigation.fragment.FragmentNavigator) o4).getPendingOps();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    i4 = ((api.androidx.fragment.app.Fragment) arg1).isRemoving();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    i4 = i0;
                    block = 10; continue;
                case 9:
                    i4 = i3;
                case 10:
                    o5 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).this$0;
                    o5 = ((api.androidx.navigation.fragment.FragmentNavigator) o5).getPendingOps();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 11:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 12:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o7).c();
                    o8 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o8);
                    if (i7 == 0) { block = 11; continue; }
                case 13:
                    o2 = o6;
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o5 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).this$0;
                    o5 = ((api.androidx.navigation.fragment.FragmentNavigator) o5).getPendingOps();
                    ((api.java.util.List) o5).remove(o2);
                case 16:
                    o5 = "OnBackStackChangedCommitted for fragment ";
                    o6 = "FragmentNavigator";
                    i7 = 2;
                    if (i4 != 0) { block = 19; continue; }
                case 17:
                    i8 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i7);
                    if (i8 == 0) { block = 19; continue; }
                case 18:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append$2(arg1);
                    o9 = " associated with entry ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append$2(o1);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o6, o8);
                case 19:
                    if (o2 == null) { block = 22; continue; }
                case 20:
                    o2 = ((api.e7.Tuples$n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 != i0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i0 = i3;
                case 23:
                    if (pop != 0) { block = 28; continue; }
                case 24:
                    if (i0 != 0) { block = 28; continue; }
                case 25:
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "The fragment ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 28:
                    if (o1 == null) { block = 33; continue; }
                case 29:
                    oA2 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).this$0;
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    ((api.androidx.navigation.fragment.FragmentNavigator) oA2).attachClearViewModel(arg1, o1, o0);
                    if (i4 == 0) { block = 33; continue; }
                case 30:
                    pop = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i7);
                    if (pop == 0) { block = 32; continue; }
                case 31:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o5);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " popping associated entry ";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append$2(o1);
                    arg1 = " via system back";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    api.android.util.Log.v(o6, arg1);
                case 32:
                    arg1 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    ((api.androidx.navigation.NavigatorState) arg1).popWithTransition(o1, i3);
                case 33:
                    return;
            }
        }
    }

    /** onBackStackChangeStarted(Landroidx/fragment/app/Fragment;Z)V */
    public static void onBackStackChangeStarted(Object self, Object arg1, int pop) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (pop == 0) { block = 10; continue; }
                case 1:
                    oA2 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    oA2 = ((api.androidx.navigation.NavigatorState) oA2).getBackStack();
                    oA2 = ((api.S8.StateFlow$w) oA2).getValue();
                    oA2 = bridge.Runtime.cast(oA2, api.java.util.List.class);
                    i0 = ((api.java.util.List) oA2).size();
                    oA2 = ((api.java.util.List) oA2).listIterator(i0);
                case 2:
                    i0 = ((api.java.util.ListIterator) oA2).hasPrevious();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.ListIterator) oA2).previous();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    pop = 2;
                    pop = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(pop);
                    if (pop == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "OnBackStackChangedStarted for fragment ";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg1 = " associated with entry ";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "FragmentNavigator";
                    api.android.util.Log.v(oA2, arg1);
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.navigation.fragment.FragmentNavigator$onAttach$2) self).$state;
                    ((api.androidx.navigation.NavigatorState) arg1).prepareForTransition(o0);
                case 10:
                    return;
            }
        }
    }

    /** onBackStackChanged()V */
    public static void onBackStackChanged(Object self) throws Throwable {
        return;
    }
}
