package lowered.androidx.navigation.fragment;

/** androidx.navigation.fragment.DialogFragmentNavigator$observer$1 */
public final class DialogFragmentNavigator$observer$1 {
    /** Landroidx/navigation/fragment/DialogFragmentNavigator; */
    public Object this$0;

    /** <init>(Landroidx/navigation/fragment/DialogFragmentNavigator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1$WhenMappings.$EnumSwitchMapping$0;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 28; continue; }
                case 1:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (iA2 == i0) { block = 22; continue; }
                case 2:
                    i0 = 3;
                    if (iA2 == i0) { block = 12; continue; }
                case 3:
                    i0 = 4;
                    if (iA2 == i0) { block = 5; continue; }
                case 4:
                    block = 36; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.DialogFragment.class);
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg2 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg2);
                    arg2 = ((api.androidx.navigation.NavigatorState) arg2).getTransitionsInProgress();
                    arg2 = ((api.a8.w) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    o1 = o0;
                    block = 6; continue;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg2 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg2);
                    ((api.androidx.navigation.NavigatorState) arg2).markTransitionComplete(o1);
                case 11:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) arg1).removeObserver(self);
                    block = 36; continue;
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.DialogFragment.class);
                    arg2 = ((api.androidx.fragment.app.DialogFragment) arg1).requireDialog();
                    iA2 = ((api.android.app.Dialog) arg2).isShowing();
                    if (iA2 != 0) { block = 36; continue; }
                case 13:
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg2 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg2);
                    arg2 = ((api.androidx.navigation.NavigatorState) arg2).getBackStack();
                    arg2 = ((api.a8.w) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.java.util.List) arg2).size();
                    o0 = ((api.java.util.List) arg2).listIterator(i0);
                case 14:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 14; continue; }
                case 16:
                    i0 = ((api.java.util.ListIterator) o0).nextIndex();
                    block = 18; continue;
                case 17:
                    i0 = -1;
                case 18:
                    o1 = api.n6.q.p0(arg2, i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    arg2 = api.n6.q.z0(arg2);
                    iA2 = api.kotlin.jvm.internal.p.a(arg2, o1);
                    if (iA2 != 0) { block = 20; continue; }
                case 19:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "Dialog ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg1 = " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = "DialogFragmentNavigator";
                    api.android.util.Log.i(arg2, arg1);
                case 20:
                    if (o1 == null) { block = 36; continue; }
                case 21:
                    arg1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    iA2 = 0;
                    arg2 = null;
                    api.androidx.navigation.fragment.DialogFragmentNavigator.access$popWithTransition(arg1, i0, o1, iA2);
                    block = 36; continue;
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.DialogFragment.class);
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg2 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg2);
                    arg2 = ((api.androidx.navigation.NavigatorState) arg2).getTransitionsInProgress();
                    arg2 = ((api.a8.w) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 23:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o3 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i2 == 0) { block = 23; continue; }
                case 25:
                    o1 = o0;
                    block = 23; continue;
                case 26:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 36; continue; }
                case 27:
                    arg1 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg1 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg1);
                    ((api.androidx.navigation.NavigatorState) arg1).markTransitionComplete(o1);
                    block = 36; continue;
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.DialogFragment.class);
                    arg2 = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    arg2 = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(arg2);
                    arg2 = ((api.androidx.navigation.NavigatorState) arg2).getBackStack();
                    arg2 = ((api.a8.w) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    i0 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 29:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    block = 35; continue;
                case 31:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 32:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 35; continue; }
                case 33:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getTag();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 32; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    ((api.androidx.fragment.app.DialogFragment) arg1).dismiss();
                case 36:
                    return;
            }
        }
    }
}
