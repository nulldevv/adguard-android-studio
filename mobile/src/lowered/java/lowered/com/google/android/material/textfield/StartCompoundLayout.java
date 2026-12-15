package lowered.com.google.android.material.textfield;

/** StartCompoundLayout.java (com.google.android.material.textfield.StartCompoundLayout) */
public final class StartCompoundLayout {
    public boolean hintExpanded;
    /** Ljava/lang/CharSequence; */
    public Object prefixText;
    /** Landroid/widget/TextView; */
    public Object prefixTextView;
    public int startIconMinSize;
    /** Landroid/view/View$OnLongClickListener; */
    public Object startIconOnLongClickListener;
    /** Landroid/widget/ImageView$ScaleType; */
    public Object startIconScaleType;
    /** Landroid/content/res/ColorStateList; */
    public Object startIconTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object startIconTintMode;
    /** Lcom/google/android/material/internal/CheckableImageButton; */
    public Object startIconView;
    /** Lcom/google/android/material/textfield/TextInputLayout; */
    public Object textInputLayout;

    /** <init>(Lcom/google/android/material/textfield/TextInputLayout;Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.widget.LinearLayout) self).$init(o0);
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout = arg1;
        iA1 = 8;
        ((api.android.view.View) self).setVisibility(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.android.widget.LinearLayout) self).setOrientation(iA1);
        o0 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i1 = -1;
        i2 = 0x800003;
        i3 = -2;
        ((api.android.widget.FrameLayout$LayoutParams) o0).$init(i3, i1, i2);
        ((api.android.view.View) self).setLayoutParams(o0);
        o0 = ((api.android.view.View) self).getContext();
        o0 = api.android.view.LayoutInflater.from(o0);
        i1 = api.com.google.android.material.R$layout.design_text_input_start_icon;
        arg1 = ((api.android.view.LayoutInflater) o0).inflate(i1, self, iA1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.CheckableImageButton.class);
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView = arg1;
        api.com.google.android.material.textfield.IconHelper.setCompatRippleBackgroundIfNeeded(arg1);
        o0 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.appcompat.widget.AppCompatTextView) o0).$init(o1);
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView = o0;
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).initStartIconView(arg2);
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).initPrefixTextView(arg2);
        ((api.android.view.ViewGroup) self).addView(arg1);
        ((api.android.view.ViewGroup) self).addView(o0);
        return;
    }

    /** initPrefixTextView(Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initPrefixTextView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    i1 = api.com.google.android.material.R$id.textinput_prefix_text;
                    ((api.android.view.View) o0).setId(i1);
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    o1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i2 = -2;
                    ((api.android.widget.LinearLayout$LayoutParams) o1).$init(i2, i2);
                    ((api.android.view.View) o0).setLayoutParams(o1);
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    i1 = 1;
                    api.androidx.core.view.ViewCompat.setAccessibilityLiveRegion(o0, i1);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_prefixTextAppearance;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getResourceId(i0, i1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setPrefixTextAppearance(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_prefixTextColor;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_prefixTextColor;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColorStateList(i0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setPrefixTextColor(o0);
                case 2:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_prefixText;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setPrefixText(arg1);
                    return;
            }
        }
    }

    /** initStartIconView(Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void initStartIconView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i0 = api.com.google.android.material.resources.MaterialResources.isFontScaleAtLeast1_3(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.view.MarginLayoutParamsCompat.setMarginEnd(o0, i1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconOnClickListener(o0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconOnLongClickListener(o0);
                    i1 = api.com.google.android.material.R$styleable.TextInputLayout_startIconTint;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.R$styleable.TextInputLayout_startIconTint;
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList$2(o1, arg1, i2);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList = o1;
                case 4:
                    i1 = api.com.google.android.material.R$styleable.TextInputLayout_startIconTintMode;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i1);
                    i2 = -1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = api.com.google.android.material.R$styleable.TextInputLayout_startIconTintMode;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i1, i2);
                    o0 = api.com.google.android.material.internal.ViewUtils.parseTintMode(i1, o0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintMode = o0;
                case 6:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconDrawable;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconDrawable;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconDrawable(o0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconContentDescription;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconContentDescription;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getText(i0);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconContentDescription(o0);
                case 9:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconCheckable;
                    i1 = 1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(i0, i1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconCheckable(i0);
                case 10:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconMinSize;
                    o1 = ((api.android.view.View) self).getResources();
                    i3 = api.com.google.android.material.R$dimen.mtrl_min_touch_target_size;
                    i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i3);
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconMinSize(i0);
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconScaleType;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = api.com.google.android.material.R$styleable.TextInputLayout_startIconScaleType;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i0, i2);
                    arg1 = api.com.google.android.material.textfield.IconHelper.convertScaleType(iA1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconScaleType(arg1);
                case 12:
                    return;
            }
        }
    }

    /** updateVisibility()V */
    public static void updateVisibility(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixText;
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).hintExpanded;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    i3 = ((api.android.view.View) o3).getVisibility();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    ((api.android.view.View) self).setVisibility(i1);
                    o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    ((api.android.view.View) o1).setVisibility(i0);
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
                    ((api.com.google.android.material.textfield.TextInputLayout) o0).updateDummyDrawables();
                    return;
            }
        }
    }

    /** getPrefixText()Ljava/lang/CharSequence; */
    public static Object getPrefixText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixText;
        return o0;
    }

    /** getPrefixTextColor()Landroid/content/res/ColorStateList; */
    public static Object getPrefixTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
        o0 = ((api.android.widget.TextView) o0).getTextColors();
        return o0;
    }

    /** getPrefixTextView()Landroid/widget/TextView; */
    public static Object getPrefixTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
        return o0;
    }

    /** getStartIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getStartIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        o0 = ((api.android.view.View) o0).getContentDescription();
        return o0;
    }

    /** getStartIconDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getStartIconDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        o0 = ((api.android.widget.ImageView) o0).getDrawable();
        return o0;
    }

    /** getStartIconMinSize()I */
    public static int getStartIconMinSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconMinSize;
        return i0;
    }

    /** getStartIconScaleType()Landroid/widget/ImageView$ScaleType; */
    public static Object getStartIconScaleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconScaleType;
        return o0;
    }

    /** isStartIconCheckable()Z */
    public static int isStartIconCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        i0 = ((api.com.google.android.material.internal.CheckableImageButton) o0).isCheckable();
        return i0;
    }

    /** isStartIconVisible()Z */
    public static int isStartIconVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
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

    /** onHintStateChanged(Z)V */
    public static void onHintStateChanged(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).hintExpanded = arg1;
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).updateVisibility();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).updatePrefixTextViewPadding();
        return;
    }

    /** refreshStartIconDrawableState()V */
    public static void refreshStartIconDrawableState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
        o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        o2 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList;
        api.com.google.android.material.textfield.IconHelper.refreshIconDrawableState(o0, o1, o2);
        return;
    }

    /** setPrefixText(Ljava/lang/CharSequence;)V */
    public static void setPrefixText(Object self, Object arg1) throws Throwable {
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
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixText = o0;
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).updateVisibility();
                    return;
            }
        }
    }

    /** setPrefixTextAppearance(I)V */
    public static void setPrefixTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
        api.androidx.core.widget.TextViewCompat.setTextAppearance(o0, arg1);
        return;
    }

    /** setPrefixTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setPrefixTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return;
    }

    /** setStartIconCheckable(Z)V */
    public static void setStartIconCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        ((api.com.google.android.material.internal.CheckableImageButton) o0).setCheckable(arg1);
        return;
    }

    /** setStartIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setStartIconContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).getStartIconContentDescription();
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setStartIconDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    ((api.androidx.appcompat.widget.AppCompatImageButton) o0).setImageDrawable(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList;
                    o2 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(arg1, o0, o1, o2);
                    iA1 = 1;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconVisible(iA1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).refreshStartIconDrawableState();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconVisible(iA1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconOnClickListener(arg1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconOnLongClickListener(arg1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).setStartIconContentDescription(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setStartIconMinSize(I)V */
    public static void setStartIconMinSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconMinSize;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconMinSize = arg1;
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    api.com.google.android.material.textfield.IconHelper.setIconMinSize(o0, arg1);
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "startIconSize cannot be less than 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setStartIconOnClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setStartIconOnClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconOnLongClickListener;
        api.com.google.android.material.textfield.IconHelper.setIconOnClickListener(o0, arg1, o1);
        return;
    }

    /** setStartIconOnLongClickListener(Landroid/view/View$OnLongClickListener;)V */
    public static void setStartIconOnLongClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconOnLongClickListener = arg1;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        api.com.google.android.material.textfield.IconHelper.setIconOnLongClickListener(o0, arg1);
        return;
    }

    /** setStartIconScaleType(Landroid/widget/ImageView$ScaleType;)V */
    public static void setStartIconScaleType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconScaleType = arg1;
        o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
        api.com.google.android.material.textfield.IconHelper.setIconScaleType(o0, arg1);
        return;
    }

    /** setStartIconTintList(Landroid/content/res/ColorStateList;)V */
    public static void setStartIconTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList = arg1;
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    o2 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintMode;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, arg1, o2);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setStartIconTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintMode = arg1;
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
                    o1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    o2 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconTintList;
                    api.com.google.android.material.textfield.IconHelper.applyIconTint(o0, o1, o2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconVisible(Z)V */
    public static void setStartIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).isStartIconVisible();
                    if (i0 == arg1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                case 4:
                    ((api.android.view.View) o0).setVisibility(arg1);
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).updatePrefixTextViewPadding();
                    ((api.com.google.android.material.textfield.StartCompoundLayout) self).updateVisibility();
                case 5:
                    return;
            }
        }
    }

    /** setupAccessibilityNodeInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void setupAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setLabelFor(o0);
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setTraversalAfter(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).startIconView;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setTraversalAfter(o0);
                case 3:
                    return;
            }
        }
    }

    /** updatePrefixTextViewPadding()V */
    public static void updatePrefixTextViewPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).textInputLayout;
                    o0 = ((api.com.google.android.material.textfield.TextInputLayout) o0).editText;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).isStartIconVisible();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    i1 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                case 5:
                    o2 = ((api.com.google.android.material.textfield.StartCompoundLayout) self).prefixTextView;
                    i3 = ((api.android.widget.TextView) o0).getCompoundPaddingTop();
                    o4 = ((api.android.view.View) self).getContext();
                    o4 = ((api.android.content.Context) o4).getResources();
                    i5 = api.com.google.android.material.R$dimen.material_input_text_to_prefix_suffix_padding;
                    i4 = ((api.android.content.res.Resources) o4).getDimensionPixelSize(i5);
                    i0 = ((api.android.widget.TextView) o0).getCompoundPaddingBottom();
                    api.androidx.core.view.ViewCompat.setPaddingRelative(o2, i1, i3, i4, i0);
                    return;
            }
        }
    }
}
