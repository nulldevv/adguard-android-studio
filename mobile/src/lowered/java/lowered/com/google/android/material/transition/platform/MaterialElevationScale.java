package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialElevationScale */
public final class MaterialElevationScale {
    public static final float DEFAULT_SCALE = 0x1.b333340000000p-1f;
    public boolean growing;

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.transition.platform.MaterialElevationScale.createPrimaryAnimatorProvider(arg1);
        o1 = api.com.google.android.material.transition.platform.MaterialElevationScale.createSecondaryAnimatorProvider();
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$init(o0, o1);
        ((api.com.google.android.material.transition.platform.MaterialElevationScale) self).growing = arg1;
        return;
    }

    /** createPrimaryAnimatorProvider(Z)Lcom/google/android/material/transition/platform/ScaleProvider; */
    public static Object createPrimaryAnimatorProvider(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.ScaleProvider.$allocate();
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).$init(arg1);
        arg1 = 0x3f59999a;
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).setOutgoingEndScale(Float.intBitsToFloat(arg1));
        ((api.com.google.android.material.transition.platform.ScaleProvider) o0).setIncomingStartScale(Float.intBitsToFloat(arg1));
        return o0;
    }

    /** createSecondaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object createSecondaryAnimatorProvider() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.FadeProvider.$allocate();
        ((api.com.google.android.material.transition.platform.FadeProvider) o0).$init();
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

    /** isGrowing()Z */
    public static int isGrowing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialElevationScale) self).growing;
        return i0;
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
