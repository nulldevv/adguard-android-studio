package lowered.androidx.appcompat.app;

/** ActionBarDrawerToggle.java (androidx.appcompat.app.ActionBarDrawerToggle) */
public final class ActionBarDrawerToggle {
    /** Landroidx/appcompat/app/ActionBarDrawerToggle$Delegate; */
    public Object mActivityImpl;
    public int mCloseDrawerContentDescRes;
    public boolean mDrawerIndicatorEnabled;
    /** Landroidx/drawerlayout/widget/DrawerLayout; */
    public Object mDrawerLayout;
    public boolean mDrawerSlideAnimationEnabled;
    public boolean mHasCustomUpIndicator;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mHomeAsUpIndicator;
    public int mOpenDrawerContentDescRes;
    /** Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable; */
    public Object mSlider;
    /** Landroid/view/View$OnClickListener; */
    public Object mToolbarNavigationClickListener;
    public boolean mWarnedForDisplayHomeAsUp;

    /** <init>(Landroid/app/Activity;Landroidx/appcompat/widget/Toolbar;Landroidx/drawerlayout/widget/DrawerLayout;Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerSlideAnimationEnabled = i0;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mWarnedForDisplayHomeAsUp = i0;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.appcompat.app.ActionBarDrawerToggle$ToolbarCompatDelegate.$allocate();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle$ToolbarCompatDelegate) arg1).$init(arg2);
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl = arg1;
                    arg1 = api.androidx.appcompat.app.ActionBarDrawerToggle$1.$allocate();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle$1) arg1).$init(self);
                    ((api.androidx.appcompat.widget.Toolbar) arg2).setNavigationOnClickListener(arg1);
                    block = 5; continue;
                case 2:
                    iA2 = (arg1 instanceof api.androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider ? 1 : 0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider.class);
                    arg1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider) arg1).getDrawerToggleDelegate();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl = arg1;
                    block = 5; continue;
                case 4:
                    arg2 = api.androidx.appcompat.app.ActionBarDrawerToggle$FrameworkActionBarDelegate.$allocate();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle$FrameworkActionBarDelegate) arg2).$init(arg1);
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl = arg2;
                case 5:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout = arg3;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mOpenDrawerContentDescRes = arg5;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mCloseDrawerContentDescRes = arg6;
                    if (arg4 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.$allocate();
                    arg2 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl;
                    arg2 = ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) arg2).getActionBarThemedContext();
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) arg1).$init(arg2);
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider = arg1;
                    block = 8; continue;
                case 7:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider = arg4;
                case 8:
                    arg1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).getThemeUpIndicator();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroid/app/Activity;Landroidx/drawerlayout/widget/DrawerLayout;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        i5 = arg3;
        i6 = arg4;
        ((api.androidx.appcompat.app.ActionBarDrawerToggle) o0).$init(o1, o2, o3, o4, i5, i6);
        return;
    }

    /** <init>(Landroid/app/Activity;Landroidx/drawerlayout/widget/DrawerLayout;Landroidx/appcompat/widget/Toolbar;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg3;
        o3 = arg2;
        i5 = arg4;
        i6 = arg5;
        ((api.androidx.appcompat.app.ActionBarDrawerToggle) o0).$init(o1, o2, o3, o4, i5, i6);
        return;
    }

    /** setPosition(F)V */
    public static void setPosition(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
                    i1 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).setVerticalMirror(i1);
                    block = 4; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).setVerticalMirror(i1);
                case 4:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).setProgress(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** getDrawerArrowDrawable()Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable; */
    public static Object getDrawerArrowDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
        return o0;
    }

    /** getThemeUpIndicator()Landroid/graphics/drawable/Drawable; */
    public static Object getThemeUpIndicator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl;
        o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).getThemeUpIndicator();
        return o0;
    }

    /** getToolbarNavigationClickListener()Landroid/view/View$OnClickListener; */
    public static Object getToolbarNavigationClickListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mToolbarNavigationClickListener;
        return o0;
    }

    /** isDrawerIndicatorEnabled()Z */
    public static int isDrawerIndicatorEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
        return i0;
    }

    /** isDrawerSlideAnimationEnabled()Z */
    public static int isDrawerSlideAnimationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerSlideAnimationEnabled;
        return i0;
    }

    /** onConfigurationChanged(Landroid/content/res/Configuration;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHasCustomUpIndicator;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).getThemeUpIndicator();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator = arg1;
                case 2:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).syncState();
                    return;
            }
        }
    }

    /** onDrawerClosed(Landroid/view/View;)V */
    public static void onDrawerClosed(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(iA1));
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mOpenDrawerContentDescRes;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarDescription(iA1);
                case 2:
                    return;
            }
        }
    }

    /** onDrawerOpened(Landroid/view/View;)V */
    public static void onDrawerOpened(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0x3f800000;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(iA1));
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mCloseDrawerContentDescRes;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarDescription(iA1);
                case 2:
                    return;
            }
        }
    }

    /** onDrawerSlide(Landroid/view/View;F)V */
    public static void onDrawerSlide(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerSlideAnimationEnabled;
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0x3f800000;
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2)));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2)));
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(iA1));
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(i0));
                case 3:
                    return;
            }
        }
    }

    /** onDrawerStateChanged(I)V */
    public static void onDrawerStateChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onOptionsItemSelected(Landroid/view/MenuItem;)Z */
    public static int onOptionsItemSelected(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.view.MenuItem) arg1).getItemId();
                    i0 = 0x102002c;
                    if (iA1 != i0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).toggle();
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setActionBarDescription(I)V */
    public static void setActionBarDescription(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl;
        ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).setActionBarDescription(arg1);
        return;
    }

    /** setActionBarUpIndicator(Landroid/graphics/drawable/Drawable;I)V */
    public static void setActionBarUpIndicator(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mWarnedForDisplayHomeAsUp;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl;
                    i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).isNavigationVisible();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "ActionBarDrawerToggle";
                    o1 = "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    i0 = 1;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mWarnedForDisplayHomeAsUp = i0;
                case 3:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mActivityImpl;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).setActionBarUpIndicator(arg1, arg2);
                    return;
            }
        }
    }

    /** setDrawerArrowDrawable(Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;)V */
    public static void setDrawerArrowDrawable(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider = arg1;
        ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).syncState();
        return;
    }

    /** setDrawerIndicatorEnabled(Z)V */
    public static void setDrawerIndicatorEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    if (arg1 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
                    o1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    i2 = 0x800003;
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) o1).isDrawerOpen(i2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mCloseDrawerContentDescRes;
                    block = 5; continue;
                case 4:
                    i1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mOpenDrawerContentDescRes;
                case 5:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarUpIndicator(o0, i1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarUpIndicator(o0, i1);
                case 7:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled = arg1;
                case 8:
                    return;
            }
        }
    }

    /** setDrawerSlideAnimationEnabled(Z)V */
    public static void setDrawerSlideAnimationEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerSlideAnimationEnabled = arg1;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(arg1));
                case 2:
                    return;
            }
        }
    }

    /** setHomeAsUpIndicator(I)V */
    public static void setHomeAsUpIndicator(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    o0 = ((api.android.view.View) o0).getResources();
                    oA1 = ((api.android.content.res.Resources) o0).getDrawable(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setHomeAsUpIndicator(oA1);
                    return;
            }
        }
    }

    /** setHomeAsUpIndicator(Landroid/graphics/drawable/Drawable;)V */
    public static void setHomeAsUpIndicator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).getThemeUpIndicator();
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator = arg1;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHasCustomUpIndicator = i0;
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHasCustomUpIndicator = iA1;
                case 3:
                    iA1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mHomeAsUpIndicator;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarUpIndicator(arg1, i0);
                case 5:
                    return;
            }
        }
    }

    /** setToolbarNavigationClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setToolbarNavigationClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mToolbarNavigationClickListener = arg1;
        return;
    }

    /** syncState()V */
    public static void syncState(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    i1 = 0x800003;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isDrawerOpen(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setPosition(Float.intBitsToFloat(i0));
                case 3:
                    i0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerIndicatorEnabled;
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mSlider;
                    o2 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) o2).isDrawerOpen(i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mCloseDrawerContentDescRes;
                    block = 7; continue;
                case 6:
                    i1 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mOpenDrawerContentDescRes;
                case 7:
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).setActionBarUpIndicator(o0, i1);
                case 8:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    i1 = 0x800003;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerLockMode(i1);
                    o2 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    i2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o2).isDrawerVisible(i1);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).closeDrawer(i1);
                    block = 5; continue;
                case 3:
                    i2 = 1;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle) self).mDrawerLayout;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).openDrawer(i1);
                case 5:
                    return;
            }
        }
    }
}
