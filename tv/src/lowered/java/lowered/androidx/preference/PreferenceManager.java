package lowered.androidx.preference;

/** PreferenceManager.java (androidx.preference.PreferenceManager) */
public final class PreferenceManager {
    public static final String KEY_HAS_SET_DEFAULT_VALUES = "_has_set_default_values";
    public static final int STORAGE_DEFAULT = 0;
    public static final int STORAGE_DEVICE_PROTECTED = 1;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/content/SharedPreferences$Editor; */
    public Object mEditor;
    public long mNextId;
    public boolean mNoCommit;
    /** Landroidx/preference/PreferenceManager$OnDisplayPreferenceDialogListener; */
    public Object mOnDisplayPreferenceDialogListener;
    /** Landroidx/preference/PreferenceManager$OnNavigateToScreenListener; */
    public Object mOnNavigateToScreenListener;
    /** Landroidx/preference/PreferenceManager$OnPreferenceTreeClickListener; */
    public Object mOnPreferenceTreeClickListener;
    /** Landroidx/preference/PreferenceManager$PreferenceComparisonCallback; */
    public Object mPreferenceComparisonCallback;
    /** Landroidx/preference/PreferenceDataStore; */
    public Object mPreferenceDataStore;
    /** Landroidx/preference/PreferenceScreen; */
    public Object mPreferenceScreen;
    /** Landroid/content/SharedPreferences; */
    public Object mSharedPreferences;
    public int mSharedPreferencesMode;
    public String mSharedPreferencesName;
    public int mStorage;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.androidx.preference.PreferenceManager) self).mNextId = l0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceManager) self).mStorage = i0;
        ((api.androidx.preference.PreferenceManager) self).mContext = arg1;
        arg1 = api.androidx.preference.PreferenceManager.getDefaultSharedPreferencesName(arg1);
        ((api.androidx.preference.PreferenceManager) self).setSharedPreferencesName(arg1);
        return;
    }

    /** getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences; */
    public static Object getDefaultSharedPreferences(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.preference.PreferenceManager.getDefaultSharedPreferencesName(arg1);
        i1 = api.androidx.preference.PreferenceManager.getDefaultSharedPreferencesMode();
        arg1 = ((api.android.content.Context) arg1).getSharedPreferences(o0, i1);
        return arg1;
    }

    /** getDefaultSharedPreferencesMode()I */
    public static int getDefaultSharedPreferencesMode() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getDefaultSharedPreferencesName(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getDefaultSharedPreferencesName(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "_preferences";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** setDefaultValues(Landroid/content/Context;IZ)V */
    public static void setDefaultValues(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.preference.PreferenceManager.getDefaultSharedPreferencesName(arg1);
        i1 = api.androidx.preference.PreferenceManager.getDefaultSharedPreferencesMode();
        api.androidx.preference.PreferenceManager.setDefaultValues(arg1, o0, i1, arg2, arg3);
        return;
    }

    /** setDefaultValues(Landroid/content/Context;Ljava/lang/String;IIZ)V */
    public static void setDefaultValues$2(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "_has_set_default_values";
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.android.content.Context) arg1).getSharedPreferences(o0, i1);
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    arg5 = ((api.android.content.SharedPreferences) o2).getBoolean(o0, i1);
                    if (arg5 != 0) { block = 3; continue; }
                case 2:
                    oA4 = api.androidx.preference.PreferenceManager.$allocate();
                    ((api.androidx.preference.PreferenceManager) oA4).$init(arg1);
                    ((api.androidx.preference.PreferenceManager) oA4).setSharedPreferencesName(arg2);
                    ((api.androidx.preference.PreferenceManager) oA4).setSharedPreferencesMode(arg3);
                    iA1 = 0;
                    arg2 = null;
                    ((api.androidx.preference.PreferenceManager) oA4).inflateFromResource(arg1, arg4, arg2);
                    arg1 = ((api.android.content.SharedPreferences) o2).edit();
                    iA1 = 1;
                    arg1 = ((api.android.content.SharedPreferences$Editor) arg1).putBoolean(o0, iA1);
                    ((api.android.content.SharedPreferences$Editor) arg1).apply();
                case 3:
                    return;
            }
        }
    }

    /** setNoCommit(Z)V */
    public static void setNoCommit(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mEditor;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                case 3:
                    ((api.androidx.preference.PreferenceManager) self).mNoCommit = arg1;
                    return;
            }
        }
    }

    /** createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen; */
    public static Object createPreferenceScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.preference.PreferenceScreen.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.preference.PreferenceScreen) o0).$init(arg1, o1);
        ((api.androidx.preference.Preference) o0).onAttachedToHierarchy(self);
        return o0;
    }

    /** findPreference(Ljava/lang/CharSequence;)Landroidx/preference/Preference; */
    public static Object findPreference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceScreen;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.preference.PreferenceGroup) o0).findPreference(arg1);
                    return arg1;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mContext;
        return o0;
    }

    /** getEditor()Landroid/content/SharedPreferences$Editor; */
    public static Object getEditor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceDataStore;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i0 = ((api.androidx.preference.PreferenceManager) self).mNoCommit;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mEditor;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.preference.PreferenceManager) self).getSharedPreferences();
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    ((api.androidx.preference.PreferenceManager) self).mEditor = o0;
                case 5:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mEditor;
                    return o0;
                case 6:
                    o0 = ((api.androidx.preference.PreferenceManager) self).getSharedPreferences();
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    return o0;
            }
        }
    }

    /** getNextId()J */
    public static long getNextId(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.androidx.preference.PreferenceManager) self).mNextId;
                        l2 = 1L;
                        l2 = l2 + l0;
                        ((api.androidx.preference.PreferenceManager) self).mNextId = l2;
                        bridge.Runtime.unlock(self);
                        return l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o0;
            }
        }
    }

    /** getOnDisplayPreferenceDialogListener()Landroidx/preference/PreferenceManager$OnDisplayPreferenceDialogListener; */
    public static Object getOnDisplayPreferenceDialogListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mOnDisplayPreferenceDialogListener;
        return o0;
    }

    /** getOnNavigateToScreenListener()Landroidx/preference/PreferenceManager$OnNavigateToScreenListener; */
    public static Object getOnNavigateToScreenListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mOnNavigateToScreenListener;
        return o0;
    }

    /** getOnPreferenceTreeClickListener()Landroidx/preference/PreferenceManager$OnPreferenceTreeClickListener; */
    public static Object getOnPreferenceTreeClickListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mOnPreferenceTreeClickListener;
        return o0;
    }

    /** getPreferenceComparisonCallback()Landroidx/preference/PreferenceManager$PreferenceComparisonCallback; */
    public static Object getPreferenceComparisonCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceComparisonCallback;
        return o0;
    }

    /** getPreferenceDataStore()Landroidx/preference/PreferenceDataStore; */
    public static Object getPreferenceDataStore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceDataStore;
        return o0;
    }

    /** getPreferenceScreen()Landroidx/preference/PreferenceScreen; */
    public static Object getPreferenceScreen(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceScreen;
        return o0;
    }

    /** getSharedPreferences()Landroid/content/SharedPreferences; */
    public static Object getSharedPreferences(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceManager) self).getPreferenceDataStore();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferences;
                    if (o0 != null) { block = 7; continue; }
                case 3:
                    i0 = ((api.androidx.preference.PreferenceManager) self).mStorage;
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mContext;
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mContext;
                    o0 = api.androidx.core.content.ContextCompat.createDeviceProtectedStorageContext(o0);
                case 6:
                    o1 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesName;
                    i2 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesMode;
                    o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                    ((api.androidx.preference.PreferenceManager) self).mSharedPreferences = o0;
                case 7:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferences;
                    return o0;
            }
        }
    }

    /** getSharedPreferencesMode()I */
    public static int getSharedPreferencesMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesMode;
        return i0;
    }

    /** getSharedPreferencesName()Ljava/lang/String; */
    public static Object getSharedPreferencesName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesName;
        return o0;
    }

    /** inflateFromResource(Landroid/content/Context;ILandroidx/preference/PreferenceScreen;)Landroidx/preference/PreferenceScreen; */
    public static Object inflateFromResource(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.preference.PreferenceManager) self).setNoCommit(i0);
        o0 = api.androidx.preference.PreferenceInflater.$allocate();
        ((api.androidx.preference.PreferenceInflater) o0).$init(arg1, self);
        arg1 = ((api.androidx.preference.PreferenceInflater) o0).inflate(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.PreferenceScreen.class);
        ((api.androidx.preference.Preference) arg1).onAttachedToHierarchy(self);
        arg2 = 0;
        oA2 = null;
        ((api.androidx.preference.PreferenceManager) self).setNoCommit(arg2);
        return arg1;
    }

    /** isStorageDefault()Z */
    public static int isStorageDefault(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.PreferenceManager) self).mStorage;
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

    /** isStorageDeviceProtected()Z */
    public static int isStorageDeviceProtected(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.PreferenceManager) self).mStorage;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** setOnDisplayPreferenceDialogListener(Landroidx/preference/PreferenceManager$OnDisplayPreferenceDialogListener;)V */
    public static void setOnDisplayPreferenceDialogListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceManager) self).mOnDisplayPreferenceDialogListener = arg1;
        return;
    }

    /** setOnNavigateToScreenListener(Landroidx/preference/PreferenceManager$OnNavigateToScreenListener;)V */
    public static void setOnNavigateToScreenListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceManager) self).mOnNavigateToScreenListener = arg1;
        return;
    }

    /** setOnPreferenceTreeClickListener(Landroidx/preference/PreferenceManager$OnPreferenceTreeClickListener;)V */
    public static void setOnPreferenceTreeClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceManager) self).mOnPreferenceTreeClickListener = arg1;
        return;
    }

    /** setPreferenceComparisonCallback(Landroidx/preference/PreferenceManager$PreferenceComparisonCallback;)V */
    public static void setPreferenceComparisonCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceManager) self).mPreferenceComparisonCallback = arg1;
        return;
    }

    /** setPreferenceDataStore(Landroidx/preference/PreferenceDataStore;)V */
    public static void setPreferenceDataStore(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceManager) self).mPreferenceDataStore = arg1;
        return;
    }

    /** setPreferences(Landroidx/preference/PreferenceScreen;)Z */
    public static int setPreferences(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mPreferenceScreen;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.preference.PreferenceGroup) o0).onDetached();
                case 3:
                    ((api.androidx.preference.PreferenceManager) self).mPreferenceScreen = arg1;
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setSharedPreferencesMode(I)V */
    public static void setSharedPreferencesMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesMode = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferences = oA1;
        return;
    }

    /** setSharedPreferencesName(Ljava/lang/String;)V */
    public static void setSharedPreferencesName(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferencesName = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferences = arg1;
        return;
    }

    /** setStorageDefault()V */
    public static void setStorageDefault(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceManager) self).mStorage = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferences = o0;
        return;
    }

    /** setStorageDeviceProtected()V */
    public static void setStorageDeviceProtected(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.preference.PreferenceManager) self).mStorage = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceManager) self).mSharedPreferences = o0;
        return;
    }

    /** shouldCommit()Z */
    public static int shouldCommit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceManager) self).mNoCommit;
        i0 = i0 ^ 1;
        return i0;
    }

    /** showDialog(Landroidx/preference/Preference;)V */
    public static void showDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceManager) self).mOnDisplayPreferenceDialogListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceManager$OnDisplayPreferenceDialogListener) o0).onDisplayPreferenceDialog(arg1);
                case 2:
                    return;
            }
        }
    }
}
