package lowered.androidx.core.content.pm;

/** ShortcutInfoCompat.java (androidx.core.content.pm.ShortcutInfoCompat$Builder) */
public final class ShortcutInfoCompat$Builder {
    /** Ljava/util/Map; */
    public Object mCapabilityBindingParams;
    /** Ljava/util/Set; */
    public Object mCapabilityBindings;
    /** Landroidx/core/content/pm/ShortcutInfoCompat; */
    public Object mInfo;
    public boolean mIsConversation;
    /** Landroid/net/Uri; */
    public Object mSliceUri;

    /** <init>(Landroid/content/Context;Landroid/content/pm/ShortcutInfo;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.core.content.pm.ShortcutInfoCompat.$allocate();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo = o0;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mContext = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getId();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mId = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getPackage();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mPackageName = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getIntents();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.Intent[].class);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIntents = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getActivity();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mActivity = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getShortLabel();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLabel = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getLongLabel();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLongLabel = arg1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getDisabledMessage();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mDisabledMessage = arg1;
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = ((api.android.content.pm.ShortcutInfo) arg2).getDisabledReason();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mDisabledReason = i1;
                    o1 = ((api.android.content.pm.ShortcutInfo) arg2).getCategories();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mCategories = o1;
                    o1 = ((api.android.content.pm.ShortcutInfo) arg2).getExtras();
                    o1 = api.androidx.core.content.pm.ShortcutInfoCompat.getPersonsFromExtra(o1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mPersons = o1;
                    o1 = ((api.android.content.pm.ShortcutInfo) arg2).getUserHandle();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mUser = o1;
                    l1 = ((api.android.content.pm.ShortcutInfo) arg2).getLastChangedTimestamp();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLastChangedTimestamp = l1;
                    i1 = 30;
                    if (iA1 < i1) { block = 2; continue; }
                case 1:
                    iA1 = api.androidx.core.content.pm.e.a(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsCached = iA1;
                case 2:
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).isDynamic();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsDynamic = iA1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).isPinned();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsPinned = iA1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).isDeclaredInManifest();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsDeclaredInManifest = iA1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).isImmutable();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsImmutable = iA1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).isEnabled();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsEnabled = iA1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).hasKeyFieldsOnly();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mHasKeyFieldsOnly = iA1;
                    arg1 = api.androidx.core.content.pm.ShortcutInfoCompat.getLocusId(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLocusId = arg1;
                    iA1 = ((api.android.content.pm.ShortcutInfo) arg2).getRank();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mRank = iA1;
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg2).getExtras();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.core.content.pm.ShortcutInfoCompat.$allocate();
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).$init();
        ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo = o0;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mContext = arg1;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mId = arg2;
        return;
    }

    /** <init>(Landroidx/core/content/pm/ShortcutInfoCompat;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.core.content.pm.ShortcutInfoCompat.$allocate();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo = o0;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mContext;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mContext = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mId;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mId = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mPackageName;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mPackageName = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIntents;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf$2(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.android.content.Intent[].class);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIntents = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mActivity;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mActivity = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mLabel;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLabel = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mLongLabel;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLongLabel = o1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mDisabledMessage;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mDisabledMessage = o1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mDisabledReason;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mDisabledReason = i1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIcon;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIcon = o1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsAlwaysBadged;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsAlwaysBadged = i1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mUser;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mUser = o1;
                    l1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mLastChangedTimestamp;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLastChangedTimestamp = l1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsCached;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsCached = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsDynamic;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsDynamic = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsPinned;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsPinned = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsDeclaredInManifest;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsDeclaredInManifest = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsImmutable;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsImmutable = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsEnabled;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsEnabled = i1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mLocusId;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLocusId = o1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mIsLongLived;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsLongLived = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mHasKeyFieldsOnly;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mHasKeyFieldsOnly = i1;
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mRank;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mRank = i1;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mPersons;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf$2(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.Person[].class);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mPersons = o1;
                case 2:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mCategories;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.HashSet.$allocate();
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mCategories;
                    ((api.java.util.HashSet) o1).$init(o2);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mCategories = o1;
                case 4:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mExtras;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras = o1;
                case 6:
                    iA1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mExcludedSurfaces;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExcludedSurfaces = iA1;
                    return;
            }
        }
    }

    /** addCapabilityBinding(Ljava/lang/String;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object addCapabilityBinding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindings;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindings = o0;
                case 2:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindings;
                    ((api.java.util.Set) o0).add(arg1);
                    return self;
            }
        }
    }

    /** addCapabilityBinding(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object addCapabilityBinding$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).addCapabilityBinding(arg1);
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams = o0;
                case 3:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.java.util.Map) o0).put(arg1, o1);
                case 5:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    ((api.java.util.Map) arg1).put(arg2, arg3);
                case 6:
                    return self;
            }
        }
    }

    /** build()Landroidx/core/content/pm/ShortcutInfoCompat; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLabel;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 1:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIntents;
                    if (o1 == null) { block = 27; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i1 == 0) { block = 27; continue; }
                case 3:
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mIsConversation;
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLocusId;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.core.content.LocusIdCompat.$allocate();
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mId;
                    ((api.androidx.core.content.LocusIdCompat) o1).$init(o2);
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLocusId = o1;
                case 6:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    i1 = 1;
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsLongLived = i1;
                case 7:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindings;
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mCategories;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mCategories = o1;
                case 10:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mCategories;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindings;
                    ((api.java.util.Set) o0).addAll(o1);
                case 11:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    if (o0 == null) { block = 22; continue; }
                case 12:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    o1 = api.android.os.PersistableBundle.$allocate();
                    ((api.android.os.PersistableBundle) o1).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras = o1;
                case 14:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mCapabilityBindingParams;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map.class);
                    o3 = ((api.java.util.Map) o2).keySet();
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o4).mExtras;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.String[i5];
                    o3 = ((api.java.util.Set) o3).toArray(o6);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String[].class);
                    ((api.android.os.BaseBundle) o4).putStringArray(o1, o3);
                    o3 = ((api.java.util.Map) o2).keySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 17:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 18:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o6 = ((api.java.util.Map) o2).get(o4);
                    o6 = bridge.Runtime.cast(o6, api.java.util.List.class);
                    o7 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o7 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o7).mExtras;
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    o9 = "/";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o8).$toString();
                    if (o6 != null) { block = 20; continue; }
                case 19:
                    o6 = new api.java.lang.String[i5];
                    block = 21; continue;
                case 20:
                    o8 = new api.java.lang.String[i5];
                    o6 = ((api.java.util.List) o6).toArray(o8);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String[].class);
                case 21:
                    ((api.android.os.BaseBundle) o7).putStringArray(o4, o6);
                    block = 17; continue;
                case 22:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mSliceUri;
                    if (o0 == null) { block = 26; continue; }
                case 23:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras;
                    if (o1 != null) { block = 25; continue; }
                case 24:
                    o1 = api.android.os.PersistableBundle.$allocate();
                    ((api.android.os.PersistableBundle) o1).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras = o1;
                case 25:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras;
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mSliceUri;
                    o1 = api.androidx.core.net.UriCompat.toSafeString(o1);
                    o2 = "extraSliceUri";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                case 26:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
                    return o0;
                case 27:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Shortcut must have an intent";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 28:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Shortcut must have a non-empty label";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setActivity(Landroid/content/ComponentName;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setActivity(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mActivity = arg1;
        return self;
    }

    /** setAlwaysBadged()Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setAlwaysBadged(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        i1 = 1;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsAlwaysBadged = i1;
        return self;
    }

    /** setCategories(Ljava/util/Set;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setCategories(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.collection.ArraySet.$allocate();
        ((api.androidx.collection.ArraySet) o0).$init();
        ((api.androidx.collection.ArraySet) o0).addAll$2(arg1);
        arg1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).mCategories = o0;
        return self;
    }

    /** setDisabledMessage(Ljava/lang/CharSequence;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setDisabledMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mDisabledMessage = arg1;
        return self;
    }

    /** setExcludedFromSurfaces(I)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setExcludedFromSurfaces(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExcludedSurfaces = arg1;
        return self;
    }

    /** setExtras(Landroid/os/PersistableBundle;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mExtras = arg1;
        return self;
    }

    /** setIcon(Landroidx/core/graphics/drawable/IconCompat;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIcon = arg1;
        return self;
    }

    /** setIntent(Landroid/content/Intent;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setIntent(Object self, Object arg1) throws Throwable {
        arg1 = new api.android.content.Intent[] {(api.android.content.Intent) arg1};
        arg1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).setIntents(arg1);
        return arg1;
    }

    /** setIntents([Landroid/content/Intent;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setIntents(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIntents = arg1;
        return self;
    }

    /** setIsConversation()Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setIsConversation(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mIsConversation = i0;
        return self;
    }

    /** setLocusId(Landroidx/core/content/LocusIdCompat;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setLocusId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLocusId = arg1;
        return self;
    }

    /** setLongLabel(Ljava/lang/CharSequence;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setLongLabel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLongLabel = arg1;
        return self;
    }

    /** setLongLived()Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setLongLived(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        i1 = 1;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsLongLived = i1;
        return self;
    }

    /** setLongLived(Z)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setLongLived$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mIsLongLived = arg1;
        return self;
    }

    /** setPerson(Landroidx/core/app/Person;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setPerson(Object self, Object arg1) throws Throwable {
        arg1 = new api.androidx.core.app.Person[] {(api.androidx.core.app.Person) arg1};
        arg1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).setPersons(arg1);
        return arg1;
    }

    /** setPersons([Landroidx/core/app/Person;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setPersons(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mPersons = arg1;
        return self;
    }

    /** setRank(I)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setRank(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mRank = arg1;
        return self;
    }

    /** setShortLabel(Ljava/lang/CharSequence;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setShortLabel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mLabel = arg1;
        return self;
    }

    /** setSliceUri(Landroid/net/Uri;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setSliceUri(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mSliceUri = arg1;
        return self;
    }

    /** setTransientExtras(Landroid/os/Bundle;)Landroidx/core/content/pm/ShortcutInfoCompat$Builder; */
    public static Object setTransientExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) self).mInfo;
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
        ((api.androidx.core.content.pm.ShortcutInfoCompat) o0).mTransientExtras = arg1;
        return self;
    }
}
