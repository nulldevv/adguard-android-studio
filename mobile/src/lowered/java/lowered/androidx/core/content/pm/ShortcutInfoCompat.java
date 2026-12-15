package lowered.androidx.core.content.pm;

/** ShortcutInfoCompat.java (androidx.core.content.pm.ShortcutInfoCompat) */
public final class ShortcutInfoCompat {
    public static final String EXTRA_LOCUS_ID = "extraLocusId";
    public static final String EXTRA_LONG_LIVED = "extraLongLived";
    public static final String EXTRA_PERSON_ = "extraPerson_";
    public static final String EXTRA_PERSON_COUNT = "extraPersonCount";
    public static final String EXTRA_SLICE_URI = "extraSliceUri";
    public static final int SURFACE_LAUNCHER = 1;
    /** Landroid/content/ComponentName; */
    public Object mActivity;
    /** Ljava/util/Set; */
    public Object mCategories;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/lang/CharSequence; */
    public Object mDisabledMessage;
    public int mDisabledReason;
    public int mExcludedSurfaces;
    /** Landroid/os/PersistableBundle; */
    public Object mExtras;
    public boolean mHasKeyFieldsOnly;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mIcon;
    public String mId;
    /** [Landroid/content/Intent; */
    public Object[] mIntents;
    public boolean mIsAlwaysBadged;
    public boolean mIsCached;
    public boolean mIsDeclaredInManifest;
    public boolean mIsDynamic;
    public boolean mIsEnabled;
    public boolean mIsImmutable;
    public boolean mIsLongLived;
    public boolean mIsPinned;
    /** Ljava/lang/CharSequence; */
    public Object mLabel;
    public long mLastChangedTimestamp;
    /** Landroidx/core/content/LocusIdCompat; */
    public Object mLocusId;
    /** Ljava/lang/CharSequence; */
    public Object mLongLabel;
    public String mPackageName;
    /** [Landroidx/core/app/Person; */
    public Object[] mPersons;
    public int mRank;
    /** Landroid/os/Bundle; */
    public Object mTransientExtras;
    /** Landroid/os/UserHandle; */
    public Object mUser;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsEnabled = i0;
        return;
    }

    /** buildLegacyExtrasBundle()Landroid/os/PersistableBundle; */
    public static Object buildLegacyExtrasBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.PersistableBundle.$allocate();
                    ((api.android.os.PersistableBundle) o0).$init();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras = o0;
                case 2:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPersons;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    o2 = "extraPersonCount";
                    i0 = java.lang.reflect.Array.getLength(o0);
                    ((api.android.os.BaseBundle) o1).putInt(o2, i0);
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPersons;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "extraPerson_";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = i0 + 1;
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPersons;
                    o0 = ((Object[]) o4)[i0];
                    o0 = ((api.androidx.core.app.Person) o0).toPersistableBundle();
                    ((api.android.os.PersistableBundle) o1).putPersistableBundle(o2, o0);
                    i0 = i3;
                    block = 5; continue;
                case 7:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLocusId;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    o2 = "extraLocusId";
                    o0 = ((api.androidx.core.content.LocusIdCompat) o0).getId();
                    ((api.android.os.BaseBundle) o1).putString(o2, o0);
                case 9:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    o1 = "extraLongLived";
                    i2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsLongLived;
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    return o0;
            }
        }
    }

    /** fromShortcuts(Landroid/content/Context;Ljava/util/List;)Ljava/util/List; */
    public static Object fromShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg2).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.pm.ShortcutInfo.class);
                    o2 = api.androidx.core.content.pm.ShortcutInfoCompat$Builder.$allocate();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) o2).$init(arg1, o1);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) o2).build();
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getLocusId(Landroid/content/pm/ShortcutInfo;)Landroidx/core/content/LocusIdCompat; */
    public static Object getLocusId(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = api.androidx.core.content.pm.d.a(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    arg1 = api.androidx.core.content.pm.d.a(arg1);
                    arg1 = api.androidx.core.content.LocusIdCompat.toLocusIdCompat(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.android.content.pm.ShortcutInfo) arg1).getExtras();
                    arg1 = api.androidx.core.content.pm.ShortcutInfoCompat.getLocusIdFromExtra(arg1);
                    return arg1;
            }
        }
    }

    /** getLocusIdFromExtra(Landroid/os/PersistableBundle;)Landroidx/core/content/LocusIdCompat; */
    public static Object getLocusIdFromExtra(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "extraLocusId";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.core.content.LocusIdCompat.$allocate();
                    ((api.androidx.core.content.LocusIdCompat) o0).$init(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** getLongLivedFromExtra(Landroid/os/PersistableBundle;)Z */
    public static int getLongLivedFromExtra(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = "extraLongLived";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** getPersonsFromExtra(Landroid/os/PersistableBundle;)[Landroidx/core/app/Person; */
    public static Object getPersonsFromExtra(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = "extraPersonCount";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    o1 = new api.androidx.core.app.Person[i0];
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "extraPerson_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = i2 + 1;
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = ((api.android.os.PersistableBundle) arg1).getPersistableBundle(o3);
                    o3 = api.androidx.core.app.Person.fromPersistableBundle(o3);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i4;
                    block = 4; continue;
                case 6:
                    return o1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** addToIntent(Landroid/content/Intent;)Landroid/content/Intent; */
    public static Object addToIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIntents;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                    o0 = ((Object[]) o0)[i1];
                    o1 = "android.intent.extra.shortcut.INTENT";
                    o0 = ((api.android.content.Intent) arg1).putExtra$6(o1, o0);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLabel;
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                    o2 = "android.intent.extra.shortcut.NAME";
                    ((api.android.content.Intent) o0).putExtra$2(o2, o1);
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIcon;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsAlwaysBadged;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mActivity;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    try {
                        o1 = ((api.android.content.pm.PackageManager) o0).getActivityIcon(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mContext;
                    o1 = ((api.android.content.Context) o1).getApplicationInfo();
                    o1 = ((api.android.content.pm.PackageItemInfo) o1).loadIcon(o0);
                case 6:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIcon;
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mContext;
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).addToShortcutIntent(arg1, o1, o2);
                case 7:
                    return arg1;
            }
        }
    }

    /** getActivity()Landroid/content/ComponentName; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mActivity;
        return o0;
    }

    /** getCategories()Ljava/util/Set; */
    public static Object getCategories(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mCategories;
        return o0;
    }

    /** getDisabledMessage()Ljava/lang/CharSequence; */
    public static Object getDisabledMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mDisabledMessage;
        return o0;
    }

    /** getDisabledReason()I */
    public static int getDisabledReason(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mDisabledReason;
        return i0;
    }

    /** getExcludedFromSurfaces()I */
    public static int getExcludedFromSurfaces(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExcludedSurfaces;
        return i0;
    }

    /** getExtras()Landroid/os/PersistableBundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
        return o0;
    }

    /** getIcon()Landroidx/core/graphics/drawable/IconCompat; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIcon;
        return o0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mId;
        return o0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIntents;
        i1 = java.lang.reflect.Array.getLength(o0);
        i1 = i1 + -1;
        o0 = ((Object[]) o0)[i1];
        return o0;
    }

    /** getIntents()[Landroid/content/Intent; */
    public static Object getIntents(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIntents;
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.android.content.Intent[].class);
        return o0;
    }

    /** getLastChangedTimestamp()J */
    public static long getLastChangedTimestamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLastChangedTimestamp;
        return l0;
    }

    /** getLocusId()Landroidx/core/content/LocusIdCompat; */
    public static Object getLocusId$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLocusId;
        return o0;
    }

    /** getLongLabel()Ljava/lang/CharSequence; */
    public static Object getLongLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLongLabel;
        return o0;
    }

    /** getPackage()Ljava/lang/String; */
    public static Object getPackage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPackageName;
        return o0;
    }

    /** getRank()I */
    public static int getRank(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mRank;
        return i0;
    }

    /** getShortLabel()Ljava/lang/CharSequence; */
    public static Object getShortLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLabel;
        return o0;
    }

    /** getTransientExtras()Landroid/os/Bundle; */
    public static Object getTransientExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mTransientExtras;
        return o0;
    }

    /** getUserHandle()Landroid/os/UserHandle; */
    public static Object getUserHandle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mUser;
        return o0;
    }

    /** hasKeyFieldsOnly()Z */
    public static int hasKeyFieldsOnly(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mHasKeyFieldsOnly;
        return i0;
    }

    /** isCached()Z */
    public static int isCached(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsCached;
        return i0;
    }

    /** isDeclaredInManifest()Z */
    public static int isDeclaredInManifest(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsDeclaredInManifest;
        return i0;
    }

    /** isDynamic()Z */
    public static int isDynamic(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsDynamic;
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsEnabled;
        return i0;
    }

    /** isExcludedFromSurfaces(I)Z */
    public static int isExcludedFromSurfaces(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExcludedSurfaces;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isImmutable()Z */
    public static int isImmutable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsImmutable;
        return i0;
    }

    /** isPinned()Z */
    public static int isPinned(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsPinned;
        return i0;
    }

    /** toShortcutInfo()Landroid/content/pm/ShortcutInfo; */
    public static Object toShortcutInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutInfo$Builder.$allocate();
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mContext;
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mId;
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).$init(o1, o2);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLabel;
                    o0 = ((api.android.content.pm.ShortcutInfo$Builder) o0).setShortLabel(o1);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIntents;
                    o0 = ((api.android.content.pm.ShortcutInfo$Builder) o0).setIntents(o1);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIcon;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mContext;
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) o1).toIcon(o2);
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setIcon(o1);
                case 2:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLongLabel;
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLongLabel;
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setLongLabel(o1);
                case 4:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mDisabledMessage;
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mDisabledMessage;
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setDisabledMessage(o1);
                case 6:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mActivity;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setActivity(o1);
                case 8:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mCategories;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setCategories(o1);
                case 10:
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mRank;
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setRank(i1);
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExtras;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setExtras(o1);
                case 12:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 22; continue; }
                case 13:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPersons;
                    if (o1 == null) { block = 19; continue; }
                case 14:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 <= 0) { block = 19; continue; }
                case 15:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o2 = new api.android.app.Person[i1];
                    i3 = 0;
                    o3 = null;
                case 16:
                    if (i3 >= i1) { block = 18; continue; }
                case 17:
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mPersons;
                    o4 = ((Object[]) o4)[i3];
                    o4 = ((api.androidx.core.app.Person) o4).toAndroidPerson();
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 16; continue;
                case 18:
                    api.androidx.core.content.pm.a.a(o0, o2);
                case 19:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mLocusId;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o1 = ((api.androidx.core.content.LocusIdCompat) o1).toLocusId();
                    api.androidx.core.content.pm.b.a(o0, o1);
                case 21:
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mIsLongLived;
                    api.androidx.core.content.pm.c.a(o0, i1);
                    block = 23; continue;
                case 22:
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).buildLegacyExtrasBundle();
                    ((api.android.content.pm.ShortcutInfo$Builder) o0).setExtras(o1);
                case 23:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 33;
                    if (i1 < i2) { block = 25; continue; }
                case 24:
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) self).mExcludedSurfaces;
                    api.androidx.core.content.pm.ShortcutInfoCompat$Api33Impl.setExcludedFromSurfaces(o0, i1);
                case 25:
                    o0 = ((api.android.content.pm.ShortcutInfo$Builder) o0).build();
                    return o0;
            }
        }
    }
}
