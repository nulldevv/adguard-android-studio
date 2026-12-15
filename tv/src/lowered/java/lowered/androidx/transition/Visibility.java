package lowered.androidx.transition;

/** Visibility.java (androidx.transition.Visibility) */
public final class Visibility {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    public static final String PROPNAME_PARENT = "android:visibility:parent";
    public static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    public static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    /** [Ljava/lang/String; */
    public static String[] sTransitionProperties;
    public int mMode;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "android:visibility:visibility";
        o1 = "android:visibility:parent";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.transition.Visibility.sTransitionProperties = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.transition.Transition) self).$init();
        i0 = 3;
        ((api.androidx.transition.Visibility) self).mMode = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.Transition) self).$init(arg1, arg2);
                    i0 = 3;
                    ((api.androidx.transition.Visibility) self).mMode = i0;
                    o0 = api.androidx.transition.Styleable.VISIBILITY_TRANSITION;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.android.content.res.XmlResourceParser.class);
                    o0 = "transitionVisibilityMode";
                    i1 = 0;
                    o1 = null;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o0, i1, i1);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Visibility) self).setMode(iA2);
                case 2:
                    return;
            }
        }
    }

    /** captureValues(Landroidx/transition/TransitionValues;)V */
    public static void captureValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.androidx.transition.TransitionValues) arg1).view;
        i0 = ((api.android.view.View) o0).getVisibility();
        o1 = ((api.androidx.transition.TransitionValues) arg1).values;
        o0 = api.java.lang.Integer.valueOf(i0);
        o2 = "android:visibility:visibility";
        ((api.java.util.Map) o1).put(o2, o0);
        o0 = ((api.androidx.transition.TransitionValues) arg1).values;
        o1 = ((api.androidx.transition.TransitionValues) arg1).view;
        o1 = ((api.android.view.View) o1).getParent();
        o2 = "android:visibility:parent";
        ((api.java.util.Map) o0).put(o2, o1);
        i0 = 2;
        o0 = new int[i0];
        o1 = ((api.androidx.transition.TransitionValues) arg1).view;
        ((api.android.view.View) o1).getLocationOnScreen(o0);
        arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
        o1 = "android:visibility:screenLocation";
        ((api.java.util.Map) arg1).put(o1, o0);
        return;
    }

    /** getVisibilityChangeInfo(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroidx/transition/Visibility$VisibilityInfo; */
    public static Object getVisibilityChangeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.Visibility$VisibilityInfo.$allocate();
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i1;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i1;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    o4 = "android:visibility:parent";
                    o5 = "android:visibility:visibility";
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o6 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i6 = ((api.java.util.Map) o6).containsKey(o5);
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o6 = ((api.java.util.Map) o6).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility = i6;
                    o6 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o6 = ((api.java.util.Map) o6).get(o4);
                    o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup.class);
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartParent = o6;
                    block = 4; continue;
                case 3:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility = i3;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartParent = o2;
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o6 = ((api.androidx.transition.TransitionValues) arg2).values;
                    i6 = ((api.java.util.Map) o6).containsKey(o5);
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o2 = ((api.java.util.Map) o2).get(o5);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility = i2;
                    o2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o2 = ((api.java.util.Map) o2).get(o4);
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndParent = o2;
                    block = 8; continue;
                case 7:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility = i3;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndParent = o2;
                case 8:
                    i2 = 1;
                    if (arg1 == null) { block = 22; continue; }
                case 9:
                    if (arg2 == null) { block = 22; continue; }
                case 10:
                    iA1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility;
                    iA2 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility;
                    if (iA1 != iA2) { block = 13; continue; }
                case 11:
                    o3 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartParent;
                    o4 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndParent;
                    if (o3 != o4) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    if (iA1 == iA2) { block = 18; continue; }
                case 14:
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i1;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                    block = 28; continue;
                case 16:
                    if (iA2 != 0) { block = 28; continue; }
                case 17:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i2;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                    block = 28; continue;
                case 18:
                    arg1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndParent;
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i1;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                    block = 28; continue;
                case 20:
                    arg1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartParent;
                    if (arg1 != null) { block = 28; continue; }
                case 21:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i2;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                    block = 28; continue;
                case 22:
                    if (arg1 != null) { block = 25; continue; }
                case 23:
                    iA1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility;
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i2;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                    block = 28; continue;
                case 25:
                    if (arg2 != null) { block = 28; continue; }
                case 26:
                    iA1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility;
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn = i1;
                    ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange = i2;
                case 28:
                    return o0;
            }
        }
    }

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Visibility) self).captureValues(arg1);
        return;
    }

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.Visibility) self).captureValues(arg1);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i3 = 0, i5 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Visibility) self).getVisibilityChangeInfo(arg2, arg3);
                    i1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mVisibilityChange;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartParent;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndParent;
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i1 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mFadeIn;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i5 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility;
                    i7 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o6 = arg3;
                    arg1 = ((api.androidx.transition.Visibility) o2).onAppear(o3, o4, i5, o6, i7);
                    return arg1;
                case 5:
                    i3 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mStartVisibility;
                    i5 = ((api.androidx.transition.Visibility$VisibilityInfo) o0).mEndVisibility;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o4 = arg3;
                    arg1 = ((api.androidx.transition.Visibility) o0).onDisappear(o1, o2, i3, o4, i5);
                    return arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getMode()I */
    public static int getMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.transition.Visibility) self).mMode;
        return i0;
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.Visibility.sTransitionProperties;
        return o0;
    }

    /** isTransitionRequired(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Z */
    public static int isTransitionRequired(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o2 = "android:visibility:visibility";
                    i1 = ((api.java.util.Map) o1).containsKey(o2);
                    o3 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i2 = ((api.java.util.Map) o3).containsKey(o2);
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    arg1 = ((api.androidx.transition.Visibility) self).getVisibilityChangeInfo(arg1, arg2);
                    iA2 = ((api.androidx.transition.Visibility$VisibilityInfo) arg1).mVisibilityChange;
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    iA2 = ((api.androidx.transition.Visibility$VisibilityInfo) arg1).mStartVisibility;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    iA1 = ((api.androidx.transition.Visibility$VisibilityInfo) arg1).mEndVisibility;
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    i0 = 1;
                case 11:
                    return i0;
            }
        }
    }

    /** isVisible(Landroidx/transition/TransitionValues;)Z */
    public static int isVisible(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = "android:visibility:visibility";
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = "android:visibility:parent";
                    arg1 = ((api.java.util.Map) arg1).get(o2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onAppear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onAppear(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;ILandroidx/transition/TransitionValues;I)Landroid/animation/Animator; */
    public static Object onAppear$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.transition.Visibility) self).mMode;
                    arg5 = 1;
                    arg3 = arg3 & arg5;
                    i0 = 0;
                    o0 = null;
                    if (arg3 != arg5) { block = 7; continue; }
                case 1:
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    if (arg2 != null) { block = 6; continue; }
                case 4:
                    oA3 = ((api.androidx.transition.TransitionValues) arg4).view;
                    oA3 = ((api.android.view.View) oA3).getParent();
                    oA3 = bridge.Runtime.cast(oA3, api.android.view.View.class);
                    arg5 = 0;
                    oA5 = null;
                    o1 = ((api.androidx.transition.Transition) self).getMatchedTransitionValues(oA3, arg5);
                    oA3 = ((api.androidx.transition.Transition) self).getTransitionValues(oA3, arg5);
                    oA3 = ((api.androidx.transition.Visibility) self).getVisibilityChangeInfo(o1, oA3);
                    arg3 = ((api.androidx.transition.Visibility$VisibilityInfo) oA3).mVisibilityChange;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    oA3 = ((api.androidx.transition.TransitionValues) arg4).view;
                    arg1 = ((api.androidx.transition.Visibility) self).onAppear(arg1, oA3, arg2, arg4);
                    return arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object onDisappear(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onDisappear(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;ILandroidx/transition/TransitionValues;I)Landroid/animation/Animator; */
    public static Object onDisappear$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA3 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.transition.Visibility) self).mMode;
                    i0 = 2;
                    arg3 = arg3 & i0;
                    i1 = 0;
                    o1 = null;
                    if (arg3 == i0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    oA3 = ((api.androidx.transition.TransitionValues) arg2).view;
                    if (arg4 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.transition.TransitionValues) arg4).view;
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    i3 = api.androidx.transition.R$id.save_overlay_view;
                    o3 = ((api.android.view.View) oA3).getTag(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o2 = o1;
                    i6 = i5;
                    block = 31; continue;
                case 9:
                    if (o2 == null) { block = 17; continue; }
                case 10:
                    o3 = ((api.android.view.View) o2).getParent();
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    block = 17; continue;
                case 12:
                    i3 = 4;
                    if (arg5 != i3) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    if (oA3 != o2) { block = 16; continue; }
                case 15:
                    o3 = o2;
                    i6 = i4;
                    o2 = o1;
                    block = 19; continue;
                case 16:
                    o2 = o1;
                    o3 = o2;
                    i6 = i5;
                    block = 19; continue;
                case 17:
                    if (o2 == null) { block = 16; continue; }
                case 18:
                    o3 = o1;
                    i6 = i4;
                case 19:
                    if (i6 == 0) { block = 25; continue; }
                case 20:
                    o6 = ((api.android.view.View) oA3).getParent();
                    if (o6 != null) { block = 22; continue; }
                case 21:
                    block = 30; continue;
                case 22:
                    o6 = ((api.android.view.View) oA3).getParent();
                    i6 = (o6 instanceof api.android.view.View ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 23:
                    o6 = ((api.android.view.View) oA3).getParent();
                    o6 = bridge.Runtime.cast(o6, api.android.view.View.class);
                    o7 = ((api.androidx.transition.Transition) self).getTransitionValues(o6, i5);
                    o8 = ((api.androidx.transition.Transition) self).getMatchedTransitionValues(o6, i5);
                    o7 = ((api.androidx.transition.Visibility) self).getVisibilityChangeInfo(o7, o8);
                    i7 = ((api.androidx.transition.Visibility$VisibilityInfo) o7).mVisibilityChange;
                    if (i7 != 0) { block = 26; continue; }
                case 24:
                    o2 = api.androidx.transition.TransitionUtils.copyViewImage(arg1, oA3, o6);
                case 25:
                    i6 = i4;
                    o9 = o3;
                    o3 = o2;
                    o2 = o9;
                    block = 31; continue;
                case 26:
                    i7 = ((api.android.view.View) o6).getId();
                    o6 = ((api.android.view.View) o6).getParent();
                    if (o6 != null) { block = 25; continue; }
                case 27:
                    i6 = -1;
                    if (i7 == i6) { block = 25; continue; }
                case 28:
                    o6 = ((api.android.view.View) arg1).findViewById(i7);
                    if (o6 == null) { block = 25; continue; }
                case 29:
                    i6 = ((api.androidx.transition.Transition) self).mCanRemoveViews;
                    if (i6 == 0) { block = 25; continue; }
                case 30:
                    o2 = o3;
                    i6 = i4;
                    o3 = oA3;
                case 31:
                    if (o3 == null) { block = 39; continue; }
                case 32:
                    if (i6 != 0) { block = 34; continue; }
                case 33:
                    oA5 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o1 = "android:visibility:screenLocation";
                    oA5 = ((api.java.util.Map) oA5).get(o1);
                    oA5 = bridge.Runtime.cast(oA5, int[].class);
                    i1 = ((int[]) oA5)[i4];
                    arg5 = ((int[]) oA5)[i5];
                    o0 = new int[i0];
                    ((api.android.view.View) arg1).getLocationOnScreen(o0);
                    i2 = ((int[]) o0)[i4];
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) o3).getLeft();
                    i1 = i1 - i2;
                    ((api.android.view.View) o3).offsetLeftAndRight(i1);
                    i0 = ((int[]) o0)[i5];
                    arg5 = arg5 - i0;
                    i0 = ((api.android.view.View) o3).getTop();
                    arg5 = arg5 - i0;
                    ((api.android.view.View) o3).offsetTopAndBottom(arg5);
                    oA5 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
                    ((api.androidx.transition.ViewGroupOverlayImpl) oA5).add(o3);
                case 34:
                    arg2 = ((api.androidx.transition.Visibility) self).onDisappear(arg1, o3, arg2, arg4);
                    if (i6 != 0) { block = 38; continue; }
                case 35:
                    if (arg2 != null) { block = 37; continue; }
                case 36:
                    arg1 = api.androidx.transition.ViewGroupUtils.getOverlay(arg1);
                    ((api.androidx.transition.ViewGroupOverlayImpl) arg1).remove(o3);
                    block = 38; continue;
                case 37:
                    iA4 = api.androidx.transition.R$id.save_overlay_view;
                    ((api.android.view.View) oA3).setTag(iA4, o3);
                    arg4 = api.androidx.transition.Visibility$1.$allocate();
                    ((api.androidx.transition.Visibility$1) arg4).$init(self, arg1, o3, oA3);
                    ((api.androidx.transition.Transition) self).addListener(arg4);
                case 38:
                    return arg2;
                case 39:
                    if (o2 == null) { block = 44; continue; }
                case 40:
                    arg3 = ((api.android.view.View) o2).getVisibility();
                    api.androidx.transition.ViewUtils.setTransitionVisibility(o2, i4);
                    arg1 = ((api.androidx.transition.Visibility) self).onDisappear(arg1, o2, arg2, arg4);
                    if (arg1 == null) { block = 42; continue; }
                case 41:
                    arg2 = api.androidx.transition.Visibility$DisappearListener.$allocate();
                    ((api.androidx.transition.Visibility$DisappearListener) arg2).$init(o2, arg5, i5);
                    ((api.android.animation.Animator) arg1).addListener(arg2);
                    api.androidx.transition.AnimatorUtils.addPauseListener(arg1, arg2);
                    ((api.androidx.transition.Transition) self).addListener(arg2);
                    block = 43; continue;
                case 42:
                    api.androidx.transition.ViewUtils.setTransitionVisibility(o2, arg3);
                case 43:
                    return arg1;
                case 44:
                    return o1;
            }
        }
    }

    /** setMode(I)V */
    public static void setMode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & -4;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.Visibility) self).mMode = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Only MODE_IN and MODE_OUT flags are allowed";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
