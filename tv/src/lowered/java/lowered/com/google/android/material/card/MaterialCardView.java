package lowered.com.google.android.material.card;

/** MaterialCardView.java (com.google.android.material.card.MaterialCardView) */
public final class MaterialCardView {
    public static final String ACCESSIBILITY_CLASS_NAME = "androidx.cardview.widget.CardView";
    /** [I */
    public static int[] CHECKABLE_STATE_SET;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_END = 8388693;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_START = 8388691;
    public static final int CHECKED_ICON_GRAVITY_TOP_END = 8388661;
    public static final int CHECKED_ICON_GRAVITY_TOP_START = 8388659;
    /** [I */
    public static int[] CHECKED_STATE_SET;
    public static final int DEF_STYLE_RES = 0;
    /** [I */
    public static int[] DRAGGED_STATE_SET;
    public static final String LOG_TAG = "MaterialCardView";
    /** Lcom/google/android/material/card/MaterialCardViewHelper; */
    public Object cardViewHelper;
    public boolean checked;
    public boolean dragged;
    public boolean isParentCardViewDoneInitializing;
    /** Lcom/google/android/material/card/MaterialCardView$OnCheckedChangeListener; */
    public Object onCheckedChangeListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x101009f;
        o0 = new int[] {i0};
        api.com.google.android.material.card.MaterialCardView.CHECKABLE_STATE_SET = o0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.com.google.android.material.card.MaterialCardView.CHECKED_STATE_SET = o0;
        i0 = api.com.google.android.material.R$attr.state_dragged;
        o0 = new int[] {i0};
        api.com.google.android.material.card.MaterialCardView.DRAGGED_STATE_SET = o0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_CardView;
        api.com.google.android.material.card.MaterialCardView.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.card.MaterialCardView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialCardViewStyle;
        ((api.com.google.android.material.card.MaterialCardView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        i6 = api.com.google.android.material.card.MaterialCardView.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i6);
        ((api.androidx.cardview.widget.CardView) self).$init(arg1, arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.card.MaterialCardView) self).checked = iA1;
        ((api.com.google.android.material.card.MaterialCardView) self).dragged = iA1;
        i0 = 1;
        ((api.com.google.android.material.card.MaterialCardView) self).isParentCardViewDoneInitializing = i0;
        o0 = ((api.android.view.View) self).getContext();
        o2 = api.com.google.android.material.R$styleable.MaterialCardView;
        o5 = new int[iA1];
        o1 = arg2;
        i3 = arg3;
        i4 = i6;
        arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
        o0 = api.com.google.android.material.card.MaterialCardViewHelper.$allocate();
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).$init(self, arg2, arg3, i6);
        ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper = o0;
        arg2 = ((api.androidx.cardview.widget.CardView) self).$parent$getCardBackgroundColor();
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCardBackgroundColor(arg2);
        iA2 = ((api.androidx.cardview.widget.CardView) self).$parent$getContentPaddingLeft();
        arg3 = ((api.androidx.cardview.widget.CardView) self).$parent$getContentPaddingTop();
        i1 = ((api.androidx.cardview.widget.CardView) self).$parent$getContentPaddingRight();
        i2 = ((api.androidx.cardview.widget.CardView) self).$parent$getContentPaddingBottom();
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setUserContentPadding(iA2, arg3, i1, i2);
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).loadFromAttributes(arg1);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** access$001(Lcom/google/android/material/card/MaterialCardView;)F */
    public static float access$001(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardView) arg1).$parent$getRadius());
        return Float.intBitsToFloat(iA0);
    }

    /** forceRippleRedrawIfNeeded()V */
    public static void forceRippleRedrawIfNeeded(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).forceRippleRedraw();
        return;
    }

    /** getBoundsAsRectF()Landroid/graphics/RectF; */
    public static Object getBoundsAsRectF(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        o1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) o1).getBackground();
        o1 = ((api.android.graphics.drawable.Drawable) o1).getBounds();
        ((api.android.graphics.RectF) o0).set$2(o1);
        return o0;
    }

    /** getCardBackgroundColor()Landroid/content/res/ColorStateList; */
    public static Object getCardBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCardBackgroundColor();
        return o0;
    }

    /** getCardForegroundColor()Landroid/content/res/ColorStateList; */
    public static Object getCardForegroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCardForegroundColor();
        return o0;
    }

    /** getCardViewRadius()F */
    public static float getCardViewRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(api.com.google.android.material.card.MaterialCardView.access$001(self));
        return Float.intBitsToFloat(i0);
    }

    /** getCheckedIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIcon();
        return o0;
    }

    /** getCheckedIconGravity()I */
    public static int getCheckedIconGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIconGravity();
        return i0;
    }

    /** getCheckedIconMargin()I */
    public static int getCheckedIconMargin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIconMargin();
        return i0;
    }

    /** getCheckedIconSize()I */
    public static int getCheckedIconSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIconSize();
        return i0;
    }

    /** getCheckedIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCheckedIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIconTint();
        return o0;
    }

    /** getContentPaddingBottom()I */
    public static int getContentPaddingBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getUserContentPadding();
        i0 = ((api.android.graphics.Rect) o0).bottom;
        return i0;
    }

    /** getContentPaddingLeft()I */
    public static int getContentPaddingLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getUserContentPadding();
        i0 = ((api.android.graphics.Rect) o0).left;
        return i0;
    }

    /** getContentPaddingRight()I */
    public static int getContentPaddingRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getUserContentPadding();
        i0 = ((api.android.graphics.Rect) o0).right;
        return i0;
    }

    /** getContentPaddingTop()I */
    public static int getContentPaddingTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getUserContentPadding();
        i0 = ((api.android.graphics.Rect) o0).top;
        return i0;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) o0).getProgress());
        return Float.intBitsToFloat(i0);
    }

    /** getRadius()F */
    public static float getRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCornerRadius());
        return Float.intBitsToFloat(i0);
    }

    /** getRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getRippleColor();
        return o0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getShapeAppearanceModel();
        return o0;
    }

    /** getStrokeColor()I */
    public static int getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getStrokeColor();
        return i0;
    }

    /** getStrokeColorStateList()Landroid/content/res/ColorStateList; */
    public static Object getStrokeColorStateList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getStrokeColorStateList();
        return o0;
    }

    /** getStrokeWidth()I */
    public static int getStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getStrokeWidth();
        return i0;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).isCheckable();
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

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardView) self).checked;
        return i0;
    }

    /** isDragged()Z */
    public static int isDragged(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardView) self).dragged;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getBackground();
        api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(self, o0);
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
                    arg1 = arg1 + 3;
                    oA1 = ((api.android.view.View) self).$parent$onCreateDrawableState(arg1);
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).isCheckable();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.card.MaterialCardView.CHECKABLE_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.google.android.material.card.MaterialCardView.CHECKED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 4:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).isDragged();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.google.android.material.card.MaterialCardView.DRAGGED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 6:
                    return oA1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = "androidx.cardview.widget.CardView";
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        i0 = ((api.com.google.android.material.card.MaterialCardView) self).isChecked();
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setChecked(i0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = "androidx.cardview.widget.CardView";
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
        i0 = ((api.com.google.android.material.card.MaterialCardView) self).isCheckable();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setCheckable(i0);
        i0 = ((api.android.view.View) self).isClickable();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClickable(i0);
        i0 = ((api.com.google.android.material.card.MaterialCardView) self).isChecked();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setChecked(i0);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        ((api.androidx.cardview.widget.CardView) self).$parent$onMeasure(arg1, arg2);
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        arg2 = ((api.android.view.View) self).getMeasuredWidth();
        i0 = ((api.android.view.View) self).getMeasuredHeight();
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).recalculateCheckedIconPosition(arg2, i0);
        return;
    }

    /** setAncestorContentPadding(IIII)V */
    public static void setAncestorContentPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.cardview.widget.CardView) self).$parent$setContentPadding(arg1, arg2, arg3, arg4);
        return;
    }

    /** setBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardView) self).setBackgroundDrawable(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).isParentCardViewDoneInitializing;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).isBackgroundOverwritten();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "MaterialCardView";
                    o1 = "Setting a custom background is not supported.";
                    api.android.util.Log.i(o0, o1);
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    i1 = 1;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setBackgroundOverwritten(i1);
                case 3:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setBackgroundInternal(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundInternal(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
        return;
    }

    /** setCardBackgroundColor(I)V */
    public static void setCardBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCardBackgroundColor(oA1);
        return;
    }

    /** setCardBackgroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setCardBackgroundColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCardBackgroundColor(arg1);
        return;
    }

    /** setCardElevation(F)V */
    public static void setCardElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.androidx.cardview.widget.CardView) self).$parent$setCardElevation(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateElevation();
        return;
    }

    /** setCardForegroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setCardForegroundColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCardForegroundColor(arg1);
        return;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckable(arg1);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).checked;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.card.MaterialCardView) self).toggle();
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCheckedIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIcon(arg1);
        return;
    }

    /** setCheckedIconGravity(I)V */
    public static void setCheckedIconGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) o0).getCheckedIconGravity();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconGravity(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconMargin(I)V */
    public static void setCheckedIconMargin(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconMargin(arg1);
        return;
    }

    /** setCheckedIconMarginResource(I)V */
    public static void setCheckedIconMarginResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    o1 = ((api.android.view.View) self).getResources();
                    arg1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(arg1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconMargin(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconResource(I)V */
    public static void setCheckedIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o1 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, arg1);
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIcon(oA1);
        return;
    }

    /** setCheckedIconSize(I)V */
    public static void setCheckedIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconSize(arg1);
        return;
    }

    /** setCheckedIconSizeResource(I)V */
    public static void setCheckedIconSizeResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    o1 = ((api.android.view.View) self).getResources();
                    arg1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(arg1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconSize(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCheckedIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCheckedIconTint(arg1);
        return;
    }

    /** setClickable(Z)V */
    public static void setClickable(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setClickable(arg1);
                    oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateClickable();
                case 2:
                    return;
            }
        }
    }

    /** setContentPadding(IIII)V */
    public static void setContentPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setUserContentPadding(arg1, arg2, arg3, arg4);
        return;
    }

    /** setDragged(Z)V */
    public static void setDragged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).dragged;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.card.MaterialCardView) self).dragged = arg1;
                    ((api.android.view.View) self).refreshDrawableState();
                    ((api.com.google.android.material.card.MaterialCardView) self).forceRippleRedrawIfNeeded();
                    ((api.android.view.View) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setMaxCardElevation(F)V */
    public static void setMaxCardElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.androidx.cardview.widget.CardView) self).$parent$setMaxCardElevation(Float.intBitsToFloat(bits1));
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateInsets();
        return;
    }

    /** setOnCheckedChangeListener(Lcom/google/android/material/card/MaterialCardView$OnCheckedChangeListener;)V */
    public static void setOnCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardView) self).onCheckedChangeListener = arg1;
        return;
    }

    /** setPreventCornerOverlap(Z)V */
    public static void setPreventCornerOverlap(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.cardview.widget.CardView) self).$parent$setPreventCornerOverlap(arg1);
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateInsets();
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateContentPadding();
        return;
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setProgress(Float.intBitsToFloat(bits1));
        return;
    }

    /** setRadius(F)V */
    public static void setRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        ((api.androidx.cardview.widget.CardView) self).$parent$setRadius(Float.intBitsToFloat(bits1));
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setCornerRadius(Float.intBitsToFloat(bits1));
        return;
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setRippleColor(arg1);
        return;
    }

    /** setRippleColorResource(I)V */
    public static void setRippleColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        o1 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o1, arg1);
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setRippleColor(oA1);
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).getBoundsAsRectF();
        i0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).isRoundRect(o0);
        ((api.android.view.View) self).setClipToOutline(i0);
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setShapeAppearanceModel(arg1);
        return;
    }

    /** setStrokeColor(I)V */
    public static void setStrokeColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.card.MaterialCardView) self).setStrokeColor(oA1);
        return;
    }

    /** setStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setStrokeColor(arg1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setStrokeWidth(I)V */
    public static void setStrokeWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setStrokeWidth(arg1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setUseCompatPadding(Z)V */
    public static void setUseCompatPadding(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.cardview.widget.CardView) self).$parent$setUseCompatPadding(arg1);
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateInsets();
        oA1 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
        ((api.com.google.android.material.card.MaterialCardViewHelper) oA1).updateContentPadding();
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).isCheckable();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).isEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.card.MaterialCardView) self).checked;
                    i1 = 1;
                    i0 = i0 ^ i1;
                    ((api.com.google.android.material.card.MaterialCardView) self).checked = i0;
                    ((api.android.view.View) self).refreshDrawableState();
                    ((api.com.google.android.material.card.MaterialCardView) self).forceRippleRedrawIfNeeded();
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).cardViewHelper;
                    i2 = ((api.com.google.android.material.card.MaterialCardView) self).checked;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) o0).setChecked(i2, i1);
                    o0 = ((api.com.google.android.material.card.MaterialCardView) self).onCheckedChangeListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.card.MaterialCardView) self).checked;
                    ((api.com.google.android.material.card.MaterialCardView$OnCheckedChangeListener) o0).onCheckedChanged(self, i1);
                case 4:
                    return;
            }
        }
    }
}
