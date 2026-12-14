package lowered.com.google.android.material.floatingactionbutton;

/** com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy */
public final class ExtendedFloatingActionButton$ChangeSizeStrategy {
    public boolean extending;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$Size; */
    public Object size;
    /** Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/AnimatorTracker;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$Size;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0 = arg1;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$init(arg1, arg2);
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size = arg3;
        ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending = arg4;
        return;
    }

    /** createAnimator()Landroid/animation/AnimatorSet; */
    public static Object createAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 2;
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).getCurrentMotionSpec();
                    o3 = "width";
                    i4 = ((api.com.google.android.material.animation.MotionSpec) o2).hasPropertyValues(o3);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) o2).getPropertyValues(o3);
                    o6 = ((Object[]) o4)[i5];
                    o7 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i7 = ((api.android.view.View) o7).getWidth();
                    i7 = Float.floatToRawIntBits((float) i7);
                    o8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o8).getWidth();
                    i8 = Float.floatToRawIntBits((float) i8);
                    o9 = new float[i1];
                    ((float[]) o9)[i5] = Float.intBitsToFloat(i7);
                    ((float[]) o9)[i0] = Float.intBitsToFloat(i8);
                    ((api.android.animation.PropertyValuesHolder) o6).setFloatValues(o9);
                    ((api.com.google.android.material.animation.MotionSpec) o2).setPropertyValues(o3, o4);
                case 2:
                    o3 = "height";
                    i4 = ((api.com.google.android.material.animation.MotionSpec) o2).hasPropertyValues(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) o2).getPropertyValues(o3);
                    o6 = ((Object[]) o4)[i5];
                    o7 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i7 = ((api.android.view.View) o7).getHeight();
                    i7 = Float.floatToRawIntBits((float) i7);
                    o8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o8).getHeight();
                    i8 = Float.floatToRawIntBits((float) i8);
                    o9 = new float[i1];
                    ((float[]) o9)[i5] = Float.intBitsToFloat(i7);
                    ((float[]) o9)[i0] = Float.intBitsToFloat(i8);
                    ((api.android.animation.PropertyValuesHolder) o6).setFloatValues(o9);
                    ((api.com.google.android.material.animation.MotionSpec) o2).setPropertyValues(o3, o4);
                case 4:
                    o3 = "paddingStart";
                    i4 = ((api.com.google.android.material.animation.MotionSpec) o2).hasPropertyValues(o3);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) o2).getPropertyValues(o3);
                    o6 = ((Object[]) o4)[i5];
                    o7 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i7 = api.androidx.core.view.ViewCompat.getPaddingStart(o7);
                    i7 = Float.floatToRawIntBits((float) i7);
                    o8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o8).getPaddingStart();
                    i8 = Float.floatToRawIntBits((float) i8);
                    o9 = new float[i1];
                    ((float[]) o9)[i5] = Float.intBitsToFloat(i7);
                    ((float[]) o9)[i0] = Float.intBitsToFloat(i8);
                    ((api.android.animation.PropertyValuesHolder) o6).setFloatValues(o9);
                    ((api.com.google.android.material.animation.MotionSpec) o2).setPropertyValues(o3, o4);
                case 6:
                    o3 = "paddingEnd";
                    i4 = ((api.com.google.android.material.animation.MotionSpec) o2).hasPropertyValues(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) o2).getPropertyValues(o3);
                    o6 = ((Object[]) o4)[i5];
                    o7 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i7 = api.androidx.core.view.ViewCompat.getPaddingEnd(o7);
                    i7 = Float.floatToRawIntBits((float) i7);
                    o8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i8 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o8).getPaddingEnd();
                    i8 = Float.floatToRawIntBits((float) i8);
                    o9 = new float[i1];
                    ((float[]) o9)[i5] = Float.intBitsToFloat(i7);
                    ((float[]) o9)[i0] = Float.intBitsToFloat(i8);
                    ((api.android.animation.PropertyValuesHolder) o6).setFloatValues(o9);
                    ((api.com.google.android.material.animation.MotionSpec) o2).setPropertyValues(o3, o4);
                case 8:
                    o3 = "labelOpacity";
                    i4 = ((api.com.google.android.material.animation.MotionSpec) o2).hasPropertyValues(o3);
                    if (i4 == 0) { block = 16; continue; }
                case 9:
                    o4 = ((api.com.google.android.material.animation.MotionSpec) o2).getPropertyValues(o3);
                    i6 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    i7 = 0x3f800000;
                    i8 = 0;
                    o8 = null;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i9 = i8;
                    block = 12; continue;
                case 11:
                    i9 = i7;
                case 12:
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i7 = i8;
                case 15:
                    o6 = ((Object[]) o4)[i5];
                    o1 = new float[i1];
                    ((float[]) o1)[i5] = Float.intBitsToFloat(i9);
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i7);
                    ((api.android.animation.PropertyValuesHolder) o6).setFloatValues(o1);
                    ((api.com.google.android.material.animation.MotionSpec) o2).setPropertyValues(o3, o4);
                case 16:
                    o0 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$createAnimator(o2);
                    return o0;
            }
        }
    }

    /** getDefaultMotionSpecResource()I */
    public static int getDefaultMotionSpecResource(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$animator.mtrl_extended_fab_change_size_expand_motion_spec;
                    block = 3; continue;
                case 2:
                    i0 = api.com.google.android.material.R$animator.mtrl_extended_fab_change_size_collapse_motion_spec;
                case 3:
                    return i0;
            }
        }
    }

    /** onAnimationEnd()V */
    public static void onAnimationEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationEnd();
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i1 = 0;
                    o1 = null;
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$602(o0, i1);
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    ((api.android.widget.TextView) o0).setHorizontallyScrolling(i1);
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).width;
                    ((api.android.view.ViewGroup$LayoutParams) o0).width = i1;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).height;
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = i1;
                    return;
            }
        }
    }

    /** onAnimationStart(Landroid/animation/Animator;)V */
    public static void onAnimationStart(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy) self).$parent$onAnimationStart(arg1);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
        i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$502(arg1, i0);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
        i0 = 1;
        api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$602(arg1, i0);
        arg1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
        ((api.android.widget.TextView) arg1).setHorizontallyScrolling(i0);
        return;
    }

    /** onChange(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OnChangedCallback;)V */
    public static void onChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback) arg1).onExtended(o0);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$OnChangedCallback) arg1).onShrunken(o0);
                case 5:
                    return;
            }
        }
    }

    /** performNow()V */
    public static void performNow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$502(o0, i1);
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i2 = ((api.android.view.ViewGroup$LayoutParams) o0).width;
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$302(o1, i2);
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i2 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$202(o1, i2);
                case 4:
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).width;
                    ((api.android.view.ViewGroup$LayoutParams) o0).width = i1;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o1).getLayoutParams();
                    i1 = ((api.android.view.ViewGroup$LayoutParams) o1).height;
                    ((api.android.view.ViewGroup$LayoutParams) o0).height = i1;
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o1).getPaddingStart();
                    o2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i2 = ((api.android.view.View) o2).getPaddingTop();
                    o3 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).size;
                    i3 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$Size) o3).getPaddingEnd();
                    o4 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i4 = ((api.android.view.View) o4).getPaddingBottom();
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o0, i1, i2, i3, i4);
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** shouldCancel()Z */
    public static int shouldCancel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).extending;
                    o1 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    i1 = api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.access$500(o1);
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    o0 = ((api.com.google.android.material.button.MaterialButton) o0).getIcon();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ChangeSizeStrategy) self).this$0;
                    o0 = ((api.android.widget.TextView) o0).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }
}
