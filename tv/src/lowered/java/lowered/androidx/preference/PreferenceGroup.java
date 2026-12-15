package lowered.androidx.preference;

/** PreferenceGroup.java (androidx.preference.PreferenceGroup) */
public final class PreferenceGroup {
    public static final String TAG = "PreferenceGroup";
    public boolean mAttachedToHierarchy;
    /** Ljava/lang/Runnable; */
    public Object mClearRecycleCacheRunnable;
    public int mCurrentPreferenceOrder;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mIdRecycleCache;
    public int mInitialExpandedChildrenCount;
    /** Landroidx/preference/PreferenceGroup$OnExpandButtonClickListener; */
    public Object mOnExpandButtonClickListener;
    public boolean mOrderingAsAdded;
    /** Ljava/util/List; */
    public Object mPreferences;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceGroup) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceGroup) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$init(arg1, arg2, arg3, arg4);
                    o0 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o0).$init();
                    ((api.androidx.preference.PreferenceGroup) self).mIdRecycleCache = o0;
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    ((api.androidx.preference.PreferenceGroup) self).mHandler = o0;
                    i0 = 1;
                    ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.preference.PreferenceGroup) self).mCurrentPreferenceOrder = i1;
                    ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy = i1;
                    i1 = 0x7fffffff;
                    ((api.androidx.preference.PreferenceGroup) self).mInitialExpandedChildrenCount = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.preference.PreferenceGroup) self).mOnExpandButtonClickListener = o2;
                    o2 = api.androidx.preference.PreferenceGroup$1.$allocate();
                    ((api.androidx.preference.PreferenceGroup$1) o2).$init(self);
                    ((api.androidx.preference.PreferenceGroup) self).mClearRecycleCacheRunnable = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.preference.PreferenceGroup) self).mPreferences = o2;
                    o2 = api.androidx.preference.R$styleable.PreferenceGroup;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2, arg3, arg4);
                    iA2 = api.androidx.preference.R$styleable.PreferenceGroup_orderingFromXml;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, i0);
                    ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded = iA2;
                    iA2 = api.androidx.preference.R$styleable.PreferenceGroup_initialExpandedChildrenCount;
                    iA2 = ((api.android.content.res.TypedArray) arg1).hasValue(iA2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA2 = api.androidx.preference.R$styleable.PreferenceGroup_initialExpandedChildrenCount;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getInt(arg1, iA2, iA2, i1);
                    ((api.androidx.preference.PreferenceGroup) self).setInitialExpandedChildrenCount(iA2);
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** removePreferenceInt(Landroidx/preference/Preference;)Z */
    public static int removePreferenceInt(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.preference.Preference) arg1).onPrepareForRemoval();
                        o0 = ((api.androidx.preference.Preference) arg1).getParent();
                        if (o0 != self) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.androidx.preference.Preference) arg1).assignParent(o0);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                        i0 = ((api.java.util.List) o0).remove(arg1);
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.androidx.preference.Preference) arg1).getKey();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.preference.PreferenceGroup) self).mIdRecycleCache;
                        l3 = ((api.androidx.preference.Preference) arg1).getId();
                        o3 = api.java.lang.Long.valueOf(l3);
                        ((api.androidx.collection.SimpleArrayMap) o2).put(o1, o3);
                        o1 = ((api.androidx.preference.PreferenceGroup) self).mHandler;
                        o2 = ((api.androidx.preference.PreferenceGroup) self).mClearRecycleCacheRunnable;
                        ((api.android.os.Handler) o1).removeCallbacks(o2);
                        o1 = ((api.androidx.preference.PreferenceGroup) self).mHandler;
                        o2 = ((api.androidx.preference.PreferenceGroup) self).mClearRecycleCacheRunnable;
                        ((api.android.os.Handler) o1).post(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy;
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.preference.Preference) arg1).onDetached();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** addItemFromInflater(Landroidx/preference/Preference;)V */
    public static void addItemFromInflater(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceGroup) self).addPreference(arg1);
        return;
    }

    /** addPreference(Landroidx/preference/Preference;)Z */
    public static int addPreference(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) arg1).getKey();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o0 = self;
                case 4:
                    o2 = ((api.androidx.preference.Preference) o0).getParent();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.preference.Preference) o0).getParent();
                    block = 4; continue;
                case 6:
                    o2 = ((api.androidx.preference.Preference) arg1).getKey();
                    o0 = ((api.androidx.preference.PreferenceGroup) o0).findPreference(o2);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "PreferenceGroup";
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Found duplicated key: \"";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\". This can cause unintended behaviour, please use unique keys for every preference.";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, o2);
                case 8:
                    i0 = ((api.androidx.preference.Preference) arg1).getOrder();
                    i2 = 0x7fffffff;
                    if (i0 != i2) { block = 13; continue; }
                case 9:
                    i0 = ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.androidx.preference.PreferenceGroup) self).mCurrentPreferenceOrder;
                    i2 = i0 + 1;
                    ((api.androidx.preference.PreferenceGroup) self).mCurrentPreferenceOrder = i2;
                    ((api.androidx.preference.Preference) arg1).setOrder(i0);
                case 11:
                    i0 = (arg1 instanceof api.androidx.preference.PreferenceGroup ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.preference.PreferenceGroup.class);
                    i2 = ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded;
                    ((api.androidx.preference.PreferenceGroup) o0).setOrderingAsAdded(i2);
                case 13:
                    o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                    i0 = api.java.util.Collections.binarySearch(o0, arg1);
                    if (i0 >= 0) { block = 15; continue; }
                case 14:
                    i0 = i0 * -1;
                    i0 = i0 - i1;
                case 15:
                    i2 = ((api.androidx.preference.PreferenceGroup) self).onPrepareAddPreference(arg1);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 17:
                    bridge.Runtime.lock(self);
                case 18:
                    try {
                        o2 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                        ((api.java.util.List) o2).add(i0, arg1);
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 19:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
                    o2 = ((api.androidx.preference.Preference) arg1).getKey();
                    if (o2 == null) { block = 22; continue; }
                case 20:
                    o3 = ((api.androidx.preference.PreferenceGroup) self).mIdRecycleCache;
                    i3 = ((api.androidx.collection.SimpleArrayMap) o3).containsKey(o2);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    o3 = ((api.androidx.preference.PreferenceGroup) self).mIdRecycleCache;
                    o3 = ((api.androidx.collection.SimpleArrayMap) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    o5 = ((api.androidx.preference.PreferenceGroup) self).mIdRecycleCache;
                    ((api.androidx.collection.SimpleArrayMap) o5).remove(o2);
                    block = 23; continue;
                case 22:
                    l3 = ((api.androidx.preference.PreferenceManager) o0).getNextId();
                case 23:
                    ((api.androidx.preference.Preference) arg1).onAttachedToHierarchy(o0, l3);
                    ((api.androidx.preference.Preference) arg1).assignParent(self);
                    i0 = ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy;
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.preference.Preference) arg1).onAttached();
                case 25:
                    ((api.androidx.preference.Preference) self).notifyHierarchyChanged();
                    return i1;
                case 26:
                    arg1 = caughtError;
                case 27:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 28:
                    throw (Throwable) arg1;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$dispatchRestoreInstanceState(arg1);
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i1);
                    ((api.androidx.preference.Preference) o2).dispatchRestoreInstanceState(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** dispatchSaveInstanceState(Landroid/os/Bundle;)V */
    public static void dispatchSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$dispatchSaveInstanceState(arg1);
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i1);
                    ((api.androidx.preference.Preference) o2).dispatchSaveInstanceState(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** findPreference(Ljava/lang/CharSequence;)Landroidx/preference/Preference; */
    public static Object findPreference(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).getKey();
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 11; continue; }
                case 5:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i1);
                    o3 = ((api.androidx.preference.Preference) o2).getKey();
                    i3 = api.android.text.TextUtils.$equals(o3, arg1);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    i3 = (o2 instanceof api.androidx.preference.PreferenceGroup ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.PreferenceGroup.class);
                    o2 = ((api.androidx.preference.PreferenceGroup) o2).findPreference(arg1);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    return o2;
                case 10:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Key cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getInitialExpandedChildrenCount()I */
    public static int getInitialExpandedChildrenCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceGroup) self).mInitialExpandedChildrenCount;
        return i0;
    }

    /** getOnExpandButtonClickListener()Landroidx/preference/PreferenceGroup$OnExpandButtonClickListener; */
    public static Object getOnExpandButtonClickListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceGroup) self).mOnExpandButtonClickListener;
        return o0;
    }

    /** getPreference(I)Landroidx/preference/Preference; */
    public static Object getPreference(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.preference.Preference.class);
        return oA1;
    }

    /** getPreferenceCount()I */
    public static int getPreferenceCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** isAttached()Z */
    public static int isAttached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy;
        return i0;
    }

    /** isOnSameScreenAsChildren()Z */
    public static int isOnSameScreenAsChildren(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isOrderingAsAdded()Z */
    public static int isOrderingAsAdded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded;
        return i0;
    }

    /** notifyDependencyChange(Z)V */
    public static void notifyDependencyChange(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$notifyDependencyChange(arg1);
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i1);
                    ((api.androidx.preference.Preference) o2).onParentChanged(self, arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onAttached()V */
    public static void onAttached(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$onAttached();
                    i0 = 1;
                    ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy = i0;
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i1);
                    ((api.androidx.preference.Preference) o2).onAttached();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onDetached()V */
    public static void onDetached(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$onDetached();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.preference.PreferenceGroup) self).mAttachedToHierarchy = i0;
                    i1 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                case 1:
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) self).getPreference(i0);
                    ((api.androidx.preference.Preference) o2).onDetached();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onPrepareAddPreference(Landroidx/preference/Preference;)Z */
    public static int onPrepareAddPreference(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.preference.Preference) self).shouldDisableDependents();
        ((api.androidx.preference.Preference) arg1).onParentChanged(self, i0);
        iA1 = 1;
        return iA1;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.preference.PreferenceGroup$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.PreferenceGroup$SavedState.class);
                    i0 = ((api.androidx.preference.PreferenceGroup$SavedState) arg1).mInitialExpandedChildrenCount;
                    ((api.androidx.preference.PreferenceGroup) self).mInitialExpandedChildrenCount = i0;
                    arg1 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 4:
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.androidx.preference.Preference) self).$parent$onSaveInstanceState();
        o1 = api.androidx.preference.PreferenceGroup$SavedState.$allocate();
        i2 = ((api.androidx.preference.PreferenceGroup) self).mInitialExpandedChildrenCount;
        ((api.androidx.preference.PreferenceGroup$SavedState) o1).$init(o0, i2);
        return o1;
    }

    /** removeAll()V */
    public static void removeAll(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                        i1 = ((api.java.util.List) o0).size();
                        i1 = i1 + -1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (i1 < 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                        o2 = ((api.java.util.List) o0).get(i2);
                        o2 = bridge.Runtime.cast(o2, api.androidx.preference.Preference.class);
                        ((api.androidx.preference.PreferenceGroup) self).removePreferenceInt(o2);
                        i1 = i1 + -1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.androidx.preference.Preference) self).notifyHierarchyChanged();
                    return;
                case 7:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) o0;
            }
        }
    }

    /** removePreference(Landroidx/preference/Preference;)Z */
    public static int removePreference(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.preference.PreferenceGroup) self).removePreferenceInt(arg1);
        ((api.androidx.preference.Preference) self).notifyHierarchyChanged();
        return iA1;
    }

    /** removePreferenceRecursively(Ljava/lang/CharSequence;)Z */
    public static int removePreferenceRecursively(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.preference.PreferenceGroup) self).findPreference(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.preference.Preference) arg1).getParent();
                    iA1 = ((api.androidx.preference.PreferenceGroup) o0).removePreference(arg1);
                    return iA1;
            }
        }
    }

    /** setInitialExpandedChildrenCount(I)V */
    public static void setInitialExpandedChildrenCount(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x7fffffff;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).hasKey();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " should have a key defined if it contains an expandable preference";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "PreferenceGroup";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                case 3:
                    ((api.androidx.preference.PreferenceGroup) self).mInitialExpandedChildrenCount = arg1;
                    return;
            }
        }
    }

    /** setOnExpandButtonClickListener(Landroidx/preference/PreferenceGroup$OnExpandButtonClickListener;)V */
    public static void setOnExpandButtonClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceGroup) self).mOnExpandButtonClickListener = arg1;
        return;
    }

    /** setOrderingAsAdded(Z)V */
    public static void setOrderingAsAdded(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.PreferenceGroup) self).mOrderingAsAdded = arg1;
        return;
    }

    /** sortPreferences()V */
    public static void sortPreferences(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.preference.PreferenceGroup) self).mPreferences;
                        api.java.util.Collections.sort(o0);
                        bridge.Runtime.unlock(self);
                        return;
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
}
