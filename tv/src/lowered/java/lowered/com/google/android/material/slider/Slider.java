package lowered.com.google.android.material.slider;

/** com.google.android.material.slider.Slider */
public final class Slider {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.slider.Slider) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.sliderStyle;
        ((api.com.google.android.material.slider.Slider) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.slider.BaseSlider) self).$init(arg1, arg2, arg3);
                    arg3 = 0x1010024;
                    oA3 = new int[] {arg3};
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, oA3);
                    iA2 = 0;
                    arg2 = null;
                    arg3 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(iA2, Float.intBitsToFloat(arg3)));
                    ((api.com.google.android.material.slider.Slider) self).setValue(Float.intBitsToFloat(iA2));
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** addOnChangeListener(Lcom/google/android/material/slider/BaseOnChangeListener;)V */
    public static void addOnChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$addOnChangeListener(arg1);
        return;
    }

    /** addOnSliderTouchListener(Lcom/google/android/material/slider/BaseOnSliderTouchListener;)V */
    public static void addOnSliderTouchListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$addOnSliderTouchListener(arg1);
        return;
    }

    /** clearOnChangeListeners()V */
    public static void clearOnChangeListeners(Object self) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$clearOnChangeListeners();
        return;
    }

    /** clearOnSliderTouchListeners()V */
    public static void clearOnSliderTouchListeners(Object self) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$clearOnSliderTouchListeners();
        return;
    }

    /** dispatchHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchHoverEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$dispatchHoverEvent(arg1);
        return iA1;
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$dispatchKeyEvent(arg1);
        return iA1;
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getAccessibilityClassName();
        return o0;
    }

    /** getActiveThumbIndex()I */
    public static int getActiveThumbIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getActiveThumbIndex();
        return i0;
    }

    /** getFocusedThumbIndex()I */
    public static int getFocusedThumbIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getFocusedThumbIndex();
        return i0;
    }

    /** getHaloRadius()I */
    public static int getHaloRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getHaloRadius();
        return i0;
    }

    /** getHaloTintList()Landroid/content/res/ColorStateList; */
    public static Object getHaloTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getHaloTintList();
        return o0;
    }

    /** getLabelBehavior()I */
    public static int getLabelBehavior(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getLabelBehavior();
        return i0;
    }

    /** getStepSize()F */
    public static float getStepSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).$parent$getStepSize());
        return Float.intBitsToFloat(i0);
    }

    /** getThumbElevation()F */
    public static float getThumbElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).$parent$getThumbElevation());
        return Float.intBitsToFloat(i0);
    }

    /** getThumbRadius()I */
    public static int getThumbRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getThumbRadius();
        return i0;
    }

    /** getThumbStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getThumbStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getThumbStrokeColor();
        return o0;
    }

    /** getThumbStrokeWidth()F */
    public static float getThumbStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).$parent$getThumbStrokeWidth());
        return Float.intBitsToFloat(i0);
    }

    /** getThumbTintList()Landroid/content/res/ColorStateList; */
    public static Object getThumbTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getThumbTintList();
        return o0;
    }

    /** getTickActiveRadius()I */
    public static int getTickActiveRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTickActiveRadius();
        return i0;
    }

    /** getTickActiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickActiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTickActiveTintList();
        return o0;
    }

    /** getTickInactiveRadius()I */
    public static int getTickInactiveRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTickInactiveRadius();
        return i0;
    }

    /** getTickInactiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickInactiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTickInactiveTintList();
        return o0;
    }

    /** getTickTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTickTintList();
        return o0;
    }

    /** getTrackActiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackActiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackActiveTintList();
        return o0;
    }

    /** getTrackHeight()I */
    public static int getTrackHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackHeight();
        return i0;
    }

    /** getTrackInactiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackInactiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackInactiveTintList();
        return o0;
    }

    /** getTrackSidePadding()I */
    public static int getTrackSidePadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackSidePadding();
        return i0;
    }

    /** getTrackTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackTintList();
        return o0;
    }

    /** getTrackWidth()I */
    public static int getTrackWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getTrackWidth();
        return i0;
    }

    /** getValue()F */
    public static float getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).getValues();
        i1 = 0;
        o1 = null;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
        i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
        return Float.intBitsToFloat(i0);
    }

    /** getValueFrom()F */
    public static float getValueFrom(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).$parent$getValueFrom());
        return Float.intBitsToFloat(i0);
    }

    /** getValueTo()F */
    public static float getValueTo(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).$parent$getValueTo());
        return Float.intBitsToFloat(i0);
    }

    /** hasLabelFormatter()Z */
    public static int hasLabelFormatter(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$hasLabelFormatter();
        return i0;
    }

    /** isTickVisible()Z */
    public static int isTickVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$isTickVisible();
        return i0;
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$onKeyDown(arg1, arg2);
        return arg1;
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$onKeyUp(arg1, arg2);
        return arg1;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$onTouchEvent(arg1);
        return iA1;
    }

    /** pickActiveThumb()Z */
    public static int pickActiveThumb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.Slider) self).getActiveThumbIndex();
                    i1 = -1;
                    i2 = 1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).setActiveThumbIndex(i0);
                    return i2;
            }
        }
    }

    /** removeOnChangeListener(Lcom/google/android/material/slider/BaseOnChangeListener;)V */
    public static void removeOnChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$removeOnChangeListener(arg1);
        return;
    }

    /** removeOnSliderTouchListener(Lcom/google/android/material/slider/BaseOnSliderTouchListener;)V */
    public static void removeOnSliderTouchListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$removeOnSliderTouchListener(arg1);
        return;
    }

    /** setCustomThumbDrawable(I)V */
    public static void setCustomThumbDrawable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setCustomThumbDrawable(arg1);
        return;
    }

    /** setCustomThumbDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setCustomThumbDrawable$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setCustomThumbDrawable(arg1);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setEnabled(arg1);
        return;
    }

    /** setFocusedThumbIndex(I)V */
    public static void setFocusedThumbIndex(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setFocusedThumbIndex(arg1);
        return;
    }

    /** setHaloRadius(I)V */
    public static void setHaloRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setHaloRadius(arg1);
        return;
    }

    /** setHaloRadiusResource(I)V */
    public static void setHaloRadiusResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setHaloRadiusResource(arg1);
        return;
    }

    /** setHaloTintList(Landroid/content/res/ColorStateList;)V */
    public static void setHaloTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setHaloTintList(arg1);
        return;
    }

    /** setLabelBehavior(I)V */
    public static void setLabelBehavior(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setLabelBehavior(arg1);
        return;
    }

    /** setLabelFormatter(Lcom/google/android/material/slider/LabelFormatter;)V */
    public static void setLabelFormatter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setLabelFormatter(arg1);
        return;
    }

    /** setStepSize(F)V */
    public static void setStepSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setStepSize(Float.intBitsToFloat(bits1));
        return;
    }

    /** setThumbElevation(F)V */
    public static void setThumbElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbElevation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setThumbElevationResource(I)V */
    public static void setThumbElevationResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbElevationResource(arg1);
        return;
    }

    /** setThumbRadius(I)V */
    public static void setThumbRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbRadius(arg1);
        return;
    }

    /** setThumbRadiusResource(I)V */
    public static void setThumbRadiusResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbRadiusResource(arg1);
        return;
    }

    /** setThumbStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setThumbStrokeColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbStrokeColor(arg1);
        return;
    }

    /** setThumbStrokeColorResource(I)V */
    public static void setThumbStrokeColorResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbStrokeColorResource(arg1);
        return;
    }

    /** setThumbStrokeWidth(F)V */
    public static void setThumbStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbStrokeWidth(Float.intBitsToFloat(bits1));
        return;
    }

    /** setThumbStrokeWidthResource(I)V */
    public static void setThumbStrokeWidthResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbStrokeWidthResource(arg1);
        return;
    }

    /** setThumbTintList(Landroid/content/res/ColorStateList;)V */
    public static void setThumbTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setThumbTintList(arg1);
        return;
    }

    /** setTickActiveRadius(I)V */
    public static void setTickActiveRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickActiveRadius(arg1);
        return;
    }

    /** setTickActiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickActiveTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickActiveTintList(arg1);
        return;
    }

    /** setTickInactiveRadius(I)V */
    public static void setTickInactiveRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickInactiveRadius(arg1);
        return;
    }

    /** setTickInactiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickInactiveTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickInactiveTintList(arg1);
        return;
    }

    /** setTickTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickTintList(arg1);
        return;
    }

    /** setTickVisible(Z)V */
    public static void setTickVisible(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTickVisible(arg1);
        return;
    }

    /** setTrackActiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackActiveTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTrackActiveTintList(arg1);
        return;
    }

    /** setTrackHeight(I)V */
    public static void setTrackHeight(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTrackHeight(arg1);
        return;
    }

    /** setTrackInactiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackInactiveTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTrackInactiveTintList(arg1);
        return;
    }

    /** setTrackTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setTrackTintList(arg1);
        return;
    }

    /** setValue(F)V */
    public static void setValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
        oA1 = new api.java.lang.Float[] {(api.java.lang.Float) oA1};
        ((api.com.google.android.material.slider.BaseSlider) self).setValues(oA1);
        return;
    }

    /** setValueFrom(F)V */
    public static void setValueFrom(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setValueFrom(Float.intBitsToFloat(bits1));
        return;
    }

    /** setValueTo(F)V */
    public static void setValueTo(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setValueTo(Float.intBitsToFloat(bits1));
        return;
    }
}
