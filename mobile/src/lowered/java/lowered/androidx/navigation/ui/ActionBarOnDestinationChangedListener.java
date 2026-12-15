package lowered.androidx.navigation.ui;

/** ActionBarOnDestinationChangedListener.kt (androidx.navigation.ui.ActionBarOnDestinationChangedListener) */
public final class ActionBarOnDestinationChangedListener {
    /** Landroidx/appcompat/app/AppCompatActivity; */
    public Object activity;

    /** <init>(Landroidx/appcompat/app/AppCompatActivity;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void initialize(Object self, Object arg1, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) arg1).getDrawerToggleDelegate();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).getActionBarThemedContext();
                    o1 = "checkNotNull(activity.dr\u2026 }.actionBarThemedContext";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).$init(o0, configuration);
                    ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity = arg1;
                    return;
                case 2:
                    configuration = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) configuration).$init();
                    o0 = "Activity ";
                    ((api.java.lang.StringBuilder) configuration).append(o0);
                    ((api.java.lang.StringBuilder) configuration).append$2(arg1);
                    arg1 = " does not have an DrawerToggleDelegate set";
                    ((api.java.lang.StringBuilder) configuration).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) configuration).$toString();
                    configuration = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) configuration).$init(arg1);
                    throw (Throwable) configuration;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;I)V */
    public static void setNavigationIcon(Object self, Object icon, int contentDescription) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o0).getSupportActionBar();
                    o1 = "Activity ";
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o2 = "checkNotNull(activity.su\u2026ortActionBar()\"\n        }";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    if (icon == null) { block = 3; continue; }
                case 2:
                    i2 = 1;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    ((api.androidx.appcompat.app.ActionBar) o0).setDisplayHomeAsUpEnabled(i2);
                    o0 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o0).getDrawerToggleDelegate();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "checkNotNull(activity.dr\u2026leDelegate set\"\n        }";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.androidx.appcompat.app.ActionBarDrawerToggle$Delegate) o0).setActionBarUpIndicator(icon, contentDescription);
                    return;
                case 6:
                    icon = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) icon).$init();
                    ((api.java.lang.StringBuilder) icon).append(o1);
                    oA2 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    ((api.java.lang.StringBuilder) icon).append$2(oA2);
                    oA2 = " does not have an DrawerToggleDelegate set";
                    ((api.java.lang.StringBuilder) icon).append(oA2);
                    icon = ((api.java.lang.StringBuilder) icon).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    icon = ((api.java.lang.Object) icon).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(icon);
                    throw (Throwable) oA2;
                case 7:
                    icon = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) icon).$init();
                    ((api.java.lang.StringBuilder) icon).append(o1);
                    oA2 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    ((api.java.lang.StringBuilder) icon).append$2(oA2);
                    oA2 = " does not have an ActionBar set via setSupportActionBar()";
                    ((api.java.lang.StringBuilder) icon).append(oA2);
                    icon = ((api.java.lang.StringBuilder) icon).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    icon = ((api.java.lang.Object) icon).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(icon);
                    throw (Throwable) oA2;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object title) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o0).getSupportActionBar();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "checkNotNull(activity.su\u2026ortActionBar()\"\n        }";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.androidx.appcompat.app.ActionBar) o0).setTitle(title);
                    return;
                case 2:
                    title = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) title).$init();
                    o0 = "Activity ";
                    ((api.java.lang.StringBuilder) title).append(o0);
                    o0 = ((api.androidx.navigation.ui.ActionBarOnDestinationChangedListener) self).activity;
                    ((api.java.lang.StringBuilder) title).append$2(o0);
                    o0 = " does not have an ActionBar set via setSupportActionBar()";
                    ((api.java.lang.StringBuilder) title).append(o0);
                    title = ((api.java.lang.StringBuilder) title).$toString();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    title = ((api.java.lang.Object) title).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(title);
                    throw (Throwable) o0;
            }
        }
    }
}
