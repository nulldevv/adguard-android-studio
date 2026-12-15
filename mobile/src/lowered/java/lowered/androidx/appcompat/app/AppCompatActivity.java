package lowered.androidx.appcompat.app;

/** AppCompatActivity.java (androidx.appcompat.app.AppCompatActivity) */
public final class AppCompatActivity {
    public static final String DELEGATE_TAG = "androidx:appcompat";
    /** Landroidx/appcompat/app/AppCompatDelegate; */
    public Object mDelegate;
    /** Landroid/content/res/Resources; */
    public Object mResources;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity) self).$init();
        ((api.androidx.appcompat.app.AppCompatActivity) self).initDelegate();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentActivity) self).$init(arg1);
        ((api.androidx.appcompat.app.AppCompatActivity) self).initDelegate();
        return;
    }

    /** initDelegate()V */
    public static void initDelegate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.androidx.activity.ComponentActivity) self).getSavedStateRegistry();
        o1 = api.androidx.appcompat.app.AppCompatActivity$1.$allocate();
        ((api.androidx.appcompat.app.AppCompatActivity$1) o1).$init(self);
        o2 = "androidx:appcompat";
        ((api.androidx.savedstate.SavedStateRegistry) o0).registerSavedStateProvider(o2, o1);
        o0 = api.androidx.appcompat.app.AppCompatActivity$2.$allocate();
        ((api.androidx.appcompat.app.AppCompatActivity$2) o0).$init(self);
        ((api.androidx.activity.ComponentActivity) self).addOnContextAvailableListener(o0);
        return;
    }

    /** performMenuItemShortcut(Landroid/view/KeyEvent;)Z */
    public static int performMenuItemShortcut(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void addContentView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).addContentView(arg1, arg2);
        return;
    }

    /** attachBaseContext(Landroid/content/Context;)V */
    public static void attachBaseContext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).attachBaseContext2(arg1);
        ((api.android.content.ContextWrapper) self).$parent$attachBaseContext(arg1);
        return;
    }

    /** closeOptionsMenu()V */
    public static void closeOptionsMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    o1 = ((api.android.app.Activity) self).getWindow();
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.view.Window) o1).hasFeature(i2);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.app.ActionBar) o0).closeOptionsMenu();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) self).$parent$closeOptionsMenu();
                case 4:
                    return;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    i2 = 82;
                    if (i0 != i2) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.app.ActionBar) o1).onMenuKeyEvent(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = ((api.androidx.core.app.ComponentActivity) self).dispatchKeyEvent(arg1);
                    return iA1;
            }
        }
    }

    /** findViewById(I)Landroid/view/View; */
    public static Object findViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        oA1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).findViewById(arg1);
        return oA1;
    }

    /** getDelegate()Landroidx/appcompat/app/AppCompatDelegate; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).mDelegate;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.app.AppCompatDelegate.create(self, self);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).mDelegate = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).mDelegate;
                    return o0;
            }
        }
    }

    /** getDrawerToggleDelegate()Landroidx/appcompat/app/ActionBarDrawerToggle$Delegate; */
    public static Object getDrawerToggleDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).getDrawerToggleDelegate();
        return o0;
    }

    /** getMenuInflater()Landroid/view/MenuInflater; */
    public static Object getMenuInflater(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).getMenuInflater();
        return o0;
    }

    /** getResources()Landroid/content/res/Resources; */
    public static Object getResources(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).mResources;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.VectorEnabledTintResources.$allocate();
                    o1 = ((api.android.content.ContextWrapper) self).$parent$getResources();
                    ((api.androidx.appcompat.widget.VectorEnabledTintResources) o0).$init(self, o1);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).mResources = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).mResources;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.content.ContextWrapper) self).$parent$getResources();
                case 5:
                    return o0;
            }
        }
    }

    /** getSupportActionBar()Landroidx/appcompat/app/ActionBar; */
    public static Object getSupportActionBar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        o0 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).getSupportActionBar();
        return o0;
    }

    /** getSupportParentActivityIntent()Landroid/content/Intent; */
    public static Object getSupportParentActivityIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.NavUtils.getParentActivityIntent(self);
        return o0;
    }

    /** invalidateOptionsMenu()V */
    public static void invalidateOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).invalidateOptionsMenu();
        return;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.ComponentActivity) self).$parent$onConfigurationChanged(arg1);
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
                    ((api.androidx.appcompat.app.AppCompatDelegate) o0).onConfigurationChanged(arg1);
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).mResources;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.ContextWrapper) self).$parent$getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    o0 = ((api.android.content.ContextWrapper) self).$parent$getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    o1 = ((api.androidx.appcompat.app.AppCompatActivity) self).mResources;
                    ((api.android.content.res.Resources) o1).updateConfiguration(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** onContentChanged()V */
    public static void onContentChanged(Object self) throws Throwable {
        ((api.androidx.appcompat.app.AppCompatActivity) self).onSupportContentChanged();
        return;
    }

    /** onCreateSupportNavigateUpTaskStack(Landroidx/core/app/TaskStackBuilder;)V */
    public static void onCreateSupportNavigateUpTaskStack(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.TaskStackBuilder) arg1).addParentStack(self);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).$parent$onDestroy();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onDestroy();
        return;
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AppCompatActivity) self).performMenuItemShortcut(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.android.app.Activity) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onLocalesChanged(Landroidx/core/os/LocaleListCompat;)V */
    public static void onLocalesChanged(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onMenuItemSelected(ILandroid/view/MenuItem;)Z */
    public static int onMenuItemSelected(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.FragmentActivity) self).$parent$onMenuItemSelected(arg1, arg2);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    oA1 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    iA2 = ((api.android.view.MenuItem) arg2).getItemId();
                    i0 = 0x102002c;
                    if (iA2 != i0) { block = 6; continue; }
                case 3:
                    if (oA1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.app.ActionBar) oA1).getDisplayOptions();
                    arg1 = arg1 & 4;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).onSupportNavigateUp();
                    return arg1;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onMenuOpened(ILandroid/view/Menu;)Z */
    public static int onMenuOpened(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.app.Activity) self).$parent$onMenuOpened(arg1, arg2);
        return arg1;
    }

    /** onNightModeChanged(I)V */
    public static void onNightModeChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onPanelClosed(ILandroid/view/Menu;)V */
    public static void onPanelClosed(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.ComponentActivity) self).$parent$onPanelClosed(arg1, arg2);
        return;
    }

    /** onPostCreate(Landroid/os/Bundle;)V */
    public static void onPostCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.app.Activity) self).$parent$onPostCreate(arg1);
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onPostCreate(arg1);
        return;
    }

    /** onPostResume()V */
    public static void onPostResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).$parent$onPostResume();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onPostResume();
        return;
    }

    /** onPrepareSupportNavigateUpTaskStack(Landroidx/core/app/TaskStackBuilder;)V */
    public static void onPrepareSupportNavigateUpTaskStack(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).$parent$onStart();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onStart();
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentActivity) self).$parent$onStop();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).onStop();
        return;
    }

    /** onSupportActionModeFinished(Landroidx/appcompat/view/ActionMode;)V */
    public static void onSupportActionModeFinished(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSupportActionModeStarted(Landroidx/appcompat/view/ActionMode;)V */
    public static void onSupportActionModeStarted(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSupportContentChanged()V */
    public static void onSupportContentChanged(Object self) throws Throwable {
        return;
    }

    /** onSupportNavigateUp()Z */
    public static int onSupportNavigateUp(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportParentActivityIntent();
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.app.AppCompatActivity) self).supportShouldUpRecreateTask(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o0 = api.androidx.core.app.TaskStackBuilder.create(self);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).onCreateSupportNavigateUpTaskStack(o0);
                    ((api.androidx.appcompat.app.AppCompatActivity) self).onPrepareSupportNavigateUpTaskStack(o0);
                    ((api.androidx.core.app.TaskStackBuilder) o0).startActivities();
                case 3:
                    try {
                        api.androidx.core.app.ActivityCompat.finishAffinity(self);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    ((api.android.app.Activity) self).finish();
                    block = 7; continue;
                case 6:
                    ((api.androidx.appcompat.app.AppCompatActivity) self).supportNavigateUpTo(o0);
                case 7:
                    i0 = 1;
                    return i0;
                case 8:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** onTitleChanged(Ljava/lang/CharSequence;I)V */
    public static void onTitleChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.android.app.Activity) self).$parent$onTitleChanged(arg1, arg2);
        oA2 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) oA2).setTitle(arg1);
        return;
    }

    /** onWindowStartingSupportActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object onWindowStartingSupportActionMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** openOptionsMenu()V */
    public static void openOptionsMenu(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getSupportActionBar();
                    o1 = ((api.android.app.Activity) self).getWindow();
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.view.Window) o1).hasFeature(i2);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.app.ActionBar) o0).openOptionsMenu();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.app.Activity) self).$parent$openOptionsMenu();
                case 4:
                    return;
            }
        }
    }

    /** setContentView(I)V */
    public static void setContentView(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;)V */
    public static void setContentView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1);
        return;
    }

    /** setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V */
    public static void setContentView$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.activity.ComponentActivity) self).initializeViewTreeOwners();
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setContentView(arg1, arg2);
        return;
    }

    /** setSupportActionBar(Landroidx/appcompat/widget/Toolbar;)V */
    public static void setSupportActionBar(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setSupportActionBar(arg1);
        return;
    }

    /** setSupportProgress(I)V */
    public static void setSupportProgress(Object self, int arg1) throws Throwable {
        return;
    }

    /** setSupportProgressBarIndeterminate(Z)V */
    public static void setSupportProgressBarIndeterminate(Object self, int arg1) throws Throwable {
        return;
    }

    /** setSupportProgressBarIndeterminateVisibility(Z)V */
    public static void setSupportProgressBarIndeterminateVisibility(Object self, int arg1) throws Throwable {
        return;
    }

    /** setSupportProgressBarVisibility(Z)V */
    public static void setSupportProgressBarVisibility(Object self, int arg1) throws Throwable {
        return;
    }

    /** setTheme(I)V */
    public static void setTheme(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.android.content.ContextWrapper) self).$parent$setTheme(arg1);
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).setTheme(arg1);
        return;
    }

    /** startSupportActionMode(Landroidx/appcompat/view/ActionMode$Callback;)Landroidx/appcompat/view/ActionMode; */
    public static Object startSupportActionMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).startSupportActionMode(arg1);
        return arg1;
    }

    /** supportInvalidateOptionsMenu()V */
    public static void supportInvalidateOptionsMenu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        ((api.androidx.appcompat.app.AppCompatDelegate) o0).invalidateOptionsMenu();
        return;
    }

    /** supportNavigateUpTo(Landroid/content/Intent;)V */
    public static void supportNavigateUpTo(Object self, Object arg1) throws Throwable {
        api.androidx.core.app.NavUtils.navigateUpTo(self, arg1);
        return;
    }

    /** supportRequestWindowFeature(I)Z */
    public static int supportRequestWindowFeature(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).getDelegate();
        arg1 = ((api.androidx.appcompat.app.AppCompatDelegate) o0).requestWindowFeature(arg1);
        return arg1;
    }

    /** supportShouldUpRecreateTask(Landroid/content/Intent;)Z */
    public static int supportShouldUpRecreateTask(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.core.app.NavUtils.shouldUpRecreateTask(self, arg1);
        return iA1;
    }
}
