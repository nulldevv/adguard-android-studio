package lowered.androidx.preference;

/** PreferenceGroupAdapter.java (androidx.preference.PreferenceGroupAdapter) */
public final class PreferenceGroupAdapter {
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroidx/preference/PreferenceGroup; */
    public Object mPreferenceGroup;
    /** Ljava/util/List; */
    public Object mPreferenceResourceDescriptors;
    /** Ljava/util/List; */
    public Object mPreferences;
    /** Ljava/lang/Runnable; */
    public Object mSyncRunnable;
    /** Ljava/util/List; */
    public Object mVisiblePreferences;

    /** <init>(Landroidx/preference/PreferenceGroup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).$init();
                    o0 = api.androidx.preference.PreferenceGroupAdapter$1.$allocate();
                    ((api.androidx.preference.PreferenceGroupAdapter$1) o0).$init(self);
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mSyncRunnable = o0;
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceGroup = arg1;
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mHandler = o0;
                    ((api.androidx.preference.Preference) arg1).setOnPreferenceChangeInternalListener(self);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferences = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors = o0;
                    i0 = (arg1 instanceof api.androidx.preference.PreferenceScreen ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.PreferenceScreen.class);
                    iA1 = ((api.androidx.preference.PreferenceScreen) arg1).shouldUseGeneratedIds();
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).setHasStableIds(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).setHasStableIds(iA1);
                case 3:
                    ((api.androidx.preference.PreferenceGroupAdapter) self).updatePreferences();
                    return;
            }
        }
    }

    /** createExpandButton(Landroidx/preference/PreferenceGroup;Ljava/util/List;)Landroidx/preference/ExpandButton; */
    public static Object createExpandButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = api.androidx.preference.ExpandButton.$allocate();
        o1 = ((api.androidx.preference.Preference) arg1).getContext();
        l2 = ((api.androidx.preference.Preference) arg1).getId();
        ((api.androidx.preference.ExpandButton) o0).$init(o1, arg2, l2);
        arg2 = api.androidx.preference.PreferenceGroupAdapter$3.$allocate();
        ((api.androidx.preference.PreferenceGroupAdapter$3) arg2).$init(self, arg1);
        ((api.androidx.preference.Preference) o0).setOnPreferenceClickListener(arg2);
        return o0;
    }

    /** createVisiblePreferencesList(Landroidx/preference/PreferenceGroup;)Ljava/util/List; */
    public static Object createVisiblePreferencesList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.androidx.preference.PreferenceGroup) arg1).getPreferenceCount();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 26; continue; }
                case 2:
                    o5 = ((api.androidx.preference.PreferenceGroup) arg1).getPreference(i3);
                    i6 = ((api.androidx.preference.Preference) o5).isVisible();
                    if (i6 != 0) { block = 4; continue; }
                case 3:
                    block = 25; continue;
                case 4:
                    i6 = ((api.androidx.preference.PreferenceGroupAdapter) self).isGroupExpandable(arg1);
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    i6 = ((api.androidx.preference.PreferenceGroup) arg1).getInitialExpandedChildrenCount();
                    if (i4 >= i6) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.java.util.List) o1).add(o5);
                    block = 9; continue;
                case 8:
                    ((api.java.util.List) o0).add(o5);
                case 9:
                    i6 = (o5 instanceof api.androidx.preference.PreferenceGroup ? 1 : 0);
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    i4 = i4 + 1;
                    block = 25; continue;
                case 11:
                    o5 = bridge.Runtime.cast(o5, api.androidx.preference.PreferenceGroup.class);
                    i6 = ((api.androidx.preference.PreferenceGroup) o5).isOnSameScreenAsChildren();
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    block = 25; continue;
                case 13:
                    i6 = ((api.androidx.preference.PreferenceGroupAdapter) self).isGroupExpandable(arg1);
                    if (i6 == 0) { block = 17; continue; }
                case 14:
                    i6 = ((api.androidx.preference.PreferenceGroupAdapter) self).isGroupExpandable(o5);
                    if (i6 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Nesting an expandable group inside of another expandable group is not supported!";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 17:
                    o5 = ((api.androidx.preference.PreferenceGroupAdapter) self).createVisiblePreferencesList(o5);
                    o5 = ((api.java.util.List) o5).iterator();
                case 18:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 25; continue; }
                case 19:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.preference.Preference.class);
                    i7 = ((api.androidx.preference.PreferenceGroupAdapter) self).isGroupExpandable(arg1);
                    if (i7 == 0) { block = 23; continue; }
                case 20:
                    i7 = ((api.androidx.preference.PreferenceGroup) arg1).getInitialExpandedChildrenCount();
                    if (i4 >= i7) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    ((api.java.util.List) o1).add(o6);
                    block = 24; continue;
                case 23:
                    ((api.java.util.List) o0).add(o6);
                case 24:
                    i4 = i4 + 1;
                    block = 18; continue;
                case 25:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 26:
                    i2 = ((api.androidx.preference.PreferenceGroupAdapter) self).isGroupExpandable(arg1);
                    if (i2 == 0) { block = 29; continue; }
                case 27:
                    i2 = ((api.androidx.preference.PreferenceGroup) arg1).getInitialExpandedChildrenCount();
                    if (i4 <= i2) { block = 29; continue; }
                case 28:
                    arg1 = ((api.androidx.preference.PreferenceGroupAdapter) self).createExpandButton(arg1, o1);
                    ((api.java.util.List) o0).add(arg1);
                case 29:
                    return o0;
            }
        }
    }

    /** flattenPreferenceGroup(Ljava/util/List;Landroidx/preference/PreferenceGroup;)V */
    public static void flattenPreferenceGroup(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.PreferenceGroup) arg2).sortPreferences();
                    i0 = ((api.androidx.preference.PreferenceGroup) arg2).getPreferenceCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroup) arg2).getPreference(i1);
                    ((api.java.util.List) arg1).add(o2);
                    o3 = api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor.$allocate();
                    ((api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor) o3).$init(o2);
                    o4 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    i4 = ((api.java.util.List) o4).contains(o3);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    ((api.java.util.List) o4).add(o3);
                case 4:
                    i3 = (o2 instanceof api.androidx.preference.PreferenceGroup ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.preference.PreferenceGroup.class);
                    i4 = ((api.androidx.preference.PreferenceGroup) o3).isOnSameScreenAsChildren();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.preference.PreferenceGroupAdapter) self).flattenPreferenceGroup(arg1, o3);
                case 7:
                    ((api.androidx.preference.Preference) o2).setOnPreferenceChangeInternalListener(self);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** isGroupExpandable(Landroidx/preference/PreferenceGroup;)Z */
    public static int isGroupExpandable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.preference.PreferenceGroup) arg1).getInitialExpandedChildrenCount();
                    i0 = 0x7fffffff;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** getItem(I)Landroidx/preference/Preference; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.preference.PreferenceGroupAdapter) self).getItemCount();
                    if (arg1 < i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.preference.Preference.class);
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getItemCount()I */
    public static int getItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).hasStableIds();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = -1L;
                    return l0;
                case 2:
                    oA1 = ((api.androidx.preference.PreferenceGroupAdapter) self).getItem(arg1);
                    l0 = ((api.androidx.preference.Preference) oA1).getId();
                    return l0;
            }
        }
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.preference.PreferenceGroupAdapter) self).getItem(arg1);
                    o0 = api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor.$allocate();
                    ((api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor) o0).$init(oA1);
                    oA1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    arg1 = ((api.java.util.List) oA1).indexOf(o0);
                    i1 = -1;
                    if (arg1 == i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    oA1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    arg1 = ((api.java.util.List) oA1).size();
                    o1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    ((api.java.util.List) o1).add(o0);
                    return arg1;
            }
        }
    }

    /** getPreferenceAdapterPosition(Landroidx/preference/Preference;)I */
    public static int getPreferenceAdapterPosition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.Preference.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.lang.Object) o2).$equals(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getPreferenceAdapterPosition(Ljava/lang/String;)I */
    public static int getPreferenceAdapterPosition$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.Preference.class);
                    o2 = ((api.androidx.preference.Preference) o2).getKey();
                    i2 = api.android.text.TextUtils.$equals(arg1, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.androidx.preference.PreferenceGroupAdapter) self).getItem(arg2);
        ((api.androidx.preference.PreferenceViewHolder) arg1).resetState();
        ((api.androidx.preference.Preference) oA2).onBindViewHolder(arg1);
        return;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.PreferenceViewHolder.class);
        ((api.androidx.preference.PreferenceGroupAdapter) self).onBindViewHolder(arg1, arg2);
        return;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/preference/PreferenceViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceResourceDescriptors;
                    oA2 = ((api.java.util.List) o0).get(arg2);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor.class);
                    o0 = ((api.android.view.View) arg1).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = ((api.android.view.View) arg1).getContext();
                    i2 = 0;
                    o2 = null;
                    o3 = api.androidx.preference.R$styleable.BackgroundStyle;
                    o1 = ((api.android.content.Context) o1).obtainStyledAttributes(o2, o3);
                    i2 = api.androidx.preference.R$styleable.BackgroundStyle_android_selectableItemBackground;
                    o2 = ((api.android.content.res.TypedArray) o1).getDrawable(i2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.view.View) arg1).getContext();
                    i3 = 0x1080062;
                    o2 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o2, i3);
                case 2:
                    ((api.android.content.res.TypedArray) o1).recycle();
                    i1 = ((api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor) oA2).mLayoutResId;
                    i3 = 0;
                    o3 = null;
                    arg1 = ((api.android.view.LayoutInflater) o0).inflate(i1, arg1, i3);
                    o1 = ((api.android.view.View) arg1).getBackground();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    api.androidx.core.view.ViewCompat.setBackground(arg1, o2);
                case 4:
                    i1 = 0x1020018;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    arg2 = ((api.androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor) oA2).mWidgetLayoutResId;
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.LayoutInflater) o0).inflate(arg2, o1);
                    block = 8; continue;
                case 7:
                    arg2 = 8;
                    ((api.android.view.View) o1).setVisibility(arg2);
                case 8:
                    oA2 = api.androidx.preference.PreferenceViewHolder.$allocate();
                    ((api.androidx.preference.PreferenceViewHolder) oA2).$init(arg1);
                    return oA2;
            }
        }
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder$2(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.preference.PreferenceGroupAdapter) self).onCreateViewHolder(arg1, arg2);
        return arg1;
    }

    /** onPreferenceChange(Landroidx/preference/Preference;)V */
    public static void onPreferenceChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    i0 = ((api.java.util.List) o0).indexOf(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).notifyItemChanged(i0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** onPreferenceHierarchyChange(Landroidx/preference/Preference;)V */
    public static void onPreferenceHierarchyChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mHandler;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mSyncRunnable;
        ((api.android.os.Handler) arg1).removeCallbacks(o0);
        arg1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mHandler;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mSyncRunnable;
        ((api.android.os.Handler) arg1).post(o0);
        return;
    }

    /** onPreferenceVisibilityChange(Landroidx/preference/Preference;)V */
    public static void onPreferenceVisibilityChange(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.PreferenceGroupAdapter) self).onPreferenceHierarchyChange(arg1);
        return;
    }

    /** updatePreferences()V */
    public static void updatePreferences(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferences;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.preference.Preference.class);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.preference.Preference) o1).setOnPreferenceChangeInternalListener(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferences;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferences = o1;
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceGroup;
                    ((api.androidx.preference.PreferenceGroupAdapter) self).flattenPreferenceGroup(o1, o0);
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences;
                    o1 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceGroup;
                    o1 = ((api.androidx.preference.PreferenceGroupAdapter) self).createVisiblePreferencesList(o1);
                    ((api.androidx.preference.PreferenceGroupAdapter) self).mVisiblePreferences = o1;
                    o2 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferenceGroup;
                    o2 = ((api.androidx.preference.Preference) o2).getPreferenceManager();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.androidx.preference.PreferenceManager) o2).getPreferenceComparisonCallback();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.preference.PreferenceManager) o2).getPreferenceComparisonCallback();
                    o3 = api.androidx.preference.PreferenceGroupAdapter$2.$allocate();
                    ((api.androidx.preference.PreferenceGroupAdapter$2) o3).$init(self, o0, o1, o2);
                    o0 = api.androidx.recyclerview.widget.DiffUtil.calculateDiff(o3);
                    ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) o0).dispatchUpdatesTo(self);
                    block = 7; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) self).notifyDataSetChanged();
                case 7:
                    o0 = ((api.androidx.preference.PreferenceGroupAdapter) self).mPreferences;
                    o0 = ((api.java.util.List) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.preference.Preference.class);
                    ((api.androidx.preference.Preference) o1).clearWasDetached();
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }
}
