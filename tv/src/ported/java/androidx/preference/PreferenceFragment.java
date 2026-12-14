package androidx.preference;

/** PreferenceFragment.java */
public abstract class PreferenceFragment extends android.app.Fragment implements androidx.preference.PreferenceManager$OnPreferenceTreeClickListener, androidx.preference.PreferenceManager$OnDisplayPreferenceDialogListener, androidx.preference.PreferenceManager$OnNavigateToScreenListener, androidx.preference.DialogPreference$TargetFragment {
    public static final String ARG_PREFERENCE_ROOT = "androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT";
    private static final String DIALOG_FRAGMENT_TAG = "androidx.preference.PreferenceFragment.DIALOG";
    private static final int MSG_BIND_PREFERENCES = 1;
    private static final String PREFERENCES_TAG = "android:preferences";
    private final androidx.preference.PreferenceFragment$DividerDecoration mDividerDecoration;
    private final android.os.Handler mHandler;
    private boolean mHavePrefs;
    private boolean mInitDone;
    private int mLayoutResId;
    androidx.recyclerview.widget.RecyclerView mList;
    private androidx.preference.PreferenceManager mPreferenceManager;
    private final Runnable mRequestFocus;
    private Runnable mSelectPreferenceRunnable;
    private android.content.Context mStyledContext;

    public PreferenceFragment() {
        super();
        androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration = new androidx.preference.PreferenceFragment$DividerDecoration(this);
        this.mDividerDecoration = dividerDecoration;
        int value = androidx.preference.R.layout.preference_list_fragment;
        this.mLayoutResId = value;
        androidx.preference.PreferenceFragment$1 item = new androidx.preference.PreferenceFragment$1(this);
        this.mHandler = item;
        androidx.preference.PreferenceFragment$2 item2 = new androidx.preference.PreferenceFragment$2(this);
        this.mRequestFocus = item2;
    }

    private void postBindPreferences() {
        android.os.Handler handler = this.mHandler;
        boolean flag = handler.hasMessages(1);
        if (!flag) {
            android.os.Handler handler2 = this.mHandler;
            android.os.Message message = handler2.obtainMessage(1);
            message.sendToTarget();
            return;
        }
    }

    private void requirePreferenceManager() {
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        if (preferenceManager == null) {
            RuntimeException runtimeException = new RuntimeException("This should be called after super.onCreate.");
            throw runtimeException;
        }
    }

    private void scrollToPreferenceInternal(androidx.preference.Preference preference, String text) {
        androidx.preference.PreferenceFragment$3 item = new androidx.preference.PreferenceFragment$3(this, preference, text);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mList;
        if (recyclerView != null) {
            ((Runnable) item).run();
            return;
        }
        this.mSelectPreferenceRunnable = item;
    }

    private void unbindPreferences() {
        androidx.preference.PreferenceScreen preferenceScreen = this.getPreferenceScreen();
        if (preferenceScreen == null) {
            this.onUnbindPreferences();
            return;
        }
        ((androidx.preference.PreferenceGroup) preferenceScreen).onDetached();
        this.onUnbindPreferences();
    }

    public void addPreferencesFromResource(int value) {
        this.requirePreferenceManager();
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        android.content.Context context = this.mStyledContext;
        androidx.preference.PreferenceScreen preferenceScreen = this.getPreferenceScreen();
        androidx.preference.PreferenceScreen preferenceScreen2 = preferenceManager.inflateFromResource(context, value, preferenceScreen);
        this.setPreferenceScreen(preferenceScreen2);
    }

