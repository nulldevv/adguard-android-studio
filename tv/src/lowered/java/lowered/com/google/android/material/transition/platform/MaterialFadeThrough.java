package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialFadeThrough */
public final class MaterialFadeThrough {
    public static final float DEFAULT_START_SCALE = 0x1.d70a3e0000000p-1f;
    public static int DEFAULT_THEMED_DURATION_ATTR;
    public static int DEFAULT_THEMED_EASING_ATTR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.motionDurationLong1;
        api.com.google.android.material.transition.platform.MaterialFadeThrough.DEFAULT_THEMED_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.transition.platform.MaterialFadeThrough.DEFAULT_THEMED_EASING_ATTR = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.transition.platform.MaterialFadeThrough.createPrimaryAnimatorProvider();
        o1 = api.com.google.android.material.transition.platform.MaterialFadeThrough.createSecondaryAnimatorProvider();
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$init(o0, o1);
        return;
    }

    /** createPrimaryAnimatorProvider()Lcom/google/android/material/transition/platform/FadeThroughProvider; */
    public static Object createPrimaryAnimatorProvider() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.FadeThroughProvider.$allocate();
        ((api.com.google.android.material.transition.platform.FadeThroughProvider) o0).$init();
        return o0;
    }

    /** createSecondaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object createSecondaryAnimatorProvider() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.transition.platform.ScaleProvider.$allocate();
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).setScaleOnDisappear(i1);
        i1 = 0x3f6b851f;
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).setIncomingStartScale(Float.intBitsToFloat(i1));
        return o0;
    }

    /** addAdditionalAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)V */
    public static void addAdditionalAnimatorProvider(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$addAdditionalAnimatorProvider(arg1);
        return;
    }

    /** clearAdditionalAnimatorProvider()V */
    public static void clearAdditionalAnimatorProvider(Object self) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$clearAdditionalAnimatorProvider();
        return;
    }

    /** getDurationThemeAttrResId(Z)I */
    public static int getDurationThemeAttrResId(Object self, int arg1) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.MaterialFadeThrough.DEFAULT_THEMED_DURATION_ATTR;
        return arg1;
    }

    /** getEasingThemeAttrResId(Z)I */
    public static int getEasingThemeAttrResId(Object self, int arg1) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.MaterialFadeThrough.DEFAULT_THEMED_EASING_ATTR;
        return arg1;
    }

    /** getPrimaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object getPrimaryAnimatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$getPrimaryAnimatorProvider();
        return o0;
    }

    /** getSecondaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object getSecondaryAnimatorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$getSecondaryAnimatorProvider();
        return o0;
    }

    /** onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onAppear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$onAppear(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onDisappear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$onDisappear(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** removeAdditionalAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)Z */
    public static int removeAdditionalAnimatorProvider(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$removeAdditionalAnimatorProvider(arg1);
        return iA1;
    }

    /** setSecondaryAnimatorProvider(Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider;)V */
    public static void setSecondaryAnimatorProvider(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$parent$setSecondaryAnimatorProvider(arg1);
        return;
    }
}
