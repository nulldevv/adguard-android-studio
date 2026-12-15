package lowered.com.google.android.material.chip;

/** Chip.java (com.google.android.material.chip.Chip) */
public final class Chip {
    public static final String BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.Button";
    /** [I */
    public static int[] CHECKABLE_STATE_SET;
    public static final int CHIP_BODY_VIRTUAL_ID = 0;
    public static final int CLOSE_ICON_VIRTUAL_ID = 1;
    public static final int DEF_STYLE_RES = 0;
    /** Landroid/graphics/Rect; */
    public static Object EMPTY_BOUNDS;
    public static final String GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME = "android.view.View";
    public static final int MIN_TOUCH_TARGET_DP = 48;
    public static final String NAMESPACE_ANDROID = "http://schemas.android.com/apk/res/android";
    public static final String RADIO_BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.RadioButton";
    /** [I */
    public static int[] SELECTED_STATE;
    public static final String TAG = "Chip";
    /** Ljava/lang/CharSequence; */
    public Object accessibilityClassName;
    /** Lcom/google/android/material/chip/ChipDrawable; */
    public Object chipDrawable;
    public boolean closeIconFocused;
    public boolean closeIconHovered;
    public boolean closeIconPressed;
    public boolean deferredCheckedValue;
    public boolean ensureMinTouchTargetSize;
    /** Lcom/google/android/material/resources/TextAppearanceFontCallback; */
    public Object fontCallback;
    /** Landroid/graphics/drawable/InsetDrawable; */
    public Object insetBackgroundDrawable;
    public int lastLayoutDirection;
    public int minTouchTargetSize;
    /** Landroid/widget/CompoundButton$OnCheckedChangeListener; */
    public Object onCheckedChangeListener;
    /** Lcom/google/android/material/internal/MaterialCheckable$OnCheckedChangeListener; */
    public Object onCheckedChangeListenerInternal;
    /** Landroid/view/View$OnClickListener; */
    public Object onCloseIconClickListener;
    /** Landroid/graphics/Rect; */
    public Object rect;
    /** Landroid/graphics/RectF; */
    public Object rectF;
    /** Landroid/graphics/drawable/RippleDrawable; */
    public Object ripple;
    /** Lcom/google/android/material/chip/Chip$ChipTouchHelper; */
    public Object touchHelper;
    public boolean touchHelperEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Chip_Action;
        api.com.google.android.material.chip.Chip.DEF_STYLE_RES = i0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        api.com.google.android.material.chip.Chip.EMPTY_BOUNDS = o0;
        i0 = 0x10100a1;
        o0 = new int[] {i0};
        api.com.google.android.material.chip.Chip.SELECTED_STATE = o0;
        i0 = 0x101009f;
        o0 = new int[] {i0};
        api.com.google.android.material.chip.Chip.CHECKABLE_STATE_SET = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.chip.Chip) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.chipStyle;
        ((api.com.google.android.material.chip.Chip) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = api.com.google.android.material.chip.Chip.DEF_STYLE_RES;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i4);
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$init(arg1, arg2, arg3);
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                    ((api.com.google.android.material.chip.Chip) self).rect = arg1;
                    arg1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) arg1).$init();
                    ((api.com.google.android.material.chip.Chip) self).rectF = arg1;
                    arg1 = api.com.google.android.material.chip.Chip$1.$allocate();
                    ((api.com.google.android.material.chip.Chip$1) arg1).$init(self);
                    ((api.com.google.android.material.chip.Chip) self).fontCallback = arg1;
                    o0 = ((api.android.view.View) self).getContext();
                    ((api.com.google.android.material.chip.Chip) self).validateAttributes(arg2);
                    arg1 = api.com.google.android.material.chip.ChipDrawable.createFromAttributes(o0, arg2, arg3, i4);
                    ((api.com.google.android.material.chip.Chip) self).initMinTouchTarget(o0, arg2, arg3);
                    ((api.com.google.android.material.chip.Chip) self).setChipDrawable(arg1);
                    i1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(self));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setElevation(Float.intBitsToFloat(i1));
                    o2 = api.com.google.android.material.R$styleable.Chip;
                    i1 = 0;
                    o1 = null;
                    o5 = new int[i1];
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.Chip_shapeAppearance;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    arg2 = api.com.google.android.material.chip.Chip$ChipTouchHelper.$allocate();
                    ((api.com.google.android.material.chip.Chip$ChipTouchHelper) arg2).$init(self, self);
                    ((api.com.google.android.material.chip.Chip) self).touchHelper = arg2;
                    ((api.com.google.android.material.chip.Chip) self).updateAccessibilityDelegate();
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).initOutlineProvider();
                case 2:
                    iA2 = ((api.com.google.android.material.chip.Chip) self).deferredCheckedValue;
                    ((api.com.google.android.material.chip.Chip) self).setChecked(iA2);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) arg1).getText();
                    ((api.android.widget.TextView) self).setText(arg2);
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) arg1).getEllipsize();
                    ((api.com.google.android.material.chip.Chip) self).setEllipsize(arg1);
                    ((api.com.google.android.material.chip.Chip) self).updateTextPaintDrawState();
                    arg1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    iA1 = ((api.com.google.android.material.chip.ChipDrawable) arg1).shouldDrawText();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    ((api.com.google.android.material.chip.Chip) self).setLines(iA1);
                    ((api.android.widget.TextView) self).setHorizontallyScrolling(iA1);
                case 4:
                    iA1 = 0x800013;
                    ((api.com.google.android.material.chip.Chip) self).setGravity(iA1);
                    ((api.com.google.android.material.chip.Chip) self).updatePaddingInternal();
                    iA1 = ((api.com.google.android.material.chip.Chip) self).shouldEnsureMinTouchTargetSize();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize;
                    ((api.android.widget.TextView) self).setMinHeight(iA1);
                case 6:
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    ((api.com.google.android.material.chip.Chip) self).lastLayoutDirection = iA1;
                    arg1 = api.com.google.android.material.chip.a.$allocate();
                    ((api.com.google.android.material.chip.a) arg1).$init(self);
                    ((api.android.widget.CompoundButton) self).$parent$setOnCheckedChangeListener(arg1);
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/chip/Chip;Landroid/widget/CompoundButton;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.google.android.material.chip.Chip) arg1).lambda$new$0(arg2, arg3);
        return;
    }

    /** access$000(Lcom/google/android/material/chip/Chip;)Lcom/google/android/material/chip/ChipDrawable; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.Chip) arg1).chipDrawable;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/chip/Chip;)Z */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.chip.Chip) arg1).hasCloseIcon();
        return iA0;
    }

    /** access$200(Lcom/google/android/material/chip/Chip;)Landroid/graphics/RectF; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.Chip) arg1).getCloseIconTouchBounds();
        return arg1;
    }

    /** access$300(Lcom/google/android/material/chip/Chip;)Landroid/view/View$OnClickListener; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.Chip) arg1).onCloseIconClickListener;
        return arg1;
    }

    /** access$402(Lcom/google/android/material/chip/Chip;Z)Z */
    public static int access$402(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.chip.Chip) arg1).closeIconFocused = arg2;
        return arg2;
    }

    /** access$500(Lcom/google/android/material/chip/Chip;)Landroid/graphics/Rect; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.chip.Chip) arg1).getCloseIconTouchBoundsInt();
        return arg1;
    }

    /** access$600()Landroid/graphics/Rect; */
    public static Object access$600() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.chip.Chip.EMPTY_BOUNDS;
        return o0;
    }

    /** applyChipDrawable(Lcom/google/android/material/chip/ChipDrawable;)V */
    public static void applyChipDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) arg1).setDelegate(self);
        return;
    }

    /** createCloseIconDrawableState()[I */
    public static Object createCloseIconDrawableState(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isEnabled();
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconFocused;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + 1;
                case 2:
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconHovered;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconPressed;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i0 = i0 + 1;
                case 6:
                    i1 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                case 8:
                    o0 = new int[i0];
                    i1 = ((api.android.view.View) self).isEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = 0x101009e;
                    ((int[]) o0)[i2] = i1;
                    i2 = 1;
                case 10:
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconFocused;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    i1 = 0x101009c;
                    ((int[]) o0)[i2] = i1;
                    i2 = i2 + 1;
                case 12:
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconHovered;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = 0x1010367;
                    ((int[]) o0)[i2] = i1;
                    i2 = i2 + 1;
                case 14:
                    i1 = ((api.com.google.android.material.chip.Chip) self).closeIconPressed;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    i1 = 0x10100a7;
                    ((int[]) o0)[i2] = i1;
                    i2 = i2 + 1;
                case 16:
                    i1 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i1 = 0x10100a1;
                    ((int[]) o0)[i2] = i1;
                case 18:
                    return o0;
            }
        }
    }

    /** ensureChipDrawableHasCallback()V */
    public static void ensureChipDrawableHasCallback(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).getBackgroundDrawable();
                    o1 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getCallback();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    o1 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 3:
                    return;
            }
        }
    }

    /** getCloseIconTouchBounds()Landroid/graphics/RectF; */
    public static Object getCloseIconTouchBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).rectF;
                    ((api.android.graphics.RectF) o0).setEmpty();
                    i0 = ((api.com.google.android.material.chip.Chip) self).hasCloseIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).onCloseIconClickListener;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    o1 = ((api.com.google.android.material.chip.Chip) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconTouchBounds(o1);
                case 3:
                    o0 = ((api.com.google.android.material.chip.Chip) self).rectF;
                    return o0;
            }
        }
    }

    /** getCloseIconTouchBoundsInt()Landroid/graphics/Rect; */
    public static Object getCloseIconTouchBoundsInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.chip.Chip) self).getCloseIconTouchBounds();
        o1 = ((api.com.google.android.material.chip.Chip) self).rect;
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
        i2 = (int) Float.intBitsToFloat(i2);
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
        i3 = (int) Float.intBitsToFloat(i3);
        i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
        i4 = (int) Float.intBitsToFloat(i4);
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
        i0 = (int) Float.intBitsToFloat(i0);
        ((api.android.graphics.Rect) o1).set(i2, i3, i4, i0);
        o0 = ((api.com.google.android.material.chip.Chip) self).rect;
        return o0;
    }

    /** getTextAppearance()Lcom/google/android/material/resources/TextAppearance; */
    public static Object getTextAppearance(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getTextAppearance();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** hasCloseIcon()Z */
    public static int hasCloseIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIcon();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** initMinTouchTarget(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initMinTouchTarget(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i6 = 0, iA2 = 0;
        long lA2 = 0L;
        o2 = api.com.google.android.material.R$styleable.Chip;
        i4 = api.com.google.android.material.chip.Chip.DEF_STYLE_RES;
        i6 = 0;
        o6 = null;
        o5 = new int[i6];
        o0 = arg1;
        o1 = arg2;
        i3 = arg3;
        arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        iA2 = api.com.google.android.material.R$styleable.Chip_ensureMinTouchTargetSize;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, i6);
        ((api.com.google.android.material.chip.Chip) self).ensureMinTouchTargetSize = iA2;
        arg2 = ((api.android.view.View) self).getContext();
        arg3 = 48;
        iA2 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(arg2, arg3));
        lA2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
        lA2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(lA2)));
        iA2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA2));
        arg3 = api.com.google.android.material.R$styleable.Chip_chipMinTouchTargetSize;
        iA2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(arg3, Float.intBitsToFloat(iA2)));
        lA2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
        lA2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(lA2)));
        iA2 = (int) Double.longBitsToDouble(lA2);
        ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** initOutlineProvider()V */
    public static void initOutlineProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.chip.Chip$2.$allocate();
        ((api.com.google.android.material.chip.Chip$2) o0).$init(self);
        ((api.android.view.View) self).setOutlineProvider(o0);
        return;
    }

    /** insetChipBackgroundDrawable(IIII)V */
    public static void insetChipBackgroundDrawable(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.android.graphics.drawable.InsetDrawable.$allocate();
        o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        o0 = o6;
        i2 = arg1;
        i3 = arg2;
        i4 = arg3;
        i5 = arg4;
        ((api.android.graphics.drawable.InsetDrawable) o0).$init(o1, i2, i3, i4, i5);
        ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable = o6;
        return;
    }

    /** lambda$new$0(Landroid/widget/CompoundButton;Z)V */
    public static void lambda$new$0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).onCheckedChangeListenerInternal;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.MaterialCheckable$OnCheckedChangeListener) o0).onCheckedChanged(self, arg2);
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).onCheckedChangeListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.widget.CompoundButton$OnCheckedChangeListener) o0).onCheckedChanged(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** removeBackgroundInset()V */
    public static void removeBackgroundInset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.TextView) self).setMinWidth(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.Chip) self).getChipMinHeight());
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.android.widget.TextView) self).setMinHeight(i0);
                    ((api.com.google.android.material.chip.Chip) self).updateBackgroundDrawable();
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconHovered(Z)V */
    public static void setCloseIconHovered(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).closeIconHovered;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).closeIconHovered = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconPressed(Z)V */
    public static void setCloseIconPressed(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).closeIconPressed;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).closeIconPressed = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                case 2:
                    return;
            }
        }
    }

    /** unapplyChipDrawable(Lcom/google/android/material/chip/ChipDrawable;)V */
    public static void unapplyChipDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.chip.ChipDrawable) arg1).setDelegate(o0);
                case 2:
                    return;
            }
        }
    }

    /** updateAccessibilityDelegate()V */
    public static void updateAccessibilityDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).hasCloseIcon();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.Chip) self).isCloseIconVisible();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).onCloseIconClickListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, o0);
                    i0 = 1;
                    ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled = i0;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled = i0;
                case 5:
                    return;
            }
        }
    }

    /** updateBackgroundDrawable()V */
    public static void updateBackgroundDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).updateFrameworkRippleBackground();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i1 = 1;
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setUseCompatRipple(i1);
                    o0 = ((api.com.google.android.material.chip.Chip) self).getBackgroundDrawable();
                    api.androidx.core.view.ViewCompat.setBackground(self, o0);
                    ((api.com.google.android.material.chip.Chip) self).updatePaddingInternal();
                    ((api.com.google.android.material.chip.Chip) self).ensureChipDrawableHasCallback();
                case 3:
                    return;
            }
        }
    }

    /** updateFrameworkRippleBackground()V */
    public static void updateFrameworkRippleBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        o0 = api.android.graphics.drawable.RippleDrawable.$allocate();
        o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        o1 = ((api.com.google.android.material.chip.ChipDrawable) o1).getRippleColor();
        o1 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(o1);
        o2 = ((api.com.google.android.material.chip.Chip) self).getBackgroundDrawable();
        i3 = 0;
        o3 = null;
        ((api.android.graphics.drawable.RippleDrawable) o0).$init(o1, o2, o3);
        ((api.com.google.android.material.chip.Chip) self).ripple = o0;
        o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.chip.ChipDrawable) o0).setUseCompatRipple(i1);
        o0 = ((api.com.google.android.material.chip.Chip) self).ripple;
        api.androidx.core.view.ViewCompat.setBackground(self, o0);
        ((api.com.google.android.material.chip.Chip) self).updatePaddingInternal();
        return;
    }

    /** updatePaddingInternal()V */
    public static void updatePaddingInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.TextView) self).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipEndPadding());
                    o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o1).getTextEndPadding());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o1).calculateCloseIconWidth());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o1).getChipStartPadding());
                    o2 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o2).getTextStartPadding());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o2).calculateChipIconWidth());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    o2 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    o3 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    ((api.android.graphics.drawable.InsetDrawable) o3).getPadding(o2);
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i1 = i1 + i3;
                    i2 = ((api.android.graphics.Rect) o2).right;
                    i0 = i0 + i2;
                case 5:
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    api.androidx.core.view.ViewCompat.setPaddingRelative(self, i1, i2, i0, i3);
                case 6:
                    return;
            }
        }
    }

    /** updateTextPaintDrawState()V */
    public static void updateTextPaintDrawState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.TextView) self).getPaint();
                    o1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getState();
                    ((api.android.text.TextPaint) o0).drawableState = o1;
                case 2:
                    o1 = ((api.com.google.android.material.chip.Chip) self).getTextAppearance();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.view.View) self).getContext();
                    o3 = ((api.com.google.android.material.chip.Chip) self).fontCallback;
                    ((api.com.google.android.material.resources.TextAppearance) o1).updateDrawState(o2, o0, o3);
                case 4:
                    return;
            }
        }
    }

    /** validateAttributes(Landroid/util/AttributeSet;)V */
    public static void validateAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "background";
                    o1 = "http://schemas.android.com/apk/res/android";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    o2 = "Chip";
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "Do not set the background; Chip manages its own background drawable.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, o0);
                case 4:
                    o0 = "drawableLeft";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    if (o0 != null) { block = 19; continue; }
                case 5:
                    o0 = "drawableStart";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    if (o0 != null) { block = 18; continue; }
                case 6:
                    o0 = "drawableEnd";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    o3 = "Please set end drawable using R.attr#closeIcon.";
                    if (o0 != null) { block = 17; continue; }
                case 7:
                    o0 = "drawableRight";
                    o0 = ((api.android.util.AttributeSet) arg1).getAttributeValue(o1, o0);
                    if (o0 != null) { block = 16; continue; }
                case 8:
                    o0 = "singleLine";
                    i3 = 1;
                    i0 = ((api.android.util.AttributeSet) arg1).getAttributeBooleanValue(o1, o0, i3);
                    if (i0 == 0) { block = 15; continue; }
                case 9:
                    o0 = "lines";
                    i0 = ((api.android.util.AttributeSet) arg1).getAttributeIntValue(o1, o0, i3);
                    if (i0 != i3) { block = 15; continue; }
                case 10:
                    o0 = "minLines";
                    i0 = ((api.android.util.AttributeSet) arg1).getAttributeIntValue(o1, o0, i3);
                    if (i0 != i3) { block = 15; continue; }
                case 11:
                    o0 = "maxLines";
                    i0 = ((api.android.util.AttributeSet) arg1).getAttributeIntValue(o1, o0, i3);
                    if (i0 != i3) { block = 15; continue; }
                case 12:
                    o0 = "gravity";
                    i3 = 0x800013;
                    iA1 = ((api.android.util.AttributeSet) arg1).getAttributeIntValue(o1, o0, i3);
                    if (iA1 == i3) { block = 14; continue; }
                case 13:
                    arg1 = "Chip text must be vertically center and start aligned";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o2, arg1);
                case 14:
                    return;
                case 15:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Chip does not support multi-line text";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o3);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o3);
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 19:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Please set left drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** dispatchHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchHoverEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$dispatchHoverEvent(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).dispatchHoverEvent(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).$parent$dispatchHoverEvent(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$dispatchKeyEvent(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).dispatchKeyEvent(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).getKeyboardFocusedVirtualViewId();
                    i1 = -2147483648;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = ((api.android.view.View) self).$parent$dispatchKeyEvent(arg1);
                    return iA1;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$drawableStateChanged();
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isCloseIconStateful();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    o1 = ((api.com.google.android.material.chip.Chip) self).createCloseIconDrawableState();
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconState(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).invalidate();
                case 4:
                    return;
            }
        }
    }

    /** ensureAccessibleTouchTarget(I)Z */
    public static int ensureAccessibleTouchTarget(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize = arg1;
                    i0 = ((api.com.google.android.material.chip.Chip) self).shouldEnsureMinTouchTargetSize();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).removeBackgroundInset();
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.chip.Chip) self).updateBackgroundDrawable();
                case 4:
                    return i1;
                case 5:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getIntrinsicHeight();
                    i0 = arg1 - i0;
                    i0 = api.java.lang.Math.max(i1, i0);
                    o2 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i2 = ((api.com.google.android.material.chip.ChipDrawable) o2).getIntrinsicWidth();
                    i2 = arg1 - i2;
                    i2 = api.java.lang.Math.max(i1, i2);
                    if (i2 > 0) { block = 11; continue; }
                case 6:
                    if (i0 > 0) { block = 11; continue; }
                case 7:
                    oA1 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.chip.Chip) self).removeBackgroundInset();
                    block = 10; continue;
                case 9:
                    ((api.com.google.android.material.chip.Chip) self).updateBackgroundDrawable();
                case 10:
                    return i1;
                case 11:
                    if (i2 <= 0) { block = 13; continue; }
                case 12:
                    i2 = i2 / 2;
                    block = 14; continue;
                case 13:
                    i2 = i1;
                case 14:
                    if (i0 <= 0) { block = 16; continue; }
                case 15:
                    i1 = i0 / 2;
                case 16:
                    o0 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    i3 = 1;
                    if (o0 == null) { block = 22; continue; }
                case 17:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o4 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    ((api.android.graphics.drawable.InsetDrawable) o4).getPadding(o0);
                    i4 = ((api.android.graphics.Rect) o0).top;
                    if (i4 != i1) { block = 22; continue; }
                case 18:
                    i4 = ((api.android.graphics.Rect) o0).bottom;
                    if (i4 != i1) { block = 22; continue; }
                case 19:
                    i4 = ((api.android.graphics.Rect) o0).left;
                    if (i4 != i2) { block = 22; continue; }
                case 20:
                    i0 = ((api.android.graphics.Rect) o0).right;
                    if (i0 != i2) { block = 22; continue; }
                case 21:
                    ((api.com.google.android.material.chip.Chip) self).updateBackgroundDrawable();
                    return i3;
                case 22:
                    i0 = ((api.android.widget.TextView) self).getMinHeight();
                    if (i0 == arg1) { block = 24; continue; }
                case 23:
                    ((api.android.widget.TextView) self).setMinHeight(arg1);
                case 24:
                    i0 = ((api.android.widget.TextView) self).getMinWidth();
                    if (i0 == arg1) { block = 26; continue; }
                case 25:
                    ((api.android.widget.TextView) self).setMinWidth(arg1);
                case 26:
                    ((api.com.google.android.material.chip.Chip) self).insetChipBackgroundDrawable(i2, i1, i2, i1);
                    ((api.com.google.android.material.chip.Chip) self).updateBackgroundDrawable();
                    return i3;
            }
        }
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).accessibilityClassName;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).accessibilityClassName;
                    return o0;
                case 2:
                    i0 = ((api.com.google.android.material.chip.Chip) self).isCheckable();
                    o1 = "android.widget.Button";
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getParent();
                    i2 = (o0 instanceof api.com.google.android.material.chip.ChipGroup ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.chip.ChipGroup.class);
                    i0 = ((api.com.google.android.material.chip.ChipGroup) o0).isSingleSelection();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "android.widget.RadioButton";
                    return o0;
                case 6:
                    return o1;
                case 7:
                    i0 = ((api.android.view.View) self).isClickable();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    o0 = "android.view.View";
                    return o0;
            }
        }
    }

    /** getBackgroundDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getBackgroundDrawable(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).insetBackgroundDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                case 2:
                    return o0;
            }
        }
    }

    /** getCheckedIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCheckedIcon();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getCheckedIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCheckedIconTint(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCheckedIconTint();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipBackgroundColor()Landroid/content/res/ColorStateList; */
    public static Object getChipBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getChipBackgroundColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipCornerRadius()F */
    public static float getChipCornerRadius(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipCornerRadius());
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0)));
                case 2:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** getChipDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getChipDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        return o0;
    }

    /** getChipEndPadding()F */
    public static float getChipEndPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipEndPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getChipIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getChipIcon();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipIconSize()F */
    public static float getChipIconSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipIconSize());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipIconTint()Landroid/content/res/ColorStateList; */
    public static Object getChipIconTint(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getChipIconTint();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipMinHeight()F */
    public static float getChipMinHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipMinHeight());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipStartPadding()F */
    public static float getChipStartPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipStartPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getChipStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getChipStrokeColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipStrokeWidth()F */
    public static float getChipStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getChipStrokeWidth());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipText()Ljava/lang/CharSequence; */
    public static Object getChipText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.TextView) self).getText();
        return o0;
    }

    /** getCloseIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCloseIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIcon();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getCloseIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getCloseIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconContentDescription();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getCloseIconEndPadding()F */
    public static float getCloseIconEndPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconEndPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getCloseIconSize()F */
    public static float getCloseIconSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconSize());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getCloseIconStartPadding()F */
    public static float getCloseIconStartPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconStartPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getCloseIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCloseIconTint(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getCloseIconTint();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getEllipsize()Landroid/text/TextUtils$TruncateAt; */
    public static Object getEllipsize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getEllipsize();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getFocusedRect(Landroid/graphics/Rect;)V */
    public static void getFocusedRect(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).getKeyboardFocusedVirtualViewId();
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).getAccessibilityFocusedVirtualViewId();
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.chip.Chip) self).getCloseIconTouchBoundsInt();
                    ((api.android.graphics.Rect) arg1).set(o0);
                    block = 5; continue;
                case 4:
                    ((api.android.view.View) self).$parent$getFocusedRect(arg1);
                case 5:
                    return;
            }
        }
    }

    /** getHideMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getHideMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getHideMotionSpec();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getIconEndPadding()F */
    public static float getIconEndPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getIconEndPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getIconStartPadding()F */
    public static float getIconStartPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getIconStartPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getRippleColor();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
        return o0;
    }

    /** getShowMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShowMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) o0).getShowMotionSpec();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTextEndPadding()F */
    public static float getTextEndPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getTextEndPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getTextStartPadding()F */
    public static float getTextStartPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) o0).getTextStartPadding());
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isCheckable();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isCheckedIconEnabled()Z */
    public static int isCheckedIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.Chip) self).isCheckedIconVisible();
        return i0;
    }

    /** isCheckedIconVisible()Z */
    public static int isCheckedIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isCheckedIconVisible();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isChipIconEnabled()Z */
    public static int isChipIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.Chip) self).isChipIconVisible();
        return i0;
    }

    /** isChipIconVisible()Z */
    public static int isChipIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isChipIconVisible();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isCloseIconEnabled()Z */
    public static int isCloseIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.Chip) self).isCloseIconVisible();
        return i0;
    }

    /** isCloseIconVisible()Z */
    public static int isCloseIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isCloseIconVisible();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self, o0);
        return;
    }

    /** onChipDrawableSizeChange()V */
    public static void onChipDrawableSizeChange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize;
        ((api.com.google.android.material.chip.Chip) self).ensureAccessibleTouchTarget(i0);
        ((api.android.view.View) self).requestLayout();
        ((api.android.view.View) self).invalidateOutline();
        return;
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 2;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    i0 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.chip.Chip.SELECTED_STATE;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    i0 = ((api.com.google.android.material.chip.Chip) self).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.chip.Chip.CHECKABLE_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    return oA1;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(arg1, arg2, arg3);
                    i0 = ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) o0).onFocusChanged(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** onHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int onHoverEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 7;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 10;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.chip.Chip) self).setCloseIconHovered(i0);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.google.android.material.chip.Chip) self).getCloseIconTouchBounds();
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = ((api.android.graphics.RectF) o0).contains(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    ((api.com.google.android.material.chip.Chip) self).setCloseIconHovered(i0);
                case 5:
                    iA1 = ((api.android.view.View) self).$parent$onHoverEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    o0 = ((api.com.google.android.material.chip.Chip) self).getAccessibilityClassName();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
                    i0 = ((api.com.google.android.material.chip.Chip) self).isCheckable();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setCheckable(i0);
                    i0 = ((api.android.view.View) self).isClickable();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClickable(i0);
                    o0 = ((api.android.view.View) self).getParent();
                    i0 = (o0 instanceof api.com.google.android.material.chip.ChipGroup ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.chip.ChipGroup.class);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
                    i1 = ((api.com.google.android.material.chip.ChipGroup) o0).isSingleLine();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.chip.ChipGroup) o0).getIndexOfChip(self);
                case 3:
                    i4 = i1;
                    block = 5; continue;
                case 4:
                    i1 = -1;
                    block = 3; continue;
                case 5:
                    i2 = ((api.com.google.android.material.internal.FlowLayout) o0).getRowIndex(self);
                    i6 = 0;
                    o6 = null;
                    i7 = ((api.android.widget.CompoundButton) self).isChecked();
                    i3 = 1;
                    i5 = 1;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i2, i3, i4, i5, i6, i7);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionItemInfo(o0);
                case 6:
                    return;
            }
        }
    }

    /** onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon; */
    public static Object onResolvePointerIcon(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.com.google.android.material.chip.Chip) self).getCloseIconTouchBounds();
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = ((api.android.graphics.RectF) oA2).contains(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).isEnabled();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) self).getContext();
                    arg2 = 1002;
                    arg1 = api.android.view.PointerIcon.getSystemIcon(arg1, arg2);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onRtlPropertiesChanged(arg1);
                    i0 = ((api.com.google.android.material.chip.Chip) self).lastLayoutDirection;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).lastLayoutDirection = arg1;
                    ((api.com.google.android.material.chip.Chip) self).updatePaddingInternal();
                case 2:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    o1 = ((api.com.google.android.material.chip.Chip) self).getCloseIconTouchBounds();
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i1 = ((api.android.graphics.RectF) o1).contains(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    if (i0 == i2) { block = 8; continue; }
                case 2:
                    i4 = 2;
                    if (i0 == i4) { block = 5; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    i0 = ((api.com.google.android.material.chip.Chip) self).closeIconPressed;
                    if (i0 == 0) { block = 15; continue; }
                case 6:
                    if (i1 != 0) { block = 18; continue; }
                case 7:
                    ((api.com.google.android.material.chip.Chip) self).setCloseIconPressed(i3);
                    block = 18; continue;
                case 8:
                    i0 = ((api.com.google.android.material.chip.Chip) self).closeIconPressed;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.chip.Chip) self).performCloseIconClick();
                    i0 = i2;
                    block = 11; continue;
                case 10:
                    i0 = i3;
                case 11:
                    ((api.com.google.android.material.chip.Chip) self).setCloseIconPressed(i3);
                    if (i0 != 0) { block = 18; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.google.android.material.chip.Chip) self).setCloseIconPressed(i2);
                    block = 18; continue;
                case 15:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i2 = i3;
                case 18:
                    return i2;
            }
        }
    }

    /** performCloseIconClick()Z */
    public static int performCloseIconClick(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).playSoundEffect(i0);
                    o1 = ((api.com.google.android.material.chip.Chip) self).onCloseIconClickListener;
                    i2 = 1;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) o1).onClick(self);
                    i0 = i2;
                case 2:
                    i1 = ((api.com.google.android.material.chip.Chip) self).touchHelperEnabled;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.chip.Chip) self).touchHelper;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) o1).sendEventForVirtualView(i2, i2);
                case 4:
                    return i0;
            }
        }
    }

    /** setAccessibilityClassName(Ljava/lang/CharSequence;)V */
    public static void setAccessibilityClassName(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).accessibilityClassName = arg1;
        return;
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).getBackgroundDrawable();
                    if (arg1 == o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).ripple;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    arg1 = "Chip";
                    o0 = "Do not set the background; Chip manages its own background drawable.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, o0);
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) self).$parent$setBackground(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = "Chip";
        o0 = "Do not set the background color; Chip manages its own background drawable.";
        api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, o0);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).getBackgroundDrawable();
                    if (arg1 == o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.Chip) self).ripple;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    arg1 = "Chip";
                    o0 = "Do not set the background drawable; Chip manages its own background drawable.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, o0);
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$setBackgroundDrawable(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = "Chip";
        o0 = "Do not set the background resource; Chip manages its own background drawable.";
        api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, o0);
        return;
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = "Chip";
        o0 = "Do not set the background tint list; Chip manages its own background drawable.";
        api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, o0);
        return;
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = "Chip";
        o0 = "Do not set the background tint mode; Chip manages its own background drawable.";
        api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, o0);
        return;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckableResource(I)V */
    public static void setCheckableResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckableResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).deferredCheckedValue = arg1;
                    block = 4; continue;
                case 2:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.widget.CompoundButton) self).$parent$setChecked(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setCheckedIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCheckedIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIcon(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconEnabled(Z)V */
    public static void setCheckedIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setCheckedIconVisible(arg1);
        return;
    }

    /** setCheckedIconEnabledResource(I)V */
    public static void setCheckedIconEnabledResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setCheckedIconVisible$2(arg1);
        return;
    }

    /** setCheckedIconResource(I)V */
    public static void setCheckedIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIconResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCheckedIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIconTint(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconTintResource(I)V */
    public static void setCheckedIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIconTintResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconVisible(I)V */
    public static void setCheckedIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIconVisible(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconVisible(Z)V */
    public static void setCheckedIconVisible$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCheckedIconVisible$2(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipBackgroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setChipBackgroundColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipBackgroundColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipBackgroundColorResource(I)V */
    public static void setChipBackgroundColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipBackgroundColorResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipCornerRadius(F)V */
    public static void setChipCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipCornerRadius(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipCornerRadiusResource(I)V */
    public static void setChipCornerRadiusResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipCornerRadiusResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipDrawable(Lcom/google/android/material/chip/ChipDrawable;)V */
    public static void setChipDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.Chip) self).unapplyChipDrawable(o0);
                    ((api.com.google.android.material.chip.Chip) self).chipDrawable = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.chip.ChipDrawable) arg1).setShouldDrawText(i0);
                    arg1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    ((api.com.google.android.material.chip.Chip) self).applyChipDrawable(arg1);
                    iA1 = ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize;
                    ((api.com.google.android.material.chip.Chip) self).ensureAccessibleTouchTarget(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setChipEndPadding(F)V */
    public static void setChipEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipEndPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipEndPaddingResource(I)V */
    public static void setChipEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipEndPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setChipIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIcon(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconEnabled(Z)V */
    public static void setChipIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setChipIconVisible(arg1);
        return;
    }

    /** setChipIconEnabledResource(I)V */
    public static void setChipIconEnabledResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setChipIconVisible$2(arg1);
        return;
    }

    /** setChipIconResource(I)V */
    public static void setChipIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconSize(F)V */
    public static void setChipIconSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconSize(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipIconSizeResource(I)V */
    public static void setChipIconSizeResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconSizeResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setChipIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconTint(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconTintResource(I)V */
    public static void setChipIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconTintResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconVisible(I)V */
    public static void setChipIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconVisible(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipIconVisible(Z)V */
    public static void setChipIconVisible$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipIconVisible$2(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipMinHeight(F)V */
    public static void setChipMinHeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipMinHeight(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipMinHeightResource(I)V */
    public static void setChipMinHeightResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipMinHeightResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipStartPadding(F)V */
    public static void setChipStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStartPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipStartPaddingResource(I)V */
    public static void setChipStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStartPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setChipStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStrokeColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipStrokeColorResource(I)V */
    public static void setChipStrokeColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStrokeColorResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipStrokeWidth(F)V */
    public static void setChipStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStrokeWidth(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setChipStrokeWidthResource(I)V */
    public static void setChipStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setChipStrokeWidthResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipText(Ljava/lang/CharSequence;)V */
    public static void setChipText(Object self, Object arg1) throws Throwable {
        ((api.android.widget.TextView) self).setText(arg1);
        return;
    }

    /** setChipTextResource(I)V */
    public static void setChipTextResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        ((api.android.widget.TextView) self).setText(oA1);
        return;
    }

    /** setCloseIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCloseIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIcon(arg1);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateAccessibilityDelegate();
                    return;
            }
        }
    }

    /** setCloseIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setCloseIconContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconContentDescription(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconEnabled(Z)V */
    public static void setCloseIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setCloseIconVisible(arg1);
        return;
    }

    /** setCloseIconEnabledResource(I)V */
    public static void setCloseIconEnabledResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).setCloseIconVisible$2(arg1);
        return;
    }

    /** setCloseIconEndPadding(F)V */
    public static void setCloseIconEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconEndPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconEndPaddingResource(I)V */
    public static void setCloseIconEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconEndPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconResource(I)V */
    public static void setCloseIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconResource(arg1);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateAccessibilityDelegate();
                    return;
            }
        }
    }

    /** setCloseIconSize(F)V */
    public static void setCloseIconSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconSize(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconSizeResource(I)V */
    public static void setCloseIconSizeResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconSizeResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconStartPadding(F)V */
    public static void setCloseIconStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconStartPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconStartPaddingResource(I)V */
    public static void setCloseIconStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconStartPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCloseIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconTint(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconTintResource(I)V */
    public static void setCloseIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconTintResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconVisible(I)V */
    public static void setCloseIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.Chip) self).setCloseIconVisible(arg1);
        return;
    }

    /** setCloseIconVisible(Z)V */
    public static void setCloseIconVisible$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setCloseIconVisible(arg1);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateAccessibilityDelegate();
                    return;
            }
        }
    }

    /** setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawables(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$setCompoundDrawables(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set end drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesRelative(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatCheckBox) self).$parent$setCompoundDrawablesRelative(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set end drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V */
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesRelativeWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA2 = "Please set end drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA2 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesRelativeWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set end drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCompoundDrawablesWithIntrinsicBounds(IIII)V */
    public static void setCompoundDrawablesWithIntrinsicBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA2 = "Please set end drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA2 = "Please set start drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesWithIntrinsicBounds$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    return;
                case 3:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set right drawable using R.attr#closeIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Please set left drawable using R.attr#chipIcon.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setEllipsize(Landroid/text/TextUtils$TruncateAt;)V */
    public static void setEllipsize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.text.TextUtils$TruncateAt.MARQUEE;
                    if (arg1 == o0) { block = 6; continue; }
                case 3:
                    ((api.android.widget.TextView) self).$parent$setEllipsize(arg1);
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setEllipsize(arg1);
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Text within a chip are not allowed to scroll.";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setEnsureMinTouchTargetSize(Z)V */
    public static void setEnsureMinTouchTargetSize(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).ensureMinTouchTargetSize = arg1;
        arg1 = ((api.com.google.android.material.chip.Chip) self).minTouchTargetSize;
        ((api.com.google.android.material.chip.Chip) self).ensureAccessibleTouchTarget(arg1);
        return;
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x800013;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    oA1 = "Chip";
                    o0 = "Chip text must be vertically center and start aligned";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, o0);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) self).$parent$setGravity(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setHideMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setHideMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setHideMotionSpec(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHideMotionSpecResource(I)V */
    public static void setHideMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setHideMotionSpecResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setIconEndPadding(F)V */
    public static void setIconEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setIconEndPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setIconEndPaddingResource(I)V */
    public static void setIconEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setIconEndPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setIconStartPadding(F)V */
    public static void setIconStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setIconStartPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setIconStartPaddingResource(I)V */
    public static void setIconStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setIconStartPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setInternalOnCheckedChangeListener(Lcom/google/android/material/internal/MaterialCheckable$OnCheckedChangeListener;)V */
    public static void setInternalOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).onCheckedChangeListenerInternal = arg1;
        return;
    }

    /** setLayoutDirection(I)V */
    public static void setLayoutDirection(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) self).$parent$setLayoutDirection(arg1);
                    return;
            }
        }
    }

    /** setLines(I)V */
    public static void setLines(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setLines(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Chip does not support multi-line text";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setMaxLines(I)V */
    public static void setMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setMaxLines(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Chip does not support multi-line text";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setMaxWidth(arg1);
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setMaxWidth(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMinLines(I)V */
    public static void setMinLines(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setMinLines(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Chip does not support multi-line text";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V */
    public static void setOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).onCheckedChangeListener = arg1;
        return;
    }

    /** setOnCloseIconClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnCloseIconClickListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.Chip) self).onCloseIconClickListener = arg1;
        ((api.com.google.android.material.chip.Chip) self).updateAccessibilityDelegate();
        return;
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setRippleColor(arg1);
                case 2:
                    arg1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    iA1 = ((api.com.google.android.material.chip.ChipDrawable) arg1).getUseCompatRipple();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.chip.Chip) self).updateFrameworkRippleBackground();
                case 4:
                    return;
            }
        }
    }

    /** setRippleColorResource(I)V */
    public static void setRippleColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setRippleColorResource(arg1);
                    oA1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) oA1).getUseCompatRipple();
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateFrameworkRippleBackground();
                case 3:
                    return;
            }
        }
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
        return;
    }

    /** setShowMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShowMotionSpec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setShowMotionSpec(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setShowMotionSpecResource(I)V */
    public static void setShowMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setShowMotionSpecResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSingleLine(Z)V */
    public static void setSingleLine(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setSingleLine(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "Chip does not support multi-line text";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V */
    public static void setText(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = "";
                case 4:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) o0).shouldDrawText();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    o0 = arg1;
                case 7:
                    ((api.android.widget.TextView) self).$parent$setText(o0, arg2);
                    arg2 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.chip.ChipDrawable) arg2).setText(arg1);
                case 9:
                    return;
            }
        }
    }

    /** setTextAppearance(I)V */
    public static void setTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setTextAppearance(arg1);
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextAppearanceResource(arg1);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateTextPaintDrawState();
                    return;
            }
        }
    }

    /** setTextAppearance(Landroid/content/Context;I)V */
    public static void setTextAppearance$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setTextAppearance(arg1, arg2);
                    arg1 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) arg1).setTextAppearanceResource(arg2);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateTextPaintDrawState();
                    return;
            }
        }
    }

    /** setTextAppearance(Lcom/google/android/material/resources/TextAppearance;)V */
    public static void setTextAppearance$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextAppearance(arg1);
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateTextPaintDrawState();
                    return;
            }
        }
    }

    /** setTextAppearanceResource(I)V */
    public static void setTextAppearanceResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        ((api.com.google.android.material.chip.Chip) self).setTextAppearance(o0, arg1);
        return;
    }

    /** setTextEndPadding(F)V */
    public static void setTextEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextEndPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setTextEndPaddingResource(I)V */
    public static void setTextEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextEndPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTextSize(IF)V */
    public static void setTextSize(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setTextSize(arg1, Float.intBitsToFloat(bits2));
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    arg1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg1, Float.intBitsToFloat(bits2), o1));
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextSize(Float.intBitsToFloat(arg1));
                case 2:
                    ((api.com.google.android.material.chip.Chip) self).updateTextPaintDrawState();
                    return;
            }
        }
    }

    /** setTextStartPadding(F)V */
    public static void setTextStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextStartPadding(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setTextStartPaddingResource(I)V */
    public static void setTextStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.Chip) self).chipDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) o0).setTextStartPaddingResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** shouldEnsureMinTouchTargetSize()Z */
    public static int shouldEnsureMinTouchTargetSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.Chip) self).ensureMinTouchTargetSize;
        return i0;
    }
}
