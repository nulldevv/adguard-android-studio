package lowered.androidx.fragment.app;

/** SpecialEffectsController.kt (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) */
public final class SpecialEffectsController$FragmentStateManagerOperation {
    /** Landroidx/fragment/app/FragmentStateManager; */
    public Object fragmentStateManager;

    /** <init>(Landroidx/fragment/app/SpecialEffectsController$Operation$State;Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;Landroidx/fragment/app/FragmentStateManager;Landroidx/core/os/CancellationSignal;)V */
    public static void initialize(Object self, Object finalState, Object lifecycleImpact, Object arg3, Object cancellationSignal) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "finalState";
        api.kotlin.jvm.internal.Intrinsics.g(finalState, o0);
        o0 = "lifecycleImpact";
        api.kotlin.jvm.internal.Intrinsics.g(lifecycleImpact, o0);
        o0 = "fragmentStateManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "cancellationSignal";
        api.kotlin.jvm.internal.Intrinsics.g(cancellationSignal, o0);
        o0 = ((api.androidx.fragment.app.FragmentStateManager) arg3).getFragment();
        o1 = "fragmentStateManager.fragment";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).$init(finalState, lifecycleImpact, o0, cancellationSignal);
        ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) self).fragmentStateManager = arg3;
        return;
    }

    /** complete()V */
    public static void complete(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).complete2();
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) self).fragmentStateManager;
        ((api.androidx.fragment.app.FragmentStateManager) o0).moveToExpectedState();
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).getLifecycleImpact();
                    o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                    o2 = " for Fragment ";
                    o3 = "FragmentManager";
                    i4 = 2;
                    o5 = "fragmentStateManager.fragment";
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) self).fragmentStateManager;
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) o0).getFragment();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    o1 = ((api.android.view.View) o1).findFocus();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    ((api.androidx.fragment.app.Fragment) o0).setFocusedView(o1);
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "requestFocus: Saved focused view ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.v(o3, o1);
                case 4:
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).getFragment();
                    o1 = ((api.androidx.fragment.app.Fragment) o1).requireView();
                    o2 = "this.fragment.requireView()";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.android.view.View) o1).getParent();
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) self).fragmentStateManager;
                    ((api.androidx.fragment.app.FragmentStateManager) o2).addViewToContainer();
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i3));
                case 6:
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o1).getAlpha());
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    i2 = ((api.android.view.View) o1).getVisibility();
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.fragment.app.Fragment) o0).getPostOnViewCreatedAlpha());
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i0));
                    block = 14; continue;
                case 10:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) self).getLifecycleImpact();
                    o1 = api.androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
                    if (o0 != o1) { block = 14; continue; }
                case 11:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) self).fragmentStateManager;
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) o0).getFragment();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o1 = ((api.androidx.fragment.app.Fragment) o0).requireView();
                    o5 = "fragment.requireView()";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Clearing focus ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.android.view.View) o1).findFocus();
                    ((api.java.lang.StringBuilder) o4).append$2(o5);
                    o5 = " on view ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.v(o3, o0);
                case 13:
                    ((api.android.view.View) o1).clearFocus();
                case 14:
                    return;
            }
        }
    }
}
