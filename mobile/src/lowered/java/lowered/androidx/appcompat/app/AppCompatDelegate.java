package lowered.androidx.appcompat.app;

/** AppCompatDelegate.java (androidx.appcompat.app.AppCompatDelegate) */
public abstract class AppCompatDelegate {
    public static final String APP_LOCALES_META_DATA_HOLDER_SERVICE_NAME = "androidx.appcompat.app.AppLocalesMetadataHolderService";
    public static final boolean DEBUG = false;
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;
    public static final int FEATURE_SUPPORT_ACTION_BAR = 108;
    public static final int FEATURE_SUPPORT_ACTION_BAR_OVERLAY = 109;
    public static final int MODE_NIGHT_AUTO = 0;
    public static final int MODE_NIGHT_AUTO_BATTERY = 3;
    public static final int MODE_NIGHT_AUTO_TIME = 0;
    public static final int MODE_NIGHT_FOLLOW_SYSTEM = -1;
    public static final int MODE_NIGHT_NO = 1;
    public static final int MODE_NIGHT_UNSPECIFIED = -100;
    public static final int MODE_NIGHT_YES = 2;
    public static final String TAG = "AppCompatDelegate";
    /** Landroidx/collection/ArraySet; */
    public static Object sActivityDelegates;
    /** Ljava/lang/Object; */
    public static Object sActivityDelegatesLock;
    /** Ljava/lang/Object; */
    public static Object sAppLocalesStorageSyncLock;
    public static int sDefaultNightMode;
    /** Ljava/lang/Boolean; */
    public static Object sIsAutoStoreLocalesOptedIn;
    public static boolean sIsFrameworkSyncChecked;
    /** Landroidx/core/os/LocaleListCompat; */
    public static Object sRequestedAppLocales;
    /** Landroidx/appcompat/app/AppCompatDelegate$SerialExecutor; */
    public static Object sSerialExecutorForLocalesStorage;
    /** Landroidx/core/os/LocaleListCompat; */
    public static Object sStoredAppLocales;

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public abstract void addContentView(Object arg1, Object arg2);

    /** applyDayNight()Z */
    public abstract boolean applyDayNight();

    /** createView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View; */
    public abstract Object createView(Object arg1, String arg2, Object arg3, Object arg4);

    /** findViewById(I)Landroid/view/View; */
    public abstract Object findViewById(int arg1);

    /** getDrawerToggleDelegate()Landroidx/appcompat/app/ActionBarDrawerToggle$Delegate; */
    public abstract Object getDrawerToggleDelegate();

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public abstract Object getMenuInflater();

    /** getSupportActionBar()Landroidx/appcompat/app/ActionBar; */
    public abstract Object getSupportActionBar();

    /** hasWindowFeature(I)Z */
    public abstract boolean hasWindowFeature(int arg1);

    /** installViewFactory()V */
    public abstract void installViewFactory();

    /** invalidateOptionsMenu()V */
    public abstract void invalidateOptionsMenu();

    /** isHandleNativeActionModesEnabled()Z */
    public abstract boolean isHandleNativeActionModesEnabled();

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public abstract void onConfigurationChanged(Object arg1);

    /** onCreate(Landroid/os/Bundle;)V */
    public abstract void onCreate(Object arg1);

    /** onDestroy()V */
    public abstract void onDestroy();

    /** onPostCreate(Landroid/os/Bundle;)V */
    public abstract void onPostCreate(Object arg1);

    /** onPostResume()V */
    public abstract void onPostResume();

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public abstract void onSaveInstanceState(Object arg1);

    /** onStart()V */
    public abstract void onStart();

    /** onStop()V */
    public abstract void onStop();

    /** requestWindowFeature(I)Z */
    public abstract boolean requestWindowFeature(int arg1);

    /** setContentView(I)V */
    public abstract void setContentView(int arg1);

    /** setContentView(Landroid/view/View;)V */
    public abstract void setContentView$(Object arg1);

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public abstract void setContentView$$(Object arg1, Object arg2);

    /** setHandleNativeActionModesEnabled(Z)V */
    public abstract void setHandleNativeActionModesEnabled(boolean arg1);

    /** setLocalNightMode(I)V */
    public abstract void setLocalNightMode(int arg1);

    /** setSupportActionBar(Landroidx/appcompat/widget/Toolbar;)V */
    public abstract void setSupportActionBar(Object arg1);

    /** setTitle(Ljava/lang/CharSequence;)V */
    public abstract void setTitle(Object arg1);

