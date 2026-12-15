package lowered.androidx.core.view;

/** WindowInsetsCompat.java (androidx.core.view.WindowInsetsCompat) */
public final class WindowInsetsCompat {
    /** Landroidx/core/view/WindowInsetsCompat; */
    public static Object CONSUMED;
    public static final String TAG = "WindowInsetsCompat";
    /** Landroidx/core/view/WindowInsetsCompat$Impl; */
    public Object mImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl30.CONSUMED;
                    api.androidx.core.view.WindowInsetsCompat.CONSUMED = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl.CONSUMED;
                    api.androidx.core.view.WindowInsetsCompat.CONSUMED = o0;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Landroid/view/WindowInsets;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl30.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Impl30) o0).$init(self, arg1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 5; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl29.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Impl29) o0).$init(self, arg1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl28.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Impl28) o0).$init(self, arg1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                case 5:
                    return;
            }
        }
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 15; continue; }
                case 1:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).mImpl;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 4; continue; }
                case 2:
                    i1 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl30 ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl30.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.WindowInsetsCompat$Impl30.class);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl30) o0).$init$2(self, o1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 14; continue;
                case 4:
                    i1 = 29;
                    if (i0 < i1) { block = 7; continue; }
                case 5:
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl29 ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl29.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.WindowInsetsCompat$Impl29.class);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl29) o0).$init$2(self, o1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 14; continue;
                case 7:
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl28 ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl28.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.WindowInsetsCompat$Impl28.class);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl28) o0).$init$2(self, o1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 14; continue;
                case 9:
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl21 ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl21.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.WindowInsetsCompat$Impl21.class);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl21) o0).$init(self, o1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 14; continue;
                case 11:
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl20 ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl20.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.view.WindowInsetsCompat$Impl20.class);
                    ((api.androidx.core.view.WindowInsetsCompat$Impl20) o0).$init(self, o1);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                    block = 14; continue;
                case 13:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Impl.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).$init(self);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = o0;
                case 14:
                    ((api.androidx.core.view.WindowInsetsCompat$Impl) arg1).copyWindowDataInto(self);
                    block = 16; continue;
                case 15:
                    arg1 = api.androidx.core.view.WindowInsetsCompat$Impl.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Impl) arg1).$init(self);
                    ((api.androidx.core.view.WindowInsetsCompat) self).mImpl = arg1;
                case 16:
                    return;
            }
        }
    }

    /** insetInsets(Landroidx/core/graphics/Insets;IIII)Landroidx/core/graphics/Insets; */
    public static Object insetInsets(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.Insets) arg1).left;
                    i0 = i0 - arg2;
                    i1 = 0;
                    o1 = null;
                    i0 = api.java.lang.Math.max(i1, i0);
                    i2 = ((api.androidx.core.graphics.Insets) arg1).top;
                    i2 = i2 - arg3;
                    i2 = api.java.lang.Math.max(i1, i2);
                    i3 = ((api.androidx.core.graphics.Insets) arg1).right;
                    i3 = i3 - arg4;
                    i3 = api.java.lang.Math.max(i1, i3);
                    i4 = ((api.androidx.core.graphics.Insets) arg1).bottom;
                    i4 = i4 - arg5;
                    i1 = api.java.lang.Math.max(i1, i4);
                    if (i0 != arg2) { block = 5; continue; }
                case 1:
                    if (i2 != arg3) { block = 5; continue; }
                case 2:
                    if (i3 != arg4) { block = 5; continue; }
                case 3:
                    if (i1 != arg5) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.androidx.core.graphics.Insets.of(i0, i2, i3, i1);
                    return arg1;
            }
        }
    }

    /** toWindowInsetsCompat(Landroid/view/WindowInsets;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object toWindowInsetsCompat(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(arg1, o0);
        return arg1;
    }

    /** toWindowInsetsCompat(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object toWindowInsetsCompat$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsCompat.$allocate();
                    arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.WindowInsets.class);
                    ((api.androidx.core.view.WindowInsetsCompat) o0).$init(arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.view.View) arg2).isAttachedToWindow();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.view.ViewCompat.getRootWindowInsets(arg2);
                    ((api.androidx.core.view.WindowInsetsCompat) o0).setRootWindowInsets(arg1);
                    arg1 = ((api.android.view.View) arg2).getRootView();
                    ((api.androidx.core.view.WindowInsetsCompat) o0).copyRootViewBounds(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** consumeDisplayCutout()Landroidx/core/view/WindowInsetsCompat; */
    public static Object consumeDisplayCutout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).consumeDisplayCutout();
        return o0;
    }

    /** consumeStableInsets()Landroidx/core/view/WindowInsetsCompat; */
    public static Object consumeStableInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).consumeStableInsets();
        return o0;
    }

    /** consumeSystemWindowInsets()Landroidx/core/view/WindowInsetsCompat; */
    public static Object consumeSystemWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).consumeSystemWindowInsets();
        return o0;
    }

    /** copyRootViewBounds(Landroid/view/View;)V */
    public static void copyRootViewBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).copyRootViewBounds(arg1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.WindowInsetsCompat.class);
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).mImpl;
                    iA1 = api.androidx.core.util.ObjectsCompat.$equals(o0, arg1);
                    return iA1;
            }
        }
    }

    /** getDisplayCutout()Landroidx/core/view/DisplayCutoutCompat; */
    public static Object getDisplayCutout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getDisplayCutout();
        return o0;
    }

    /** getInsets(I)Landroidx/core/graphics/Insets; */
    public static Object getInsets(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getInsets(arg1);
        return oA1;
    }

    /** getInsetsIgnoringVisibility(I)Landroidx/core/graphics/Insets; */
    public static Object getInsetsIgnoringVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getInsetsIgnoringVisibility(arg1);
        return oA1;
    }

    /** getMandatorySystemGestureInsets()Landroidx/core/graphics/Insets; */
    public static Object getMandatorySystemGestureInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getMandatorySystemGestureInsets();
        return o0;
    }

    /** getStableInsetBottom()I */
    public static int getStableInsetBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        return i0;
    }

    /** getStableInsetLeft()I */
    public static int getStableInsetLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).left;
        return i0;
    }

    /** getStableInsetRight()I */
    public static int getStableInsetRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).right;
        return i0;
    }

    /** getStableInsetTop()I */
    public static int getStableInsetTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).top;
        return i0;
    }

    /** getStableInsets()Landroidx/core/graphics/Insets; */
    public static Object getStableInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        return o0;
    }

    /** getSystemGestureInsets()Landroidx/core/graphics/Insets; */
    public static Object getSystemGestureInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemGestureInsets();
        return o0;
    }

    /** getSystemWindowInsetBottom()I */
    public static int getSystemWindowInsetBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        return i0;
    }

    /** getSystemWindowInsetLeft()I */
    public static int getSystemWindowInsetLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).left;
        return i0;
    }

    /** getSystemWindowInsetRight()I */
    public static int getSystemWindowInsetRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).right;
        return i0;
    }

    /** getSystemWindowInsetTop()I */
    public static int getSystemWindowInsetTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        i0 = ((api.androidx.core.graphics.Insets) o0).top;
        return i0;
    }

    /** getSystemWindowInsets()Landroidx/core/graphics/Insets; */
    public static Object getSystemWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        return o0;
    }

    /** getTappableElementInsets()Landroidx/core/graphics/Insets; */
    public static Object getTappableElementInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getTappableElementInsets();
        return o0;
    }

    /** hasInsets()Z */
    public static int hasInsets(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.all();
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).getInsets(i0);
                    o1 = api.androidx.core.graphics.Insets.NONE;
                    i0 = ((api.androidx.core.graphics.Insets) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.all();
                    i2 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    i0 = i0 ^ i2;
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).getInsetsIgnoringVisibility(i0);
                    i0 = ((api.androidx.core.graphics.Insets) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).getDisplayCutout();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** hasStableInsets()Z */
    public static int hasStableInsets(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getStableInsets();
        o1 = api.androidx.core.graphics.Insets.NONE;
        i0 = ((api.androidx.core.graphics.Insets) o0).$equals(o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** hasSystemWindowInsets()Z */
    public static int hasSystemWindowInsets(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).getSystemWindowInsets();
        o1 = api.androidx.core.graphics.Insets.NONE;
        i0 = ((api.androidx.core.graphics.Insets) o0).$equals(o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).$hashCode();
                case 3:
                    return i0;
            }
        }
    }

    /** inset(IIII)Landroidx/core/view/WindowInsetsCompat; */
    public static Object inset(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).inset(arg1, arg2, arg3, arg4);
        return oA1;
    }

    /** inset(Landroidx/core/graphics/Insets;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object inset$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.androidx.core.graphics.Insets) arg1).left;
        i1 = ((api.androidx.core.graphics.Insets) arg1).top;
        i2 = ((api.androidx.core.graphics.Insets) arg1).right;
        iA1 = ((api.androidx.core.graphics.Insets) arg1).bottom;
        arg1 = ((api.androidx.core.view.WindowInsetsCompat) self).inset(i0, i1, i2, iA1);
        return arg1;
    }

    /** isConsumed()Z */
    public static int isConsumed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        i0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).isConsumed();
        return i0;
    }

    /** isRound()Z */
    public static int isRound(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        i0 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).isRound();
        return i0;
    }

    /** isVisible(I)Z */
    public static int isVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        arg1 = ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).isVisible(arg1);
        return arg1;
    }

    /** replaceSystemWindowInsets(IIII)Landroidx/core/view/WindowInsetsCompat; */
    public static Object replaceSystemWindowInsets(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).$init(self);
        oA1 = api.androidx.core.graphics.Insets.of(arg1, arg2, arg3, arg4);
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setSystemWindowInsets(oA1);
        oA1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) oA1).build();
        return oA1;
    }

    /** replaceSystemWindowInsets(Landroid/graphics/Rect;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object replaceSystemWindowInsets$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
        ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).$init(self);
        arg1 = api.androidx.core.graphics.Insets.of(arg1);
        arg1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setSystemWindowInsets(arg1);
        arg1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) arg1).build();
        return arg1;
    }

    /** setOverriddenInsets([Landroidx/core/graphics/Insets;)V */
    public static void setOverriddenInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).setOverriddenInsets(arg1);
        return;
    }

    /** setRootViewData(Landroidx/core/graphics/Insets;)V */
    public static void setRootViewData(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).setRootViewData(arg1);
        return;
    }

    /** setRootWindowInsets(Landroidx/core/view/WindowInsetsCompat;)V */
    public static void setRootWindowInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).setRootWindowInsets(arg1);
        return;
    }

    /** setStableInsets(Landroidx/core/graphics/Insets;)V */
    public static void setStableInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
        ((api.androidx.core.view.WindowInsetsCompat$Impl) o0).setStableInsets(arg1);
        return;
    }

    /** toWindowInsets()Landroid/view/WindowInsets; */
    public static Object toWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) self).mImpl;
                    i1 = (o0 instanceof api.androidx.core.view.WindowInsetsCompat$Impl20 ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.WindowInsetsCompat$Impl20.class);
                    o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) o0).mPlatformInsets;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
