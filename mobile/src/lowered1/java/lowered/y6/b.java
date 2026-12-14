package lowered.y6;

/** y6.b */
public final class b {

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.y6.b) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getLayoutParams();
                    i0 = ((api.android.view.ViewGroup$LayoutParams) o0).height;
                    i1 = -2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg2 = arg2 * 9;
                    arg2 = arg2 / 16;
                    i0 = 0x40000000;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                case 3:
                    return;
            }
        }
    }
}
