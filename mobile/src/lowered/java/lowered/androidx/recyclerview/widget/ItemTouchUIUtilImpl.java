package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ItemTouchUIUtilImpl */
public final class ItemTouchUIUtilImpl {
    /** Landroidx/recyclerview/widget/ItemTouchUIUtil; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchUIUtilImpl) o0).$init();
        api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findMaxElevation(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)F */
    public static float findMaxElevation(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    if (o3 != arg2) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(o3));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i4 <= 0) { block = 6; continue; }
                case 5:
                    i1 = i3;
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** clearView(Landroid/view/View;)V */
    public static void clearView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.recyclerview.R$id.item_touch_helper_previous_elevation;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    i1 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    api.androidx.core.view.ViewCompat.setElevation(arg1, Float.intBitsToFloat(i0));
                case 2:
                    i0 = api.androidx.recyclerview.R$id.item_touch_helper_previous_elevation;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setTag(i0, o1);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(i0));
                    ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(i0));
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;FFIZ)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg7 == 0) { block = 3; continue; }
                case 1:
                    iA1 = api.androidx.recyclerview.R$id.item_touch_helper_previous_elevation;
                    arg1 = ((api.android.view.View) arg3).getTag(iA1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg3));
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    arg6 = 0x3f800000;
                    iA2 = Float.floatToRawIntBits(api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.findMaxElevation(arg2, arg3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(arg6));
                    api.androidx.core.view.ViewCompat.setElevation(arg3, Float.intBitsToFloat(iA2));
                    iA2 = api.androidx.recyclerview.R$id.item_touch_helper_previous_elevation;
                    ((api.android.view.View) arg3).setTag(iA2, arg1);
                case 3:
                    ((api.android.view.View) arg3).setTranslationX(Float.intBitsToFloat(bits4));
                    ((api.android.view.View) arg3).setTranslationY(Float.intBitsToFloat(bits5));
                    return;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;FFIZ)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        return;
    }

    /** onSelected(Landroid/view/View;)V */
    public static void onSelected(Object self, Object arg1) throws Throwable {
        return;
    }
}