    public void bindPreferences() {
        androidx.preference.PreferenceScreen preferenceScreen = this.getPreferenceScreen();
        if (preferenceScreen == null) {
            this.onBindPreferences();
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = this.getListView();
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.onCreateAdapter(preferenceScreen);
        recyclerView.setAdapter(adapter);
        ((androidx.preference.PreferenceGroup) preferenceScreen).onAttached();
        this.onBindPreferences();
    }

    public androidx.preference.Preference findPreference(CharSequence charSequence) {
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        if (preferenceManager != null) {
            return preferenceManager.findPreference(charSequence);
        }
        return null;
    }

    public android.app.Fragment getCallbackFragment() {
        return null;
    }

    public final androidx.recyclerview.widget.RecyclerView getListView() {
        return this.mList;
    }

    public androidx.preference.PreferenceManager getPreferenceManager() {
        return this.mPreferenceManager;
    }

    public androidx.preference.PreferenceScreen getPreferenceScreen() {
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        return preferenceManager.getPreferenceScreen();
    }

    public void onBindPreferences() {

    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        android.util.TypedValue typedValue = new android.util.TypedValue();
        android.app.Activity activity = this.getActivity();
        android.content.res.Resources.Theme theme = ((android.content.Context) activity).getTheme();
        int value = androidx.preference.R.attr.preferenceTheme;
        theme.resolveAttribute(value, typedValue, true);
        int value2 = typedValue.resourceId;
        if (value2 != 0) {
            android.app.Activity activity2 = this.getActivity();
            android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper((android.content.Context) activity2, value2);
            this.mStyledContext = contextThemeWrapper;
            androidx.preference.PreferenceManager preferenceManager = new androidx.preference.PreferenceManager((android.content.Context) contextThemeWrapper);
            this.mPreferenceManager = preferenceManager;
            preferenceManager.setOnNavigateToScreenListener((androidx.preference.PreferenceManager$OnNavigateToScreenListener) this);
            android.os.Bundle bundle2 = this.getArguments();
            if (bundle2 == null) {
                this.onCreatePreferences(bundle, (String) null);
                return;
            }
            android.os.Bundle bundle3 = this.getArguments();
            String text = ((android.os.BaseBundle) bundle3).getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
            this.onCreatePreferences(bundle, text);
            return;
        }
        int value3 = androidx.preference.R.style.PreferenceThemeOverlay;
        android.app.Activity activity3 = this.getActivity();
        android.view.ContextThemeWrapper contextThemeWrapper2 = new android.view.ContextThemeWrapper((android.content.Context) activity3, value3);
        this.mStyledContext = contextThemeWrapper2;
        androidx.preference.PreferenceManager preferenceManager2 = new androidx.preference.PreferenceManager((android.content.Context) contextThemeWrapper2);
        this.mPreferenceManager = preferenceManager2;
        preferenceManager2.setOnNavigateToScreenListener((androidx.preference.PreferenceManager$OnNavigateToScreenListener) this);
        android.os.Bundle bundle4 = this.getArguments();
        if (bundle4 == null) {
            this.onCreatePreferences(bundle, (String) null);
            return;
        }
        android.os.Bundle bundle5 = this.getArguments();
        String text2 = ((android.os.BaseBundle) bundle5).getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        this.onCreatePreferences(bundle, text2);
    }

    public androidx.recyclerview.widget.RecyclerView$Adapter onCreateAdapter(androidx.preference.PreferenceScreen preferenceScreen) {
        androidx.preference.PreferenceGroupAdapter preferenceGroupAdapter = new androidx.preference.PreferenceGroupAdapter((androidx.preference.PreferenceGroup) preferenceScreen);
        return preferenceGroupAdapter;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutManager onCreateLayoutManager() {
        android.app.Activity activity = this.getActivity();
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = new androidx.recyclerview.widget.LinearLayoutManager((android.content.Context) activity);
        return linearLayoutManager;
    }

    public abstract void onCreatePreferences(android.os.Bundle bundle, String text);

    public androidx.recyclerview.widget.RecyclerView onCreateRecyclerView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.content.Context context = this.mStyledContext;
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        boolean flag = packageManager.hasSystemFeature("android.hardware.type.automotive");
        if (!flag) {
            int value = androidx.preference.R.layout.preference_recyclerview;
            android.view.View view = layoutInflater.inflate(value, viewGroup, false);
            androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = this.onCreateLayoutManager();
            recyclerView.setLayoutManager(layoutManager);
            androidx.preference.PreferenceRecyclerViewAccessibilityDelegate preferenceRecyclerViewAccessibilityDelegate = new androidx.preference.PreferenceRecyclerViewAccessibilityDelegate(recyclerView);
            recyclerView.setAccessibilityDelegateCompat((androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) preferenceRecyclerViewAccessibilityDelegate);
            return recyclerView;
        }
        int value2 = androidx.preference.R.id.recycler_view;
        android.view.View view2 = ((android.view.View) viewGroup).findViewById(value2);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = (androidx.recyclerview.widget.RecyclerView) view2;
        if (recyclerView2 == null) {
            int value3 = androidx.preference.R.layout.preference_recyclerview;
            android.view.View view3 = layoutInflater.inflate(value3, viewGroup, false);
            androidx.recyclerview.widget.RecyclerView recyclerView3 = (androidx.recyclerview.widget.RecyclerView) view3;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = this.onCreateLayoutManager();
            recyclerView3.setLayoutManager(layoutManager2);
            androidx.preference.PreferenceRecyclerViewAccessibilityDelegate preferenceRecyclerViewAccessibilityDelegate2 = new androidx.preference.PreferenceRecyclerViewAccessibilityDelegate(recyclerView3);
            recyclerView3.setAccessibilityDelegateCompat((androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) preferenceRecyclerViewAccessibilityDelegate2);
            return recyclerView3;
        }
        return recyclerView2;
    }

    public android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.content.Context context = this.mStyledContext;
        int[] array = androidx.preference.R.styleable.PreferenceFragment;
        int value = androidx.preference.R.attr.preferenceFragmentStyle;
        int value2 = androidx.core.content.res.TypedArrayUtils.getAttr(context, value, 0x1010506);
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes((android.util.AttributeSet) null, array, value2, 0);
        int value3 = androidx.preference.R.styleable.PreferenceFragment_android_layout;
        int value4 = this.mLayoutResId;
        int value5 = typedArray.getResourceId(value3, value4);
        this.mLayoutResId = value5;
        int value6 = androidx.preference.R.styleable.PreferenceFragment_android_divider;
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value6);
        int value7 = androidx.preference.R.styleable.PreferenceFragment_android_dividerHeight;
        int value8 = typedArray.getDimensionPixelSize(value7, -1);
        int value9 = androidx.preference.R.styleable.PreferenceFragment_allowDividerAfterLastItem;
        boolean flag = typedArray.getBoolean(value9, true);
        typedArray.recycle();
        android.content.Context context2 = this.mStyledContext;
        android.view.LayoutInflater layoutInflater2 = layoutInflater.cloneInContext(context2);
        int value10 = this.mLayoutResId;
        android.view.View view = layoutInflater2.inflate(value10, viewGroup, false);
        android.view.View view2 = view.findViewById(0x102003f);
        boolean flag2 = view2 instanceof android.view.ViewGroup;
        if (!flag2) {
            RuntimeException runtimeException = new RuntimeException("Content has view with id attribute \'android.R.id.list_container\' that is not a ViewGroup class");
            throw runtimeException;
        }
        android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) view2;
        androidx.recyclerview.widget.RecyclerView recyclerView = this.onCreateRecyclerView(layoutInflater2, viewGroup2, bundle);
        if (recyclerView == null) {
            RuntimeException runtimeException2 = new RuntimeException("Could not create RecyclerView");
            throw runtimeException2;
        }
        this.mList = recyclerView;
        androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration = this.mDividerDecoration;
        recyclerView.addItemDecoration((androidx.recyclerview.widget.RecyclerView$ItemDecoration) dividerDecoration);
        this.setDivider(drawable);
        if (value8 == -1) {
            androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration2 = this.mDividerDecoration;
            dividerDecoration2.setAllowDividerAfterLastItem(flag);
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mList;
            android.view.ViewParent viewParent = ((android.view.View) recyclerView2).getParent();
            if (viewParent != null) {
                android.os.Handler handler = this.mHandler;
                Runnable runnable = this.mRequestFocus;
                handler.post(runnable);
                return view;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView3 = this.mList;
            viewGroup2.addView((android.view.View) recyclerView3);
            android.os.Handler handler2 = this.mHandler;
            Runnable runnable2 = this.mRequestFocus;
            handler2.post(runnable2);
            return view;
        }
        this.setDividerHeight(value8);
        androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration3 = this.mDividerDecoration;
        dividerDecoration3.setAllowDividerAfterLastItem(flag);
        androidx.recyclerview.widget.RecyclerView recyclerView4 = this.mList;
        android.view.ViewParent viewParent2 = ((android.view.View) recyclerView4).getParent();
        if (viewParent2 != null) {
            android.os.Handler handler3 = this.mHandler;
            Runnable runnable3 = this.mRequestFocus;
            handler3.post(runnable3);
            return view;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView5 = this.mList;
        viewGroup2.addView((android.view.View) recyclerView5);
        android.os.Handler handler4 = this.mHandler;
        Runnable runnable4 = this.mRequestFocus;
        handler4.post(runnable4);
        return view;
    }

    public void onDestroyView() {
        android.os.Handler handler = this.mHandler;
        Runnable runnable = this.mRequestFocus;
        handler.removeCallbacks(runnable);
        android.os.Handler handler2 = this.mHandler;
        handler2.removeMessages(1);
        boolean flag = this.mHavePrefs;
        if (!flag) {
            this.mList = null;
            super.onDestroyView();
            return;
        }
        this.unbindPreferences();
        this.mList = null;
        super.onDestroyView();
    }

    public void onDisplayPreferenceDialog(androidx.preference.Preference preference) {
        android.app.Fragment fragment = this.getCallbackFragment();
        boolean flag = fragment instanceof androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback;
        if (!flag) {
            if (0 != 0) {
                if (0 == 0) {
                    android.app.FragmentManager fragmentManager = this.getFragmentManager();
                    android.app.Fragment fragment2 = fragmentManager.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
                    if (fragment2 == null) {
                        boolean flag2 = preference instanceof androidx.preference.EditTextPreference;
                        if (!flag2) {
                            boolean flag3 = preference instanceof androidx.preference.ListPreference;
                            if (!flag3) {
                                boolean flag4 = preference instanceof androidx.preference.MultiSelectListPreference;
                                if (!flag4) {
                                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                                    throw illegalArgumentException;
                                }
                                String text = preference.getKey();
                                androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text);
                                ((android.app.Fragment) multiSelectListPreferenceDialogFragment).setTargetFragment((android.app.Fragment) this, 0);
                                android.app.FragmentManager fragmentManager2 = this.getFragmentManager();
                                ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment).show(fragmentManager2, "androidx.preference.PreferenceFragment.DIALOG");
                                return;
                            }
                            String text2 = preference.getKey();
                            androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment = androidx.preference.ListPreferenceDialogFragment.newInstance(text2);
                            ((android.app.Fragment) listPreferenceDialogFragment).setTargetFragment((android.app.Fragment) this, 0);
                            android.app.FragmentManager fragmentManager3 = this.getFragmentManager();
                            ((android.app.DialogFragment) listPreferenceDialogFragment).show(fragmentManager3, "androidx.preference.PreferenceFragment.DIALOG");
                            return;
                        }
                        String text3 = preference.getKey();
                        androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text3);
                        ((android.app.Fragment) editTextPreferenceDialogFragment).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager4 = this.getFragmentManager();
                        ((android.app.DialogFragment) editTextPreferenceDialogFragment).show(fragmentManager4, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    return;
                }
                return;
            }
            android.app.Activity activity = this.getActivity();
            boolean flag5 = activity instanceof androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback;
            if (!flag5) {
                if (0 == 0) {
                    android.app.FragmentManager fragmentManager5 = this.getFragmentManager();
                    android.app.Fragment fragment3 = fragmentManager5.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
                    if (fragment3 == null) {
                        boolean flag6 = preference instanceof androidx.preference.EditTextPreference;
                        if (!flag6) {
                            boolean flag7 = preference instanceof androidx.preference.ListPreference;
                            if (!flag7) {
                                boolean flag8 = preference instanceof androidx.preference.MultiSelectListPreference;
                                if (!flag8) {
                                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                                    throw illegalArgumentException2;
                                }
                                String text4 = preference.getKey();
                                androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment2 = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text4);
                                ((android.app.Fragment) multiSelectListPreferenceDialogFragment2).setTargetFragment((android.app.Fragment) this, 0);
                                android.app.FragmentManager fragmentManager6 = this.getFragmentManager();
                                ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment2).show(fragmentManager6, "androidx.preference.PreferenceFragment.DIALOG");
                                return;
                            }
                            String text5 = preference.getKey();
                            androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment2 = androidx.preference.ListPreferenceDialogFragment.newInstance(text5);
                            ((android.app.Fragment) listPreferenceDialogFragment2).setTargetFragment((android.app.Fragment) this, 0);
                            android.app.FragmentManager fragmentManager7 = this.getFragmentManager();
                            ((android.app.DialogFragment) listPreferenceDialogFragment2).show(fragmentManager7, "androidx.preference.PreferenceFragment.DIALOG");
                            return;
                        }
                        String text6 = preference.getKey();
                        androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment2 = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text6);
                        ((android.app.Fragment) editTextPreferenceDialogFragment2).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager8 = this.getFragmentManager();
                        ((android.app.DialogFragment) editTextPreferenceDialogFragment2).show(fragmentManager8, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    return;
                }
                return;
            }
            android.app.Activity activity2 = this.getActivity();
            androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback onPreferenceDisplayDialogCallback = (androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback) activity2;
            boolean flag9 = onPreferenceDisplayDialogCallback.onPreferenceDisplayDialog(this, preference);
            if (!flag9) {
                android.app.FragmentManager fragmentManager9 = this.getFragmentManager();
                android.app.Fragment fragment4 = fragmentManager9.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
                if (fragment4 == null) {
                    boolean flag10 = preference instanceof androidx.preference.EditTextPreference;
                    if (!flag10) {
                        boolean flag11 = preference instanceof androidx.preference.ListPreference;
                        if (!flag11) {
                            boolean flag12 = preference instanceof androidx.preference.MultiSelectListPreference;
                            if (!flag12) {
                                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                                throw illegalArgumentException3;
                            }
                            String text7 = preference.getKey();
                            androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment3 = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text7);
                            ((android.app.Fragment) multiSelectListPreferenceDialogFragment3).setTargetFragment((android.app.Fragment) this, 0);
                            android.app.FragmentManager fragmentManager10 = this.getFragmentManager();
                            ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment3).show(fragmentManager10, "androidx.preference.PreferenceFragment.DIALOG");
                            return;
                        }
                        String text8 = preference.getKey();
                        androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment3 = androidx.preference.ListPreferenceDialogFragment.newInstance(text8);
                        ((android.app.Fragment) listPreferenceDialogFragment3).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager11 = this.getFragmentManager();
                        ((android.app.DialogFragment) listPreferenceDialogFragment3).show(fragmentManager11, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    String text9 = preference.getKey();
                    androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment3 = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text9);
                    ((android.app.Fragment) editTextPreferenceDialogFragment3).setTargetFragment((android.app.Fragment) this, 0);
                    android.app.FragmentManager fragmentManager12 = this.getFragmentManager();
                    ((android.app.DialogFragment) editTextPreferenceDialogFragment3).show(fragmentManager12, "androidx.preference.PreferenceFragment.DIALOG");
                    return;
                }
                return;
            }
            return;
        }
        android.app.Fragment fragment5 = this.getCallbackFragment();
        androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback onPreferenceDisplayDialogCallback2 = (androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback) fragment5;
        boolean flag13 = onPreferenceDisplayDialogCallback2.onPreferenceDisplayDialog(this, preference);
        if (flag13) {
            if (!flag13) {
                android.app.FragmentManager fragmentManager13 = this.getFragmentManager();
                android.app.Fragment fragment6 = fragmentManager13.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
                if (fragment6 == null) {
                    boolean flag14 = preference instanceof androidx.preference.EditTextPreference;
                    if (!flag14) {
                        boolean flag15 = preference instanceof androidx.preference.ListPreference;
                        if (!flag15) {
                            boolean flag16 = preference instanceof androidx.preference.MultiSelectListPreference;
                            if (!flag16) {
                                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                                throw illegalArgumentException4;
                            }
                            String text10 = preference.getKey();
                            androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment4 = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text10);
                            ((android.app.Fragment) multiSelectListPreferenceDialogFragment4).setTargetFragment((android.app.Fragment) this, 0);
                            android.app.FragmentManager fragmentManager14 = this.getFragmentManager();
                            ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment4).show(fragmentManager14, "androidx.preference.PreferenceFragment.DIALOG");
                            return;
                        }
                        String text11 = preference.getKey();
                        androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment4 = androidx.preference.ListPreferenceDialogFragment.newInstance(text11);
                        ((android.app.Fragment) listPreferenceDialogFragment4).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager15 = this.getFragmentManager();
                        ((android.app.DialogFragment) listPreferenceDialogFragment4).show(fragmentManager15, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    String text12 = preference.getKey();
                    androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment4 = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text12);
                    ((android.app.Fragment) editTextPreferenceDialogFragment4).setTargetFragment((android.app.Fragment) this, 0);
                    android.app.FragmentManager fragmentManager16 = this.getFragmentManager();
                    ((android.app.DialogFragment) editTextPreferenceDialogFragment4).show(fragmentManager16, "androidx.preference.PreferenceFragment.DIALOG");
                    return;
                }
                return;
            }
            return;
        }
        android.app.Activity activity3 = this.getActivity();
        boolean flag17 = activity3 instanceof androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback;
        if (!flag17) {
            if (!flag13) {
                android.app.FragmentManager fragmentManager17 = this.getFragmentManager();
                android.app.Fragment fragment7 = fragmentManager17.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
                if (fragment7 == null) {
                    boolean flag18 = preference instanceof androidx.preference.EditTextPreference;
                    if (!flag18) {
                        boolean flag19 = preference instanceof androidx.preference.ListPreference;
                        if (!flag19) {
                            boolean flag20 = preference instanceof androidx.preference.MultiSelectListPreference;
                            if (!flag20) {
                                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                                throw illegalArgumentException5;
                            }
                            String text13 = preference.getKey();
                            androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment5 = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text13);
                            ((android.app.Fragment) multiSelectListPreferenceDialogFragment5).setTargetFragment((android.app.Fragment) this, 0);
                            android.app.FragmentManager fragmentManager18 = this.getFragmentManager();
                            ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment5).show(fragmentManager18, "androidx.preference.PreferenceFragment.DIALOG");
                            return;
                        }
                        String text14 = preference.getKey();
                        androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment5 = androidx.preference.ListPreferenceDialogFragment.newInstance(text14);
                        ((android.app.Fragment) listPreferenceDialogFragment5).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager19 = this.getFragmentManager();
                        ((android.app.DialogFragment) listPreferenceDialogFragment5).show(fragmentManager19, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    String text15 = preference.getKey();
                    androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment5 = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text15);
                    ((android.app.Fragment) editTextPreferenceDialogFragment5).setTargetFragment((android.app.Fragment) this, 0);
                    android.app.FragmentManager fragmentManager20 = this.getFragmentManager();
                    ((android.app.DialogFragment) editTextPreferenceDialogFragment5).show(fragmentManager20, "androidx.preference.PreferenceFragment.DIALOG");
                    return;
                }
                return;
            }
            return;
        }
        android.app.Activity activity4 = this.getActivity();
        androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback onPreferenceDisplayDialogCallback3 = (androidx.preference.PreferenceFragment$OnPreferenceDisplayDialogCallback) activity4;
        boolean flag21 = onPreferenceDisplayDialogCallback3.onPreferenceDisplayDialog(this, preference);
        if (!flag21) {
            android.app.FragmentManager fragmentManager21 = this.getFragmentManager();
            android.app.Fragment fragment8 = fragmentManager21.findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG");
            if (fragment8 == null) {
                boolean flag22 = preference instanceof androidx.preference.EditTextPreference;
                if (!flag22) {
                    boolean flag23 = preference instanceof androidx.preference.ListPreference;
                    if (!flag23) {
                        boolean flag24 = preference instanceof androidx.preference.MultiSelectListPreference;
                        if (!flag24) {
                            IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                            throw illegalArgumentException6;
                        }
                        String text16 = preference.getKey();
                        androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment6 = androidx.preference.MultiSelectListPreferenceDialogFragment.newInstance(text16);
                        ((android.app.Fragment) multiSelectListPreferenceDialogFragment6).setTargetFragment((android.app.Fragment) this, 0);
                        android.app.FragmentManager fragmentManager22 = this.getFragmentManager();
                        ((android.app.DialogFragment) multiSelectListPreferenceDialogFragment6).show(fragmentManager22, "androidx.preference.PreferenceFragment.DIALOG");
                        return;
                    }
                    String text17 = preference.getKey();
                    androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment6 = androidx.preference.ListPreferenceDialogFragment.newInstance(text17);
                    ((android.app.Fragment) listPreferenceDialogFragment6).setTargetFragment((android.app.Fragment) this, 0);
                    android.app.FragmentManager fragmentManager23 = this.getFragmentManager();
                    ((android.app.DialogFragment) listPreferenceDialogFragment6).show(fragmentManager23, "androidx.preference.PreferenceFragment.DIALOG");
                    return;
                }
                String text18 = preference.getKey();
                androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment6 = androidx.preference.EditTextPreferenceDialogFragment.newInstance(text18);
                ((android.app.Fragment) editTextPreferenceDialogFragment6).setTargetFragment((android.app.Fragment) this, 0);
                android.app.FragmentManager fragmentManager24 = this.getFragmentManager();
                ((android.app.DialogFragment) editTextPreferenceDialogFragment6).show(fragmentManager24, "androidx.preference.PreferenceFragment.DIALOG");
                return;
            }
            return;
        }
    }

    public void onNavigateToScreen(androidx.preference.PreferenceScreen preferenceScreen) {
        android.app.Fragment fragment = this.getCallbackFragment();
        boolean flag = fragment instanceof androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback;
        if (!flag) {
            android.app.Activity activity = this.getActivity();
            boolean flag2 = activity instanceof androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback;
            if (!flag2) {
                return;
            }
            android.app.Activity activity2 = this.getActivity();
            androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback onPreferenceStartScreenCallback = (androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback) activity2;
            onPreferenceStartScreenCallback.onPreferenceStartScreen(this, preferenceScreen);
            return;
        }
        android.app.Fragment fragment2 = this.getCallbackFragment();
        androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback onPreferenceStartScreenCallback2 = (androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback) fragment2;
        boolean flag3 = onPreferenceStartScreenCallback2.onPreferenceStartScreen(this, preferenceScreen);
        if (flag3) {
            return;
        }
        android.app.Activity activity3 = this.getActivity();
        boolean flag4 = activity3 instanceof androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback;
        if (!flag4) {
            return;
        }
        android.app.Activity activity4 = this.getActivity();
        androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback onPreferenceStartScreenCallback3 = (androidx.preference.PreferenceFragment$OnPreferenceStartScreenCallback) activity4;
        onPreferenceStartScreenCallback3.onPreferenceStartScreen(this, preferenceScreen);
    }

    public boolean onPreferenceTreeClick(androidx.preference.Preference preference) {
        String text = preference.getFragment();
        if (text == null) {
            return false;
        }
        android.app.Fragment fragment = this.getCallbackFragment();
        boolean flag = fragment instanceof androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback;
        if (!flag) {
            if (0 != 0) {
                return false;
            }
            android.app.Activity activity = this.getActivity();
            boolean flag2 = activity instanceof androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback;
            if (!flag2) {
                return false;
            }
            android.app.Activity activity2 = this.getActivity();
            androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback onPreferenceStartFragmentCallback = (androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback) activity2;
            return onPreferenceStartFragmentCallback.onPreferenceStartFragment(this, preference);
        }
        android.app.Fragment fragment2 = this.getCallbackFragment();
        androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback onPreferenceStartFragmentCallback2 = (androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback) fragment2;
        boolean flag3 = onPreferenceStartFragmentCallback2.onPreferenceStartFragment(this, preference);
        if (flag3) {
            return flag3;
        }
        android.app.Activity activity3 = this.getActivity();
        boolean flag4 = activity3 instanceof androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback;
        if (!flag4) {
            return flag3;
        }
        android.app.Activity activity4 = this.getActivity();
        androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback onPreferenceStartFragmentCallback3 = (androidx.preference.PreferenceFragment$OnPreferenceStartFragmentCallback) activity4;
        return onPreferenceStartFragmentCallback3.onPreferenceStartFragment(this, preference);
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        androidx.preference.PreferenceScreen preferenceScreen = this.getPreferenceScreen();
        if (preferenceScreen == null) {
            return;
        }
        android.os.Bundle bundle2 = new android.os.Bundle();
        ((androidx.preference.Preference) preferenceScreen).saveHierarchyState(bundle2);
        bundle.putBundle("android:preferences", bundle2);
    }

    public void onStart() {
        super.onStart();
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        preferenceManager.setOnPreferenceTreeClickListener((androidx.preference.PreferenceManager$OnPreferenceTreeClickListener) this);
        androidx.preference.PreferenceManager preferenceManager2 = this.mPreferenceManager;
        preferenceManager2.setOnDisplayPreferenceDialogListener((androidx.preference.PreferenceManager$OnDisplayPreferenceDialogListener) this);
    }

    public void onStop() {
        super.onStop();
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        preferenceManager.setOnPreferenceTreeClickListener((androidx.preference.PreferenceManager$OnPreferenceTreeClickListener) null);
        androidx.preference.PreferenceManager preferenceManager2 = this.mPreferenceManager;
        preferenceManager2.setOnDisplayPreferenceDialogListener((androidx.preference.PreferenceManager$OnDisplayPreferenceDialogListener) null);
    }

    public void onUnbindPreferences() {

    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            boolean flag = this.mHavePrefs;
            if (!flag) {
                this.mInitDone = true;
                return;
            }
            this.bindPreferences();
            Runnable runnable = this.mSelectPreferenceRunnable;
            if (runnable == null) {
                this.mInitDone = true;
                return;
            }
            runnable.run();
            this.mSelectPreferenceRunnable = null;
            this.mInitDone = true;
            return;
        }
        android.os.Bundle bundle2 = bundle.getBundle("android:preferences");
        if (bundle2 == null) {
            boolean flag2 = this.mHavePrefs;
            if (!flag2) {
                this.mInitDone = true;
                return;
            }
            this.bindPreferences();
            Runnable runnable2 = this.mSelectPreferenceRunnable;
            if (runnable2 == null) {
                this.mInitDone = true;
                return;
            }
            runnable2.run();
            this.mSelectPreferenceRunnable = null;
            this.mInitDone = true;
            return;
        }
        androidx.preference.PreferenceScreen preferenceScreen = this.getPreferenceScreen();
        if (preferenceScreen == null) {
            boolean flag3 = this.mHavePrefs;
            if (!flag3) {
                this.mInitDone = true;
                return;
            }
            this.bindPreferences();
            Runnable runnable3 = this.mSelectPreferenceRunnable;
            if (runnable3 == null) {
                this.mInitDone = true;
                return;
            }
            runnable3.run();
            this.mSelectPreferenceRunnable = null;
            this.mInitDone = true;
            return;
        }
        ((androidx.preference.Preference) preferenceScreen).restoreHierarchyState(bundle2);
        boolean flag4 = this.mHavePrefs;
        if (!flag4) {
            this.mInitDone = true;
            return;
        }
        this.bindPreferences();
        Runnable runnable4 = this.mSelectPreferenceRunnable;
        if (runnable4 == null) {
            this.mInitDone = true;
            return;
        }
        runnable4.run();
        this.mSelectPreferenceRunnable = null;
        this.mInitDone = true;
    }

    public void scrollToPreference(androidx.preference.Preference preference) {
        this.scrollToPreferenceInternal(preference, (String) null);
    }

    public void scrollToPreference(String text) {
        this.scrollToPreferenceInternal((androidx.preference.Preference) null, text);
    }

    public void setDivider(android.graphics.drawable.Drawable drawable) {
        androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration = this.mDividerDecoration;
        dividerDecoration.setDivider(drawable);
    }

    public void setDividerHeight(int value) {
        androidx.preference.PreferenceFragment$DividerDecoration dividerDecoration = this.mDividerDecoration;
        dividerDecoration.setDividerHeight(value);
    }

    public void setPreferenceScreen(androidx.preference.PreferenceScreen preferenceScreen) {
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        boolean flag = preferenceManager.setPreferences(preferenceScreen);
        if (!flag) {
            return;
        }
        if (preferenceScreen == null) {
            return;
        }
        this.onUnbindPreferences();
        this.mHavePrefs = true;
        boolean flag2 = this.mInitDone;
        if (!flag2) {
            return;
        }
        this.postBindPreferences();
    }

    public void setPreferencesFromResource(int value, String text) {
        this.requirePreferenceManager();
        androidx.preference.PreferenceManager preferenceManager = this.mPreferenceManager;
        android.content.Context context = this.mStyledContext;
        androidx.preference.PreferenceScreen preferenceScreen = preferenceManager.inflateFromResource(context, value, (androidx.preference.PreferenceScreen) null);
        if (text == null) {
            this.setPreferenceScreen(preferenceScreen);
            return;
        }
        androidx.preference.Preference preference = ((androidx.preference.PreferenceGroup) preferenceScreen).findPreference((CharSequence) text);
        boolean flag = preference instanceof androidx.preference.PreferenceScreen;
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Preference object with key ");
            stringBuilder.append(text);
            stringBuilder.append(" is not a PreferenceScreen");
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        androidx.preference.PreferenceScreen preferenceScreen2 = (androidx.preference.PreferenceScreen) preference;
        this.setPreferenceScreen(preferenceScreen2);
    }
}
