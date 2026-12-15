package lowered.androidx.fragment.app;

/** FragmentTabHost.java (androidx.fragment.app.FragmentTabHost) */
public final class FragmentTabHost {
    public boolean mAttached;
    public int mContainerId;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    /** Landroidx/fragment/app/FragmentTabHost$TabInfo; */
    public Object mLastTab;
    /** Landroid/widget/TabHost$OnTabChangeListener; */
    public Object mOnTabChangeListener;
    /** Landroid/widget/FrameLayout; */
    public Object mRealTabContent;
    /** Ljava/util/ArrayList; */
    public Object mTabs;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.widget.TabHost) self).$init(arg1, o0);
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.fragment.app.FragmentTabHost) self).mTabs = o1;
        ((api.androidx.fragment.app.FragmentTabHost) self).initFragmentTabHost(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.android.widget.TabHost) self).$init(arg1, arg2);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentTabHost) self).mTabs = o0;
        ((api.androidx.fragment.app.FragmentTabHost) self).initFragmentTabHost(arg1, arg2);
        return;
    }

    /** doTabChanged(Ljava/lang/String;Landroidx/fragment/app/FragmentTransaction;)Landroidx/fragment/app/FragmentTransaction; */
    public static Object doTabChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentTabHost) self).getTabInfoForTag(arg1);
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mLastTab;
                    if (o0 == arg1) { block = 11; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    arg2 = ((api.androidx.fragment.app.FragmentManager) arg2).beginTransaction();
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mLastTab;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o0).fragment;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.fragment.app.FragmentTransaction) arg2).detach(o0);
                case 6:
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).fragment;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getFragmentFactory();
                    o1 = ((api.androidx.fragment.app.FragmentTabHost) self).mContext;
                    o1 = ((api.android.content.Context) o1).getClassLoader();
                    o2 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).clss;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o0 = ((api.androidx.fragment.app.FragmentFactory) o0).instantiate(o1, o2);
                    ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).fragment = o0;
                    o1 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).args;
                    ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
                    i0 = ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId;
                    o1 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).fragment;
                    o2 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) arg1).tag;
                    ((api.androidx.fragment.app.FragmentTransaction) arg2).add(i0, o1, o2);
                    block = 10; continue;
                case 9:
                    ((api.androidx.fragment.app.FragmentTransaction) arg2).attach(o0);
                case 10:
                    ((api.androidx.fragment.app.FragmentTabHost) self).mLastTab = arg1;
                case 11:
                    return arg2;
            }
        }
    }

    /** ensureContent()V */
    public static void ensureContent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mRealTabContent;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId;
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    ((api.androidx.fragment.app.FragmentTabHost) self).mRealTabContent = o0;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No tab content FrameLayout found for id ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** ensureHierarchy(Landroid/content/Context;)V */
    public static void ensureHierarchy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x1020013;
                    o1 = ((api.android.view.View) self).findViewById(i0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.android.widget.LinearLayout.$allocate();
                    ((api.android.widget.LinearLayout) o1).$init(arg1);
                    i2 = 1;
                    ((api.android.widget.LinearLayout) o1).setOrientation(i2);
                    o2 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i3 = -1;
                    ((api.android.widget.FrameLayout$LayoutParams) o2).$init(i3, i3);
                    ((api.android.view.ViewGroup) self).addView(o1, o2);
                    o2 = api.android.widget.TabWidget.$allocate();
                    ((api.android.widget.TabWidget) o2).$init(arg1);
                    ((api.android.view.View) o2).setId(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.LinearLayout) o2).setOrientation(i0);
                    o4 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i5 = -2;
                    i6 = 0;
                    o6 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) o4).$init(i3, i5, Float.intBitsToFloat(i6));
                    ((api.android.view.ViewGroup) o1).addView(o2, o4);
                    o2 = api.android.widget.FrameLayout.$allocate();
                    ((api.android.widget.FrameLayout) o2).$init(arg1);
                    i4 = 0x1020011;
                    ((api.android.view.View) o2).setId(i4);
                    o4 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    ((api.android.widget.LinearLayout$LayoutParams) o4).$init(i0, i0, Float.intBitsToFloat(i6));
                    ((api.android.view.ViewGroup) o1).addView(o2, o4);
                    o2 = api.android.widget.FrameLayout.$allocate();
                    ((api.android.widget.FrameLayout) o2).$init(arg1);
                    ((api.androidx.fragment.app.FragmentTabHost) self).mRealTabContent = o2;
                    iA1 = ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId;
                    ((api.android.view.View) o2).setId(iA1);
                    arg1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i4 = 0x3f800000;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).$init(i3, i0, Float.intBitsToFloat(i4));
                    ((api.android.view.ViewGroup) o1).addView(o2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** getTabInfoForTag(Ljava/lang/String;)Landroidx/fragment/app/FragmentTabHost$TabInfo; */
    public static Object getTabInfoForTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mTabs;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentTabHost) self).mTabs;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentTabHost$TabInfo.class);
                    o3 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o2).tag;
                    i3 = ((api.java.lang.String) o3).$equals(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** initFragmentTabHost(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initFragmentTabHost(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        i0 = 0x10100f3;
        o0 = new int[] {i0};
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
        iA2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i1, i1);
        ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        ((api.android.widget.TabHost) self).$parent$setOnTabChangedListener(self);
        return;
    }

    /** addTab(Landroid/widget/TabHost$TabSpec;Ljava/lang/Class;Landroid/os/Bundle;)V */
    public static void addTab(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentTabHost$DummyTabFactory.$allocate();
                    o1 = ((api.androidx.fragment.app.FragmentTabHost) self).mContext;
                    ((api.androidx.fragment.app.FragmentTabHost$DummyTabFactory) o0).$init(o1);
                    ((api.android.widget.TabHost$TabSpec) arg1).setContent(o0);
                    o0 = ((api.android.widget.TabHost$TabSpec) arg1).getTag();
                    o1 = api.androidx.fragment.app.FragmentTabHost$TabInfo.$allocate();
                    ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o1).$init(o0, arg2, arg3);
                    iA2 = ((api.androidx.fragment.app.FragmentTabHost) self).mAttached;
                    if (iA2 == 0) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    arg2 = ((api.androidx.fragment.app.FragmentManager) arg2).findFragmentByTag(o0);
                    ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o1).fragment = arg2;
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    iA2 = ((api.androidx.fragment.app.Fragment) arg2).isDetached();
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    arg2 = ((api.androidx.fragment.app.FragmentManager) arg2).beginTransaction();
                    arg3 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o1).fragment;
                    ((api.androidx.fragment.app.FragmentTransaction) arg2).detach(arg3);
                    ((api.androidx.fragment.app.FragmentTransaction) arg2).commit();
                case 4:
                    arg2 = ((api.androidx.fragment.app.FragmentTabHost) self).mTabs;
                    ((api.java.util.ArrayList) arg2).add(o1);
                    ((api.android.widget.TabHost) self).addTab(arg1);
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.widget.TabHost) self).getCurrentTabTag();
                    o1 = ((api.androidx.fragment.app.FragmentTabHost) self).mTabs;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 10; continue; }
                case 2:
                    o4 = ((api.androidx.fragment.app.FragmentTabHost) self).mTabs;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.fragment.app.FragmentTabHost$TabInfo.class);
                    o5 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    o6 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o4).tag;
                    o5 = ((api.androidx.fragment.app.FragmentManager) o5).findFragmentByTag(o6);
                    ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o4).fragment = o5;
                    if (o5 == null) { block = 9; continue; }
                case 3:
                    i5 = ((api.androidx.fragment.app.Fragment) o5).isDetached();
                    if (i5 != 0) { block = 9; continue; }
                case 4:
                    o5 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o4).tag;
                    i5 = ((api.java.lang.String) o5).$equals(o0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.fragment.app.FragmentTabHost) self).mLastTab = o4;
                    block = 9; continue;
                case 6:
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    o2 = ((api.androidx.fragment.app.FragmentManager) o2).beginTransaction();
                case 8:
                    o4 = ((api.androidx.fragment.app.FragmentTabHost$TabInfo) o4).fragment;
                    ((api.androidx.fragment.app.FragmentTransaction) o2).detach(o4);
                case 9:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 10:
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentTabHost) self).mAttached = i1;
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).doTabChanged(o0, o2);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager) o0).executePendingTransactions();
                case 12:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentTabHost) self).mAttached = i0;
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.fragment.app.FragmentTabHost$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentTabHost$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.androidx.fragment.app.FragmentTabHost$SavedState) arg1).curTab;
                    ((api.android.widget.TabHost) self).setCurrentTabByTag(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.androidx.fragment.app.FragmentTabHost$SavedState.$allocate();
        ((api.androidx.fragment.app.FragmentTabHost$SavedState) o1).$init(o0);
        o0 = ((api.android.widget.TabHost) self).getCurrentTabTag();
        ((api.androidx.fragment.app.FragmentTabHost$SavedState) o1).curTab = o0;
        return o1;
    }

    /** onTabChanged(Ljava/lang/String;)V */
    public static void onTabChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.FragmentTabHost) self).mAttached;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).doTabChanged(arg1, o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.fragment.app.FragmentTransaction) o0).commit();
                case 3:
                    o0 = ((api.androidx.fragment.app.FragmentTabHost) self).mOnTabChangeListener;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.TabHost$OnTabChangeListener) o0).onTabChanged(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setOnTabChangedListener(Landroid/widget/TabHost$OnTabChangeListener;)V */
    public static void setOnTabChangedListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentTabHost) self).mOnTabChangeListener = arg1;
        return;
    }

    /** setup()V */
    public static void setup(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "Must call setup() that takes a Context and FragmentManager";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** setup(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V */
    public static void setup$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.fragment.app.FragmentTabHost) self).ensureHierarchy(arg1);
        ((api.android.widget.TabHost) self).$parent$setup();
        ((api.androidx.fragment.app.FragmentTabHost) self).mContext = arg1;
        ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager = arg2;
        ((api.androidx.fragment.app.FragmentTabHost) self).ensureContent();
        return;
    }

    /** setup(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V */
    public static void setup$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.FragmentTabHost) self).ensureHierarchy(arg1);
                    ((api.android.widget.TabHost) self).$parent$setup();
                    ((api.androidx.fragment.app.FragmentTabHost) self).mContext = arg1;
                    ((api.androidx.fragment.app.FragmentTabHost) self).mFragmentManager = arg2;
                    ((api.androidx.fragment.app.FragmentTabHost) self).mContainerId = arg3;
                    ((api.androidx.fragment.app.FragmentTabHost) self).ensureContent();
                    arg1 = ((api.androidx.fragment.app.FragmentTabHost) self).mRealTabContent;
                    ((api.android.view.View) arg1).setId(arg3);
                    iA1 = ((api.android.view.View) self).getId();
                    iA2 = -1;
                    if (iA1 != iA2) { block = 2; continue; }
                case 1:
                    iA1 = 0x1020012;
                    ((api.android.view.View) self).setId(iA1);
                case 2:
                    return;
            }
        }
    }
}
