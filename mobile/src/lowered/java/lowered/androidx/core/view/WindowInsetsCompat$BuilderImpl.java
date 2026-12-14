package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsCompat$BuilderImpl */
public final class WindowInsetsCompat$BuilderImpl {
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mInsets;
    /** [Landroidx/core/graphics/Insets; */
    public Object[] mInsetsTypeMask;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.core.view.WindowInsetsCompat.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.core.view.WindowInsetsCompat) o0).$init$2(o1);
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).$init(o0);
        return;
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsets = arg1;
        return;
    }

    /** applyInsetTypes()V */
    public static void applyInsetTypes(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i1 = 1;
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i1);
                    o0 = ((Object[]) o0)[i2];
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    i3 = 2;
                    i4 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i3);
                    o2 = ((Object[]) o2)[i4];
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsets;
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getInsets(i3);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsets;
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getInsets(i1);
                case 5:
                    o0 = api.androidx.core.graphics.Insets.max(o0, o2);
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).setSystemWindowInsets(o0);
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    i1 = 16;
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i1);
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).setSystemGestureInsets(o0);
                case 7:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    i1 = 32;
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i1);
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).setMandatorySystemGestureInsets(o0);
                case 9:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    i1 = 64;
                    i1 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i1);
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).setTappableElementInsets(o0);
                case 11:
                    return;
            }
        }
    }

    /** build()Landroidx/core/view/WindowInsetsCompat; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).applyInsetTypes();
        o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsets;
        return o0;
    }

    /** setDisplayCutout(Landroidx/core/view/DisplayCutoutCompat;)V */
    public static void setDisplayCutout(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setInsets(ILandroidx/core/graphics/Insets;)V */
    public static void setInsets(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    o0 = new api.androidx.core.graphics.Insets[i0];
                    ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask = o0;
                case 2:
                    i0 = 1;
                case 3:
                    i1 = 256;
                    if (i0 > i1) { block = 8; continue; }
                case 4:
                    i1 = arg1 & i0;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = ((api.androidx.core.view.WindowInsetsCompat$BuilderImpl) self).mInsetsTypeMask;
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.indexOf(i0);
                    ((Object[]) o1)[i2] = arg2;
                case 7:
                    i0 = i0 << 1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }

    /** setInsetsIgnoringVisibility(ILandroidx/core/graphics/Insets;)V */
    public static void setInsetsIgnoringVisibility(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 8;
                    if (arg1 == iA2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Ignoring visibility inset not available for IME";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setMandatorySystemGestureInsets(Landroidx/core/graphics/Insets;)V */
    public static void setMandatorySystemGestureInsets(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setStableInsets(Landroidx/core/graphics/Insets;)V */
    public static void setStableInsets(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSystemGestureInsets(Landroidx/core/graphics/Insets;)V */
    public static void setSystemGestureInsets(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSystemWindowInsets(Landroidx/core/graphics/Insets;)V */
    public static void setSystemWindowInsets(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setTappableElementInsets(Landroidx/core/graphics/Insets;)V */
    public static void setTappableElementInsets(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setVisible(IZ)V */
    public static void setVisible(Object self, int arg1, int arg2) throws Throwable {
        return;
    }
}
