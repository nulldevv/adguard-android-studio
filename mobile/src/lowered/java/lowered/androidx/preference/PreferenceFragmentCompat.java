package lowered.androidx.preference;

/** PreferenceFragmentCompat.java (androidx.preference.PreferenceFragmentCompat) */
public abstract class PreferenceFragmentCompat {
    public static final String ARG_PREFERENCE_ROOT = "androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT";
    public static final String DIALOG_FRAGMENT_TAG = "androidx.preference.PreferenceFragment.DIALOG";
    public static final int MSG_BIND_PREFERENCES = 1;
    public static final String PREFERENCES_TAG = "android:preferences";
    public static final String TAG = "PreferenceFragment";
    /** Landroidx/preference/PreferenceFragmentCompat$DividerDecoration; */
    public Object mDividerDecoration;
    /** Landroid/os/Handler; */
    public Object mHandler;
    public boolean mHavePrefs;
    public boolean mInitDone;
    public int mLayoutResId;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mList;
    /** Landroidx/preference/PreferenceManager; */
    public Object mPreferenceManager;
    /** Ljava/lang/Runnable; */
    public Object mRequestFocus;
    /** Ljava/lang/Runnable; */
    public Object mSelectPreferenceRunnable;

    /** onCreatePreferences(Landroid/os/Bundle;Ljava/lang/String;)V */
    public abstract void onCreatePreferences(Object arg1, String arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init();
        o0 = api.androidx.preference.PreferenceFragmentCompat$DividerDecoration.$allocate();
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) o0).$init(self);
        ((api.androidx.preference.PreferenceFragmentCompat) self).mDividerDecoration = o0;
        i0 = api.androidx.preference.R$layout.preference_list_fragment;
        ((api.androidx.preference.PreferenceFragmentCompat) self).mLayoutResId = i0;
        o0 = api.androidx.preference.PreferenceFragmentCompat$1.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.androidx.preference.PreferenceFragmentCompat$1) o0).$init(self, o1);
        ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler = o0;
        o0 = api.androidx.preference.PreferenceFragmentCompat$2.$allocate();
        ((api.androidx.preference.PreferenceFragmentCompat$2) o0).$init(self);
        ((api.androidx.preference.PreferenceFragmentCompat) self).mRequestFocus = o0;
        return;
    }

    /** postBindPreferences()V */
    public static void postBindPreferences(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler;
                    i1 = 1;
                    i0 = ((api.android.os.Handler) o0).hasMessages(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler;
                    o0 = ((api.android.os.Handler) o0).obtainMessage(i1);
                    ((api.android.os.Message) o0).sendToTarget();
                    return;
            }
        }
    }

    /** requirePreferenceManager()V */
    public static void requirePreferenceManager(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "This should be called after super.onCreate.";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** scrollToPreferenceInternal(Landroidx/preference/Preference;Ljava/lang/String;)V */
    public static void scrollToPreferenceInternal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.preference.PreferenceFragmentCompat$3.$allocate();
                    ((api.androidx.preference.PreferenceFragmentCompat$3) o0).$init(self, arg1, arg2);
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mList;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mSelectPreferenceRunnable = o0;
                    block = 3; continue;
                case 2:
                    ((api.java.lang.Runnable) o0).run();
                case 3:
                    return;
            }
        }
    }

    /** unbindPreferences()V */
    public static void unbindPreferences(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getListView();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).setAdapter(o1);
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getPreferenceScreen();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceGroup) o0).onDetached();
                case 2:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).onUnbindPreferences();
                    return;
            }
        }
    }

    /** addPreferencesFromResource(I)V */
    public static void addPreferencesFromResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        ((api.androidx.preference.PreferenceFragmentCompat) self).requirePreferenceManager();
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        o2 = ((api.androidx.preference.PreferenceFragmentCompat) self).getPreferenceScreen();
        oA1 = ((api.androidx.preference.PreferenceManager) o0).inflateFromResource(o1, arg1, o2);
        ((api.androidx.preference.PreferenceFragmentCompat) self).setPreferenceScreen(oA1);
        return;
    }

    /** bindPreferences()V */
    public static void bindPreferences(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getPreferenceScreen();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.preference.PreferenceFragmentCompat) self).getListView();
                    o2 = ((api.androidx.preference.PreferenceFragmentCompat) self).onCreateAdapter(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setAdapter(o2);
                    ((api.androidx.preference.PreferenceGroup) o0).onAttached();
                case 2:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).onBindPreferences();
                    return;
            }
        }
    }

    /** findPreference(Ljava/lang/CharSequence;)Landroidx/preference/Preference; */
    public static Object findPreference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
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

    /** getCallbackFragment()Landroidx/fragment/app/Fragment; */
    public static Object getCallbackFragment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getListView()Landroidx/recyclerview/widget/RecyclerView; */
    public static Object getListView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mList;
        return o0;
    }

    /** getPreferenceManager()Landroidx/preference/PreferenceManager; */
    public static Object getPreferenceManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        return o0;
    }

    /** getPreferenceScreen()Landroidx/preference/PreferenceScreen; */
    public static Object getPreferenceScreen(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        o0 = ((api.androidx.preference.PreferenceManager) o0).getPreferenceScreen();
        return o0;
    }

    /** onBindPreferences()V */
    public static void onBindPreferences(Object self) throws Throwable {
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(arg1);
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.androidx.preference.R$attr.preferenceTheme;
                    i3 = 1;
                    ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    i0 = ((api.android.util.TypedValue) o0).resourceId;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.preference.R$style.PreferenceThemeOverlay;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = 0;
                    o2 = null;
                    ((api.android.content.res.Resources$Theme) o1).applyStyle(i0, i2);
                    o0 = api.androidx.preference.PreferenceManager.$allocate();
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    ((api.androidx.preference.PreferenceManager) o0).$init(o1);
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager = o0;
                    ((api.androidx.preference.PreferenceManager) o0).setOnNavigateToScreenListener(self);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    o1 = "androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).onCreatePreferences(arg1, o0);
                    return;
            }
        }
    }

    /** onCreateAdapter(Landroidx/preference/PreferenceScreen;)Landroidx/recyclerview/widget/RecyclerView$Adapter; */
    public static Object onCreateAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.preference.PreferenceGroupAdapter.$allocate();
        ((api.androidx.preference.PreferenceGroupAdapter) o0).$init(arg1);
        return o0;
    }

    /** onCreateLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public static Object onCreateLayoutManager(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.recyclerview.widget.LinearLayoutManager.$allocate();
        o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
        ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).$init(o1);
        return o0;
    }

    /** onCreateRecyclerView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object onCreateRecyclerView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    arg3 = ((api.android.content.Context) arg3).getPackageManager();
                    o0 = "android.hardware.type.automotive";
                    iA3 = ((api.android.content.pm.PackageManager) arg3).hasSystemFeature(o0);
                    if (iA3 == 0) { block = 3; continue; }
                case 1:
                    iA3 = api.androidx.preference.R$id.recycler_view;
                    arg3 = ((api.android.view.View) arg2).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.recyclerview.widget.RecyclerView.class);
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    iA3 = api.androidx.preference.R$layout.preference_recyclerview;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
                    arg2 = ((api.androidx.preference.PreferenceFragmentCompat) self).onCreateLayoutManager();
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).setLayoutManager(arg2);
                    arg2 = api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate.$allocate();
                    ((api.androidx.preference.PreferenceRecyclerViewAccessibilityDelegate) arg2).$init(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).setAccessibilityDelegateCompat(arg2);
                    return arg1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    o1 = api.androidx.preference.R$styleable.PreferenceFragmentCompat;
                    i2 = api.androidx.preference.R$attr.preferenceFragmentCompatStyle;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(o3, o1, i2, i4);
                    i1 = api.androidx.preference.R$styleable.PreferenceFragmentCompat_android_layout;
                    i2 = ((api.androidx.preference.PreferenceFragmentCompat) self).mLayoutResId;
                    i1 = ((api.android.content.res.TypedArray) o0).getResourceId(i1, i2);
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mLayoutResId = i1;
                    i1 = api.androidx.preference.R$styleable.PreferenceFragmentCompat_android_divider;
                    o1 = ((api.android.content.res.TypedArray) o0).getDrawable(i1);
                    i2 = api.androidx.preference.R$styleable.PreferenceFragmentCompat_android_dividerHeight;
                    i3 = -1;
                    i2 = ((api.android.content.res.TypedArray) o0).getDimensionPixelSize(i2, i3);
                    i5 = api.androidx.preference.R$styleable.PreferenceFragmentCompat_allowDividerAfterLastItem;
                    i6 = 1;
                    i5 = ((api.android.content.res.TypedArray) o0).getBoolean(i5, i6);
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    arg1 = ((api.android.view.LayoutInflater) arg1).cloneInContext(o0);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mLayoutResId;
                    arg2 = ((api.android.view.LayoutInflater) arg1).inflate(i0, arg2, i4);
                    i0 = 0x102003f;
                    o0 = ((api.android.view.View) arg2).findViewById(i0);
                    i4 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).onCreateRecyclerView(arg1, o0, arg3);
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mList = arg1;
                    arg3 = ((api.androidx.preference.PreferenceFragmentCompat) self).mDividerDecoration;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addItemDecoration(arg3);
                    ((api.androidx.preference.PreferenceFragmentCompat) self).setDivider(o1);
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).setDividerHeight(i2);
                case 4:
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mDividerDecoration;
                    ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) arg1).setAllowDividerAfterLastItem(i5);
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mList;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mList;
                    ((api.android.view.ViewGroup) o0).addView(arg1);
                case 6:
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler;
                    arg3 = ((api.androidx.preference.PreferenceFragmentCompat) self).mRequestFocus;
                    ((api.android.os.Handler) arg1).post(arg3);
                    return arg2;
                case 7:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "Could not create RecyclerView";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Content has view with id attribute \'android.R.id.list_container\' that is not a ViewGroup class";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler;
                    o1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mRequestFocus;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHandler;
                    i1 = 1;
                    ((api.android.os.Handler) o0).removeMessages(i1);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHavePrefs;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).unbindPreferences();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mList = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onDisplayPreferenceDialog(Landroidx/preference/Preference;)V */
    public static void onDisplayPreferenceDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    i0 = (o0 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback) o0).onPreferenceDisplayDialog(self, arg1);
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = self;
                case 4:
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    if (o2 == null) { block = 9; continue; }
                case 6:
                    i3 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o0 = o2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback) o0).onPreferenceDisplayDialog(self, arg1);
                case 8:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getParentFragment();
                    block = 4; continue;
                case 9:
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i2 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback) o0).onPreferenceDisplayDialog(self, arg1);
                case 12:
                    if (i0 != 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i2 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback ? 1 : 0);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceDisplayDialogCallback) o0).onPreferenceDisplayDialog(self, arg1);
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    o2 = "androidx.preference.PreferenceFragment.DIALOG";
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentByTag(o2);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    i0 = (arg1 instanceof api.androidx.preference.EditTextPreference ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.androidx.preference.Preference) arg1).getKey();
                    arg1 = api.androidx.preference.EditTextPreferenceDialogFragmentCompat.newInstance(arg1);
                    block = 25; continue;
                case 21:
                    i0 = (arg1 instanceof api.androidx.preference.ListPreference ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.androidx.preference.Preference) arg1).getKey();
                    arg1 = api.androidx.preference.ListPreferenceDialogFragmentCompat.newInstance(arg1);
                    block = 25; continue;
                case 23:
                    i0 = (arg1 instanceof api.androidx.preference.MultiSelectListPreference ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    arg1 = ((api.androidx.preference.Preference) arg1).getKey();
                    arg1 = api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat.newInstance(arg1);
                case 25:
                    ((api.androidx.fragment.app.Fragment) arg1).setTargetFragment(self, i1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    ((api.androidx.fragment.app.DialogFragment) arg1).show(o0, o2);
                    return;
                case 26:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot display dialog for an unknown Preference type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onNavigateToScreen(Landroidx/preference/PreferenceScreen;)V */
    public static void onNavigateToScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    i0 = (o0 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback) o0).onPreferenceStartScreen(self, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = self;
                case 4:
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    i2 = (o1 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback) o0).onPreferenceStartScreen(self, arg1);
                case 8:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getParentFragment();
                    block = 4; continue;
                case 9:
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i1 = (o1 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback) o0).onPreferenceStartScreen(self, arg1);
                case 12:
                    if (i0 != 0) { block = 15; continue; }
                case 13:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i0 = (o0 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback.class);
                    ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartScreenCallback) o0).onPreferenceStartScreen(self, arg1);
                case 15:
                    return;
            }
        }
    }

    /** onPreferenceTreeClick(Landroidx/preference/Preference;)Z */
    public static int onPreferenceTreeClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) arg1).getFragment();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 19; continue; }
                case 1:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    i0 = (o0 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getCallbackFragment();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback) o0).onPreferenceStartFragment(self, arg1);
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o2 = self;
                case 5:
                    if (i0 != 0) { block = 10; continue; }
                case 6:
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    i3 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o0 = o2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback) o0).onPreferenceStartFragment(self, arg1);
                case 9:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getParentFragment();
                    block = 5; continue;
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    i2 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback) o0).onPreferenceStartFragment(self, arg1);
                case 13:
                    if (i0 != 0) { block = 16; continue; }
                case 14:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    i2 = (o2 instanceof api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback.class);
                    i0 = ((api.androidx.preference.PreferenceFragmentCompat$OnPreferenceStartFragmentCallback) o0).onPreferenceStartFragment(self, arg1);
                case 16:
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    o0 = "PreferenceFragment";
                    o2 = "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o2);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    o2 = ((api.androidx.preference.Preference) arg1).getExtras();
                    o3 = ((api.androidx.fragment.app.FragmentManager) o0).getFragmentFactory();
                    o4 = ((api.androidx.fragment.app.Fragment) self).requireActivity();
                    o4 = ((api.android.content.Context) o4).getClassLoader();
                    arg1 = ((api.androidx.preference.Preference) arg1).getFragment();
                    arg1 = ((api.androidx.fragment.app.FragmentFactory) o3).instantiate(o4, arg1);
                    ((api.androidx.fragment.app.Fragment) arg1).setArguments(o2);
                    ((api.androidx.fragment.app.Fragment) arg1).setTargetFragment(self, i1);
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireView();
                    o1 = ((api.android.view.View) o1).getParent();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i1 = ((api.android.view.View) o1).getId();
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) o0).replace(i1, arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) arg1).addToBackStack(o0);
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).commit();
                case 18:
                    iA1 = 1;
                    return iA1;
                case 19:
                    return i1;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).getPreferenceScreen();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    ((api.androidx.preference.Preference) o0).saveHierarchyState(o1);
                    o0 = "android:preferences";
                    ((api.android.os.Bundle) arg1).putBundle(o0, o1);
                case 2:
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onStart();
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        ((api.androidx.preference.PreferenceManager) o0).setOnPreferenceTreeClickListener(self);
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        ((api.androidx.preference.PreferenceManager) o0).setOnDisplayPreferenceDialogListener(self);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onStop();
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        i1 = 0;
        o1 = null;
        ((api.androidx.preference.PreferenceManager) o0).setOnPreferenceTreeClickListener(o1);
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
        ((api.androidx.preference.PreferenceManager) o0).setOnDisplayPreferenceDialogListener(o1);
        return;
    }

    /** onUnbindPreferences()V */
    public static void onUnbindPreferences(Object self) throws Throwable {
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg1 = "android:preferences";
                    arg1 = ((api.android.os.Bundle) arg2).getBundle(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.androidx.preference.PreferenceFragmentCompat) self).getPreferenceScreen();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.Preference) arg2).restoreHierarchyState(arg1);
                case 4:
                    iA1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mHavePrefs;
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).bindPreferences();
                    arg1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mSelectPreferenceRunnable;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.java.lang.Runnable) arg1).run();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mSelectPreferenceRunnable = arg1;
                case 7:
                    iA1 = 1;
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mInitDone = iA1;
                    return;
            }
        }
    }

    /** scrollToPreference(Landroidx/preference/Preference;)V */
    public static void scrollToPreference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceFragmentCompat) self).scrollToPreferenceInternal(arg1, o0);
        return;
    }

    /** scrollToPreference(Ljava/lang/String;)V */
    public static void scrollToPreference$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceFragmentCompat) self).scrollToPreferenceInternal(o0, arg1);
        return;
    }

    /** setDivider(Landroid/graphics/drawable/Drawable;)V */
    public static void setDivider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mDividerDecoration;
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) o0).setDivider(arg1);
        return;
    }

    /** setDividerHeight(I)V */
    public static void setDividerHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mDividerDecoration;
        ((api.androidx.preference.PreferenceFragmentCompat$DividerDecoration) o0).setDividerHeight(arg1);
        return;
    }

    /** setPreferenceScreen(Landroidx/preference/PreferenceScreen;)V */
    public static void setPreferenceScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
                    i0 = ((api.androidx.preference.PreferenceManager) o0).setPreferences(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).onUnbindPreferences();
                    iA1 = 1;
                    ((api.androidx.preference.PreferenceFragmentCompat) self).mHavePrefs = iA1;
                    iA1 = ((api.androidx.preference.PreferenceFragmentCompat) self).mInitDone;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).postBindPreferences();
                case 4:
                    return;
            }
        }
    }

    /** setPreferencesFromResource(ILjava/lang/String;)V */
    public static void setPreferencesFromResource(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.PreferenceFragmentCompat) self).requirePreferenceManager();
                    o0 = ((api.androidx.preference.PreferenceFragmentCompat) self).mPreferenceManager;
                    o1 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    i2 = 0;
                    o2 = null;
                    oA1 = ((api.androidx.preference.PreferenceManager) o0).inflateFromResource(o1, arg1, o2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.preference.PreferenceGroup) oA1).findPreference(arg2);
                    i0 = (oA1 instanceof api.androidx.preference.PreferenceScreen ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Preference object with key ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " is not a PreferenceScreen";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.preference.PreferenceScreen.class);
                    ((api.androidx.preference.PreferenceFragmentCompat) self).setPreferenceScreen(oA1);
                    return;
            }
        }
    }
}
