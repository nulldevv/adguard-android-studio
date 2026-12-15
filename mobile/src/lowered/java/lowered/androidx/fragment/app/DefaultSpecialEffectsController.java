package lowered.androidx.fragment.app;

/** DefaultSpecialEffectsController.kt (androidx.fragment.app.DefaultSpecialEffectsController) */
public final class DefaultSpecialEffectsController {

    /** <init>(Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object container) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        ((api.androidx.fragment.app.SpecialEffectsController) self).$init(container);
        return;
    }

    /** applyContainerChanges(Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void applyContainerChanges(Object self, Object operation) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) operation).getFragment();
        o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
        operation = ((api.androidx.fragment.app.SpecialEffectsController$Operation) operation).getFinalState();
        o1 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.androidx.fragment.app.SpecialEffectsController$Operation$State) operation).applyState(o0);
        return;
    }

    /** c(Ljava/util/List;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/DefaultSpecialEffectsController;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.executeOperations$lambda$2(arg1, arg2, arg3);
        return;
    }

    /** captureTransitioningViews(Ljava/util/ArrayList;Landroid/view/View;)V */
    public static void captureTransitioningViews(Object self, Object transitioningViews, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (view instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = view;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i1 = api.androidx.core.view.ViewGroupCompat.isTransitionGroup(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) transitioningViews).contains(view);
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    ((api.java.util.ArrayList) transitioningViews).add(view);
                    block = 11; continue;
                case 4:
                    iA2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= iA2) { block = 11; continue; }
                case 6:
                    o2 = ((api.android.view.ViewGroup) o0).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getVisibility();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    o3 = "child";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) self).captureTransitioningViews(transitioningViews, o2);
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    i0 = ((api.java.util.ArrayList) transitioningViews).contains(view);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    ((api.java.util.ArrayList) transitioningViews).add(view);
                case 11:
                    return;
            }
        }
    }

    /** d(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V */
    public static void d(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startTransitions$lambda$9(arg1, arg2, arg3, arg4);
        return;
    }

    /** e(Landroid/animation/Animator;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startAnimations$lambda$3(arg1, arg2);
        return;
    }

    /** executeOperations$lambda$2(Ljava/util/List;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/DefaultSpecialEffectsController;)V */
    public static void executeOperations$lambda$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$awaitingContainerChanges";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = ((api.java.util.List) arg1).contains(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) arg1).remove(arg2);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) arg3).applyContainerChanges(arg2);
                case 2:
                    return;
            }
        }
    }

    /** f(Landroid/view/View;Landroidx/fragment/app/DefaultSpecialEffectsController;Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startAnimations$lambda$4(arg1, arg2, arg3, arg4);
        return;
    }

    /** findNamedViews(Ljava/util/Map;Landroid/view/View;)V */
    public static void findNamedViews(Object self, Object namedViews, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.getTransitionName(view);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Map) namedViews).put(o0, view);
                case 2:
                    i0 = (view instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    view = bridge.Runtime.cast(view, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) view).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.android.view.ViewGroup) view).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getVisibility();
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    o3 = "child";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) self).findNamedViews(namedViews, o2);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** g(Ljava/util/ArrayList;)V */
    public static void g(Object arg1) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startTransitions$lambda$11(arg1);
        return;
    }

    /** h(Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startTransitions$lambda$14$lambda$13(arg1, arg2);
        return;
    }

    /** i(Landroidx/fragment/app/FragmentTransitionImpl;Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.fragment.app.DefaultSpecialEffectsController.startTransitions$lambda$10(arg1, arg2, arg3);
        return;
    }

    /** retainMatchingViews(Landroidx/collection/ArrayMap;Ljava/util/Collection;)V */
    public static void retainMatchingViews(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.collection.ArrayMap) arg1).entrySet();
        o0 = "entries";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1.$allocate();
        ((api.androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1) o0).$init(arg2);
        api.f7.q.N(arg1, o0);
        return;
    }

    /** startAnimations(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V */
    public static void startAnimations(Object self, Object animationInfos, Object awaitingContainerChanges, int startedAnyTransition, Object startedTransitions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i13 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o7 = ((api.android.view.View) o0).getContext();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o9 = ((api.java.util.List) animationInfos).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) o9).hasNext();
                    o11 = " has started.";
                    o2 = "context";
                    o12 = "FragmentManager";
                    i13 = 2;
                    if (i1 == 0) { block = 21; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o9).next();
                    o14 = o1;
                    o14 = bridge.Runtime.cast(o14, api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo.class);
                    i1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).isVisibilityUnchanged();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).completeSpecialEffect();
                case 4:
                    o4 = startedTransitions;
                    block = 1; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o2);
                    o1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo) o14).getAnimation(o7);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).completeSpecialEffect();
                    block = 4; continue;
                case 7:
                    o15 = ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) o1).animator;
                    if (o15 != null) { block = 9; continue; }
                case 8:
                    ((api.java.util.List) o8).add(o14);
                    block = 4; continue;
                case 9:
                    o5 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).getOperation();
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o5).getFragment();
                    o4 = startedTransitions;
                    o2 = ((api.java.util.Map) o4).get(o5);
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i13);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Ignoring Animator set on ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " as this Fragment was involved in a Transition.";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(o12, o1);
                case 12:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).completeSpecialEffect();
                    block = 1; continue;
                case 13:
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o5).getFinalState();
                    o2 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE;
                    i16 = 1;
                    if (o0 != o2) { block = 15; continue; }
                case 14:
                    i3 = i16;
                    block = 16; continue;
                case 15:
                    i3 = 0;
                    o3 = null;
                case 16:
                    o2 = awaitingContainerChanges;
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.util.List) o2).remove(o5);
                case 18:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mView;
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    ((api.android.view.ViewGroup) o0).startViewTransition(o1);
                    o0 = api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1.$allocate();
                    animationInfos = o0;
                    o17 = o1;
                    o1 = self;
                    o2 = o17;
                    o4 = o5;
                    o10 = o5;
                    o5 = o14;
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1) o0).$init(o1, o2, i3, o4, o5);
                    ((api.android.animation.Animator) o15).addListener(o0);
                    o0 = o17;
                    ((api.android.animation.Animator) o15).setTarget(o0);
                    ((api.android.animation.Animator) o15).start();
                    i0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i13);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Animator from operation ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o10);
                    ((api.java.lang.StringBuilder) o0).append(o11);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.android.util.Log.v(o12, o0);
                case 20:
                    o0 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o14).getSignal();
                    o1 = api.androidx.fragment.app.a.$allocate();
                    ((api.androidx.fragment.app.a) o1).$init(o15, o10);
                    ((api.androidx.core.os.CancellationSignal) o0).setOnCancelListener(o1);
                    i0 = i16;
                    block = 1; continue;
                case 21:
                    o1 = ((api.java.util.List) o8).iterator();
                case 22:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 40; continue; }
                case 23:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo.class);
                    o4 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o3).getOperation();
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFragment();
                    o8 = "Ignoring Animation set on ";
                    if (startedAnyTransition == 0) { block = 27; continue; }
                case 24:
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i13);
                    if (i4 == 0) { block = 26; continue; }
                case 25:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o8);
                    ((api.java.lang.StringBuilder) o4).append$2(o5);
                    o5 = " as Animations cannot run alongside Transitions.";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.v(o12, o4);
                case 26:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o3).completeSpecialEffect();
                    block = 22; continue;
                case 27:
                    if (i0 == 0) { block = 31; continue; }
                case 28:
                    i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i13);
                    if (i4 == 0) { block = 30; continue; }
                case 29:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o8);
                    ((api.java.lang.StringBuilder) o4).append$2(o5);
                    o5 = " as Animations cannot run alongside Animators.";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.v(o12, o4);
                case 30:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o3).completeSpecialEffect();
                    block = 22; continue;
                case 31:
                    o5 = ((api.androidx.fragment.app.Fragment) o5).mView;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o2);
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo) o3).getAnimation(o7);
                    o9 = "Required value was null.";
                    if (o8 == null) { block = 39; continue; }
                case 32:
                    o8 = ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) o8).animation;
                    if (o8 == null) { block = 38; continue; }
                case 33:
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFinalState();
                    o10 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED;
                    if (o9 == o10) { block = 35; continue; }
                case 34:
                    ((api.android.view.View) o5).startAnimation(o8);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o3).completeSpecialEffect();
                    block = 37; continue;
                case 35:
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    ((api.android.view.ViewGroup) o9).startViewTransition(o5);
                    o9 = api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation.$allocate();
                    o10 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    ((api.androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation) o9).$init(o8, o10, o5);
                    o8 = api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3.$allocate();
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3) o8).$init(o4, o6, o5, o3);
                    ((api.android.view.animation.Animation) o9).setAnimationListener(o8);
                    ((api.android.view.View) o5).startAnimation(o9);
                    i8 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i13);
                    if (i8 == 0) { block = 37; continue; }
                case 36:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Animation from operation ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append$2(o4);
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o12, o8);
                case 37:
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o3).getSignal();
                    o9 = api.androidx.fragment.app.b.$allocate();
                    ((api.androidx.fragment.app.b) o9).$init(o5, o6, o3, o4);
                    ((api.androidx.core.os.CancellationSignal) o8).setOnCancelListener(o9);
                    block = 22; continue;
                case 38:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.java.lang.Object) o9).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 39:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.java.lang.Object) o9).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 40:
                    return;
            }
        }
    }

    /** startAnimations$lambda$3(Landroid/animation/Animator;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void startAnimations$lambda$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.android.animation.Animator) arg1).end();
                    iA0 = 2;
                    iA0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Animator from operation ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " has been canceled.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.v(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** startAnimations$lambda$4(Landroid/view/View;Landroidx/fragment/app/DefaultSpecialEffectsController;Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void startAnimations$lambda$4(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$animationInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    ((api.android.view.View) arg1).clearAnimation();
                    arg2 = ((api.androidx.fragment.app.SpecialEffectsController) arg2).getContainer();
                    ((api.android.view.ViewGroup) arg2).endViewTransition(arg1);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) arg3).completeSpecialEffect();
                    iA0 = 2;
                    iA0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Animation from operation ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg4);
                    arg2 = " has been cancelled.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.v(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** startTransitions(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;)Ljava/util/Map; */
    public static Object startTransitions(Object self, Object transitionInfos, Object awaitingContainerChanges, int isPop, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = isPop;
                    o2 = arg4;
                    o3 = arg5;
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.lang.Iterable) transitionInfos).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    i8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o8).isVisibilityUnchanged();
                    if (i8 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 1; continue;
                case 4:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 5:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 6:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o8).getHandlingImpl();
                    if (o8 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 5; continue;
                case 8:
                    o5 = ((api.java.lang.Iterable) o6).iterator();
                    i15 = 0;
                    o15 = null;
                case 9:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 10:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).getHandlingImpl();
                    if (o15 == null) { block = 14; continue; }
                case 11:
                    if (o8 != o15) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o7).getOperation();
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o2).getFragment();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " returned Transition ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).getTransition();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " which uses a different Transition type than other Fragments.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                    throw (Throwable) o2;
                case 14:
                    o15 = o8;
                    block = 9; continue;
                case 15:
                    if (o15 != null) { block = 20; continue; }
                case 16:
                    o1 = ((api.java.util.List) transitionInfos).iterator();
                case 17:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    o3 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o2).getOperation();
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o4).put(o3, o5);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o2).completeSpecialEffect();
                    block = 17; continue;
                case 19:
                    return o4;
                case 20:
                    o5 = api.android.view.View.$allocate();
                    o7 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o7 = ((api.android.view.View) o7).getContext();
                    ((api.android.view.View) o5).$init(o7);
                    o14 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o14).$init();
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    o11 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o11).$init();
                    o16 = ((api.java.util.List) transitionInfos).iterator();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i17 = 0;
                    o17 = null;
                case 21:
                    i7 = ((api.java.util.Iterator) o16).hasNext();
                    i18 = 2;
                    o10 = "FragmentManager";
                    if (i7 == 0) { block = 84; continue; }
                case 22:
                    o7 = ((api.java.util.Iterator) o16).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    i20 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).hasSharedElementTransition();
                    if (i20 == 0) { block = 83; continue; }
                case 23:
                    if (o2 == null) { block = 83; continue; }
                case 24:
                    if (o3 == null) { block = 83; continue; }
                case 25:
                    o7 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).getSharedElementTransition();
                    o7 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).cloneTransition(o7);
                    o9 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).wrapTransitionInSet(o7);
                    o7 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o7 = ((api.androidx.fragment.app.Fragment) o7).getSharedElementSourceNames();
                    o6 = "lastIn.fragment.sharedElementSourceNames";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    o6 = ((api.androidx.fragment.app.Fragment) o6).getSharedElementSourceNames();
                    o21 = o8;
                    o8 = "firstOut.fragment.sharedElementSourceNames";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o8);
                    o8 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    o8 = ((api.androidx.fragment.app.Fragment) o8).getSharedElementTargetNames();
                    o22 = o4;
                    o4 = "firstOut.fragment.sharedElementTargetNames";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o4);
                    i4 = ((api.java.util.ArrayList) o8).size();
                    o23 = o5;
                    o24 = o14;
                    i5 = 0;
                    o5 = null;
                case 26:
                    i14 = -1;
                    if (i5 >= i4) { block = 30; continue; }
                case 27:
                    i25 = i4;
                    o4 = ((api.java.util.ArrayList) o8).get(i5);
                    i4 = ((api.java.util.ArrayList) o7).indexOf(o4);
                    if (i4 == i14) { block = 29; continue; }
                case 28:
                    o14 = ((api.java.util.ArrayList) o6).get(i5);
                    ((api.java.util.ArrayList) o7).set(i4, o14);
                case 29:
                    i5 = i5 + 1;
                    i4 = i25;
                    block = 26; continue;
                case 30:
                    o4 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o4 = ((api.androidx.fragment.app.Fragment) o4).getSharedElementTargetNames();
                    o5 = "lastIn.fragment.sharedElementTargetNames";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    o5 = ((api.androidx.fragment.app.Fragment) o5).getExitTransitionCallback();
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o6 = ((api.androidx.fragment.app.Fragment) o6).getEnterTransitionCallback();
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    block = 33; continue;
                case 32:
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    o5 = ((api.androidx.fragment.app.Fragment) o5).getEnterTransitionCallback();
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o6 = ((api.androidx.fragment.app.Fragment) o6).getExitTransitionCallback();
                    o5 = api.e7.Tuples$t.a(o5, o6);
                case 33:
                    o6 = ((api.e7.Tuples$n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.androidx.core.app.SharedElementCallback.class);
                    o5 = ((api.e7.Tuples$n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.androidx.core.app.SharedElementCallback.class);
                    i8 = ((api.java.util.ArrayList) o7).size();
                    i14 = 0;
                    o14 = null;
                case 34:
                    if (i14 >= i8) { block = 36; continue; }
                case 35:
                    o26 = ((api.java.util.ArrayList) o7).get(i14);
                    i27 = i8;
                    o8 = o26;
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o26 = ((api.java.util.ArrayList) o4).get(i14);
                    o28 = o9;
                    o9 = o26;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Map) o11).put(o8, o9);
                    i14 = i14 + 1;
                    i8 = i27;
                    o9 = o28;
                    block = 34; continue;
                case 36:
                    o28 = o9;
                    i8 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i18);
                    if (i8 == 0) { block = 43; continue; }
                case 37:
                    o8 = ">>> entering view names <<<";
                    api.android.util.Log.v(o10, o8);
                    o8 = ((api.java.util.ArrayList) o4).iterator();
                case 38:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    o14 = "Name: ";
                    if (i9 == 0) { block = 40; continue; }
                case 39:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o26 = o8;
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o14);
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o10, o8);
                    o8 = o26;
                    block = 38; continue;
                case 40:
                    o8 = ">>> exiting view names <<<";
                    api.android.util.Log.v(o10, o8);
                    o8 = ((api.java.util.ArrayList) o7).iterator();
                case 41:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 43; continue; }
                case 42:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o26 = o8;
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o14);
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o10, o8);
                    o8 = o26;
                    block = 41; continue;
                case 43:
                    o8 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o8).$init();
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    o9 = ((api.androidx.fragment.app.Fragment) o9).mView;
                    o14 = "firstOut.fragment.mView";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o14);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) o0).findNamedViews(o8, o9);
                    ((api.androidx.collection.ArrayMap) o8).retainAll(o7);
                    if (o6 == null) { block = 55; continue; }
                case 44:
                    i9 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i18);
                    if (i9 == 0) { block = 46; continue; }
                case 45:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o14 = "Executing exit callback for operation ";
                    ((api.java.lang.StringBuilder) o9).append(o14);
                    ((api.java.lang.StringBuilder) o9).append$2(o2);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    api.android.util.Log.v(o10, o9);
                case 46:
                    ((api.androidx.core.app.SharedElementCallback) o6).onMapSharedElements(o7, o8);
                    i6 = ((api.java.util.ArrayList) o7).size();
                    i9 = -1;
                    i6 = i6 + i9;
                    if (i6 < 0) { block = 54; continue; }
                case 47:
                    i9 = i6 + -1;
                    o6 = ((api.java.util.ArrayList) o7).get(i6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o14 = ((api.androidx.collection.SimpleArrayMap) o8).get(o6);
                    o14 = bridge.Runtime.cast(o14, api.android.view.View.class);
                    if (o14 != null) { block = 49; continue; }
                case 48:
                    ((api.androidx.collection.SimpleArrayMap) o11).remove(o6);
                    o26 = o15;
                    block = 51; continue;
                case 49:
                    o26 = o15;
                    o15 = api.androidx.core.view.ViewCompat.getTransitionName(o14);
                    i15 = api.kotlin.jvm.internal.Intrinsics.b(o6, o15);
                    if (i15 != 0) { block = 51; continue; }
                case 50:
                    o6 = ((api.androidx.collection.SimpleArrayMap) o11).remove(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o14 = api.androidx.core.view.ViewCompat.getTransitionName(o14);
                    ((api.java.util.Map) o11).put(o14, o6);
                case 51:
                    if (i9 >= 0) { block = 53; continue; }
                case 52:
                    block = 56; continue;
                case 53:
                    i6 = i9;
                    o15 = o26;
                    block = 47; continue;
                case 54:
                    o26 = o15;
                    block = 56; continue;
                case 55:
                    o26 = o15;
                    o6 = ((api.androidx.collection.ArrayMap) o8).keySet();
                    ((api.androidx.collection.ArrayMap) o11).retainAll(o6);
                case 56:
                    o6 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o6).$init();
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o9 = ((api.androidx.fragment.app.Fragment) o9).mView;
                    o14 = "lastIn.fragment.mView";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o14);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) o0).findNamedViews(o6, o9);
                    ((api.androidx.collection.ArrayMap) o6).retainAll(o4);
                    o9 = ((api.androidx.collection.ArrayMap) o11).values();
                    ((api.androidx.collection.ArrayMap) o6).retainAll(o9);
                    if (o5 == null) { block = 69; continue; }
                case 57:
                    i9 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i18);
                    if (i9 == 0) { block = 59; continue; }
                case 58:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o14 = "Executing enter callback for operation ";
                    ((api.java.lang.StringBuilder) o9).append(o14);
                    ((api.java.lang.StringBuilder) o9).append$2(o3);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    api.android.util.Log.v(o10, o9);
                case 59:
                    ((api.androidx.core.app.SharedElementCallback) o5).onMapSharedElements(o4, o6);
                    i5 = ((api.java.util.ArrayList) o4).size();
                    i9 = -1;
                    i5 = i5 + i9;
                    if (i5 < 0) { block = 70; continue; }
                case 60:
                    i9 = i5 + -1;
                    o5 = ((api.java.util.ArrayList) o4).get(i5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o10 = ((api.androidx.collection.SimpleArrayMap) o6).get(o5);
                    o10 = bridge.Runtime.cast(o10, api.android.view.View.class);
                    o14 = "name";
                    if (o10 != null) { block = 63; continue; }
                case 61:
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o14);
                    o5 = api.androidx.fragment.app.FragmentTransition.findKeyForValue(o11, o5);
                    if (o5 == null) { block = 66; continue; }
                case 62:
                    ((api.androidx.collection.SimpleArrayMap) o11).remove(o5);
                    block = 66; continue;
                case 63:
                    o15 = api.androidx.core.view.ViewCompat.getTransitionName(o10);
                    i15 = api.kotlin.jvm.internal.Intrinsics.b(o5, o15);
                    if (i15 != 0) { block = 66; continue; }
                case 64:
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o14);
                    o5 = api.androidx.fragment.app.FragmentTransition.findKeyForValue(o11, o5);
                    if (o5 == null) { block = 66; continue; }
                case 65:
                    o10 = api.androidx.core.view.ViewCompat.getTransitionName(o10);
                    ((api.java.util.Map) o11).put(o5, o10);
                case 66:
                    if (i9 >= 0) { block = 68; continue; }
                case 67:
                    block = 70; continue;
                case 68:
                    i5 = i9;
                    block = 60; continue;
                case 69:
                    api.androidx.fragment.app.FragmentTransition.retainValues(o11, o6);
                case 70:
                    o5 = ((api.androidx.collection.ArrayMap) o11).keySet();
                    o9 = "sharedElementNameMapping.keys";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o9);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) o0).retainMatchingViews(o8, o5);
                    o5 = ((api.androidx.collection.ArrayMap) o11).values();
                    o9 = "sharedElementNameMapping.values";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o9);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) o0).retainMatchingViews(o6, o5);
                    i5 = ((api.androidx.collection.SimpleArrayMap) o11).isEmpty();
                    if (i5 == 0) { block = 72; continue; }
                case 71:
                    ((api.java.util.ArrayList) o13).clear();
                    ((api.java.util.ArrayList) o12).clear();
                    o8 = o21;
                    o4 = o22;
                    o5 = o23;
                    o14 = o24;
                    o15 = o26;
                    i9 = 0;
                    o9 = null;
                    block = 21; continue;
                case 72:
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg5).getFragment();
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg4).getFragment();
                    i10 = 1;
                    api.androidx.fragment.app.FragmentTransition.callSharedElementStartEnd(o5, o9, i1, o8, i10);
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o9 = api.androidx.fragment.app.d.$allocate();
                    ((api.androidx.fragment.app.d) o9).$init(o3, o2, i1, o6);
                    api.androidx.core.view.OneShotPreDrawListener.add(o5, o9);
                    o5 = ((api.androidx.collection.ArrayMap) o8).values();
                    ((api.java.util.ArrayList) o13).addAll(o5);
                    i5 = ((api.java.util.Collection) o7).isEmpty();
                    i5 = i5 ^ i10;
                    if (i5 == 0) { block = 74; continue; }
                case 73:
                    i5 = 0;
                    o5 = null;
                    o7 = ((api.java.util.ArrayList) o7).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o5 = ((api.androidx.collection.SimpleArrayMap) o8).get(o7);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    o15 = o26;
                    o9 = o28;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).setEpicenter(o9, o5);
                    block = 75; continue;
                case 74:
                    o15 = o26;
                    o9 = o28;
                    o5 = o21;
                case 75:
                    o7 = ((api.androidx.collection.ArrayMap) o6).values();
                    ((api.java.util.ArrayList) o12).addAll(o7);
                    i7 = ((api.java.util.Collection) o4).isEmpty();
                    i20 = 1;
                    i7 = i7 ^ 1;
                    if (i7 == 0) { block = 80; continue; }
                case 76:
                    i10 = 0;
                    o10 = null;
                    o4 = ((api.java.util.ArrayList) o4).get(i10);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o4 = ((api.androidx.collection.SimpleArrayMap) o6).get(o4);
                    o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                    if (o4 == null) { block = 79; continue; }
                case 77:
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o7 = api.androidx.fragment.app.e.$allocate();
                    o14 = o24;
                    ((api.androidx.fragment.app.e) o7).$init(o15, o4, o14);
                    api.androidx.core.view.OneShotPreDrawListener.add(o6, o7);
                    i17 = i20;
                case 78:
                    o4 = o23;
                    block = 81; continue;
                case 79:
                    o14 = o24;
                    block = 78; continue;
                case 80:
                    o14 = o24;
                    i10 = 0;
                    o10 = null;
                    block = 78; continue;
                case 81:
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).setSharedElementTargets(o9, o4, o13);
                    i6 = 0;
                    o6 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    o7 = o15;
                    o8 = o9;
                    o21 = o9;
                    o9 = o19;
                    o10 = o20;
                    o19 = o11;
                    o11 = o6;
                    o6 = o12;
                    o12 = o18;
                    o23 = o13;
                    o13 = o21;
                    o1 = o14;
                    o14 = o6;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o7).scheduleRemoveTargets(o8, o9, o10, o11, o12, o13, o14);
                    o7 = api.java.lang.Boolean.TRUE;
                    o14 = o22;
                    ((api.java.util.Map) o14).put(o2, o7);
                    ((api.java.util.Map) o14).put(o3, o7);
                    o8 = o5;
                    o12 = o6;
                    o11 = o19;
                    o9 = o21;
                    o13 = o23;
                    o5 = o4;
                    o4 = o14;
                case 82:
                    o14 = o1;
                    i1 = isPop;
                    block = 21; continue;
                case 83:
                    o21 = o8;
                    o19 = o11;
                    o6 = o12;
                    o23 = o13;
                    o1 = o14;
                    o14 = o4;
                    o4 = o5;
                    o5 = o4;
                    o12 = o6;
                    o4 = o14;
                    o11 = o19;
                    o8 = o21;
                    o13 = o23;
                    block = 82; continue;
                case 84:
                    o21 = o8;
                    o19 = o11;
                    o6 = o12;
                    o23 = o13;
                    o1 = o14;
                    i20 = 1;
                    o14 = o4;
                    o4 = o5;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o16 = ((api.java.util.List) transitionInfos).iterator();
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                case 85:
                    i7 = ((api.java.util.Iterator) o16).hasNext();
                    if (i7 == 0) { block = 114; continue; }
                case 86:
                    o7 = ((api.java.util.Iterator) o16).next();
                    o22 = o7;
                    o22 = bridge.Runtime.cast(o22, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    i7 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o22).isVisibilityUnchanged();
                    if (i7 == 0) { block = 88; continue; }
                case 87:
                    o7 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o22).getOperation();
                    o8 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o14).put(o7, o8);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o22).completeSpecialEffect();
                    block = 85; continue;
                case 88:
                    o7 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o22).getTransition();
                    o11 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).cloneTransition(o7);
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o22).getOperation();
                    if (o9 == null) { block = 92; continue; }
                case 89:
                    if (o8 == o2) { block = 91; continue; }
                case 90:
                    if (o8 != o3) { block = 92; continue; }
                case 91:
                    i7 = i20;
                    block = 93; continue;
                case 92:
                    i7 = 0;
                    o7 = null;
                case 93:
                    if (o11 != null) { block = 96; continue; }
                case 94:
                    if (i7 != 0) { block = 85; continue; }
                case 95:
                    o7 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o14).put(o8, o7);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o22).completeSpecialEffect();
                    block = 85; continue;
                case 96:
                    o24 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o14).$init();
                    o25 = o9;
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o8).getFragment();
                    o9 = ((api.androidx.fragment.app.Fragment) o9).mView;
                    o26 = o10;
                    o10 = "operation.fragment.mView";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) o0).captureTransitioningViews(o14, o9);
                    if (i7 == 0) { block = 100; continue; }
                case 97:
                    if (o8 != o2) { block = 99; continue; }
                case 98:
                    o7 = api.f7.q.d1(o23);
                    ((api.java.util.ArrayList) o14).removeAll(o7);
                    block = 100; continue;
                case 99:
                    o7 = api.f7.q.d1(o6);
                    ((api.java.util.ArrayList) o14).removeAll(o7);
                case 100:
                    i7 = ((api.java.util.ArrayList) o14).isEmpty();
                    if (i7 == 0) { block = 102; continue; }
                case 101:
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).addTarget(o11, o4);
                    o7 = awaitingContainerChanges;
                    o35 = o12;
                    o36 = o13;
                    o32 = o21;
                    o0 = o24;
                    o31 = o25;
                    o33 = o26;
                    o21 = o4;
                    o4 = o14;
                    block = 105; continue;
                case 102:
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).addTargets(o11, o14);
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    o7 = o15;
                    o9 = o8;
                    o10 = o21;
                    o8 = o11;
                    oA3 = o9;
                    o31 = o25;
                    o9 = o11;
                    o32 = o10;
                    o33 = o26;
                    o10 = o14;
                    o34 = o11;
                    o11 = o29;
                    o35 = o12;
                    o12 = o30;
                    o36 = o13;
                    o13 = o27;
                    o21 = o4;
                    o4 = o14;
                    o0 = o24;
                    o14 = o28;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o7).scheduleRemoveTargets(o8, o9, o10, o11, o12, o13, o14);
                    o7 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) oA3).getFinalState();
                    o8 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.GONE;
                    if (o7 != o8) { block = 104; continue; }
                case 103:
                    o7 = awaitingContainerChanges;
                    o8 = oA3;
                    ((api.java.util.List) o7).remove(o8);
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init(o4);
                    o10 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o8).getFragment();
                    o10 = ((api.androidx.fragment.app.Fragment) o10).mView;
                    ((api.java.util.ArrayList) o9).remove(o10);
                    o10 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o8).getFragment();
                    o10 = ((api.androidx.fragment.app.Fragment) o10).mView;
                    o11 = o34;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).scheduleHideFragmentView(o11, o10, o9);
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o10 = api.androidx.fragment.app.f.$allocate();
                    ((api.androidx.fragment.app.f) o10).$init(o4);
                    api.androidx.core.view.OneShotPreDrawListener.add(o9, o10);
                    block = 105; continue;
                case 104:
                    o7 = awaitingContainerChanges;
                    o8 = oA3;
                    o11 = o34;
                case 105:
                    o9 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o8).getFinalState();
                    o10 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                    if (o9 != o10) { block = 109; continue; }
                case 106:
                    ((api.java.util.ArrayList) o5).addAll(o4);
                    if (i17 == 0) { block = 108; continue; }
                case 107:
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).setEpicenter$2(o11, o1);
                case 108:
                    o4 = o32;
                    block = 110; continue;
                case 109:
                    o4 = o32;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).setEpicenter(o11, o4);
                case 110:
                    o9 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o8, o9);
                    i8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o22).isOverlapAllowed();
                    if (i8 == 0) { block = 113; continue; }
                case 111:
                    o13 = o36;
                    i8 = 0;
                    o8 = null;
                    o13 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).mergeTransitionsTogether(o13, o11, o8);
                    o14 = o0;
                    o9 = o31;
                    o10 = o33;
                    o12 = o35;
                case 112:
                    o0 = self;
                    o37 = o21;
                    o21 = o4;
                    o4 = o37;
                    block = 85; continue;
                case 113:
                    o12 = o35;
                    o13 = o36;
                    i8 = 0;
                    o8 = null;
                    o12 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).mergeTransitionsTogether(o12, o11, o8);
                    o14 = o0;
                    o9 = o31;
                    o10 = o33;
                    block = 112; continue;
                case 114:
                    o33 = o10;
                    o0 = o14;
                    o14 = o9;
                    o1 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).mergeTransitionsInSequence(o13, o12, o14);
                    if (o1 != null) { block = 116; continue; }
                case 115:
                    return o0;
                case 116:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o7 = ((api.java.lang.Iterable) transitionInfos).iterator();
                case 117:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 120; continue; }
                case 118:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    i9 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o9).isVisibilityUnchanged();
                    if (i9 != 0) { block = 117; continue; }
                case 119:
                    ((api.java.util.Collection) o4).add(o8);
                    block = 117; continue;
                case 120:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 121:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 138; continue; }
                case 122:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.class);
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).getTransition();
                    o9 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o7).getOperation();
                    if (o14 == null) { block = 126; continue; }
                case 123:
                    if (o9 == o2) { block = 125; continue; }
                case 124:
                    if (o9 != o3) { block = 126; continue; }
                case 125:
                    i10 = i20;
                    block = 127; continue;
                case 126:
                    i10 = 0;
                    o10 = null;
                case 127:
                    if (o8 != null) { block = 131; continue; }
                case 128:
                    if (i10 == 0) { block = 130; continue; }
                case 129:
                    block = 131; continue;
                case 130:
                    o10 = o33;
                    block = 137; continue;
                case 131:
                    o8 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    i8 = api.androidx.core.view.ViewCompat.isLaidOut(o8);
                    if (i8 != 0) { block = 136; continue; }
                case 132:
                    i8 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i18);
                    if (i8 == 0) { block = 134; continue; }
                case 133:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o10 = "SpecialEffectsController: Container ";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o10 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    ((api.java.lang.StringBuilder) o8).append$2(o10);
                    o10 = " has not been laid out. Completing operation ";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    ((api.java.lang.StringBuilder) o8).append$2(o9);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    o10 = o33;
                    api.android.util.Log.v(o10, o8);
                    block = 135; continue;
                case 134:
                    o10 = o33;
                case 135:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o7).completeSpecialEffect();
                    block = 137; continue;
                case 136:
                    o10 = o33;
                    o8 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o7).getOperation();
                    o8 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o8).getFragment();
                    o11 = ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) o7).getSignal();
                    o12 = api.androidx.fragment.app.g.$allocate();
                    ((api.androidx.fragment.app.g) o12).$init(o7, o9);
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).setListenerForTransitionEnd(o8, o1, o11, o12);
                case 137:
                    o33 = o10;
                    block = 121; continue;
                case 138:
                    o10 = o33;
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    i2 = api.androidx.core.view.ViewCompat.isLaidOut(o2);
                    if (i2 != 0) { block = 140; continue; }
                case 139:
                    return o0;
                case 140:
                    i2 = 4;
                    api.androidx.fragment.app.FragmentTransition.setViewVisibility(o5, i2);
                    o11 = ((api.androidx.fragment.app.FragmentTransitionImpl) o15).prepareSetNameOverridesReordered(o6);
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i18);
                    if (i2 == 0) { block = 147; continue; }
                case 141:
                    o2 = ">>>>> Beginning transition <<<<<";
                    api.android.util.Log.v(o10, o2);
                    o2 = ">>>>> SharedElementFirstOutViews <<<<<";
                    api.android.util.Log.v(o10, o2);
                    o2 = ((api.java.util.ArrayList) o23).iterator();
                case 142:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    o4 = " Name: ";
                    o7 = "View: ";
                    if (i3 == 0) { block = 144; continue; }
                case 143:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o8 = "sharedElementFirstOutViews";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o8);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append$2(o3);
                    ((api.java.lang.StringBuilder) o8).append(o4);
                    o3 = api.androidx.core.view.ViewCompat.getTransitionName(o3);
                    ((api.java.lang.StringBuilder) o8).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o10, o3);
                    block = 142; continue;
                case 144:
                    o2 = ">>>>> SharedElementLastInViews <<<<<";
                    api.android.util.Log.v(o10, o2);
                    o2 = ((api.java.util.ArrayList) o6).iterator();
                case 145:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 147; continue; }
                case 146:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o8 = "sharedElementLastInViews";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o8);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append$2(o3);
                    ((api.java.lang.StringBuilder) o8).append(o4);
                    o3 = api.androidx.core.view.ViewCompat.getTransitionName(o3);
                    ((api.java.lang.StringBuilder) o8).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.android.util.Log.v(o10, o3);
                    block = 145; continue;
                case 147:
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).beginDelayedTransition(o2, o1);
                    o8 = ((api.androidx.fragment.app.SpecialEffectsController) self).getContainer();
                    o7 = o15;
                    o9 = o23;
                    o10 = o6;
                    o12 = o19;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o7).setNameOverridesReordered(o8, o9, o10, o11, o12);
                    i1 = 0;
                    o1 = null;
                    api.androidx.fragment.app.FragmentTransition.setViewVisibility(o5, i1);
                    o1 = o23;
                    ((api.androidx.fragment.app.FragmentTransitionImpl) o15).swapSharedElementTargets(o14, o1, o6);
                    return o0;
            }
        }
    }

    /** startTransitions$lambda$10(Landroidx/fragment/app/FragmentTransitionImpl;Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void startTransitions$lambda$10(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$impl";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$lastInEpicenterRect";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.androidx.fragment.app.FragmentTransitionImpl) arg1).getBoundsOnScreen(arg2, arg3);
        return;
    }

    /** startTransitions$lambda$11(Ljava/util/ArrayList;)V */
    public static void startTransitions$lambda$11(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "$transitioningViews";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 4;
        api.androidx.fragment.app.FragmentTransition.setViewVisibility(arg1, i0);
        return;
    }

    /** startTransitions$lambda$14$lambda$13(Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;Landroidx/fragment/app/SpecialEffectsController$Operation;)V */
    public static void startTransitions$lambda$14$lambda$13(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$transitionInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$operation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) arg1).completeSpecialEffect();
                    iA0 = 2;
                    iA0 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Transition for operation ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " has completed";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "FragmentManager";
                    api.android.util.Log.v(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** startTransitions$lambda$9(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V */
    public static void startTransitions$lambda$9(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "$lastInViews";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        arg1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg1).getFragment();
        arg2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) arg2).getFragment();
        i0 = 0;
        o0 = null;
        api.androidx.fragment.app.FragmentTransition.callSharedElementStartEnd(arg1, arg2, arg3, arg4, i0);
        return;
    }

    /** syncAnimations(Ljava/util/List;)V */
    public static void syncAnimations(Object self, Object operations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.w0(operations);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o0 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o0).getFragment();
                    operations = ((api.java.util.List) operations).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) operations).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) operations).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mAnimationInfo;
                    o3 = ((api.androidx.fragment.app.Fragment) o0).mAnimationInfo;
                    i3 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o3).mEnterAnim;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o2).mEnterAnim = i3;
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mAnimationInfo;
                    o3 = ((api.androidx.fragment.app.Fragment) o0).mAnimationInfo;
                    i3 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o3).mExitAnim;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o2).mExitAnim = i3;
                    o2 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mAnimationInfo;
                    o3 = ((api.androidx.fragment.app.Fragment) o0).mAnimationInfo;
                    i3 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o3).mPopEnterAnim;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o2).mPopEnterAnim = i3;
                    o1 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o1).getFragment();
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mAnimationInfo;
                    o2 = ((api.androidx.fragment.app.Fragment) o0).mAnimationInfo;
                    i2 = ((api.androidx.fragment.app.Fragment$AnimationInfo) o2).mPopExitAnim;
                    ((api.androidx.fragment.app.Fragment$AnimationInfo) o1).mPopExitAnim = i2;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** executeOperations(Ljava/util/List;Z)V */
    public static void executeOperations(Object self, Object arg1, int isPop) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "operations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    o3 = "operation.fragment.mView";
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o5 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFragment();
                    o6 = ((api.androidx.fragment.app.Fragment) o6).mView;
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o3);
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o5).asOperationState(o6);
                    o6 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                    if (o5 != o6) { block = 1; continue; }
                case 3:
                    o4 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).getFinalState();
                    if (o4 == o6) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    i0 = ((api.java.util.List) arg1).size();
                    o0 = ((api.java.util.List) arg1).listIterator(i0);
                case 7:
                    i4 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i4 == 0) { block = 11; continue; }
                case 8:
                    o4 = ((api.java.util.ListIterator) o0).previous();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o6 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
                    o7 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o5).getFragment();
                    o7 = ((api.androidx.fragment.app.Fragment) o7).mView;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o3);
                    o6 = ((api.androidx.fragment.app.SpecialEffectsController$Operation$State$Companion) o6).asOperationState(o7);
                    o7 = api.androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
                    if (o6 == o7) { block = 7; continue; }
                case 9:
                    o5 = ((api.androidx.fragment.app.SpecialEffectsController$Operation) o5).getFinalState();
                    if (o5 != o7) { block = 7; continue; }
                case 10:
                    o2 = o4;
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    i0 = 2;
                    i3 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    o10 = " to ";
                    o11 = "FragmentManager";
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Executing operations from ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    ((api.java.lang.StringBuilder) o3).append(o10);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.v(o11, o3);
                case 13:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o12 = api.f7.q.b1(arg1);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) self).syncAnimations(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 14:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 21; continue; }
                case 15:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    o6 = api.androidx.core.os.CancellationSignal.$allocate();
                    ((api.androidx.core.os.CancellationSignal) o6).$init();
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).markStartedSpecialEffect(o6);
                    o7 = api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo.$allocate();
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo) o7).$init(o4, o6, isPop);
                    ((api.java.util.List) o3).add(o7);
                    o6 = api.androidx.core.os.CancellationSignal.$allocate();
                    ((api.androidx.core.os.CancellationSignal) o6).$init();
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).markStartedSpecialEffect(o6);
                    o7 = api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    if (isPop == 0) { block = 18; continue; }
                case 16:
                    if (o4 != o1) { block = 20; continue; }
                case 17:
                    i8 = i9;
                    block = 20; continue;
                case 18:
                    if (o4 != o2) { block = 20; continue; }
                case 19:
                    block = 17; continue;
                case 20:
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController$TransitionInfo) o7).$init(o4, o6, isPop, i8);
                    ((api.java.util.List) o5).add(o7);
                    o6 = api.androidx.fragment.app.c.$allocate();
                    ((api.androidx.fragment.app.c) o6).$init(o12, o4, self);
                    ((api.androidx.fragment.app.SpecialEffectsController$Operation) o4).addCompletionListener(o6);
                    block = 14; continue;
                case 21:
                    o4 = self;
                    o6 = o12;
                    i7 = isPop;
                    o8 = o1;
                    o9 = o2;
                    arg1 = ((api.androidx.fragment.app.DefaultSpecialEffectsController) o4).startTransitions(o5, o6, i7, o8, o9);
                    oA2 = api.java.lang.Boolean.TRUE;
                    isPop = ((api.java.util.Map) arg1).containsValue(oA2);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) self).startAnimations(o3, o12, isPop, arg1);
                    arg1 = ((api.java.util.List) o12).iterator();
                case 22:
                    isPop = ((api.java.util.Iterator) arg1).hasNext();
                    if (isPop == 0) { block = 24; continue; }
                case 23:
                    oA2 = ((api.java.util.Iterator) arg1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.fragment.app.SpecialEffectsController$Operation.class);
                    ((api.androidx.fragment.app.DefaultSpecialEffectsController) self).applyContainerChanges(oA2);
                    block = 22; continue;
                case 24:
                    ((api.java.util.List) o12).clear();
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "Completed executing operations from ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o10);
                    ((api.java.lang.StringBuilder) arg1).append$2(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.android.util.Log.v(o11, arg1);
                case 26:
                    return;
            }
        }
    }
}
