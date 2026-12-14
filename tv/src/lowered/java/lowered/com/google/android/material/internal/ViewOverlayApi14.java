package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ViewOverlayApi14 */
public final class ViewOverlayApi14 {
    /** Lcom/google/android/material/internal/ViewOverlayApi14$OverlayViewGroup; */
    public Object overlayViewGroup;

    /** <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup.$allocate();
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) o0).$init(arg1, arg2, arg3, self);
        ((api.com.google.android.material.internal.ViewOverlayApi14) self).overlayViewGroup = o0;
        return;
    }

    /** createFrom(Landroid/view/View;)Lcom/google/android/material/internal/ViewOverlayApi14; */
    public static Object createFrom(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ViewUtils.getContentView(arg1);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    i4 = (o3 instanceof api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup.class);
                    arg1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) o3).viewOverlay;
                    return arg1;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    o1 = api.com.google.android.material.internal.ViewGroupOverlayApi14.$allocate();
                    o2 = ((api.android.view.View) o0).getContext();
                    ((api.com.google.android.material.internal.ViewGroupOverlayApi14) o1).$init(o2, o0, arg1);
                    return o1;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** add(Landroid/graphics/drawable/Drawable;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ViewOverlayApi14) self).overlayViewGroup;
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) o0).add(arg1);
        return;
    }

    /** remove(Landroid/graphics/drawable/Drawable;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.ViewOverlayApi14) self).overlayViewGroup;
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) o0).remove(arg1);
        return;
    }
}
