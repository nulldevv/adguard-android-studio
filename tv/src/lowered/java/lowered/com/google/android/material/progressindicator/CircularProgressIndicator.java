package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.CircularProgressIndicator */
public final class CircularProgressIndicator {
    public static final int DEF_STYLE_RES = 0;
    public static final int INDICATOR_DIRECTION_CLOCKWISE = 0;
    public static final int INDICATOR_DIRECTION_COUNTERCLOCKWISE = 1;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_CircularProgressIndicator;
        api.com.google.android.material.progressindicator.CircularProgressIndicator.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.progressindicator.CircularProgressIndicator) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.circularProgressIndicatorStyle;
        ((api.com.google.android.material.progressindicator.CircularProgressIndicator) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.progressindicator.CircularProgressIndicator.DEF_STYLE_RES;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$init(arg1, arg2, arg3, i0);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicator) self).initializeDrawables();
        return;
    }

    /** initializeDrawables()V */
    public static void initializeDrawables(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).getContext();
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        o0 = api.com.google.android.material.progressindicator.IndeterminateDrawable.createCircularDrawable(o0, o1);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).setIndeterminateDrawable(o0);
        o0 = ((api.android.view.View) self).getContext();
        o1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        o0 = api.com.google.android.material.progressindicator.DeterminateDrawable.createCircularDrawable(o0, o1);
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).setProgressDrawable(o0);
        return;
    }

    /** createSpec(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/progressindicator/BaseProgressIndicatorSpec; */
    public static Object createSpec(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.progressindicator.CircularProgressIndicator) self).createSpec(arg1, arg2);
        return arg1;
    }

    /** createSpec(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/progressindicator/CircularProgressIndicatorSpec; */
    public static Object createSpec$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.$allocate();
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).$init(arg1, arg2);
        return o0;
    }

    /** getIndicatorDirection()I */
    public static int getIndicatorDirection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorDirection;
        return i0;
    }

    /** getIndicatorInset()I */
    public static int getIndicatorInset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorInset;
        return i0;
    }

    /** getIndicatorSize()I */
    public static int getIndicatorSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        i0 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorSize;
        return i0;
    }

    /** setIndicatorDirection(I)V */
    public static void setIndicatorDirection(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorDirection = arg1;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
        return;
    }

    /** setIndicatorInset(I)V */
    public static void setIndicatorInset(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    i1 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o1).indicatorInset;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).indicatorInset = arg1;
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setIndicatorSize(I)V */
    public static void setIndicatorSize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).getTrackThickness();
                    i0 = i0 * 2;
                    arg1 = api.java.lang.Math.max(arg1, i0);
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    i1 = ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o1).indicatorSize;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o1).indicatorSize = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
                    ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) o0).validateSpec();
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setTrackThickness(I)V */
    public static void setTrackThickness(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).$parent$setTrackThickness(arg1);
        oA1 = ((api.com.google.android.material.progressindicator.BaseProgressIndicator) self).spec;
        oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec.class);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) oA1).validateSpec();
        return;
    }
}
