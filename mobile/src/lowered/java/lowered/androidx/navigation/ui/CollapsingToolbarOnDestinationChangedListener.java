package lowered.androidx.navigation.ui;

/** androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener */
public final class CollapsingToolbarOnDestinationChangedListener {
    /** Ljava/lang/ref/WeakReference; */
    public Object mCollapsingToolbarLayoutWeakReference;
    /** Ljava/lang/ref/WeakReference; */
    public Object mToolbarWeakReference;

    /** <init>(Lcom/google/android/material/appbar/CollapsingToolbarLayout;Landroidx/appcompat/widget/Toolbar;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "collapsingToolbarLayout";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "toolbar";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "configuration";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "collapsingToolbarLayout.context";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).$init(o0, arg3);
        arg3 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg3).$init(arg1);
        ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mCollapsingToolbarLayoutWeakReference = arg3;
        arg1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg1).$init(arg2);
        ((api.androidx.navigation.ui.CollapsingToolbarOnDestinationChangedListener) self).mToolbarWeakReference = arg1;
        return;
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "controller";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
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
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).$parent$onDestinationChanged(arg1, arg2, arg3);
                    return;
                case 4:
                    ((api.androidx.navigation.NavController) arg1).removeOnDestinationChangedListener(self);
                    return;
            }
        }
    }

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;I)V */
    public static void setNavigationIcon(Object self, Object arg1, int arg2) throws Throwable {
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
                    if (arg1 != null) { block = 4; continue; }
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
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationIcon(arg1);
                    ((api.androidx.appcompat.widget.Toolbar) o0).setNavigationContentDescription(arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    api.androidx.transition.TransitionManager.beginDelayedTransition(o0);
                case 7:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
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
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o0).setTitle(arg1);
                case 2:
                    return;
            }
        }
    }
}
