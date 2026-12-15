package lowered.com.google.android.material.textfield;

/** MaterialAutoCompleteTextView.java (com.google.android.material.textfield.MaterialAutoCompleteTextView) */
public final class MaterialAutoCompleteTextView {
    public static final int MAX_ITEMS_MEASURED = 15;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    /** Landroidx/appcompat/widget/ListPopupWindow; */
    public Object modalListPopup;
    public float popupElevation;
    public int simpleItemLayout;
    public int simpleItemSelectedColor;
    /** Landroid/content/res/ColorStateList; */
    public Object simpleItemSelectedRippleColor;
    /** Landroid/graphics/Rect; */
    public Object tempRect;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.autoCompleteTextViewStyle;
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).$init(arg1, arg2, arg3);
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).tempRect = arg1;
                    arg1 = ((api.android.view.View) self).getContext();
                    o3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView;
                    i5 = api.com.google.android.material.R$style.Widget_AppCompat_AutoCompleteTextView;
                    o6 = new int[i0];
                    o1 = arg1;
                    o2 = arg2;
                    i4 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_android_inputType;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_android_inputType;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getInt(arg3, i0);
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    arg3 = 0;
                    oA3 = null;
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).setKeyListener(oA3);
                case 3:
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_simpleItemLayout;
                    i1 = api.com.google.android.material.R$layout.mtrl_auto_complete_simple_item;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i1);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemLayout = arg3;
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_android_popupElevation;
                    i1 = api.com.google.android.material.R$dimen.mtrl_exposed_dropdown_menu_popup_elevation;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelOffset(arg3, i1);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).popupElevation = Float.intBitsToFloat(arg3);
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_simpleItemSelectedColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getColor(arg3, i0);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedColor = arg3;
                    arg3 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedRippleColor = oA3;
                    oA3 = "accessibility";
                    oA3 = ((api.android.content.Context) arg1).getSystemService(oA3);
                    oA3 = bridge.Runtime.cast(oA3, api.android.view.accessibility.AccessibilityManager.class);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).accessibilityManager = oA3;
                    oA3 = api.androidx.appcompat.widget.ListPopupWindow.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).$init(arg1);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup = oA3;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).setModal(iA1);
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).setAnchorView(self);
                    iA1 = 2;
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).setInputMethodMode(iA1);
                    arg1 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).setAdapter(arg1);
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1.$allocate();
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) arg1).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA3).setOnItemClickListener(arg1);
                    iA1 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_simpleItems;
                    iA1 = ((api.android.content.res.TypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.com.google.android.material.R$styleable.MaterialAutoCompleteTextView_simpleItems;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getResourceId(iA1, i0);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).setSimpleItems(iA1);
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;)Landroidx/appcompat/widget/ListPopupWindow; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) arg1).modalListPopup;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;Ljava/lang/Object;)V */
    public static void access$100(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) arg1).updateText(arg2);
        return;
    }

    /** access$200(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) arg1).simpleItemSelectedColor;
        return iA0;
    }

    /** access$300(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;)Landroid/content/res/ColorStateList; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) arg1).simpleItemSelectedRippleColor;
        return arg1;
    }

    /** findTextInputLayoutAncestor()Lcom/google/android/material/textfield/TextInputLayout; */
    public static Object findTextInputLayoutAncestor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.com.google.android.material.textfield.TextInputLayout ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.textfield.TextInputLayout.class);
                    return o0;
                case 4:
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 1; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** isTouchExplorationEnabled()Z */
    public static int isTouchExplorationEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).accessibilityManager;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isTouchExplorationEnabled();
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

    /** measureContentWidth()I */
    public static int measureContentWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    o1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).findTextInputLayoutAncestor();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    i3 = ((api.android.view.View) self).getMeasuredWidth();
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i2);
                    i4 = ((api.android.view.View) self).getMeasuredHeight();
                    i4 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i2);
                    o5 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
                    i5 = ((api.androidx.appcompat.widget.ListPopupWindow) o5).getSelectedItemPosition();
                    i5 = api.java.lang.Math.max(i2, i5);
                    i6 = ((api.android.widget.Adapter) o0).getCount();
                    i5 = i5 + 15;
                    i5 = api.java.lang.Math.min(i6, i5);
                    i6 = i5 + -15;
                    i6 = api.java.lang.Math.max(i2, i6);
                    i7 = 0;
                    o7 = null;
                    i8 = i6;
                    o9 = o7;
                    i6 = i2;
                case 4:
                    if (i8 >= i5) { block = 10; continue; }
                case 5:
                    i10 = ((api.android.widget.Adapter) o0).getItemViewType(i8);
                    if (i10 == i2) { block = 7; continue; }
                case 6:
                    o9 = o7;
                    i2 = i10;
                case 7:
                    o9 = ((api.android.widget.Adapter) o0).getView(i8, o9, o1);
                    o10 = ((api.android.view.View) o9).getLayoutParams();
                    if (o10 != null) { block = 9; continue; }
                case 8:
                    o10 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i11 = -2;
                    ((api.android.view.ViewGroup$LayoutParams) o10).$init(i11, i11);
                    ((api.android.view.View) o9).setLayoutParams(o10);
                case 9:
                    ((api.android.view.View) o9).measure(i3, i4);
                    i10 = ((api.android.view.View) o9).getMeasuredWidth();
                    i6 = api.java.lang.Math.max(i6, i10);
                    i8 = i8 + 1;
                    block = 4; continue;
                case 10:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).getBackground();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).tempRect;
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(o2);
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).tempRect;
                    i2 = ((api.android.graphics.Rect) o0).left;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i2 = i2 + i0;
                    i6 = i6 + i2;
                case 12:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o1).getEndIconView();
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    i6 = i6 + i0;
                    return i6;
                case 13:
                    return i2;
            }
        }
    }

    /** onInputTypeChanged()V */
    public static void onInputTypeChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).findTextInputLayoutAncestor();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateEditTextBoxBackgroundIfNeeded();
                case 2:
                    return;
            }
        }
    }

    /** updateText(Ljava/lang/Object;)V */
    public static void updateText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.android.widget.AutoCompleteTextView) self).convertSelectionToString(arg1);
        i0 = 0;
        o0 = null;
        ((api.android.widget.AutoCompleteTextView) self).setText(arg1, i0);
        return;
    }

    /** dismissDropDown()V */
    public static void dismissDropDown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).isTouchExplorationEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
                    block = 3; continue;
                case 2:
                    ((api.android.widget.AutoCompleteTextView) self).$parent$dismissDropDown();
                case 3:
                    return;
            }
        }
    }

    /** getHint()Ljava/lang/CharSequence; */
    public static Object getHint(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).findTextInputLayoutAncestor();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.TextInputLayout) o0).isProvidingHint();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getHint();
                    return o0;
                case 3:
                    o0 = ((api.android.widget.TextView) self).$parent$getHint();
                    return o0;
            }
        }
    }

    /** getPopupElevation()F */
    public static float getPopupElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).popupElevation);
        return Float.intBitsToFloat(i0);
    }

    /** getSimpleItemSelectedColor()I */
    public static int getSimpleItemSelectedColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedColor;
        return i0;
    }

    /** getSimpleItemSelectedRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getSimpleItemSelectedRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedRippleColor;
        return o0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).findTextInputLayoutAncestor();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).isProvidingHint();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.android.widget.TextView) self).$parent$getHint();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i0 = api.com.google.android.material.internal.ManufacturerUtils.isMeizuDevice();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    ((api.android.widget.TextView) self).setHint(o0);
                case 5:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i0 = -2147483648;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) self).getMeasuredWidth();
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).measureContentWidth();
                    arg2 = api.java.lang.Math.max(arg2, i0);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.java.lang.Math.min(arg2, arg1);
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onWindowFocusChanged(Z)V */
    public static void onWindowFocusChanged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).isTouchExplorationEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) self).$parent$onWindowFocusChanged(arg1);
                    return;
            }
        }
    }

    /** setAdapter(Landroid/widget/ListAdapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.widget.AutoCompleteTextView) self).$parent$setAdapter(arg1);
        arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
        o0 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
        ((api.androidx.appcompat.widget.ListPopupWindow) arg1).setAdapter(o0);
        return;
    }

    /** setDropDownBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setDropDownBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.AutoCompleteTextView) self).$parent$setDropDownBackgroundDrawable(arg1);
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setBackgroundDrawable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V */
    public static void setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.widget.AutoCompleteTextView) self).$parent$setOnItemSelectedListener(arg1);
        arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
        o0 = ((api.android.widget.AutoCompleteTextView) self).getOnItemSelectedListener();
        ((api.androidx.appcompat.widget.ListPopupWindow) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** setRawInputType(I)V */
    public static void setRawInputType(Object self, int arg1) throws Throwable {
        ((api.android.widget.TextView) self).$parent$setRawInputType(arg1);
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).onInputTypeChanged();
        return;
    }

    /** setSimpleItemSelectedColor(I)V */
    public static void setSimpleItemSelectedColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedColor = arg1;
                    oA1 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    arg1 = (oA1 instanceof api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter ? 1 : 0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter.class);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) oA1).updateSelectedItemColorStateList();
                case 2:
                    return;
            }
        }
    }

    /** setSimpleItemSelectedRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setSimpleItemSelectedRippleColor(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemSelectedRippleColor = arg1;
                    arg1 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    iA1 = (arg1 instanceof api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.widget.AutoCompleteTextView) self).getAdapter();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter.class);
                    ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) arg1).updateSelectedItemColorStateList();
                case 2:
                    return;
            }
        }
    }

    /** setSimpleItems(I)V */
    public static void setSimpleItems(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getStringArray(arg1);
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).setSimpleItems(oA1);
        return;
    }

    /** setSimpleItems([Ljava/lang/String;)V */
    public static void setSimpleItems$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        i2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).simpleItemLayout;
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) o0).$init(self, o1, i2, arg1);
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).setAdapter(o0);
        return;
    }

    /** showDropDown()V */
    public static void showDropDown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).isTouchExplorationEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView) self).modalListPopup;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).show();
                    block = 3; continue;
                case 2:
                    ((api.android.widget.AutoCompleteTextView) self).$parent$showDropDown();
                case 3:
                    return;
            }
        }
    }
}
