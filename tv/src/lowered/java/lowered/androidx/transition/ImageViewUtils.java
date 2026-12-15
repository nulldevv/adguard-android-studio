package lowered.androidx.transition;

/** ImageViewUtils.java (androidx.transition.ImageViewUtils) */
public final class ImageViewUtils {
    /** Ljava/lang/reflect/Field; */
    public static Object sDrawMatrixField;
    public static boolean sDrawMatrixFieldFetched;
    public static boolean sTryHiddenAnimateTransform;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** animateTransform(Landroid/widget/ImageView;Landroid/graphics/Matrix;)V */
    public static void animateTransform(Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.androidx.transition.c.a(arg1, arg2);
                    block = 6; continue;
                case 2:
                    if (arg2 != null) { block = 5; continue; }
                case 3:
                    arg2 = ((api.android.widget.ImageView) arg1).getDrawable();
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    i1 = ((api.android.view.View) arg1).getPaddingLeft();
                    i0 = i0 - i1;
                    i1 = ((api.android.view.View) arg1).getPaddingRight();
                    i0 = i0 - i1;
                    i1 = ((api.android.view.View) arg1).getHeight();
                    i2 = ((api.android.view.View) arg1).getPaddingTop();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) arg1).getPaddingBottom();
                    i1 = i1 - i2;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.drawable.Drawable) arg2).setBounds(i2, i2, i0, i1);
                    ((api.android.view.View) arg1).invalidate();
                    block = 6; continue;
                case 5:
                    api.androidx.transition.ImageViewUtils.hiddenAnimateTransform(arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** fetchDrawMatrixField()V */
    public static void fetchDrawMatrixField() throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ImageViewUtils.sDrawMatrixFieldFetched;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o1 = api.android.widget.ImageView.class;
                        o2 = "mDrawMatrix";
                        o1 = ((api.java.lang.Class) o1).getDeclaredField(o2);
                        api.androidx.transition.ImageViewUtils.sDrawMatrixField = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    api.androidx.transition.ImageViewUtils.sDrawMatrixFieldFetched = i0;
                case 4:
                    return;
            }
        }
    }

    /** hiddenAnimateTransform(Landroid/widget/ImageView;Landroid/graphics/Matrix;)V */
    public static void hiddenAnimateTransform(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ImageViewUtils.sTryHiddenAnimateTransform;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.c.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    api.androidx.transition.ImageViewUtils.sTryHiddenAnimateTransform = iA0;
                case 4:
                    return;
            }
        }
    }
}
