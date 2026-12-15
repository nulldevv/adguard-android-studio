package lowered.W4;

/** MakeRoundedExtensions.kt (W4.g$a) */
public final class MakeRoundedExtensions$a {
    public float a;
    /** LW4/l; */
    public Object b;

    /** <init>(FLW4/l;)V */
    public static void initialize(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.W4.MakeRoundedExtensions$a) self).a = Float.intBitsToFloat(bits1);
        ((api.W4.MakeRoundedExtensions$a) self).b = arg2;
        ((api.android.view.ViewOutlineProvider) self).$init();
        return;
    }

    /** getOutline(Landroid/view/View;Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object view, Object outline) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "outline";
                    api.kotlin.jvm.internal.Intrinsics.g(outline, o0);
                    i0 = Float.floatToRawIntBits(((api.W4.MakeRoundedExtensions$a) self).a);
                    o1 = ((api.android.view.View) view).getContext();
                    o1 = ((api.android.content.Context) o1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getDisplayMetrics();
                    i2 = 0;
                    o2 = null;
                    i0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i2, Float.intBitsToFloat(i0), o1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.W4.MakeRoundedExtensions$a) self).b;
                    o3 = api.W4.MakeRoundedExtensions$a$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                    i3 = 1;
                    if (i1 == i3) { block = 6; continue; }
                case 1:
                    i3 = 2;
                    if (i1 == i3) { block = 5; continue; }
                case 2:
                    i3 = 3;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    o1 = api.android.graphics.Rect.$allocate();
                    i3 = ((api.android.view.View) view).getWidth();
                    iA1 = ((api.android.view.View) view).getHeight();
                    ((api.android.graphics.Rect) o1).$init(i2, i2, i3, iA1);
                    block = 7; continue;
                case 4:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 5:
                    o1 = api.android.graphics.Rect.$allocate();
                    i3 = -i0;
                    i4 = ((api.android.view.View) view).getWidth();
                    iA1 = ((api.android.view.View) view).getHeight();
                    ((api.android.graphics.Rect) o1).$init(i2, i3, i4, iA1);
                    block = 7; continue;
                case 6:
                    o1 = api.android.graphics.Rect.$allocate();
                    i3 = ((api.android.view.View) view).getWidth();
                    iA1 = ((api.android.view.View) view).getHeight();
                    iA1 = iA1 + i0;
                    ((api.android.graphics.Rect) o1).$init(i2, i2, i3, iA1);
                case 7:
                    iA1 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.Outline) outline).setRoundRect(o1, Float.intBitsToFloat(iA1));
                    return;
            }
        }
    }
}
