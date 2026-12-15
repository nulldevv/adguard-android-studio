package lowered.androidx.appcompat.widget;

/** SearchView.java (androidx.appcompat.widget.SearchView$SearchAutoComplete) */
public final class SearchView$SearchAutoComplete {
    public boolean mHasPendingShowSoftInputRequest;
    /** Ljava/lang/Runnable; */
    public Object mRunShowSoftInputIfNecessary;
    /** Landroidx/appcompat/widget/SearchView; */
    public Object mSearchView;
    public int mThreshold;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.autoCompleteTextViewStyle;
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).$init(arg1, arg2, arg3);
        arg1 = api.androidx.appcompat.widget.SearchView$SearchAutoComplete$1.$allocate();
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete$1) arg1).$init(self);
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mRunShowSoftInputIfNecessary = arg1;
        iA1 = ((api.android.widget.AutoCompleteTextView) self).getThreshold();
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mThreshold = iA1;
        return;
    }

    /** getSearchViewTextMinWidthDp()I */
    public static int getSearchViewTextMinWidthDp(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    i1 = ((api.android.content.res.Configuration) o0).screenWidthDp;
                    i2 = ((api.android.content.res.Configuration) o0).screenHeightDp;
                    i3 = 960;
                    if (i1 < i3) { block = 4; continue; }
                case 1:
                    i3 = 720;
                    if (i2 < i3) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.content.res.Configuration) o0).orientation;
                    i3 = 2;
                    if (i0 != i3) { block = 4; continue; }
                case 3:
                    i0 = 256;
                    return i0;
                case 4:
                    i0 = 600;
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    i0 = 640;
                    if (i1 < i0) { block = 8; continue; }
                case 6:
                    i0 = 480;
                    if (i2 < i0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 160;
                    return i0;
                case 9:
                    i0 = 192;
                    return i0;
            }
        }
    }

    /** enoughToFilter()Z */
    public static int enoughToFilter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mThreshold;
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.widget.AutoCompleteTextView) self).$parent$enoughToFilter();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** ensureImeVisible()V */
    public static void ensureImeVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    api.androidx.appcompat.widget.SearchView$Api29Impl.setInputMethodMode(self, i0);
                    i0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).enoughToFilter();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    ((api.android.widget.AutoCompleteTextView) self).showDropDown();
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.appcompat.widget.SearchView.PRE_API_29_HIDDEN_METHOD_INVOKER;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) o0).ensureImeVisible(self);
                case 4:
                    return;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.EditText) self).getText();
                    i0 = api.android.text.TextUtils.getTrimmedLength(o0);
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

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) self).$parent$onCreateInputConnection(arg1);
                    i0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mRunShowSoftInputIfNecessary;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mRunShowSoftInputIfNecessary;
                    ((api.android.view.View) self).post(o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$parent$onFinishInflate();
        o0 = ((api.android.view.View) self).getResources();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).getSearchViewTextMinWidthDp();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = 1;
        i0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i2, Float.intBitsToFloat(i1), o0));
        i0 = (int) Float.intBitsToFloat(i0);
        ((api.android.widget.TextView) self).setMinWidth(i0);
        return;
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        ((api.android.view.View) self).$parent$onFocusChanged(arg1, arg2, arg3);
        oA1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mSearchView;
        ((api.androidx.appcompat.widget.SearchView) oA1).onTextFocusChanged();
        return;
    }

    /** onKeyPreIme(ILandroid/view/KeyEvent;)Z */
    public static int onKeyPreIme(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 != i0) { block = 12; continue; }
                case 1:
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    i1 = 1;
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.KeyEvent) arg2).getRepeatCount();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    oA1 = ((api.android.view.View) self).getKeyDispatcherState();
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.view.KeyEvent$DispatcherState) oA1).startTracking(arg2, self);
                case 5:
                    return i1;
                case 6:
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    if (i0 != i1) { block = 12; continue; }
                case 7:
                    o0 = ((api.android.view.View) self).getKeyDispatcherState();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.KeyEvent$DispatcherState) o0).handleUpEvent(arg2);
                case 9:
                    i0 = ((api.android.view.KeyEvent) arg2).isTracking();
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i0 = ((api.android.view.KeyEvent) arg2).isCanceled();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    oA1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mSearchView;
                    ((api.androidx.appcompat.widget.SearchView) oA1).clearFocus();
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).setImeVisibility(arg1);
                    return i1;
                case 12:
                    arg1 = ((api.android.view.View) self).$parent$onKeyPreIme(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onWindowFocusChanged(Z)V */
    public static void onWindowFocusChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onWindowFocusChanged(arg1);
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mSearchView;
                    arg1 = ((api.android.view.View) oA1).hasFocus();
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.android.view.View) self).getVisibility();
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    arg1 = 1;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest = arg1;
                    oA1 = ((api.android.view.View) self).getContext();
                    arg1 = api.androidx.appcompat.widget.SearchView.isLandscapeMode(oA1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).ensureImeVisible();
                case 5:
                    return;
            }
        }
    }

    /** performCompletion()V */
    public static void performCompletion(Object self) throws Throwable {
        return;
    }

    /** replaceText(Ljava/lang/CharSequence;)V */
    public static void replaceText(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setImeVisibility(Z)V */
    public static void setImeVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = "input_method";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodManager.class);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest = i1;
                    oA1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mRunShowSoftInputIfNecessary;
                    ((api.android.view.View) self).removeCallbacks(oA1);
                    oA1 = ((api.android.view.View) self).getWindowToken();
                    ((api.android.view.inputmethod.InputMethodManager) o0).hideSoftInputFromWindow(oA1, i1);
                    return;
                case 2:
                    arg1 = ((api.android.view.inputmethod.InputMethodManager) o0).isActive(self);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest = i1;
                    oA1 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mRunShowSoftInputIfNecessary;
                    ((api.android.view.View) self).removeCallbacks(oA1);
                    ((api.android.view.inputmethod.InputMethodManager) o0).showSoftInput(self, i1);
                    return;
                case 4:
                    arg1 = 1;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest = arg1;
                    return;
            }
        }
    }

    /** setSearchView(Landroidx/appcompat/widget/SearchView;)V */
    public static void setSearchView(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mSearchView = arg1;
        return;
    }

    /** setThreshold(I)V */
    public static void setThreshold(Object self, int arg1) throws Throwable {
        ((api.android.widget.AutoCompleteTextView) self).$parent$setThreshold(arg1);
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mThreshold = arg1;
        return;
    }

    /** showSoftInputIfNecessary()V */
    public static void showSoftInputIfNecessary(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = "input_method";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.inputmethod.InputMethodManager.class);
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.inputmethod.InputMethodManager) o0).showSoftInput(self, i1);
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) self).mHasPendingShowSoftInputRequest = i1;
                case 2:
                    return;
            }
        }
    }
}
