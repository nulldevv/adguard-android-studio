package lowered.com.google.android.material.appbar;

/** com.google.android.material.appbar.ViewUtilsLollipop */
public final class ViewUtilsLollipop {
    /** [I */
    public static int[] STATE_LIST_ANIM_ATTRS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x1010448;
        o0 = new int[] {i0};
        api.com.google.android.material.appbar.ViewUtilsLollipop.STATE_LIST_ANIM_ATTRS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** setBoundsViewOutlineProvider(Landroid/view/View;)V */
    public static void setBoundsViewOutlineProvider(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.view.ViewOutlineProvider.BOUNDS;
        ((api.android.view.View) arg1).setOutlineProvider(o0);
        return;
    }

    /** setDefaultAppBarLayoutStateListAnimator(Landroid/view/View;F)V */
    public static void setDefaultAppBarLayoutStateListAnimator(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l2 = 0L, l9 = 0L;
        o0 = ((api.android.view.View) arg1).getResources();
        i1 = api.com.google.android.material.R$integer.app_bar_elevation_anim_duration;
        i0 = ((api.android.content.res.Resources) o0).getInteger(i1);
        o1 = api.android.animation.StateListAnimator.$allocate();
        ((api.android.animation.StateListAnimator) o1).$init();
        i2 = api.com.google.android.material.R$attr.state_liftable;
        i3 = api.com.google.android.material.R$attr.state_lifted;
        i3 = -i3;
        i4 = 0x101009e;
        o2 = new int[] {i4, i2, i3};
        i3 = 0;
        o3 = null;
        i5 = 1;
        o6 = new float[i5];
        i7 = 0;
        o7 = null;
        ((float[]) o6)[i7] = Float.intBitsToFloat(i3);
        o8 = "elevation";
        o6 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, o8, o6);
        l9 = (long) i0;
        o0 = ((api.android.animation.ObjectAnimator) o6).setDuration(l9);
        ((api.android.animation.StateListAnimator) o1).addState(o2, o0);
        o0 = new int[] {i4};
        o2 = new float[i5];
        ((float[]) o2)[i7] = Float.intBitsToFloat(bits1);
        oA1 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, o8, o2);
        oA1 = ((api.android.animation.ObjectAnimator) oA1).setDuration(l9);
        ((api.android.animation.StateListAnimator) o1).addState(o0, oA1);
        oA1 = new int[i7];
        o0 = new float[i5];
        ((float[]) o0)[i7] = Float.intBitsToFloat(i3);
        o0 = api.android.animation.ObjectAnimator.ofFloat$2(arg1, o8, o0);
        l2 = 0L;
        o0 = ((api.android.animation.ObjectAnimator) o0).setDuration(l2);
        ((api.android.animation.StateListAnimator) o1).addState(oA1, o0);
        ((api.android.view.View) arg1).setStateListAnimator(o1);
        return;
    }

    /** setStateListAnimatorFromAttrs(Landroid/view/View;Landroid/util/AttributeSet;II)V */
    public static void setStateListAnimatorFromAttrs(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i3 = 0, i4 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.android.view.View) arg1).getContext();
                    o2 = api.com.google.android.material.appbar.ViewUtilsLollipop.STATE_LIST_ANIM_ATTRS;
                    i7 = 0;
                    o7 = null;
                    o5 = new int[i7];
                    o0 = o6;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                case 1:
                    try {
                        arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(i7);
                        if (arg3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(i7, i7);
                        oA2 = api.android.animation.AnimatorInflater.loadStateListAnimator(o6, arg3);
                        ((api.android.view.View) arg1).setStateListAnimator(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
                case 6:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    throw (Throwable) arg1;
            }
        }
    }
}
