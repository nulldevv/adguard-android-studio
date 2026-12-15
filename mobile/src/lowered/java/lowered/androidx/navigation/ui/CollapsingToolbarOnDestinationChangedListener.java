package lowered.androidx.navigation.ui;

/** CollapsingToolbarOnDestinationChangedListener.kt (androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) */
public final class CollapsingToolbarOnDestinationChangedListener {
    /** Ljava/lang/ref/WeakReference; */
    public Object mCollapsingToolbarLayoutWeakReference;
    /** Ljava/lang/ref/WeakReference; */
    public Object mToolbarWeakReference;

    /** <init>(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void initialize(Object self, Object arg1, Object toolbar, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "collapsingToolbarLayout";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.g(toolbar, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "collapsingToolbarLayout.context";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).$init(o0, configuration);
        configuration = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) configuration).$init(arg1);
        ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mCollapsingToolbarLayoutWeakReference = configuration;
        arg1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg1).$init(toolbar);
        ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mToolbarWeakReference = arg1;
        return;
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object controller, Object destination, Object arguments) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "controller";
                    api.kotlin.jvm.internal.Intrinsics.g(controller, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(destination, o0);
                    o0 = ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mCollapsingToolbarLayoutWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.CollapsingToolbarLayout.class);
                    o1 = ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mToolbarWeakReference;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.widget.Toolbar.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).onDestinationChanged(controller, destination, arguments);
                    return;
                case 4:
                    ((api.androidx.navigation.NavController) controller).removeOnDestinationChangedListener(self);
                    return;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;I)V */
    public static void setNavigationIcon(Object self, Object icon, int contentDescription) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mToolbarWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar.class);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    if (icon != null) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.Toolbar) o0).getNavigationIcon();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationIcon(icon);
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationContentDescription(contentDescription);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    api.androidx.transition.TransitionManager.beginDelayedTransition(o0);
                case 7:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mCollapsingToolbarLayoutWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.appbar.CollapsingToolbarLayout.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o0).setTitle(title);
                case 2:
                    return;
            }
        }
    }
}
