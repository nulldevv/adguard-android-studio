package lowered.androidx.core.view;

/** DisplayCutoutCompat.java (androidx.core.view.DisplayCutoutCompat) */
public final class DisplayCutoutCompat {
    /** Landroid/view/DisplayCutout; */
    public Object mDisplayCutout;

    /** <init>(Landroid/graphics/Rect;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.createDisplayCutout(arg1, arg2);
        ((api.androidx.core.view.DisplayCutoutCompat) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/view/DisplayCutout;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout = arg1;
        return;
    }

    /** <init>(Landroidx/core/graphics/Insets;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroidx/core/graphics/Insets;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.androidx.core.view.DisplayCutoutCompat.constructDisplayCutout(arg1, arg2, arg3, arg4, arg5, arg6);
        ((api.androidx.core.view.DisplayCutoutCompat) self).$init(arg1);
        return;
    }

    /** constructDisplayCutout(Landroidx/core/graphics/Insets;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroidx/core/graphics/Insets;)Landroid/view/DisplayCutout; */
    public static Object constructDisplayCutout(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.core.graphics.Insets) arg1).toPlatformInsets();
                    o7 = ((api.androidx.core.graphics.Insets) arg6).toPlatformInsets();
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    arg1 = api.androidx.core.view.DisplayCutoutCompat$Api30Impl.createDisplayCutout(o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 2:
                    iA5 = 29;
                    if (i0 < iA5) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.core.graphics.Insets) arg1).toPlatformInsets();
                    arg1 = api.androidx.core.view.DisplayCutoutCompat$Api29Impl.createDisplayCutout(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
                case 4:
                    arg6 = api.android.graphics.Rect.$allocate();
                    i0 = ((api.androidx.core.graphics.Insets) arg1).left;
                    i1 = ((api.androidx.core.graphics.Insets) arg1).top;
                    i2 = ((api.androidx.core.graphics.Insets) arg1).right;
                    iA0 = ((api.androidx.core.graphics.Insets) arg1).bottom;
                    ((api.android.graphics.Rect) arg6).$init(i0, i1, i2, iA0);
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.java.util.ArrayList) arg1).add(arg2);
                case 6:
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.ArrayList) arg1).add(arg3);
                case 8:
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    ((api.java.util.ArrayList) arg1).add(arg4);
                case 10:
                    if (arg5 == null) { block = 12; continue; }
                case 11:
                    ((api.java.util.ArrayList) arg1).add(arg5);
                case 12:
                    arg1 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.createDisplayCutout(arg6, arg1);
                    return arg1;
            }
        }
    }

    /** wrap(Landroid/view/DisplayCutout;)Landroidx/core/view/DisplayCutoutCompat; */
    public static Object wrap(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.view.DisplayCutoutCompat.$allocate();
                    ((api.androidx.core.view.DisplayCutoutCompat) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.core.view.DisplayCutoutCompat.class;
                    if (o1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.DisplayCutoutCompat.class);
                    o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
                    arg1 = ((api.androidx.core.view.DisplayCutoutCompat) arg1).mDisplayCutout;
                    iA1 = api.androidx.core.util.ObjectsCompat.$equals(o0, arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getBoundingRects()Ljava/util/List; */
    public static Object getBoundingRects(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        o0 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.getBoundingRects(o0);
        return o0;
    }

    /** getSafeInsetBottom()I */
    public static int getSafeInsetBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        i0 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.getSafeInsetBottom(o0);
        return i0;
    }

    /** getSafeInsetLeft()I */
    public static int getSafeInsetLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        i0 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.getSafeInsetLeft(o0);
        return i0;
    }

    /** getSafeInsetRight()I */
    public static int getSafeInsetRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        i0 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.getSafeInsetRight(o0);
        return i0;
    }

    /** getSafeInsetTop()I */
    public static int getSafeInsetTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        i0 = api.androidx.core.view.DisplayCutoutCompat$Api28Impl.getSafeInsetTop(o0);
        return i0;
    }

    /** getWaterfallInsets()Landroidx/core/graphics/Insets; */
    public static Object getWaterfallInsets(Object self) throws Throwable {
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
                    o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
                    o0 = api.androidx.core.view.DisplayCutoutCompat$Api30Impl.getWaterfallInsets(o0);
                    o0 = api.androidx.core.graphics.Insets.toCompatInsets(o0);
                    return o0;
                case 2:
                    o0 = api.androidx.core.graphics.Insets.NONE;
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.view.DisplayCutout) o0).$hashCode();
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "DisplayCutoutCompat{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** unwrap()Landroid/view/DisplayCutout; */
    public static Object unwrap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.DisplayCutoutCompat) self).mDisplayCutout;
        return o0;
    }
}
