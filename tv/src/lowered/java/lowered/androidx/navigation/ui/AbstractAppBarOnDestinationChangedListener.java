package lowered.androidx.navigation.ui;

/** androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener */
public abstract class AbstractAppBarOnDestinationChangedListener {
    /** Landroid/animation/ValueAnimator; */
    public Object animator;
    /** Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable; */
    public Object arrowDrawable;
    /** Landroidx/navigation/ui/AppBarConfiguration; */
    public Object configuration;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/lang/ref/WeakReference; */
    public Object openableLayoutWeakReference;

    /** setNavigationIcon(Landroid/graphics/drawable/Drawable;I)V */
    public abstract void setNavigationIcon(Object arg1, int arg2);

    /** setTitle(Ljava/lang/CharSequence;)V */
    public abstract void setTitle(Object arg1);

    /** <init>(Landroid/content/Context;Landroidx/navigation/ui/AppBarConfiguration;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).context = arg1;
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).configuration = arg2;
                    arg1 = ((api.androidx.navigation.ui.AppBarConfiguration) arg2).getOpenableLayout();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) arg2).$init(arg1);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).openableLayoutWeakReference = arg2;
                    return;
            }
        }
    }

    /** setActionBarUpIndicator(Z)V */
    public static void setActionBarUpIndicator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).arrowDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.Boolean.TRUE;
                    o0 = api.m6.t.a(o0, o1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.$allocate();
                    o1 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).context;
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).$init(o1);
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).arrowDrawable = o0;
                    o1 = api.java.lang.Boolean.FALSE;
                    o0 = api.m6.t.a(o0, o1);
                case 3:
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i2 = api.androidx.navigation.ui.R$string.nav_app_bar_open_drawer_description;
                    block = 6; continue;
                case 5:
                    i2 = api.androidx.navigation.ui.R$string.nav_app_bar_navigate_up_description;
                case 6:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).setNavigationIcon(o1, i2);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    block = 9; continue;
                case 8:
                    arg1 = 0x3f800000;
                case 9:
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o1).getProgress());
                    o2 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).animator;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.android.animation.ValueAnimator) o2).cancel();
                case 12:
                    o2 = "progress";
                    i3 = 2;
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((float[]) o3)[i0] = Float.intBitsToFloat(arg1);
                    oA1 = api.android.animation.ObjectAnimator.ofFloat$2(o1, o2, o3);
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).animator = oA1;
                    o0 = "null cannot be cast to non-null type android.animation.ObjectAnimator";
                    api.kotlin.jvm.internal.p.d(oA1, o0);
                    ((api.android.animation.ObjectAnimator) oA1).start();
                    block = 14; continue;
                case 13:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o1).setProgress(Float.intBitsToFloat(arg1));
                case 14:
                    return;
            }
        }
    }

    /** onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void onDestinationChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "controller";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = (arg2 instanceof api.androidx.navigation.FloatingWindow ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).openableLayoutWeakReference;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.customview.widget.Openable.class);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o2 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).openableLayoutWeakReference;
                    if (o2 == null) { block = 8; continue; }
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    ((api.androidx.navigation.NavController) arg1).removeOnDestinationChangedListener(self);
                    return;
                case 8:
                    arg1 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).context;
                    arg1 = ((api.androidx.navigation.NavDestination) arg2).fillInLabel(arg1, arg3);
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).setTitle(arg1);
                case 10:
                    arg1 = ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).configuration;
                    iA1 = ((api.androidx.navigation.ui.AppBarConfiguration) arg1).isTopLevelDestination(arg2);
                    iA2 = 0;
                    arg2 = null;
                    if (o0 != null) { block = 13; continue; }
                case 11:
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).setNavigationIcon(o1, iA2);
                    block = 17; continue;
                case 13:
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    iA2 = 1;
                case 16:
                    ((api.androidx.navigation.ui.AbstractAppBarOnDestinationChangedListener) self).setActionBarUpIndicator(iA2);
                case 17:
                    return;
            }
        }
    }
}
