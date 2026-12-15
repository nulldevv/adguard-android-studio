package lowered.androidx.appcompat.widget;

/** AppCompatButton.java (androidx.appcompat.widget.AppCompatButton) */
public final class AppCompatButton {
    /** Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public Object mAppCompatEmojiTextHelper;
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object mTextHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.buttonStyle;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
        ((api.android.widget.Button) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).loadFromAttributes(arg2, arg3);
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        arg1 = ((api.androidx.appcompat.widget.AppCompatButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** getEmojiTextViewHelper()Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public static Object getEmojiTextViewHelper(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mAppCompatEmojiTextHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatEmojiTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatButton) self).mAppCompatEmojiTextHelper = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mAppCompatEmojiTextHelper;
                    return o0;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).applyCompoundDrawablesTints();
                case 4:
                    return;
            }
        }
    }

    /** getAutoSizeMaxTextSize()I */
    public static int getAutoSizeMaxTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) self).$parent$getAutoSizeMaxTextSize();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getAutoSizeMaxTextSize();
                    return i0;
                case 4:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getAutoSizeMinTextSize()I */
    public static int getAutoSizeMinTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) self).$parent$getAutoSizeMinTextSize();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getAutoSizeMinTextSize();
                    return i0;
                case 4:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getAutoSizeStepGranularity()I */
    public static int getAutoSizeStepGranularity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) self).$parent$getAutoSizeStepGranularity();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getAutoSizeStepGranularity();
                    return i0;
                case 4:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getAutoSizeTextAvailableSizes()[I */
    public static Object getAutoSizeTextAvailableSizes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) self).$parent$getAutoSizeTextAvailableSizes();
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getAutoSizeTextAvailableSizes();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    o0 = new int[i0];
                    return o0;
            }
        }
    }

    /** getAutoSizeTextType()I */
    public static int getAutoSizeTextType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.widget.TextView) self).$parent$getAutoSizeTextType();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getAutoSizeTextType();
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** getCustomSelectionActionModeCallback()Landroid/view/ActionMode$Callback; */
    public static Object getCustomSelectionActionModeCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.TextView) self).$parent$getCustomSelectionActionModeCallback();
        o0 = api.androidx.core.widget.TextViewCompat.unwrapCustomSelectionActionModeCallback(o0);
        return o0;
    }

    /** getSupportBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).getSupportBackgroundTintList();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).getSupportBackgroundTintMode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getSupportCompoundDrawablesTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportCompoundDrawablesTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintList();
        return o0;
    }

    /** getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCompoundDrawablesTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintMode();
        return o0;
    }

    /** isEmojiCompatEnabled()Z */
    public static int isEmojiCompatEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).getEmojiTextViewHelper();
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).isEnabled();
        return i0;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = api.android.widget.Button.class;
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = api.android.widget.Button.class;
        o0 = ((api.java.lang.Class) o0).getName();
        ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).onLayout(i1, i2, i3, i4, i5);
                case 2:
                    return;
            }
        }
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$onTextChanged(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (arg2 != 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).isAutoSizeEnabled();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).autoSizeText();
                case 4:
                    return;
            }
        }
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.android.widget.TextView) self).$parent$setAllCaps(arg1);
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setAllCaps(arg1);
        return;
    }

    /** setAutoSizeTextTypeUniformWithConfiguration(IIII)V */
    public static void setAutoSizeTextTypeUniformWithConfiguration(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setAutoSizeTextTypeUniformWithConfiguration(arg1, arg2, arg3, arg4);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setAutoSizeTextTypeUniformWithConfiguration(arg1, arg2, arg3, arg4);
                case 4:
                    return;
            }
        }
    }

    /** setAutoSizeTextTypeUniformWithPresetSizes([II)V */
    public static void setAutoSizeTextTypeUniformWithPresetSizes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setAutoSizeTextTypeUniformWithPresetSizes(arg1, arg2);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setAutoSizeTextTypeUniformWithPresetSizes(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setAutoSizeTextTypeWithDefaults(I)V */
    public static void setAutoSizeTextTypeWithDefaults(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setAutoSizeTextTypeWithDefaults(arg1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setAutoSizeTextTypeWithDefaults(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundDrawable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundResource(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCustomSelectionActionModeCallback(Landroid/view/ActionMode$Callback;)V */
    public static void setCustomSelectionActionModeCallback(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(self, arg1);
        ((api.android.widget.TextView) self).$parent$setCustomSelectionActionModeCallback(arg1);
        return;
    }

    /** setEmojiCompatEnabled(Z)V */
    public static void setEmojiCompatEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setEnabled(arg1);
        return;
    }

    /** setFilters([Landroid/text/InputFilter;)V */
    public static void setFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).getEmojiTextViewHelper();
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).getFilters(arg1);
        ((api.android.widget.TextView) self).$parent$setFilters(arg1);
        return;
    }

    /** setSupportAllCaps(Z)V */
    public static void setSupportAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setAllCaps(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintList(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportCompoundDrawablesTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportCompoundDrawablesTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintList(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCompoundDrawablesTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintMode(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setTextAppearance(Landroid/content/Context;I)V */
    public static void setTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setTextAppearance(arg1, arg2);
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).onSetTextAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setTextSize(IF)V */
    public static void setTextSize(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) self).$parent$setTextSize(arg1, Float.intBitsToFloat(bits2));
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setTextSize(arg1, Float.intBitsToFloat(bits2));
                case 4:
                    return;
            }
        }
    }
}
