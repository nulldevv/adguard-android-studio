package lowered.com.google.android.material.slider;

/** com.google.android.material.slider.BaseSlider$AccessibilityHelper */
public final class BaseSlider$AccessibilityHelper {
    /** Lcom/google/android/material/slider/BaseSlider; */
    public Object slider;
    /** Landroid/graphics/Rect; */
    public Object virtualViewBounds;

    /** <init>(Lcom/google/android/material/slider/BaseSlider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.customview.widget.ExploreByTouchHelper) self).$init(arg1);
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).virtualViewBounds = o0;
        ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider = arg1;
        return;
    }

    /** startOrEndDescription(I)Ljava/lang/String; */
    public static Object startOrEndDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) o0).getValues();
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    i0 = api.com.google.android.material.R$string.material_slider_range_end;
                    oA1 = ((api.android.content.Context) oA1).getString(i0);
                    return oA1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    i0 = api.com.google.android.material.R$string.material_slider_range_start;
                    oA1 = ((api.android.content.Context) oA1).getString(i0);
                    return oA1;
                case 4:
                    oA1 = "";
                    return oA1;
            }
        }
    }

    /** getVirtualViewAt(FF)I */
    public static int getVirtualViewAt(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) o1).getValues();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).virtualViewBounds;
                    ((api.com.google.android.material.slider.BaseSlider) o1).updateBoundsForVirtualViewId(i0, o2);
                    o1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).virtualViewBounds;
                    i2 = (int) Float.intBitsToFloat(bits1);
                    i3 = (int) Float.intBitsToFloat(bits2);
                    i1 = ((api.android.graphics.Rect) o1).contains(i2, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    bits1 = -1;
                    return bits1;
            }
        }
    }

    /** getVisibleVirtualViews(Ljava/util/List;)V */
    public static void getVisibleVirtualViews(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) o1).getValues();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onPerformActionForVirtualView(IILandroid/os/Bundle;)Z */
    public static int onPerformActionForVirtualView(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i0 = ((api.android.view.View) o0).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 4096;
                    i2 = 1;
                    i3 = 8192;
                    if (arg2 == i0) { block = 12; continue; }
                case 3:
                    if (arg2 == i3) { block = 12; continue; }
                case 4:
                    i0 = 0x102003d;
                    if (arg2 == i0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    if (arg3 == null) { block = 11; continue; }
                case 7:
                    oA2 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
                    i0 = ((api.android.os.BaseBundle) arg3).containsKey(oA2);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    arg2 = Float.floatToRawIntBits(((api.android.os.Bundle) arg3).getFloat(oA2));
                    arg3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    arg2 = api.com.google.android.material.slider.BaseSlider.access$500(arg3, arg1, Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    api.com.google.android.material.slider.BaseSlider.access$600(oA2);
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    ((api.android.view.View) oA2).postInvalidate();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).invalidateVirtualView(arg1);
                    return i2;
                case 11:
                    return i1;
                case 12:
                    arg3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i0 = 20;
                    iA3 = Float.floatToRawIntBits(api.com.google.android.material.slider.BaseSlider.access$700(arg3, i0));
                    if (arg2 != i3) { block = 14; continue; }
                case 13:
                    iA3 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA3));
                case 14:
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    arg2 = ((api.com.google.android.material.slider.BaseSlider) oA2).isRtl();
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    iA3 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA3));
                case 16:
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    oA2 = ((api.com.google.android.material.slider.BaseSlider) oA2).getValues();
                    oA2 = ((api.java.util.List) oA2).get(arg1);
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.Float.class);
                    arg2 = Float.floatToRawIntBits(((api.java.lang.Float) oA2).floatValue());
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(iA3));
                    arg3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    iA3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) arg3).getValueFrom());
                    o0 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) o0).getValueTo());
                    arg2 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(arg2), Float.intBitsToFloat(iA3), Float.intBitsToFloat(i0)));
                    arg3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    arg2 = api.com.google.android.material.slider.BaseSlider.access$500(arg3, arg1, Float.intBitsToFloat(arg2));
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    api.com.google.android.material.slider.BaseSlider.access$600(oA2);
                    oA2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    ((api.android.view.View) oA2).postInvalidate();
                    ((api.androidx.customview.widget.ExploreByTouchHelper) self).invalidateVirtualView(arg1);
                    return i2;
                case 18:
                    return i1;
            }
        }
    }

    /** onPopulateNodeForVirtualView(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onPopulateNodeForVirtualView(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SET_PROGRESS;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(o0);
                    o0 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) o0).getValues();
                    o1 = ((api.java.util.List) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) o2).getValueFrom());
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) o3).getValueTo());
                    o4 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    i4 = ((api.android.view.View) o4).isEnabled();
                    if (i4 == 0) { block = 5; continue; }
                case 1:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i4 <= 0) { block = 3; continue; }
                case 2:
                    i4 = 8192;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(i4);
                case 3:
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i4 >= 0) { block = 5; continue; }
                case 4:
                    i4 = 4096;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(i4);
                case 5:
                    i4 = 1;
                    o2 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat.obtain(i4, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setRangeInfo(o2);
                    o2 = api.android.widget.SeekBar.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClassName(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o3 = ((api.android.view.View) o3).getContentDescription();
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o3 = ((api.android.view.View) o3).getContentDescription();
                    ((api.java.lang.StringBuilder) o2).append$3(o3);
                    o3 = ",";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                case 7:
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o1 = api.com.google.android.material.slider.BaseSlider.access$400(o3, Float.intBitsToFloat(i1));
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o3 = ((api.android.view.View) o3).getContext();
                    i5 = api.com.google.android.material.R$string.material_slider_value;
                    o3 = ((api.android.content.Context) o3).getString(i5);
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 <= i4) { block = 9; continue; }
                case 8:
                    o3 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).startOrEndDescription(arg1);
                case 9:
                    o0 = api.java.util.Locale.US;
                    o4 = "%s, %s";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o1};
                    o0 = api.java.lang.String.format(o0, o4, o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setContentDescription(o0);
                    o0 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).slider;
                    o1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).virtualViewBounds;
                    ((api.com.google.android.material.slider.BaseSlider) o0).updateBoundsForVirtualViewId(arg1, o1);
                    oA1 = ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) self).virtualViewBounds;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setBoundsInParent(oA1);
                    return;
            }
        }
    }
}
