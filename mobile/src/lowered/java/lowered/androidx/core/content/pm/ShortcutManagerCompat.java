package lowered.androidx.core.content.pm;

/** ShortcutManagerCompat.java (androidx.core.content.pm.ShortcutManagerCompat) */
public final class ShortcutManagerCompat {
    public static final String ACTION_INSTALL_SHORTCUT = "com.android.launcher.action.INSTALL_SHORTCUT";
    public static final int DEFAULT_MAX_ICON_DIMENSION_DP = 96;
    public static final int DEFAULT_MAX_ICON_DIMENSION_LOWRAM_DP = 48;
    public static final String EXTRA_SHORTCUT_ID = "android.intent.extra.shortcut.ID";
    public static final int FLAG_MATCH_CACHED = 8;
    public static final int FLAG_MATCH_DYNAMIC = 2;
    public static final int FLAG_MATCH_MANIFEST = 1;
    public static final int FLAG_MATCH_PINNED = 4;
    public static final String INSTALL_SHORTCUT_PERMISSION = "com.android.launcher.permission.INSTALL_SHORTCUT";
    public static final String SHORTCUT_LISTENER_INTENT_FILTER_ACTION = "androidx.core.content.pm.SHORTCUT_LISTENER";
    public static final String SHORTCUT_LISTENER_META_DATA_KEY = "androidx.core.content.pm.shortcut_listener_impl";
    /** Ljava/util/List; */
    public static volatile Object sShortcutInfoChangeListeners;
    /** Landroidx/core/content/pm/ShortcutInfoCompatSaver; */
    public static volatile Object sShortcutInfoCompatSaver;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addDynamicShortcuts(Landroid/content/Context;Ljava/util/List;)Z */
    public static int addDynamicShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = api.androidx.core.content.pm.ShortcutManagerCompat.removeShortcutsExcludedFromSurface(arg2, i0);
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 > i3) { block = 2; continue; }
                case 1:
                    api.androidx.core.content.pm.ShortcutManagerCompat.convertUriIconsToBitmapIcons(arg1, o1);
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.util.List) o1).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o4).toShortcutInfo();
                    ((api.java.util.ArrayList) o2).add(o4);
                    block = 3; continue;
                case 5:
                    o3 = api.android.content.pm.ShortcutManager.class;
                    o3 = ((api.android.content.Context) arg1).getSystemService$2(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ShortcutManager.class);
                    i2 = ((api.android.content.pm.ShortcutManager) o3).addDynamicShortcuts(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 7:
                    o2 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o2).addShortcuts(o1);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onShortcutAdded(arg2);
                    block = 8; continue;
                case 10:
                    return i0;
            }
        }
    }

    /** convertUriIconToBitmapIcon(Landroid/content/Context;Landroidx/core/content/pm/ShortcutInfoCompat;)Z */
    public static int convertUriIconToBitmapIcon(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).mIcon;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mType;
                    i3 = 1;
                    i4 = 6;
                    if (i2 == i4) { block = 5; continue; }
                case 3:
                    i5 = 4;
                    if (i2 == i5) { block = 5; continue; }
                case 4:
                    return i3;
                case 5:
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).getUriInputStream(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg1 = api.android.graphics.BitmapFactory.decodeStream(arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    if (i2 != i4) { block = 11; continue; }
                case 10:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithAdaptiveBitmap(arg1);
                    block = 12; continue;
                case 11:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
                case 12:
                    ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).mIcon = arg1;
                    return i3;
            }
        }
    }

    /** convertUriIconsToBitmapIcons(Landroid/content/Context;Ljava/util/List;)V */
    public static void convertUriIconsToBitmapIcons(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    i2 = api.androidx.core.content.pm.ShortcutManagerCompat.convertUriIconToBitmapIcon(arg1, o1);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) arg2).remove(o1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** createShortcutResultIntent(Landroid/content/Context;Landroidx/core/content/pm/ShortcutInfoCompat;)Landroid/content/Intent; */
    public static Object createShortcutResultIntent(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).toShortcutInfo();
                    arg1 = ((api.android.content.pm.ShortcutManager) arg1).createShortcutResultIntent(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) arg1).$init();
                case 2:
                    arg1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).addToIntent(arg1);
                    return arg1;
            }
        }
    }

    /** disableShortcuts(Landroid/content/Context;Ljava/util/List;Ljava/lang/CharSequence;)V */
    public static void disableShortcuts(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    ((api.android.content.pm.ShortcutManager) o0).disableShortcuts(arg2, arg3);
                    arg3 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) arg3).removeShortcuts(arg2);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) arg3).onShortcutRemoved(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** enableShortcuts(Landroid/content/Context;Ljava/util/List;)V */
    public static void enableShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.removeShortcutsExcludedFromSurface(arg2, i0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) arg2).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.util.List) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    o3 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o3).mId;
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = api.android.content.pm.ShortcutManager.class;
                    o2 = ((api.android.content.Context) arg1).getSystemService$2(o2);
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ShortcutManager.class);
                    ((api.android.content.pm.ShortcutManager) o2).enableShortcuts(o1);
                    o1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o1).addShortcuts(o0);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onShortcutAdded(arg2);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** getDynamicShortcuts(Landroid/content/Context;)Ljava/util/List; */
    public static Object getDynamicShortcuts(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    o0 = ((api.android.content.pm.ShortcutManager) o0).getDynamicShortcuts();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ShortcutInfo.class);
                    o3 = api.androidx.core.content.pm.ShortcutInfoCompat$Builder.$allocate();
                    ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) o3).$init(arg1, o2);
                    o2 = ((api.androidx.core.content.pm.ShortcutInfoCompat$Builder) o3).build();
                    ((api.java.util.List) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** getIconDimensionInternal(Landroid/content/Context;Z)I */
    public static int getIconDimensionInternal(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    o0 = ((api.android.content.Context) arg1).getSystemService(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.ActivityManager.class);
                    i1 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.app.ActivityManager) o0).isLowRamDevice();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 48;
                    block = 8; continue;
                case 7:
                    i0 = 96;
                case 8:
                    i0 = api.java.lang.Math.max(i1, i0);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    iA0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).xdpi);
                    block = 11; continue;
                case 10:
                    iA0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).ydpi);
                case 11:
                    arg2 = 0x43200000;
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits((float) i0);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(iA0));
                    iA0 = (int) Float.intBitsToFloat(arg2);
                    return iA0;
            }
        }
    }

    /** getIconMaxHeight(Landroid/content/Context;)I */
    public static int getIconMaxHeight(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = api.android.content.pm.ShortcutManager.class;
        arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
        iA0 = ((api.android.content.pm.ShortcutManager) arg1).getIconMaxHeight();
        return iA0;
    }

    /** getIconMaxWidth(Landroid/content/Context;)I */
    public static int getIconMaxWidth(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = api.android.content.pm.ShortcutManager.class;
        arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
        iA0 = ((api.android.content.pm.ShortcutManager) arg1).getIconMaxWidth();
        return iA0;
    }

    /** getMaxShortcutCountPerActivity(Landroid/content/Context;)I */
    public static int getMaxShortcutCountPerActivity(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = api.android.content.pm.ShortcutManager.class;
        arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
        iA0 = ((api.android.content.pm.ShortcutManager) arg1).getMaxShortcutCountPerActivity();
        return iA0;
    }

    /** getShortcutInfoChangeListeners()Ljava/util/List; */
    public static Object getShortcutInfoChangeListeners() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners;
        return o0;
    }

    /** getShortcutInfoCompatWithLowestRank(Ljava/util/List;)Ljava/lang/String; */
    public static Object getShortcutInfoCompatWithLowestRank(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    i3 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o2).getRank();
                    if (i3 <= i0) { block = 1; continue; }
                case 3:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o2).getId();
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o2).getRank();
                    i4 = i1;
                    o1 = o0;
                    i0 = i4;
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** getShortcutInfoListeners(Landroid/content/Context;)Ljava/util/List; */
    public static Object getShortcutInfoListeners(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners;
                    if (o0 != null) { block = 13; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    o2 = api.android.content.Intent.$allocate();
                    o3 = "androidx.core.content.pm.SHORTCUT_LISTENER";
                    ((api.android.content.Intent) o2).$init(o3);
                    o3 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.android.content.Intent) o2).setPackage(o3);
                    i3 = 128;
                    o1 = ((api.android.content.pm.PackageManager) o1).queryIntentActivities(o2, i3);
                    o1 = ((api.java.util.List) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ResolveInfo.class);
                    o2 = ((api.android.content.pm.ResolveInfo) o2).activityInfo;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    o2 = ((api.android.content.pm.ActivityInfo) o2).metaData;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 2; continue;
                case 7:
                    o3 = "androidx.core.content.pm.shortcut_listener_impl";
                    o2 = ((api.android.os.BaseBundle) o2).getString(o3);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    block = 2; continue;
                case 9:
                    try {
                        o3 = api.androidx.core.content.pm.ShortcutManagerCompat.class;
                        o3 = ((api.java.lang.Class) o3).getClassLoader();
                        i4 = 0;
                        o4 = null;
                        o2 = api.java.lang.Class.forName(o2, i4, o3);
                        o3 = "getInstance";
                        o4 = api.android.content.Context.class;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o2).getMethod(o3, o4);
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        i4 = 0;
                        o4 = null;
                        o2 = ((api.java.lang.reflect.Method) o2).invoke(o4, o3);
                        o2 = bridge.Runtime.cast(o2, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                        ((api.java.util.List) o0).add(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    block = 2; continue;
                case 11:
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners;
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners = o0;
                case 13:
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners;
                    return arg1;
            }
        }
    }

    /** getShortcutInfoSaverInstance(Landroid/content/Context;)Landroidx/core/content/pm/ShortcutInfoCompatSaver; */
    public static Object getShortcutInfoSaverInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.androidx.core.content.pm.ShortcutManagerCompat.class;
                        o0 = ((api.java.lang.Class) o0).getClassLoader();
                        o1 = "androidx.sharetarget.ShortcutInfoCompatSaverImpl";
                        i2 = 0;
                        o2 = null;
                        o0 = api.java.lang.Class.forName(o1, i2, o0);
                        o1 = "getInstance";
                        o2 = api.android.content.Context.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.pm.ShortcutInfoCompatSaver.class);
                        api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.content.pm.ShortcutInfoCompatSaver$NoopImpl.$allocate();
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver$NoopImpl) arg1).$init();
                    api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver = arg1;
                case 4:
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver;
                    return arg1;
            }
        }
    }

    /** getShortcuts(Landroid/content/Context;I)Ljava/util/List; */
    public static Object getShortcuts(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    o2 = api.android.content.pm.ShortcutManager.class;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    oA1 = api.androidx.core.content.pm.h.a(o0, arg2);
                    arg1 = api.androidx.core.content.pm.ShortcutInfoCompat.fromShortcuts(arg1, oA1);
                    return arg1;
                case 2:
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = arg2 & 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.content.pm.ShortcutManager) o0).getManifestShortcuts();
                    ((api.java.util.List) o1).addAll(o2);
                case 4:
                    i2 = arg2 & 2;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.android.content.pm.ShortcutManager) o0).getDynamicShortcuts();
                    ((api.java.util.List) o1).addAll(o2);
                case 6:
                    arg2 = arg2 & 4;
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.android.content.pm.ShortcutManager) o0).getPinnedShortcuts();
                    ((api.java.util.List) o1).addAll(oA1);
                case 8:
                    arg1 = api.androidx.core.content.pm.ShortcutInfoCompat.fromShortcuts(arg1, o1);
                    return arg1;
            }
        }
    }

    /** isRateLimitingActive(Landroid/content/Context;)Z */
    public static int isRateLimitingActive(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = api.android.content.pm.ShortcutManager.class;
        arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
        iA0 = ((api.android.content.pm.ShortcutManager) arg1).isRateLimitingActive();
        return iA0;
    }

    /** isRequestPinShortcutSupported(Landroid/content/Context;)Z */
    public static int isRequestPinShortcutSupported(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.android.content.pm.ShortcutManager.class;
        arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
        iA0 = ((api.android.content.pm.ShortcutManager) arg1).isRequestPinShortcutSupported();
        return iA0;
    }

    /** pushDynamicShortcut(Landroid/content/Context;Landroidx/core/content/pm/ShortcutInfoCompat;)Z */
    public static int pushDynamicShortcut(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    api.androidx.core.util.Preconditions.checkNotNull(arg2);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 32;
                    i2 = 1;
                    if (i0 > i1) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).isExcludedFromSurfaces(i2);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    o1 = api.java.util.Collections.singletonList(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onShortcutAdded(o1);
                    block = 3; continue;
                case 5:
                    return i2;
                case 6:
                    i1 = api.androidx.core.content.pm.ShortcutManagerCompat.getMaxShortcutCountPerActivity(arg1);
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    i4 = 29;
                    if (i0 > i4) { block = 10; continue; }
                case 9:
                    api.androidx.core.content.pm.ShortcutManagerCompat.convertUriIconToBitmapIcon(arg1, arg2);
                case 10:
                    i4 = 30;
                    o5 = api.android.content.pm.ShortcutManager.class;
                    if (i0 < i4) { block = 12; continue; }
                case 11:
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o5);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).toShortcutInfo();
                    api.androidx.core.content.pm.g.a(o0, o4);
                    block = 17; continue;
                case 12:
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o5);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    i4 = ((api.android.content.pm.ShortcutManager) o0).isRateLimitingActive();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    return i3;
                case 14:
                    o4 = ((api.android.content.pm.ShortcutManager) o0).getDynamicShortcuts();
                    i5 = ((api.java.util.List) o4).size();
                    if (i5 < i1) { block = 16; continue; }
                case 15:
                    o4 = api.androidx.core.content.pm.ShortcutManagerCompat$Api25Impl.getShortcutInfoWithLowestRank(o4);
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
                    o4 = api.java.util.Arrays.asList(o4);
                    ((api.android.content.pm.ShortcutManager) o0).removeDynamicShortcuts(o4);
                case 16:
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).toShortcutInfo();
                    o4 = new api.android.content.pm.ShortcutInfo[] {(api.android.content.pm.ShortcutInfo) o4};
                    o4 = api.java.util.Arrays.asList(o4);
                    ((api.android.content.pm.ShortcutManager) o0).addDynamicShortcuts(o4);
                case 17:
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                case 18:
                    try {
                        o4 = ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).getShortcuts();
                        i5 = ((api.java.util.List) o4).size();
                        if (i5 < i1) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    try {
                        o1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoCompatWithLowestRank(o4);
                        o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                        o1 = api.java.util.Arrays.asList(o1);
                        ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).removeShortcuts(o1);
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o0 = caughtError;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 21:
                    try {
                        o1 = new api.androidx.core.content.pm.ShortcutInfoCompat[] {(api.androidx.core.content.pm.ShortcutInfoCompat) arg2};
                        o1 = api.java.util.Arrays.asList(o1);
                        ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).addShortcuts(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 22:
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 23:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    o3 = api.java.util.Collections.singletonList(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onShortcutAdded(o3);
                    block = 23; continue;
                case 25:
                    arg2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).getId();
                    api.androidx.core.content.pm.ShortcutManagerCompat.reportShortcutUsed(arg1, arg2);
                    return i2;
                case 26:
                    o1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 27:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 29; continue; }
                case 28:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    o3 = api.java.util.Collections.singletonList(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o2).onShortcutAdded(o3);
                    block = 27; continue;
                case 29:
                    arg2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).getId();
                    api.androidx.core.content.pm.ShortcutManagerCompat.reportShortcutUsed(arg1, arg2);
                    throw (Throwable) o0;
                case 30:
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 31:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    o2 = api.java.util.Collections.singletonList(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onShortcutAdded(o2);
                    block = 31; continue;
                case 33:
                    arg2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).getId();
                    api.androidx.core.content.pm.ShortcutManagerCompat.reportShortcutUsed(arg1, arg2);
                    return i3;
            }
        }
    }

    /** removeAllDynamicShortcuts(Landroid/content/Context;)V */
    public static void removeAllDynamicShortcuts(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    ((api.android.content.pm.ShortcutManager) o0).removeAllDynamicShortcuts();
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).removeAllShortcuts();
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onAllShortcutsRemoved();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeDynamicShortcuts(Landroid/content/Context;Ljava/util/List;)V */
    public static void removeDynamicShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    ((api.android.content.pm.ShortcutManager) o0).removeDynamicShortcuts(arg2);
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).removeShortcuts(arg2);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onShortcutRemoved(arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeLongLivedShortcuts(Landroid/content/Context;Ljava/util/List;)V */
    public static void removeLongLivedShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    api.androidx.core.content.pm.ShortcutManagerCompat.removeDynamicShortcuts(arg1, arg2);
                    return;
                case 2:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    api.androidx.core.content.pm.f.a(o0, arg2);
                    o0 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o0).removeShortcuts(arg2);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onShortcutRemoved(arg2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** removeShortcutsExcludedFromSurface(Ljava/util/List;I)Ljava/util/List; */
    public static Object removeShortcutsExcludedFromSurface(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.java.util.Objects.requireNonNull(arg1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 32;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    i2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o1).isExcludedFromSurfaces(arg2);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).remove(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** reportShortcutUsed(Landroid/content/Context;Ljava/lang/String;)V */
    public static void reportShortcutUsed(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    api.androidx.core.util.Preconditions.checkNotNull(arg2);
                    o0 = api.android.content.pm.ShortcutManager.class;
                    o0 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.content.pm.ShortcutManager.class);
                    ((api.android.content.pm.ShortcutManager) o0).reportShortcutUsed(arg2);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    o1 = api.java.util.Collections.singletonList(arg2);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o0).onShortcutUsageReported(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** requestPinShortcut(Landroid/content/Context;Landroidx/core/content/pm/ShortcutInfoCompat;Landroid/content/IntentSender;)Z */
    public static int requestPinShortcut(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 32;
                    if (i0 > i1) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    i0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).isExcludedFromSurfaces(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 3:
                    o0 = api.android.content.pm.ShortcutManager.class;
                    arg1 = ((api.android.content.Context) arg1).getSystemService$2(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.pm.ShortcutManager.class);
                    arg2 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg2).toShortcutInfo();
                    iA0 = ((api.android.content.pm.ShortcutManager) arg1).requestPinShortcut(arg2, arg3);
                    return iA0;
            }
        }
    }

    /** setDynamicShortcuts(Landroid/content/Context;Ljava/util/List;)Z */
    public static int setDynamicShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    api.androidx.core.util.Preconditions.checkNotNull(arg2);
                    i0 = 1;
                    o1 = api.androidx.core.content.pm.ShortcutManagerCompat.removeShortcutsExcludedFromSurface(arg2, i0);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.List) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.java.util.List) o1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o4).toShortcutInfo();
                    ((api.java.util.List) o2).add(o4);
                    block = 1; continue;
                case 3:
                    o3 = api.android.content.pm.ShortcutManager.class;
                    o3 = ((api.android.content.Context) arg1).getSystemService$2(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ShortcutManager.class);
                    i2 = ((api.android.content.pm.ShortcutManager) o3).setDynamicShortcuts(o2);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 5:
                    o2 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o2).removeAllShortcuts();
                    o2 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o2).addShortcuts(o1);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onAllShortcutsRemoved();
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onShortcutAdded(arg2);
                    block = 6; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** setShortcutInfoChangeListeners(Ljava/util/List;)V */
    public static void setShortcutInfoChangeListeners(Object arg1) throws Throwable {
        api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoChangeListeners = arg1;
        return;
    }

    /** setShortcutInfoCompatSaver(Landroidx/core/content/pm/ShortcutInfoCompatSaver;)V */
    public static void setShortcutInfoCompatSaver(Object arg1) throws Throwable {
        api.androidx.core.content.pm.ShortcutManagerCompat.sShortcutInfoCompatSaver = arg1;
        return;
    }

    /** updateShortcuts(Landroid/content/Context;Ljava/util/List;)Z */
    public static int updateShortcuts(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = api.androidx.core.content.pm.ShortcutManagerCompat.removeShortcutsExcludedFromSurface(arg2, i0);
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 > i3) { block = 2; continue; }
                case 1:
                    api.androidx.core.content.pm.ShortcutManagerCompat.convertUriIconsToBitmapIcons(arg1, o1);
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.util.List) o1).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.content.pm.ShortcutInfoCompat.class);
                    o4 = ((api.androidx.core.content.pm.ShortcutInfoCompat) o4).toShortcutInfo();
                    ((api.java.util.ArrayList) o2).add(o4);
                    block = 3; continue;
                case 5:
                    o3 = api.android.content.pm.ShortcutManager.class;
                    o3 = ((api.android.content.Context) arg1).getSystemService$2(o3);
                    o3 = bridge.Runtime.cast(o3, api.android.content.pm.ShortcutManager.class);
                    i2 = ((api.android.content.pm.ShortcutManager) o3).updateShortcuts(o2);
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 7:
                    o2 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(arg1);
                    ((api.androidx.core.content.pm.ShortcutInfoCompatSaver) o2).addShortcuts(o1);
                    arg1 = api.androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoListeners(arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.content.pm.ShortcutInfoChangeListener.class);
                    ((api.androidx.core.content.pm.ShortcutInfoChangeListener) o1).onShortcutUpdated(arg2);
                    block = 8; continue;
                case 10:
                    return i0;
            }
        }
    }
}
