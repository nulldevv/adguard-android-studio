package lowered.androidx.appcompat.view;

/** ContextThemeWrapper.java (androidx.appcompat.view.ContextThemeWrapper) */
public final class ContextThemeWrapper {
    /** Landroid/content/res/Configuration; */
    public static Object sEmptyConfig;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    /** Landroid/content/res/Configuration; */
    public Object mOverrideConfiguration;
    /** Landroid/content/res/Resources; */
    public Object mResources;
    /** Landroid/content/res/Resources$Theme; */
    public Object mTheme;
    public int mThemeResource;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.content.ContextWrapper) self).$init(o0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.android.content.ContextWrapper) self).$init(arg1);
        ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource = arg2;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/res/Resources$Theme;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.content.ContextWrapper) self).$init(arg1);
        ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme = arg2;
        return;
    }

    /** getResourcesInternal()Landroid/content/res/Resources; */
    public static Object getResourcesInternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mResources;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mOverrideConfiguration;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = api.androidx.appcompat.view.ContextThemeWrapper.isEmptyConfiguration(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mOverrideConfiguration;
                    o0 = ((api.android.content.Context) self).createConfigurationContext(o0);
                    o0 = ((api.android.content.Context) o0).getResources();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mResources = o0;
                    block = 6; continue;
                case 5:
                    o0 = ((api.android.content.ContextWrapper) self).$parent$getResources();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mResources = o0;
                case 6:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mResources;
                    return o0;
            }
        }
    }

    /** initializeTheme()V */
    public static void initializeTheme(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).getResources();
                    o1 = ((api.android.content.res.Resources) o1).newTheme();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme = o1;
                    o1 = ((api.android.content.ContextWrapper) self).getBaseContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme;
                    ((api.android.content.res.Resources$Theme) o2).setTo(o1);
                case 6:
                    o1 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme;
                    i2 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).onApplyThemeResource(o1, i2, i0);
                    return;
            }
        }
    }

    /** isEmptyConfiguration(Landroid/content/res/Configuration;)Z */
    public static int isEmptyConfiguration(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    o0 = api.androidx.appcompat.view.ContextThemeWrapper.sEmptyConfig;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.android.content.res.Configuration) o0).fontScale = Float.intBitsToFloat(i1);
                    api.androidx.appcompat.view.ContextThemeWrapper.sEmptyConfig = o0;
                case 4:
                    o0 = api.androidx.appcompat.view.ContextThemeWrapper.sEmptyConfig;
                    iA0 = ((api.android.content.res.Configuration) arg1).$equals(o0);
                    return iA0;
            }
        }
    }

    /** applyOverrideConfiguration(Landroid/content/res/Configuration;)V */
    public static void applyOverrideConfiguration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mResources;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mOverrideConfiguration;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.android.content.res.Configuration.$allocate();
                    ((api.android.content.res.Configuration) o0).$init(arg1);
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mOverrideConfiguration = o0;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Override configuration has already been set";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "getResources() or getAssets() has already been called";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** attachBaseContext(Landroid/content/Context;)V */
    public static void attachBaseContext(Object self, Object arg1) throws Throwable {
        ((api.android.content.ContextWrapper) self).$parent$attachBaseContext(arg1);
        return;
    }

    /** getAssets()Landroid/content/res/AssetManager; */
    public static Object getAssets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).getResources();
        o0 = ((api.android.content.res.Resources) o0).getAssets();
        return o0;
    }

    /** getResources()Landroid/content/res/Resources; */
    public static Object getResources(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).getResourcesInternal();
        return o0;
    }

    /** getSystemService(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getSystemService(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "layout_inflater";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mInflater;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.content.ContextWrapper) self).getBaseContext();
                    arg1 = api.android.view.LayoutInflater.from(arg1);
                    arg1 = ((api.android.view.LayoutInflater) arg1).cloneInContext(self);
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mInflater = arg1;
                case 3:
                    arg1 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mInflater;
                    return arg1;
                case 4:
                    o0 = ((api.android.content.ContextWrapper) self).getBaseContext();
                    arg1 = ((api.android.content.Context) o0).getSystemService(arg1);
                    return arg1;
            }
        }
    }

    /** getTheme()Landroid/content/res/Resources$Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = api.androidx.appcompat.R$style.Theme_AppCompat_Light;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource = i0;
                case 4:
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).initializeTheme();
                    o0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mTheme;
                    return o0;
            }
        }
    }

    /** getThemeResId()I */
    public static int getThemeResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource;
        return i0;
    }

    /** onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V */
    public static void onApplyThemeResource(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg3 = 1;
        ((api.android.content.res.Resources$Theme) arg1).applyStyle(arg2, arg3);
        return;
    }

    /** setTheme(I)V */
    public static void setTheme(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).mThemeResource = arg1;
                    ((api.androidx.appcompat.view.ContextThemeWrapper) self).initializeTheme();
                case 2:
                    return;
            }
        }
    }
}
