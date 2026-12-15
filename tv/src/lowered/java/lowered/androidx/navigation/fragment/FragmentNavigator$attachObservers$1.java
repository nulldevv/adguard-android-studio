package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator$attachObservers$1) */
public final class FragmentNavigator$attachObservers$1 {
    /** Landroidx/navigation/NavBackStackEntry; */
    public Object $entry;
    /** Landroidx/fragment/app/Fragment; */
    public Object $fragment;
    /** Landroidx/navigation/fragment/FragmentNavigator; */
    public Object this$0;

    /** <init>(Landroidx/navigation/fragment/FragmentNavigator;Landroidx/fragment/app/Fragment;Landroidx/navigation/NavBackStackEntry;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).this$0 = arg1;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).$fragment = arg2;
        ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).$entry = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleOwner.class);
        ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).this$0;
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator) o0).getPendingOps();
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).$fragment;
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o2).c();
                    o4 = ((api.androidx.fragment.app.Fragment) o1).getTag();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i3 = 1;
                case 7:
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    if (i3 != 0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).$fragment;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getViewLifecycleOwner();
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.CREATED;
                    i0 = ((api.androidx.lifecycle.Lifecycle$State) o0).isAtLeast(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).this$0;
                    o0 = api.androidx.navigation.fragment.FragmentNavigator.access$getFragmentViewObserver$p(o0);
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$attachObservers$1) self).$entry;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleObserver.class);
                    ((api.androidx.lifecycle.Lifecycle) arg1).addObserver(o0);
                case 11:
                    return;
            }
        }
    }
}
