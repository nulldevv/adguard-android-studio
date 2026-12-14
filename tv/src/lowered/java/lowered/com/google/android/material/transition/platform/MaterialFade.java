package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialFade */
public final class MaterialFade {
    public static final float DEFAULT_FADE_END_THRESHOLD_ENTER = 0x1.3333340000000p-2f;
    public static final float DEFAULT_START_SCALE = 0x1.99999a0000000p-1f;
    public static int DEFAULT_THEMED_INCOMING_DURATION_ATTR;
    public static int DEFAULT_THEMED_INCOMING_EASING_ATTR;
    public static int DEFAULT_THEMED_OUTGOING_DURATION_ATTR;
    public static int DEFAULT_THEMED_OUTGOING_EASING_ATTR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.motionDurationMedium4;
        api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_INCOMING_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationShort3;
        api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_OUTGOING_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedDecelerateInterpolator;
        api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_INCOMING_EASING_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedAccelerateInterpolator;
        api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_OUTGOING_EASING_ATTR = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.transition.platform.MaterialFade.createPrimaryAnimatorProvider();
        o1 = api.com.google.android.material.transition.platform.MaterialFade.createSecondaryAnimatorProvider();
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$init(o0, o1);
        return;
    }

    /** createPrimaryAnimatorProvider()Lcom/google/android/material/transition/platform/FadeProvider; */
    public static Object createPrimaryAnimatorProvider() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.transition.platform.FadeProvider.$allocate();
        ((api.com.google.android.material.transition.platform.FadeProvider) o0).$init();
        i1 = 0x3e99999a;
        ((api.com.google.android.material.transition.platform.FadeProvider) o0).setIncomingEndThreshold(Float.intBitsToFloat(i1));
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
        i1 = 0x3f4ccccd;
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

    /** getDefaultEasingInterpolator(Z)Landroid/animation/TimeInterpolator; */
    public static Object getDefaultEasingInterpolator(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        return oA1;
    }

    /** getDurationThemeAttrResId(Z)I */
    public static int getDurationThemeAttrResId(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_INCOMING_DURATION_ATTR;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_OUTGOING_DURATION_ATTR;
                case 3:
                    return arg1;
            }
        }
    }

    /** getEasingThemeAttrResId(Z)I */
    public static int getEasingThemeAttrResId(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_INCOMING_EASING_ATTR;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.google.android.material.transition.platform.MaterialFade.DEFAULT_THEMED_OUTGOING_EASING_ATTR;
                case 3:
                    return arg1;
            }
        }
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
