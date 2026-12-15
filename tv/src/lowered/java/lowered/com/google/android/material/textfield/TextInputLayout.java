package lowered.com.google.android.material.textfield;

/** TextInputLayout.java (com.google.android.material.textfield.TextInputLayout) */
public final class TextInputLayout {
    public static final int BOX_BACKGROUND_FILLED = 1;
    public static final int BOX_BACKGROUND_NONE = 0;
    public static final int BOX_BACKGROUND_OUTLINE = 2;
    public static final int DEFAULT_PLACEHOLDER_FADE_DURATION = 87;
    public static final int DEF_STYLE_RES = 0;
    /** [[I */
    public static int[][] EDIT_TEXT_BACKGROUND_RIPPLE_STATE;
    public static final int END_ICON_CLEAR_TEXT = 2;
    public static final int END_ICON_CUSTOM = -1;
    public static final int END_ICON_DROPDOWN_MENU = 3;
    public static final int END_ICON_NONE = 0;
    public static final int END_ICON_PASSWORD_TOGGLE = 1;
    public static final int INVALID_MAX_LENGTH = -1;
    public static final int LABEL_SCALE_ANIMATION_DURATION = 167;
    public static final String LOG_TAG = "TextInputLayout";
    public static final int NO_WIDTH = -1;
    public static final int PLACEHOLDER_START_DELAY = 67;
    /** Landroid/animation/ValueAnimator; */
    public Object animator;
    public boolean areCornerRadiiRtl;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object boxBackground;
    public boolean boxBackgroundApplied;
    public int boxBackgroundColor;
    public int boxBackgroundMode;
    public int boxCollapsedPaddingTopPx;
    public int boxLabelCutoutPaddingPx;
    public int boxStrokeColor;
    public int boxStrokeWidthDefaultPx;
    public int boxStrokeWidthFocusedPx;
    public int boxStrokeWidthPx;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object boxUnderlineDefault;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object boxUnderlineFocused;
    /** Lcom/google/android/material/internal/CollapsingTextHelper; */
    public Object collapsingTextHelper;
    public boolean counterEnabled;
    public int counterMaxLength;
    public int counterOverflowTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object counterOverflowTextColor;
    public boolean counterOverflowed;
    public int counterTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object counterTextColor;
    /** Landroid/widget/TextView; */
    public Object counterView;
    public int defaultFilledBackgroundColor;
    /** Landroid/content/res/ColorStateList; */
    public Object defaultHintTextColor;
    public int defaultStrokeColor;
    public int disabledColor;
    public int disabledFilledBackgroundColor;
    /** Landroid/widget/EditText; */
    public Object editText;
    /** Ljava/util/LinkedHashSet; */
    public Object editTextAttachedListeners;
    /** Landroid/graphics/drawable/Drawable; */
    public Object endDummyDrawable;
    public int endDummyDrawableWidth;
    /** Lcom/google/android/material/textfield/EndCompoundLayout; */
    public Object endLayout;
    public boolean expandedHintEnabled;
    /** Landroid/graphics/drawable/StateListDrawable; */
    public Object filledDropDownMenuBackground;
    public int focusedFilledBackgroundColor;
    public int focusedStrokeColor;
    /** Landroid/content/res/ColorStateList; */
    public Object focusedTextColor;
    /** Ljava/lang/CharSequence; */
    public Object hint;
    public boolean hintAnimationEnabled;
    public boolean hintEnabled;
    public boolean hintExpanded;
    public int hoveredFilledBackgroundColor;
    public int hoveredStrokeColor;
    public boolean inDrawableStateChanged;
    /** Lcom/google/android/material/textfield/IndicatorViewController; */
    public Object indicatorViewController;
    /** Landroid/widget/FrameLayout; */
    public Object inputFrame;
    public boolean isProvidingHint;
    /** Lcom/google/android/material/textfield/TextInputLayout$LengthCounter; */
    public Object lengthCounter;
    public int maxEms;
    public int maxWidth;
    public int minEms;
    public int minWidth;
    /** Landroid/graphics/drawable/Drawable; */
    public Object originalEditTextEndDrawable;
    /** Ljava/lang/CharSequence; */
    public Object originalHint;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object outlinedDropDownMenuBackground;
    public boolean placeholderEnabled;
    /** Landroidx/transition/Fade; */
    public Object placeholderFadeIn;
    /** Landroidx/transition/Fade; */
    public Object placeholderFadeOut;
    /** Ljava/lang/CharSequence; */
    public Object placeholderText;
    public int placeholderTextAppearance;
    /** Landroid/content/res/ColorStateList; */
    public Object placeholderTextColor;
    /** Landroid/widget/TextView; */
    public Object placeholderTextView;
    public boolean restoringSavedState;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;
    /** Landroid/graphics/drawable/Drawable; */
    public Object startDummyDrawable;
    public int startDummyDrawableWidth;
    /** Lcom/google/android/material/textfield/StartCompoundLayout; */
    public Object startLayout;
    /** Landroid/content/res/ColorStateList; */
    public Object strokeErrorColor;
    /** Landroid/graphics/Rect; */
    public Object tmpBoundsRect;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;
    /** Landroid/graphics/RectF; */
    public Object tmpRectF;
    /** Landroid/graphics/Typeface; */
    public Object typeface;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.R$style.Widget_Design_TextInputLayout;
        api.com.google.android.material.textfield.TextInputLayout.DEF_STYLE_RES = i0;
        i0 = 0x10100a7;
        o0 = new int[] {i0};
        i1 = 0;
        o1 = null;
        o1 = new int[i1];
        o0 = new int[][] {(int[]) o0, (int[]) o1};
        api.com.google.android.material.textfield.TextInputLayout.EDIT_TEXT_BACKGROUND_RIPPLE_STATE = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.TextInputLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.textInputStyle;
        ((api.com.google.android.material.textfield.TextInputLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = arg2;
                    i8 = arg3;
                    i9 = api.com.google.android.material.textfield.TextInputLayout.DEF_STYLE_RES;
                    o1 = arg1;
                    o1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(o1, o7, i8, i9);
                    ((api.android.widget.LinearLayout) o0).$init(o1, o7, i8);
                    i10 = -1;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).minEms = i10;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).maxEms = i10;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).minWidth = i10;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).maxWidth = i10;
                    o1 = api.com.google.android.material.textfield.IndicatorViewController.$allocate();
                    ((api.com.google.android.material.textfield.IndicatorViewController) o1).$init(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).indicatorViewController = o1;
                    o1 = api.com.google.android.material.textfield.o.$allocate();
                    ((api.com.google.android.material.textfield.o) o1).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).lengthCounter = o1;
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).tmpRect = o1;
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).tmpBoundsRect = o1;
                    o1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o1).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).tmpRectF = o1;
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).editTextAttachedListeners = o1;
                    o1 = api.com.google.android.material.internal.CollapsingTextHelper.$allocate();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).$init(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).collapsingTextHelper = o1;
                    o11 = ((api.android.view.View) self).getContext();
                    i12 = 1;
                    ((api.android.widget.LinearLayout) o0).setOrientation(i12);
                    i13 = 0;
                    o13 = null;
                    ((api.android.view.View) o0).setWillNotDraw(i13);
                    ((api.android.view.ViewGroup) o0).setAddStatesFromChildren(i12);
                    o14 = api.android.widget.FrameLayout.$allocate();
                    ((api.android.widget.FrameLayout) o14).$init(o11);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).inputFrame = o14;
                    ((api.android.view.ViewGroup) o14).setAddStatesFromChildren(i12);
                    o2 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setTextSizeInterpolator(o2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setPositionInterpolator(o2);
                    i2 = 0x800033;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setCollapsedTextGravity(i2);
                    o3 = api.com.google.android.material.R$styleable.TextInputLayout;
                    i1 = api.com.google.android.material.R$styleable.TextInputLayout_counterTextAppearance;
                    i2 = api.com.google.android.material.R$styleable.TextInputLayout_counterOverflowTextAppearance;
                    i4 = api.com.google.android.material.R$styleable.TextInputLayout_errorTextAppearance;
                    i5 = api.com.google.android.material.R$styleable.TextInputLayout_helperTextTextAppearance;
                    i6 = api.com.google.android.material.R$styleable.TextInputLayout_hintTextAppearance;
                    o6 = new int[] {i1, i2, i4, i5, i6};
                    o1 = o11;
                    o2 = arg2;
                    i4 = arg3;
                    i5 = i9;
                    o1 = api.com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(o1, o2, o3, i4, i5, o6);
                    o2 = api.com.google.android.material.textfield.StartCompoundLayout.$allocate();
                    ((api.com.google.android.material.textfield.StartCompoundLayout) o2).$init(o0, o1);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).startLayout = o2;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintEnabled;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i3, i12);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hintEnabled = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_hint;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getText(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHint(o3);
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintAnimationEnabled;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i3, i12);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hintAnimationEnabled = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_expandedHintEnabled;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i3, i12);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).expandedHintEnabled = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_minEms;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_minEms;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i3, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setMinEms(i3);
                    block = 4; continue;
                case 2:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_minWidth;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_minWidth;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setMinWidth(i3);
                case 4:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_maxEms;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_maxEms;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i3, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setMaxEms(i3);
                    block = 8; continue;
                case 6:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_maxWidth;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_maxWidth;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setMaxWidth(i3);
                case 8:
                    o3 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o11, o7, i8, i9);
                    o3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o3).build();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).shapeAppearanceModel = o3;
                    o3 = ((api.android.content.Context) o11).getResources();
                    i4 = api.com.google.android.material.R$dimen.mtrl_textinput_box_label_cutout_padding;
                    i3 = ((api.android.content.res.Resources) o3).getDimensionPixelOffset(i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxLabelCutoutPaddingPx = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxCollapsedPaddingTop;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelOffset(i3, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxCollapsedPaddingTopPx = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeWidth;
                    o4 = ((api.android.content.Context) o11).getResources();
                    i5 = api.com.google.android.material.R$dimen.mtrl_textinput_box_stroke_width_default;
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxStrokeWidthDefaultPx = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeWidthFocused;
                    o4 = ((api.android.content.Context) o11).getResources();
                    i5 = api.com.google.android.material.R$dimen.mtrl_textinput_box_stroke_width_focused;
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDimensionPixelSize(i3, i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxStrokeWidthFocusedPx = i3;
                    i3 = ((api.com.google.android.material.textfield.TextInputLayout) o0).boxStrokeWidthDefaultPx;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxStrokeWidthPx = i3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusTopStart;
                    i4 = -1082130432;
                    i3 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.TintTypedArray) o1).getDimension(i3, Float.intBitsToFloat(i4)));
                    i5 = api.com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusTopEnd;
                    i5 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.TintTypedArray) o1).getDimension(i5, Float.intBitsToFloat(i4)));
                    i6 = api.com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusBottomEnd;
                    i6 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.TintTypedArray) o1).getDimension(i6, Float.intBitsToFloat(i4)));
                    i7 = api.com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusBottomStart;
                    i4 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.TintTypedArray) o1).getDimension(i7, Float.intBitsToFloat(i4)));
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) o0).shapeAppearanceModel;
                    o7 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o7).toBuilder();
                    i8 = 0;
                    o8 = null;
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i8));
                    if (i9 < 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o7).setTopLeftCornerSize(Float.intBitsToFloat(i3));
                case 10:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i8));
                    if (i3 < 0) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o7).setTopRightCornerSize(Float.intBitsToFloat(i5));
                case 12:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8));
                    if (i3 < 0) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o7).setBottomRightCornerSize(Float.intBitsToFloat(i6));
                case 14:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8));
                    if (i3 < 0) { block = 16; continue; }
                case 15:
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o7).setBottomLeftCornerSize(Float.intBitsToFloat(i4));
                case 16:
                    o3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o7).build();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).shapeAppearanceModel = o3;
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxBackgroundColor;
                    o3 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o11, o1, i3);
                    if (o3 == null) { block = 20; continue; }
                case 17:
                    i4 = ((api.android.content.res.ColorStateList) o3).getDefaultColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).defaultFilledBackgroundColor = i4;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxBackgroundColor = i4;
                    i4 = ((api.android.content.res.ColorStateList) o3).isStateful();
                    i5 = 0x1010367;
                    i6 = -16842910;
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    o4 = new int[] {i6};
                    i4 = ((api.android.content.res.ColorStateList) o3).getColorForState(o4, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).disabledFilledBackgroundColor = i4;
                    i4 = 0x101009c;
                    i6 = 0x101009e;
                    o4 = new int[] {i4, i6};
                    i4 = ((api.android.content.res.ColorStateList) o3).getColorForState(o4, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).focusedFilledBackgroundColor = i4;
                    o4 = new int[] {i5, i6};
                    i3 = ((api.android.content.res.ColorStateList) o3).getColorForState(o4, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hoveredFilledBackgroundColor = i3;
                    block = 21; continue;
                case 19:
                    i3 = ((api.com.google.android.material.textfield.TextInputLayout) o0).defaultFilledBackgroundColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).focusedFilledBackgroundColor = i3;
                    i3 = api.com.google.android.material.R$color.mtrl_filled_background_color;
                    o3 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o11, i3);
                    o4 = new int[] {i6};
                    i4 = ((api.android.content.res.ColorStateList) o3).getColorForState(o4, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).disabledFilledBackgroundColor = i4;
                    o4 = new int[] {i5};
                    i3 = ((api.android.content.res.ColorStateList) o3).getColorForState(o4, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hoveredFilledBackgroundColor = i3;
                    block = 21; continue;
                case 20:
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).boxBackgroundColor = i13;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).defaultFilledBackgroundColor = i13;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).disabledFilledBackgroundColor = i13;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).focusedFilledBackgroundColor = i13;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hoveredFilledBackgroundColor = i13;
                case 21:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_textColorHint;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_android_textColorHint;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).focusedTextColor = o3;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).defaultHintTextColor = o3;
                case 23:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeColor;
                    o3 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o11, o1, i3);
                    i4 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeColor;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColor(i4, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).focusedStrokeColor = i4;
                    i4 = api.com.google.android.material.R$color.mtrl_textinput_default_box_stroke_color;
                    i4 = api.androidx.core.content.ContextCompat.getColor(o11, i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).defaultStrokeColor = i4;
                    i4 = api.com.google.android.material.R$color.mtrl_textinput_disabled_color;
                    i4 = api.androidx.core.content.ContextCompat.getColor(o11, i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).disabledColor = i4;
                    i4 = api.com.google.android.material.R$color.mtrl_textinput_hovered_box_stroke_color;
                    i4 = api.androidx.core.content.ContextCompat.getColor(o11, i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).hoveredStrokeColor = i4;
                    if (o3 == null) { block = 25; continue; }
                case 24:
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setBoxStrokeColorStateList(o3);
                case 25:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeErrorColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_boxStrokeErrorColor;
                    o3 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o11, o1, i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setBoxStrokeErrorColor(o3);
                case 27:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintTextAppearance;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i3, i10);
                    if (i3 == i10) { block = 29; continue; }
                case 28:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintTextAppearance;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i3, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHintTextAppearance(i3);
                case 29:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_errorTextAppearance;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i3, i13);
                    i4 = api.com.google.android.material.R$styleable.TextInputLayout_errorContentDescription;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getText(i4);
                    i5 = api.com.google.android.material.R$styleable.TextInputLayout_errorAccessibilityLiveRegion;
                    i5 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i5, i12);
                    i6 = api.com.google.android.material.R$styleable.TextInputLayout_errorEnabled;
                    i6 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i6, i13);
                    i7 = api.com.google.android.material.R$styleable.TextInputLayout_helperTextTextAppearance;
                    i7 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i7, i13);
                    i8 = api.com.google.android.material.R$styleable.TextInputLayout_helperTextEnabled;
                    i8 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i8, i13);
                    i9 = api.com.google.android.material.R$styleable.TextInputLayout_helperText;
                    o9 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getText(i9);
                    i11 = api.com.google.android.material.R$styleable.TextInputLayout_placeholderTextAppearance;
                    i11 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i11, i13);
                    i15 = api.com.google.android.material.R$styleable.TextInputLayout_placeholderText;
                    o15 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getText(i15);
                    i12 = api.com.google.android.material.R$styleable.TextInputLayout_counterEnabled;
                    i12 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i12, i13);
                    i13 = api.com.google.android.material.R$styleable.TextInputLayout_counterMaxLength;
                    i10 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i13, i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterMaxLength(i10);
                    i10 = api.com.google.android.material.R$styleable.TextInputLayout_counterTextAppearance;
                    i13 = 0;
                    o13 = null;
                    i10 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i10, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).counterTextAppearance = i10;
                    i10 = api.com.google.android.material.R$styleable.TextInputLayout_counterOverflowTextAppearance;
                    i10 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getResourceId(i10, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).counterOverflowTextAppearance = i10;
                    i10 = api.com.google.android.material.R$styleable.TextInputLayout_boxBackgroundMode;
                    i10 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getInt(i10, i13);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setBoxBackgroundMode(i10);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setErrorContentDescription(o4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setErrorAccessibilityLiveRegion(i5);
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) o0).counterOverflowTextAppearance;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterOverflowTextAppearance(i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHelperTextTextAppearance(i7);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setErrorTextAppearance(i3);
                    i3 = ((api.com.google.android.material.textfield.TextInputLayout) o0).counterTextAppearance;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterTextAppearance(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setPlaceholderText(o15);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setPlaceholderTextAppearance(i11);
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_errorTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 31; continue; }
                case 30:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_errorTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setErrorTextColor(o3);
                case 31:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_helperTextTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 33; continue; }
                case 32:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_helperTextTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHelperTextColor(o3);
                case 33:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 35; continue; }
                case 34:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_hintTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHintTextColor(o3);
                case 35:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_counterTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 37; continue; }
                case 36:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_counterTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterTextColor(o3);
                case 37:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_counterOverflowTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 39; continue; }
                case 38:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_counterOverflowTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterOverflowTextColor(o3);
                case 39:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_placeholderTextColor;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).hasValue(i3);
                    if (i3 == 0) { block = 41; continue; }
                case 40:
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_placeholderTextColor;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getColorStateList(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setPlaceholderTextColor(o3);
                case 41:
                    o3 = api.com.google.android.material.textfield.EndCompoundLayout.$allocate();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) o3).$init(o0, o1);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).endLayout = o3;
                    i4 = api.com.google.android.material.R$styleable.TextInputLayout_android_enabled;
                    i5 = 1;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getBoolean(i4, i5);
                    ((api.androidx.appcompat.widget.TintTypedArray) o1).recycle();
                    i1 = 2;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o0, i1);
                    api.androidx.core.view.ViewCompat.setImportantForAutofill(o0, i5);
                    ((api.android.view.ViewGroup) o14).addView(o2);
                    ((api.android.view.ViewGroup) o14).addView(o3);
                    ((api.android.view.ViewGroup) o0).addView(o14);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setEnabled(i4);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHelperTextEnabled(i8);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setErrorEnabled(i6);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setCounterEnabled(i12);
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).setHelperText(o9);
                    return;
            }
        }
    }

    /** a(Landroid/text/Editable;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.google.android.material.textfield.TextInputLayout.lambda$new$0(arg1);
        return iA0;
    }

    /** access$000(Lcom/google/android/material/textfield/TextInputLayout;)Z */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).restoringSavedState;
        return iA0;
    }

    /** access$100(Lcom/google/android/material/textfield/TextInputLayout;)Z */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).placeholderEnabled;
        return iA0;
    }

    /** access$200(Lcom/google/android/material/textfield/TextInputLayout;Landroid/text/Editable;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) arg1).updatePlaceholderText(arg2);
        return;
    }

    /** access$300(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/EndCompoundLayout; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).endLayout;
        return arg1;
    }

    /** access$400(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/StartCompoundLayout; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).startLayout;
        return arg1;
    }

    /** access$500(Lcom/google/android/material/textfield/TextInputLayout;)Lcom/google/android/material/textfield/IndicatorViewController; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.TextInputLayout) arg1).indicatorViewController;
        return arg1;
    }

    /** addPlaceholderTextView()V */
    public static void addPlaceholderTextView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    ((api.android.view.ViewGroup) o1).addView(o0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 2:
                    return;
            }
        }
    }

    /** adjustFilledEditTextPaddingForLargeFont()V */
    public static void adjustFilledEditTextPaddingForLargeFont(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast2_0(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.material_filled_edittext_font_2_0_padding_top;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = api.androidx.core.view.ViewCompat.getPaddingEnd(o3);
                    o4 = ((api.android.view.View) self).getResources();
                    i5 = api.com.google.android.material.R$dimen.material_filled_edittext_font_2_0_padding_bottom;
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o0, i1, i2, i3, i4);
                    block = 7; continue;
                case 5:
                    o0 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast1_3(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.material_filled_edittext_font_1_3_padding_top;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = api.androidx.core.view.ViewCompat.getPaddingEnd(o3);
                    o4 = ((api.android.view.View) self).getResources();
                    i5 = api.com.google.android.material.R$dimen.material_filled_edittext_font_1_3_padding_bottom;
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o0, i1, i2, i3, i4);
                case 7:
                    return;
            }
        }
    }

    /** applyBoxAttributes()V */
    public static void applyBoxAttributes(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(o1);
                case 4:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).canDrawOutlineStroke();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStroke(Float.intBitsToFloat(i1), i2);
                case 6:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateBoxBackgroundColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxUnderlineAttributes();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextBoxBackgroundIfNeeded();
                    return;
            }
        }
    }

    /** applyBoxUnderlineAttributes()V */
    public static void applyBoxUnderlineAttributes(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).canDrawStroke();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = ((api.android.view.View) o1).isFocused();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultStrokeColor;
                    o1 = api.android.content.res.ColorStateList.valueOf(i1);
                    block = 7; continue;
                case 6:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor;
                    o1 = api.android.content.res.ColorStateList.valueOf(i1);
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor;
                    o1 = api.android.content.res.ColorStateList.valueOf(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
                case 8:
                    ((api.android.view.View) self).invalidate();
                case 9:
                    return;
            }
        }
    }

    /** applyCutoutPadding(Landroid/graphics/RectF;)V */
    public static void applyCutoutPadding(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
        i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxLabelCutoutPaddingPx;
        i2 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
        ((api.android.graphics.RectF) arg1).left = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).right);
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        ((api.android.graphics.RectF) arg1).right = Float.intBitsToFloat(i0);
        return;
    }

    /** assignBoxBackgroundByMode()V */
    public static void assignBoxBackgroundByMode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i2 = 1;
                    if (i0 == i2) { block = 9; continue; }
                case 2:
                    i2 = 2;
                    if (i0 != i2) { block = 8; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    i0 = (o0 instanceof api.com.google.android.material.textfield.CutoutDrawable ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = api.com.google.android.material.textfield.CutoutDrawable.create(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground = o0;
                    block = 7; continue;
                case 6:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o2);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground = o0;
                case 7:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault = o1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused = o1;
                    block = 11; continue;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " is illegal; only @BoxBackgroundMode constants are supported.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground = o0;
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault = o0;
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused = o0;
                    block = 11; continue;
                case 10:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground = o1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault = o1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused = o1;
                case 11:
                    return;
            }
        }
    }

    /** calculateBoxBackgroundColor()I */
    public static int calculateBoxBackgroundColor(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor;
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i2 = 1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$attr.colorSurface;
                    i1 = 0;
                    o1 = null;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor$2(self, i0, i1);
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor;
                    i0 = api.com.google.android.material.color.MaterialColors.layer(i0, i1);
                case 2:
                    return i0;
            }
        }
    }

    /** calculateCollapsedTextBounds(Landroid/graphics/Rect;)Landroid/graphics/Rect; */
    public static Object calculateCollapsedTextBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpBoundsRect;
                    i1 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    i2 = ((api.android.graphics.Rect) arg1).bottom;
                    ((api.android.graphics.Rect) o0).bottom = i2;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i3 = 1;
                    if (i2 == i3) { block = 5; continue; }
                case 2:
                    i3 = 2;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getLabelLeftBoundAlightWithPrefix(i2, i1);
                    ((api.android.graphics.Rect) o0).left = i2;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    ((api.android.graphics.Rect) o0).top = i2;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getLabelRightBoundAlignedWithSuffix(iA1, i1);
                    ((api.android.graphics.Rect) o0).right = iA1;
                    return o0;
                case 4:
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = ((api.android.view.View) o2).getPaddingLeft();
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) o0).left = i1;
                    i1 = ((api.android.graphics.Rect) arg1).top;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateLabelMarginTop();
                    i1 = i1 - i2;
                    ((api.android.graphics.Rect) o0).top = i1;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = ((api.android.view.View) o1).getPaddingRight();
                    iA1 = iA1 - i1;
                    ((api.android.graphics.Rect) o0).right = iA1;
                    return o0;
                case 5:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getLabelLeftBoundAlightWithPrefix(i2, i1);
                    ((api.android.graphics.Rect) o0).left = i2;
                    i2 = ((api.android.graphics.Rect) arg1).top;
                    i3 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxCollapsedPaddingTopPx;
                    i2 = i2 + i3;
                    ((api.android.graphics.Rect) o0).top = i2;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getLabelRightBoundAlignedWithSuffix(iA1, i1);
                    ((api.android.graphics.Rect) o0).right = iA1;
                    return o0;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** calculateExpandedLabelBottom(Landroid/graphics/Rect;Landroid/graphics/Rect;F)I */
    public static int calculateExpandedLabelBottom(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).isSingleLineFilledTextField();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(bits3));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    return iA1;
                case 2:
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    arg2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    iA2 = ((api.android.widget.TextView) arg2).getCompoundPaddingBottom();
                    iA1 = iA1 - iA2;
                    return iA1;
            }
        }
    }

    /** calculateExpandedLabelTop(Landroid/graphics/Rect;F)I */
    public static int calculateExpandedLabelTop(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).isSingleLineFilledTextField();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) arg1).centerY();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = 0x40000000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(bits2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    return iA1;
                case 2:
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    bits2 = ((api.android.widget.TextView) oA2).getCompoundPaddingTop();
                    iA1 = iA1 + bits2;
                    return iA1;
            }
        }
    }

    /** calculateExpandedTextBounds(Landroid/graphics/Rect;)Landroid/graphics/Rect; */
    public static Object calculateExpandedTextBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpBoundsRect;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o1).getExpandedTextHeight());
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = ((api.android.widget.TextView) o3).getCompoundPaddingLeft();
                    i2 = i2 + i3;
                    ((api.android.graphics.Rect) o0).left = i2;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateExpandedLabelTop(arg1, Float.intBitsToFloat(i1));
                    ((api.android.graphics.Rect) o0).top = i2;
                    i2 = ((api.android.graphics.Rect) arg1).right;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = ((api.android.widget.TextView) o3).getCompoundPaddingRight();
                    i2 = i2 - i3;
                    ((api.android.graphics.Rect) o0).right = i2;
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateExpandedLabelBottom(arg1, o0, Float.intBitsToFloat(i1));
                    ((api.android.graphics.Rect) o0).bottom = iA1;
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** calculateLabelMarginTop()I */
    public static int calculateLabelMarginTop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    i2 = 2;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTextHeight());
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                case 6:
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
                case 7:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTextHeight());
                    block = 6; continue;
            }
        }
    }

    /** canDrawOutlineStroke()Z */
    public static int canDrawOutlineStroke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).canDrawStroke();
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

    /** canDrawStroke()Z */
    public static int canDrawStroke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx;
                    i1 = -1;
                    if (i0 <= i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor;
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

    /** closeCutout()V */
    public static void closeCutout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.textfield.CutoutDrawable.class);
                    ((api.com.google.android.material.textfield.CutoutDrawable) o0).removeCutout();
                case 2:
                    return;
            }
        }
    }

    /** collapseHint(Z)V */
    public static void collapseHint(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 3:
                    i0 = 0x3f800000;
                    if (arg1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintAnimationEnabled;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).animateToExpansionFraction(Float.intBitsToFloat(i0));
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).setExpansionFraction(Float.intBitsToFloat(i0));
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded = arg1;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).openCutout();
                case 9:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updatePlaceholderText();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) o0).onHintStateChanged(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) o0).onHintStateChanged(arg1);
                    return;
            }
        }
    }

    /** createPlaceholderFadeTransition()Landroidx/transition/Fade; */
    public static Object createPlaceholderFadeTransition(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        o0 = api.androidx.transition.Fade.$allocate();
        ((api.androidx.transition.Fade) o0).$init();
        o1 = ((api.android.view.View) self).getContext();
        i2 = api.com.google.android.material.R$attr.motionDurationShort2;
        i3 = 87;
        i1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o1, i2, i3);
        l1 = (long) i1;
        ((api.androidx.transition.Transition) o0).setDuration(l1);
        o1 = ((api.android.view.View) self).getContext();
        i2 = api.com.google.android.material.R$attr.motionEasingLinearInterpolator;
        o3 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        o1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o1, i2, o3);
        ((api.androidx.transition.Transition) o0).setInterpolator(o1);
        return o0;
    }

    /** cutoutEnabled()Z */
    public static int cutoutEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    i0 = (o0 instanceof api.com.google.android.material.textfield.CutoutDrawable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** dispatchOnEditTextAttached()V */
    public static void dispatchOnEditTextAttached(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editTextAttachedListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.textfield.TextInputLayout$OnEditTextAttachedListener.class);
                    ((api.com.google.android.material.textfield.TextInputLayout$OnEditTextAttachedListener) o1).onEditTextAttached(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** drawBoxUnderline(Landroid/graphics/Canvas;)V */
    public static void drawBoxUnderline(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i0 = ((api.android.view.View) o0).isFocused();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getBounds();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o2).getExpansionFraction());
                    i3 = ((api.android.graphics.Rect) o1).centerX();
                    i4 = ((api.android.graphics.Rect) o1).left;
                    i4 = api.com.google.android.material.animation.AnimationUtils.lerp(i3, i4, Float.intBitsToFloat(i2));
                    ((api.android.graphics.Rect) o0).left = i4;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i1 = api.com.google.android.material.animation.AnimationUtils.lerp(i3, i1, Float.intBitsToFloat(i2));
                    ((api.android.graphics.Rect) o0).right = i1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
                case 4:
                    return;
            }
        }
    }

    /** drawHint(Landroid/graphics/Canvas;)V */
    public static void drawHint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).draw(arg1);
                case 2:
                    return;
            }
        }
    }

    /** expandHint(Z)V */
    public static void expandHint(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintAnimationEnabled;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).animateToExpansionFraction(Float.intBitsToFloat(i0));
                    block = 7; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).setExpansionFraction(Float.intBitsToFloat(i0));
                case 7:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (arg1 == 0) { block = 10; continue; }
                case 8:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.textfield.CutoutDrawable.class);
                    arg1 = ((api.com.google.android.material.textfield.CutoutDrawable) oA1).hasCutout();
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).closeCutout();
                case 10:
                    arg1 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hidePlaceholderText();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) o0).onHintStateChanged(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) o0).onHintStateChanged(arg1);
                    return;
            }
        }
    }

    /** getDropDownMaterialShapeDrawable(Z)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object getDropDownMaterialShapeDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$dimen.mtrl_shape_corner_size_small_component;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = (o1 instanceof api.com.google.android.material.textfield.MaterialAutoCompleteTextView ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.textfield.MaterialAutoCompleteTextView.class);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) o1).getPopupElevation());
                    block = 6; continue;
                case 5:
                    o1 = ((api.android.view.View) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.m3_comp_outlined_autocomplete_menu_container_elevation;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelOffset(i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                case 6:
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelOffset(i3);
                    o3 = api.com.google.android.material.shape.ShapeAppearanceModel.builder();
                    o3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o3).setTopLeftCornerSize(Float.intBitsToFloat(arg1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o3).setTopRightCornerSize(Float.intBitsToFloat(arg1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomLeftCornerSize(Float.intBitsToFloat(i0));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomRightCornerSize(Float.intBitsToFloat(i0));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).build();
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.com.google.android.material.shape.MaterialShapeDrawable.createWithElevationOverlay(o0, Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(oA1);
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setPadding(arg1, i2, arg1, i2);
                    return o0;
            }
        }
    }

    /** getEditTextBoxBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getEditTextBoxBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = (o0 instanceof api.android.widget.AutoCompleteTextView ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i0 = api.com.google.android.material.textfield.EditTextUtils.isEditable(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = api.com.google.android.material.R$attr.colorControlHighlight;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(o0, i1);
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i2 = 2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    o3 = api.com.google.android.material.textfield.TextInputLayout.EDIT_TEXT_BACKGROUND_RIPPLE_STATE;
                    o0 = api.com.google.android.material.textfield.TextInputLayout.getOutlinedBoxBackgroundWithRipple(o1, o2, i0, o3);
                    return o0;
                case 5:
                    i2 = 1;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor;
                    o3 = api.com.google.android.material.textfield.TextInputLayout.EDIT_TEXT_BACKGROUND_RIPPLE_STATE;
                    o0 = api.com.google.android.material.textfield.TextInputLayout.getFilledBoxBackgroundWithRipple(o1, i2, i0, o3);
                    return o0;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 8:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    return o0;
            }
        }
    }

    /** getFilledBoxBackgroundWithRipple(Lcom/google/android/material/shape/MaterialShapeDrawable;II[[I)Landroid/graphics/drawable/Drawable; */
    public static Object getFilledBoxBackgroundWithRipple(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        i0 = 0x3dcccccd;
        arg3 = api.com.google.android.material.color.MaterialColors.layer(arg3, arg2, Float.intBitsToFloat(i0));
        oA1 = new int[] {arg3, arg2};
        oA2 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) oA2).$init(arg4, oA1);
        oA1 = api.android.graphics.drawable.RippleDrawable.$allocate();
        ((api.android.graphics.drawable.RippleDrawable) oA1).$init(oA2, arg1, arg1);
        return oA1;
    }

    /** getLabelLeftBoundAlightWithPrefix(IZ)I */
    public static int getLabelLeftBoundAlightWithPrefix(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i0 = ((api.android.widget.TextView) o0).getCompoundPaddingLeft();
                    arg1 = arg1 + i0;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixText();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixTextView();
                    arg2 = ((api.android.view.View) oA2).getMeasuredWidth();
                    arg1 = arg1 - arg2;
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixTextView();
                    arg2 = ((api.android.view.View) oA2).getPaddingLeft();
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** getLabelRightBoundAlignedWithSuffix(IZ)I */
    public static int getLabelRightBoundAlignedWithSuffix(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i0 = ((api.android.widget.TextView) o0).getCompoundPaddingRight();
                    arg1 = arg1 - i0;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixText();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixTextView();
                    arg2 = ((api.android.view.View) oA2).getMeasuredWidth();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixTextView();
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    arg2 = arg2 - i0;
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** getOrCreateFilledDropDownMenuBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getOrCreateFilledDropDownMenuBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).filledDropDownMenuBackground;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.drawable.StateListDrawable.$allocate();
                    ((api.android.graphics.drawable.StateListDrawable) o0).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).filledDropDownMenuBackground = o0;
                    i1 = 0x10100aa;
                    o1 = new int[] {i1};
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).getOrCreateOutlinedDropDownMenuBackground();
                    ((api.android.graphics.drawable.StateListDrawable) o0).addState(o1, o2);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).filledDropDownMenuBackground;
                    i1 = 0;
                    o1 = null;
                    o2 = new int[i1];
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getDropDownMaterialShapeDrawable(i1);
                    ((api.android.graphics.drawable.StateListDrawable) o0).addState(o2, o1);
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).filledDropDownMenuBackground;
                    return o0;
            }
        }
    }

    /** getOrCreateOutlinedDropDownMenuBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getOrCreateOutlinedDropDownMenuBackground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).outlinedDropDownMenuBackground;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getDropDownMaterialShapeDrawable(i0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).outlinedDropDownMenuBackground = o0;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).outlinedDropDownMenuBackground;
                    return o0;
            }
        }
    }

    /** getOutlinedBoxBackgroundWithRipple(Landroid/content/Context;Lcom/google/android/material/shape/MaterialShapeDrawable;I[[I)Landroid/graphics/drawable/Drawable; */
    public static Object getOutlinedBoxBackgroundWithRipple(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA3 = 0;
        i0 = api.com.google.android.material.R$attr.colorSurface;
        o1 = "TextInputLayout";
        iA0 = api.com.google.android.material.color.MaterialColors.getColor(arg1, i0, o1);
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg2).getShapeAppearanceModel();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
        i1 = 0x3dcccccd;
        arg3 = api.com.google.android.material.color.MaterialColors.layer(arg3, iA0, Float.intBitsToFloat(i1));
        i1 = 0;
        o1 = null;
        o2 = new int[] {arg3, i1};
        o3 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) o3).$init(arg4, o2);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o3);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTint(iA0);
        arg1 = new int[] {arg3, iA0};
        oA2 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) oA2).$init(arg4, arg1);
        arg1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        arg4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg2).getShapeAppearanceModel();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).$init(arg4);
        iA3 = -1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setTint(iA3);
        arg4 = api.android.graphics.drawable.RippleDrawable.$allocate();
        ((api.android.graphics.drawable.RippleDrawable) arg4).$init(oA2, o0, arg1);
        iA0 = 2;
        arg1 = new api.android.graphics.drawable.Drawable[iA0];
        ((Object[]) arg1)[i1] = arg4;
        arg3 = 1;
        ((Object[]) arg1)[arg3] = arg2;
        arg2 = api.android.graphics.drawable.LayerDrawable.$allocate();
        ((api.android.graphics.drawable.LayerDrawable) arg2).$init(arg1);
        return arg2;
    }

    /** hidePlaceholderText()V */
    public static void hidePlaceholderText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderFadeOut;
                    api.androidx.transition.TransitionManager.beginDelayedTransition(o0, o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    i1 = 4;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 3:
                    return;
            }
        }
    }

    /** isSingleLineFilledTextField()Z */
    public static int isSingleLineFilledTextField(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i0 = ((api.android.widget.TextView) o0).getMinLines();
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** lambda$new$0(Landroid/text/Editable;)I */
    public static int lambda$new$0(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** onApplyBoxBackgroundMode()V */
    public static void onApplyBoxBackgroundMode(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).assignBoxBackgroundByMode();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextBoxBackgroundIfNeeded();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateBoxCollapsedPaddingTop();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).adjustFilledEditTextPaddingForLargeFont();
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateInputLayoutMargins();
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setDropDownMenuBackgroundIfNeeded();
                    return;
            }
        }
    }

    /** openCutout()V */
    public static void openCutout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = ((api.android.view.View) o2).getWidth();
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = ((api.android.widget.TextView) o3).getGravity();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).getCollapsedTextActualBounds(o0, i2, i3);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).width());
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 6; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).height());
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 > 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyCutoutPadding(o0);
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = -i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).height());
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i3 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o0).offset(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.textfield.CutoutDrawable.class);
                    ((api.com.google.android.material.textfield.CutoutDrawable) o1).setCutout(o0);
                case 6:
                    return;
            }
        }
    }

    /** recalculateCutout()V */
    public static void recalculateCutout(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).closeCutout();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).openCutout();
                case 3:
                    return;
            }
        }
    }

    /** recursiveSetEnabled(Landroid/view/ViewGroup;Z)V */
    public static void recursiveSetEnabled(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.android.view.View) o2).setEnabled(arg2);
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    api.com.google.android.material.textfield.TextInputLayout.recursiveSetEnabled(o2, arg2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** removePlaceholderTextView()V */
    public static void removePlaceholderTextView(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 2:
                    return;
            }
        }
    }

    /** setDropDownMenuBackgroundIfNeeded()V */
    public static void setDropDownMenuBackgroundIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = (o0 instanceof api.android.widget.AutoCompleteTextView ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.AutoCompleteTextView.class);
                    o1 = ((api.android.widget.AutoCompleteTextView) o0).getDropDownBackground();
                    if (o1 != null) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i2 = 2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getOrCreateOutlinedDropDownMenuBackground();
                    ((api.android.widget.AutoCompleteTextView) o0).setDropDownBackgroundDrawable(o1);
                    block = 7; continue;
                case 5:
                    i2 = 1;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getOrCreateFilledDropDownMenuBackground();
                    ((api.android.widget.AutoCompleteTextView) o0).setDropDownBackgroundDrawable(o1);
                case 7:
                    return;
            }
        }
    }

    /** setEditText(Landroid/widget/EditText;)V */
    public static void setEditText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 != null) { block = 21; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getEndIconMode();
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.textfield.TextInputEditText ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "TextInputLayout";
                    o1 = "EditText added is not a TextInputEditText. Please switch to using that class instead.";
                    api.android.util.Log.i(o0, o1);
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).editText = arg1;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).minEms;
                    i1 = -1;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setMinEms(i0);
                    block = 7; continue;
                case 6:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).minWidth;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setMinWidth(i0);
                case 7:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).maxEms;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setMaxEms(i0);
                    block = 10; continue;
                case 9:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).maxWidth;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setMaxWidth(i0);
                case 10:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundApplied = i0;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).onApplyBoxBackgroundMode();
                    o1 = api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate) o1).$init(self);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setTextInputAccessibilityDelegate(o1);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o2 = ((api.android.widget.TextView) o2).getTypeface();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setTypefaces(o2);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = Float.floatToRawIntBits(((api.android.widget.TextView) o2).getTextSize());
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setExpandedTextSize(Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = Float.floatToRawIntBits(((api.android.widget.TextView) o2).getLetterSpacing());
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o1).setExpandedLetterSpacing(Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = ((api.android.widget.TextView) o1).getGravity();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i3 = i1 & -113;
                    i3 = i3 | 48;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o2).setCollapsedTextGravity(i3);
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o2).setExpandedTextGravity(i1);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o2 = api.com.google.android.material.textfield.TextInputLayout$1.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$1) o2).$init(self);
                    ((api.android.widget.TextView) o1).addTextChangedListener(o2);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor;
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((api.android.widget.TextView) o1).getHintTextColors();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor = o1;
                case 12:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    i2 = 1;
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((api.android.widget.TextView) o1).getHint();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).originalHint = o1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHint(o1);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = 0;
                    o3 = null;
                    ((api.android.widget.TextView) o1).setHint(o3);
                case 15:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = i2;
                case 16:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((api.android.widget.EditText) o1).getText();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounter(o1);
                case 18:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextBackground();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o1).adjustIndicatorPadding();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    ((api.android.view.View) o1).bringToFront();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.android.view.View) o1).bringToFront();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).dispatchOnEditTextAttached();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) o1).updateSuffixTextViewPadding();
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    ((api.android.view.View) arg1).setEnabled(i0);
                case 20:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(i0, i2);
                    return;
                case 21:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "We already have an EditText, can only have one";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setHintInternal(Ljava/lang/CharSequence;)V */
    public static void setHintInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    i0 = api.android.text.TextUtils.$equals(arg1, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hint = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setText(arg1);
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).openCutout();
                case 3:
                    return;
            }
        }
    }

    /** setPlaceholderTextEnabled(Z)V */
    public static void setPlaceholderTextEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).addPlaceholderTextView();
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).removePlaceholderTextView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView = o0;
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled = arg1;
                    return;
            }
        }
    }

    /** shouldUpdateEndDummyDrawable()Z */
    public static int shouldUpdateEndDummyDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).isErrorIconVisible();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).hasEndIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).isEndIconVisible();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getSuffixText();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** shouldUpdateStartDummyDrawable()Z */
    public static int shouldUpdateStartDummyDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getStartIconDrawable();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixText();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getPrefixTextView();
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** showPlaceholderText()V */
    public static void showPlaceholderText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderText;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderText;
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderFadeIn;
                    api.androidx.transition.TransitionManager.beginDelayedTransition(o0, o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    ((api.android.view.View) o0).bringToFront();
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderText;
                    ((api.android.view.View) self).announceForAccessibility(o0);
                case 4:
                    return;
            }
        }
    }

    /** updateBoxCollapsedPaddingTop()V */
    public static void updateBoxCollapsedPaddingTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast2_0(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$dimen.material_font_2_0_box_collapsed_padding_top;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxCollapsedPaddingTopPx = i0;
                    block = 5; continue;
                case 3:
                    o0 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast1_3(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$dimen.material_font_1_3_box_collapsed_padding_top;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxCollapsedPaddingTopPx = i0;
                case 5:
                    return;
            }
        }
    }

    /** updateBoxUnderlineBounds(Landroid/graphics/Rect;)V */
    public static void updateBoxUnderlineBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineDefault;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.graphics.Rect) arg1).bottom;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthDefaultPx;
                    i2 = i1 - i2;
                    i3 = ((api.android.graphics.Rect) arg1).left;
                    i4 = ((api.android.graphics.Rect) arg1).right;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i3, i2, i4, i1);
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxUnderlineFocused;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) arg1).bottom;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthFocusedPx;
                    i2 = i1 - i2;
                    i3 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i3, i2, iA1, i1);
                case 4:
                    return;
            }
        }
    }

    /** updateCounter()V */
    public static void updateCounter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    o0 = ((api.android.widget.EditText) o0).getText();
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounter(o0);
                case 5:
                    return;
            }
        }
    }

    /** updateCounterContentDescription(Landroid/content/Context;Landroid/widget/TextView;IIZ)V */
    public static void updateCounterContentDescription(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.com.google.android.material.R$string.character_counter_overflowed_content_description;
                    block = 3; continue;
                case 2:
                    arg5 = api.com.google.android.material.R$string.character_counter_content_description;
                case 3:
                    oA2 = api.java.lang.Integer.valueOf(arg3);
                    oA3 = api.java.lang.Integer.valueOf(arg4);
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) oA3};
                    arg1 = ((api.android.content.Context) arg1).getString(arg5, oA2);
                    ((api.android.view.View) arg2).setContentDescription(arg1);
                    return;
            }
        }
    }

    /** updateCounterTextAppearanceAndColor()V */
    public static void updateCounterTextAppearanceAndColor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextAppearance;
                    block = 4; continue;
                case 3:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextAppearance;
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setTextAppearanceCompatWithErrorFallback(o0, i1);
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextColor;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    ((api.android.widget.TextView) o1).setTextColor(o0);
                case 7:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextColor;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    ((api.android.widget.TextView) o1).setTextColor(o0);
                case 10:
                    return;
            }
        }
    }

    /** updateCursorColor(Z)V */
    public static void updateCursorColor(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$attr.colorControlActivated;
                    o0 = api.com.google.android.material.color.MaterialColors.getColorStateListOrNull(o0, i1);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o1 == null) { block = 9; continue; }
                case 1:
                    o1 = api.com.google.android.material.textfield.n.a(o1);
                    if (o1 == null) { block = 9; continue; }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = api.com.google.android.material.textfield.n.a(o1);
                    if (arg1 == 0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    o0 = oA1;
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor;
                    oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
                    block = 6; continue;
                case 8:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o1, o0);
                case 9:
                    return;
            }
        }
    }

    /** updateEditTextHeightBasedOnIcon()Z */
    public static int updateEditTextHeightBasedOnIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    i2 = ((api.android.view.View) o2).getMeasuredHeight();
                    i0 = api.java.lang.Math.max(i0, i2);
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = ((api.android.view.View) o2).getMeasuredHeight();
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    ((api.android.view.View) o1).setMinimumHeight(i0);
                    i0 = 1;
                    return i0;
                case 4:
                    return i1;
            }
        }
    }

    /** updateInputLayoutMargins()V */
    public static void updateInputLayoutMargins(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateLabelMarginTop();
                    i2 = ((api.android.widget.LinearLayout$LayoutParams) o0).topMargin;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    ((api.android.widget.LinearLayout$LayoutParams) o0).topMargin = i1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    ((api.android.view.View) o0).requestLayout();
                case 3:
                    return;
            }
        }
    }

    /** updateLabelState(ZZ)V */
    public static void updateLabelState(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isEnabled();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.android.widget.EditText) o1).getText();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i4 = ((api.android.view.View) o4).hasFocus();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o4).setCollapsedAndExpandedTextColor(o3);
                case 9:
                    if (i0 != 0) { block = 14; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i3 = -16842910;
                    o3 = new int[] {i3};
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).disabledColor;
                    i0 = ((api.android.content.res.ColorStateList) o0).getColorForState(o3, i4);
                    block = 13; continue;
                case 12:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).disabledColor;
                case 13:
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o3).setCollapsedAndExpandedTextColor(o0);
                    block = 22; continue;
                case 14:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldShowError();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    o3 = ((api.com.google.android.material.textfield.IndicatorViewController) o3).getErrorViewTextColors();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedAndExpandedTextColor(o3);
                    block = 22; continue;
                case 16:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    o0 = ((api.android.widget.TextView) o0).getTextColors();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o3).setCollapsedAndExpandedTextColor(o0);
                    block = 22; continue;
                case 19:
                    if (i2 == 0) { block = 22; continue; }
                case 20:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o3).setCollapsedTextColor(o0);
                case 22:
                    if (i1 != 0) { block = 30; continue; }
                case 23:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).expandedHintEnabled;
                    if (i0 == 0) { block = 30; continue; }
                case 24:
                    i0 = ((api.android.view.View) self).isEnabled();
                    if (i0 == 0) { block = 27; continue; }
                case 25:
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    block = 30; continue;
                case 27:
                    if (arg2 != 0) { block = 29; continue; }
                case 28:
                    arg2 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (arg2 != 0) { block = 33; continue; }
                case 29:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).expandHint(arg1);
                    block = 33; continue;
                case 30:
                    if (arg2 != 0) { block = 32; continue; }
                case 31:
                    arg2 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (arg2 == 0) { block = 33; continue; }
                case 32:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).collapseHint(arg1);
                case 33:
                    return;
            }
        }
    }

    /** updatePlaceholderMeasurementsBasedOnEditText()V */
    public static void updatePlaceholderMeasurementsBasedOnEditText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.widget.TextView) o0).getGravity();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    ((api.android.widget.TextView) o1).setGravity(i0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = ((api.android.widget.TextView) o1).getCompoundPaddingLeft();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i2 = ((api.android.widget.TextView) o2).getCompoundPaddingTop();
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i3 = ((api.android.widget.TextView) o3).getCompoundPaddingRight();
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i4 = ((api.android.widget.TextView) o4).getCompoundPaddingBottom();
                    ((api.android.widget.TextView) o0).setPadding(i1, i2, i3, i4);
                case 3:
                    return;
            }
        }
    }

    /** updatePlaceholderText()V */
    public static void updatePlaceholderText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.widget.EditText) o0).getText();
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updatePlaceholderText(o0);
                    return;
            }
        }
    }

    /** updatePlaceholderText(Landroid/text/Editable;)V */
    public static void updatePlaceholderText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).lengthCounter;
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout$LengthCounter) o0).countLength(arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).showPlaceholderText();
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hidePlaceholderText();
                case 4:
                    return;
            }
        }
    }

    /** updateStrokeErrorColor(ZZ)V */
    public static void updateStrokeErrorColor(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    i2 = 0x1010367;
                    i3 = 0x101009e;
                    o2 = new int[] {i2, i3};
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(o2, i0);
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    i4 = 0x10102fe;
                    o3 = new int[] {i4, i3};
                    i2 = ((api.android.content.res.ColorStateList) o2).getColorForState(o3, i0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i2;
                    block = 5; continue;
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i1;
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i0;
                case 5:
                    return;
            }
        }
    }

    /** addOnEditTextAttachedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEditTextAttachedListener;)V */
    public static void addOnEditTextAttachedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editTextAttachedListeners;
                    ((api.java.util.AbstractCollection) o0).add(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout$OnEditTextAttachedListener) arg1).onEditTextAttached(self);
                case 2:
                    return;
            }
        }
    }

    /** addOnEndIconChangedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEndIconChangedListener;)V */
    public static void addOnEndIconChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).addOnEndIconChangedListener(arg1);
        return;
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.EditText ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    ((api.android.widget.FrameLayout$LayoutParams) oA2).$init(arg3);
                    i0 = ((api.android.widget.FrameLayout$LayoutParams) oA2).gravity;
                    i0 = i0 & -113;
                    i0 = i0 | 16;
                    ((api.android.widget.FrameLayout$LayoutParams) oA2).gravity = i0;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    ((api.android.view.ViewGroup) o0).addView(arg1, oA2);
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    ((api.android.view.View) oA2).setLayoutParams(arg3);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateInputLayoutMargins();
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.EditText.class);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setEditText(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** animateToExpansionFraction(F)V */
    public static void animateToExpansionFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getExpansionFraction());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.animation.ValueAnimator.$allocate();
                    ((api.android.animation.ValueAnimator) o0).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).animator = o0;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    o3 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    o1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o1, i2, o3);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.R$attr.motionDurationMedium4;
                    i3 = 167;
                    i1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o1, i2, i3);
                    l1 = (long) i1;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    o1 = api.com.google.android.material.textfield.TextInputLayout$4.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$4) o1).$init(self);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o1).getExpansionFraction());
                    i2 = 2;
                    o2 = new float[i2];
                    i3 = 0;
                    o3 = null;
                    ((float[]) o2)[i3] = Float.intBitsToFloat(i1);
                    i1 = 1;
                    ((float[]) o2)[i1] = Float.intBitsToFloat(bits1);
                    ((api.android.animation.ValueAnimator) o0).setFloatValues(o2);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).animator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
            }
        }
    }

    /** clearOnEditTextAttachedListeners()V */
    public static void clearOnEditTextAttachedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editTextAttachedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** clearOnEndIconChangedListeners()V */
    public static void clearOnEndIconChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).clearOnEndIconChangedListeners();
        return;
    }

    /** cutoutIsOpen()Z */
    public static int cutoutIsOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.textfield.CutoutDrawable.class);
                    i0 = ((api.com.google.android.material.textfield.CutoutDrawable) o0).hasCutout();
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

    /** dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V */
    public static void dispatchProvideAutofillStructure(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$dispatchProvideAutofillStructure(arg1, arg2);
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).originalHint;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = i2;
                    o0 = ((api.android.widget.TextView) o0).getHint();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).originalHint;
                    ((api.android.widget.TextView) o2).setHint(o3);
                case 4:
                    try {
                        ((api.android.view.View) self).$parent$dispatchProvideAutofillStructure(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    ((api.android.widget.TextView) arg1).setHint(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = i1;
                    block = 12; continue;
                case 6:
                    arg1 = caughtError;
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    ((api.android.widget.TextView) oA2).setHint(o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = i1;
                    throw (Throwable) arg1;
                case 7:
                    o0 = ((api.android.view.View) self).getAutofillId();
                    ((api.android.view.ViewStructure) arg1).setAutofillId(o0);
                    ((api.android.view.View) self).onProvideAutofillStructure(arg1, arg2);
                    ((api.android.view.View) self).onProvideAutofillVirtualStructure(arg1, arg2);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    ((api.android.view.ViewStructure) arg1).setChildCount(i0);
                case 8:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    if (i2 >= i0) { block = 12; continue; }
                case 9:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inputFrame;
                    o0 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o1 = ((api.android.view.ViewStructure) arg1).newChild(i2);
                    ((api.android.view.View) o0).dispatchProvideAutofillStructure(o1, arg2);
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 != o3) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getHint();
                    ((api.android.view.ViewStructure) o1).setHint(o0);
                case 11:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 12:
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 1;
        ((api.com.google.android.material.textfield.TextInputLayout) self).restoringSavedState = i0;
        ((api.android.view.View) self).$parent$dispatchRestoreInstanceState(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.textfield.TextInputLayout) self).restoringSavedState = iA1;
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$draw(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).drawHint(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).drawBoxUnderline(arg1);
        return;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).inDrawableStateChanged;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).inDrawableStateChanged = i0;
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o1 = ((api.android.view.View) self).getDrawableState();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.internal.CollapsingTextHelper) o2).setState(o1);
                    block = 5; continue;
                case 4:
                    i1 = i3;
                case 5:
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o2 == null) { block = 11; continue; }
                case 6:
                    i2 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    i2 = ((api.android.view.View) self).isEnabled();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i3;
                case 10:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(i0);
                case 11:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextBackground();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    ((api.android.view.View) self).invalidate();
                case 13:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).inDrawableStateChanged = i3;
                    return;
            }
        }
    }

    /** getBaseline()I */
    public static int getBaseline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getBaseline();
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i0 = i0 + i1;
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateLabelMarginTop();
                    i0 = i0 + i1;
                    return i0;
                case 2:
                    i0 = ((api.android.widget.LinearLayout) self).$parent$getBaseline();
                    return i0;
            }
        }
    }

    /** getBoxBackground()Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object getBoxBackground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    return o0;
            }
        }
    }

    /** getBoxBackgroundColor()I */
    public static int getBoxBackgroundColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor;
        return i0;
    }

    /** getBoxBackgroundMode()I */
    public static int getBoxBackgroundMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
        return i0;
    }

    /** getBoxCollapsedPaddingTop()I */
    public static int getBoxCollapsedPaddingTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxCollapsedPaddingTopPx;
        return i0;
    }

    /** getBoxCornerRadiusBottomEnd()F */
    public static float getBoxCornerRadiusBottomEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomLeftCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomRightCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getBoxCornerRadiusBottomStart()F */
    public static float getBoxCornerRadiusBottomStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomRightCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getBottomLeftCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getBoxCornerRadiusTopEnd()F */
    public static float getBoxCornerRadiusTopEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopLeftCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopRightCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getBoxCornerRadiusTopStart()F */
    public static float getBoxCornerRadiusTopStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopRightCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopLeftCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(o1));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getBoxStrokeColor()I */
    public static int getBoxStrokeColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor;
        return i0;
    }

    /** getBoxStrokeErrorColor()Landroid/content/res/ColorStateList; */
    public static Object getBoxStrokeErrorColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
        return o0;
    }

    /** getBoxStrokeWidth()I */
    public static int getBoxStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthDefaultPx;
        return i0;
    }

    /** getBoxStrokeWidthFocused()I */
    public static int getBoxStrokeWidthFocused(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthFocusedPx;
        return i0;
    }

    /** getCounterMaxLength()I */
    public static int getCounterMaxLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength;
        return i0;
    }

    /** getCounterOverflowDescription()Ljava/lang/CharSequence; */
    public static Object getCounterOverflowDescription(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) o0).getContentDescription();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCounterOverflowTextColor()Landroid/content/res/ColorStateList; */
    public static Object getCounterOverflowTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextColor;
        return o0;
    }

    /** getCounterTextColor()Landroid/content/res/ColorStateList; */
    public static Object getCounterTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextColor;
        return o0;
    }

    /** getDefaultHintTextColor()Landroid/content/res/ColorStateList; */
    public static Object getDefaultHintTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor;
        return o0;
    }

    /** getEditText()Landroid/widget/EditText; */
    public static Object getEditText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
        return o0;
    }

    /** getEndIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getEndIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconContentDescription();
        return o0;
    }

    /** getEndIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getEndIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconDrawable();
        return o0;
    }

    /** getEndIconMinSize()I */
    public static int getEndIconMinSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconMinSize();
        return i0;
    }

    /** getEndIconMode()I */
    public static int getEndIconMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconMode();
        return i0;
    }

    /** getEndIconScaleType()Landroid/widget/ImageView$ScaleType; */
    public static Object getEndIconScaleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconScaleType();
        return o0;
    }

    /** getEndIconView()Lcom/google/android/material/internal/CheckableImageButton; */
    public static Object getEndIconView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconView();
        return o0;
    }

    /** getError()Ljava/lang/CharSequence; */
    public static Object getError(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).isErrorEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getErrorText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getErrorAccessibilityLiveRegion()I */
    public static int getErrorAccessibilityLiveRegion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getErrorAccessibilityLiveRegion();
        return i0;
    }

    /** getErrorContentDescription()Ljava/lang/CharSequence; */
    public static Object getErrorContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getErrorContentDescription();
        return o0;
    }

    /** getErrorCurrentTextColors()I */
    public static int getErrorCurrentTextColors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getErrorViewCurrentTextColor();
        return i0;
    }

    /** getErrorIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getErrorIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getErrorIconDrawable();
        return o0;
    }

    /** getHelperText()Ljava/lang/CharSequence; */
    public static Object getHelperText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).isHelperTextEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    o0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getHelperText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHelperTextCurrentTextColor()I */
    public static int getHelperTextCurrentTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).getHelperTextViewCurrentTextColor();
        return i0;
    }

    /** getHint()Ljava/lang/CharSequence; */
    public static Object getHint(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHintCollapsedTextHeight()F */
    public static float getHintCollapsedTextHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCollapsedTextHeight());
        return Float.intBitsToFloat(i0);
    }

    /** getHintCurrentCollapsedTextColor()I */
    public static int getHintCurrentCollapsedTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).getCurrentCollapsedTextColor();
        return i0;
    }

    /** getHintTextColor()Landroid/content/res/ColorStateList; */
    public static Object getHintTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor;
        return o0;
    }

    /** getLengthCounter()Lcom/google/android/material/textfield/TextInputLayout$LengthCounter; */
    public static Object getLengthCounter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).lengthCounter;
        return o0;
    }

    /** getMaxEms()I */
    public static int getMaxEms(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).maxEms;
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).maxWidth;
        return i0;
    }

    /** getMinEms()I */
    public static int getMinEms(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).minEms;
        return i0;
    }

    /** getMinWidth()I */
    public static int getMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).minWidth;
        return i0;
    }

    /** getPasswordVisibilityToggleContentDescription()Ljava/lang/CharSequence; */
    public static Object getPasswordVisibilityToggleContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getPasswordVisibilityToggleContentDescription();
        return o0;
    }

    /** getPasswordVisibilityToggleDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getPasswordVisibilityToggleDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getPasswordVisibilityToggleDrawable();
        return o0;
    }

    /** getPlaceholderText()Ljava/lang/CharSequence; */
    public static Object getPlaceholderText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderText;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getPlaceholderTextAppearance()I */
    public static int getPlaceholderTextAppearance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextAppearance;
        return i0;
    }

    /** getPlaceholderTextColor()Landroid/content/res/ColorStateList; */
    public static Object getPlaceholderTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextColor;
        return o0;
    }

    /** getPrefixText()Ljava/lang/CharSequence; */
    public static Object getPrefixText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getPrefixText();
        return o0;
    }

    /** getPrefixTextColor()Landroid/content/res/ColorStateList; */
    public static Object getPrefixTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getPrefixTextColor();
        return o0;
    }

    /** getPrefixTextView()Landroid/widget/TextView; */
    public static Object getPrefixTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getPrefixTextView();
        return o0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        return o0;
    }

    /** getStartIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getStartIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getStartIconContentDescription();
        return o0;
    }

    /** getStartIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getStartIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getStartIconDrawable();
        return o0;
    }

    /** getStartIconMinSize()I */
    public static int getStartIconMinSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getStartIconMinSize();
        return i0;
    }

    /** getStartIconScaleType()Landroid/widget/ImageView$ScaleType; */
    public static Object getStartIconScaleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).getStartIconScaleType();
        return o0;
    }

    /** getSuffixText()Ljava/lang/CharSequence; */
    public static Object getSuffixText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getSuffixText();
        return o0;
    }

    /** getSuffixTextColor()Landroid/content/res/ColorStateList; */
    public static Object getSuffixTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getSuffixTextColor();
        return o0;
    }

    /** getSuffixTextView()Landroid/widget/TextView; */
    public static Object getSuffixTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getSuffixTextView();
        return o0;
    }

    /** getTypeface()Landroid/graphics/Typeface; */
    public static Object getTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).typeface;
        return o0;
    }

    /** isCounterEnabled()Z */
    public static int isCounterEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterEnabled;
        return i0;
    }

    /** isEndIconCheckable()Z */
    public static int isEndIconCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).isEndIconCheckable();
        return i0;
    }

    /** isEndIconVisible()Z */
    public static int isEndIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).isEndIconVisible();
        return i0;
    }

    /** isErrorEnabled()Z */
    public static int isErrorEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).isErrorEnabled();
        return i0;
    }

    /** isExpandedHintEnabled()Z */
    public static int isExpandedHintEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).expandedHintEnabled;
        return i0;
    }

    /** isHelperTextDisplayed()Z */
    public static int isHelperTextDisplayed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).helperTextIsDisplayed();
        return i0;
    }

    /** isHelperTextEnabled()Z */
    public static int isHelperTextEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).isHelperTextEnabled();
        return i0;
    }

    /** isHintAnimationEnabled()Z */
    public static int isHintAnimationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintAnimationEnabled;
        return i0;
    }

    /** isHintEnabled()Z */
    public static int isHintEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
        return i0;
    }

    /** isHintExpanded()Z */
    public static int isHintExpanded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
        return i0;
    }

    /** isPasswordVisibilityToggleEnabled()Z */
    public static int isPasswordVisibilityToggleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).isPasswordVisibilityToggleEnabled();
        return i0;
    }

    /** isProvidingHint()Z */
    public static int isProvidingHint(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint;
        return i0;
    }

    /** isStartIconCheckable()Z */
    public static int isStartIconCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).isStartIconCheckable();
        return i0;
    }

    /** isStartIconVisible()Z */
    public static int isStartIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) o0).isStartIconVisible();
        return i0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
        ((api.com.google.android.material.internal.CollapsingTextHelper) o0).maybeUpdateFontWeightAdjustment(arg1);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRect;
                    api.com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(self, oA1, oA2);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateBoxUnderlineBounds(oA2);
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    oA3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    arg3 = Float.floatToRawIntBits(((api.android.widget.TextView) oA3).getTextSize());
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).setExpandedTextSize(Float.intBitsToFloat(arg3));
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    arg1 = ((api.android.widget.TextView) oA1).getGravity();
                    oA3 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    arg4 = arg1 & -113;
                    arg4 = arg4 | 48;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA3).setCollapsedTextGravity(arg4);
                    oA3 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA3).setExpandedTextGravity(arg1);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    oA3 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateCollapsedTextBounds(oA2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).setCollapsedBounds(oA3);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    oA2 = ((api.com.google.android.material.textfield.TextInputLayout) self).calculateExpandedTextBounds(oA2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).setExpandedBounds(oA2);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).recalculate();
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).cutoutEnabled();
                    if (arg1 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintExpanded;
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).openCutout();
                case 5:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextHeightBasedOnIcon();
                    arg2 = ((api.com.google.android.material.textfield.TextInputLayout) self).updateDummyDrawables();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    oA2 = api.com.google.android.material.textfield.TextInputLayout$3.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$3) oA2).$init(self);
                    ((api.android.view.View) oA1).post(oA2);
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updatePlaceholderMeasurementsBasedOnEditText();
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) oA1).updateSuffixTextViewPadding();
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.textfield.TextInputLayout$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.textfield.TextInputLayout$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout$SavedState) arg1).error;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setError(o0);
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout$SavedState) arg1).isEndIconChecked;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.android.material.textfield.TextInputLayout$2.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$2) arg1).$init(self);
                    ((api.android.view.View) self).post(arg1);
                case 4:
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.LinearLayout) self).$parent$onRtlPropertiesChanged(arg1);
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).areCornerRadiiRtl;
                    if (i0 == arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA1).getTopLeftCornerSize();
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) oA1).getCornerSize(o1));
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getTopRightCornerSize();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o1).getCornerSize(o2));
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o2).getBottomLeftCornerSize();
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o2).getCornerSize(o3));
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o3 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o3).getBottomRightCornerSize();
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).tmpRectF;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o3).getCornerSize(o4));
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o4).getTopLeftCorner();
                    o5 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o5 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o5).getTopRightCorner();
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o6 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o6).getBottomLeftCorner();
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    o7 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o7).getBottomRightCorner();
                    o8 = api.com.google.android.material.shape.ShapeAppearanceModel.builder();
                    o5 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o8).setTopLeftCorner(o5);
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o5).setTopRightCorner(o4);
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o4).setBottomLeftCorner(o7);
                    o4 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o4).setBottomRightCorner(o6);
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o4).setTopLeftCornerSize(Float.intBitsToFloat(i1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o1).setTopRightCornerSize(Float.intBitsToFloat(arg1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomLeftCornerSize(Float.intBitsToFloat(i3));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomRightCornerSize(Float.intBitsToFloat(i2));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).build();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).areCornerRadiiRtl = i0;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setShapeAppearanceModel(oA1);
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    o1 = api.com.google.android.material.textfield.TextInputLayout$SavedState.$allocate();
                    ((api.com.google.android.material.textfield.TextInputLayout$SavedState) o1).$init(o0);
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldShowError();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).getError();
                    ((api.com.google.android.material.textfield.TextInputLayout$SavedState) o1).error = o0;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).isEndIconChecked();
                    ((api.com.google.android.material.textfield.TextInputLayout$SavedState) o1).isEndIconChecked = i0;
                    return o1;
            }
        }
    }

    /** passwordVisibilityToggleRequested(Z)V */
    public static void passwordVisibilityToggleRequested(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).togglePasswordVisibilityToggle(arg1);
        return;
    }

    /** refreshEndIconDrawableState()V */
    public static void refreshEndIconDrawableState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).refreshEndIconDrawableState();
        return;
    }

    /** refreshErrorIconDrawableState()V */
    public static void refreshErrorIconDrawableState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).refreshErrorIconDrawableState();
        return;
    }

    /** refreshStartIconDrawableState()V */
    public static void refreshStartIconDrawableState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).refreshStartIconDrawableState();
        return;
    }

    /** removeOnEditTextAttachedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEditTextAttachedListener;)V */
    public static void removeOnEditTextAttachedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editTextAttachedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** removeOnEndIconChangedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEndIconChangedListener;)V */
    public static void removeOnEndIconChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).removeOnEndIconChangedListener(arg1);
        return;
    }

    /** setBoxBackgroundColor(I)V */
    public static void setBoxBackgroundColor(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).defaultFilledBackgroundColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedFilledBackgroundColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hoveredFilledBackgroundColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
                case 2:
                    return;
            }
        }
    }

    /** setBoxBackgroundColorResource(I)V */
    public static void setBoxBackgroundColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        arg1 = api.androidx.core.content.ContextCompat.getColor(o0, arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).setBoxBackgroundColor(arg1);
        return;
    }

    /** setBoxBackgroundColorStateList(Landroid/content/res/ColorStateList;)V */
    public static void setBoxBackgroundColorStateList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
        ((api.com.google.android.material.textfield.TextInputLayout) self).defaultFilledBackgroundColor = i0;
        ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
        i0 = -16842910;
        o0 = new int[] {i0};
        i1 = -1;
        i0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).disabledFilledBackgroundColor = i0;
        i0 = 0x101009c;
        i2 = 0x101009e;
        o0 = new int[] {i0, i2};
        i0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).focusedFilledBackgroundColor = i0;
        i0 = 0x1010367;
        o0 = new int[] {i0, i2};
        iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).hoveredFilledBackgroundColor = iA1;
        ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
        return;
    }

    /** setBoxBackgroundMode(I)V */
    public static void setBoxBackgroundMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode = arg1;
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).onApplyBoxBackgroundMode();
                case 4:
                    return;
            }
        }
    }

    /** setBoxCollapsedPaddingTop(I)V */
    public static void setBoxCollapsedPaddingTop(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) self).boxCollapsedPaddingTopPx = arg1;
        return;
    }

    /** setBoxCornerFamily(I)V */
    public static void setBoxCornerFamily(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).toBuilder();
        o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getTopLeftCornerSize();
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setTopLeftCorner(arg1, o1);
        o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getTopRightCornerSize();
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setTopRightCorner(arg1, o1);
        o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getBottomLeftCornerSize();
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setBottomLeftCorner(arg1, o1);
        o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getBottomRightCornerSize();
        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setBottomRightCorner(arg1, o1);
        oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).build();
        ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel = oA1;
        ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
        return;
    }

    /** setBoxCornerRadii(FFFF)V */
    public static void setBoxCornerRadii(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(self);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).areCornerRadiiRtl = i0;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = bits2;
                    block = 3; continue;
                case 2:
                    i1 = bits1;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    bits1 = bits2;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    bits2 = bits4;
                    block = 9; continue;
                case 8:
                    bits2 = bits3;
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    bits3 = bits4;
                case 12:
                    oA4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    if (oA4 == null) { block = 17; continue; }
                case 13:
                    bits4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) oA4).getTopLeftCornerResolvedSize());
                    bits4 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i1));
                    if (bits4 != 0) { block = 17; continue; }
                case 14:
                    oA4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    bits4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) oA4).getTopRightCornerResolvedSize());
                    bits4 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits1));
                    if (bits4 != 0) { block = 17; continue; }
                case 15:
                    oA4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    bits4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) oA4).getBottomLeftCornerResolvedSize());
                    bits4 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits2));
                    if (bits4 != 0) { block = 17; continue; }
                case 16:
                    oA4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    bits4 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) oA4).getBottomRightCornerResolvedSize());
                    bits4 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits3));
                    if (bits4 == 0) { block = 18; continue; }
                case 17:
                    oA4 = ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel;
                    oA4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA4).toBuilder();
                    oA4 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA4).setTopLeftCornerSize(Float.intBitsToFloat(i1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA4).setTopRightCornerSize(Float.intBitsToFloat(bits1));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomLeftCornerSize(Float.intBitsToFloat(bits2));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).setBottomRightCornerSize(Float.intBitsToFloat(bits3));
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA1).build();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel = oA1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
                case 18:
                    return;
            }
        }
    }

    /** setBoxCornerRadiiResources(IIII)V */
    public static void setBoxCornerRadiiResources(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg2 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg2));
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg4 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg4));
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg3 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg3));
        ((api.com.google.android.material.textfield.TextInputLayout) self).setBoxCornerRadii(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg3));
        return;
    }

    /** setBoxStrokeColor(I)V */
    public static void setBoxStrokeColor(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                case 2:
                    return;
            }
        }
    }

    /** setBoxStrokeColorStateList(Landroid/content/res/ColorStateList;)V */
    public static void setBoxStrokeColorStateList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.ColorStateList) arg1).isStateful();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).defaultStrokeColor = i0;
                    i0 = -16842910;
                    o0 = new int[] {i0};
                    i1 = -1;
                    i0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).disabledColor = i0;
                    i0 = 0x1010367;
                    i2 = 0x101009e;
                    o0 = new int[] {i0, i2};
                    i0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hoveredStrokeColor = i0;
                    i0 = 0x101009c;
                    o0 = new int[] {i0, i2};
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor = iA1;
                    block = 4; continue;
                case 2:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor;
                    i1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor = iA1;
                case 4:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                    return;
            }
        }
    }

    /** setBoxStrokeErrorColor(Landroid/content/res/ColorStateList;)V */
    public static void setBoxStrokeErrorColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                case 2:
                    return;
            }
        }
    }

    /** setBoxStrokeWidth(I)V */
    public static void setBoxStrokeWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthDefaultPx = arg1;
        ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
        return;
    }

    /** setBoxStrokeWidthFocused(I)V */
    public static void setBoxStrokeWidthFocused(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthFocusedPx = arg1;
        ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
        return;
    }

    /** setBoxStrokeWidthFocusedResource(I)V */
    public static void setBoxStrokeWidthFocusedResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).setBoxStrokeWidthFocused(arg1);
        return;
    }

    /** setBoxStrokeWidthResource(I)V */
    public static void setBoxStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).setBoxStrokeWidth(arg1);
        return;
    }

    /** setCounterEnabled(Z)V */
    public static void setCounterEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterEnabled;
                    if (i0 == arg1) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    o1 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    o2 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.AppCompatTextView) o1).$init(o2);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterView = o1;
                    i2 = api.com.google.android.material.R$id.textinput_counter;
                    ((api.android.view.View) o1).setId(i2);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).typeface;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    ((api.android.widget.TextView) o2).setTypeface(o1);
                case 4:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    i2 = 1;
                    ((api.android.widget.TextView) o1).setMaxLines(i2);
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o1).addIndicator(o2, i0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    o1 = ((api.android.view.View) self).getResources();
                    i2 = api.com.google.android.material.R$dimen.mtrl_textinput_counter_margin_start;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelOffset(i2);
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(o0, i1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounter();
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o1).removeIndicator(o2, i0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterView = o0;
                case 6:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterEnabled = arg1;
                case 7:
                    return;
            }
        }
    }

    /** setCounterMaxLength(I)V */
    public static void setCounterMaxLength(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    if (arg1 <= 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = -1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength = arg1;
                case 4:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterEnabled;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounter();
                case 6:
                    return;
            }
        }
    }

    /** setCounterOverflowTextAppearance(I)V */
    public static void setCounterOverflowTextAppearance(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextAppearance;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextAppearance = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                case 2:
                    return;
            }
        }
    }

    /** setCounterOverflowTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setCounterOverflowTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowTextColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                case 2:
                    return;
            }
        }
    }

    /** setCounterTextAppearance(I)V */
    public static void setCounterTextAppearance(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextAppearance;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextAppearance = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                case 2:
                    return;
            }
        }
    }

    /** setCounterTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setCounterTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterTextColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                case 2:
                    return;
            }
        }
    }

    /** setDefaultHintTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setDefaultHintTextColor(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor = arg1;
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        api.com.google.android.material.textfield.TextInputLayout.recursiveSetEnabled(self, arg1);
        ((api.android.view.View) self).$parent$setEnabled(arg1);
        return;
    }

    /** setEndIconActivated(Z)V */
    public static void setEndIconActivated(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconActivated(arg1);
        return;
    }

    /** setEndIconCheckable(Z)V */
    public static void setEndIconCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconCheckable(arg1);
        return;
    }

    /** setEndIconContentDescription(I)V */
    public static void setEndIconContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconContentDescription(arg1);
        return;
    }

    /** setEndIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setEndIconContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconContentDescription(arg1);
        return;
    }

    /** setEndIconDrawable(I)V */
    public static void setEndIconDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconDrawable(arg1);
        return;
    }

    /** setEndIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setEndIconDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconDrawable(arg1);
        return;
    }

    /** setEndIconMinSize(I)V */
    public static void setEndIconMinSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconMinSize(arg1);
        return;
    }

    /** setEndIconMode(I)V */
    public static void setEndIconMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconMode(arg1);
        return;
    }

    /** setEndIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setEndIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconOnClickListener(arg1);
        return;
    }

    /** setEndIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setEndIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconOnLongClickListener(arg1);
        return;
    }

    /** setEndIconScaleType(Landroid/widget/ImageView$ScaleType;)V */
    public static void setEndIconScaleType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconScaleType(arg1);
        return;
    }

    /** setEndIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setEndIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconTintList(arg1);
        return;
    }

    /** setEndIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setEndIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconTintMode(arg1);
        return;
    }

    /** setEndIconVisible(Z)V */
    public static void setEndIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setEndIconVisible(arg1);
        return;
    }

    /** setError(Ljava/lang/CharSequence;)V */
    public static void setError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).isErrorEnabled();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setErrorEnabled(i0);
                case 4:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o0).showError(arg1);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    ((api.com.google.android.material.textfield.IndicatorViewController) arg1).hideError();
                case 7:
                    return;
            }
        }
    }

    /** setErrorAccessibilityLiveRegion(I)V */
    public static void setErrorAccessibilityLiveRegion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setErrorAccessibilityLiveRegion(arg1);
        return;
    }

    /** setErrorContentDescription(Ljava/lang/CharSequence;)V */
    public static void setErrorContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setErrorContentDescription(arg1);
        return;
    }

    /** setErrorEnabled(Z)V */
    public static void setErrorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setErrorEnabled(arg1);
        return;
    }

    /** setErrorIconDrawable(I)V */
    public static void setErrorIconDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconDrawable(arg1);
        return;
    }

    /** setErrorIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setErrorIconDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconDrawable(arg1);
        return;
    }

    /** setErrorIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setErrorIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconOnClickListener(arg1);
        return;
    }

    /** setErrorIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setErrorIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconOnLongClickListener(arg1);
        return;
    }

    /** setErrorIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setErrorIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconTintList(arg1);
        return;
    }

    /** setErrorIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setErrorIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setErrorIconTintMode(arg1);
        return;
    }

    /** setErrorTextAppearance(I)V */
    public static void setErrorTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setErrorTextAppearance(arg1);
        return;
    }

    /** setErrorTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setErrorTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setErrorViewTextColor(arg1);
        return;
    }

    /** setExpandedHintEnabled(Z)V */
    public static void setExpandedHintEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).expandedHintEnabled;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).expandedHintEnabled = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHelperText(Ljava/lang/CharSequence;)V */
    public static void setHelperText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).isHelperTextEnabled();
                    if (iA1 == 0) { block = 6; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHelperTextEnabled(iA1);
                    block = 6; continue;
                case 3:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).isHelperTextEnabled();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHelperTextEnabled(i0);
                case 5:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o0).showHelper(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setHelperTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setHelperTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setHelperTextViewTextColor(arg1);
        return;
    }

    /** setHelperTextEnabled(Z)V */
    public static void setHelperTextEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setHelperTextEnabled(arg1);
        return;
    }

    /** setHelperTextTextAppearance(I)V */
    public static void setHelperTextTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        ((api.com.google.android.material.textfield.IndicatorViewController) o0).setHelperTextAppearance(arg1);
        return;
    }

    /** setHint(I)V */
    public static void setHint(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHint(oA1);
                    return;
            }
        }
    }

    /** setHint(Ljava/lang/CharSequence;)V */
    public static void setHint$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHintInternal(arg1);
                    iA1 = 2048;
                    ((api.android.view.View) self).sendAccessibilityEvent(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setHintAnimationEnabled(Z)V */
    public static void setHintAnimationEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) self).hintAnimationEnabled = arg1;
        return;
    }

    /** setHintEnabled(Z)V */
    public static void setHintEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled;
                    if (arg1 == i0) { block = 13; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).hintEnabled = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 6; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = arg1;
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    arg1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    oA1 = ((api.android.widget.TextView) oA1).getHint();
                    arg1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    ((api.android.widget.TextView) oA1).setHint(o1);
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHintInternal(o0);
                    block = 11; continue;
                case 6:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    oA1 = ((api.android.widget.TextView) oA1).getHint();
                    i1 = api.android.text.TextUtils.isEmpty(oA1);
                    if (i1 != 0) { block = 10; continue; }
                case 7:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).hint;
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setHint(oA1);
                case 9:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    ((api.android.widget.TextView) oA1).setHint(o0);
                case 10:
                    arg1 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).isProvidingHint = arg1;
                case 11:
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateInputLayoutMargins();
                case 13:
                    return;
            }
        }
    }

    /** setHintTextAppearance(I)V */
    public static void setHintTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextAppearance(arg1);
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) oA1).getCollapsedTextColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor = oA1;
                    oA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(arg1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateInputLayoutMargins();
                case 2:
                    return;
            }
        }
    }

    /** setHintTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setHintTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor;
                    if (o0 == arg1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultHintTextColor;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCollapsedTextColor(arg1);
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).focusedTextColor = arg1;
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(iA1);
                case 5:
                    return;
            }
        }
    }

    /** setLengthCounter(Lcom/google/android/material/textfield/TextInputLayout$LengthCounter;)V */
    public static void setLengthCounter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.TextInputLayout) self).lengthCounter = arg1;
        return;
    }

    /** setMaxEms(I)V */
    public static void setMaxEms(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).maxEms = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setMaxEms(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).maxWidth = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setMaxWidth(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setMaxWidthResource(I)V */
    public static void setMaxWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).setMaxWidth(arg1);
        return;
    }

    /** setMinEms(I)V */
    public static void setMinEms(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).minEms = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setMinEms(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setMinWidth(I)V */
    public static void setMinWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).minWidth = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setMinWidth(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setMinWidthResource(I)V */
    public static void setMinWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.textfield.TextInputLayout) self).setMinWidth(arg1);
        return;
    }

    /** setPasswordVisibilityToggleContentDescription(I)V */
    public static void setPasswordVisibilityToggleContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleContentDescription(arg1);
        return;
    }

    /** setPasswordVisibilityToggleContentDescription(Ljava/lang/CharSequence;)V */
    public static void setPasswordVisibilityToggleContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleContentDescription(arg1);
        return;
    }

    /** setPasswordVisibilityToggleDrawable(I)V */
    public static void setPasswordVisibilityToggleDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleDrawable(arg1);
        return;
    }

    /** setPasswordVisibilityToggleDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setPasswordVisibilityToggleDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleDrawable(arg1);
        return;
    }

    /** setPasswordVisibilityToggleEnabled(Z)V */
    public static void setPasswordVisibilityToggleEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleEnabled(arg1);
        return;
    }

    /** setPasswordVisibilityToggleTintList(Landroid/content/res/ColorStateList;)V */
    public static void setPasswordVisibilityToggleTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleTintList(arg1);
        return;
    }

    /** setPasswordVisibilityToggleTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setPasswordVisibilityToggleTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setPasswordVisibilityToggleTintMode(arg1);
        return;
    }

    /** setPlaceholderText(Ljava/lang/CharSequence;)V */
    public static void setPlaceholderText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.AppCompatTextView) o0).$init(o1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView = o0;
                    i1 = api.com.google.android.material.R$id.textinput_placeholder;
                    ((api.android.view.View) o0).setId(i1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    i1 = 2;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o0, i1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).createPlaceholderFadeTransition();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderFadeIn = o0;
                    l1 = 67L;
                    ((api.androidx.transition.Transition) o0).setStartDelay(l1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).createPlaceholderFadeTransition();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderFadeOut = o0;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextAppearance;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setPlaceholderTextAppearance(i0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setPlaceholderTextColor(o0);
                case 2:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setPlaceholderTextEnabled(iA1);
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderEnabled;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setPlaceholderTextEnabled(i0);
                case 6:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderText = arg1;
                case 7:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updatePlaceholderText();
                    return;
            }
        }
    }

    /** setPlaceholderTextAppearance(I)V */
    public static void setPlaceholderTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextAppearance = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setPlaceholderTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setPlaceholderTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextColor;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextColor = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).placeholderTextView;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.widget.TextView) o0).setTextColor(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setPrefixText(Ljava/lang/CharSequence;)V */
    public static void setPrefixText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setPrefixText(arg1);
        return;
    }

    /** setPrefixTextAppearance(I)V */
    public static void setPrefixTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setPrefixTextAppearance(arg1);
        return;
    }

    /** setPrefixTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setPrefixTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setPrefixTextColor(arg1);
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getShapeAppearanceModel();
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).shapeAppearanceModel = arg1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
                case 3:
                    return;
            }
        }
    }

    /** setStartIconCheckable(Z)V */
    public static void setStartIconCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconCheckable(arg1);
        return;
    }

    /** setStartIconContentDescription(I)V */
    public static void setStartIconContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getText(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setStartIconContentDescription(oA1);
                    return;
            }
        }
    }

    /** setStartIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setStartIconContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconContentDescription(arg1);
        return;
    }

    /** setStartIconDrawable(I)V */
    public static void setStartIconDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).setStartIconDrawable(oA1);
                    return;
            }
        }
    }

    /** setStartIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setStartIconDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconDrawable(arg1);
        return;
    }

    /** setStartIconMinSize(I)V */
    public static void setStartIconMinSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconMinSize(arg1);
        return;
    }

    /** setStartIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setStartIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconOnClickListener(arg1);
        return;
    }

    /** setStartIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setStartIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconOnLongClickListener(arg1);
        return;
    }

    /** setStartIconScaleType(Landroid/widget/ImageView$ScaleType;)V */
    public static void setStartIconScaleType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconScaleType(arg1);
        return;
    }

    /** setStartIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setStartIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconTintList(arg1);
        return;
    }

    /** setStartIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setStartIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconTintMode(arg1);
        return;
    }

    /** setStartIconVisible(Z)V */
    public static void setStartIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
        ((api.com.google.android.material.textfield.StartCompoundLayout) o0).setStartIconVisible(arg1);
        return;
    }

    /** setSuffixText(Ljava/lang/CharSequence;)V */
    public static void setSuffixText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setSuffixText(arg1);
        return;
    }

    /** setSuffixTextAppearance(I)V */
    public static void setSuffixTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setSuffixTextAppearance(arg1);
        return;
    }

    /** setSuffixTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setSuffixTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
        ((api.com.google.android.material.textfield.EndCompoundLayout) o0).setSuffixTextColor(arg1);
        return;
    }

    /** setTextAppearanceCompatWithErrorFallback(Landroid/widget/TextView;I)V */
    public static void setTextAppearanceCompatWithErrorFallback(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        api.androidx.core.widget.TextViewCompat.setTextAppearance(arg1, arg2);
                        oA2 = ((api.android.widget.TextView) arg1).getTextColors();
                        arg2 = ((api.android.content.res.ColorStateList) oA2).getDefaultColor();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i0 = -65281;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.android.material.R$style.TextAppearance_AppCompat_Caption;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(arg1, arg2);
                    oA2 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.R$color.design_error;
                    arg2 = api.androidx.core.content.ContextCompat.getColor(oA2, i0);
                    ((api.android.widget.TextView) arg1).setTextColor(arg2);
                case 3:
                    return;
            }
        }
    }

    /** setTextInputAccessibilityDelegate(Lcom/google/android/material/textfield/TextInputLayout$AccessibilityDelegate;)V */
    public static void setTextInputAccessibilityDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTypeface(Landroid/graphics/Typeface;)V */
    public static void setTypeface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).typeface;
                    if (arg1 == o0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).typeface = arg1;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).collapsingTextHelper;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setTypefaces(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
                    ((api.com.google.android.material.textfield.IndicatorViewController) o0).setTypefaces(arg1);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o0).setTypeface(arg1);
                case 3:
                    return;
            }
        }
    }

    /** shouldShowError()Z */
    public static int shouldShowError(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).indicatorViewController;
        i0 = ((api.com.google.android.material.textfield.IndicatorViewController) o0).errorShouldBeShown();
        return i0;
    }

    /** updateCounter(Landroid/text/Editable;)V */
    public static void updateCounter$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).lengthCounter;
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout$LengthCounter) o0).countLength(arg1);
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    ((api.android.widget.TextView) o1).setText(arg1);
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setContentDescription(o1);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed = i3;
                    block = 8; continue;
                case 2:
                    if (iA1 <= i1) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i1 = i3;
                case 5:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed = i1;
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength;
                    i5 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    api.com.google.android.material.textfield.TextInputLayout.updateCounterContentDescription(o1, o2, iA1, i4, i5);
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCounterTextAppearanceAndColor();
                case 7:
                    o1 = api.androidx.core.text.BidiFormatter.getInstance();
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    o4 = ((api.android.view.View) self).getContext();
                    i5 = api.com.google.android.material.R$string.character_counter_pattern;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    i6 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterMaxLength;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o6};
                    arg1 = ((api.android.content.Context) o4).getString(i5, arg1);
                    arg1 = ((api.androidx.core.text.BidiFormatter) o1).unicodeWrap$2(arg1);
                    ((api.android.widget.TextView) o2).setText(arg1);
                case 8:
                    arg1 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    iA1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i0 == iA1) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(i3);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateTextInputBoxState();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateEditTextBackground();
                case 11:
                    return;
            }
        }
    }

    /** updateDummyDrawables()Z */
    public static int updateDummyDrawables(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldUpdateStartDummyDrawable();
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 3;
                    i5 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startLayout;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i6 = ((api.android.view.View) o6).getPaddingLeft();
                    i0 = i0 - i6;
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawable;
                    if (o6 == null) { block = 5; continue; }
                case 4:
                    i6 = ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawableWidth;
                    if (i6 == i0) { block = 6; continue; }
                case 5:
                    o6 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    ((api.android.graphics.drawable.ColorDrawable) o6).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawable = o6;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawableWidth = i0;
                    ((api.android.graphics.drawable.Drawable) o6).setBounds(i1, i1, i0, i5);
                case 6:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o0 = api.androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(o0);
                    o6 = ((Object[]) o0)[i1];
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawable;
                    if (o6 == o7) { block = 11; continue; }
                case 7:
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o8 = ((Object[]) o0)[i5];
                    o9 = ((Object[]) o0)[i3];
                    o0 = ((Object[]) o0)[i4];
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o6, o7, o8, o9, o0);
                    block = 10; continue;
                case 8:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawable;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o0 = api.androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(o0);
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o7 = ((Object[]) o0)[i5];
                    o8 = ((Object[]) o0)[i3];
                    o0 = ((Object[]) o0)[i4];
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o6, o2, o7, o8, o0);
                    ((api.com.google.android.material.textfield.TextInputLayout) self).startDummyDrawable = o2;
                case 10:
                    i0 = i5;
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    i6 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldUpdateEndDummyDrawable();
                    if (i6 == 0) { block = 24; continue; }
                case 13:
                    o2 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) o2).getSuffixTextView();
                    i2 = ((api.android.view.View) o2).getMeasuredWidth();
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    i6 = ((api.android.view.View) o6).getPaddingRight();
                    i2 = i2 - i6;
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    o6 = ((api.com.google.android.material.textfield.EndCompoundLayout) o6).getCurrentEndIconView();
                    if (o6 == null) { block = 15; continue; }
                case 14:
                    i7 = ((api.android.view.View) o6).getMeasuredWidth();
                    i2 = i2 + i7;
                    o6 = ((api.android.view.View) o6).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i6 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginStart(o6);
                    i2 = i2 + i6;
                case 15:
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o6 = api.androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(o6);
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable;
                    if (o7 == null) { block = 18; continue; }
                case 16:
                    i8 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawableWidth;
                    if (i8 == i2) { block = 18; continue; }
                case 17:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawableWidth = i2;
                    ((api.android.graphics.drawable.Drawable) o7).setBounds(i1, i1, i2, i5);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((Object[]) o6)[i1];
                    o2 = ((Object[]) o6)[i5];
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable;
                    o4 = ((Object[]) o6)[i4];
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o0, o1, o2, o3, o4);
                    block = 23; continue;
                case 18:
                    if (o7 != null) { block = 20; continue; }
                case 19:
                    o7 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    ((api.android.graphics.drawable.ColorDrawable) o7).$init();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable = o7;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawableWidth = i2;
                    ((api.android.graphics.drawable.Drawable) o7).setBounds(i1, i1, i2, i5);
                case 20:
                    o2 = ((Object[]) o6)[i3];
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable;
                    if (o2 == o3) { block = 22; continue; }
                case 21:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).originalEditTextEndDrawable = o2;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((Object[]) o6)[i1];
                    o2 = ((Object[]) o6)[i5];
                    o4 = ((Object[]) o6)[i4];
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o0, o1, o2, o3, o4);
                    block = 23; continue;
                case 22:
                    i5 = i0;
                case 23:
                    i0 = i5;
                    block = 29; continue;
                case 24:
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable;
                    if (o6 == null) { block = 29; continue; }
                case 25:
                    o6 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o6 = api.androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(o6);
                    o3 = ((Object[]) o6)[i3];
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable;
                    if (o3 != o7) { block = 27; continue; }
                case 26:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((Object[]) o6)[i1];
                    o3 = ((Object[]) o6)[i5];
                    o7 = ((api.com.google.android.material.textfield.TextInputLayout) self).originalEditTextEndDrawable;
                    o4 = ((Object[]) o6)[i4];
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(o0, o1, o3, o7, o4);
                    block = 28; continue;
                case 27:
                    i5 = i0;
                case 28:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).endDummyDrawable = o2;
                    block = 23; continue;
                case 29:
                    return i0;
            }
        }
    }

    /** updateEditTextBackground()V */
    public static void updateEditTextBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = ((api.android.view.View) o0).getBackground();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = api.androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(o0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                case 7:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldShowError();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getErrorCurrentTextColors();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(i1, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 13; continue;
                case 9:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    i1 = ((api.android.widget.TextView) o1).getCurrentTextColor();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(i1, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 13; continue;
                case 12:
                    api.androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(o0);
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    ((api.android.view.View) o0).refreshDrawableState();
                case 13:
                    return;
            }
        }
    }

    /** updateEditTextBoxBackgroundIfNeeded()V */
    public static void updateEditTextBoxBackgroundIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundApplied;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) o0).getBackground();
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).getEditTextBoxBackground();
                    api.androidx.core.view.ViewCompat.setBackground(o0, o1);
                    i0 = 1;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundApplied = i0;
                case 7:
                    return;
            }
        }
    }

    /** updateLabelState(Z)V */
    public static void updateLabelState$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.TextInputLayout) self).updateLabelState(arg1, i0);
        return;
    }

    /** updateTextInputBoxState()V */
    public static void updateTextInputBoxState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackground;
                    if (o0 == null) { block = 54; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 54; continue;
                case 3:
                    i0 = ((api.android.view.View) self).isFocused();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i1;
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    i3 = ((api.android.view.View) self).isHovered();
                    if (i3 != 0) { block = 14; continue; }
                case 10:
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) self).editText;
                    if (o3 == null) { block = 13; continue; }
                case 11:
                    i3 = ((api.android.view.View) o3).isHovered();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i3 = i1;
                    block = 15; continue;
                case 14:
                    i3 = i2;
                case 15:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldShowError();
                    if (i4 != 0) { block = 18; continue; }
                case 16:
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o4 == null) { block = 19; continue; }
                case 17:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    i1 = i2;
                case 19:
                    i4 = ((api.android.view.View) self).isEnabled();
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).disabledColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                    block = 35; continue;
                case 21:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).shouldShowError();
                    if (i4 == 0) { block = 25; continue; }
                case 22:
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    if (o4 == null) { block = 24; continue; }
                case 23:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateStrokeErrorColor(i0, i3);
                    block = 35; continue;
                case 24:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).getErrorCurrentTextColors();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                    block = 35; continue;
                case 25:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterOverflowed;
                    if (i4 == 0) { block = 30; continue; }
                case 26:
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) self).counterView;
                    if (o4 == null) { block = 30; continue; }
                case 27:
                    o5 = ((api.com.google.android.material.textfield.TextInputLayout) self).strokeErrorColor;
                    if (o5 == null) { block = 29; continue; }
                case 28:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateStrokeErrorColor(i0, i3);
                    block = 35; continue;
                case 29:
                    i4 = ((api.android.widget.TextView) o4).getCurrentTextColor();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                    block = 35; continue;
                case 30:
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedStrokeColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                    block = 35; continue;
                case 32:
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).hoveredStrokeColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                    block = 35; continue;
                case 34:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultStrokeColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeColor = i4;
                case 35:
                    i4 = api.android.os.Build$VERSION.SDK_INT;
                    i5 = 29;
                    if (i4 < i5) { block = 37; continue; }
                case 36:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).updateCursorColor(i1);
                case 37:
                    o1 = ((api.com.google.android.material.textfield.TextInputLayout) self).endLayout;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) o1).onTextInputBoxStateUpdated();
                    ((api.com.google.android.material.textfield.TextInputLayout) self).refreshStartIconDrawableState();
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    i4 = 2;
                    if (i1 != i4) { block = 44; continue; }
                case 38:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx;
                    if (i0 == 0) { block = 41; continue; }
                case 39:
                    i4 = ((api.android.view.View) self).isEnabled();
                    if (i4 == 0) { block = 41; continue; }
                case 40:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthFocusedPx;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx = i4;
                    block = 42; continue;
                case 41:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthDefaultPx;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx = i4;
                case 42:
                    i4 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxStrokeWidthPx;
                    if (i4 == i1) { block = 44; continue; }
                case 43:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).recalculateCutout();
                case 44:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundMode;
                    if (i1 != i2) { block = 53; continue; }
                case 45:
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 != 0) { block = 47; continue; }
                case 46:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).disabledFilledBackgroundColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
                    block = 53; continue;
                case 47:
                    if (i3 == 0) { block = 50; continue; }
                case 48:
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).hoveredFilledBackgroundColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
                    block = 53; continue;
                case 50:
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).focusedFilledBackgroundColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
                    block = 53; continue;
                case 52:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) self).defaultFilledBackgroundColor;
                    ((api.com.google.android.material.textfield.TextInputLayout) self).boxBackgroundColor = i0;
                case 53:
                    ((api.com.google.android.material.textfield.TextInputLayout) self).applyBoxAttributes();
                case 54:
                    return;
            }
        }
    }
}
