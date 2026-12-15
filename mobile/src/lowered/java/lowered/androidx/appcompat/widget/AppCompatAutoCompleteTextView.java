package lowered.androidx.appcompat.widget;

/** AppCompatAutoCompleteTextView.java (androidx.appcompat.widget.AppCompatAutoCompleteTextView) */
public final class AppCompatAutoCompleteTextView {
    /** [I */
    public static int[] TINT_ATTRS;
    /** Landroidx/appcompat/widget/AppCompatEmojiEditTextHelper; */
    public Object mAppCompatEmojiEditTextHelper;
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object mTextHelper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x1010176;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.AppCompatAutoCompleteTextView.TINT_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.autoCompleteTextViewStyle;
        ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
                    ((api.android.widget.AutoCompleteTextView) self).$init(arg1, arg2, arg3);
                    arg1 = ((api.android.view.View) self).getContext();
                    api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
                    arg1 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.appcompat.widget.AppCompatAutoCompleteTextView.TINT_ATTRS;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0, arg3, i1);
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).hasValue(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(i1);
                    ((api.android.widget.AutoCompleteTextView) self).setDropDownBackgroundDrawable(o0);
                case 2:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper = arg1;
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
                    arg1 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper = arg1;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).loadFromAttributes(arg2, arg3);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
                    arg1 = api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mAppCompatEmojiEditTextHelper = arg1;
                    ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).loadFromAttributes(arg2, arg3);
                    ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).initEmojiKeyListener(arg1);
                    return;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).applyCompoundDrawablesTints();
                case 4:
                    return;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintList();
        return o0;
    }

    /** getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCompoundDrawablesTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintMode();
        return o0;
    }

    /** initEmojiKeyListener(Landroidx/appcompat/widget/AppCompatEmojiEditTextHelper;)V */
    public static void initEmojiKeyListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.TextView) self).getKeyListener();
                    i1 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).isEmojiCapableKeyListener(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.android.view.View) self).$parent$isFocusable();
                    i2 = ((api.android.view.View) self).$parent$isClickable();
                    i3 = ((api.android.view.View) self).$parent$isLongClickable();
                    i4 = ((api.android.widget.TextView) self).$parent$getInputType();
                    arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).getKeyListener(o0);
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.android.widget.TextView) self).$parent$setKeyListener(arg1);
                    ((api.android.widget.TextView) self).$parent$setRawInputType(i4);
                    ((api.android.view.View) self).$parent$setFocusable(i1);
                    ((api.android.view.View) self).$parent$setClickable(i2);
                    ((api.android.view.View) self).$parent$setLongClickable(i3);
                case 4:
                    return;
            }
        }
    }

    /** isEmojiCompatEnabled()Z */
    public static int isEmojiCompatEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mAppCompatEmojiEditTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o0).isEnabled();
        return i0;
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).$parent$onCreateInputConnection(arg1);
        o0 = api.androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(o0, arg1, self);
        o1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mAppCompatEmojiEditTextHelper;
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o1).onCreateInputConnection(o0, arg1);
        return arg1;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundResource(arg1);
                case 2:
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
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawables(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
                case 2:
                    return;
            }
        }
    }

    /** setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesRelative(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesRelative(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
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

    /** setDropDownBackgroundResource(I)V */
    public static void setDropDownBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.android.widget.AutoCompleteTextView) self).setDropDownBackgroundDrawable(oA1);
        return;
    }

    /** setEmojiCompatEnabled(Z)V */
    public static void setEmojiCompatEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mAppCompatEmojiEditTextHelper;
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o0).setEnabled(arg1);
        return;
    }

    /** setKeyListener(Landroid/text/method/KeyListener;)V */
    public static void setKeyListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mAppCompatEmojiEditTextHelper;
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o0).getKeyListener(arg1);
        ((api.android.widget.TextView) self).$parent$setKeyListener(arg1);
        return;
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintList(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCompoundDrawablesTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintMode(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).mTextHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).onSetTextAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
