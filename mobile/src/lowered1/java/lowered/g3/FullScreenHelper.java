package lowered.g3;

/** FullScreenHelper.kt (g3.e) */
public final class FullScreenHelper {
    /** Landroid/app/Activity; */
    public Object activity;
    /** [Landroid/view/View; */
    public Object[] views;
    public int previousFlags;

    /** <init>(Landroid/app/Activity;[Landroid/view/View;)V */
    public static void initialize(Object self, Object activity, Object views) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "views";
        api.kotlin.jvm.internal.Intrinsics.g(views, o0);
        ((api.java.lang.Object) self).$init();
        ((api.g3.FullScreenHelper) self).activity = activity;
        activity = api.f7.i.y0(views);
        iA2 = 0;
        views = null;
        views = new api.android.view.View[iA2];
        activity = ((api.java.util.Collection) activity).toArray(views);
        activity = bridge.Runtime.cast(activity, api.android.view.View[].class);
        ((api.g3.FullScreenHelper) self).views = activity;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.FullScreenHelper) self).activity;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "getDecorView(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.g3.FullScreenHelper) self).c(o0);
                    o0 = ((api.g3.FullScreenHelper) self).views;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.W4.VisibilityExtensions.b(o4, i2, i6, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.FullScreenHelper) self).activity;
                    o0 = ((api.android.app.Activity) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    o1 = "getDecorView(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.g3.FullScreenHelper) self).d(o0);
                    o0 = ((api.g3.FullScreenHelper) self).views;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    api.W4.VisibilityExtensions.c(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Landroid/view/View;)V */
    public static void c(Object self, Object decorView) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) decorView).getSystemUiVisibility();
        ((api.g3.FullScreenHelper) self).previousFlags = i0;
        i0 = 5894;
        ((api.android.view.View) decorView).setSystemUiVisibility(i0);
        return;
    }

    /** d(Landroid/view/View;)V */
    public static void d(Object self, Object decorView) throws Throwable {
        int i0 = 0;
        i0 = ((api.g3.FullScreenHelper) self).previousFlags;
        ((api.android.view.View) decorView).setSystemUiVisibility(i0);
        return;
    }
}
