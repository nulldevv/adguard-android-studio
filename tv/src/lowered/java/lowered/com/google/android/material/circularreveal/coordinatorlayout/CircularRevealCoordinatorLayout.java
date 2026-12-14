package lowered.com.google.android.material.circularreveal.coordinatorlayout;

/** com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout */
public final class CircularRevealCoordinatorLayout {
    /** Lcom/google/android/material/circularreveal/CircularRevealHelper; */
    public Object helper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).$init(arg1, arg2);
        arg1 = api.com.google.android.material.circularreveal.CircularRevealHelper.$allocate();
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) arg1).$init(self);
        ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper = arg1;
        return;
    }

    /** actualDraw(Landroid/graphics/Canvas;)V */
    public static void actualDraw(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$draw(arg1);
        return;
    }

    /** actualIsOpaque()Z */
    public static int actualIsOpaque(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$isOpaque();
        return i0;
    }

    /** buildCircularRevealCache()V */
    public static void buildCircularRevealCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).buildCircularRevealCache();
        return;
    }

    /** destroyCircularRevealCache()V */
    public static void destroyCircularRevealCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).destroyCircularRevealCache();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).draw(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) self).$parent$draw(arg1);
                case 3:
                    return;
            }
        }
    }

    /** getCircularRevealOverlayDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getCircularRevealOverlayDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        o0 = ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).getCircularRevealOverlayDrawable();
        return o0;
    }

    /** getCircularRevealScrimColor()I */
    public static int getCircularRevealScrimColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        i0 = ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).getCircularRevealScrimColor();
        return i0;
    }

    /** getRevealInfo()Lcom/google/android/material/circularreveal/CircularRevealWidget$RevealInfo; */
    public static Object getRevealInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        o0 = ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).getRevealInfo();
        return o0;
    }

    /** isOpaque()Z */
    public static int isOpaque(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).isOpaque();
                    return i0;
                case 2:
                    i0 = ((api.android.view.View) self).$parent$isOpaque();
                    return i0;
            }
        }
    }

    /** setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setCircularRevealOverlayDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).setCircularRevealOverlayDrawable(arg1);
        return;
    }

    /** setCircularRevealScrimColor(I)V */
    public static void setCircularRevealScrimColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).setCircularRevealScrimColor(arg1);
        return;
    }

    /** setRevealInfo(Lcom/google/android/material/circularreveal/CircularRevealWidget$RevealInfo;)V */
    public static void setRevealInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout) self).helper;
        ((api.com.google.android.material.circularreveal.CircularRevealHelper) o0).setRevealInfo(arg1);
        return;
    }
}