    /** startSupportActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public abstract Object startSupportActionMode(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor.$allocate();
        o1 = api.androidx.appcompat.app.AppCompatDelegate$ThreadPerTaskExecutor.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegate$ThreadPerTaskExecutor) o1).$init();
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) o0).$init(o1);
        api.androidx.appcompat.app.AppCompatDelegate.sSerialExecutorForLocalesStorage = o0;
        i0 = -100;
        api.androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode = i0;
        i0 = 0;
        o0 = null;
        api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales = o0;
        api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales = o0;
        api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn = o0;
        i0 = 0;
        o0 = null;
        api.androidx.appcompat.app.AppCompatDelegate.sIsFrameworkSyncChecked = i0;
        o0 = api.androidx.collection.ArraySet.$allocate();
        ((api.androidx.collection.ArraySet) o0).$init();
        api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.appcompat.app.AppCompatDelegate.sAppLocalesStorageSyncLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)V */
    public static void a(Object arg1) throws Throwable {
        api.androidx.appcompat.app.AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1(arg1);
        return;
    }

    /** addActiveDelegate(Landroidx/appcompat/app/AppCompatDelegate;)V */
    public static void addActiveDelegate(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.appcompat.app.AppCompatDelegate.removeDelegateFromActives(arg1);
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) o2).$init(arg1);
                        ((api.androidx.collection.ArraySet) o1).add(o2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** applyDayNightToActiveDelegates()V */
    public static void applyDayNightToActiveDelegates() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates;
                        o1 = ((api.androidx.collection.ArraySet) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.app.AppCompatDelegate.class);
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.androidx.appcompat.app.AppCompatDelegate) o2).applyDayNight();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** applyLocalesToActiveDelegates()V */
    public static void applyLocalesToActiveDelegates() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates;
                    o0 = ((api.androidx.collection.ArraySet) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.app.AppCompatDelegate.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.androidx.appcompat.app.AppCompatDelegate) o1).applyAppLocales();
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** b(Landroid/content/Context;)V */
    public static void b(Object arg1) throws Throwable {
        api.androidx.appcompat.app.AppCompatDelegate.lambda$asyncExecuteSyncRequestedAndStoredLocales$0(arg1);
        return;
    }

    /** create(Landroid/app/Activity;Landroidx/appcompat/app/AppCompatCallback;)Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).$init(arg1, arg2);
        return o0;
    }

    /** create(Landroid/app/Dialog;Landroidx/appcompat/app/AppCompatCallback;)Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object create$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).$init$2(arg1, arg2);
        return o0;
    }

    /** create(Landroid/content/Context;Landroid/app/Activity;Landroidx/appcompat/app/AppCompatCallback;)Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object create$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** create(Landroid/content/Context;Landroid/view/Window;Landroidx/appcompat/app/AppCompatCallback;)Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object create$4(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegateImpl.$allocate();
        ((api.androidx.appcompat.app.AppCompatDelegateImpl) o0).$init$2(arg1, arg2, arg3);
        return o0;
    }

    /** getApplicationLocales()Landroidx/core/os/LocaleListCompat; */
    public static Object getApplicationLocales() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.getLocaleManagerForApplication();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate$Api33Impl.localeManagerGetApplicationLocales(o0);
                    o0 = api.androidx.core.os.LocaleListCompat.wrap(o0);
                    return o0;
                case 3:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = api.androidx.core.os.LocaleListCompat.getEmptyLocaleList();
                    return o0;
            }
        }
    }

    /** getDefaultNightMode()I */
    public static int getDefaultNightMode() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode;
        return i0;
    }

    /** getLocaleManagerForApplication()Ljava/lang/Object; */
    public static Object getLocaleManagerForApplication() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates;
                    o0 = ((api.androidx.collection.ArraySet) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.app.AppCompatDelegate.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.app.AppCompatDelegate) o1).getContextForDelegate();
                    if (o1 == null) { block = 1; continue; }
                case 4:
                    o0 = "locale";
                    o0 = ((api.android.content.Context) o1).getSystemService(o0);
                    return o0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getRequestedAppLocales()Landroidx/core/os/LocaleListCompat; */
    public static Object getRequestedAppLocales() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales;
        return o0;
    }

    /** getStoredAppLocales()Landroidx/core/os/LocaleListCompat; */
    public static Object getStoredAppLocales() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales;
        return o0;
    }

    /** isAutoStorageOptedIn(Landroid/content/Context;)Z */
    public static int isAutoStorageOptedIn(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    try {
                        arg1 = api.androidx.appcompat.app.AppLocalesMetadataHolderService.getServiceInfo(arg1);
                        arg1 = ((api.android.content.pm.ServiceInfo) arg1).metaData;
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = "autoStoreLocales";
                        iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                        arg1 = api.java.lang.Boolean.valueOf(iA0);
                        api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn = arg1;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = "AppCompatDelegate";
                    o0 = "Checking for metadata for AppLocalesMetadataHolderService : Service not found";
                    api.android.util.Log.d(arg1, o0);
                    arg1 = api.java.lang.Boolean.FALSE;
                    api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn = arg1;
                case 5:
                    arg1 = api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn;
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA0;
            }
        }
    }

    /** isCompatVectorFromResourcesEnabled()Z */
    public static int isCompatVectorFromResourcesEnabled() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled();
        return i0;
    }

    /** lambda$asyncExecuteSyncRequestedAndStoredLocales$0(Landroid/content/Context;)V */
    public static void lambda$asyncExecuteSyncRequestedAndStoredLocales$0(Object arg1) throws Throwable {
        api.androidx.appcompat.app.AppCompatDelegate.syncRequestedAndStoredLocales(arg1);
        return;
    }

    /** lambda$syncRequestedAndStoredLocales$1(Landroid/content/Context;)V */
    public static void lambda$syncRequestedAndStoredLocales$1(Object arg1) throws Throwable {
        int iA0 = 0;
        api.androidx.appcompat.app.AppCompatDelegate.syncLocalesToFramework(arg1);
        iA0 = 1;
        api.androidx.appcompat.app.AppCompatDelegate.sIsFrameworkSyncChecked = iA0;
        return;
    }

    /** removeActivityDelegate(Landroidx/appcompat/app/AppCompatDelegate;)V */
    public static void removeActivityDelegate(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.appcompat.app.AppCompatDelegate.removeDelegateFromActives(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** removeDelegateFromActives(Landroidx/appcompat/app/AppCompatDelegate;)V */
    public static void removeDelegateFromActives(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegates;
                        o1 = ((api.androidx.collection.ArraySet) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.app.AppCompatDelegate.class);
                        if (o2 == arg1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        if (o2 != null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Iterator) o1).remove();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** resetStaticRequestedAndStoredLocales()V */
    public static void resetStaticRequestedAndStoredLocales() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales = o0;
        api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales = o0;
        return;
    }

    /** setApplicationLocales(Landroidx/core/os/LocaleListCompat;)V */
    public static void setApplicationLocales(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.java.util.Objects.requireNonNull(arg1);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.getLocaleManagerForApplication();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    arg1 = ((api.androidx.core.os.LocaleListCompat) arg1).toLanguageTags();
                    arg1 = api.androidx.appcompat.app.AppCompatDelegate$Api24Impl.localeListForLanguageTags(arg1);
                    api.androidx.appcompat.app.AppCompatDelegate$Api33Impl.localeManagerSetApplicationLocales(o0, arg1);
                    block = 8; continue;
                case 3:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales;
                    i0 = ((api.androidx.core.os.LocaleListCompat) arg1).$equals(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sActivityDelegatesLock;
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales = arg1;
                        api.androidx.appcompat.app.AppCompatDelegate.applyLocalesToActiveDelegates();
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    return;
            }
        }
    }

    /** setCompatVectorFromResourcesEnabled(Z)V */
    public static void setCompatVectorFromResourcesEnabled(int arg1) throws Throwable {
        api.androidx.appcompat.widget.VectorEnabledTintResources.setCompatVectorFromResourcesEnabled(arg1);
        return;
    }

    /** setDefaultNightMode(I)V */
    public static void setDefaultNightMode(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    if (arg1 == 0) { block = 6; continue; }
                case 2:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 4:
                    i0 = 3;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    oA0 = "AppCompatDelegate";
                    o0 = "setDefaultNightMode() called with an unknown mode";
                    api.android.util.Log.d(oA0, o0);
                    block = 8; continue;
                case 6:
                    i0 = api.androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode;
                    if (i0 == arg1) { block = 8; continue; }
                case 7:
                    api.androidx.appcompat.app.AppCompatDelegate.sDefaultNightMode = arg1;
                    api.androidx.appcompat.app.AppCompatDelegate.applyDayNightToActiveDelegates();
                case 8:
                    return;
            }
        }
    }

    /** setIsAutoStoreLocalesOptedIn(Z)V */
    public static void setIsAutoStoreLocalesOptedIn(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.java.lang.Boolean.valueOf(arg1);
        api.androidx.appcompat.app.AppCompatDelegate.sIsAutoStoreLocalesOptedIn = oA0;
        return;
    }

    /** syncLocalesToFramework(Landroid/content/Context;)V */
    public static void syncLocalesToFramework(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 6; continue; }
                case 1:
                    o0 = api.android.content.ComponentName.$allocate();
                    o1 = "androidx.appcompat.app.AppLocalesMetadataHolderService";
                    ((api.android.content.ComponentName) o0).$init$2(arg1, o1);
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = ((api.android.content.pm.PackageManager) o1).getComponentEnabledSetting(o0);
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 2:
                    o1 = api.androidx.appcompat.app.AppCompatDelegate.getApplicationLocales();
                    i1 = ((api.androidx.core.os.LocaleListCompat) o1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = api.androidx.core.app.AppLocalesStorageHelper.readLocales(arg1);
                    o3 = "locale";
                    o3 = ((api.android.content.Context) arg1).getSystemService(o3);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.appcompat.app.AppCompatDelegate$Api24Impl.localeListForLanguageTags(o1);
                    api.androidx.appcompat.app.AppCompatDelegate$Api33Impl.localeManagerSetApplicationLocales(o3, o1);
                case 5:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    ((api.android.content.pm.PackageManager) arg1).setComponentEnabledSetting(o0, i2, i2);
                case 6:
                    return;
            }
        }
    }

    /** syncRequestedAndStoredLocales(Landroid/content/Context;)V */
    public static void syncRequestedAndStoredLocales(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.app.AppCompatDelegate.isAutoStorageOptedIn(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 5; continue; }
                case 3:
                    i0 = api.androidx.appcompat.app.AppCompatDelegate.sIsFrameworkSyncChecked;
                    if (i0 != 0) { block = 16; continue; }
                case 4:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sSerialExecutorForLocalesStorage;
                    o1 = api.androidx.appcompat.app.a.$allocate();
                    ((api.androidx.appcompat.app.a) o1).$init(arg1);
                    ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) o0).execute(o1);
                    block = 16; continue;
                case 5:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.sAppLocalesStorageSyncLock;
                    bridge.Runtime.lock(o0);
                case 6:
                    try {
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales;
                        if (o1 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales;
                        if (o1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg1 = api.androidx.core.app.AppLocalesStorageHelper.readLocales(arg1);
                        arg1 = api.androidx.core.os.LocaleListCompat.forLanguageTags(arg1);
                        api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales = arg1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        arg1 = api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales;
                        iA0 = ((api.androidx.core.os.LocaleListCompat) arg1).isEmpty();
                        if (iA0 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        arg1 = api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales;
                        api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales = arg1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        o2 = api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales;
                        i1 = ((api.androidx.core.os.LocaleListCompat) o1).$equals(o2);
                        if (i1 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o1 = api.androidx.appcompat.app.AppCompatDelegate.sRequestedAppLocales;
                        api.androidx.appcompat.app.AppCompatDelegate.sStoredAppLocales = o1;
                        o1 = ((api.androidx.core.os.LocaleListCompat) o1).toLanguageTags();
                        api.androidx.core.app.AppLocalesStorageHelper.persistLocales(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    throw (Throwable) arg1;
            }
        }
    }

    /** applyAppLocales()Z */
    public static int applyAppLocales(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** asyncExecuteSyncRequestedAndStoredLocales(Landroid/content/Context;)V */
    public static void asyncExecuteSyncRequestedAndStoredLocales(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.appcompat.app.AppCompatDelegate.sSerialExecutorForLocalesStorage;
        o1 = api.androidx.appcompat.app.b.$allocate();
        ((api.androidx.appcompat.app.b) o1).$init(arg1);
        ((api.androidx.appcompat.app.AppCompatDelegate$SerialExecutor) o0).execute(o1);
        return;
    }

    /** attachBaseContext(Landroid/content/Context;)V */
    public static void attachBaseContext(Object self, Object arg1) throws Throwable {
        return;
    }

    /** attachBaseContext2(Landroid/content/Context;)Landroid/content/Context; */
    public static Object attachBaseContext2(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatDelegate) self).attachBaseContext(arg1);
        return arg1;
    }

    /** getContextForDelegate()Landroid/content/Context; */
    public static Object getContextForDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getLocalNightMode()I */
    public static int getLocalNightMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = -100;
        return i0;
    }

    /** setOnBackInvokedDispatcher(Landroid/window/OnBackInvokedDispatcher;)V */
    public static void setOnBackInvokedDispatcher(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setTheme(I)V */
    public static void setTheme(Object self, int arg1) throws Throwable {
        return;
    }
}
