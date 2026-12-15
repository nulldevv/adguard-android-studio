package lowered.com.google.android.material.textfield;

/** EndCompoundLayout.java (com.google.android.material.textfield.EndCompoundLayout) */
public final class EndCompoundLayout {
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    /** Landroid/widget/EditText; */
    public Object editText;
    /** Landroid/text/TextWatcher; */
    public Object editTextWatcher;
    /** Ljava/util/LinkedHashSet; */
    public Object endIconChangedListeners;
    /** Lcom/google/android/material/textfield/EndCompoundLayout$EndIconDelegates; */
    public Object endIconDelegates;
    /** Landroid/widget/FrameLayout; */
    public Object endIconFrame;
    public int endIconMinSize;
    public int endIconMode;
    /** Landroid/view/View$OnLongClickListener; */
    public Object endIconOnLongClickListener;
    /** Landroid/widget/ImageView$ScaleType; */
    public Object endIconScaleType;
    /** Landroid/content/res/ColorStateList; */
    public Object endIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object endIconTintMode;
    /** Lcom/google/android/material/internal/CheckableImageButton; */
    public Object endIconView;
    /** Landroid/view/View$OnLongClickListener; */
    public Object errorIconOnLongClickListener;
    /** Landroid/content/res/ColorStateList; */
    public Object errorIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object errorIconTintMode;
    /** Lcom/google/android/material/internal/CheckableImageButton; */
    public Object errorIconView;
    public boolean hintExpanded;
    /** Lcom/google/android/material/textfield/TextInputLayout$OnEditTextAttachedListener; */
    public Object onEditTextAttachedListener;
    /** Ljava/lang/CharSequence; */
    public Object suffixText;
    /** Landroid/widget/TextView; */
    public Object suffixTextView;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object textInputLayout;
    /** Landroidx/core/view/accessibility/AccessibilityManagerCompat$TouchExplorationStateChangeListener; */
    public Object touchExplorationStateChangeListener;

