package lowered.com.google.android.material.transition.platform;

/** com.google.android.material.transition.platform.MaterialSharedAxis */
public final class MaterialSharedAxis {
    public static final int DEFAULT_THEMED_DURATION_ATTR = 0;
    public static final int DEFAULT_THEMED_EASING_ATTR = 0;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = 2;
    public int axis;
    public boolean forward;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.motionDurationLong1;
        api.com.google.android.material.transition.platform.MaterialSharedAxis.DEFAULT_THEMED_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.transition.platform.MaterialSharedAxis.DEFAULT_THEMED_EASING_ATTR = i0;
        return;
    }

    /** <init>(IZ)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.transition.platform.MaterialSharedAxis.createPrimaryAnimatorProvider(arg1, arg2);
        o1 = api.com.google.android.material.transition.platform.MaterialSharedAxis.createSecondaryAnimatorProvider();
        ((api.com.google.android.material.transition.platform.MaterialVisibility) self).$init(o0, o1);
        ((api.com.google.android.material.transition.platform.MaterialSharedAxis) self).axis = arg1;
        ((api.com.google.android.material.transition.platform.MaterialSharedAxis) self).forward = arg2;
        return;
    }

    /** createPrimaryAnimatorProvider(IZ)Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object createPrimaryAnimatorProvider(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 9; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA0 = api.com.google.android.material.transition.platform.ScaleProvider.$allocate();
                    ((api.com.google.android.material.transition.platform.ScaleProvider) oA0).$init(arg2);
                    return oA0;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid axis: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA0);
                    throw (Throwable) oA1;
                case 5:
                    oA0 = api.com.google.android.material.transition.platform.SlideDistanceProvider.$allocate();
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = 80;
                    block = 8; continue;
                case 7:
                    arg2 = 48;
                case 8:
                    ((api.com.google.android.material.transition.platform.SlideDistanceProvider) oA0).$init(arg2);
                    return oA0;
                case 9:
                    oA0 = api.com.google.android.material.transition.platform.SlideDistanceProvider.$allocate();
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    arg2 = 0x800005;
                    block = 12; continue;
                case 11:
                    arg2 = 0x800003;
                case 12:
                    ((api.com.google.android.material.transition.platform.SlideDistanceProvider) oA0).$init(arg2);
                    return oA0;
            }
        }
    }

    /** createSecondaryAnimatorProvider()Lcom/google/android/material/transition/platform/VisibilityAnimatorProvider; */
    public static Object createSecondaryAnimatorProvider() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.FadeThroughProvider.$allocate();
        ((api.com.google.android.material.transition.platform.FadeThroughProvider) o0).$init();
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

    /** getAxis()I */
    public static int getAxis(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialSharedAxis) self).axis;
        return i0;
    }

    /** getDurationThemeAttrResId(Z)I */
    public static int getDurationThemeAttrResId(Object self, int arg1) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.MaterialSharedAxis.DEFAULT_THEMED_DURATION_ATTR;
        return arg1;
    }

    /** getEasingThemeAttrResId(Z)I */
    public static int getEasingThemeAttrResId(Object self, int arg1) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.MaterialSharedAxis.DEFAULT_THEMED_EASING_ATTR;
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

    /** isForward()Z */
    public static int isForward(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialSharedAxis) self).forward;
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
