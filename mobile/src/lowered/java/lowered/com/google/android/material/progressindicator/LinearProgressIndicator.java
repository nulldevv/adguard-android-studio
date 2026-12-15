package lowered.com.google.android.material.progressindicator;

/** LinearProgressIndicator.java (com.google.android.material.progressindicator.LinearProgressIndicator) */
public final class LinearProgressIndicator {
    public static final int DEF_STYLE_RES = 0;
    public static final int INDETERMINATE_ANIMATION_TYPE_CONTIGUOUS = 0;
    public static final int INDETERMINATE_ANIMATION_TYPE_DISJOINT = 1;
    public static final int INDICATOR_DIRECTION_END_TO_START = 3;
    public static final int INDICATOR_DIRECTION_LEFT_TO_RIGHT = 0;
    public static final int INDICATOR_DIRECTION_RIGHT_TO_LEFT = 1;
    public static final int INDICATOR_DIRECTION_START_TO_END = 2;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_LinearProgressIndicator;
        api.com.google.android.material.progressindicator.LinearProgressIndicator.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.LinearProgressIndicator) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.linearProgressIndicatorStyle;
        ((api.com.google.android.material.progressindicator.LinearProgressIndicator) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.progressindicator.LinearProgressIndicator.DEF_STYLE_RES;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$init(arg1, arg2, arg3, i0);
        ((api.com.google.android.material.progressindicator.LinearProgressIndicator) self).initializeDrawables();
        return;
    }

    /** initializeDrawables()V */
    public static void initializeDrawables(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).getContext();
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        o0 = api.com.google.android.material.progressindicator.IndeterminateDrawable.createLinearDrawable(o0, o1);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).setIndeterminateDrawable(o0);
        o0 = ((api.android.view.View) self).getContext();
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        o0 = api.com.google.android.material.progressindicator.DeterminateDrawable.createLinearDrawable(o0, o1);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).setProgressDrawable(o0);
        return;
    }

    /** createSpec(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public static Object createSpec(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.LinearProgressIndicator) self).createSpec(arg1, arg2);
        return arg1;
    }

    /** createSpec(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec; */
    public static Object createSpec$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.$allocate();
        ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).$init(arg1, arg2);
        return o0;
    }

    /** getIndeterminateAnimationType()I */
    public static int getIndeterminateAnimationType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).indeterminateAnimationType;
        return i0;
    }

    /** getIndicatorDirection()I */
    public static int getIndicatorDirection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).indicatorDirection;
        return i0;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    oA2 = oA1;
                    oA2 = bridge.Runtime.cast(oA2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    arg1 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) oA1).indicatorDirection;
                    arg3 = 1;
                    if (arg1 == arg3) { block = 7; continue; }
                case 1:
                    arg1 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (arg1 != arg3) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    arg1 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) oA1).indicatorDirection;
                    arg4 = 2;
                    if (arg1 == arg4) { block = 7; continue; }
                case 3:
                    arg1 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    arg1 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) oA1).indicatorDirection;
                    arg4 = 3;
                    if (arg1 != arg4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg3 = 0;
                    oA3 = null;
                case 7:
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) oA2).drawHorizontallyInverse = arg3;
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.android.view.View) self).getPaddingLeft();
                    arg4 = ((api.android.view.View) self).getPaddingRight();
                    arg3 = arg3 + arg4;
                    arg1 = arg1 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingTop();
                    arg4 = ((api.android.view.View) self).getPaddingBottom();
                    arg3 = arg3 + arg4;
                    arg2 = arg2 - arg3;
                    oA3 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    arg4 = 0;
                    oA4 = null;
                    if (oA3 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) oA3).setBounds(arg4, arg4, arg1, arg2);
                case 2:
                    oA3 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getProgressDrawable();
                    if (oA3 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) oA3).setBounds(arg4, arg4, arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setIndeterminateAnimationType(I)V */
    public static void setIndeterminateAnimationType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i0 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).indeterminateAnimationType;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).visibleToUser();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o1).indeterminateAnimationType = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).validateSpec();
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o0 = api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.$allocate();
                    o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate) o0).$init(o1);
                    ((api.com.google.android.material.progressindicator.IndeterminateDrawable) oA1).setAnimatorDelegate(o0);
                    block = 9; continue;
                case 8:
                    oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getIndeterminateDrawable();
                    o0 = api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate) o0).$init(o1, o2);
                    ((api.com.google.android.material.progressindicator.IndeterminateDrawable) oA1).setAnimatorDelegate(o0);
                case 9:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                    return;
            }
        }
    }

    /** setIndicatorColor([I)V */
    public static void setIndicatorColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$parent$setIndicatorColor(arg1);
        arg1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) arg1).validateSpec();
        return;
    }

    /** setIndicatorDirection(I)V */
    public static void setIndicatorDirection(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o1).indicatorDirection = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i1 = 1;
                    if (arg1 == i1) { block = 7; continue; }
                case 1:
                    i2 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i2 != i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i2 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o2).indicatorDirection;
                    i3 = 2;
                    if (i2 == i3) { block = 7; continue; }
                case 3:
                    i2 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    if (i2 != 0) { block = 6; continue; }
                case 4:
                    i2 = 3;
                    if (arg1 != i2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).drawHorizontallyInverse = i1;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                    return;
            }
        }
    }

    /** setProgressCompat(IZ)V */
    public static void setProgressCompat(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
                    i0 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) o0).indeterminateAnimationType;
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.widget.ProgressBar) self).isIndeterminate();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$parent$setProgressCompat(arg1, arg2);
                    return;
            }
        }
    }

    /** setTrackCornerRadius(I)V */
    public static void setTrackCornerRadius(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$parent$setTrackCornerRadius(arg1);
        oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec.class);
        ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) oA1).validateSpec();
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
        return;
    }
}