    /** <init>(Lcom/google/android/material/textfield/TextInputLayout;Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.LinearLayout) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode = i0;
        o1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o1).$init();
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconChangedListeners = o1;
        o1 = api.com.google.android.material.textfield.EndCompoundLayout$1.$allocate();
        ((api.com.google.android.material.textfield.EndCompoundLayout$1) o1).$init(self);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).editTextWatcher = o1;
        o1 = api.com.google.android.material.textfield.EndCompoundLayout$2.$allocate();
        ((api.com.google.android.material.textfield.EndCompoundLayout$2) o1).$init(self);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).onEditTextAttachedListener = o1;
        o2 = ((api.android.view.View) self).getContext();
        o3 = "accessibility";
        o2 = ((api.android.content.Context) o2).getSystemService(o3);
        o2 = bridge.Runtime.cast(o2, api.android.view.accessibility.AccessibilityManager.class);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).accessibilityManager = o2;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout = arg1;
        i2 = 8;
        ((api.android.view.View) self).setVisibility(i2);
        ((api.android.widget.LinearLayout) self).setOrientation(i0);
        o0 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i3 = 0x800005;
        i4 = -2;
        i5 = -1;
        ((api.android.widget.FrameLayout$LayoutParams) o0).$init(i4, i5, i3);
        ((api.android.view.View) self).setLayoutParams(o0);
        o0 = api.android.widget.FrameLayout.$allocate();
        o3 = ((api.android.view.View) self).getContext();
        ((api.android.widget.FrameLayout) o0).$init(o3);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconFrame = o0;
        ((api.android.view.View) o0).setVisibility(i2);
        o2 = api.android.widget.LinearLayout$LayoutParams.$allocate();
        ((api.android.widget.LinearLayout$LayoutParams) o2).$init(i4, i5);
        ((api.android.view.View) o0).setLayoutParams(o2);
        o2 = ((api.android.view.View) self).getContext();
        o2 = api.android.view.LayoutInflater.from(o2);
        i3 = api.com.google.android.material.R$id.text_input_error_icon;
        o3 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).createIconView(self, o2, i3);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView = o3;
        i4 = api.com.google.android.material.R$id.text_input_end_icon;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).createIconView(o0, o2, i4);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView = o2;
        o4 = api.com.google.android.material.textfield.EndCompoundLayout$EndIconDelegates.$allocate();
        ((api.com.google.android.material.textfield.EndCompoundLayout$EndIconDelegates) o4).$init(self, arg2);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconDelegates = o4;
        o4 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
        o5 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.AppCompatTextView) o4).$init(o5);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView = o4;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).initErrorIconView(arg2);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).initEndIconView(arg2);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).initSuffixTextView(arg2);
        ((api.android.view.ViewGroup) o0).addView(o2);
        ((api.android.view.ViewGroup) self).addView(o4);
        ((api.android.view.ViewGroup) self).addView(o0);
        ((api.android.view.ViewGroup) self).addView(o3);
        ((api.com.google.android.material.textfield.TextInputLayout) arg1).addOnEditTextAttachedListener(o1);
        arg1 = api.com.google.android.material.textfield.EndCompoundLayout$3.$allocate();
        ((api.com.google.android.material.textfield.EndCompoundLayout$3) arg1).$init(self);
        ((api.android.view.View) self).addOnAttachStateChangeListener(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/textfield/EndCompoundLayout;)Landroid/widget/EditText; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).editText;
        return arg1;
    }

    /** access$002(Lcom/google/android/material/textfield/EndCompoundLayout;Landroid/widget/EditText;)Landroid/widget/EditText; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).editText = arg2;
        return arg2;
    }

    /** access$100(Lcom/google/android/material/textfield/EndCompoundLayout;)Landroid/text/TextWatcher; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).editTextWatcher;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/textfield/EndCompoundLayout;Lcom/google/android/material/textfield/EndIconDelegate;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).setOnFocusChangeListenersIfNeeded(arg2);
        return;
    }

    /** access$300(Lcom/google/android/material/textfield/EndCompoundLayout;)V */
    public static void access$300(Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).addTouchExplorationStateChangeListenerIfNeeded();
        return;
    }

    /** access$400(Lcom/google/android/material/textfield/EndCompoundLayout;)V */
    public static void access$400(Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout) arg1).removeTouchExplorationStateChangeListenerIfNeeded();
        return;
    }

    /** addTouchExplorationStateChangeListenerIfNeeded()V */
    public static void addTouchExplorationStateChangeListenerIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).touchExplorationStateChangeListener;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).accessibilityManager;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(self);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).accessibilityManager;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).touchExplorationStateChangeListener;
                    api.androidx.core.view.accessibility.AccessibilityManagerCompat.addTouchExplorationStateChangeListener(o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** createIconView(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;I)Lcom/google/android/material/internal/CheckableImageButton; */
    public static Object createIconView(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$layout.design_text_input_end_icon;
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.android.view.LayoutInflater) arg2).inflate(i0, arg1, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.CheckableImageButton.class);
                    ((api.android.view.View) arg1).setId(arg3);
                    api.com.google.android.material.textfield.IconHelper.setCompatRippleBackgroundIfNeeded(arg1);
                    arg2 = ((api.android.view.View) self).getContext();
                    iA2 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast1_3(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg1).getLayoutParams();
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewGroup$MarginLayoutParams.class);
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginStart(arg2, i1);
                case 2:
                    return arg1;
            }
        }
    }

    /** dispatchOnEndIconChanged(I)V */
    public static void dispatchOnEndIconChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconChangedListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.textfield.TextInputLayout$OnEndIconChangedListener.class);
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    ((api.com.google.android.material.textfield.TextInputLayout$OnEndIconChangedListener) o1).onEndIconChanged(o2, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getIconResId(Lcom/google/android/material/textfield/EndIconDelegate;)I */
    public static int getIconResId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconDelegates;
                    i0 = api.com.google.android.material.textfield.EndCompoundLayout$EndIconDelegates.access$500(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getIconDrawableResId();
                case 2:
                    return i0;
            }
        }
    }

    /** initEndIconView(Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initEndIconView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleEnabled;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconTint;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    i3 = api.com.google.android.material.R$styleable.TextInputLayout_endIconTint;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o0, arg1, i3);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList = o0;
                case 3:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    o0 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i0, o1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode = o0;
                case 5:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i3);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconMode(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconContentDescription;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconContentDescription;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconContentDescription(o0);
                case 8:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconCheckable;
                    i1 = 1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconCheckable(i0);
                    block = 15; continue;
                case 9:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleEnabled;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 15; continue; }
                case 10:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleTint;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.android.view.View) self).getContext();
                    i4 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleTint;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o0, arg1, i4);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList = o0;
                case 12:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    o0 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i0, o1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode = o0;
                case 14:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleEnabled;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i3);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconMode(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_passwordToggleContentDescription;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconContentDescription(o0);
                case 15:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconMinSize;
                    o1 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.mtrl_min_touch_target_size;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i3);
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconMinSize(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconScaleType;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_endIconScaleType;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    arg1 = api.com.google.android.material.textfield.IconHelper.convertScaleType(iA1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconScaleType(arg1);
                case 17:
                    return;
            }
        }
    }

    /** initErrorIconView(Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initErrorIconView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconTint;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconTint;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o0, arg1, i1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList = o0;
                case 2:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconTintMode;
                    i1 = -1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i1);
                    i1 = 0;
                    o1 = null;
                    o0 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i0, o1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintMode = o0;
                case 4:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconDrawable;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_errorIconDrawable;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i0);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setErrorIconDrawable(arg1);
                case 6:
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.com.google.android.material.R$string.error_icon_content_description;
                    o0 = ((api.android.content.res.Resources) o0).getText(i1);
                    ((api.android.view.View) arg1).setContentDescription(o0);
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    i0 = 2;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, i0);
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setClickable(i0);
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    ((api.com.google.android.material.internal.CheckableImageButton) arg1).setPressable(i0);
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    ((api.android.view.View) arg1).setFocusable(i0);
                    return;
            }
        }
    }

    /** initSuffixTextView(Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initSuffixTextView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    i1 = api.com.google.android.material.R$id.textinput_suffix_text;
                    ((api.android.view.View) o0).setId(i1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    o1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i2 = -2;
                    i3 = 0x42a00000;
                    ((api.android.widget.LinearLayout$LayoutParams) o1).$init(i2, i2, Float.intBitsToFloat(i3));
                    ((api.android.view.View) o0).setLayoutParams(o1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    i1 = 1;
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(o0, i1);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_suffixTextAppearance;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setSuffixTextAppearance(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_suffixTextColor;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_suffixTextColor;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColorStateList(i0);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setSuffixTextColor(o0);
                case 2:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_suffixText;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setSuffixText(arg1);
                    return;
            }
        }
    }

    /** removeTouchExplorationStateChangeListenerIfNeeded()V */
    public static void removeTouchExplorationStateChangeListenerIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).touchExplorationStateChangeListener;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).accessibilityManager;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    api.androidx.core.view.accessibility.AccessibilityManagerCompat.removeTouchExplorationStateChangeListener(o1, o0);
                case 3:
                    return;
            }
        }
    }

    /** setOnFocusChangeListenersIfNeeded(Lcom/google/android/material/textfield/EndIconDelegate;)V */
    public static void setOnFocusChangeListenersIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).editText;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getOnEditTextFocusChangeListener();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).editText;
                    o1 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getOnEditTextFocusChangeListener();
                    ((api.android.view.View) o0).setOnFocusChangeListener(o1);
                case 4:
                    o0 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getOnIconViewFocusChangeListener();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    arg1 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getOnIconViewFocusChangeListener();
                    ((api.android.view.View) o0).setOnFocusChangeListener(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setUpDelegate(Lcom/google/android/material/textfield/EndIconDelegate;)V */
    public static void setUpDelegate(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.EndIconDelegate) arg1).setUp();
        arg1 = ((api.com.google.android.material.textfield.EndIconDelegate) arg1).getTouchExplorationStateChangeListener();
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).touchExplorationStateChangeListener = arg1;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).addTouchExplorationStateChangeListenerIfNeeded();
        return;
    }

    /** tearDownDelegate(Lcom/google/android/material/textfield/EndIconDelegate;)V */
    public static void tearDownDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).removeTouchExplorationStateChangeListenerIfNeeded();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).touchExplorationStateChangeListener = o0;
        ((api.com.google.android.material.textfield.EndIconDelegate) arg1).tearDown();
        return;
    }

    /** tintEndIconOnError(Z)V */
    public static void tintEndIconOnError(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDrawable();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDrawable();
                    oA1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(oA1);
                    oA1 = ((api.android.graphics.drawable.Drawable) oA1).mutate();
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).getErrorCurrentTextColors();
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(oA1, i0);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(oA1);
                    block = 4; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(oA1, o0, o1, o2);
                case 4:
                    return;
            }
        }
    }

    /** updateEndLayoutVisibility()V */
    public static void updateEndLayoutVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconFrame;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i1 = ((api.android.view.View) o1).getVisibility();
                    i2 = 8;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isErrorIconVisible();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixText;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).hintExpanded;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i0 = i3;
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    i1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isEndIconVisible();
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isErrorIconVisible();
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i2 = i3;
                case 12:
                    ((api.android.view.View) self).setVisibility(i2);
                    return;
            }
        }
    }

    /** updateErrorIconVisibility()V */
    public static void updateErrorIconVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getErrorIconDrawable();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).isErrorEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).shouldShowError();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = 8;
                case 8:
                    ((api.android.view.View) o2).setVisibility(i1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateEndLayoutVisibility();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateSuffixTextViewPadding();
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).hasEndIcon();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateDummyDrawables();
                case 10:
                    return;
            }
        }
    }

    /** updateSuffixTextVisibility()V */
    public static void updateSuffixTextVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixText;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).hintExpanded;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                    block = 4; continue;
                case 3:
                    i1 = 8;
                case 4:
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDelegate();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    ((api.com.google.android.material.textfield.EndIconDelegate) o0).onSuffixVisibilityChanged(i2);
                case 8:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateEndLayoutVisibility();
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateDummyDrawables();
                    return;
            }
        }
    }

    /** addOnEndIconChangedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEndIconChangedListener;)V */
    public static void addOnEndIconChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconChangedListeners;
        ((api.java.util.AbstractCollection) o0).add(arg1);
        return;
    }

    /** checkEndIcon()V */
    public static void checkEndIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.android.view.View) o0).performClick();
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.android.view.View) o0).jumpDrawablesToCurrentState();
        return;
    }

    /** clearOnEndIconChangedListeners()V */
    public static void clearOnEndIconChangedListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconChangedListeners;
        ((api.java.util.AbstractCollection) o0).clear();
        return;
    }

    /** getCurrentEndIconView()Lcom/google/android/material/internal/CheckableImageButton; */
    public static Object getCurrentEndIconView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isErrorIconVisible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    return o0;
                case 2:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).hasEndIcon();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isEndIconVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    return o0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getEndIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getEndIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o0 = ((api.android.view.View) o0).getContentDescription();
        return o0;
    }

    /** getEndIconDelegate()Lcom/google/android/material/textfield/EndIconDelegate; */
    public static Object getEndIconDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconDelegates;
        i1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout$EndIconDelegates) o0).get(i1);
        return o0;
    }

    /** getEndIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getEndIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o0 = ((api.android.widget.ImageView) o0).getDrawable();
        return o0;
    }

    /** getEndIconMinSize()I */
    public static int getEndIconMinSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMinSize;
        return i0;
    }

    /** getEndIconMode()I */
    public static int getEndIconMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
        return i0;
    }

    /** getEndIconScaleType()Landroid/widget/ImageView$ScaleType; */
    public static Object getEndIconScaleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconScaleType;
        return o0;
    }

    /** getEndIconView()Lcom/google/android/material/internal/CheckableImageButton; */
    public static Object getEndIconView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        return o0;
    }

    /** getErrorIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getErrorIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        o0 = ((api.android.widget.ImageView) o0).getDrawable();
        return o0;
    }

    /** getPasswordVisibilityToggleContentDescription()Ljava/lang/CharSequence; */
    public static Object getPasswordVisibilityToggleContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o0 = ((api.android.view.View) o0).getContentDescription();
        return o0;
    }

    /** getPasswordVisibilityToggleDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getPasswordVisibilityToggleDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o0 = ((api.android.widget.ImageView) o0).getDrawable();
        return o0;
    }

    /** getSuffixText()Ljava/lang/CharSequence; */
    public static Object getSuffixText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixText;
        return o0;
    }

    /** getSuffixTextColor()Landroid/content/res/ColorStateList; */
    public static Object getSuffixTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
        o0 = ((api.android.widget.TextView) o0).getTextColors();
        return o0;
    }

    /** getSuffixTextView()Landroid/widget/TextView; */
    public static Object getSuffixTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
        return o0;
    }

    /** hasEndIcon()Z */
    public static int hasEndIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isEndIconCheckable()Z */
    public static int isEndIconCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) o0).isCheckable();
        return i0;
    }

    /** isEndIconChecked()Z */
    public static int isEndIconChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).hasEndIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i0 = ((api.com.google.android.material.internal.CheckableImageButton) o0).isChecked();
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

    /** isEndIconVisible()Z */
    public static int isEndIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconFrame;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 3; continue; }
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

    /** isErrorIconVisible()Z */
    public static int isErrorIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isPasswordVisibilityToggleEnabled()Z */
    public static int isPasswordVisibilityToggleEnabled(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** onHintStateChanged(Z)V */
    public static void onHintStateChanged(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).hintExpanded = arg1;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateSuffixTextVisibility();
        return;
    }

    /** onTextInputBoxStateUpdated()V */
    public static void onTextInputBoxStateUpdated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateErrorIconVisibility();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshErrorIconDrawableState();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshEndIconDrawableState();
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDelegate();
                    i0 = ((api.com.google.android.material.textfield.EndIconDelegate) o0).shouldTintIconOnError();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).shouldShowError();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).tintEndIconOnError(i0);
                case 2:
                    return;
            }
        }
    }

    /** refreshEndIconDrawableState()V */
    public static void refreshEndIconDrawableState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
        api.com.google.android.material.textfield.IconHelper.refreshIconDrawableState(o0, o1, o2);
        return;
    }

    /** refreshErrorIconDrawableState()V */
    public static void refreshErrorIconDrawableState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList;
        api.com.google.android.material.textfield.IconHelper.refreshIconDrawableState(o0, o1, o2);
        return;
    }

    /** refreshIconState(Z)V */
    public static void refreshIconState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDelegate();
                    i1 = ((api.com.google.android.material.textfield.EndIconDelegate) o0).isIconCheckable();
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i1 = ((api.com.google.android.material.internal.CheckableImageButton) o1).isChecked();
                    i3 = ((api.com.google.android.material.textfield.EndIconDelegate) o0).isIconChecked();
                    if (i1 == i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i1 = i1 ^ i2;
                    ((api.com.google.android.material.internal.CheckableImageButton) o3).setChecked(i1);
                    i1 = i2;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    i3 = ((api.com.google.android.material.textfield.EndIconDelegate) o0).isIconActivable();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    i3 = ((api.android.view.View) o3).isActivated();
                    i0 = ((api.com.google.android.material.textfield.EndIconDelegate) o0).isIconActivated();
                    if (i3 == i0) { block = 7; continue; }
                case 6:
                    i0 = i3 ^ 1;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconActivated(i0);
                    block = 8; continue;
                case 7:
                    i2 = i1;
                case 8:
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshEndIconDrawableState();
                case 11:
                    return;
            }
        }
    }

    /** removeOnEndIconChangedListener(Lcom/google/android/material/textfield/TextInputLayout$OnEndIconChangedListener;)V */
    public static void removeOnEndIconChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconChangedListeners;
        ((api.java.util.AbstractCollection) o0).remove(arg1);
        return;
    }

    /** setEndIconActivated(Z)V */
    public static void setEndIconActivated(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.android.view.View) o0).setActivated(arg1);
        return;
    }

    /** setEndIconCheckable(Z)V */
    public static void setEndIconCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.com.google.android.material.internal.CheckableImageButton) o0).setCheckable(arg1);
        return;
    }

    /** setEndIconContentDescription(I)V */
    public static void setEndIconContentDescription(Object self, int arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconContentDescription(oA1);
                    return;
            }
        }
    }

    /** setEndIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setEndIconContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconContentDescription();
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconDrawable(I)V */
    public static void setEndIconDrawable(Object self, int arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconDrawable(oA1);
                    return;
            }
        }
    }

    /** setEndIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setEndIconDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(arg1, o0, o1, o2);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshEndIconDrawableState();
                case 2:
                    return;
            }
        }
    }

    /** setEndIconMinSize(I)V */
    public static void setEndIconMinSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMinSize;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMinSize = arg1;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    api.com.google.android.material.textfield.IconHelper.setIconMinSize(o0, arg1);
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    api.com.google.android.material.textfield.IconHelper.setIconMinSize(o0, arg1);
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "endIconSize cannot be less than 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setEndIconMode(I)V */
    public static void setEndIconMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDelegate();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).tearDownDelegate(o0);
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode = arg1;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).dispatchOnEndIconChanged(i0);
                    i0 = 1;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i1 = i0;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconVisible(i1);
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getEndIconDelegate();
                    i2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).getIconResId(o1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconDrawable(i2);
                    i2 = ((api.com.google.android.material.textfield.EndIconDelegate) o1).getIconContentDescriptionResId();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconContentDescription(i2);
                    i2 = ((api.com.google.android.material.textfield.EndIconDelegate) o1).isIconCheckable();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconCheckable(i2);
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) o2).getBoxBackgroundMode();
                    i2 = ((api.com.google.android.material.textfield.EndIconDelegate) o1).isBoxBackgroundModeSupported(i2);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setUpDelegate(o1);
                    oA1 = ((api.com.google.android.material.textfield.EndIconDelegate) o1).getOnIconClickListener();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconOnClickListener(oA1);
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).editText;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.textfield.EndIconDelegate) o1).onEditTextAttached(oA1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setOnFocusChangeListenersIfNeeded(o1);
                case 8:
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
                    o3 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(oA1, o1, o2, o3);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshIconState(i0);
                    return;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The current box background mode ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    i2 = ((api.com.google.android.material.textfield.TextInputLayout) o2).getBoxBackgroundMode();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " is not supported by the end icon mode ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setEndIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setEndIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconOnLongClickListener;
        api.com.google.android.material.textfield.IconHelper.setIconOnClickListener(o0, arg1, o1);
        return;
    }

    /** setEndIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setEndIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconOnLongClickListener = arg1;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        api.com.google.android.material.textfield.IconHelper.setIconOnLongClickListener(o0, arg1);
        return;
    }

    /** setEndIconScaleType(Landroid/widget/ImageView$ScaleType;)V */
    public static void setEndIconScaleType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconScaleType = arg1;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        api.com.google.android.material.textfield.IconHelper.setIconScaleType(o0, arg1);
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        api.com.google.android.material.textfield.IconHelper.setIconScaleType(o0, arg1);
        return;
    }

    /** setEndIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setEndIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList = arg1;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setEndIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode = arg1;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, o2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconVisible(Z)V */
    public static void setEndIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isEndIconVisible();
                    if (i0 == arg1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                case 4:
                    ((api.android.view.View) o0).setVisibility(arg1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateEndLayoutVisibility();
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateSuffixTextViewPadding();
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    ((api.com.google.android.material.textfield.TextInputLayout) oA1).updateDummyDrawables();
                case 5:
                    return;
            }
        }
    }

    /** setErrorIconDrawable(I)V */
    public static void setErrorIconDrawable(Object self, int arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setErrorIconDrawable(oA1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).refreshErrorIconDrawableState();
                    return;
            }
        }
    }

    /** setErrorIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setErrorIconDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(arg1);
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateErrorIconVisibility();
        arg1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintMode;
        api.com.google.android.material.textfield.IconHelper.applyIconTint(arg1, o0, o1, o2);
        return;
    }

    /** setErrorIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setErrorIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconOnLongClickListener;
        api.com.google.android.material.textfield.IconHelper.setIconOnClickListener(o0, arg1, o1);
        return;
    }

    /** setErrorIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setErrorIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconOnLongClickListener = arg1;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
        api.com.google.android.material.textfield.IconHelper.setIconOnLongClickListener(o0, arg1);
        return;
    }

    /** setErrorIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setErrorIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList = arg1;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** setErrorIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setErrorIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintMode = arg1;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconView;
                    o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).errorIconTintList;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, o2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setPasswordVisibilityToggleContentDescription(I)V */
    public static void setPasswordVisibilityToggleContentDescription(Object self, int arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setPasswordVisibilityToggleContentDescription(oA1);
                    return;
            }
        }
    }

    /** setPasswordVisibilityToggleContentDescription(Ljava/lang/CharSequence;)V */
    public static void setPasswordVisibilityToggleContentDescription$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.android.view.View) o0).setContentDescription(arg1);
        return;
    }

    /** setPasswordVisibilityToggleDrawable(I)V */
    public static void setPasswordVisibilityToggleDrawable(Object self, int arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setPasswordVisibilityToggleDrawable(oA1);
                    return;
            }
        }
    }

    /** setPasswordVisibilityToggleDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setPasswordVisibilityToggleDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(arg1);
        return;
    }

    /** setPasswordVisibilityToggleEnabled(Z)V */
    public static void setPasswordVisibilityToggleEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconMode(i1);
                    block = 5; continue;
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).setEndIconMode(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setPasswordVisibilityToggleTintList(Landroid/content/res/ColorStateList;)V */
    public static void setPasswordVisibilityToggleTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList = arg1;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode;
        api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, arg1, o2);
        return;
    }

    /** setPasswordVisibilityToggleTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setPasswordVisibilityToggleTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintMode = arg1;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
        o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
        o2 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconTintList;
        api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, o2, arg1);
        return;
    }

    /** setSuffixText(Ljava/lang/CharSequence;)V */
    public static void setSuffixText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixText = o0;
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    ((api.com.google.android.material.textfield.EndCompoundLayout) self).updateSuffixTextVisibility();
                    return;
            }
        }
    }

    /** setSuffixTextAppearance(I)V */
    public static void setSuffixTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
        api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
        return;
    }

    /** setSuffixTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setSuffixTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return;
    }

    /** togglePasswordVisibilityToggle(Z)V */
    public static void togglePasswordVisibilityToggle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconMode;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    ((api.android.view.View) o0).performClick();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).endIconView;
                    ((api.android.view.View) oA1).jumpDrawablesToCurrentState();
                case 3:
                    return;
            }
        }
    }

    /** updateSuffixTextViewPadding()V */
    public static void updateSuffixTextViewPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).editText;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isEndIconVisible();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).isErrorIconVisible();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).editText;
                    i0 = api.androidx.core.view.ViewCompat.getPaddingEnd(o0);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).suffixTextView;
                    o2 = ((api.android.view.View) self).getContext();
                    o2 = ((api.android.content.Context) o2).getResources();
                    i3 = api.com.google.android.material.R$dimen.material_input_text_to_prefix_suffix_padding;
                    i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i3);
                    o3 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o3 = ((api.com.google.android.material.textfield.TextInputLayout) o3).editText;
                    i3 = ((api.android.view.View) o3).getPaddingTop();
                    o4 = ((api.com.google.android.material.textfield.EndCompoundLayout) self).textInputLayout;
                    o4 = ((api.com.google.android.material.textfield.TextInputLayout) o4).editText;
                    i4 = ((api.android.view.View) o4).getPaddingBottom();
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o1, i2, i3, i0, i4);
                    return;
            }
        }
    }
}
