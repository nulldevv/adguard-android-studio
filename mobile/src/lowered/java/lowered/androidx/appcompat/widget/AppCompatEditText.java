package lowered.androidx.appcompat.widget;

/** AppCompatEditText.java (androidx.appcompat.widget.AppCompatEditText) */
public final class AppCompatEditText {
    /** Landroidx/appcompat/widget/AppCompatEmojiEditTextHelper; */
    public Object mAppCompatEmojiEditTextHelper;
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    /** Landroidx/core/widget/TextViewOnReceiveContentListener; */
    public Object mDefaultOnReceiveContentListener;
    /** Landroidx/appcompat/widget/AppCompatEditText$SuperCaller; */
    public Object mSuperCaller;
    /** Landroidx/appcompat/widget/AppCompatTextClassifierHelper; */
    public Object mTextClassifierHelper;
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object mTextHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatEditText) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.editTextStyle;
        ((api.androidx.appcompat.widget.AppCompatEditText) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
        ((api.android.widget.EditText) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).loadFromAttributes(arg2, arg3);
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        arg1 = api.androidx.appcompat.widget.AppCompatTextClassifierHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextClassifierHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextClassifierHelper = arg1;
        arg1 = api.androidx.core.widget.TextViewOnReceiveContentListener.$allocate();
        ((api.androidx.core.widget.TextViewOnReceiveContentListener) arg1).$init();
        ((api.androidx.appcompat.widget.AppCompatEditText) self).mDefaultOnReceiveContentListener = arg1;
        arg1 = api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).mAppCompatEmojiEditTextHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) arg1).loadFromAttributes(arg2, arg3);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).initEmojiKeyListener(arg1);
        return;
    }

    /** access$001(Landroidx/appcompat/widget/AppCompatEditText;)Landroid/view/textclassifier/TextClassifier; */
    public static Object access$001(Object arg1) throws Throwable {
        arg1 = ((api.android.widget.TextView) arg1).$parent$getTextClassifier();
        return arg1;
    }

    /** access$101(Landroidx/appcompat/widget/AppCompatEditText;Landroid/view/textclassifier/TextClassifier;)V */
    public static void access$101(Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setTextClassifier(arg2);
        return;
    }

    /** getSuperCaller()Landroidx/appcompat/widget/AppCompatEditText$SuperCaller; */
    public static Object getSuperCaller(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mSuperCaller;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatEditText$SuperCaller.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEditText$SuperCaller) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatEditText) self).mSuperCaller = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mSuperCaller;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintList();
        return o0;
    }

    /** getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCompoundDrawablesTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintMode();
        return o0;
    }

    /** getText()Landroid/text/Editable; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.EditText) self).$parent$getText();
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).getText();
        return o0;
    }

    /** getTextClassifier()Landroid/view/textclassifier/TextClassifier; */
    public static Object getTextClassifier(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).getSuperCaller();
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText$SuperCaller) o0).getTextClassifier();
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
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mAppCompatEmojiEditTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o0).isEnabled();
        return i0;
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onCreateInputConnection(arg1);
                    o1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o1).populateSurroundingTextIfNeeded(self, o0, arg1);
                    o0 = api.androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(o0, arg1, self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 30;
                    if (i1 > i2) { block = 4; continue; }
                case 2:
                    o1 = api.androidx.core.view.ViewCompat.getOnReceiveContentMimeTypes(self);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    api.androidx.core.view.inputmethod.EditorInfoCompat.setContentMimeTypes(arg1, o1);
                    o0 = api.androidx.core.view.inputmethod.InputConnectionCompat.createWrapper(self, o0, arg1);
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mAppCompatEmojiEditTextHelper;
                    arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o1).onCreateInputConnection(o0, arg1);
                    return arg1;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i1 = 33;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = "input_method";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodManager.class);
                    ((api.android.view.inputmethod.InputMethodManager) o0).isActive(self);
                case 3:
                    return;
            }
        }
    }

    /** onDragEvent(Landroid/view/DragEvent;)Z */
    public static int onDragEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.AppCompatReceiveContentHelper.maybeHandleDragEventViaPerformReceiveContent(self, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = ((api.android.view.View) self).$parent$onDragEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onReceiveContent(Landroidx/core/view/ContentInfoCompat;)Landroidx/core/view/ContentInfoCompat; */
    public static Object onReceiveContent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mDefaultOnReceiveContentListener;
        arg1 = ((api.androidx.core.widget.TextViewOnReceiveContentListener) o0).onReceiveContent(self, arg1);
        return arg1;
    }

    /** onTextContextMenuItem(I)Z */
    public static int onTextContextMenuItem(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.AppCompatReceiveContentHelper.maybeHandleMenuActionViaPerformReceiveContent(self, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.android.widget.EditText) self).$parent$onTextContextMenuItem(arg1);
                    return arg1;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
                    arg1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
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
                    arg1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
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

    /** setEmojiCompatEnabled(Z)V */
    public static void setEmojiCompatEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mAppCompatEmojiEditTextHelper;
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) o0).setEnabled(arg1);
        return;
    }

    /** setKeyListener(Landroid/text/method/KeyListener;)V */
    public static void setKeyListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mAppCompatEmojiEditTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintList(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCompoundDrawablesTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintMode(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).mTextHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).onSetTextAppearance(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V */
    public static void setTextClassifier(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).getSuperCaller();
        ((api.androidx.appcompat.widget.AppCompatEditText$SuperCaller) o0).setTextClassifier(arg1);
        return;
    }
}
