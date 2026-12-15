package lowered.androidx.preference;

/** Preference.java (androidx.preference.Preference) */
public final class Preference {
    public static final String CLIPBOARD_ID = "Preference";
    public static final int DEFAULT_ORDER = 2147483647;
    public boolean mAllowDividerAbove;
    public boolean mAllowDividerBelow;
    public boolean mBaseMethodCalled;
    /** Landroid/view/View$OnClickListener; */
    public Object mClickListener;
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mCopyingEnabled;
    /** Ljava/lang/Object; */
    public Object mDefaultValue;
    public String mDependencyKey;
    public boolean mDependencyMet;
    /** Ljava/util/List; */
    public Object mDependents;
    public boolean mEnabled;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    public String mFragment;
    public boolean mHasId;
    public boolean mHasSingleLineTitleAttr;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    public int mIconResId;
    public boolean mIconSpaceReserved;
    public long mId;
    /** Landroid/content/Intent; */
    public Object mIntent;
    public String mKey;
    public int mLayoutResId;
    /** Landroidx/preference/Preference$OnPreferenceChangeInternalListener; */
    public Object mListener;
    /** Landroidx/preference/Preference$OnPreferenceChangeListener; */
    public Object mOnChangeListener;
    /** Landroidx/preference/Preference$OnPreferenceClickListener; */
    public Object mOnClickListener;
    /** Landroidx/preference/Preference$OnPreferenceCopyListener; */
    public Object mOnCopyListener;
    public int mOrder;
    public boolean mParentDependencyMet;
    /** Landroidx/preference/PreferenceGroup; */
    public Object mParentGroup;
    public boolean mPersistent;
    /** Landroidx/preference/PreferenceDataStore; */
    public Object mPreferenceDataStore;
    /** Landroidx/preference/PreferenceManager; */
    public Object mPreferenceManager;
    public boolean mRequiresKey;
    public boolean mSelectable;
    public boolean mShouldDisableView;
    public boolean mSingleLineTitle;
    /** Ljava/lang/CharSequence; */
    public Object mSummary;
    /** Landroidx/preference/Preference$SummaryProvider; */
    public Object mSummaryProvider;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    public int mViewId;
    public boolean mVisible;
    public boolean mWasDetached;
    public int mWidgetLayoutResId;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.Preference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.preferenceStyle;
        i1 = 0x101008e;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.Preference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.Preference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0x7fffffff;
                    ((api.androidx.preference.Preference) self).mOrder = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.preference.Preference) self).mViewId = i1;
                    i2 = 1;
                    ((api.androidx.preference.Preference) self).mEnabled = i2;
                    ((api.androidx.preference.Preference) self).mSelectable = i2;
                    ((api.androidx.preference.Preference) self).mPersistent = i2;
                    ((api.androidx.preference.Preference) self).mDependencyMet = i2;
                    ((api.androidx.preference.Preference) self).mParentDependencyMet = i2;
                    ((api.androidx.preference.Preference) self).mVisible = i2;
                    ((api.androidx.preference.Preference) self).mAllowDividerAbove = i2;
                    ((api.androidx.preference.Preference) self).mAllowDividerBelow = i2;
                    ((api.androidx.preference.Preference) self).mSingleLineTitle = i2;
                    ((api.androidx.preference.Preference) self).mShouldDisableView = i2;
                    i3 = api.androidx.preference.R$layout.preference;
                    ((api.androidx.preference.Preference) self).mLayoutResId = i3;
                    o3 = api.androidx.preference.Preference$1.$allocate();
                    ((api.androidx.preference.Preference$1) o3).$init(self);
                    ((api.androidx.preference.Preference) self).mClickListener = o3;
                    ((api.androidx.preference.Preference) self).mContext = arg1;
                    o3 = api.androidx.preference.R$styleable.Preference;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o3, arg3, arg4);
                    iA2 = api.androidx.preference.R$styleable.Preference_icon;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_icon;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getResourceId(arg1, iA2, arg3, i1);
                    ((api.androidx.preference.Preference) self).mIconResId = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_key;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_key;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mKey = arg2;
                    iA2 = api.androidx.preference.R$styleable.Preference_title;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_title;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getText(arg1, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mTitle = arg2;
                    iA2 = api.androidx.preference.R$styleable.Preference_summary;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_summary;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getText(arg1, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mSummary = arg2;
                    iA2 = api.androidx.preference.R$styleable.Preference_order;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_order;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getInt(arg1, iA2, arg3, i0);
                    ((api.androidx.preference.Preference) self).mOrder = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_fragment;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_fragment;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mFragment = arg2;
                    iA2 = api.androidx.preference.R$styleable.Preference_layout;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_layout;
                    arg4 = api.androidx.preference.R$layout.preference;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getResourceId(arg1, iA2, arg3, arg4);
                    ((api.androidx.preference.Preference) self).mLayoutResId = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_widgetLayout;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_widgetLayout;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getResourceId(arg1, iA2, arg3, i1);
                    ((api.androidx.preference.Preference) self).mWidgetLayoutResId = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_enabled;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_enabled;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i2);
                    ((api.androidx.preference.Preference) self).mEnabled = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_selectable;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_selectable;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i2);
                    ((api.androidx.preference.Preference) self).mSelectable = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_persistent;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_persistent;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i2);
                    ((api.androidx.preference.Preference) self).mPersistent = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_dependency;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_dependency;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mDependencyKey = arg2;
                    iA2 = api.androidx.preference.R$styleable.Preference_allowDividerAbove;
                    arg3 = ((api.androidx.preference.Preference) self).mSelectable;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mAllowDividerAbove = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_allowDividerBelow;
                    arg3 = ((api.androidx.preference.Preference) self).mSelectable;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, arg3);
                    ((api.androidx.preference.Preference) self).mAllowDividerBelow = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_defaultValue;
                    iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = api.androidx.preference.R$styleable.Preference_defaultValue;
                    arg2 = ((api.androidx.preference.Preference) self).onGetDefaultValue(arg1, iA2);
                    ((api.androidx.preference.Preference) self).mDefaultValue = arg2;
                    block = 4; continue;
                case 2:
                    iA2 = api.androidx.preference.R$styleable.Preference_android_defaultValue;
                    iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    iA2 = api.androidx.preference.R$styleable.Preference_android_defaultValue;
                    arg2 = ((api.androidx.preference.Preference) self).onGetDefaultValue(arg1, iA2);
                    ((api.androidx.preference.Preference) self).mDefaultValue = arg2;
                case 4:
                    iA2 = api.androidx.preference.R$styleable.Preference_shouldDisableView;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_shouldDisableView;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i2);
                    ((api.androidx.preference.Preference) self).mShouldDisableView = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_singleLineTitle;
                    iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    ((api.androidx.preference.Preference) self).mHasSingleLineTitleAttr = iA2;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    iA2 = api.androidx.preference.R$styleable.Preference_singleLineTitle;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_singleLineTitle;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i2);
                    ((api.androidx.preference.Preference) self).mSingleLineTitle = iA2;
                case 6:
                    iA2 = api.androidx.preference.R$styleable.Preference_iconSpaceReserved;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_iconSpaceReserved;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, i1);
                    ((api.androidx.preference.Preference) self).mIconSpaceReserved = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_isPreferenceVisible;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, i2);
                    ((api.androidx.preference.Preference) self).mVisible = iA2;
                    iA2 = api.androidx.preference.R$styleable.Preference_enableCopying;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, i1);
                    ((api.androidx.preference.Preference) self).mCopyingEnabled = iA2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** dispatchSetInitialValue()V */
    public static void dispatchSetInitialValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).mDefaultValue;
                    ((api.androidx.preference.Preference) self).onSetInitialValue(i1, o0);
                    return;
                case 2:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.preference.Preference) self).getSharedPreferences();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    i0 = ((api.android.content.SharedPreferences) o0).contains(o2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.Preference) self).onSetInitialValue(i1, o0);
                    block = 8; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mDefaultValue;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.preference.Preference) self).onSetInitialValue(i1, o0);
                case 8:
                    return;
            }
        }
    }

    /** registerDependency()V */
    public static void registerDependency(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mDependencyKey;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mDependencyKey;
                    o0 = ((api.androidx.preference.Preference) self).findPreferenceInHierarchy(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.Preference) o0).registerDependent(self);
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Dependency \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.preference.Preference) self).mDependencyKey;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\" not found for preference \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\" (title: \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.preference.Preference) self).mTitle;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = "\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** registerDependent(Landroidx/preference/Preference;)V */
    public static void registerDependent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mDependents;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.preference.Preference) self).mDependents = o0;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mDependents;
                    ((api.java.util.List) o0).add(arg1);
                    i0 = ((api.androidx.preference.Preference) self).shouldDisableDependents();
                    ((api.androidx.preference.Preference) arg1).onDependencyChanged(self, i0);
                    return;
            }
        }
    }

    /** setEnabledStateOnViews(Landroid/view/View;Z)V */
    public static void setEnabledStateOnViews(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) arg1).setEnabled(arg2);
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    ((api.androidx.preference.Preference) self).setEnabledStateOnViews(o1, arg2);
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** tryCommit(Landroid/content/SharedPreferences$Editor;)V */
    public static void tryCommit(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    i0 = ((api.androidx.preference.PreferenceManager) o0).shouldCommit();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.SharedPreferences$Editor) arg1).apply();
                case 2:
                    return;
            }
        }
    }

    /** unregisterDependency()V */
    public static void unregisterDependency(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mDependencyKey;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).findPreferenceInHierarchy(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.preference.Preference) o0).unregisterDependent(self);
                case 3:
                    return;
            }
        }
    }

    /** unregisterDependent(Landroidx/preference/Preference;)V */
    public static void unregisterDependent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mDependents;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** assignParent(Landroidx/preference/PreferenceGroup;)V */
    public static void assignParent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).mParentGroup;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This preference already has a parent. You must remove the existing parent before assigning a new one.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.androidx.preference.Preference) self).mParentGroup = arg1;
                    return;
            }
        }
    }

    /** callChangeListener(Ljava/lang/Object;)Z */
    public static int callChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mOnChangeListener;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.preference.Preference$OnPreferenceChangeListener) o0).onPreferenceChange(self, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** clearWasDetached()V */
    public static void clearWasDetached(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.Preference) self).mWasDetached = i0;
        return;
    }

    /** compareTo(Landroidx/preference/Preference;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mOrder;
                    i1 = ((api.androidx.preference.Preference) arg1).mOrder;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = i0 - i1;
                    return i0;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mTitle;
                    o1 = ((api.androidx.preference.Preference) arg1).mTitle;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    iA1 = -1;
                    return iA1;
                case 8:
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    arg1 = ((api.androidx.preference.Preference) arg1).mTitle;
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    iA1 = ((api.java.lang.String) o0).compareToIgnoreCase(arg1);
                    return iA1;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.Preference.class);
        iA1 = ((api.androidx.preference.Preference) self).compareTo(arg1);
        return iA1;
    }

    /** dispatchRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).hasKey();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.Preference) self).mBaseMethodCalled = i0;
                    ((api.androidx.preference.Preference) self).onRestoreInstanceState(arg1);
                    iA1 = ((api.androidx.preference.Preference) self).mBaseMethodCalled;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Derived class did not call super.onRestoreInstanceState()";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** dispatchSaveInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).hasKey();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.Preference) self).mBaseMethodCalled = i0;
                    o0 = ((api.androidx.preference.Preference) self).onSaveInstanceState();
                    i1 = ((api.androidx.preference.Preference) self).mBaseMethodCalled;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.os.Bundle) arg1).putParcelable(o1, o0);
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Derived class did not call super.onSaveInstanceState()";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** findPreferenceInHierarchy(Ljava/lang/String;)Landroidx/preference/Preference; */
    public static Object findPreferenceInHierarchy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.preference.PreferenceManager) o0).findPreference(arg1);
                    return arg1;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mContext;
        return o0;
    }

    /** getDependency()Ljava/lang/String; */
    public static Object getDependency(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mDependencyKey;
        return o0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mExtras;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.androidx.preference.Preference) self).mExtras = o0;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mExtras;
                    return o0;
            }
        }
    }

    /** getFilterableStringBuilder()Ljava/lang/StringBuilder; */
    public static Object getFilterableStringBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.preference.Preference) self).getTitle();
                    i2 = api.android.text.TextUtils.isEmpty(o1);
                    i3 = 32;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                case 2:
                    o1 = ((api.androidx.preference.Preference) self).getSummary();
                    i2 = api.android.text.TextUtils.isEmpty(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                case 4:
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    i1 = i1 + -1;
                    ((api.java.lang.StringBuilder) o0).setLength(i1);
                case 6:
                    return o0;
            }
        }
    }

    /** getFragment()Ljava/lang/String; */
    public static Object getFragment(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mFragment;
        return o0;
    }

    /** getIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).mIconResId;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.preference.Preference) self).mContext;
                    o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, i0);
                    ((api.androidx.preference.Preference) self).mIcon = o0;
                case 3:
                    o0 = ((api.androidx.preference.Preference) self).mIcon;
                    return o0;
            }
        }
    }

    /** getId()J */
    public static long getId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.preference.Preference) self).mId;
        return l0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mIntent;
        return o0;
    }

    /** getKey()Ljava/lang/String; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mKey;
        return o0;
    }

    /** getLayoutResource()I */
    public static int getLayoutResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mLayoutResId;
        return i0;
    }

    /** getOnPreferenceChangeListener()Landroidx/preference/Preference$OnPreferenceChangeListener; */
    public static Object getOnPreferenceChangeListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mOnChangeListener;
        return o0;
    }

    /** getOnPreferenceClickListener()Landroidx/preference/Preference$OnPreferenceClickListener; */
    public static Object getOnPreferenceClickListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mOnClickListener;
        return o0;
    }

    /** getOrder()I */
    public static int getOrder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mOrder;
        return i0;
    }

    /** getParent()Landroidx/preference/PreferenceGroup; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mParentGroup;
        return o0;
    }

    /** getPersistedBoolean(Z)Z */
    public static int getPersistedBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.androidx.preference.PreferenceDataStore) o0).getBoolean(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.content.SharedPreferences) o0).getBoolean(o1, arg1);
                    return arg1;
            }
        }
    }

    /** getPersistedFloat(F)F */
    public static float getPersistedFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(bits1);
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    bits1 = Float.floatToRawIntBits(((api.androidx.preference.PreferenceDataStore) o0).getFloat(o1, Float.intBitsToFloat(bits1)));
                    return Float.intBitsToFloat(bits1);
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    bits1 = Float.floatToRawIntBits(((api.android.content.SharedPreferences) o0).getFloat(o1, Float.intBitsToFloat(bits1)));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getPersistedInt(I)I */
    public static int getPersistedInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.androidx.preference.PreferenceDataStore) o0).getInt(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.content.SharedPreferences) o0).getInt(o1, arg1);
                    return arg1;
            }
        }
    }

    /** getPersistedLong(J)J */
    public static long getPersistedLong(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.androidx.preference.PreferenceDataStore) o0).getLong(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.content.SharedPreferences) o0).getLong(o1, arg1);
                    return arg1;
            }
        }
    }

    /** getPersistedString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getPersistedString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.androidx.preference.PreferenceDataStore) o0).getString(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.content.SharedPreferences) o0).getString(o1, arg1);
                    return arg1;
            }
        }
    }

    /** getPersistedStringSet(Ljava/util/Set;)Ljava/util/Set; */
    public static Object getPersistedStringSet(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.androidx.preference.PreferenceDataStore) o0).getStringSet(o1, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    o1 = ((api.androidx.preference.Preference) self).mKey;
                    arg1 = ((api.android.content.SharedPreferences) o0).getStringSet(o1, arg1);
                    return arg1;
            }
        }
    }

    /** getPreferenceDataStore()Landroidx/preference/PreferenceDataStore; */
    public static Object getPreferenceDataStore(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceDataStore;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getPreferenceDataStore();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getPreferenceManager()Landroidx/preference/PreferenceManager; */
    public static Object getPreferenceManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
        return o0;
    }

    /** getSharedPreferences()Landroid/content/SharedPreferences; */
    public static Object getSharedPreferences(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getSharedPreferences();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getShouldDisableView()Z */
    public static int getShouldDisableView(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mShouldDisableView;
        return i0;
    }

    /** getSummary()Ljava/lang/CharSequence; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getSummaryProvider();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).getSummaryProvider();
                    o0 = ((api.androidx.preference.Preference$SummaryProvider) o0).provideSummary(self);
                    return o0;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).mSummary;
                    return o0;
            }
        }
    }

    /** getSummaryProvider()Landroidx/preference/Preference$SummaryProvider; */
    public static Object getSummaryProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mSummaryProvider;
        return o0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mTitle;
        return o0;
    }

    /** getWidgetLayoutResource()I */
    public static int getWidgetLayoutResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mWidgetLayoutResId;
        return i0;
    }

    /** hasKey()Z */
    public static int hasKey(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.Preference) self).mKey;
        i0 = api.android.text.TextUtils.isEmpty(o0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** isCopyingEnabled()Z */
    public static int isCopyingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mCopyingEnabled;
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).mDependencyMet;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.preference.Preference) self).mParentDependencyMet;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isIconSpaceReserved()Z */
    public static int isIconSpaceReserved(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mIconSpaceReserved;
        return i0;
    }

    /** isPersistent()Z */
    public static int isPersistent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mPersistent;
        return i0;
    }

    /** isSelectable()Z */
    public static int isSelectable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mSelectable;
        return i0;
    }

    /** isShown()Z */
    public static int isShown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).isVisible();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getPreferenceScreen();
                    if (self != o0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).getParent();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i0 = ((api.androidx.preference.Preference) o0).isShown();
                    return i0;
            }
        }
    }

    /** isSingleLineTitle()Z */
    public static int isSingleLineTitle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mSingleLineTitle;
        return i0;
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mVisible;
        return i0;
    }

    /** notifyChanged()V */
    public static void notifyChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference$OnPreferenceChangeInternalListener) o0).onPreferenceChange(self);
                case 2:
                    return;
            }
        }
    }

    /** notifyDependencyChange(Z)V */
    public static void notifyDependencyChange(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mDependents;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.preference.Preference.class);
                    ((api.androidx.preference.Preference) o3).onDependencyChanged(self, arg1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** notifyHierarchyChanged()V */
    public static void notifyHierarchyChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference$OnPreferenceChangeInternalListener) o0).onPreferenceHierarchyChange(self);
                case 2:
                    return;
            }
        }
    }

    /** onAttached()V */
    public static void onAttached(Object self) throws Throwable {
        ((api.androidx.preference.Preference) self).registerDependency();
        return;
    }

    /** onAttachedToHierarchy(Landroidx/preference/PreferenceManager;)V */
    public static void onAttachedToHierarchy(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).mPreferenceManager = arg1;
                    i0 = ((api.androidx.preference.Preference) self).mHasId;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.preference.PreferenceManager) arg1).getNextId();
                    ((api.androidx.preference.Preference) self).mId = l0;
                case 2:
                    ((api.androidx.preference.Preference) self).dispatchSetInitialValue();
                    return;
            }
        }
    }

    /** onAttachedToHierarchy(Landroidx/preference/PreferenceManager;J)V */
    public static void onAttachedToHierarchy$2(Object self, Object arg1, long arg2) throws Throwable {
        Object oA2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).mId = arg2;
                    iA2 = 1;
                    ((api.androidx.preference.Preference) self).mHasId = iA2;
                    iA2 = 0;
                    oA2 = null;
                case 1:
                    try {
                        ((api.androidx.preference.Preference) self).onAttachedToHierarchy(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.preference.Preference) self).mHasId = iA2;
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.androidx.preference.Preference) self).mHasId = iA2;
                    throw (Throwable) arg1;
            }
        }
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = ((api.androidx.preference.Preference) self).mClickListener;
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    i1 = ((api.androidx.preference.Preference) self).mViewId;
                    ((api.android.view.View) o0).setId(i1);
                    i1 = 0x1020010;
                    o1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    i2 = 8;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o5 = ((api.androidx.preference.Preference) self).getSummary();
                    i6 = api.android.text.TextUtils.isEmpty(o5);
                    if (i6 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.widget.TextView) o1).setText(o5);
                    ((api.android.view.View) o1).setVisibility(i3);
                    i1 = ((api.android.widget.TextView) o1).getCurrentTextColor();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 5; continue;
                case 3:
                    ((api.android.view.View) o1).setVisibility(i2);
                case 4:
                    o1 = o4;
                case 5:
                    i5 = 0x1020016;
                    o5 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    if (o5 == null) { block = 14; continue; }
                case 6:
                    o6 = ((api.androidx.preference.Preference) self).getTitle();
                    i7 = api.android.text.TextUtils.isEmpty(o6);
                    if (i7 != 0) { block = 13; continue; }
                case 7:
                    ((api.android.widget.TextView) o5).setText(o6);
                    ((api.android.view.View) o5).setVisibility(i3);
                    i6 = ((api.androidx.preference.Preference) self).mHasSingleLineTitleAttr;
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    i6 = ((api.androidx.preference.Preference) self).mSingleLineTitle;
                    ((api.android.widget.TextView) o5).setSingleLine(i6);
                case 9:
                    i6 = ((api.androidx.preference.Preference) self).isSelectable();
                    if (i6 != 0) { block = 14; continue; }
                case 10:
                    i6 = ((api.androidx.preference.Preference) self).isEnabled();
                    if (i6 == 0) { block = 14; continue; }
                case 11:
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.android.widget.TextView) o5).setTextColor(i1);
                    block = 14; continue;
                case 13:
                    ((api.android.view.View) o5).setVisibility(i2);
                case 14:
                    i1 = 0x1020006;
                    o1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    i5 = 4;
                    if (o1 == null) { block = 27; continue; }
                case 15:
                    i6 = ((api.androidx.preference.Preference) self).mIconResId;
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o7 == null) { block = 21; continue; }
                case 17:
                    o7 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o7 != null) { block = 19; continue; }
                case 18:
                    o7 = ((api.androidx.preference.Preference) self).mContext;
                    o6 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o7, i6);
                    ((api.androidx.preference.Preference) self).mIcon = o6;
                case 19:
                    o6 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    ((api.android.widget.ImageView) o1).setImageDrawable(o6);
                case 21:
                    o6 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    ((api.android.widget.ImageView) o1).setVisibility(i3);
                    block = 27; continue;
                case 23:
                    i6 = ((api.androidx.preference.Preference) self).mIconSpaceReserved;
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    i6 = i5;
                    block = 26; continue;
                case 25:
                    i6 = i2;
                case 26:
                    ((api.android.widget.ImageView) o1).setVisibility(i6);
                case 27:
                    i1 = api.androidx.preference.R$id.icon_frame;
                    o1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i1);
                    if (o1 != null) { block = 29; continue; }
                case 28:
                    i1 = 0x102003e;
                    o1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i1);
                case 29:
                    if (o1 == null) { block = 35; continue; }
                case 30:
                    o6 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o6 == null) { block = 32; continue; }
                case 31:
                    ((api.android.view.View) o1).setVisibility(i3);
                    block = 35; continue;
                case 32:
                    i3 = ((api.androidx.preference.Preference) self).mIconSpaceReserved;
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    i2 = i5;
                case 34:
                    ((api.android.view.View) o1).setVisibility(i2);
                case 35:
                    i1 = ((api.androidx.preference.Preference) self).mShouldDisableView;
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    i1 = ((api.androidx.preference.Preference) self).isEnabled();
                    ((api.androidx.preference.Preference) self).setEnabledStateOnViews(o0, i1);
                    block = 38; continue;
                case 37:
                    i1 = 1;
                    ((api.androidx.preference.Preference) self).setEnabledStateOnViews(o0, i1);
                case 38:
                    i1 = ((api.androidx.preference.Preference) self).isSelectable();
                    ((api.android.view.View) o0).setFocusable(i1);
                    ((api.android.view.View) o0).setClickable(i1);
                    i2 = ((api.androidx.preference.Preference) self).mAllowDividerAbove;
                    ((api.androidx.preference.PreferenceViewHolder) arg1).setDividerAllowedAbove(i2);
                    i2 = ((api.androidx.preference.Preference) self).mAllowDividerBelow;
                    ((api.androidx.preference.PreferenceViewHolder) arg1).setDividerAllowedBelow(i2);
                    iA1 = ((api.androidx.preference.Preference) self).isCopyingEnabled();
                    if (iA1 == 0) { block = 41; continue; }
                case 39:
                    o2 = ((api.androidx.preference.Preference) self).mOnCopyListener;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    o2 = api.androidx.preference.Preference$OnPreferenceCopyListener.$allocate();
                    ((api.androidx.preference.Preference$OnPreferenceCopyListener) o2).$init(self);
                    ((api.androidx.preference.Preference) self).mOnCopyListener = o2;
                case 41:
                    if (iA1 == 0) { block = 43; continue; }
                case 42:
                    o2 = ((api.androidx.preference.Preference) self).mOnCopyListener;
                    block = 44; continue;
                case 43:
                    o2 = o4;
                case 44:
                    ((api.android.view.View) o0).setOnCreateContextMenuListener(o2);
                    ((api.android.view.View) o0).setLongClickable(iA1);
                    if (iA1 == 0) { block = 47; continue; }
                case 45:
                    if (i1 != 0) { block = 47; continue; }
                case 46:
                    api.androidx.core.view.ViewCompat.setBackground(o0, o4);
                case 47:
                    return;
            }
        }
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        return;
    }

    /** onDependencyChanged(Landroidx/preference/Preference;Z)V */
    public static void onDependencyChanged(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.preference.Preference) self).mDependencyMet;
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = arg2 ^ 1;
                    ((api.androidx.preference.Preference) self).mDependencyMet = iA1;
                    iA1 = ((api.androidx.preference.Preference) self).shouldDisableDependents();
                    ((api.androidx.preference.Preference) self).notifyDependencyChange(iA1);
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** onDetached()V */
    public static void onDetached(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.preference.Preference) self).unregisterDependency();
        i0 = 1;
        ((api.androidx.preference.Preference) self).mWasDetached = i0;
        return;
    }

    /** onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object; */
    public static Object onGetDefaultValue(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onInitializeAccessibilityNodeInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onParentChanged(Landroidx/preference/Preference;Z)V */
    public static void onParentChanged(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.preference.Preference) self).mParentDependencyMet;
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    iA1 = arg2 ^ 1;
                    ((api.androidx.preference.Preference) self).mParentDependencyMet = iA1;
                    iA1 = ((api.androidx.preference.Preference) self).shouldDisableDependents();
                    ((api.androidx.preference.Preference) self).notifyDependencyChange(iA1);
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** onPrepareForRemoval()V */
    public static void onPrepareForRemoval(Object self) throws Throwable {
        ((api.androidx.preference.Preference) self).unregisterDependency();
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
                    i0 = 1;
                    ((api.androidx.preference.Preference) self).mBaseMethodCalled = i0;
                    o0 = api.android.view.AbsSavedState.EMPTY_STATE;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Wrong state class -- expecting Preference State";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.preference.Preference) self).mBaseMethodCalled = i0;
        o0 = api.android.view.AbsSavedState.EMPTY_STATE;
        return o0;
    }

    /** onSetInitialValue(Ljava/lang/Object;)V */
    public static void onSetInitialValue(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSetInitialValue(ZLjava/lang/Object;)V */
    public static void onSetInitialValue$2(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.preference.Preference) self).onSetInitialValue(arg2);
        return;
    }

    /** peekExtras()Landroid/os/Bundle; */
    public static Object peekExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mExtras;
        return o0;
    }

    /** performClick()V */
    public static void performClick(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).isEnabled();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).isSelectable();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    ((api.androidx.preference.Preference) self).onClick();
                    o0 = ((api.androidx.preference.Preference) self).mOnClickListener;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.preference.Preference$OnPreferenceClickListener) o0).onPreferenceClick(self);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getOnPreferenceTreeClickListener();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    i0 = ((api.androidx.preference.PreferenceManager$OnPreferenceTreeClickListener) o0).onPreferenceTreeClick(self);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o0 = ((api.androidx.preference.Preference) self).mIntent;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.preference.Preference) self).getContext();
                    o1 = ((api.androidx.preference.Preference) self).mIntent;
                    ((api.android.content.Context) o0).startActivity(o1);
                case 12:
                    return;
            }
        }
    }

    /** performClick(Landroid/view/View;)V */
    public static void performClick$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).performClick();
        return;
    }

    /** persistBoolean(Z)Z */
    public static int persistBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    i0 = arg1 ^ 1;
                    i0 = ((api.androidx.preference.Preference) self).getPersistedBoolean(i0);
                    i1 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putBoolean(o2, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putBoolean(o2, arg1);
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** persistFloat(F)Z */
    public static int persistFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    bits1 = 0;
                    oA1 = null;
                    return bits1;
                case 2:
                    i0 = 0x7fc00000;
                    i0 = Float.floatToRawIntBits(((api.androidx.preference.Preference) self).getPersistedFloat(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putFloat(o2, Float.intBitsToFloat(bits1));
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putFloat(o2, Float.intBitsToFloat(bits1));
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** persistInt(I)Z */
    public static int persistInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    i0 = ~arg1;
                    i0 = ((api.androidx.preference.Preference) self).getPersistedInt(i0);
                    i1 = 1;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putInt(o2, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putInt(o2, arg1);
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** persistLong(J)Z */
    public static int persistLong(Object self, long arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
                case 2:
                    l0 = ~arg1;
                    l0 = ((api.androidx.preference.Preference) self).getPersistedLong(l0);
                    i0 = Long.compare(arg1, l0);
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putLong(o2, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putLong(o2, arg1);
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** persistString(Ljava/lang/String;)Z */
    public static int persistString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.preference.Preference) self).getPersistedString(o0);
                    i0 = api.android.text.TextUtils.$equals(arg1, o0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putString(o2, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putString(o2, arg1);
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** persistStringSet(Ljava/util/Set;)Z */
    public static int persistStringSet(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).shouldPersist();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.preference.Preference) self).getPersistedStringSet(o0);
                    i0 = ((api.java.util.Set) arg1).$equals(o0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceDataStore();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.androidx.preference.PreferenceDataStore) o0).putStringSet(o2, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getEditor();
                    o2 = ((api.androidx.preference.Preference) self).mKey;
                    ((api.android.content.SharedPreferences$Editor) o0).putStringSet(o2, arg1);
                    ((api.androidx.preference.Preference) self).tryCommit(o0);
                case 7:
                    return i1;
            }
        }
    }

    /** requireKey()V */
    public static void requireKey(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mKey;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.preference.Preference) self).mRequiresKey = i0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Preference does not have a key assigned.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** restoreHierarchyState(Landroid/os/Bundle;)V */
    public static void restoreHierarchyState(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).dispatchRestoreInstanceState(arg1);
        return;
    }

    /** saveHierarchyState(Landroid/os/Bundle;)V */
    public static void saveHierarchyState(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).dispatchSaveInstanceState(arg1);
        return;
    }

    /** setCopyingEnabled(Z)V */
    public static void setCopyingEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mCopyingEnabled;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mCopyingEnabled = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setDefaultValue(Ljava/lang/Object;)V */
    public static void setDefaultValue(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mDefaultValue = arg1;
        return;
    }

    /** setDependency(Ljava/lang/String;)V */
    public static void setDependency(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).unregisterDependency();
        ((api.androidx.preference.Preference) self).mDependencyKey = arg1;
        ((api.androidx.preference.Preference) self).registerDependency();
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mEnabled;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mEnabled = arg1;
                    arg1 = ((api.androidx.preference.Preference) self).shouldDisableDependents();
                    ((api.androidx.preference.Preference) self).notifyDependencyChange(arg1);
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setFragment(Ljava/lang/String;)V */
    public static void setFragment(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mFragment = arg1;
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).mContext;
        o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.preference.Preference) self).setIcon(o0);
        ((api.androidx.preference.Preference) self).mIconResId = arg1;
        return;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mIcon;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mIcon = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.preference.Preference) self).mIconResId = iA1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setIconSpaceReserved(Z)V */
    public static void setIconSpaceReserved(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mIconSpaceReserved;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mIconSpaceReserved = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setIntent(Landroid/content/Intent;)V */
    public static void setIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mIntent = arg1;
        return;
    }

    /** setKey(Ljava/lang/String;)V */
    public static void setKey(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).mKey = arg1;
                    iA1 = ((api.androidx.preference.Preference) self).mRequiresKey;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.preference.Preference) self).hasKey();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.preference.Preference) self).requireKey();
                case 3:
                    return;
            }
        }
    }

    /** setLayoutResource(I)V */
    public static void setLayoutResource(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mLayoutResId = arg1;
        return;
    }

    /** setOnPreferenceChangeInternalListener(Landroidx/preference/Preference$OnPreferenceChangeInternalListener;)V */
    public static void setOnPreferenceChangeInternalListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mListener = arg1;
        return;
    }

    /** setOnPreferenceChangeListener(Landroidx/preference/Preference$OnPreferenceChangeListener;)V */
    public static void setOnPreferenceChangeListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mOnChangeListener = arg1;
        return;
    }

    /** setOnPreferenceClickListener(Landroidx/preference/Preference$OnPreferenceClickListener;)V */
    public static void setOnPreferenceClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mOnClickListener = arg1;
        return;
    }

    /** setOrder(I)V */
    public static void setOrder(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mOrder;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mOrder = arg1;
                    ((api.androidx.preference.Preference) self).notifyHierarchyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setPersistent(Z)V */
    public static void setPersistent(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mPersistent = arg1;
        return;
    }

    /** setPreferenceDataStore(Landroidx/preference/PreferenceDataStore;)V */
    public static void setPreferenceDataStore(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mPreferenceDataStore = arg1;
        return;
    }

    /** setSelectable(Z)V */
    public static void setSelectable(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mSelectable;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mSelectable = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setShouldDisableView(Z)V */
    public static void setShouldDisableView(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mShouldDisableView;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mShouldDisableView = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setSingleLineTitle(Z)V */
    public static void setSingleLineTitle(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.preference.Preference) self).mHasSingleLineTitleAttr = i0;
        ((api.androidx.preference.Preference) self).mSingleLineTitle = arg1;
        return;
    }

    /** setSummary(I)V */
    public static void setSummary(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).mContext;
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.Preference) self).setSummary(oA1);
        return;
    }

    /** setSummary(Ljava/lang/CharSequence;)V */
    public static void setSummary$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getSummaryProvider();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).mSummary;
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.preference.Preference) self).mSummary = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 3:
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Preference already has a SummaryProvider set.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setSummaryProvider(Landroidx/preference/Preference$SummaryProvider;)V */
    public static void setSummaryProvider(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mSummaryProvider = arg1;
        ((api.androidx.preference.Preference) self).notifyChanged();
        return;
    }

    /** setTitle(I)V */
    public static void setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).mContext;
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.Preference) self).setTitle(oA1);
        return;
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mTitle;
                    i0 = api.android.text.TextUtils.$equals(arg1, o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mTitle = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setViewId(I)V */
    public static void setViewId(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mViewId = arg1;
        return;
    }

    /** setVisible(Z)V */
    public static void setVisible(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.Preference) self).mVisible;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).mVisible = arg1;
                    oA1 = ((api.androidx.preference.Preference) self).mListener;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.preference.Preference$OnPreferenceChangeInternalListener) oA1).onPreferenceVisibilityChange(self);
                case 3:
                    return;
            }
        }
    }

    /** setWidgetLayoutResource(I)V */
    public static void setWidgetLayoutResource(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).mWidgetLayoutResId = arg1;
        return;
    }

    /** shouldDisableDependents()Z */
    public static int shouldDisableDependents(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).isEnabled();
        i0 = i0 ^ 1;
        return i0;
    }

    /** shouldPersist()Z */
    public static int shouldPersist(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).mPreferenceManager;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).isPersistent();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.preference.Preference) self).hasKey();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).getFilterableStringBuilder();
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** wasDetached()Z */
    public static int wasDetached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).mWasDetached;
        return i0;
    }
}
