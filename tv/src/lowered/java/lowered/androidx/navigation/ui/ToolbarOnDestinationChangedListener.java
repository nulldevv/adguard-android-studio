package lowered.androidx.navigation.ui;

/** ToolbarOnDestinationChangedListener.kt (androidx.navigation.ui.ToolbarOnDestinationChangedListener) */
public final class ToolbarOnDestinationChangedListener {
    /** Ljava/lang/ref/WeakReference; */
    public Object toolbarWeakReference;

    /** <init>(Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void initialize(Object self, Object arg1, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "toolbar";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.f(configuration, o0);
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "toolbar.context";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).$init(o0, configuration);
        configuration = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) configuration).$init(arg1);
        ((api.androidx.navigation.ui.ToolbarOnDestinationChangedListener) self).toolbarWeakReference = configuration;
        return;
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object controller, Object destination, Object arguments) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "controller";
                    api.kotlin.jvm.internal.Intrinsics.f(controller, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
                    o0 = ((api.androidx.navigation.ui.ToolbarOnDestinationChangedListener) self).toolbarWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) controller).removeOnDestinationChangedListener(self);
                    return;
                case 2:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).onDestinationChanged(controller, destination, arguments);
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
                    o0 = ((api.androidx.navigation.ui.ToolbarOnDestinationChangedListener) self).toolbarWeakReference;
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
                    o0 = ((api.androidx.navigation.ui.ToolbarOnDestinationChangedListener) self).toolbarWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.Toolbar.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.Toolbar) o0).setTitle(title);
                case 2:
                    return;
            }
        }
    }
}
