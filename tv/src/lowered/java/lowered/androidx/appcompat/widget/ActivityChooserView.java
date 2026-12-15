package lowered.androidx.appcompat.widget;

/** ActivityChooserView.java (androidx.appcompat.widget.ActivityChooserView) */
public final class ActivityChooserView {
    /** Landroid/view/View; */
    public Object mActivityChooserContent;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mActivityChooserContentBackground;
    /** Landroidx/appcompat/widget/ActivityChooserView$ActivityChooserViewAdapter; */
    public Object mAdapter;
    /** Landroidx/appcompat/widget/ActivityChooserView$Callbacks; */
    public Object mCallbacks;
    public int mDefaultActionButtonContentDescription;
    /** Landroid/widget/FrameLayout; */
    public Object mDefaultActivityButton;
    /** Landroid/widget/ImageView; */
    public Object mDefaultActivityButtonImage;
    /** Landroid/widget/FrameLayout; */
    public Object mExpandActivityOverflowButton;
    /** Landroid/widget/ImageView; */
    public Object mExpandActivityOverflowButtonImage;
    public int mInitialActivityCount;
    public boolean mIsAttachedToWindow;
    public boolean mIsSelectingDefaultActivity;
    public int mListPopupMaxWidth;
    /** Landroidx/appcompat/widget/ListPopupWindow; */
    public Object mListPopupWindow;
    /** Landroid/database/DataSetObserver; */
    public Object mModelDataSetObserver;
    /** Landroid/widget/PopupWindow$OnDismissListener; */
    public Object mOnDismissListener;
    /** Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public Object mOnGlobalLayoutListener;
    /** Landroidx/core/view/ActionProvider; */
    public Object mProvider;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActivityChooserView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.ActivityChooserView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        o0 = api.androidx.appcompat.widget.ActivityChooserView$1.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$1) o0).$init(self);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mModelDataSetObserver = o0;
        o0 = api.androidx.appcompat.widget.ActivityChooserView$2.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$2) o0).$init(self);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mOnGlobalLayoutListener = o0;
        i0 = 4;
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mInitialActivityCount = i0;
        o1 = api.androidx.appcompat.R$styleable.ActivityChooserView;
        i2 = 0;
        o2 = null;
        o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i2);
        o5 = api.androidx.appcompat.R$styleable.ActivityChooserView;
        i9 = 0;
        o9 = null;
        o3 = self;
        o4 = arg1;
        o6 = arg2;
        o7 = o1;
        i8 = arg3;
        api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o3, o4, o5, o6, o7, i8, i9);
        iA2 = api.androidx.appcompat.R$styleable.ActivityChooserView_initialActivityCount;
        iA2 = ((api.android.content.res.TypedArray) o1).getInt(iA2, i0);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mInitialActivityCount = iA2;
        iA2 = api.androidx.appcompat.R$styleable.ActivityChooserView_expandActivityOverflowButtonDrawable;
        arg2 = ((api.android.content.res.TypedArray) o1).getDrawable(iA2);
        ((api.android.content.res.TypedArray) o1).recycle();
        oA3 = ((api.android.view.View) self).getContext();
        oA3 = api.android.view.LayoutInflater.from(oA3);
        i0 = api.androidx.appcompat.R$layout.abc_activity_chooser_view;
        i1 = 1;
        ((api.android.view.LayoutInflater) oA3).inflate(i0, self, i1);
        oA3 = api.androidx.appcompat.widget.ActivityChooserView$Callbacks.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$Callbacks) oA3).$init(self);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mCallbacks = oA3;
        i0 = api.androidx.appcompat.R$id.activity_chooser_view_content;
        o0 = ((api.android.view.View) self).findViewById(i0);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContent = o0;
        o0 = ((api.android.view.View) o0).getBackground();
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContentBackground = o0;
        i0 = api.androidx.appcompat.R$id.default_activity_button;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton = o0;
        ((api.android.view.View) o0).setOnClickListener(oA3);
        ((api.android.view.View) o0).setOnLongClickListener(oA3);
        i1 = api.androidx.appcompat.R$id.image;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButtonImage = o0;
        i0 = api.androidx.appcompat.R$id.expand_activities_button;
        o0 = ((api.android.view.View) self).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
        ((api.android.view.View) o0).setOnClickListener(oA3);
        oA3 = api.androidx.appcompat.widget.ActivityChooserView$3.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$3) oA3).$init(self);
        ((api.android.view.View) o0).setAccessibilityDelegate(oA3);
        oA3 = api.androidx.appcompat.widget.ActivityChooserView$4.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$4) oA3).$init(self, o0);
        ((api.android.view.View) o0).setOnTouchListener(oA3);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButton = o0;
        arg3 = api.androidx.appcompat.R$id.image;
        oA3 = ((api.android.view.View) o0).findViewById(arg3);
        oA3 = bridge.Runtime.cast(oA3, api.android.widget.ImageView.class);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButtonImage = oA3;
        ((api.android.widget.ImageView) oA3).setImageDrawable(arg2);
        arg2 = api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) arg2).$init(self);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter = arg2;
        oA3 = api.androidx.appcompat.widget.ActivityChooserView$5.$allocate();
        ((api.androidx.appcompat.widget.ActivityChooserView$5) oA3).$init(self);
        ((api.android.widget.BaseAdapter) arg2).registerDataSetObserver(oA3);
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg2 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
        iA2 = ((api.android.util.DisplayMetrics) arg2).widthPixels;
        iA2 = iA2 / 2;
        arg3 = api.androidx.appcompat.R$dimen.abc_config_prefDialogWidth;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg3);
        iA1 = api.java.lang.Math.max(iA2, iA1);
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupMaxWidth = iA1;
        return;
    }

    /** dismissPopup()Z */
    public static int dismissPopup(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).isShowingPopup();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).getListPopupWindow();
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    i1 = ((api.android.view.ViewTreeObserver) o0).isAlive();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mOnGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o0).removeGlobalOnLayoutListener(o1);
                case 3:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** getDataModel()Landroidx/appcompat/widget/ActivityChooserModel; */
    public static Object getDataModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDataModel();
        return o0;
    }

    /** getListPopupWindow()Landroidx/appcompat/widget/ListPopupWindow; */
    public static Object getListPopupWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.ListPopupWindow.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).$init(o1);
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow = o0;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setAdapter(o1);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setAnchorView(self);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setModal(i1);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mCallbacks;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnItemClickListener(o1);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mCallbacks;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).setOnDismissListener(o1);
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupWindow;
                    return o0;
            }
        }
    }

    /** isShowingPopup()Z */
    public static int isShowingPopup(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).getListPopupWindow();
        i0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).isShowing();
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDataModel();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mModelDataSetObserver;
                    ((api.android.database.Observable) o0).registerObserver(o1);
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).mIsAttachedToWindow = i0;
                    return;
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
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDataModel();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mModelDataSetObserver;
                    ((api.android.database.Observable) o0).unregisterObserver(o1);
                case 2:
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    i1 = ((api.android.view.ViewTreeObserver) o0).isAlive();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mOnGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o0).removeGlobalOnLayoutListener(o1);
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).isShowingPopup();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).dismissPopup();
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).mIsAttachedToWindow = i0;
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContent;
                    arg4 = arg4 - arg2;
                    arg5 = arg5 - arg3;
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.view.View) oA1).layout(arg2, arg2, arg4, arg5);
                    arg1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).isShowingPopup();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).dismissPopup();
                case 2:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContent;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    i1 = ((api.android.view.View) o1).getVisibility();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i1 = 0x40000000;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i1);
                case 2:
                    ((api.android.view.ViewGroup) self).measureChild(o0, arg1, arg2);
                    arg1 = ((api.android.view.View) o0).getMeasuredWidth();
                    arg2 = ((api.android.view.View) o0).getMeasuredHeight();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
            }
        }
    }

    /** setActivityChooserModel(Landroidx/appcompat/widget/ActivityChooserModel;)V */
    public static void setActivityChooserModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).setDataModel(arg1);
                    iA1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).isShowingPopup();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).dismissPopup();
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).showPopup();
                case 2:
                    return;
            }
        }
    }

    /** setDefaultActionButtonContentDescription(I)V */
    public static void setDefaultActionButtonContentDescription(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActionButtonContentDescription = arg1;
        return;
    }

    /** setExpandActivityOverflowButtonContentDescription(I)V */
    public static void setExpandActivityOverflowButtonContentDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButtonImage;
        ((api.android.view.View) o0).setContentDescription(oA1);
        return;
    }

    /** setExpandActivityOverflowButtonDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setExpandActivityOverflowButtonDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButtonImage;
        ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
        return;
    }

    /** setInitialActivityCount(I)V */
    public static void setInitialActivityCount(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mInitialActivityCount = arg1;
        return;
    }

    /** setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V */
    public static void setOnDismissListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mOnDismissListener = arg1;
        return;
    }

    /** setProvider(Landroidx/core/view/ActionProvider;)V */
    public static void setProvider(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView) self).mProvider = arg1;
        return;
    }

    /** showPopup()Z */
    public static int showPopup(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).isShowingPopup();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mIsAttachedToWindow;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).mIsSelectingDefaultActivity = i1;
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mInitialActivityCount;
                    ((api.androidx.appcompat.widget.ActivityChooserView) self).showPopupUnchecked(i0);
                    i0 = 1;
                    return i0;
                case 4:
                    return i1;
            }
        }
    }

    /** showPopupUnchecked(I)V */
    public static void showPopupUnchecked(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDataModel();
                    if (o0 == null) { block = 18; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mOnGlobalLayoutListener;
                    ((api.android.view.ViewTreeObserver) o0).addOnGlobalLayoutListener(o1);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    i3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).getActivityCount();
                    i4 = 0x7fffffff;
                    if (arg1 == i4) { block = 7; continue; }
                case 5:
                    i4 = arg1 + i0;
                    if (i3 <= i4) { block = 7; continue; }
                case 6:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).setShowFooterView(i2);
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    arg1 = arg1 - i2;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).setMaxActivityCount(arg1);
                    block = 8; continue;
                case 7:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).setShowFooterView(i1);
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).setMaxActivityCount(arg1);
                case 8:
                    oA1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).getListPopupWindow();
                    i3 = ((api.androidx.appcompat.widget.ListPopupWindow) oA1).isShowing();
                    if (i3 != 0) { block = 17; continue; }
                case 9:
                    i3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mIsSelectingDefaultActivity;
                    if (i3 != 0) { block = 13; continue; }
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).setShowDefaultActivity(i1, i1);
                    block = 14; continue;
                case 13:
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).setShowDefaultActivity(i2, i0);
                case 14:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).measureContentWidth();
                    i3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mListPopupMaxWidth;
                    i0 = api.java.lang.Math.min(i0, i3);
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA1).setContentWidth(i0);
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA1).show();
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mProvider;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.androidx.core.view.ActionProvider) o0).subUiVisibilityChanged(i2);
                case 16:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow) oA1).getListView();
                    o2 = ((api.android.view.View) self).getContext();
                    i3 = api.androidx.appcompat.R$string.abc_activitychooserview_choose_application;
                    o2 = ((api.android.content.Context) o2).getString(i3);
                    ((api.android.view.View) o0).setContentDescription(o2);
                    oA1 = ((api.androidx.appcompat.widget.ListPopupWindow) oA1).getListView();
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i1);
                    ((api.android.widget.AbsListView) oA1).setSelector(o0);
                case 17:
                    return;
                case 18:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "No data model. Did you call #setDataModel?";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** updateAppearance()V */
    public static void updateAppearance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButton;
                    ((api.android.view.View) o0).setEnabled(i2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mExpandActivityOverflowButton;
                    ((api.android.view.View) o0).setEnabled(i1);
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    i0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getActivityCount();
                    o3 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    i3 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o3).getHistorySize();
                    if (i0 == i2) { block = 8; continue; }
                case 4:
                    if (i0 <= i2) { block = 7; continue; }
                case 5:
                    if (i3 <= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    block = 10; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mAdapter;
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter) o0).getDefaultActivity();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    o2 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButtonImage;
                    o3 = ((api.android.content.pm.ResolveInfo) o0).loadIcon(o1);
                    ((api.android.widget.ImageView) o2).setImageDrawable(o3);
                    i2 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActionButtonContentDescription;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.android.content.pm.ResolveInfo) o0).loadLabel(o1);
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActionButtonContentDescription;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = ((api.android.content.Context) o1).getString(i2, o0);
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    ((api.android.view.View) o1).setContentDescription(o0);
                case 10:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mDefaultActivityButton;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContent;
                    o1 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContentBackground;
                    ((api.android.view.View) o0).setBackgroundDrawable(o1);
                    block = 13; continue;
                case 12:
                    o0 = ((api.androidx.appcompat.widget.ActivityChooserView) self).mActivityChooserContent;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setBackgroundDrawable(o1);
                case 13:
                    return;
            }
        }
    }
}
