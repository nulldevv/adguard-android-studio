package lowered.androidx.appcompat.widget;

/** ListPopupWindow.java (androidx.appcompat.widget.ListPopupWindow) */
public final class ListPopupWindow {
    public static final boolean DEBUG = false;
    public static final int EXPAND_LIST_TIMEOUT = 250;
    public static final int INPUT_METHOD_FROM_FOCUSABLE = 0;
    public static final int INPUT_METHOD_NEEDED = 1;
    public static final int INPUT_METHOD_NOT_NEEDED = 2;
    public static final int MATCH_PARENT = -1;
    public static final int POSITION_PROMPT_ABOVE = 0;
    public static final int POSITION_PROMPT_BELOW = 1;
    public static final String TAG = "ListPopupWindow";
    public static final int WRAP_CONTENT = -2;
    /** Ljava/lang/reflect/Method; */
    public static Object sGetMaxAvailableHeightMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetClipToWindowEnabledMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetEpicenterBoundsMethod;
    /** Landroid/widget/ListAdapter; */
    public Object mAdapter;
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mDropDownAlwaysVisible;
    /** Landroid/view/View; */
    public Object mDropDownAnchorView;
    public int mDropDownGravity;
    public int mDropDownHeight;
    public int mDropDownHorizontalOffset;
    /** Landroidx/appcompat/widget/DropDownListView; */
    public Object mDropDownList;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDropDownListHighlight;
    public int mDropDownVerticalOffset;
    public boolean mDropDownVerticalOffsetSet;
    public int mDropDownWidth;
    public int mDropDownWindowLayoutType;
    /** Landroid/graphics/Rect; */
    public Object mEpicenterBounds;
    public boolean mForceIgnoreOutsideTouch;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroidx/appcompat/widget/ListPopupWindow$ListSelectorHider; */
    public Object mHideSelector;
    /** Landroid/widget/AdapterView$OnItemClickListener; */
    public Object mItemClickListener;
    /** Landroid/widget/AdapterView$OnItemSelectedListener; */
    public Object mItemSelectedListener;
    public int mListItemExpandMaximum;
    public boolean mModal;
    /** Landroid/database/DataSetObserver; */
    public Object mObserver;
    public boolean mOverlapAnchor;
    public boolean mOverlapAnchorSet;
    /** Landroid/widget/PopupWindow; */
    public Object mPopup;
    public int mPromptPosition;
    /** Landroid/view/View; */
    public Object mPromptView;
    /** Landroidx/appcompat/widget/ListPopupWindow$ResizePopupRunnable; */
    public Object mResizePopupRunnable;
    /** Landroidx/appcompat/widget/ListPopupWindow$PopupScrollListener; */
    public Object mScrollListener;
    /** Ljava/lang/Runnable; */
    public Object mShowDropDownRunnable;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    /** Landroidx/appcompat/widget/ListPopupWindow$PopupTouchInterceptor; */
    public Object mTouchInterceptor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ListPopupWindow";
                    o1 = api.android.widget.PopupWindow.class;
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 28;
                    if (i2 > i3) { block = 7; continue; }
                case 1:
                    try {
                        o2 = "setClipToScreenEnabled";
                        o3 = api.java.lang.Boolean.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o2 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.appcompat.widget.ListPopupWindow.sSetClipToWindowEnabledMethod = o2;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.";
                    api.android.util.Log.i(o0, o2);
                case 4:
                    try {
                        o2 = "setEpicenterBounds";
                        o3 = api.android.graphics.Rect.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.appcompat.widget.ListPopupWindow.sSetEpicenterBoundsMethod = o1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.";
                    api.android.util.Log.i(o0, o1);
                case 7:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = api.androidx.appcompat.R$attr.listPopupWindowStyle;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$init(arg1, o0, i1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.listPopupWindowStyle;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -2;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight = i0;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth = i0;
                    i0 = 1002;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWindowLayoutType = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownGravity = i0;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible = i0;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mForceIgnoreOutsideTouch = i0;
                    i1 = 0x7fffffff;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mListItemExpandMaximum = i1;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptPosition = i0;
                    o1 = api.androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$ResizePopupRunnable) o1).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mResizePopupRunnable = o1;
                    o1 = api.androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$PopupTouchInterceptor) o1).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mTouchInterceptor = o1;
                    o1 = api.androidx.appcompat.widget.ListPopupWindow$PopupScrollListener.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$PopupScrollListener) o1).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mScrollListener = o1;
                    o1 = api.androidx.appcompat.widget.ListPopupWindow$ListSelectorHider.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$ListSelectorHider) o1).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mHideSelector = o1;
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect = o1;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mContext = arg1;
                    o1 = api.android.os.Handler.$allocate();
                    o2 = ((api.android.content.Context) arg1).getMainLooper();
                    ((api.android.os.Handler) o1).$init(o2);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mHandler = o1;
                    o1 = api.androidx.appcompat.R$styleable.ListPopupWindow;
                    o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, arg4);
                    i2 = api.androidx.appcompat.R$styleable.ListPopupWindow_android_dropDownHorizontalOffset;
                    i2 = ((api.android.content.res.TypedArray) o1).getDimensionPixelOffset(i2, i0);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHorizontalOffset = i2;
                    i2 = api.androidx.appcompat.R$styleable.ListPopupWindow_android_dropDownVerticalOffset;
                    i0 = ((api.android.content.res.TypedArray) o1).getDimensionPixelOffset(i2, i0);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset = i0;
                    i2 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffsetSet = i2;
                case 2:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    o0 = api.androidx.appcompat.widget.AppCompatPopupWindow.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatPopupWindow) o0).$init(arg1, arg2, arg3, arg4);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup = o0;
                    ((api.android.widget.PopupWindow) o0).setInputMethodMode(i2);
                    return;
            }
        }
    }

    /** buildDropDown()I */
    public static int buildDropDown(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i1 = -2147483648;
                    i2 = -1;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (o0 != null) { block = 17; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mContext;
                    o5 = api.androidx.appcompat.widget.ListPopupWindow$2.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$2) o5).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mShowDropDownRunnable = o5;
                    i5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mModal;
                    i5 = i5 ^ i3;
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).createDropDownListView(o0, i5);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList = o5;
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownListHighlight;
                    if (o6 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.DropDownListView) o5).setSelector(o6);
                case 3:
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mAdapter;
                    ((api.android.widget.AbsListView) o5).setAdapter(o6);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemClickListener;
                    ((api.android.widget.AdapterView) o5).setOnItemClickListener(o6);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.android.view.View) o5).setFocusable(i3);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.android.view.View) o5).setFocusableInTouchMode(i3);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o6 = api.androidx.appcompat.widget.ListPopupWindow$3.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$3) o6).$init(self);
                    ((api.android.widget.AdapterView) o5).setOnItemSelectedListener(o6);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mScrollListener;
                    ((api.android.widget.AbsListView) o5).setOnScrollListener(o6);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemSelectedListener;
                    if (o5 == null) { block = 5; continue; }
                case 4:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.android.widget.AdapterView) o6).setOnItemSelectedListener(o5);
                case 5:
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptView;
                    if (o6 == null) { block = 15; continue; }
                case 6:
                    o7 = api.android.widget.LinearLayout.$allocate();
                    ((api.android.widget.LinearLayout) o7).$init(o0);
                    ((api.android.widget.LinearLayout) o7).setOrientation(i3);
                    o0 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i8 = 0x3f800000;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).$init(i2, i4, Float.intBitsToFloat(i8));
                    i8 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptPosition;
                    if (i8 == 0) { block = 10; continue; }
                case 7:
                    if (i8 == i3) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o5 = "Invalid hint position ";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    i5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptPosition;
                    ((api.java.lang.StringBuilder) o0).append(i5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o5 = "ListPopupWindow";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o0);
                    block = 11; continue;
                case 9:
                    ((api.android.view.ViewGroup) o7).addView(o5, o0);
                    ((api.android.view.ViewGroup) o7).addView(o6);
                    block = 11; continue;
                case 10:
                    ((api.android.view.ViewGroup) o7).addView(o6);
                    ((api.android.view.ViewGroup) o7).addView(o5, o0);
                case 11:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    if (i0 < 0) { block = 13; continue; }
                case 12:
                    i5 = i1;
                    block = 14; continue;
                case 13:
                    i0 = i4;
                    i5 = i0;
                case 14:
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i5);
                    ((api.android.view.View) o6).measure(i0, i4);
                    o0 = ((api.android.view.View) o6).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
                    i5 = ((api.android.view.View) o6).getMeasuredHeight();
                    i6 = ((api.android.widget.LinearLayout$LayoutParams) o0).topMargin;
                    i5 = i5 + i6;
                    i0 = ((api.android.widget.LinearLayout$LayoutParams) o0).bottomMargin;
                    i5 = i5 + i0;
                    i0 = i5;
                    o5 = o7;
                    block = 16; continue;
                case 15:
                    i0 = i4;
                case 16:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) o6).setContentView(o5);
                    block = 20; continue;
                case 17:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o0 = ((api.android.widget.PopupWindow) o0).getContentView();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptView;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o5 = ((api.android.view.View) o0).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.android.widget.LinearLayout$LayoutParams.class);
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    i6 = ((api.android.widget.LinearLayout$LayoutParams) o5).topMargin;
                    i0 = i0 + i6;
                    i5 = ((api.android.widget.LinearLayout$LayoutParams) o5).bottomMargin;
                    i0 = i0 + i5;
                    block = 20; continue;
                case 19:
                    i0 = i4;
                case 20:
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o5 = ((api.android.widget.PopupWindow) o5).getBackground();
                    if (o5 == null) { block = 23; continue; }
                case 21:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    ((api.android.graphics.drawable.Drawable) o5).getPadding(o6);
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    i6 = ((api.android.graphics.Rect) o5).top;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i5 = i5 + i6;
                    i7 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffsetSet;
                    if (i7 != 0) { block = 24; continue; }
                case 22:
                    i6 = -i6;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset = i6;
                    block = 24; continue;
                case 23:
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    ((api.android.graphics.Rect) o5).setEmpty();
                    i5 = i4;
                case 24:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i6 = ((api.android.widget.PopupWindow) o6).getInputMethodMode();
                    i7 = 2;
                    if (i6 != i7) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i3 = i4;
                case 27:
                    o4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset;
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getMaxAvailableHeight(o4, i6, i3);
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible;
                    if (i4 != 0) { block = 39; continue; }
                case 28:
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight;
                    if (i4 != i2) { block = 30; continue; }
                case 29:
                    block = 39; continue;
                case 30:
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    i6 = -2;
                    if (i4 == i6) { block = 35; continue; }
                case 31:
                    i1 = 0x40000000;
                    if (i4 == i2) { block = 34; continue; }
                case 32:
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i1);
                case 33:
                    i7 = i1;
                    block = 36; continue;
                case 34:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getDisplayMetrics();
                    i2 = ((api.android.util.DisplayMetrics) o2).widthPixels;
                    o4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    i6 = ((api.android.graphics.Rect) o4).left;
                    i4 = ((api.android.graphics.Rect) o4).right;
                    i6 = i6 + i4;
                    i2 = i2 - i6;
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i1);
                    block = 33; continue;
                case 35:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getDisplayMetrics();
                    i2 = ((api.android.util.DisplayMetrics) o2).widthPixels;
                    o4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    i6 = ((api.android.graphics.Rect) o4).left;
                    i4 = ((api.android.graphics.Rect) o4).right;
                    i6 = i6 + i4;
                    i2 = i2 - i6;
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i1);
                    block = 33; continue;
                case 36:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i10 = i3 - i0;
                    i11 = -1;
                    i8 = 0;
                    o8 = null;
                    i9 = -1;
                    i1 = ((api.androidx.appcompat.widget.DropDownListView) o6).measureHeightOfChildrenCompat(i7, i8, i9, i10, i11);
                    if (i1 <= 0) { block = 38; continue; }
                case 37:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i2 = ((api.android.view.View) o2).getPaddingTop();
                    o3 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i3 = ((api.android.view.View) o3).getPaddingBottom();
                    i2 = i2 + i3;
                    i5 = i5 + i2;
                    i0 = i0 + i5;
                case 38:
                    i1 = i1 + i0;
                    return i1;
                case 39:
                    i3 = i3 + i5;
                    return i3;
            }
        }
    }

    /** getMaxAvailableHeight(Landroid/view/View;IZ)I */
    public static int getMaxAvailableHeight(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        iA1 = api.androidx.appcompat.widget.ListPopupWindow$Api24Impl.getMaxAvailableHeight(o0, arg1, arg2, arg3);
        return iA1;
    }

    /** isConfirmKey(I)Z */
    public static int isConfirmKey(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 66;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 23;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** removePromptView()V */
    public static void removePromptView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptView;
                    ((api.android.view.ViewGroup) o0).removeView(o1);
                case 3:
                    return;
            }
        }
    }

    /** setPopupClipToScreenEnabled(Z)V */
    public static void setPopupClipToScreenEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 > i1) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ListPopupWindow.sSetClipToWindowEnabledMethod;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                        oA1 = api.java.lang.Boolean.valueOf(arg1);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, oA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    oA1 = "ListPopupWindow";
                    o0 = "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.";
                    api.android.util.Log.i(oA1, o0);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    api.androidx.appcompat.widget.ListPopupWindow$Api29Impl.setIsClippedToScreen(o0, arg1);
                case 6:
                    return;
            }
        }
    }

    /** clearListSelection()V */
    public static void clearListSelection(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.androidx.appcompat.widget.DropDownListView) o0).setListSelectionHidden(i1);
                    ((api.android.view.View) o0).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** createDragToOpenListener(Landroid/view/View;)Landroid/view/View$OnTouchListener; */
    public static Object createDragToOpenListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.ListPopupWindow$1.$allocate();
        ((api.androidx.appcompat.widget.ListPopupWindow$1) o0).$init(self, arg1);
        return o0;
    }

    /** createDropDownListView(Landroid/content/Context;Z)Landroidx/appcompat/widget/DropDownListView; */
    public static Object createDropDownListView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.DropDownListView.$allocate();
        ((api.androidx.appcompat.widget.DropDownListView) o0).$init(arg1, arg2);
        return o0;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).dismiss();
        ((api.androidx.appcompat.widget.ListPopupWindow) self).removePromptView();
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        i1 = 0;
        o1 = null;
        ((api.android.widget.PopupWindow) o0).setContentView(o1);
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList = o1;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mHandler;
        o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mResizePopupRunnable;
        ((api.android.os.Handler) o0).removeCallbacks(o1);
        return;
    }

    /** getAnchorView()Landroid/view/View; */
    public static Object getAnchorView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAnchorView;
        return o0;
    }

    /** getAnimationStyle()I */
    public static int getAnimationStyle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        i0 = ((api.android.widget.PopupWindow) o0).getAnimationStyle();
        return i0;
    }

    /** getBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        o0 = ((api.android.widget.PopupWindow) o0).getBackground();
        return o0;
    }

    /** getEpicenterBounds()Landroid/graphics/Rect; */
    public static Object getEpicenterBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mEpicenterBounds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Rect.$allocate();
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mEpicenterBounds;
                    ((api.android.graphics.Rect) o0).$init(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight;
        return i0;
    }

    /** getHorizontalOffset()I */
    public static int getHorizontalOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHorizontalOffset;
        return i0;
    }

    /** getInputMethodMode()I */
    public static int getInputMethodMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        i0 = ((api.android.widget.PopupWindow) o0).getInputMethodMode();
        return i0;
    }

    /** getListView()Landroid/widget/ListView; */
    public static Object getListView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
        return o0;
    }

    /** getPromptPosition()I */
    public static int getPromptPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptPosition;
        return i0;
    }

    /** getSelectedItem()Ljava/lang/Object; */
    public static Object getSelectedItem(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o0 = ((api.android.widget.AdapterView) o0).getSelectedItem();
                    return o0;
            }
        }
    }

    /** getSelectedItemId()J */
    public static long getSelectedItemId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = -9223372036854775808L;
                    return l0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    l0 = ((api.android.widget.AdapterView) o0).getSelectedItemId();
                    return l0;
            }
        }
    }

    /** getSelectedItemPosition()I */
    public static int getSelectedItemPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    return i0;
            }
        }
    }

    /** getSelectedView()Landroid/view/View; */
    public static Object getSelectedView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    o0 = ((api.android.widget.AdapterView) o0).getSelectedView();
                    return o0;
            }
        }
    }

    /** getSoftInputMode()I */
    public static int getSoftInputMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        i0 = ((api.android.widget.PopupWindow) o0).getSoftInputMode();
        return i0;
    }

    /** getVerticalOffset()I */
    public static int getVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffsetSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset;
                    return i0;
            }
        }
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
        return i0;
    }

    /** isDropDownAlwaysVisible()Z */
    public static int isDropDownAlwaysVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible;
        return i0;
    }

    /** isInputMethodNotNeeded()Z */
    public static int isInputMethodNotNeeded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i0 = ((api.android.widget.PopupWindow) o0).getInputMethodMode();
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isModal()Z */
    public static int isModal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mModal;
        return i0;
    }

    /** isShowing()Z */
    public static int isShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        i0 = ((api.android.widget.PopupWindow) o0).isShowing();
        return i0;
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 34; continue; }
                case 1:
                    i0 = 62;
                    if (arg1 == i0) { block = 34; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    i0 = api.androidx.appcompat.widget.ListPopupWindow.isConfirmKey(arg1);
                    if (i0 != 0) { block = 34; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i2 = ((api.android.widget.PopupWindow) o2).isAboveAnchor();
                    i3 = 1;
                    i2 = i2 ^ i3;
                    o4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mAdapter;
                    if (o4 == null) { block = 11; continue; }
                case 5:
                    i5 = ((api.android.widget.ListAdapter) o4).areAllItemsEnabled();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    i6 = i1;
                    block = 8; continue;
                case 7:
                    o6 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i6 = ((api.androidx.appcompat.widget.DropDownListView) o6).lookForSelectablePosition(i1, i3);
                case 8:
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    i4 = ((api.android.widget.Adapter) o4).getCount();
                    i4 = i4 - i3;
                    block = 12; continue;
                case 10:
                    o5 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i4 = ((api.android.widget.Adapter) o4).getCount();
                    i4 = i4 - i3;
                    i4 = ((api.androidx.appcompat.widget.DropDownListView) o5).lookForSelectablePosition(i4, i1);
                    block = 12; continue;
                case 11:
                    i6 = 0x7fffffff;
                    i4 = -2147483648;
                case 12:
                    i5 = 19;
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    if (arg1 != i5) { block = 15; continue; }
                case 14:
                    if (i0 <= i6) { block = 18; continue; }
                case 15:
                    i7 = 20;
                    if (i2 != 0) { block = 19; continue; }
                case 16:
                    if (arg1 != i7) { block = 19; continue; }
                case 17:
                    if (i0 < i4) { block = 19; continue; }
                case 18:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).clearListSelection();
                    oA1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) oA1).setInputMethodMode(i3);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).show();
                    return i3;
                case 19:
                    o8 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.androidx.appcompat.widget.DropDownListView) o8).setListSelectionHidden(i1);
                    o8 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    iA2 = ((api.android.view.View) o8).onKeyDown(arg1, arg2);
                    if (iA2 == 0) { block = 26; continue; }
                case 20:
                    arg2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i0 = 2;
                    ((api.android.widget.PopupWindow) arg2).setInputMethodMode(i0);
                    arg2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.android.view.View) arg2).requestFocusFromTouch();
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).show();
                    if (arg1 == i5) { block = 25; continue; }
                case 21:
                    if (arg1 == i7) { block = 25; continue; }
                case 22:
                    iA2 = 23;
                    if (arg1 == iA2) { block = 25; continue; }
                case 23:
                    iA2 = 66;
                    if (arg1 == iA2) { block = 25; continue; }
                case 24:
                    block = 34; continue;
                case 25:
                    return i3;
                case 26:
                    if (i2 == 0) { block = 30; continue; }
                case 27:
                    if (arg1 != i7) { block = 30; continue; }
                case 28:
                    if (i0 != i4) { block = 34; continue; }
                case 29:
                    return i3;
                case 30:
                    if (i2 != 0) { block = 34; continue; }
                case 31:
                    if (arg1 != i5) { block = 34; continue; }
                case 32:
                    if (i0 != i6) { block = 34; continue; }
                case 33:
                    return i3;
                case 34:
                    return i1;
            }
        }
    }

    /** onKeyPreIme(ILandroid/view/KeyEvent;)Z */
    public static int onKeyPreIme(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 != i0) { block = 13; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (arg1 == 0) { block = 13; continue; }
                case 2:
                    oA1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAnchorView;
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    i1 = 1;
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = ((api.android.view.KeyEvent) arg2).getRepeatCount();
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    oA1 = ((api.android.view.View) oA1).getKeyDispatcherState();
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.KeyEvent$DispatcherState) oA1).startTracking(arg2, self);
                case 6:
                    return i1;
                case 7:
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    if (i0 != i1) { block = 13; continue; }
                case 8:
                    oA1 = ((api.android.view.View) oA1).getKeyDispatcherState();
                    if (oA1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.view.KeyEvent$DispatcherState) oA1).handleUpEvent(arg2);
                case 10:
                    arg1 = ((api.android.view.KeyEvent) arg2).isTracking();
                    if (arg1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = ((api.android.view.KeyEvent) arg2).isCanceled();
                    if (arg1 != 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).dismiss();
                    return i1;
                case 13:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    iA2 = ((api.android.view.View) o0).onKeyUp(arg1, arg2);
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    arg1 = api.androidx.appcompat.widget.ListPopupWindow.isConfirmKey(arg1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).dismiss();
                case 5:
                    return iA2;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** performItemClick(I)Z */
    public static int performItemClick(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i4 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemClickListener;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.android.widget.AdapterView) o2).getFirstVisiblePosition();
                    i0 = arg1 - i0;
                    o3 = ((api.android.view.ViewGroup) o2).getChildAt(i0);
                    o0 = ((api.android.widget.ListView) o2).getAdapter();
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemClickListener;
                    l5 = ((api.android.widget.Adapter) o0).getItemId(arg1);
                    i4 = arg1;
                    ((api.android.widget.AdapterView$OnItemClickListener) o1).onItemClick(o2, o3, i4, l5);
                case 3:
                    arg1 = 1;
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** postShow()V */
    public static void postShow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mHandler;
        o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mShowDropDownRunnable;
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** setAdapter(Landroid/widget/ListAdapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mObserver;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver.$allocate();
                    ((api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver) o0).$init(self);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mObserver = o0;
                    block = 4; continue;
                case 2:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mAdapter;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.widget.Adapter) o1).unregisterDataSetObserver(o0);
                case 4:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mAdapter = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mObserver;
                    ((api.android.widget.Adapter) arg1).registerDataSetObserver(o0);
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mAdapter;
                    ((api.android.widget.AbsListView) arg1).setAdapter(o0);
                case 8:
                    return;
            }
        }
    }

    /** setAnchorView(Landroid/view/View;)V */
    public static void setAnchorView(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAnchorView = arg1;
        return;
    }

    /** setAnimationStyle(I)V */
    public static void setAnimationStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setAnimationStyle(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setBackgroundDrawable(arg1);
        return;
    }

    /** setContentWidth(I)V */
    public static void setContentWidth(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o0 = ((api.android.widget.PopupWindow) o0).getBackground();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(o1);
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTempRect;
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i1 = i1 + i0;
                    i1 = i1 + arg1;
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth = i1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setWidth(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setDropDownAlwaysVisible(Z)V */
    public static void setDropDownAlwaysVisible(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible = arg1;
        return;
    }

    /** setDropDownGravity(I)V */
    public static void setDropDownGravity(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownGravity = arg1;
        return;
    }

    /** setEpicenterBounds(Landroid/graphics/Rect;)V */
    public static void setEpicenterBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mEpicenterBounds = o0;
                    return;
            }
        }
    }

    /** setForceIgnoreOutsideTouch(Z)V */
    public static void setForceIgnoreOutsideTouch(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mForceIgnoreOutsideTouch = arg1;
        return;
    }

    /** setHeight(I)V */
    public static void setHeight(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 5; continue; }
                case 1:
                    i0 = -2;
                    if (i0 == arg1) { block = 5; continue; }
                case 2:
                    i0 = -1;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 5:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight = arg1;
                    return;
            }
        }
    }

    /** setHorizontalOffset(I)V */
    public static void setHorizontalOffset(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHorizontalOffset = arg1;
        return;
    }

    /** setInputMethodMode(I)V */
    public static void setInputMethodMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setInputMethodMode(arg1);
        return;
    }

    /** setListItemExpandMax(I)V */
    public static void setListItemExpandMax(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mListItemExpandMaximum = arg1;
        return;
    }

    /** setListSelector(Landroid/graphics/drawable/Drawable;)V */
    public static void setListSelector(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownListHighlight = arg1;
        return;
    }

    /** setModal(Z)V */
    public static void setModal(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mModal = arg1;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setFocusable(arg1);
        return;
    }

    /** setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V */
    public static void setOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setOnDismissListener(arg1);
        return;
    }

    /** setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V */
    public static void setOnItemClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemClickListener = arg1;
        return;
    }

    /** setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V */
    public static void setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mItemSelectedListener = arg1;
        return;
    }

    /** setOverlapAnchor(Z)V */
    public static void setOverlapAnchor(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mOverlapAnchorSet = i0;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mOverlapAnchor = arg1;
        return;
    }

    /** setPromptPosition(I)V */
    public static void setPromptPosition(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptPosition = arg1;
        return;
    }

    /** setPromptView(Landroid/view/View;)V */
    public static void setPromptView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).removePromptView();
                case 2:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).mPromptView = arg1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).show();
                case 4:
                    return;
            }
        }
    }

    /** setSelection(I)V */
    public static void setSelection(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isShowing();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.DropDownListView) o0).setListSelectionHidden(i1);
                    ((api.android.widget.AdapterView) o0).setSelection(arg1);
                    i1 = ((api.android.widget.AbsListView) o0).getChoiceMode();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    ((api.android.widget.AbsListView) o0).setItemChecked(arg1, i1);
                case 4:
                    return;
            }
        }
    }

    /** setSoftInputMode(I)V */
    public static void setSoftInputMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
        ((api.android.widget.PopupWindow) o0).setSoftInputMode(arg1);
        return;
    }

    /** setVerticalOffset(I)V */
    public static void setVerticalOffset(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset = arg1;
        arg1 = 1;
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffsetSet = arg1;
        return;
    }

    /** setWidth(I)V */
    public static void setWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth = arg1;
        return;
    }

    /** setWindowLayoutType(I)V */
    public static void setWindowLayoutType(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWindowLayoutType = arg1;
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).buildDropDown();
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).isInputMethodNotNeeded();
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWindowLayoutType;
                    api.androidx.core.widget.PopupWindowCompat.setWindowLayoutType(o2, i3);
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i2 = ((api.android.widget.PopupWindow) o2).isShowing();
                    i3 = 1;
                    i4 = -2;
                    i5 = 0;
                    o5 = null;
                    i6 = -1;
                    if (i2 == 0) { block = 34; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i2 = ((api.android.view.View) o2).isAttachedToWindow();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    if (i2 != i6) { block = 5; continue; }
                case 4:
                    i2 = i6;
                    block = 7; continue;
                case 5:
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i2 = ((api.android.view.View) o2).getWidth();
                case 7:
                    i7 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight;
                    if (i7 != i6) { block = 20; continue; }
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i6;
                case 11:
                    if (i1 == 0) { block = 16; continue; }
                case 12:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    if (i4 != i6) { block = 14; continue; }
                case 13:
                    i4 = i6;
                    block = 15; continue;
                case 14:
                    i4 = i5;
                case 15:
                    ((api.android.widget.PopupWindow) o1).setWidth(i4);
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) o1).setHeight(i5);
                    block = 23; continue;
                case 16:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    if (i4 != i6) { block = 18; continue; }
                case 17:
                    i4 = i6;
                    block = 19; continue;
                case 18:
                    i4 = i5;
                case 19:
                    ((api.android.widget.PopupWindow) o1).setWidth(i4);
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) o1).setHeight(i6);
                    block = 23; continue;
                case 20:
                    if (i7 != i4) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i0 = i7;
                case 23:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mForceIgnoreOutsideTouch;
                    if (i4 != 0) { block = 26; continue; }
                case 24:
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible;
                    if (i4 != 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i3 = i5;
                case 27:
                    ((api.android.widget.PopupWindow) o1).setOutsideTouchable(i3);
                    o7 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o8 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i9 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHorizontalOffset;
                    i10 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset;
                    if (i2 >= 0) { block = 29; continue; }
                case 28:
                    i11 = i6;
                    block = 30; continue;
                case 29:
                    i11 = i2;
                case 30:
                    if (i0 >= 0) { block = 32; continue; }
                case 31:
                    i12 = i6;
                    block = 33; continue;
                case 32:
                    i12 = i0;
                case 33:
                    ((api.android.widget.PopupWindow) o7).update(o8, i9, i10, i11, i12);
                    block = 60; continue;
                case 34:
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownWidth;
                    if (i1 != i6) { block = 36; continue; }
                case 35:
                    i1 = i6;
                    block = 38; continue;
                case 36:
                    if (i1 != i4) { block = 38; continue; }
                case 37:
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i1 = ((api.android.view.View) o1).getWidth();
                case 38:
                    i2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHeight;
                    if (i2 != i6) { block = 40; continue; }
                case 39:
                    i0 = i6;
                    block = 43; continue;
                case 40:
                    if (i2 != i4) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i0 = i2;
                case 43:
                    o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) o2).setWidth(i1);
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    ((api.android.widget.PopupWindow) o1).setHeight(i0);
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).setPopupClipToScreenEnabled(i3);
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mForceIgnoreOutsideTouch;
                    if (i1 != 0) { block = 46; continue; }
                case 44:
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownAlwaysVisible;
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    i3 = i5;
                case 47:
                    ((api.android.widget.PopupWindow) o0).setOutsideTouchable(i3);
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mTouchInterceptor;
                    ((api.android.widget.PopupWindow) o0).setTouchInterceptor(o1);
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mOverlapAnchorSet;
                    if (i0 == 0) { block = 49; continue; }
                case 48:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    i1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mOverlapAnchor;
                    api.androidx.core.widget.PopupWindowCompat.setOverlapAnchor(o0, i1);
                case 49:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 > i1) { block = 54; continue; }
                case 50:
                    o0 = api.androidx.appcompat.widget.ListPopupWindow.sSetEpicenterBoundsMethod;
                    if (o0 == null) { block = 55; continue; }
                case 51:
                    try {
                        o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                        o2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mEpicenterBounds;
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 53; continue;
                    }
                case 52:
                    block = 55; continue;
                case 53:
                    o0 = caughtError;
                    o1 = "ListPopupWindow";
                    o2 = "Could not invoke setEpicenterBounds on PopupWindow";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                    block = 55; continue;
                case 54:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mEpicenterBounds;
                    api.androidx.appcompat.widget.ListPopupWindow$Api29Impl.setEpicenterBounds(o0, o1);
                case 55:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mPopup;
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).getAnchorView();
                    i2 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownHorizontalOffset;
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownVerticalOffset;
                    i4 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownGravity;
                    api.androidx.core.widget.PopupWindowCompat.showAsDropDown(o0, o1, i2, i3, i4);
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    ((api.android.widget.AdapterView) o0).setSelection(i6);
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mModal;
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mDropDownList;
                    i0 = ((api.androidx.appcompat.widget.DropDownListView) o0).isInTouchMode();
                    if (i0 == 0) { block = 58; continue; }
                case 57:
                    ((api.androidx.appcompat.widget.ListPopupWindow) self).clearListSelection();
                case 58:
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mModal;
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mHandler;
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) self).mHideSelector;
                    ((api.android.os.Handler) o0).post(o1);
                case 60:
                    return;
            }
        }
    }
}
