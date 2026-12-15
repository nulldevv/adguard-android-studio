package lowered.androidx.appcompat.widget;

/** AppCompatTextView.java (androidx.appcompat.widget.AppCompatTextView) */
public final class AppCompatTextView {
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    /** Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public Object mEmojiTextViewHelper;
    public boolean mIsSetTypefaceProcessing;
    /** Ljava/util/concurrent/Future; */
    public Object mPrecomputedTextFuture;
    /** Landroidx/appcompat/widget/AppCompatTextView$SuperCaller; */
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
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 0x1010084;
        ((api.androidx.appcompat.widget.AppCompatTextView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
        ((api.android.widget.TextView) self).$init(arg1, arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.AppCompatTextView) self).mIsSetTypefaceProcessing = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.AppCompatTextView) self).mSuperCaller = arg1;
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).loadFromAttributes(arg2, arg3);
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        arg1 = api.androidx.appcompat.widget.AppCompatTextClassifierHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextClassifierHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextClassifierHelper = arg1;
        arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** access$001(Landroidx/appcompat/widget/AppCompatTextView;)I */
    public static int access$001(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.widget.TextView) arg1).$parent$getAutoSizeMaxTextSize();
        return iA0;
    }

    /** access$1001(Landroidx/appcompat/widget/AppCompatTextView;I)V */
    public static void access$1001(Object arg1, int arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setFirstBaselineToTopHeight(arg2);
        return;
    }

    /** access$101(Landroidx/appcompat/widget/AppCompatTextView;)I */
    public static int access$101(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.widget.TextView) arg1).$parent$getAutoSizeMinTextSize();
        return iA0;
    }

    /** access$1101(Landroidx/appcompat/widget/AppCompatTextView;I)V */
    public static void access$1101(Object arg1, int arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setLastBaselineToBottomHeight(arg2);
        return;
    }

    /** access$1201(Landroidx/appcompat/widget/AppCompatTextView;IF)V */
    public static void access$1201(Object arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        ((api.android.widget.TextView) arg1).$parent$setLineHeight(arg2, Float.intBitsToFloat(bits2));
        return;
    }

    /** access$201(Landroidx/appcompat/widget/AppCompatTextView;)I */
    public static int access$201(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.widget.TextView) arg1).$parent$getAutoSizeStepGranularity();
        return iA0;
    }

    /** access$301(Landroidx/appcompat/widget/AppCompatTextView;)[I */
    public static Object access$301(Object arg1) throws Throwable {
        arg1 = ((api.android.widget.TextView) arg1).$parent$getAutoSizeTextAvailableSizes();
        return arg1;
    }

    /** access$401(Landroidx/appcompat/widget/AppCompatTextView;)I */
    public static int access$401(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.widget.TextView) arg1).$parent$getAutoSizeTextType();
        return iA0;
    }

    /** access$501(Landroidx/appcompat/widget/AppCompatTextView;)Landroid/view/textclassifier/TextClassifier; */
    public static Object access$501(Object arg1) throws Throwable {
        arg1 = ((api.android.widget.TextView) arg1).$parent$getTextClassifier();
        return arg1;
    }

    /** access$601(Landroidx/appcompat/widget/AppCompatTextView;IIII)V */
    public static void access$601(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setAutoSizeTextTypeUniformWithConfiguration(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$701(Landroidx/appcompat/widget/AppCompatTextView;[II)V */
    public static void access$701(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setAutoSizeTextTypeUniformWithPresetSizes(arg2, arg3);
        return;
    }

    /** access$801(Landroidx/appcompat/widget/AppCompatTextView;I)V */
    public static void access$801(Object arg1, int arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setAutoSizeTextTypeWithDefaults(arg2);
        return;
    }

    /** access$901(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/textclassifier/TextClassifier;)V */
    public static void access$901(Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).$parent$setTextClassifier(arg2);
        return;
    }

    /** consumeTextFutureAndSetBlocking()V */
    public static void consumeTextFutureAndSetBlocking(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mPrecomputedTextFuture;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.androidx.appcompat.widget.AppCompatTextView) self).mPrecomputedTextFuture = o1;
                        o0 = ((api.java.util.concurrent.Future) o0).get();
                        o0 = bridge.Runtime.cast(o0, api.androidx.core.text.PrecomputedTextCompat.class);
                        api.androidx.core.widget.TextViewCompat.setPrecomputedText(self, o0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** getEmojiTextViewHelper()Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public static Object getEmojiTextViewHelper(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mEmojiTextViewHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatEmojiTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mEmojiTextViewHelper = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mEmojiTextViewHelper;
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
                    ((api.android.widget.TextView) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getAutoSizeMaxTextSize();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getAutoSizeMinTextSize();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getAutoSizeStepGranularity();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getAutoSizeTextAvailableSizes();
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getAutoSizeTextType();
                    i2 = 1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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

    /** getFirstBaselineToTopHeight()I */
    public static int getFirstBaselineToTopHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.widget.TextViewCompat.getFirstBaselineToTopHeight(self);
        return i0;
    }

    /** getLastBaselineToBottomHeight()I */
    public static int getLastBaselineToBottomHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.widget.TextViewCompat.getLastBaselineToBottomHeight(self);
        return i0;
    }

    /** getSuperCaller()Landroidx/appcompat/widget/AppCompatTextView$SuperCaller; */
    public static Object getSuperCaller(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mSuperCaller;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi34.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi34) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mSuperCaller = o0;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi28.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi28) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mSuperCaller = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mSuperCaller;
                    return o0;
            }
        }
    }

    /** getSupportBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintList();
        return o0;
    }

    /** getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCompoundDrawablesTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintMode();
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.AppCompatTextView) self).consumeTextFutureAndSetBlocking();
        o0 = ((api.android.widget.TextView) self).$parent$getText();
        return o0;
    }

    /** getTextClassifier()Landroid/view/textclassifier/TextClassifier; */
    public static Object getTextClassifier(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).getTextClassifier();
        return o0;
    }

    /** getTextMetricsParamsCompat()Landroidx/core/text/PrecomputedTextCompat$Params; */
    public static Object getTextMetricsParamsCompat(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.widget.TextViewCompat.getTextMetricsParams(self);
        return o0;
    }

    /** isEmojiCompatEnabled()Z */
    public static int isEmojiCompatEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getEmojiTextViewHelper();
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).isEnabled();
        return i0;
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.widget.TextView) self).$parent$onCreateInputConnection(arg1);
        o1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o1).populateSurroundingTextIfNeeded(self, o0, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatHintHelper.onCreateInputConnection(o0, arg1, self);
        return arg1;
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
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i1 = 33;
                    if (i0 >= i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).onCheckIsTextEditor();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = "input_method";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodManager.class);
                    ((api.android.view.inputmethod.InputMethodManager) o0).isActive(self);
                case 4:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextView) self).consumeTextFutureAndSetBlocking();
        ((api.android.widget.TextView) self).$parent$onMeasure(arg1, arg2);
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$onTextChanged(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (arg2 != 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).isAutoSizeEnabled();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getEmojiTextViewHelper();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setAutoSizeTextTypeUniformWithConfiguration(arg1, arg2, arg3, arg4);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setAutoSizeTextTypeUniformWithPresetSizes(arg1, arg2);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setAutoSizeTextTypeWithDefaults(arg1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
                case 2:
                    return;
            }
        }
    }

    /** setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V */
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    oA1 = o1;
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA2 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg2);
                    block = 6; continue;
                case 5:
                    oA2 = o1;
                case 6:
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg3);
                    block = 9; continue;
                case 8:
                    oA3 = o1;
                case 9:
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg4);
                case 11:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).setCompoundDrawablesRelativeWithIntrinsicBounds(oA1, oA2, oA3, o1);
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) oA1).onSetCompoundDrawables();
                case 13:
                    return;
            }
        }
    }

    /** setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesRelativeWithIntrinsicBounds$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesRelativeWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
                case 2:
                    return;
            }
        }
    }

    /** setCompoundDrawablesWithIntrinsicBounds(IIII)V */
    public static void setCompoundDrawablesWithIntrinsicBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    oA1 = o1;
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA2 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg2);
                    block = 6; continue;
                case 5:
                    oA2 = o1;
                case 6:
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg3);
                    block = 9; continue;
                case 8:
                    oA3 = o1;
                case 9:
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg4);
                case 11:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).setCompoundDrawablesWithIntrinsicBounds(oA1, oA2, oA3, o1);
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) oA1).onSetCompoundDrawables();
                case 13:
                    return;
            }
        }
    }

    /** setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesWithIntrinsicBounds$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setEnabled(arg1);
        return;
    }

    /** setFilters([Landroid/text/InputFilter;)V */
    public static void setFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getEmojiTextViewHelper();
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).getFilters(arg1);
        ((api.android.widget.TextView) self).$parent$setFilters(arg1);
        return;
    }

    /** setFirstBaselineToTopHeight(I)V */
    public static void setFirstBaselineToTopHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
        ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setFirstBaselineToTopHeight(arg1);
        return;
    }

    /** setLastBaselineToBottomHeight(I)V */
    public static void setLastBaselineToBottomHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
        ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setLastBaselineToBottomHeight(arg1);
        return;
    }

    /** setLineHeight(I)V */
    public static void setLineHeight(Object self, int arg1) throws Throwable {
        api.androidx.core.widget.TextViewCompat.setLineHeight(self, arg1);
        return;
    }

    /** setLineHeight(IF)V */
    public static void setLineHeight$2(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
                    ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setLineHeight(arg1, Float.intBitsToFloat(bits2));
                    block = 3; continue;
                case 2:
                    api.androidx.core.widget.TextViewCompat.setLineHeight(self, arg1, Float.intBitsToFloat(bits2));
                case 3:
                    return;
            }
        }
    }

    /** setPrecomputedText(Landroidx/core/text/PrecomputedTextCompat;)V */
    public static void setPrecomputedText(Object self, Object arg1) throws Throwable {
        api.androidx.core.widget.TextViewCompat.setPrecomputedText(self, arg1);
        return;
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mBackgroundTintHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintList(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCompoundDrawablesTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintMode(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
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
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).getSuperCaller();
        ((api.androidx.appcompat.widget.AppCompatTextView$SuperCaller) o0).setTextClassifier(arg1);
        return;
    }

    /** setTextFuture(Ljava/util/concurrent/Future;)V */
    public static void setTextFuture(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mPrecomputedTextFuture = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTextMetricsParamsCompat(Landroidx/core/text/PrecomputedTextCompat$Params;)V */
    public static void setTextMetricsParamsCompat(Object self, Object arg1) throws Throwable {
        api.androidx.core.widget.TextViewCompat.setTextMetricsParams(self, arg1);
        return;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setTextSize(arg1, Float.intBitsToFloat(bits2));
                case 4:
                    return;
            }
        }
    }

    /** setTypeface(Landroid/graphics/Typeface;I)V */
    public static void setTypeface(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView) self).mIsSetTypefaceProcessing;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    if (arg2 <= 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.core.graphics.TypefaceCompat.create(o0, arg1, arg2);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i1 = 1;
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mIsSetTypefaceProcessing = i1;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = o0;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    try {
                        ((api.android.widget.TextView) self).$parent$setTypeface(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mIsSetTypefaceProcessing = i0;
                    return;
                case 11:
                    arg1 = caughtError;
                    ((api.androidx.appcompat.widget.AppCompatTextView) self).mIsSetTypefaceProcessing = i0;
                    throw (Throwable) arg1;
            }
        }
    }
}
