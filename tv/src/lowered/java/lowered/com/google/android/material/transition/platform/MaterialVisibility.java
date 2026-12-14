package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialVisibility */
public final class MaterialVisibility {
    /** Ljava/util/List; */
    public Object additionalAnimatorProviders;
    /** Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public Object primaryAnimatorProvider;
    /** Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public Object secondaryAnimatorProvider;

    /** <init>(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.android.transition.Visibility) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).additionalAnimatorProviders = o0;
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).primaryAnimatorProvider = arg1;
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).secondaryAnimatorProvider = arg2;
        return;
    }

    /** addAnimatorIfNeeded(Ljava/util/List;Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;Landroid/view/ViewGroup;Landroid/view/View;Z)V */
    public static void addAnimatorIfNeeded(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.google.android.material.transition.platform.VisibilityAnimatorProvider) arg2).createAppear(arg3, arg4);
                    block = 5; continue;
                case 4:
                    arg2 = ((api.com.google.android.material.transition.platform.VisibilityAnimatorProvider) arg2).createDisappear(arg3, arg4);
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.java.util.List) arg1).add(arg2);
                case 7:
                    return;
            }
        }
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroid/view/View;Z)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).primaryAnimatorProvider;
                    api.com.google.android.material.transition.platform.MaterialVisibility.addAnimatorIfNeeded(o1, o2, arg1, arg2, arg3);
                    o2 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).secondaryAnimatorProvider;
                    api.com.google.android.material.transition.platform.MaterialVisibility.addAnimatorIfNeeded(o1, o2, arg1, arg2, arg3);
                    o2 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).additionalAnimatorProviders;
                    o2 = ((api.java.util.List) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.transition.platform.VisibilityAnimatorProvider.class);
                    api.com.google.android.material.transition.platform.MaterialVisibility.addAnimatorIfNeeded(o1, o3, arg1, arg2, arg3);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    ((api.com.google.android.material.transition.platform.MaterialVisibility) self).maybeApplyThemeValues(arg1, arg3);
                    api.com.google.android.material.animation.AnimatorSetCompat.playTogether(o0, o1);
                    return o0;
            }
        }
    }

    /** maybeApplyThemeValues(Landroid/content/Context;Z)V */
    public static void maybeApplyThemeValues(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).getDurationThemeAttrResId(arg2);
        api.com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemeDuration(self, arg1, i0);
        i0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).getEasingThemeAttrResId(arg2);
        oA2 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).getDefaultEasingInterpolator(arg2);
        api.com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemeInterpolator(self, arg1, i0, oA2);
        return;
    }

    /** addAdditionalAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)V */
    public static void addAdditionalAnimatorProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).additionalAnimatorProviders;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** clearAdditionalAnimatorProvider()V */
    public static void clearAdditionalAnimatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).additionalAnimatorProviders;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** getDefaultEasingInterpolator(Z)Landroid/animation/TimeInterpolator; */
    public static Object getDefaultEasingInterpolator(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        return oA1;
    }

    /** getDurationThemeAttrResId(Z)I */
    public static int getDurationThemeAttrResId(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** getEasingThemeAttrResId(Z)I */
    public static int getEasingThemeAttrResId(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** getPrimaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object getPrimaryAnimatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).primaryAnimatorProvider;
        return o0;
    }

    /** getSecondaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object getSecondaryAnimatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).secondaryAnimatorProvider;
        return o0;
    }

    /** onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onAppear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        iA3 = 1;
        arg1 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).createAnimator(arg1, arg2, iA3);
        return arg1;
    }

    /** onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onDisappear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        iA3 = 0;
        arg3 = null;
        arg1 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).createAnimator(arg1, arg2, iA3);
        return arg1;
    }

    /** removeAdditionalAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)Z */
    public static int removeAdditionalAnimatorProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).additionalAnimatorProviders;
        iA1 = ((api.java.util.List) o0).remove(arg1);
        return iA1;
    }

    /** setSecondaryAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)V */
    public static void setSecondaryAnimatorProvider(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).secondaryAnimatorProvider = arg1;
        return;
    }
}
