package lowered.com.google.android.material.slider;

/** RangeSlider.java (com.google.android.material.slider.RangeSlider) */
public final class RangeSlider {
    public float minSeparation;
    public int separationUnit;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.slider.RangeSlider) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.sliderStyle;
        ((api.com.google.android.material.slider.RangeSlider) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA3 = null;
        int i3 = 0, i4 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.slider.BaseSlider) self).$init(arg1, arg2, arg3);
                    o2 = api.com.google.android.material.R$styleable.RangeSlider;
                    i4 = api.com.google.android.material.slider.BaseSlider.DEF_STYLE_RES;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    iA2 = api.com.google.android.material.R$styleable.RangeSlider_values;
                    iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = api.com.google.android.material.R$styleable.RangeSlider_values;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA2, i6);
                    oA3 = ((api.android.content.res.TypedArray) arg1).getResources();
                    arg2 = ((api.android.content.res.Resources) oA3).obtainTypedArray(iA2);
                    arg2 = api.com.google.android.material.slider.RangeSlider.convertToFloat(arg2);
                    ((api.com.google.android.material.slider.RangeSlider) self).setValues(arg2);
                case 2:
                    iA2 = api.com.google.android.material.R$styleable.RangeSlider_minSeparation;
                    arg3 = 0;
                    oA3 = null;
                    iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(iA2, Float.intBitsToFloat(arg3)));
                    ((api.com.google.android.material.slider.RangeSlider) self).minSeparation = Float.intBitsToFloat(iA2);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** convertToFloat(Landroid/content/res/TypedArray;)Ljava/util/List; */
    public static Object convertToFloat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.android.content.res.TypedArray) arg1).length();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = -1082130432;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i1, Float.intBitsToFloat(i2)));
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    ((api.java.util.List) o0).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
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

    /** getMinSeparation()F */
    public static float getMinSeparation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.RangeSlider) self).minSeparation);
        return Float.intBitsToFloat(i0);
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

    /** getValues()Ljava/util/List; */
    public static Object getValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$getValues();
        return o0;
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

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.slider.RangeSlider$RangeSliderState.class);
        o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$onRestoreInstanceState(o0);
        i0 = Float.floatToRawIntBits(api.com.google.android.material.slider.RangeSlider$RangeSliderState.access$000(arg1));
        ((api.com.google.android.material.slider.RangeSlider) self).minSeparation = Float.intBitsToFloat(i0);
        iA1 = api.com.google.android.material.slider.RangeSlider$RangeSliderState.access$100(arg1);
        ((api.com.google.android.material.slider.RangeSlider) self).separationUnit = iA1;
        ((api.com.google.android.material.slider.BaseSlider) self).setSeparationUnit(iA1);
        return;
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.slider.RangeSlider$RangeSliderState.$allocate();
        ((api.com.google.android.material.slider.RangeSlider$RangeSliderState) o1).$init(o0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.RangeSlider) self).minSeparation);
        api.com.google.android.material.slider.RangeSlider$RangeSliderState.access$002(o1, Float.intBitsToFloat(i0));
        i0 = ((api.com.google.android.material.slider.RangeSlider) self).separationUnit;
        api.com.google.android.material.slider.RangeSlider$RangeSliderState.access$102(o1, i0);
        return o1;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.slider.BaseSlider) self).$parent$onTouchEvent(arg1);
        return iA1;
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

    /** setCustomThumbDrawablesForValues([I)V */
    public static void setCustomThumbDrawablesForValues(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setCustomThumbDrawablesForValues(arg1);
        return;
    }

    /** setCustomThumbDrawablesForValues([Landroid/graphics/drawable/Drawable;)V */
    public static void setCustomThumbDrawablesForValues$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setCustomThumbDrawablesForValues$2(arg1);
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

    /** setMinSeparation(F)V */
    public static void setMinSeparation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.com.google.android.material.slider.RangeSlider) self).minSeparation = Float.intBitsToFloat(bits1);
        bits1 = 0;
        oA1 = null;
        ((api.com.google.android.material.slider.RangeSlider) self).separationUnit = bits1;
        ((api.com.google.android.material.slider.BaseSlider) self).setSeparationUnit(bits1);
        return;
    }

    /** setMinSeparationValue(F)V */
    public static void setMinSeparationValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.RangeSlider) self).minSeparation = Float.intBitsToFloat(bits1);
        bits1 = 1;
        ((api.com.google.android.material.slider.RangeSlider) self).separationUnit = bits1;
        ((api.com.google.android.material.slider.BaseSlider) self).setSeparationUnit(bits1);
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

    /** setValues(Ljava/util/List;)V */
    public static void setValues(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setValues(arg1);
        return;
    }

    /** setValues([Ljava/lang/Float;)V */
    public static void setValues$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).$parent$setValues$2(arg1);
        return;
    }
}
