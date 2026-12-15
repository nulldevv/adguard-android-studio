package lowered.androidx.appcompat.widget;

/** ScrollingTabContainerView.java (androidx.appcompat.widget.ScrollingTabContainerView) */
public final class ScrollingTabContainerView {
    public static final int FADE_DURATION = 200;
    public static final String TAG = "ScrollingTabContainerView";
    /** Landroid/view/animation/Interpolator; */
    public static Object sAlphaInterpolator;
    public boolean mAllowCollapse;
    public int mContentHeight;
    public int mMaxTabWidth;
    public int mSelectedTabIndex;
    public int mStackedTabMaxWidth;
    /** Landroidx/appcompat/widget/ScrollingTabContainerView$TabClickListener; */
    public Object mTabClickListener;
    /** Landroidx/appcompat/widget/LinearLayoutCompat; */
    public Object mTabLayout;
    /** Ljava/lang/Runnable; */
    public Object mTabSelector;
    /** Landroid/widget/Spinner; */
    public Object mTabSpinner;
    /** Landroidx/appcompat/widget/ScrollingTabContainerView$VisibilityAnimListener; */
    public Object mVisAnimListener;
    /** Landroid/view/ViewPropertyAnimator; */
    public Object mVisibilityAnim;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
        ((api.android.view.animation.DecelerateInterpolator) o0).$init();
        api.androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        ((api.android.widget.HorizontalScrollView) self).$init(arg1);
        o0 = api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.$allocate();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) o0).$init(self);
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mVisAnimListener = o0;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) self).setHorizontalScrollBarEnabled(i0);
        arg1 = api.androidx.appcompat.view.ActionBarPolicy.get(arg1);
        i0 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getTabContainerHeight();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).setContentHeight(i0);
        iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getStackedTabMaxWidth();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mStackedTabMaxWidth = iA1;
        arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).createTabLayout();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout = arg1;
        o0 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i1 = -2;
        i2 = -1;
        ((api.android.view.ViewGroup$LayoutParams) o0).$init(i1, i2);
        ((api.android.view.ViewGroup) self).addView(arg1, o0);
        return;
    }

    /** createSpinner()Landroid/widget/Spinner; */
    public static Object createSpinner(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.androidx.appcompat.widget.AppCompatSpinner.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        i2 = 0;
        o2 = null;
        i3 = api.androidx.appcompat.R$attr.actionDropDownStyle;
        ((api.androidx.appcompat.widget.AppCompatSpinner) o0).$init(o1, o2, i3);
        o1 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
        i2 = -2;
        i3 = -1;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o1).$init(i2, i3);
        ((api.android.view.View) o0).setLayoutParams(o1);
        ((api.android.widget.AdapterView) o0).setOnItemSelectedListener(self);
        return o0;
    }

    /** createTabLayout()Landroidx/appcompat/widget/LinearLayoutCompat; */
    public static Object createTabLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.androidx.appcompat.widget.LinearLayoutCompat.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        i2 = 0;
        o2 = null;
        i3 = api.androidx.appcompat.R$attr.actionBarTabBarStyle;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).$init(o1, o2, i3);
        i1 = 1;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).setMeasureWithLargestChildEnabled(i1);
        i1 = 17;
        ((api.androidx.appcompat.widget.LinearLayoutCompat) o0).setGravity(i1);
        o1 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
        i2 = -2;
        i3 = -1;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o1).$init(i2, i3);
        ((api.android.view.View) o0).setLayoutParams(o1);
        return o0;
    }

    /** isCollapsed()Z */
    public static int isCollapsed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != self) { block = 3; continue; }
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

    /** performCollapse()V */
    public static void performCollapse(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).isCollapsed();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).createSpinner();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner = o0;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    o1 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i2 = -2;
                    i3 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o1).$init(i2, i3);
                    ((api.android.view.ViewGroup) self).addView(o0, o1);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    o0 = ((api.android.widget.AbsSpinner) o0).getAdapter();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    o1 = api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.$allocate();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) o1).$init(self);
                    ((api.android.widget.Spinner) o0).setAdapter(o1);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) self).removeCallbacks(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector = o0;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    i1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mSelectedTabIndex;
                    ((api.android.widget.AdapterView) o0).setSelection(i1);
                    return;
            }
        }
    }

    /** performExpand()Z */
    public static int performExpand(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).isCollapsed();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    ((api.android.view.ViewGroup) self).removeView(o0);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    o2 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i3 = -2;
                    i4 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o2).$init(i3, i4);
                    ((api.android.view.ViewGroup) self).addView(o0, o2);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    i0 = ((api.android.widget.AdapterView) o0).getSelectedItemPosition();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).setTabSelected(i0);
                    return i1;
            }
        }
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;IZ)V */
    public static void addTab(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).createTabView(arg1, i0);
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    o2 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    i3 = -1;
                    i4 = 0x3f800000;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o2).$init(i0, i3, Float.intBitsToFloat(i4));
                    ((api.android.view.ViewGroup) o1).addView(arg1, arg2, o2);
                    oA2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    oA2 = ((api.android.widget.AbsSpinner) oA2).getAdapter();
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.class);
                    ((api.android.widget.BaseAdapter) oA2).notifyDataSetChanged();
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 1;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) arg1).setSelected(arg2);
                case 4:
                    iA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).requestLayout();
                case 6:
                    return;
            }
        }
    }

    /** addTab(Landroidx/appcompat/app/ActionBar$Tab;Z)V */
    public static void addTab$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).createTabView(arg1, i0);
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    o2 = api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.$allocate();
                    i3 = -1;
                    i4 = 0x3f800000;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) o2).$init(i0, i3, Float.intBitsToFloat(i4));
                    ((api.android.view.ViewGroup) o1).addView(arg1, o2);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.AbsSpinner) o0).getAdapter();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.class);
                    ((api.android.widget.BaseAdapter) o0).notifyDataSetChanged();
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 1;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) arg1).setSelected(arg2);
                case 4:
                    iA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).requestLayout();
                case 6:
                    return;
            }
        }
    }

    /** animateToTab(I)V */
    public static void animateToTab(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    oA1 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).removeCallbacks(o0);
                case 2:
                    o0 = api.androidx.appcompat.widget.ScrollingTabContainerView$1.$allocate();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$1) o0).$init(self, oA1);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector = o0;
                    ((api.android.view.View) self).post(o0);
                    return;
            }
        }
    }

    /** animateToVisibility(I)V */
    public static void animateToVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mVisibilityAnim;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewPropertyAnimator) o0).cancel();
                case 2:
                    l0 = 200L;
                    i2 = 0;
                    o2 = null;
                    if (arg1 != 0) { block = 6; continue; }
                case 3:
                    i3 = ((api.android.view.View) self).getVisibility();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) self).setAlpha(Float.intBitsToFloat(i2));
                case 5:
                    o2 = ((api.android.view.View) self).animate();
                    i3 = 0x3f800000;
                    o2 = ((api.android.view.ViewPropertyAnimator) o2).alpha(Float.intBitsToFloat(i3));
                    ((api.android.view.ViewPropertyAnimator) o2).setDuration(l0);
                    o0 = api.androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator;
                    ((api.android.view.ViewPropertyAnimator) o2).setInterpolator(o0);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mVisAnimListener;
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) o0).withFinalVisibility(o2, arg1);
                    ((api.android.view.ViewPropertyAnimator) o2).setListener(oA1);
                    ((api.android.view.ViewPropertyAnimator) o2).start();
                    block = 7; continue;
                case 6:
                    o3 = ((api.android.view.View) self).animate();
                    o2 = ((api.android.view.ViewPropertyAnimator) o3).alpha(Float.intBitsToFloat(i2));
                    ((api.android.view.ViewPropertyAnimator) o2).setDuration(l0);
                    o0 = api.androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator;
                    ((api.android.view.ViewPropertyAnimator) o2).setInterpolator(o0);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mVisAnimListener;
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener) o0).withFinalVisibility(o2, arg1);
                    ((api.android.view.ViewPropertyAnimator) o2).setListener(oA1);
                    ((api.android.view.ViewPropertyAnimator) o2).start();
                case 7:
                    return;
            }
        }
    }

    /** createTabView(Landroidx/appcompat/app/ActionBar$Tab;Z)Landroidx/appcompat/widget/ScrollingTabContainerView$TabView; */
    public static Object createTabView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) o0).$init(self, o1, arg1, arg2);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) o0).setBackgroundDrawable(arg1);
                    arg1 = api.android.widget.AbsListView$LayoutParams.$allocate();
                    arg2 = -1;
                    i1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mContentHeight;
                    ((api.android.widget.AbsListView$LayoutParams) arg1).$init(arg2, i1);
                    ((api.android.view.View) o0).setLayoutParams(arg1);
                    block = 5; continue;
                case 2:
                    iA1 = 1;
                    ((api.android.view.View) o0).setFocusable(iA1);
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabClickListener;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener.$allocate();
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener) arg1).$init(self);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabClickListener = arg1;
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabClickListener;
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).post(o0);
                case 2:
                    return;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.android.view.View) self).$parent$onConfigurationChanged(arg1);
        arg1 = ((api.android.view.View) self).getContext();
        arg1 = api.androidx.appcompat.view.ActionBarPolicy.get(arg1);
        i0 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getTabContainerHeight();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).setContentHeight(i0);
        iA1 = ((api.androidx.appcompat.view.ActionBarPolicy) arg1).getStackedTabMaxWidth();
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mStackedTabMaxWidth = iA1;
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSelector;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).removeCallbacks(o0);
                case 2:
                    return;
            }
        }
    }

    /** onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemSelected(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.class);
        arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) arg2).getTab();
        ((api.androidx.appcompat.app.ActionBar$Tab) arg1).select();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    i2 = 0x40000000;
                    if (arg2 != i2) { block = 2; continue; }
                case 1:
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i3 = i0;
                case 3:
                    ((api.android.widget.HorizontalScrollView) self).setFillViewport(i3);
                    o4 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    i4 = ((api.android.view.ViewGroup) o4).getChildCount();
                    if (i4 <= i1) { block = 10; continue; }
                case 4:
                    if (arg2 == i2) { block = 6; continue; }
                case 5:
                    i1 = -2147483648;
                    if (arg2 != i1) { block = 10; continue; }
                case 6:
                    arg2 = 2;
                    if (i4 <= arg2) { block = 8; continue; }
                case 7:
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i1 = 0x3ecccccd;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i1));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mMaxTabWidth = arg2;
                    block = 9; continue;
                case 8:
                    i1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = i1 / arg2;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mMaxTabWidth = i1;
                case 9:
                    arg2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mMaxTabWidth;
                    i1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mStackedTabMaxWidth;
                    arg2 = api.java.lang.Math.min(arg2, i1);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mMaxTabWidth = arg2;
                    block = 11; continue;
                case 10:
                    arg2 = -1;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mMaxTabWidth = arg2;
                case 11:
                    arg2 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mContentHeight;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i2);
                    if (i3 != 0) { block = 16; continue; }
                case 12:
                    i1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    ((api.android.view.View) o1).measure(i0, arg2);
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    i1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    if (i0 <= i1) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).performCollapse();
                    block = 17; continue;
                case 15:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).performExpand();
                    block = 17; continue;
                case 16:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).performExpand();
                case 17:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    ((api.android.widget.HorizontalScrollView) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    if (i3 == 0) { block = 20; continue; }
                case 18:
                    if (i0 == arg1) { block = 20; continue; }
                case 19:
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mSelectedTabIndex;
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).setTabSelected(arg1);
                case 20:
                    return;
            }
        }
    }

    /** onNothingSelected(Landroid/widget/AdapterView;)V */
    public static void onNothingSelected(Object self, Object arg1) throws Throwable {
        return;
    }

    /** removeAllTabs()V */
    public static void removeAllTabs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    ((api.android.view.ViewGroup) o0).removeAllViews();
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.AbsSpinner) o0).getAdapter();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.class);
                    ((api.android.widget.BaseAdapter) o0).notifyDataSetChanged();
                case 2:
                    i0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).requestLayout();
                case 4:
                    return;
            }
        }
    }

    /** removeTabAt(I)V */
    public static void removeTabAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    ((api.android.view.ViewGroup) o0).removeViewAt(arg1);
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.widget.AbsSpinner) oA1).getAdapter();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.class);
                    ((api.android.widget.BaseAdapter) oA1).notifyDataSetChanged();
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).requestLayout();
                case 4:
                    return;
            }
        }
    }

    /** setAllowCollapse(Z)V */
    public static void setAllowCollapse(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse = arg1;
        return;
    }

    /** setContentHeight(I)V */
    public static void setContentHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mContentHeight = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setTabSelected(I)V */
    public static void setTabSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mSelectedTabIndex = arg1;
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    i0 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o3 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    o3 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    if (i2 != arg1) { block = 4; continue; }
                case 3:
                    i4 = 1;
                    block = 5; continue;
                case 4:
                    i4 = i1;
                case 5:
                    ((api.android.view.View) o3).setSelected(i4);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).animateToTab(arg1);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    if (arg1 < 0) { block = 11; continue; }
                case 10:
                    ((api.android.widget.AdapterView) o0).setSelection(arg1);
                case 11:
                    return;
            }
        }
    }

    /** updateTab(I)V */
    public static void updateTab(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabLayout;
                    oA1 = ((api.android.view.ViewGroup) o0).getChildAt(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ScrollingTabContainerView$TabView.class);
                    ((api.androidx.appcompat.widget.ScrollingTabContainerView$TabView) oA1).update();
                    oA1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mTabSpinner;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.widget.AbsSpinner) oA1).getAdapter();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.class);
                    ((api.android.widget.BaseAdapter) oA1).notifyDataSetChanged();
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.ScrollingTabContainerView) self).mAllowCollapse;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).requestLayout();
                case 4:
                    return;
            }
        }
    }
}
