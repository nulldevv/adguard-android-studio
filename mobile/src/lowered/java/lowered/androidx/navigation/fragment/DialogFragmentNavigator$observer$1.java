package lowered.androidx.navigation.fragment;

/** DialogFragmentNavigator.kt (androidx.navigation.fragment.DialogFragmentNavigator$observer$1) */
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
    public static void onStateChanged(Object self, Object source, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1$WhenMappings.$EnumSwitchMapping$0;
                    iA2 = ((api.java.lang.Enum) event).ordinal();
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
                    source = bridge.Runtime.cast(source, api.androidx.fragment.app.DialogFragment.class);
                    event = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    event = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(event);
                    event = ((api.androidx.navigation.NavigatorState) event).getTransitionsInProgress();
                    event = ((api.S8.StateFlow$w) event).getValue();
                    event = bridge.Runtime.cast(event, api.java.lang.Iterable.class);
                    event = ((api.java.lang.Iterable) event).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) event).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) event).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o3 = ((api.androidx.fragment.app.Fragment) source).getTag();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    o1 = o0;
                    block = 6; continue;
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    event = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    event = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(event);
                    ((api.androidx.navigation.NavigatorState) event).markTransitionComplete(o1);
                case 11:
                    source = ((api.androidx.fragment.app.Fragment) source).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) source).removeObserver(self);
                    block = 36; continue;
                case 12:
                    source = bridge.Runtime.cast(source, api.androidx.fragment.app.DialogFragment.class);
                    event = ((api.androidx.fragment.app.DialogFragment) source).requireDialog();
                    iA2 = ((api.android.app.Dialog) event).isShowing();
                    if (iA2 != 0) { block = 36; continue; }
                case 13:
                    event = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    event = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(event);
                    event = ((api.androidx.navigation.NavigatorState) event).getBackStack();
                    event = ((api.S8.StateFlow$w) event).getValue();
                    event = bridge.Runtime.cast(event, api.java.util.List.class);
                    i0 = ((api.java.util.List) event).size();
                    o0 = ((api.java.util.List) event).listIterator(i0);
                case 14:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getId();
                    o2 = ((api.androidx.fragment.app.Fragment) source).getTag();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 14; continue; }
                case 16:
                    i0 = ((api.java.util.ListIterator) o0).nextIndex();
                    block = 18; continue;
                case 17:
                    i0 = -1;
                case 18:
                    o1 = api.f7.q.o0(event, i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    event = api.f7.q.y0(event);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(event, o1);
                    if (iA2 != 0) { block = 20; continue; }
                case 19:
                    event = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) event).$init();
                    o2 = "Dialog ";
                    ((api.java.lang.StringBuilder) event).append(o2);
                    ((api.java.lang.StringBuilder) event).append$2(source);
                    source = " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog";
                    ((api.java.lang.StringBuilder) event).append(source);
                    source = ((api.java.lang.StringBuilder) event).$toString();
                    event = "DialogFragmentNavigator";
                    api.android.util.Log.i(event, source);
                case 20:
                    if (o1 == null) { block = 36; continue; }
                case 21:
                    source = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    iA2 = 0;
                    event = null;
                    api.androidx.navigation.fragment.DialogFragmentNavigator.access$popWithTransition(source, i0, o1, iA2);
                    block = 36; continue;
                case 22:
                    source = bridge.Runtime.cast(source, api.androidx.fragment.app.DialogFragment.class);
                    event = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    event = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(event);
                    event = ((api.androidx.navigation.NavigatorState) event).getTransitionsInProgress();
                    event = ((api.S8.StateFlow$w) event).getValue();
                    event = bridge.Runtime.cast(event, api.java.lang.Iterable.class);
                    event = ((api.java.lang.Iterable) event).iterator();
                case 23:
                    i0 = ((api.java.util.Iterator) event).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    o0 = ((api.java.util.Iterator) event).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavBackStackEntry.class);
                    o2 = ((api.androidx.navigation.NavBackStackEntry) o2).getId();
                    o3 = ((api.androidx.fragment.app.Fragment) source).getTag();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 23; continue; }
                case 25:
                    o1 = o0;
                    block = 23; continue;
                case 26:
                    o1 = bridge.Runtime.cast(o1, api.androidx.navigation.NavBackStackEntry.class);
                    if (o1 == null) { block = 36; continue; }
                case 27:
                    source = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    source = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(source);
                    ((api.androidx.navigation.NavigatorState) source).markTransitionComplete(o1);
                    block = 36; continue;
                case 28:
                    source = bridge.Runtime.cast(source, api.androidx.fragment.app.DialogFragment.class);
                    event = ((api.androidx.navigation.fragment.DialogFragmentNavigator$observer$1) self).this$0;
                    event = api.androidx.navigation.fragment.DialogFragmentNavigator.access$getState(event);
                    event = ((api.androidx.navigation.NavigatorState) event).getBackStack();
                    event = ((api.S8.StateFlow$w) event).getValue();
                    event = bridge.Runtime.cast(event, api.java.lang.Iterable.class);
                    i0 = (event instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 29:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    block = 35; continue;
                case 31:
                    event = ((api.java.lang.Iterable) event).iterator();
                case 32:
                    i0 = ((api.java.util.Iterator) event).hasNext();
                    if (i0 == 0) { block = 35; continue; }
                case 33:
                    o0 = ((api.java.util.Iterator) event).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavBackStackEntry.class);
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getId();
                    o1 = ((api.androidx.fragment.app.Fragment) source).getTag();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 32; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    ((api.androidx.fragment.app.DialogFragment) source).dismiss();
                case 36:
                    return;
            }
        }
    }
}
